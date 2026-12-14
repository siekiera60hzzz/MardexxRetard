package ua.mardexx.retard.ui;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import ua.mardexx.retard.Modules;

public final class MardexxHud {
    private record Field(String icon,String value) {}
    private static final DateTimeFormatter CLOCK=DateTimeFormatter.ofPattern("HH:mm:ss");
    private static final Modules.Entry MODULE=Modules.implement("Interface");
    public static float hudScale() {return 1;}
    public static float renderScale() {return 2f/Minecraft.getInstance().getWindow().getGuiScale()*hudScale();}
    private static final Modules.Option LOGO=MODULE.bool("windows.logo","Logo",true);
    private static final Modules.Option COMPACT=MODULE.bool("window.logo.logo","Compact logo",false);
    private static final Modules.Option LOGIN=MODULE.bool("window.logo.login","Username",true);
    private static final Modules.Option FPS=MODULE.bool("window.logo.fps","FPS",true);
    private static final Modules.Option TIME=MODULE.bool("window.logo.time","Time",true);
    private static final Modules.Option COORD=MODULE.bool("window.logo.coordinates","Coordinates",true);
    private static final Modules.Option PING=MODULE.bool("window.logo.ping","Ping",true);
    private static final Modules.Option TPS=MODULE.bool("window.logo.tps","TPS",true);
    private static final Modules.Option BPS=MODULE.bool("window.logo.bps","BPS",true);
    private static final Modules.Option TOTEMS=MODULE.bool("windows.totems","Totem counter",true);

    public static void init() {
        Themes.init();
        MODULE.action("openColorEditor","Open color editor",MardexxScreen::openThemes);
        MODULE.action("openConfigEditor","Open config editor",MardexxScreen::openConfigs);
        HudLayout.init();
        HudPanels.init();
        TargetInfo.init();
        StaffOnline.init();
        NotificationHud.init();
        ArmorHud.init();
        HudStyle.init();
        UiBlur.init();
        var order=List.of("armor","totems","targetInfo","adminOnline","notifications","delays","funtimeHolyWorldBinds","logo","funtimeEvents","mines","music","potions","inventory","hotkeys");
        MODULE.group("windows","Panels",MODULE.options().stream().filter(o->o.key().startsWith("windows."))
                .sorted(java.util.Comparator.comparingInt(o->order.indexOf(o.key().substring("windows.".length())))).toList());
        if(!MODULE.enabled()) MODULE.toggle();
        HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("mardexx","interface"),(g,delta)->{
            HudLayout.beginFrame();
            var mc=Minecraft.getInstance();
            if(!MODULE.enabled() || mc.player==null || mc.level==null || mc.options.hideGui) return;
            g.pose().pushMatrix();
            float scale=renderScale();
            g.pose().scale(scale,scale);
            if(LOGO.enabled()) logo(g,mc);
            HudPanels.render(g,mc);
            TargetInfo.render(g,mc);
            StaffOnline.render(g,mc);
            ArmorHud.render(g,mc);
            NotificationHud.render(g,mc);
            if(TOTEMS.enabled()) {
                int count=mc.player.getInventory().countItem(Items.TOTEM_OF_UNDYING);
                if(count>0) {
                    int x=(int)HudLayout.x("totems",g.guiWidth()/scale/2+16,36);
                    int y=(int)HudLayout.y("totems",g.guiHeight()/scale/2-8,16);
                    try(var panel=HudLayout.panel(g,"totems",x,y)) {
                    g.renderItem(new ItemStack(Items.TOTEM_OF_UNDYING),x,y);
                    UiFont.medium(14).draw(g,String.valueOf(count),x+18,y+8,0xffffffff);
                    HudLayout.bounds("totems",x,y,36,16);
                    }
                }
            }
            g.pose().popMatrix();
        });
        HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("mardexx","closing_gui"),(g,delta)->
                MardexxScreen.renderClosing(g,delta.getGameTimeDeltaPartialTick(false)));
    }

    private static void logo(GuiGraphics g,Minecraft mc) {
        var font=UiFont.medium(14);var icons=UiFont.icons(14);
        float x=HudLayout.x("logo",4,220),y=HudLayout.y("logo",4,29.5f);
        try(var panel=HudLayout.panel(g,"logo",x,y)) {
        String channel=ua.mardexx.retard.ClientBrand.NAME;
        float label=COMPACT.enabled()?-1:font.width(channel)+8;
        int background=HudStyle.background("logo");
        UiShapes.window(g,x,y,label+20,14,4,background,UiShapes.OUTLINE);
        if(!COMPACT.enabled()) separator(g,x+18.5f,y+3.5f);
        UiShapes.texturedRect(g,UiShapes.linearIcon("icons/mainmenu/brand-logo.png"),x+2,y,15,14,0xffffffff);
        if(!COMPACT.enabled()) font.animated(g,channel,x+22,y+2.5f,UiShapes.ACCENT);
        var top=new ArrayList<Field>();
        if(LOGIN.enabled()) top.add(new Field("W",mc.getUser().getName()));
        if(FPS.enabled()) top.add(new Field("X",mc.getFps()+" Fps"));
        if(TIME.enabled()) top.add(new Field("V",CLOCK.format(LocalTime.now())));
        float left=x+label+22;
        float total=0;
        for(var field:top) total+=font.width(field.value)+18;
        if(!top.isEmpty()) UiShapes.window(g,left,y,total+2,14,4,background,UiShapes.OUTLINE);
        for(int i=0;i<top.size();i++) {
            var field=top.get(i);
            if(i>0) separator(g,left+.5f,y+3.5f);
            icons.draw(g,field.icon,left+4,y+3.5f,UiShapes.ACCENT);
            font.draw(g,field.value,left+14,y+2.5f,UiShapes.LOGO_TEXT);
            left+=font.width(field.value)+18;
        }
        float topRight=left;
        var bottom=new ArrayList<Field>();
        var player=mc.player;
        if(COORD.enabled()) {
            var pos=player.blockPosition();bottom.add(new Field("F",pos.getX()+" "+pos.getY()+" "+pos.getZ()));
        }
        if(PING.enabled()) {
            var info=mc.getConnection()==null?null:mc.getConnection().getPlayerInfo(player.getUUID());
            bottom.add(new Field("Q",(info==null?0:info.getLatency())+" Ping"));
        }
        if(TPS.enabled()) bottom.add(new Field("$",String.format(Locale.ROOT,"%.1f Ticks",mc.level.tickRateManager().tickrate())));
        if(BPS.enabled()) {
            double speed=Math.hypot(player.getX()-player.xo,player.getZ()-player.zo)*20;
            bottom.add(new Field("@",Math.round(speed*2)/2f+" Bps"));
        }
        left=x;y+=15.5f;
        for(var field:bottom) {
            float w=font.width(field.value)+24;
            UiShapes.window(g,left,y,w,14,4,background,UiShapes.OUTLINE);
            icons.draw(g,field.icon,left+4,y+3.5f,UiShapes.ACCENT);
            separator(g,left+16.5f,y+3.5f);
            font.draw(g,field.value,left+20,y+2.5f,UiShapes.LOGO_TEXT);left+=w+2;
        }
        HudLayout.bounds("logo",x,y-15.5f,Math.max(topRight,left)-x,29.5f);
        }
    }
    private static void separator(GuiGraphics g,float x,float y) {
        UiShapes.divider(g,x,y,7,UiShapes.DIVIDER);

    }
    public static void setCombatTarget(net.minecraft.world.entity.LivingEntity target) {TargetInfo.target(target);}
    private MardexxHud() {}
}
