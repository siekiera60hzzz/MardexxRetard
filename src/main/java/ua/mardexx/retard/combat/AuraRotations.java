package ua.mardexx.retard.combat;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import static ua.mardexx.retard.combat.AuraGeometry.*;

/** The independent pB, pb, pK, pG, pV and pv strategies from the reference. */
final class AuraRotations {
    private int holyTicks,snapTicks;
    private boolean snapPitchReset;
    private int minimumAttackTicks=10;
    private boolean closestHitbox;
    private final SpookyAim spooky=new SpookyAim();
    private final AuraPolarRotation polar=new AuraPolarRotation();
    void configure(Minecraft mc,AttackAura.Options options,int sinceHit,int minimumTicks,Rotation previous) {
        closestHitbox=options.aimPoint.value().equals("Closest hitbox");
        minimumAttackTicks=ua.mardexx.retard.misc.MiscModules.scaledAttackTicks(minimumTicks);
        if(options.aim.value().equals("Spooky"))spooky.configure(mc,options,sinceHit,minimumTicks,previous);
    }
    void onHit(LivingEntity target,double range,String mode,int totalAttacks) {
        if(mode.equals("Spooky"))spooky.onHit(target,range);
        if(mode.equals("FunTime Snap") && totalAttacks%50==0)snapPitchReset=true;
    }
    void reset() {holyTicks=snapTicks=0;snapPitchReset=false;spooky.reset();polar.reset();}
    Vec3 point(Minecraft mc,LivingEntity target,double range,String mode,boolean throughWalls) {
        if(closestHitbox)return closestHittable(mc,target,range,throughWalls);
        return switch(mode) {
            case "Polar" -> nearest(mc,target);
            case "Spooky" -> spooky.point(target,range);
            case "Grim/Vulcan" -> nearest(mc,target);
            case "Legit" -> target.getEyePosition();
            case "HolyWorld" -> sampled(mc,target,range,true,.01);
            case "FunTime Snap" -> sampled(mc,target,range,!throughWalls,.20000000298023224);
            default -> sampled(mc,target,range,!throughWalls,.01);
        };
    }
    Rotation rotate(Minecraft mc,LivingEntity target,double range,boolean attacking,AttackAura.Options o,int sinceHit,Rotation previous) {
        boolean throughWalls=o.walls.enabled() && !o.aim.value().equals("HolyWorld");
        Vec3 closest=closestHitbox?closestHittable(mc,target,range,throughWalls):null;
        if(closestHitbox && closest==null)return previous==null?camera(mc):previous;
        if(o.aim.value().equals("Spooky")) {
            var result=spooky.rotate(target,range,attacking,previous==null?camera(mc):previous);
            if(closestHitbox) {
                var original=rotation(mc.player.getEyePosition(),spooky.point(target,range));
                var closestRotation=rotation(mc.player.getEyePosition(),closest);
                var adjustment=closestRotation.delta(original);
                result=result.add(adjustment.yaw(),adjustment.pitch()).normalized(mc,previous==null?camera(mc):previous);
            }
            return result;
        }
        var camera=camera(mc);var base=previous==null?camera:previous;var point=closestHitbox?closest:point(mc,target,range,o.aim.value(),throughWalls);
        var desired=rotation(mc.player.getEyePosition(),point);var delta=desired.delta(base);
        var random=ThreadLocalRandom.current();
        switch(o.aim.value()) {
            case "Polar":
                var polarDelta=rotation(mc.player.getEyePosition(),closestHitbox?closest:polar.point(mc,target)).delta(base);
                int estimatedTicks=Mth.clamp(Math.max((int)Math.ceil(Math.abs(polarDelta.yaw())/95),(int)Math.ceil(Math.abs(polarDelta.pitch())/7))+2,6,12);
                boolean snapReady=attacking || minimumAttackTicks-sinceHit<=estimatedTicks;
                boolean cooldownReady=sinceHit>=minimumAttackTicks && mc.player.getAttackStrengthScale(.5f)>.9f;
                return polar.rotate(mc,target,base,camera,o.range.number(),snapReady,cooldownReady,closestHitbox?closest:null);
            case "HVH":
                boolean attackWindow=attacking || sinceHit>=minimumAttackTicks-1 && mc.player.getAttackStrengthScale(1.5f)>.9f;
                return AuraHvhRotation.nextAngle(base,desired,attackWindow,System.currentTimeMillis()).normalized(mc,base);
            case "Grim/Vulcan":
                if(!attacking && sinceHit>1)return camera;
                return base.add(attacking?delta.yaw():10,attacking?delta.pitch():(base.pitch()>0?-10:10)).normalized(mc,base);
            case "HolyWorld":
                if(holyTicks>0)holyTicks--;if(attacking)holyTicks=2;if(holyTicks==0)return camera;
                double length=Math.hypot(delta.yaw(),delta.pitch());if(length==0)return base;
                float yawLimit=(float)(Math.abs(delta.yaw()/length)*360),pitchLimit=(float)(Math.abs(delta.pitch()/length)*360);
                return base.add(Mth.clamp(delta.yaw(),-yawLimit,yawLimit),Mth.clamp(delta.pitch(),-pitchLimit,pitchLimit)).normalized(mc,base);
            case "Matrix/Vulcan":
                if(attacking){desired=rotation(mc.player.getEyePosition(),closestHitbox?closest:nearest(mc,target));delta=desired.delta(base);}
                double length2=Math.hypot(delta.yaw(),delta.pitch()),speed=Math.min(length2,45);
                if(!attacking && speed>=3)speed*=Math.pow(mc.player.getAttackStrengthScale(3),random.nextDouble(3,6));
                if(length2==0)return base;
                return base.add((float)(delta.yaw()/length2*speed),(float)(delta.pitch()/length2*speed)).normalized(mc,base);
            case "Legit":
                Rotation result;
                if(attacking && o.snap.enabled())result=base.add(delta.yaw(),delta.pitch());
                else {
                    float noise=(float)(random.nextGaussian()*o.random.number());
                    float y=base.yaw()+(float)(Mth.clamp(delta.yaw(),-o.yawClamp.number(),o.yawClamp.number())*o.yawSpeed.number());
                    float p=base.pitch()+(o.pitch.enabled()?(float)(Mth.clamp(delta.pitch(),-o.pitchClamp.number(),o.pitchClamp.number())*o.pitchSpeed.number()):0);
                    result=new Rotation(approach(base.yaw(),y,(float)o.yawClamp.number())+noise,
                            Mth.clamp(approach(base.pitch(),p,(float)o.pitchClamp.number())+noise,-90,90));
                }
                return o.normalize.enabled()?result.normalized(mc,base):result;
            case "Legit Snap":
                if(!mc.player.isFallFlying() && !attacking || Math.hypot(delta.yaw(),delta.pitch())>30 || hits(mc,target,base,range,o.walls.enabled()))return camera;
                return base.add(delta.yaw(),delta.pitch()).normalized(mc,base);
            case "FunTime Snap":
                if(snapTicks>0)snapTicks--;
                if(attacking){snapTicks=9;return base.add(delta.yaw(),delta.pitch()).normalized(mc,base);}
                if(snapPitchReset){snapPitchReset=false;return new Rotation(base.yaw()+Mth.sin(mc.player.tickCount)*17,-90);}
                if(snapTicks<=8) {
                    float wave=Mth.wrapDegrees((snapTicks==0?camera.yaw():base.yaw())-base.yaw())+Mth.sin(mc.player.tickCount)*17,limit=random.nextFloat(30,50);
                    return base.add(Mth.clamp(wave,-limit,limit),Mth.cos(mc.player.tickCount)*4+Mth.clamp(delta.pitch(),-2,2));
                }
                return base;
            default:throw new IllegalStateException("Unported rotation mode: "+o.aim.value());
        }
    }
    private static float approach(float from,float to,float limit) {return from+Math.copySign(Math.min(Math.abs(to-from),limit),to-from);}
}
