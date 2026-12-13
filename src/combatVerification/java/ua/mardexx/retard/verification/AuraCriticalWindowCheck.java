package ua.mardexx.retard.verification;

import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import ua.mardexx.retard.combat.AuraCriticalWindow;

public final class AuraCriticalWindowCheck {
    public static void main(String[] args) {
        Vec3 eye=new Vec3(0,1.6,0);
        AABB outside=new AABB(-.3,0,3.15,.3,1.8,3.75);
        check(!window(eye,Vec3.ZERO,outside,Vec3.ZERO),"Outside reach while stationary");
        check(window(eye,new Vec3(0,0,.2),outside,Vec3.ZERO),"Prepare reset before entering reach");
        check(!window(eye,new Vec3(0,0,-.2),outside,Vec3.ZERO),"Moving away must not prepare a reset");
        check(window(eye,Vec3.ZERO,outside,new Vec3(0,0,-.2)),"Approaching target enters reach next tick");
        check(!window(eye,new Vec3(0,0,.2),outside.move(0,0,2),Vec3.ZERO),"Pre-distance does not cause a premature reset");
        check(window(eye,Vec3.ZERO,outside.move(0,0,-.15),Vec3.ZERO),"Exact reach boundary");
        check(window(eye,Vec3.ZERO,outside.move(0,0,-1),new Vec3(0,0,1)),"Current reach remains eligible");
        check(!window(new Vec3(0,6,0),Vec3.ZERO,outside,Vec3.ZERO),"Vertical separation counts toward reach");
        check(!AuraCriticalWindow.withinNextTick(eye,Vec3.ZERO,outside,Vec3.ZERO,Double.NaN),"Invalid reach rejected");
        System.out.println("AURA_CRITICAL_WINDOW_PASS 9 approach, reach and movement cases");
    }
    static boolean window(Vec3 eye,Vec3 motion,AABB box,Vec3 targetMotion){return AuraCriticalWindow.withinNextTick(eye,motion,box,targetMotion,3);}
    static void check(boolean value,String name){if(!value)throw new AssertionError(name);}
}
