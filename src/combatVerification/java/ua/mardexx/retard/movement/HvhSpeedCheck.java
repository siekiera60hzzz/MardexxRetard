package ua.mardexx.retard.movement;

public final class HvhSpeedCheck {
    public static void main(String[] args) {
        close(0.2873*HvhSpeed.multiplier(false),0.384982,"HVHv1 NCP New takeoff");
        close(0.2873*HvhSpeed.multiplier(true),0.390728,"HVHv2 Matrix takeoff");
        double decaying=0.390728;
        for(int tick=0;tick<200;tick++) {
            double next=HvhSpeed.decay(decaying);
            if(next>decaying || next<0.288888888)throw new AssertionError("Air stage decays towards its fixed speed");
            decaying=next;
        }
        int cases=0;
        for(int forward=-1;forward<=1;forward++)for(int strafe=-1;strafe<=1;strafe++) {
            if(forward==0 && strafe==0)continue;
            for(int yaw=-540;yaw<=540;yaw+=5) {
                var movement=HvhSpeed.horizontal(forward,strafe,yaw,0.384982,0.125);
                close(Math.hypot(movement.x,movement.z),0.384982,"Constant speed for cardinal and diagonal input");
                close(movement.y,0.125,"Horizontal control preserves vertical motion");
                var opposite=HvhSpeed.horizontal(-forward,-strafe,yaw,0.384982,0.125);
                close(movement.x+opposite.x,0,"Opposite input reverses X");
                close(movement.z+opposite.z,0,"Opposite input reverses Z");
                cases++;
            }
        }
        System.out.println("HVH_SPEED_PASS cases="+cases);
    }
    private static void close(double actual,double expected,String message) {
        if(Math.abs(actual-expected)>1e-8)throw new AssertionError(message+": "+actual);
    }
}
