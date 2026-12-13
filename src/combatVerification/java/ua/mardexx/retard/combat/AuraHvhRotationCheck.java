package ua.mardexx.retard.combat;

import static ua.mardexx.retard.combat.AuraGeometry.Rotation;

public final class AuraHvhRotationCheck {
    public static void main(String[] args) {
        var wrap=AuraHvhRotation.nextAngle(new Rotation(179,0),new Rotation(-179,0),true,0);
        close(wrap.yaw(),181,"Short yaw path across wrap boundary");
        var pole=AuraHvhRotation.nextAngle(new Rotation(0,90),new Rotation(0,-90),true,0);
        close(pole.pitch(),-90,"Pitch traverses zero between opposite poles");
        int cases=0;
        for(int yaw=-540;yaw<=540;yaw+=15)for(int pitch=-90;pitch<=90;pitch+=15) {
            var current=new Rotation(yaw,pitch);
            var target=new Rotation(47,-32);
            var attack=AuraHvhRotation.nextAngle(current,target,true,12345);
            close(attack.pitch(),target.pitch(),"No shake in attack window");
            close(net.minecraft.util.Mth.wrapDegrees(attack.yaw()-target.yaw()),0,"Attack faces target");
            for(long time=0;time<2000;time+=37) {
                var idle=AuraHvhRotation.nextAngle(current,target,false,time);
                if(Math.abs(idle.yaw()-attack.yaw())>5.0001 || idle.pitch()<-90 || idle.pitch()>90)
                    throw new AssertionError("Idle shake remains bounded");
                cases++;
            }
        }
        System.out.println("HVH_ROTATION_PASS cases="+cases);
    }
    private static void close(float actual,float expected,String message) {
        if(Math.abs(actual-expected)>0.0001)throw new AssertionError(message+": "+actual);
    }
}
