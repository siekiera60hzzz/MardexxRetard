package ua.mardexx.retard.verification;

import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.*;
import net.minecraft.world.item.*;
import net.minecraft.world.phys.Vec3;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.combat.*;
import static ua.mardexx.retard.verification.CombatCheck.*;

final class ElytraTargetCheck {
    private static int tick,stage,at,targetId,previousCount;
    private static volatile int count3,count12,selected,totalRockets;
    private static volatile boolean sword;
    private static float cameraYaw,cameraPitch;
    private static Modules.Option option(String key)throws Exception{return (Modules.Option)((Map<?,?>)get(Modules.get("ElytraTarget"),"settings")).get(key);}
    private static void server(Minecraft mc,java.util.function.Consumer<net.minecraft.server.level.ServerPlayer> action){mc.getSingleplayerServer().execute(()->action.accept(mc.getSingleplayerServer().getPlayerList().getPlayers().getFirst()));}
    private static void advance(){stage++;at=tick;}
    private static void rocket(Minecraft mc){ElytraTarget.onPress(mc,75);}
    static boolean tick(Minecraft mc)throws Exception {
        tick++;if(tick>350)throw new AssertionError("ElytraTarget timeout "+stage);
        if(stage==0){
            enabled(false);if(!Modules.get("ElytraTarget").enabled())Modules.get("ElytraTarget").toggle();
            option("useFirework").select("Disabled");option("key").setKey(75);
            server(mc,p->{p.getInventory().clearContent();p.getInventory().setSelectedSlot(0);p.getInventory().setItem(0,new ItemStack(Items.DIAMOND_SWORD));p.getInventory().setItem(3,new ItemStack(Items.FIREWORK_ROCKET,8));p.setItemSlot(EquipmentSlot.CHEST,new ItemStack(Items.ELYTRA));p.setNoGravity(true);p.teleportTo(1000,130,1000);p.setDeltaMovement(Vec3.ZERO);p.startFallFlying();p.inventoryMenu.broadcastChanges();
                var target=EntityType.PIG.create(p.level(),EntitySpawnReason.COMMAND);target.setNoAi(true);target.setNoGravity(true);target.setPos(1000,130,1025);targetId=target.getId();p.level().addFreshEntity(target);});advance();
        }else if(stage==1 && tick-at>=18){
            check(mc.player.isFallFlying() && mc.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA),"Real server equipment and flight flags reach client");
            cameraYaw=mc.player.getYRot();cameraPitch=mc.player.getXRot();
            on("targets.mobs",true);enabled(true);advance();
        }else if(stage==2 && tick-at>=8){
            check(AttackAura.target()!=null && AttackAura.target().getId()==targetId,"ElytraTarget extends real aura acquisition beyond ordinary attack distance");
            var rotation=get(AttackAura.class,"rotation");var yaw=rotation.getClass().getDeclaredMethod("yaw");var pitch=rotation.getClass().getDeclaredMethod("pitch");yaw.setAccessible(true);pitch.setAccessible(true);
            var eye=mc.player.getEyePosition();var bounds=AttackAura.target().getBoundingBox().deflate(.01);
            var point=new Vec3(Math.clamp(eye.x,bounds.minX,bounds.maxX),Math.clamp(eye.y,bounds.minY,bounds.maxY),Math.clamp(eye.z,bounds.minZ,bounds.maxZ)).subtract(eye);
            float expectedYaw=(float)Math.toDegrees(Math.atan2(point.z,point.x))-90,expectedPitch=(float)-Math.toDegrees(Math.atan2(point.y,Math.hypot(point.x,point.z)));
            check(Math.abs(net.minecraft.util.Mth.wrapDegrees((float)yaw.invoke(rotation)-expectedYaw))<2 && Math.abs((float)pitch.invoke(rotation)-expectedPitch)<2,"Actual silent flight rotation aims at distant target within original random spread");
            enabled(false);rocket(mc);advance();
        }else if(stage==3 && tick-at>=8){
            check(count3==8,"Disabled rocket mode does not use item on bind");option("useFirework").select("On key press");rocket(mc);advance();
        }else if(stage==4 && tick-at>=12){
            check(count3==7 && selected==0 && sword,"Hotbar rocket is consumed on server and selected sword is restored");
            server(mc,p->{p.getInventory().setItem(3,ItemStack.EMPTY);p.getInventory().setItem(12,new ItemStack(Items.FIREWORK_ROCKET,8));p.inventoryMenu.broadcastChanges();});advance();
        }else if(stage==5 && tick-at>=12){rocket(mc);advance();}
        else if(stage==6 && tick-at>=14){
            check(count12==7 && selected==0 && sword,"Inventory rocket SWAP completes original ten-tick item restoration");
            option("useFirework").select("Timed");enabled(true);advance();
        }else if(stage==7 && tick-at>=25){
            check(totalRockets<7,"Timed rocket mode consumes real server items while aura has flight target");
            previousCount=totalRockets;option("useFirework").select("Disabled");enabled(false);advance();
        }else if(stage==8 && tick-at>=12){
            check(selected==0 && sword && count12==previousCount,"Timed rocket inventory transaction restores before switching modes");
            option("useFirework").select("Automatic");enabled(true);advance();
        }else if(stage==9 && tick-at>=16){
            System.out.println("ELYTRA_AUTOMATIC total="+totalRockets+" before="+previousCount+" inventorySlot="+count12+" target="+(AttackAura.target()==null?null:AttackAura.target().getId())+" velocity="+mc.player.getDeltaMovement()+" flying="+mc.player.isFallFlying());
            check(totalRockets<previousCount,"Automatic rocket mode consumes server rockets across slots while inventory SWAP is pending");
            check(Math.abs(net.minecraft.util.Mth.wrapDegrees(mc.player.getYRot()-cameraYaw))<.001f && Math.abs(mc.player.getXRot()-cameraPitch)<.001f,"Elytra chase keeps the initial visible camera unchanged");
            option("useFirework").select("On key press");enabled(false);Modules.get("ElytraTarget").toggle();previousCount=totalRockets;rocket(mc);advance();
        }else if(stage==10 && tick-at>=12){
            check(totalRockets==previousCount && count12==previousCount,"Disabled ElytraTarget ignores rocket bind and pending inventory transaction restores");
            server(mc,p->{p.stopFallFlying();p.setNoGravity(false);p.teleportTo(1000,100,1000);});advance();
        }else if(stage==11 && tick-at>=12){
            check(!mc.player.isFallFlying(),"Verification finishes flight on the actual server");
            System.out.println("ELYTRA_TARGET_TEST_COMPLETE");result("PASS");mc.stop();return true;
        }
        if(stage<11){mc.player.setDeltaMovement(Vec3.ZERO);server(mc,p->{p.setDeltaMovement(Vec3.ZERO);p.startFallFlying();});}
        server(mc,p->{count3=p.getInventory().getItem(3).getCount();count12=p.getInventory().getItem(12).getCount();selected=p.getInventory().getSelectedSlot();sword=p.getInventory().getItem(0).is(Items.DIAMOND_SWORD);int total=0;for(int i=0;i<p.getInventory().getContainerSize();i++){var stack=p.getInventory().getItem(i);if(stack.is(Items.FIREWORK_ROCKET))total+=stack.getCount();}totalRockets=total;});return false;
    }
    private ElytraTargetCheck(){}
}
