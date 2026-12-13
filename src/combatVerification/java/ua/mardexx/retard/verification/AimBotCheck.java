package ua.mardexx.retard.verification;

import java.util.*;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.server.level.*;
import net.minecraft.server.network.*;
import net.minecraft.network.*;
import net.minecraft.network.protocol.*;
import net.minecraft.network.protocol.game.*;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.*;
import net.minecraft.world.item.*;
import net.minecraft.world.level.GameType;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.combat.AimBot;
import static ua.mardexx.retard.verification.CombatCheck.*;

final class AimBotCheck {
    private static int tick,stage,at;
    private static volatile ServerPlayer dummy;
    private static volatile float hitDamage;
    private static int releaseTick=-1,requestedAt;
    private static float sentYaw=Float.NaN;
    private static float releaseYaw;
    private static boolean initialized;
    static void packet(Packet<?> packet) {
        if(packet instanceof ServerboundMovePlayerPacket move && move.hasRotation())sentYaw=move.getYRot(0);
        if(packet instanceof ServerboundPlayerActionPacket action && action.getAction()==ServerboundPlayerActionPacket.Action.RELEASE_USE_ITEM){releaseTick=tick;releaseYaw=sentYaw;}
    }
    static boolean tick(Minecraft mc)throws Exception {
        tick++;
        if(tick>500)throw new AssertionError("AimBot timeout at "+stage+" dummy="+(dummy==null?null:mc.level.getEntity(dummy.getId())));
        if(!initialized) {
            initialized=true;enabled(false);
            for(String module:List.of("AutoSwap","AutoTotem"))if(Modules.get(module).enabled())Modules.get(module).toggle();
            if(!Modules.get("AimBot").enabled())Modules.get("AimBot").toggle();
            ServerLivingEntityEvents.AFTER_DAMAGE.register((entity,source,base,taken,blocked)->{if(entity==dummy && source.getDirectEntity() instanceof net.minecraft.world.entity.projectile.arrow.AbstractArrow)hitDamage=base;});
            mc.getSingleplayerServer().execute(()->{
                var server=mc.getSingleplayerServer();var shooter=server.getPlayerList().getPlayers().getFirst();var level=shooter.level();
                for(var mob:level.getEntitiesOfClass(net.minecraft.world.entity.Mob.class,shooter.getBoundingBox().inflate(20)))mob.discard();
                shooter.getInventory().clearContent();shooter.getInventory().setItem(0,new ItemStack(Items.BOW));shooter.getInventory().setItem(1,new ItemStack(Items.ARROW,64));shooter.getInventory().setSelectedSlot(0);shooter.inventoryMenu.broadcastChanges();
                var profile=new com.mojang.authlib.GameProfile(UUID.randomUUID(),"AimBotDummy");
                dummy=new ServerPlayer(server,level,profile,ClientInformation.createDefault());
                dummy.connection=new ServerGamePacketListenerImpl(server,new Connection(PacketFlow.SERVERBOUND),dummy,CommonListenerCookie.createInitial(profile,false));
                dummy.connection.handleAcceptPlayerLoad(new ServerboundPlayerLoadedPacket());
                dummy.setGameMode(GameType.SURVIVAL);dummy.setNoGravity(true);dummy.setPos(1000,100,1010);
                shooter.connection.send(ClientboundPlayerInfoUpdatePacket.createPlayerInitializing(List.of(dummy)));level.addNewPlayer(dummy);
            });return false;
        }
        if(stage==0 && tick>=30 && dummy!=null && mc.level.getEntity(dummy.getId())!=null) {
            check(mc.level.getEntity(dummy.getId()) instanceof net.minecraft.world.entity.player.Player,"AimBot sees a real tracked server-player target");
            check(mc.player.getMainHandItem().is(Items.BOW),"Bow and arrows synchronized to shooter");
            mc.player.setYRot(90);mc.player.setXRot(0);mc.options.keyUse.setDown(true);mc.gameMode.useItem(mc.player,InteractionHand.MAIN_HAND);stage=1;at=tick;
        } else if(stage==1 && tick-at>=22) {
            check(mc.player.getTicksUsingItem()>=20,"Bow is actually charged before release");
            requestedAt=tick;mc.options.keyUse.setDown(false);mc.gameMode.releaseUsingItem(mc.player);
            check(mc.player.isUsingItem() && releaseTick<0,"AimBot intercepts release and keeps bow charged for aiming");stage=2;at=tick;
        } else if(stage==2 && tick-at>=12) {
            // Fixture counter advances at END_CLIENT_TICK; release runs at the start
            // of the second intervening player tick, before that counter advances.
            check(releaseTick-requestedAt>=1 && releaseTick-requestedAt<=2,"Shot releases during the second player tick after request: "+(releaseTick-requestedAt+1));
            check(!mc.player.isUsingItem(),"Bow is released once the aim has been sent");
            check(hitDamage>0,"Aimed arrow deals real server damage to target player: "+hitDamage);
            check(mc.player.getYRot()==90 && mc.player.getXRot()==0,"Silent projectile aim preserves camera direction");
            check(!Float.isNaN(sentYaw),"Projectile aim travels through normal movement packets");
            check(Math.abs(net.minecraft.util.Mth.wrapDegrees(releaseYaw))<1,"Server received target yaw before release, rather than camera yaw");
            mc.options.keyUse.setDown(true);mc.gameMode.useItem(mc.player,InteractionHand.MAIN_HAND);stage=3;at=tick;
        } else if(stage==3 && tick-at>=3) {
            int earlier=releaseTick;mc.options.keyUse.setDown(false);mc.gameMode.releaseUsingItem(mc.player);
            check(!mc.player.isUsingItem() && releaseTick!=earlier,"Undercharged bow keeps ordinary release behavior");
            mc.getSingleplayerServer().execute(()->{
                dummy.setHealth(20);dummy.invulnerableTime=0;
                var p=mc.getSingleplayerServer().getPlayerList().getPlayers().getFirst();p.getInventory().setItem(0,new ItemStack(Items.TRIDENT));p.inventoryMenu.broadcastChanges();
            });hitDamage=0;stage=4;at=tick;
        } else if(stage==4 && tick-at>=20) {
            check(mc.player.getMainHandItem().is(Items.TRIDENT),"Trident synchronized before charge");
            mc.options.keyUse.setDown(true);mc.gameMode.useItem(mc.player,InteractionHand.MAIN_HAND);stage=5;at=tick;
        } else if(stage==5 && tick-at>=12) {
            requestedAt=tick;releaseTick=-1;mc.options.keyUse.setDown(false);mc.gameMode.releaseUsingItem(mc.player);
            check(mc.player.isUsingItem(),"Charged trident follows the same delayed-aim path");stage=6;at=tick;
        } else if(stage==6 && tick-at>=15) {
            check(releaseTick-requestedAt>=1 && releaseTick-requestedAt<=2,"Trident releases on the second player tick");
            check(hitDamage>0,"Aimed trident deals real damage to server player: "+hitDamage);
            mc.getSingleplayerServer().execute(()->{var p=mc.getSingleplayerServer().getPlayerList().getPlayers().getFirst();p.getInventory().setItem(0,new ItemStack(Items.BOW));p.inventoryMenu.broadcastChanges();});
            option("distance").setFraction(0);stage=7;at=tick;
        } else if(stage==7 && tick-at>=15) {
            mc.options.keyUse.setDown(true);mc.gameMode.useItem(mc.player,InteractionHand.MAIN_HAND);stage=8;at=tick;
        } else if(stage==8 && tick-at>=22) {
            int earlier=releaseTick;mc.options.keyUse.setDown(false);mc.gameMode.releaseUsingItem(mc.player);
            check(!mc.player.isUsingItem() && releaseTick!=earlier,"Out-of-range player does not intercept normal bow release");
            option("distance").setFraction((30-2)/88d);option("fov").setFraction(0);stage=9;at=tick;
        } else if(stage==9 && tick-at>=15) {
            mc.player.setYRot(90);mc.player.setXRot(0);mc.options.keyUse.setDown(true);mc.gameMode.useItem(mc.player,InteractionHand.MAIN_HAND);stage=10;at=tick;
        } else if(stage==10 && tick-at>=22) {
            int earlier=releaseTick;mc.options.keyUse.setDown(false);mc.gameMode.releaseUsingItem(mc.player);
            check(!mc.player.isUsingItem() && releaseTick!=earlier,"Player outside configured FOV does not intercept release");
            option("fov").setFraction(1);friend(true);stage=11;at=tick;
        } else if(stage==11 && tick-at>=15) {
            mc.options.keyUse.setDown(true);mc.gameMode.useItem(mc.player,InteractionHand.MAIN_HAND);stage=12;at=tick;
        } else if(stage==12 && tick-at>=22) {
            int earlier=releaseTick;mc.options.keyUse.setDown(false);mc.gameMode.releaseUsingItem(mc.player);
            check(!mc.player.isUsingItem() && releaseTick!=earlier,"Friend is excluded from AimBot target selection");
            friend(false);if(Modules.get("AimBot").enabled())Modules.get("AimBot").toggle();
            mc.getSingleplayerServer().execute(()->dummy.discard());
            System.out.println("AIM_BOT_TEST_COMPLETE");result("PASS");mc.stop();return true;
        }
        return false;
    }
    private static Modules.Option option(String key)throws Exception{return (Modules.Option)((Map<?,?>)get(Modules.get("AimBot"),"settings")).get(key);}
    private static void friend(boolean added)throws Exception {
        var list=get(Class.forName("ua.mardexx.retard.friends.FriendFeatures"),"friends");
        var change=list.getClass().getDeclaredMethod("change",String.class,boolean.class);change.setAccessible(true);change.invoke(list,"AimBotDummy",added);
    }
    private AimBotCheck() {}
}
