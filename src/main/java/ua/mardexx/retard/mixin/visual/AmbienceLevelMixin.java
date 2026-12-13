package ua.mardexx.retard.mixin.visual;

import net.minecraft.client.multiplayer.ClientLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.mardexx.retard.visual.AmbienceFeature;

@Mixin(ClientLevel.class)
public abstract class AmbienceLevelMixin {
    @Inject(method = "tickTime", at = @At("TAIL"))
    private void mardexx$overrideTickTime(CallbackInfo ci) {
        long target = AmbienceFeature.timeOverride();
        if (target >= 0L) {
            ((ClientLevel) (Object) this).getLevelData().setDayTime(target);
        }
    }

    @Inject(method = "setTimeFromServer", at = @At("TAIL"))
    private void mardexx$ignoreServerTime(long gameTime, long dayTime, boolean tickDayTime, CallbackInfo ci) {
        long target = AmbienceFeature.timeOverride();
        if (target >= 0L) {
            ((ClientLevel) (Object) this).getLevelData().setDayTime(target);
        }
    }
}
