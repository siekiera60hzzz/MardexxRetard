package ua.mardexx.retard.combat;

import java.util.Comparator;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.*;
import ua.mardexx.retard.Modules;
import static ua.mardexx.retard.combat.AuraGeometry.*;

/** Reference release-use AimBot: bow/trident charge, player selection, two-tick aim and release. */
public final class AimBot {
    private static final Modules.Entry MODULE=Modules.implement("AimBot");
    private static final Modules.Option PREDICTION=MODULE.number("predictionFactor","Prediction multiplier",1,0,5,.01);
    private static final Modules.Option FOV=MODULE.number("fov","FOV",180,10,180,5);
    private static final Modules.Option DISTANCE=MODULE.number("distance","Distance",30,2,90,2);
    private static LocalPlayer owner;
    private static ItemStack weapon=ItemStack.EMPTY;
    private static InteractionHand hand;
    private static Rotation aim;
    private static int releaseAt;
    private static boolean releasing,rebound;
    public static void init(){ClientPlayConnectionEvents.DISCONNECT.register((connection,mc)->reset());}
    private static void reset(){owner=null;weapon=ItemStack.EMPTY;hand=null;aim=null;releasing=false;rebound=false;}
    public static boolean beforeRelease(Player player) {
        var mc=Minecraft.getInstance();
        if(releasing || player!=mc.player)return false;
        if(owner==player && hand!=null)return true;
        if(!MODULE.enabled() || mc.level==null || !player.isUsingItem())return false;
        var stack=player.getUseItem();int charge=player.getTicksUsingItem();
        if(!(stack.is(Items.BOW) && charge>=10 || stack.is(Items.TRIDENT) && charge>=4))return false;
        var camera=camera(mc);
        var target=mc.level.getEntitiesOfClass(Player.class,player.getBoundingBox().inflate(40),p->valid(mc,p,camera)).stream()
                .min(Comparator.<Player>comparingDouble(p->-armor(p)).thenComparingDouble(p->rotation(player.getEyePosition(),p.position()).delta(camera).yaw())).orElse(null);
        if(target==null)return false;
        float distance=player.distanceTo(target);var point=target.position().add(0,target.getBbHeight()/3f,0);
        if(target.hurtTime>0)point=new Vec3(target.xo+(target.getX()-target.xOld)*distance*PREDICTION.number(),
                target.yo+target.getBbHeight()/3f,target.zo+(target.getZ()-target.zOld)*distance*PREDICTION.number());
        aim=rotation(player.getEyePosition(),point).add(0,Math.max(-90,distance*-.25f));
        owner=mc.player;hand=player.getUsedItemHand();weapon=stack.copy();releaseAt=player.tickCount+2;rebound=false;
        return true;
    }
    private static double armor(Player entity) {
        double result=0;
        for(var slot:java.util.List.of(net.minecraft.world.entity.EquipmentSlot.HEAD,net.minecraft.world.entity.EquipmentSlot.CHEST,net.minecraft.world.entity.EquipmentSlot.LEGS,net.minecraft.world.entity.EquipmentSlot.FEET)) {
            var stack=entity.getItemBySlot(slot);
            result+=stack.getOrDefault(net.minecraft.core.component.DataComponents.ATTRIBUTE_MODIFIERS,net.minecraft.world.item.component.ItemAttributeModifiers.EMPTY)
                    .compute(net.minecraft.world.entity.ai.attributes.Attributes.ARMOR,0,slot);
        }
        return result;
    }
    private static boolean valid(Minecraft mc,Player target,Rotation camera) {
        if(target==mc.player || !target.isAlive() || target.isRemoved() || target.isSpectator()
                || ua.mardexx.retard.friends.FriendFeatures.isFriend(target.getGameProfile().name()) || mc.player.distanceTo(target)>DISTANCE.number())return false;
        if(mc.level.clip(new ClipContext(mc.player.getEyePosition(),target.getEyePosition(),ClipContext.Block.COLLIDER,ClipContext.Fluid.NONE,mc.player)).getType()!=HitResult.Type.MISS)return false;
        if(FOV.number()>=180)return true;
        var point=sampled(mc,target,DISTANCE.number(),true,.01);var to=point.subtract(mc.player.getEyePosition()).normalize();
        var look=Vec3.directionFromRotation(camera.pitch(),camera.yaw());
        double angle=Math.toDegrees(Math.acos(Math.clamp(look.dot(to),-1,1)));
        // Reference allows a ray already intersecting the target regardless of the cone edge.
        return target.getBoundingBox().inflate(target.getPickRadius()).clip(mc.player.getEyePosition(),mc.player.getEyePosition().add(look.scale(DISTANCE.number()))).isPresent() || angle<FOV.number();
    }
    static Rotation tick(LocalPlayer player) {
        if(owner!=player){reset();return null;}
        if(rebound){reset();return null;}
        if(hand==null)return null;
        if(!MODULE.enabled() || !player.isAlive() || !player.isUsingItem() || player.getUsedItemHand()!=hand || !ItemStack.isSameItemSameComponents(player.getUseItem(),weapon)){reset();return null;}
        if(player.tickCount>=releaseAt) {
            var mc=Minecraft.getInstance();releasing=true;
            try {mc.gameMode.releaseUsingItem(player);}finally{releasing=false;}
            rebound=true;
            aim=camera(mc).add(net.minecraft.util.Mth.sin(player.tickCount)*17+1,(float)(Math.random()*2));
        }
        return aim;
    }
    private AimBot() {}
}
