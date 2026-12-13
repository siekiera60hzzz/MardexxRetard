package ua.mardexx.retard.verification;

import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.*;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.world.BossEvent;
import net.minecraft.world.effect.*;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.CustomData;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.player.FuntimeHelper;
import ua.mardexx.retard.player.InventoryUse;
import static ua.mardexx.retard.verification.CombatCheck.*;

/** Use packets plus real server consumption and inventory restoration. */
final class FuntimeHelperCheck {
    private static int tick,stage,at,uses,before;
    private static Item lastUsed;
    private static volatile int selected,snow3,snow12;
    private static volatile boolean sword;
    private static ServerBossEvent pvp;
    private record Use(Item item,float pitch,int tick) {}
    private static final java.util.List<Use> sequence=new java.util.ArrayList<>();
    private static volatile int arrows;
    private static Modules.Option option(String key)throws Exception { return (Modules.Option)((Map<?,?>)get(Modules.get("FuntimeHelper"),"settings")).get(key); }
    private static void on(String key,boolean value)throws Exception {var o=option(key);if(o.enabled()!=value)o.next(1);}
    private static void advance(){stage++;at=tick;}
    private static ItemStack tagged(Item item,String id,int count) {
        var stack=new ItemStack(item,count);var tag=new CompoundTag();tag.putString("don-item",id);stack.set(DataComponents.CUSTOM_DATA,CustomData.of(tag));return stack;
    }
    static void packet(Packet<?> packet) {
        var mc=Minecraft.getInstance();
        if(System.getProperty("mardexx.verification.focus","").equals("funtime") && mc.player!=null && packet instanceof ServerboundUseItemPacket use) {
            uses++;lastUsed=mc.player.getItemInHand(use.getHand()).getItem();
            sequence.add(new Use(lastUsed,use.getXRot(),tick));
        }
    }
    private static void press(Minecraft mc){FuntimeHelper.input(mc,75,org.lwjgl.glfw.GLFW.GLFW_PRESS);}
    static boolean tick(Minecraft mc)throws Exception {
        tick++;
        if(tick>450)throw new AssertionError("FuntimeHelper timeout at stage "+stage);
        if(stage==0) {
            enabled(false);
            if(!Modules.get("FuntimeHelper").enabled())Modules.get("FuntimeHelper").toggle();
            on("autoUseGodAuraOnNegativeEffects",false);on("autoUseDisorientation",false);on("useLegit",false);
            option("freezeball").setKey(75);
            check(!FuntimeHelper.SpecialItem.FREEZEBALL.matches(new ItemStack(Items.SNOWBALL)),"Plain snowball is not mistaken for FunTime item");
            check(FuntimeHelper.SpecialItem.FREEZEBALL.matches(tagged(Items.SNOWBALL,"freezeball",8)),"FunTime item is matched by original don-item identifier");
            check(!FuntimeHelper.SpecialItem.TRAP.matches(tagged(Items.SNOWBALL,"trap",8)),"Correct tag with wrong base item is rejected");
            var named=new ItemStack(Items.NETHERITE_SCRAP);named.set(DataComponents.CUSTOM_NAME,Component.literal("Трапка"));
            check(FuntimeHelper.SpecialItem.TRAP.matches(named),"Original Russian custom name also identifies item");
            var spooky=new ItemStack(Items.PHANTOM_MEMBRANE);var tag=new CompoundTag();tag.putBoolean("spooky-item",true);spooky.set(DataComponents.CUSTOM_DATA,CustomData.of(tag));
            check(FuntimeHelper.SpecialItem.GODS_AURA.matches(spooky),"Original spooky-item boolean is supported");
            mc.getSingleplayerServer().execute(()->{
                var p=mc.getSingleplayerServer().getPlayerList().getPlayers().getFirst();
                p.getInventory().clearContent();p.getInventory().setSelectedSlot(0);p.getInventory().setItem(0,new ItemStack(Items.DIAMOND_SWORD));
                p.getInventory().setItem(3,tagged(Items.SNOWBALL,"freezeball",8));p.inventoryMenu.broadcastChanges();
            });advance();
        } else if(stage==1 && tick-at>=15) {before=uses;press(mc);advance();}
        else if(stage==2 && tick-at>=8) {
            check(snow3==7 && selected==0 && sword,"Hotbar helper uses snowball on server and restores sword slot");
            check(uses==before+1,"One bind sends exactly one use packet");
            mc.getSingleplayerServer().execute(()->{
                var p=mc.getSingleplayerServer().getPlayerList().getPlayers().getFirst();p.getInventory().setItem(3,ItemStack.EMPTY);
                p.getInventory().setItem(12,tagged(Items.SNOWBALL,"freezeball",8));p.inventoryMenu.broadcastChanges();
            });advance();
        } else if(stage==3 && tick-at>=12) {press(mc);advance();}
        else if(stage==4 && tick-at>=8) {
            check(snow12==7 && sword && selected==0,"Inventory helper restores both item positions after server consumption");
            on("useLegit",true);before=uses;press(mc);
            check(uses==before,"Legit helper delays use until next tick");
            check(!InventoryUse.use(mc,s->s.is(Items.SNOWBALL),true,()->{}),"Overlapping helper transaction is rejected");advance();
        } else if(stage==5 && tick-at>=6) {
            check(snow12==6 && sword && selected==0,"Legit use restores inventory after original four-tick delay");
            check(uses==before+1,"Legit transaction uses once without duplicate packets");
            Modules.get("FuntimeHelper").toggle();before=uses;press(mc);advance();
        } else if(stage==6 && tick-at>=8) {
            check(uses==before && snow12==6,"Disabled helper ignores item bind");Modules.get("FuntimeHelper").toggle();on("useLegit",false);
            mc.getSingleplayerServer().execute(()->{
                var p=mc.getSingleplayerServer().getPlayerList().getPlayers().getFirst();p.setHealth(13);
                p.getInventory().setItem(4,tagged(Items.ENDER_EYE,"desorientation",1));p.getInventory().setItem(5,tagged(Items.PHANTOM_MEMBRANE,"godsaura",1));p.inventoryMenu.broadcastChanges();
            });on("autoUseDisorientation",true);on("onlyInPvpMode",true);before=uses;advance();
        } else if(stage==7 && tick-at>=20) {
            check(mc.player.getHealth()<=14 && uses==before,"Health auto-use respects PvP-only gate before boss bar");
            pvp=new ServerBossEvent(Component.literal("PvP 30"),BossEvent.BossBarColor.RED,BossEvent.BossBarOverlay.PROGRESS);
            mc.getSingleplayerServer().execute(()->mc.getSingleplayerServer().getPlayerList().getPlayers().getFirst().connection.send(ClientboundBossEventPacket.createAddPacket(pvp)));
            advance();
        } else if(stage==8 && tick-at>=15) {
            check(uses>before && lastUsed==Items.ENDER_EYE,"PvP boss packet opens original low-health disorientation gate");
            on("autoUseDisorientation",false);on("autoUseGodAuraOnNegativeEffects",true);
            mc.getSingleplayerServer().execute(()->{
                var p=mc.getSingleplayerServer().getPlayerList().getPlayers().getFirst();p.addEffect(new MobEffectInstance(MobEffects.SLOWNESS,400));
            });before=uses;advance();
        } else if(stage==9 && tick-at>=18) {
            check(uses==before,"God aura does not trigger from slowness alone");
            mc.getSingleplayerServer().execute(()->mc.getSingleplayerServer().getPlayerList().getPlayers().getFirst().addEffect(new MobEffectInstance(MobEffects.WITHER,400)));advance();
        } else if(stage==10 && tick-at>=18) {
            check(uses>before && lastUsed==Items.PHANTOM_MEMBRANE,"God aura reacts to concurrent lasting slowness and wither effects");
            on("autoUseGodAuraOnNegativeEffects",false);option("stratumTrapKey").setKey(76);option("crossbowShot").setKey(77);
            mc.getSingleplayerServer().execute(()->{
                var p=mc.getSingleplayerServer().getPlayerList().getPlayers().getFirst();p.removeAllEffects();
                p.getInventory().setItem(6,tagged(Items.DRIED_KELP,"stratum",8));p.getInventory().setItem(7,tagged(Items.NETHERITE_SCRAP,"trap",1));p.inventoryMenu.broadcastChanges();
            });advance();
        } else if(stage==11 && tick-at>=15) {
            sequence.clear();mc.player.setYRot(31);mc.player.setXRot(9);
            FuntimeHelper.input(mc,76,org.lwjgl.glfw.GLFW.GLFW_PRESS);advance();
        } else if(stage==12 && tick-at>=14) {
            check(sequence.size()==2 && sequence.get(0).item==Items.DRIED_KELP && sequence.get(1).item==Items.NETHERITE_SCRAP,"Combination uses stratum first and trap second");
            check(sequence.stream().allMatch(u->u.pitch==90),"Combination use packets carry the original downward rotation");
            check(sequence.get(1).tick-sequence.get(0).tick==1,"Trap follows stratum one player tick later");
            check(mc.player.getYRot()==31 && mc.player.getXRot()==9,"Combination preserves visible camera while turning the silent head");
            mc.getSingleplayerServer().execute(()->{
                var p=mc.getSingleplayerServer().getPlayerList().getPlayers().getFirst();var crossbow=new ItemStack(Items.CROSSBOW);
                crossbow.set(DataComponents.CHARGED_PROJECTILES,net.minecraft.world.item.component.ChargedProjectiles.of(new ItemStack(Items.ARROW)));
                p.getInventory().setItem(8,crossbow);p.inventoryMenu.broadcastChanges();
            });advance();
        } else if(stage==13 && tick-at>=12) {before=uses;FuntimeHelper.input(mc,77,org.lwjgl.glfw.GLFW.GLFW_PRESS);advance();}
        else if(stage==14 && tick-at>=12) {
            check(uses==before+1 && lastUsed==Items.CROSSBOW && arrows>0,"Charged crossbow bind fires a real server arrow");
            check(selected==0 && sword,"Crossbow bind restores the previous sword slot");
            Modules.get("FuntimeHelper").toggle();System.out.println("FUNTIME_HELPER_TEST_COMPLETE");result("PASS");mc.stop();return true;
        }
        mc.getSingleplayerServer().execute(()->{
            var p=mc.getSingleplayerServer().getPlayerList().getPlayers().getFirst();selected=p.getInventory().getSelectedSlot();
            snow3=p.getInventory().getItem(3).getCount();snow12=p.getInventory().getItem(12).getCount();sword=p.getInventory().getItem(0).is(Items.DIAMOND_SWORD);
            arrows=p.level().getEntitiesOfClass(net.minecraft.world.entity.projectile.arrow.AbstractArrow.class,p.getBoundingBox().inflate(150)).size();
        });
        return false;
    }
    private FuntimeHelperCheck() {}
}
