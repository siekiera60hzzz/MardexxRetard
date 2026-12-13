package ua.mardexx.retard.movement;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.phys.Vec3;

/** NCP New / Matrix movement stages ported from the supplied Motive Speed implementation. */
final class HvhSpeed {
    private double moveSpeed;
    private int stage=1;

    void reset() {stage=1;moveSpeed=0.2873;}

    Vec3 move(LocalPlayer player,Vec3 movement,boolean matrix) {
        var input=player.input.getMoveVector();
        double base=baseSpeed(player);
        if(input.x==0 && input.y==0) {
            stage=1;moveSpeed=base;
            return new Vec3(0,movement.y,0);
        }
        if(player.horizontalCollision){stage=1;moveSpeed=base;}
        double vertical=movement.y;
        if(player.onGround())stage=1;
        if(stage==1 && player.onGround()) {
            vertical=jumpVelocity(player);
            var velocity=player.getDeltaMovement();
            player.setDeltaMovement(velocity.x,vertical,velocity.z);
            moveSpeed=base*multiplier(matrix);
            stage=2;
        } else {
            moveSpeed=decay(moveSpeed);
            if(stage==2)stage=3;
        }
        moveSpeed=Math.min(Math.max(moveSpeed,player.onGround()?base:0.20),base*multiplier(matrix));
        return horizontal(input.y,input.x,player.getYRot(),moveSpeed,vertical);
    }

    static double multiplier(boolean matrix) {return matrix?1.36:1.34;}
    static double decay(double speed) {return speed*0.91+0.026;}

    static Vec3 horizontal(float forward,float sideways,float yaw,double speed,double vertical) {
        if(forward!=0) {
            if(sideways>0)yaw+=forward>0?-45:45;
            else if(sideways<0)yaw+=forward>0?45:-45;
            sideways=0;forward=forward>0?1:-1;
        }
        double sin=Math.sin(Math.toRadians(yaw+90.0));
        double cos=Math.cos(Math.toRadians(yaw+90.0));
        return new Vec3(forward*speed*cos+sideways*speed*sin,vertical,
                forward*speed*sin-sideways*speed*cos);
    }

    private static double jumpVelocity(LocalPlayer player) {
        var effect=player.getEffect(MobEffects.JUMP_BOOST);
        return 0.41999998688697815+(effect==null?0:(effect.getAmplifier()+1)*0.1);
    }

    private static double baseSpeed(LocalPlayer player) {
        double base=0.2873;
        var speed=player.getEffect(MobEffects.SPEED);
        if(speed!=null)base*=1+0.2*(speed.getAmplifier()+1);
        var jump=player.getEffect(MobEffects.JUMP_BOOST);
        if(jump!=null)base/=1+0.2*(jump.getAmplifier()+1);
        var slow=player.getEffect(MobEffects.SLOWNESS);
        if(slow!=null)base/=1+0.2*(slow.getAmplifier()+1);
        return base;
    }
}
