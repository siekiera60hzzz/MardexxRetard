package ua.mardexx.retard.verification;

import java.util.Map;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.*;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.server.level.ServerPlayer;
import ua.mardexx.retard.Modules;
import static ua.mardexx.retard.verification.CombatCheck.*;

final class AutoTotemCheck {
    private static int tick,stage,at;
    private static volatile ItemStack off=ItemStack.EMPTY,normal=ItemStack.EMPTY,enchanted=ItemStack.EMPTY;
    private static volatile boolean alive;
    private static volatile int uses;
    private static volatile EndCrystal crystal;
    private static boolean configured;
    private static Modules.Option option(String key)throws Exception {return (Modules.Option)((Map<?,?>)get(Modules.get("AutoTotem"),"settings")).get(key);}
    private static void server(Minecraft mc,Consumer<ServerPlayer> action){mc.getSingleplayerServer().execute(()->action.accept(mc.getSingleplayerServer().getPlayerList().getPlayers().getFirst()));}
    private static void advance(){stage++;at=tick;}
    static boolean tick(Minecraft mc)throws Exception {
        tick++;
        if(tick>900)throw new AssertionError("AutoTotem test timeout at "+stage);
        if(!configured) {
            configured=true;enabled(false);
            if(Modules.get("AutoSwap").enabled())Modules.get("AutoSwap").toggle();
            if(Modules.get("AutoTotem").enabled())Modules.get("AutoTotem").toggle();
            option("health").setFraction((4-1)/19d);
            if(!option("dontTakeTotemIfOrbInOffhand").enabled())option("dontTakeTotemIfOrbInOffhand").next(1);
            if(option("dontTakeTotemWhenEating").enabled())option("dontTakeTotemWhenEating").next(1);
            server(mc,p->{
                p.getInventory().clearContent();p.removeAllEffects();p.setHealth(20);
                p.setItemSlot(EquipmentSlot.OFFHAND,new ItemStack(Items.SHIELD));
                for(int slot=12;slot<=14;slot++)p.getInventory().setItem(slot,new ItemStack(Items.TOTEM_OF_UNDYING));
                var special=new ItemStack(Items.TOTEM_OF_UNDYING);special.enchant(p.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.UNBREAKING),1);
                p.getInventory().setItem(4,special);p.inventoryMenu.broadcastChanges();
            });return false;
        }
        if(stage==0 && tick>=25) {
            check(off.is(Items.SHIELD),"AutoTotem starts with original offhand shield");Modules.get("AutoTotem").toggle();
            server(mc,p->p.setHealth(4));advance();
        } else if(stage==1 && tick-at>=10) {
            check(off.is(Items.SHIELD),"Health exactly equal to threshold does not trigger source strict comparison");server(mc,p->p.setHealth(3));advance();
        } else if(stage==2 && tick-at>=10) {
            check(off.is(Items.TOTEM_OF_UNDYING) && !off.isEnchanted(),"Low health equips ordinary totem before enchanted one");
            check(enchanted.is(Items.TOTEM_OF_UNDYING) && enchanted.isEnchanted(),"Enchanted reserve remains untouched");
            check(normal.is(Items.SHIELD),"Replaced shield remains in the saved inventory slot");
            server(mc,p->p.setHealth(20));advance();
        } else if(stage==3 && tick-at==5) {
            check(off.is(Items.TOTEM_OF_UNDYING),"AutoTotem retains original twenty-tick swap cooldown");
        } else if(stage==3 && tick-at>=28) {
            check(off.is(Items.SHIELD) && normal.is(Items.TOTEM_OF_UNDYING),"Recovery returns original offhand item and keeps totems: off="+off+", slot="+normal+", hp="+mc.player.getHealth()+", saved="+get(ua.mardexx.retard.combat.AutoTotem.class,"savedSlot")+", wait="+get(ua.mardexx.retard.combat.AutoTotem.class,"cooldown"));
            server(mc,p->{p.setItemSlot(EquipmentSlot.CHEST,new ItemStack(Items.ELYTRA));p.setHealth(8);});advance();
        } else if(stage==4 && tick-at>=12) {
            check(off.is(Items.TOTEM_OF_UNDYING),"Equipped elytra uses the separate ten-health threshold");
            server(mc,p->{p.setItemSlot(EquipmentSlot.CHEST,ItemStack.EMPTY);p.setHealth(20);});advance();
        } else if(stage==5 && tick-at>=30) {
            check(off.is(Items.SHIELD),"Removing elytra and recovering returns saved shield");
            server(mc,p->{p.setItemSlot(EquipmentSlot.OFFHAND,new ItemStack(Items.PLAYER_HEAD));p.inventoryMenu.broadcastChanges();});advance();
        } else if(stage==6 && tick-at>=12) {
            check(off.is(Items.PLAYER_HEAD) && mc.player.getOffhandItem().is(Items.PLAYER_HEAD),"Orb equipment synchronized before the crystal spawns");
            server(mc,p->{crystal=EntityType.END_CRYSTAL.create(p.level(),EntitySpawnReason.COMMAND);crystal.setPos(p.getX()+2,p.getY(),p.getZ());p.level().addFreshEntity(crystal);});stage=10;at=tick;
        } else if(stage==10 && tick-at>=12) {
            check(off.is(Items.PLAYER_HEAD),"Orb setting suppresses nearby-crystal trigger with block item in offhand");
            option("dontTakeTotemIfOrbInOffhand").next(1);stage=7;at=tick;
        } else if(stage==7 && tick-at>=12) {
            check(off.is(Items.TOTEM_OF_UNDYING),"Nearby crystal equips totem when orb suppression is disabled");
            server(mc,p->{p.setHealth(3);p.hurtServer(p.level(),p.damageSources().generic(),100);uses=p.getStats().getValue(net.minecraft.stats.Stats.ITEM_USED.get(Items.TOTEM_OF_UNDYING));});advance();
        } else if(stage==8 && tick-at>=12) {
            check(alive && uses>=1,"Real lethal server damage consumes totem and keeps player alive");
            check(off.is(Items.TOTEM_OF_UNDYING),"Totem-pop event immediately refills offhand during continuing danger");
            check(normal.is(Items.PLAYER_HEAD),"Refill preserves the originally displaced orb slot");
            server(mc,p->{crystal.discard();p.removeAllEffects();p.setHealth(20);});advance();
        } else if(stage==9 && tick-at>=135) {
            check(off.is(Items.PLAYER_HEAD),"After crystal danger ends, original item returns after 120-tick cooldown");
            Modules.get("AutoTotem").toggle();
            System.out.println("AUTO_TOTEM_TEST_COMPLETE");result("PASS");mc.stop();return true;
        }
        server(mc,p->{off=p.getOffhandItem().copy();normal=p.getInventory().getItem(12).copy();enchanted=p.getInventory().getItem(4).copy();alive=p.isAlive();});
        return false;
    }
    private AutoTotemCheck() {}
}
