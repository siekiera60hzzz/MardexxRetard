package ua.mardexx.retard.verification;

import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import ua.mardexx.retard.combat.ClosestHitboxPoint;

public final class ClosestHitboxPointCheck {
    public static void main(String[] args) {
        AABB box=new AABB(-.3,0,2,.3,1.8,2.6);
        Vec3 eye=new Vec3(0,.9,0);
        Vec3 point=ClosestHitboxPoint.find(eye,box,3,p->true);
        check(point.equals(new Vec3(0,.9,2)),"Exact nearest point on unobstructed hitbox");
        point=ClosestHitboxPoint.find(eye,box,3,p->p.y>=1.35);
        check(point!=null && point.y>=1.35 && point.z==2 && point.x==0,"Blocked nearest point falls back to nearest exposed face candidate");
        check(ClosestHitboxPoint.find(eye,box,3,p->false)==null,"Fully occluded hitbox has no hit point");
        check(ClosestHitboxPoint.find(eye,box,1.9,p->true)==null,"Detection does not extend attack range");
        check(ClosestHitboxPoint.find(eye,box,2,p->true)!=null,"Inclusive reach boundary");
        check(ClosestHitboxPoint.find(eye,box,2.01,p->p.y>1.7)==null,"Visible point beyond reach is rejected");
        point=ClosestHitboxPoint.find(new Vec3(1,.9,2.3),box,3,p->true);
        check(point.equals(new Vec3(.3,.9,2.3)),"Side approach uses side of hitbox");
        point=ClosestHitboxPoint.find(new Vec3(0,3,2.3),box,3,p->true);
        check(point.equals(new Vec3(0,1.8,2.3)),"Approach from above uses top of hitbox");
        check(ClosestHitboxPoint.find(eye,box,Double.NaN,p->true)==null,"Invalid range rejected");
        System.out.println("CLOSEST_HITBOX_POINT_PASS 9 visibility, nearest-surface and reach cases");
    }
    static void check(boolean value,String name){if(!value)throw new AssertionError(name);}
}
