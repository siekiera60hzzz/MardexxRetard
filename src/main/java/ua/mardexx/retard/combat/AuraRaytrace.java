package ua.mardexx.retard.combat;

import java.util.function.Function;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/** Motif RaycastUtils.method09499: target box first, optional collider ray to its entry point. */
public final class AuraRaytrace {
    public static boolean hits(Vec3 eye,Vec3 direction,double range,AABB box,
                               Function<Vec3,BlockHitResult> blockRay) {
        if(!Double.isFinite(range) || range<0)return false;
        if(box.contains(eye))return true;
        var intersection=box.clip(eye,eye.add(direction.scale(range)));
        if(intersection.isEmpty())return false;
        if(blockRay==null)return true;
        Vec3 entry=intersection.get();
        var block=blockRay.apply(entry);
        return block!=null && (block.getType()!=HitResult.Type.BLOCK
            || eye.distanceToSqr(block.getLocation())>=eye.distanceToSqr(entry));
    }
    private AuraRaytrace() {}
}
