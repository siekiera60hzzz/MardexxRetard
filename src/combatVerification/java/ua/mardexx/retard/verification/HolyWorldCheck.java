package ua.mardexx.retard.verification;

import java.util.*;
import net.minecraft.client.Minecraft;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.phys.Vec3;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.player.*;
import static ua.mardexx.retard.verification.CombatCheck.*;

final class HolyWorldCheck {
    private static int tick,stage,at,uses;
    private static volatile int selected,count3,count12;
    private static volatile boolean sword;
    private static Item lastUsed;
    private static Modules.Option option(String key)throws Exception{return (Modules.Option)((Map<?,?>)get(Modules.get("HolyWorldHelper"),"settings")).get(key);}
    private static void on(String key,boolean value)throws Exception{var o=option(key);if(o.enabled()!=value)o.next(1);}
    private static ItemStack tagged(Item item,String key,String value,int count){var stack=new ItemStack(item,count);var tag=new CompoundTag();tag.putString(key,value);stack.set(DataComponents.CUSTOM_DATA,CustomData.of(tag));return stack;}
    private static void server(Minecraft mc,java.util.function.Consumer<net.minecraft.server.level.ServerPlayer> action){mc.getSingleplayerServer().execute(()->action.accept(mc.getSingleplayerServer().getPlayerList().getPlayers().getFirst()));}
    private static void advance(){stage++;at=tick;}
    static void packet(Packet<?> packet){var mc=Minecraft.getInstance();if(System.getProperty("mardexx.verification.focus","").equals("holyworld") && packet instanceof ServerboundUseItemPacket use && mc.player!=null){uses++;lastUsed=mc.player.getItemInHand(use.getHand()).getItem();}}
    private static void press(Minecraft mc){HolyWorldHelper.input(mc,75,org.lwjgl.glfw.GLFW.GLFW_PRESS);}
    static boolean tick(Minecraft mc)throws Exception {
        tick++;if(tick>500)throw new AssertionError("HolyWorld timeout at "+stage);
        if(stage==0){
            enabled(false);if(!Modules.get("HolyWorldHelper").enabled())Modules.get("HolyWorldHelper").toggle();
            option("snowball").setKey(75);on("onlyFromHotbar",false);on("showMillZone",true);on("autoPoint",true);
            var types=HolyWorldHelper.SpecialItem.values();
            Item[] items={Items.POPPED_CHORUS_FRUIT,Items.PRISMARINE_SHARD,Items.FIREWORK_STAR,Items.FIRE_CHARGE,Items.NETHER_STAR,Items.SNOWBALL};
            String[] tags={"pyrotechnic-item","pyrotechnic-item","pyrotechnic-item","kringeItems","pyrotechnic-item","kringeItems"};
            String[] ids={"ALTERNATIVE_TRAP","EXPLOSIVE_TRAP","FAREWELL_HUM","ExplosiveStuff","STUN_STAR","SnowBall"};
            for(int i=0;i<types.length;i++)check(types[i].matches(tagged(items[i],tags[i],ids[i],1)),"Original HolyWorld item identifier: "+types[i]);
            check(!HolyWorldHelper.SpecialItem.SNOWBALL.matches(new ItemStack(Items.SNOWBALL)),"Ordinary snowballs are excluded");
            check(!HolyWorldHelper.SpecialItem.MILL.matches(tagged(Items.SNOWBALL,"pyrotechnic-item","STUN_STAR",1)),"Matching service tag cannot override wrong base item");
            var nested=new ItemStack(Items.SNOWBALL);var tag=new CompoundTag();var value=new CompoundTag();value.putString("type","SnowBall");tag.put("kringeItems",value);nested.set(DataComponents.CUSTOM_DATA,CustomData.of(tag));
            check(HolyWorldHelper.SpecialItem.SNOWBALL.matches(nested),"Nested service tag matches its serialized value as in iH");
            var named=new ItemStack(Items.NETHER_STAR);named.set(DataComponents.CUSTOM_NAME,Component.literal("  Стан  "));
            check(HolyWorldHelper.SpecialItem.MILL.matches(named),"Original trimmed Russian item name is supported");
            server(mc,p->{p.getInventory().clearContent();p.getInventory().setSelectedSlot(0);p.getInventory().setItem(0,new ItemStack(Items.DIAMOND_SWORD));p.getInventory().setItem(3,tagged(Items.SNOWBALL,"kringeItems","SnowBall",8));p.inventoryMenu.broadcastChanges();});advance();
        }else if(stage==1 && tick-at>=14){press(mc);advance();}
        else if(stage==2 && tick-at>=2){
            check(uses==1 && lastUsed==Items.SNOWBALL,"Hotbar bind sends one actual item-use packet");
            check(mc.player.getInventory().getSelectedSlot()==3,"Selected item remains visible before three-tick restoration");advance();
        }else if(stage==3 && tick-at>=7){
            check(count3==7 && selected==0 && sword,"Server consumes one hotbar snowball and restores selected sword");
            server(mc,p->{p.getInventory().setItem(3,ItemStack.EMPTY);p.getInventory().setItem(12,tagged(Items.SNOWBALL,"kringeItems","SnowBall",8));p.inventoryMenu.broadcastChanges();});on("onlyFromHotbar",true);advance();
        }else if(stage==4 && tick-at>=12){press(mc);advance();}
        else if(stage==5 && tick-at>=8){
            check(uses==1 && count12==8,"Hotbar-only option rejects matching inventory item");on("onlyFromHotbar",false);press(mc);advance();
        }else if(stage==6 && tick-at>=10){
            check(uses==2 && count12==7 && selected==0 && sword,"Inventory SWAP uses item and restores both item positions on server");
            var stack=mc.player.getInventory().getItem(12);mc.player.getCooldowns().addCooldown(stack,40);press(mc);advance();
        }else if(stage==7 && tick-at>=10){
            check(uses==2 && count12==7,"Active item cooldown suppresses use and slot changes");mc.player.getCooldowns().removeCooldown(mc.player.getCooldowns().getCooldownGroup(mc.player.getInventory().getItem(12)));
            Modules.get("HolyWorldHelper").toggle();press(mc);advance();
        }else if(stage==8 && tick-at>=8){
            check(uses==2,"Disabled HolyWorld helper ignores item bind");Modules.get("HolyWorldHelper").toggle();
            check(!HolyWorldHelper.showZone(mc),"Stun zone is absent while holding unrelated sword");
            server(mc,p->{p.getInventory().setItem(0,tagged(Items.NETHER_STAR,"pyrotechnic-item","STUN_STAR",1));p.inventoryMenu.broadcastChanges();});advance();
        }else if(stage==9 && tick-at>=12){
            check(HolyWorldHelper.showZone(mc),"Original stun item enables the world-render zone");
            server(mc,p->{p.sendSystemMessage(Component.literal("▍ Метеорит"));p.sendSystemMessage(Component.literal("Координаты: -250 72 410"));p.sendSystemMessage(Component.literal("▬"));});advance();
        }else if(stage==10 && tick-at>=15){
            check(FuntimeAnnouncements.waypoints().stream().anyMatch(p->p.name().equals("Meteorite") && p.position().equals(new Vec3(-250,72,410))),"Six-message HolyWorld announcement buffer creates coordinate waypoint");
            on("showMillZone",false);check(!HolyWorldHelper.showZone(mc),"Zone setting hides the render with a stun item still held");
            Modules.get("HolyWorldHelper").toggle();System.out.println("HOLYWORLD_HELPER_TEST_COMPLETE");result("PASS");mc.stop();return true;
        }
        server(mc,p->{selected=p.getInventory().getSelectedSlot();count3=p.getInventory().getItem(3).getCount();count12=p.getInventory().getItem(12).getCount();sword=p.getInventory().getItem(0).is(Items.DIAMOND_SWORD);});return false;
    }
    private HolyWorldCheck(){}
}
