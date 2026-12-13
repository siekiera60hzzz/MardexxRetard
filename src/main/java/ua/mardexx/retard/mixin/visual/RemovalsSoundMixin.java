package ua.mardexx.retard.mixin.visual;

import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.SoundEngine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.mardexx.retard.visual.RemovalsFeature;

@Mixin(SoundEngine.class)
public abstract class RemovalsSoundMixin {
    @Inject(method = "calculateVolume(Lnet/minecraft/client/resources/sounds/SoundInstance;)F", at = @At("RETURN"), cancellable = true)
    private void mardexx$reduceSoundVolume(SoundInstance sound, CallbackInfoReturnable<Float> cir) {
        cir.setReturnValue(RemovalsFeature.adjustedVolume(sound, cir.getReturnValueF()));
    }
}
