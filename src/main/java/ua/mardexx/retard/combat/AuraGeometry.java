package ua.mardexx.retard.combat;

import java.util.ArrayList;
import java.util.Comparator;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.*;

/** Geometry translated from su, cW and fW; distances are measured from the player's eyes. */
final class AuraGeometry {
    record Rotation(float yaw,float pitch) {
        Rotation add(float yaw,float pitch) {return new Rotation(this.yaw+yaw,Mth.clamp(this.pitch+pitch,-90,90));}
        Rotation delta(Rotation previous) {return new Rotation(Mth.wrapDegrees(yaw-previous.yaw),pitch-previous.pitch);}
        Rotation normalized(Minecraft mc,Rotation anchor) {
            // sV uses remainder, not round-to-nearest. Keep the source floating-point constants.
            double f=mc.options.sensitivity().get()*.6000000238418579D+.20000000298023224D;
            double step=f*f*f*8*.15D;
            return new Rotation(yaw-(float)((yaw-anchor.yaw)%step),
                    Mth.clamp(pitch-(float)((pitch-anchor.pitch)%step),-90,90));
        }
    }
    static Rotation camera(Minecraft mc) {return new Rotation(mc.player.getYRot(),mc.player.getXRot());}
    static Rotation rotation(Vec3 from,Vec3 to) {
        var delta=to.subtract(from);
        return new Rotation(Mth.wrapDegrees((float)Math.toDegrees(Math.atan2(delta.z,delta.x))-90),
                (float)-Math.toDegrees(Math.atan2(delta.y,Math.hypot(delta.x,delta.z))));
    }
    static Vec3 nearest(Minecraft mc,Entity entity) {return nearest(mc.player.getEyePosition(),entity.getBoundingBox().deflate(.01));}
    static Vec3 closestHittable(Minecraft mc,LivingEntity target,double range,boolean throughWalls) {
        var eye=mc.player.getEyePosition();
        // Small inset keeps the endpoint inside the collision box instead of on a numerical edge.
        var box=target.getBoundingBox();
        double inset=Math.min(.001,Math.min(box.getXsize(),Math.min(box.getYsize(),box.getZsize()))*.1);
        return ClosestHitboxPoint.find(eye,box.deflate(inset),range,
            point->(throughWalls || !blocked(mc,point,target)) && hits(mc,target,rotation(eye,point),range,throughWalls));
    }
    static Vec3 nearest(Vec3 eye,AABB box) {
        return new Vec3(Mth.clamp(eye.x,box.minX,box.maxX),Mth.clamp(eye.y,box.minY,box.maxY),Mth.clamp(eye.z,box.minZ,box.maxZ));
    }
    static boolean blocked(Minecraft mc,Vec3 point,Entity target) {
        var eye=mc.player.getEyePosition();
        var block=AuraWalls.clip(mc,eye,point,ClipContext.Block.OUTLINE);
        if(block.getType()==HitResult.Type.MISS)return false;
        var intersection=target.getBoundingBox().inflate(target.getPickRadius()).clip(eye,point);
        return intersection.isEmpty() || eye.distanceToSqr(intersection.get())>=eye.distanceToSqr(block.getLocation());
    }
    static boolean hits(Minecraft mc,LivingEntity target,Rotation aim,double range,boolean throughWalls) {
        var eye=mc.player.getEyePosition();var direction=Vec3.directionFromRotation(aim.pitch,aim.yaw);
        var end=eye.add(direction.scale(range));
        var hit=ProjectileUtil.getEntityHitResult(mc.player,eye,end,new AABB(eye,eye).expandTowards(direction.scale(range)).inflate(1),
                entity->entity!=mc.player.getVehicle() && !entity.isSpectator() && entity.isPickable(),range*range);
        if(hit==null || hit.getEntity()!=target)return false;
        if(throughWalls)return true;
        var block=AuraWalls.clip(mc,eye,end,ClipContext.Block.OUTLINE);
        return block.getType()==HitResult.Type.MISS || eye.distanceToSqr(block.getLocation())>eye.distanceToSqr(hit.getLocation());
    }
    static Vec3 sampled(Minecraft mc,LivingEntity target,double range,boolean visible,double inset) {
        // su samples the height in ten intervals, and each horizontal edge in five.
        var box=target.getBoundingBox().deflate(inset);var eye=mc.player.getEyePosition();
        var points=new ArrayList<Vec3>();double squared=range*range;
        for(int y=0;y<=10;y++) {
            double py=Mth.lerp(y/10d,box.minY,box.maxY);
            add(points,new Vec3(target.getX(),py,target.getZ()),eye,squared);
            for(int edge=0;edge<=5;edge++) {
                double px=Mth.lerp(edge/5d,box.minX,box.maxX),pz=Mth.lerp(edge/5d,box.minZ,box.maxZ);
                add(points,new Vec3(px,py,box.minZ),eye,squared);add(points,new Vec3(px,py,box.maxZ),eye,squared);
                add(points,new Vec3(box.minX,py,pz),eye,squared);add(points,new Vec3(box.maxX,py,pz),eye,squared);
            }
        }
        double dx=eye.x-target.getX(),dz=eye.z-target.getZ();
        if(dx*dx+dz*dz<.25)add(points,new Vec3(Mth.clamp(eye.x,box.minX,box.maxX),box.minY,Mth.clamp(eye.z,box.minZ,box.maxZ)),eye,squared);
        var camera=camera(mc);var targetEye=target.getEyePosition();
        return points.stream().filter(p->!visible || AuraWalls.clip(mc,eye,p,ClipContext.Block.OUTLINE).getType()==HitResult.Type.MISS)
                .min(Comparator.<Vec3>comparingDouble(p->{double x=p.x-targetEye.x,z=p.z-targetEye.z;return x*x+z*z;})
                    .thenComparingDouble(p->{var d=rotation(eye,p).delta(camera);return Math.hypot(d.yaw,d.pitch);}))
                .orElse(targetEye);
    }
    private static void add(ArrayList<Vec3> points,Vec3 point,Vec3 eye,double rangeSquared) {if(eye.distanceToSqr(point)<rangeSquared)points.add(point);}
    private AuraGeometry() {}
}
