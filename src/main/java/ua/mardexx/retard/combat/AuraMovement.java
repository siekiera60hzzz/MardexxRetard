package ua.mardexx.retard.combat;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;

/** Source sq chooses the closest of the eight keyboard directions, rather than fractional key impulses. */
public final class AuraMovement {
    static Input correct(Input original,float cameraYaw,float aimYaw,float followYaw,String mode,boolean visible,boolean fallFlying) {
        if(fallFlying || mode.equals("Focused") || mode.equals("Free") && visible)return original;
        int forward=(original.forward()?1:0)-(original.backward()?1:0);
        int strafe=(original.left()?1:0)-(original.right()?1:0);
        if(mode.equals("Free") && forward==0 && strafe==0)return original;
        float heading=mode.equals("Follow")?followYaw:heading(cameraYaw,forward,strafe);
        return toward(original,aimYaw,heading);
    }
    public static Input toward(Input original,float aimYaw,float heading) {
        int selectedForward=0,selectedStrafe=0;
        float error=Float.MAX_VALUE;
        for(int f=-1;f<=1;f++)for(int s=-1;s<=1;s++) {
            if(f==0 && s==0)continue;
            float difference=Math.abs(Mth.wrapDegrees(heading-heading(aimYaw,f,s)));
            if(difference<error){error=difference;selectedForward=f;selectedStrafe=s;}
        }
        return new Input(selectedForward>0,selectedForward<0,selectedStrafe>0,selectedStrafe<0,
                original.jump(),original.shift(),original.sprint());
    }
    public static Vec2 vector(Input input) {
        return new Vec2((input.left()?1:0)-(input.right()?1:0),(input.forward()?1:0)-(input.backward()?1:0)).normalized();
    }
    static Input withoutForward(Input input) {
        return new Input(false,input.backward(),input.left(),input.right(),input.jump(),input.shift(),input.sprint());
    }
    private static float heading(float yaw,int forward,int strafe) {
        return yaw+(float)Math.toDegrees(Math.atan2(-strafe,forward));
    }
    private AuraMovement() {}
}
