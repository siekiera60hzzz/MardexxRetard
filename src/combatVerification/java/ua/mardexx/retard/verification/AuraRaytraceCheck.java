package ua.mardexx.retard.verification;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.*;
import ua.mardexx.retard.combat.AuraRaytrace;

public final class AuraRaytraceCheck {
    public static void main(String[] args) {
        Vec3 eye=new Vec3(0,.9,0),forward=new Vec3(0,0,1);
        AABB box=new AABB(-.3,0,2,.3,1.8,2.6);
        check(AuraRaytrace.hits(eye,forward,3,box,null),"Target box intersection");
        check(!AuraRaytrace.hits(eye,forward,1.9,box,null),"Target outside reach");
        check(!AuraRaytrace.hits(eye,new Vec3(1,0,0),3,box,null),"Ray misses target");
        check(!AuraRaytrace.hits(eye,forward.scale(-1),3,box,null),"Target behind ray");
        check(AuraRaytrace.hits(eye,forward,3,box,entry->{
            check(entry.distanceTo(new Vec3(0,.9,2))<1e-8,"Block ray ends at target entry, not full reach");
            return BlockHitResult.miss(entry,Direction.NORTH,BlockPos.containing(entry));
        }),"Clear collider ray");
        check(!AuraRaytrace.hits(eye,forward,3,box,entry->block(new Vec3(0,.9,1))),"Wall before target blocks hit");
        check(AuraRaytrace.hits(eye,forward,3,box,entry->block(new Vec3(0,.9,2.5))),"Wall behind target does not block hit");
        check(AuraRaytrace.hits(eye,forward,3,box,AuraRaytraceCheck::block),"Equal-distance entry accepted as in Motif");
        check(AuraRaytrace.hits(new Vec3(0,.9,2.2),forward,3,box,entry->{throw new AssertionError("Inside-box case must return before block ray");}),"Eye inside target box");
        check(AuraRaytrace.hits(eye,Vec3.directionFromRotation(0,0),3,box,null),"Pitch/yaw mapping forward");
        check(AuraRaytrace.hits(eye,Vec3.directionFromRotation(0,90),3,new AABB(-2.6,0,-.3,-2,1.8,.3),null),"Pitch/yaw mapping sideways");
        check(!AuraRaytrace.hits(eye,forward,Double.NaN,box,null),"Invalid reach rejected");
        check(!AuraRaytrace.hits(eye,new Vec3(1,0,0),3,box,null),"Old reported rotation may not attack using a new local direction");
        Vec3 oldEye=new Vec3(0,.9,-1.1);
        check(AuraRaytrace.hits(eye,forward,3,box,null) && !AuraRaytrace.hits(oldEye,forward,3,box,null),"Local reach cannot replace reported-position reach");
        check(!AuraRaytrace.hits(eye,forward,Math.min(6,1.9),box,null),"Configured range is capped by interaction attribute");
        System.out.println("AURA_RAYTRACE_PASS 15 geometry, block-distance and reported-state cases");
    }
    static BlockHitResult block(Vec3 p){return new BlockHitResult(p,Direction.NORTH,BlockPos.containing(p),false);}
    static void check(boolean value,String name){if(!value)throw new AssertionError(name);}
}
