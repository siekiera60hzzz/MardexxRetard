package ua.mardexx.retard.ui;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.regex.Pattern;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.level.GameType;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.mixin.TabHeaderAccess;

public final class StaffOnline {
    private static final Modules.Entry MODULE=Modules.get("Interface");
    private static final Modules.Option ENABLED=MODULE.bool("windows.adminOnline","Staff online",false);
    private static final Modules.Option SKINS=MODULE.bool("window.staffOnline.showSkinSetting","Show staff skins",true);
    private static final List<String> ROLES=List.of("moder","модер","куратор","сотрудник","admin","админ",
            "helper","хелпер","поддержка","стажер","стажёр","staff");
    private static final Pattern NAME=Pattern.compile("^\\w{3,16}$");
    private static final Path FILE=FabricLoader.getInstance().getConfigDir().resolve("mardexx-staff.json");
    private static final LinkedHashSet<String> names=new LinkedHashSet<>();
    private static boolean readable=true;
    private enum Status {
        SPECTATOR(0xffff3d3d), NEAR(0xff43ff3d), NONE(0);
        final int color;
        Status(int color) {this.color=color;}
    }
    private record Staff(Component prefix,String name,PlayerSkin skin,Status status) {}
    private static List<Staff> rows=List.of();
    public static boolean hasSpectator() { return rows.stream().anyMatch(r -> r.status == Status.SPECTATOR); }
    private static final LinkedHashMap<String,StaffMotion> animatedRows=new LinkedHashMap<>();
    private static UiAnimation appearance=new UiAnimation(false,false,200);
    private static UiValue widthMotion=new UiValue(68,100);
    private static final class StaffMotion {
        Staff row;
        boolean alive;
        float amount;
        final UiAnimation visibility=new UiAnimation(false,false,200);
        StaffMotion(Staff row) {this.row=row;}
    }
    private static int nextUpdate;

    static void init() {
        if(Files.isRegularFile(FILE)) {
            try(var reader=Files.newBufferedReader(FILE)) {
                for(var value:JsonParser.parseReader(reader).getAsJsonArray()) {
                    String name=value.getAsString();
                    if(!NAME.matcher(name).matches()) throw new IllegalArgumentException("Invalid staff name");
                    names.add(name);
                }
            } catch(IOException|RuntimeException ex) {
                readable=false;names.clear();
                org.slf4j.LoggerFactory.getLogger(ua.mardexx.retard.ClientBrand.NAME).warn("Could not read custom staff list",ex);
            }
        }
        ClientTickEvents.END_CLIENT_TICK.register(mc->{
            if(mc.player==null || mc.level==null || mc.getConnection()==null || !ENABLED.enabled() || !MODULE.enabled()) {
                rows=List.of();nextUpdate=0;return;
            }
            if(mc.player.tickCount<nextUpdate) return;
            nextUpdate=mc.player.tickCount+20;
            update(mc);
        });
        ClientPlayConnectionEvents.DISCONNECT.register((listener,mc)->{
            rows=List.of();nextUpdate=0;animatedRows.clear();
            appearance=new UiAnimation(false,false,200);widthMotion=new UiValue(68,100);
        });
        ClientSendMessageEvents.ALLOW_CHAT.register(message->!handleCommand(message));
    }
    public static boolean handleCommand(String message) {
        if(message==null) return false;
        String[] args=message.strip().split("\\s+");
        if(args.length==0 || !args[0].equalsIgnoreCase(".staff")) return false;
        command(Minecraft.getInstance(),args);
        return true;
    }
    private static void update(Minecraft mc) {
        var connection=mc.getConnection();
        Component header=((TabHeaderAccess)mc.gui.getTabList()).mardexx$header();
        boolean holyWorld=connection.serverBrand()!=null && header!=null &&
                header.getString().toLowerCase(Locale.ROOT).contains("holyworld");
        List<Staff> found=new ArrayList<>();
        for(var team:mc.level.getScoreboard().getPlayerTeams()) {
            String name=team.getPlayers().stream().findFirst().orElse("");
            if(!NAME.matcher(name).matches()) continue;
            String prefix=Objects.requireNonNullElse(ChatFormatting.stripFormatting(team.getPlayerPrefix().getString()),"");
            String lower=prefix.toLowerCase(Locale.ROOT);
            boolean role=!lower.contains("d.helper") && ROLES.stream().anyMatch(lower::contains);
            var info=connection.getPlayerInfo(name);
            if(!role && !names.contains(name) && !(holyWorld && info==null) &&
                    !(info!=null && info.getGameMode()==GameType.SPECTATOR)) continue;
            boolean near=mc.level.players().stream().anyMatch(player->player.getGameProfile().name().equals(name));
            Status status=near?Status.NEAR:info==null || info.getGameMode()==GameType.SPECTATOR?Status.SPECTATOR:Status.NONE;
            found.add(new Staff(team.getPlayerPrefix().copy(),name,info==null?
                    net.minecraft.client.resources.DefaultPlayerSkin.getDefaultSkin():info.getSkin(),status));
        }
        rows=List.copyOf(found);
    }
    static void render(GuiGraphics g,Minecraft mc) {
        animatedRows.values().forEach(row->row.alive=false);
        if(ENABLED.enabled())for(var row:rows) {
            var entry=animatedRows.computeIfAbsent(row.name,key->new StaffMotion(row));
            entry.row=row;entry.alive=true;
        }
        for(var entry:animatedRows.values())entry.amount=entry.visibility.value(entry.alive);
        animatedRows.values().removeIf(entry->!entry.alive && entry.visibility.finished(false));
        float visibility=appearance.value(ENABLED.enabled() && (!rows.isEmpty() || mc.screen instanceof ChatScreen));
        if(visibility<=0)return;
        var font=UiFont.medium(12);
        float desiredWidth=Math.max(68,UiFont.medium(14).width("Staff online")+24),height=16;
        for(var entry:animatedRows.values()) {
            var row=entry.row;
            desiredWidth=Math.max(desiredWidth,font.width(row.prefix)+font.width(row.name)+(SKINS.enabled()?28:20));
            height+=11*entry.amount+.5f;
        }
        float width=widthMotion.value(desiredWidth);
        float x=HudLayout.x("staffOnline",544.5f,width),y=HudLayout.y("staffOnline",97.5f,height);
        try(var panel=HudLayout.panel(g,"staffOnline",x,y)) {
        try(var layer=UiOpacity.push(visibility)) {
        UiShapes.header(g,"Staff online","O",x,y,width,HudStyle.transparent("staffOnline"));
        float top=y+16;
        for(var entry:animatedRows.values()) {
            var row=entry.row;
            float rowX=x-5*(1-entry.amount);
            try(var rowLayer=UiOpacity.push(entry.amount)) {
            UiShapes.window(g,rowX,top,width,11,3,HudStyle.background("staffOnline"),0);
            UiShapes.divider(g,rowX+width-13,top+3,5,UiShapes.DIVIDER);
            float textX=rowX+2.5f;
            if(SKINS.enabled()) {
                var skin=row.skin.body().texturePath();
                UiShapes.roundedImage(g,skin,rowX+2,top+2,8,8,1,8/64f,8/64f,8/64f,8/64f,UiShapes.WINDOW_TEXT);
                UiShapes.roundedImage(g,skin,rowX+2,top+2,8,8,1,40/64f,8/64f,8/64f,8/64f,UiShapes.WINDOW_TEXT);
                textX+=8.5f;
            }
            font.draw(g,row.prefix,textX,top+1.5f,UiShapes.WINDOW_TEXT);
            font.draw(g,row.name,textX+font.width(row.prefix),top+1.5f,UiShapes.WINDOW_TEXT);
            if(row.status.color!=0) UiShapes.box(g,rowX+width-9,top+3.5f,4.5f,4.5f,2.25f,row.status.color,0);
            }
            top+=11*entry.amount+.5f;
        }
        }
        HudLayout.bounds("staffOnline",x,y,width,height);
        }
    }
    private static void command(Minecraft mc,String[] args) {
        if(mc.player==null) return;
        String action=args.length>1?args[1].toLowerCase(Locale.ROOT):"";
        if(action.equals("list")) {
            notice(mc,names.isEmpty()?"Staff list is empty!":"Staff list: "+String.join(", ",names));
            return;
        }
        Set<String> changed=new LinkedHashSet<>(names);
        String response="Staff list cleared!";
        if(action.equals("clear")) changed.clear();
        else if(args.length==3 && NAME.matcher(args[2]).matches()) {
            if(action.equals("add")) {
                if(!changed.add(args[2])) {notice(mc,"Staff member '"+args[2]+"' already added!");return;}
                response="Staff member '"+args[2]+"' added!";
            }
            else if(action.equals("remove") || action.equals("del")) {
                if(!changed.remove(args[2])) {notice(mc,"Staff member '"+args[2]+"' not found!");return;}
                response="Staff member '"+args[2]+"' deleted!";
            }
            else {usage(mc);return;}
        } else {usage(mc);return;}
        if(!readable) {notice(mc,"Could not read staff list");return;}
        try {
            Files.createDirectories(FILE.getParent());
            Path temp=Files.createTempFile(FILE.getParent(),"mardexx-staff-",".tmp");
            try {
                Files.writeString(temp,new GsonBuilder().setPrettyPrinting().create().toJson(changed));
                try {Files.move(temp,FILE,StandardCopyOption.REPLACE_EXISTING,StandardCopyOption.ATOMIC_MOVE);}
                catch(AtomicMoveNotSupportedException ex) {Files.move(temp,FILE,StandardCopyOption.REPLACE_EXISTING);}
            } finally {Files.deleteIfExists(temp);}
        } catch(IOException ex) {
            org.slf4j.LoggerFactory.getLogger(ua.mardexx.retard.ClientBrand.NAME).warn("Could not save custom staff list",ex);
            notice(mc,"Could not save staff list");return;
        }
        names.clear();names.addAll(changed);nextUpdate=0;
        notice(mc,response);
    }
    private static void usage(Minecraft mc) {notice(mc,".staff add <name> | .staff remove <name> | .staff list | .staff clear");}
    private static void notice(Minecraft mc,String text) {mc.gui.getChat().addMessage(Component.literal(text));}
    private StaffOnline() {}
}
