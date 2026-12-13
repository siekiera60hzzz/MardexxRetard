package ua.mardexx.retard.combat;

import net.minecraft.util.Mth;
import static ua.mardexx.retard.combat.AuraGeometry.Rotation;

/** HVH angle solver ported from the supplied Motive client; sensitivity is applied by the caller. */
final class AuraHvhRotation {
    static Rotation nextAngle(Rotation current,Rotation target,boolean attackWindow,long now) {
        float yawDelta=Mth.wrapDegrees(target.yaw()-current.yaw());
        float pitchDelta=Mth.clamp(target.pitch(),-90,90)-current.pitch();
        float difference=(float)Math.hypot(yawDelta,pitchDelta);
        float scale=difference>360?360/difference:1;
        float shake=attackWindow?0:(float)(5*Math.sin(now/45.0));
        return new Rotation(current.yaw()+yawDelta*scale+shake,
                Mth.clamp(current.pitch()+pitchDelta*scale+shake,-90,90));
    }
    private AuraHvhRotation() {}
}
