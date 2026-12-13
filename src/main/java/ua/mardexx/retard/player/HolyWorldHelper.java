package ua.mardexx.retard.player;

import java.util.*;
import java.util.regex.Pattern;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.*;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.player.mixin.SlotSync;

/** Source HolyWorldHelper/iH/iQ/sd item bindings and three-tick return. */
public final class HolyWorldHelper {
    private static final Modules.Entry MODULE=Modules.implement("HolyWorldHelper");
    private static final Modules.Option AUTO_POINT=MODULE.bool("autoPoint","Auto waypoint",false);
    private static final Modules.Option HOTBAR=MODULE.bool("onlyFromHotbar","Hotbar only",false);
    public enum SpecialItem {
        TRAP("trap","Trap key","Trap","Трапка",Items.POPPED_CHORUS_FRUIT,"pyrotechnic-item","ALTERNATIVE_TRAP"),
        EXPLOSIVE_TRAP("explosiveTrap","Explosive Trap key","Explosive Trap","Взрывная трапка",Items.PRISMARINE_SHARD,"pyrotechnic-item","EXPLOSIVE_TRAP"),
        FAREWELL("farewell","Farewell Echo key","Farewell Echo","Прощальный гул",Items.FIREWORK_STAR,"pyrotechnic-item","FAREWELL_HUM"),
        EXPLOSIVE("explosive","Explosive Device key","Explosive Device","Взрывная штучка",Items.FIRE_CHARGE,"kringeItems","ExplosiveStuff"),
        MILL("mill","Stun key","Stun","Стан",Items.NETHER_STAR,"pyrotechnic-item","STUN_STAR"),
        SNOWBALL("snowball","Snowball key","Snowball","Ком снега",Items.SNOWBALL,"kringeItems","SnowBall");
        final String key,label,name,serverName,tag,id;final Item item;Modules.Option bind;
        SpecialItem(String key,String label,String name,String serverName,Item item,String tag,String id){this.key=key;this.label=label;this.name=name;this.serverName=serverName;this.item=item;this.tag=tag;this.id=id;}
        public boolean matches(ItemStack stack) {
            if(!stack.is(item))return false;
            var data=stack.get(DataComponents.CUSTOM_DATA);
            boolean tagged=data!=null && data.copyTag().contains(tag) && data.copyTag().get(tag).toString().contains(id);
            String display = stack.getHoverName().getString().trim();
            return tagged || display.contains(serverName) || display.contains(name);
        }
    }
    public static List<FuntimeHelper.BoundHotkey> boundHotkeys() {
        var list=new ArrayList<FuntimeHelper.BoundHotkey>(SpecialItem.values().length);
        for(var item:SpecialItem.values())list.add(new FuntimeHelper.BoundHotkey(item.name,item.bind,new ItemStack(item.item),item::matches));
        return list;
    }
    private static Modules.Option zone;
    private static LocalPlayer owner;
    private static SpecialItem requested;
    private static int requestedAt,source=-1,selected,usedAt,ticks;
    private static boolean inventory,used;
    private static final ArrayDeque<String> announcements=new ArrayDeque<>();
    private static final Pattern COORDINATES=Pattern.compile("Координаты:\\s*(-?\\d+)\\s+(-?\\d+)\\s+(-?\\d+)");
    private static final Pattern EVENT=Pattern.compile("▍\\s*(.*)");
    public static void init() {
        for(var item:SpecialItem.values())item.bind=MODULE.key(item.key,item.label,-1);
        zone=MODULE.bool("showMillZone","Show stun area",false);
        ClientTickEvents.START_CLIENT_TICK.register(HolyWorldHelper::tick);
        ClientPlayConnectionEvents.DISCONNECT.register((handler,mc)->{reset();announcements.clear();});
        ClientReceiveMessageEvents.GAME.register((message,overlay)->{if(!overlay)announcement(message.getString());});
        ua.mardexx.retard.ui.HolyWorldZone.init();
    }
    public static boolean showZone(Minecraft mc){return MODULE.enabled() && zone.enabled() && mc.player!=null && SpecialItem.MILL.matches(mc.player.getMainHandItem());}
    public static boolean input(Minecraft mc,int code,int action) {
        if(!MODULE.enabled() || mc.player==null || mc.screen!=null || action!=org.lwjgl.glfw.GLFW.GLFW_PRESS)return false;
        for(var item:SpecialItem.values())if(code==(int)item.bind.number()) {
            if(requested==null && source<0 && ready(mc)) {requested=item;owner=mc.player;requestedAt=ticks;}
            return true;
        }
        return false;
    }
    private static boolean ready(Minecraft mc){return mc.player!=null && mc.gameMode!=null && mc.player.isAlive() && mc.player.containerMenu==mc.player.inventoryMenu && mc.player.inventoryMenu.getCarried().isEmpty();}
    private static void tick(Minecraft mc) {
        ticks++;
        if(owner!=null && owner!=mc.player){reset();return;}
        if(requested==null)return;
        if(!ready(mc))return;
        if(!MODULE.enabled()) {restore(mc);return;}
        if(source<0) {
            var inv=mc.player.getInventory();
            for(int i=0;i<(HOTBAR.enabled()?9:36);i++)if(requested.matches(inv.getItem(i))){source=i;break;}
            if(source<0 || mc.player.getCooldowns().isOnCooldown(inv.getItem(source))){reset();return;}
            selected=inv.getSelectedSlot();inventory=source>=9;
            if(inventory)swap(mc);else inv.setSelectedSlot(source);
            sync(mc);
            if(inventory) {requestedAt=ticks;return;}
        }
        if(!used) {
            if(inventory && ticks<=requestedAt)return;
            if(requested.matches(mc.player.getMainHandItem())) {
                mc.gameMode.useItem(mc.player,InteractionHand.MAIN_HAND);mc.player.swing(InteractionHand.MAIN_HAND);
            }
            used=true;usedAt=ticks;
        } else if(ticks-usedAt>=3)restore(mc);
    }
    private static void restore(Minecraft mc){if(source>=0){if(inventory)swap(mc);mc.player.getInventory().setSelectedSlot(selected);sync(mc);}reset();}
    private static void swap(Minecraft mc){mc.gameMode.handleInventoryMouseClick(mc.player.inventoryMenu.containerId,source,selected,ClickType.SWAP,mc.player);}
    private static void sync(Minecraft mc){((SlotSync)mc.gameMode).mardexx$syncHand();}
    private static void reset(){owner=null;requested=null;source=-1;used=false;inventory=false;}
    private static void announcement(String text) {
        if(!MODULE.enabled() || !AUTO_POINT.enabled())return;
        if(announcements.size()==6)announcements.removeFirst();announcements.addLast(text);
        String block=String.join("\n",announcements).trim();if(!block.endsWith("▬"))return;
        var name=EVENT.matcher(block);if(!name.find())return;
        String label=FuntimeAnnouncements.title(name.group(1).trim());var coordinates=COORDINATES.matcher(block);
        try {
            if(coordinates.find())FuntimeAnnouncements.coordinateEvent(label,Integer.parseInt(coordinates.group(1)),Integer.parseInt(coordinates.group(2)),Integer.parseInt(coordinates.group(3)),"HolyWorldHelper");
            else FuntimeAnnouncements.namedEvent(label,"HolyWorldHelper");
        }catch(NumberFormatException ignored){}
        announcements.clear();
    }
    private HolyWorldHelper() {}
}
