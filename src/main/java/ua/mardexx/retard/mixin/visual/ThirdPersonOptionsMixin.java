package ua.mardexx.retard.mixin.visual;

import net.minecraft.client.CameraType;
import net.minecraft.client.Options;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.mardexx.retard.visual.ThirdPersonFeature;

@Mixin(Options.class)
public abstract class ThirdPersonOptionsMixin {
    @Inject(method = "setCameraType(Lnet/minecraft/client/CameraType;)V", at = @At("HEAD"))
    private void mardexx$onPerspectiveToggle(CameraType type, CallbackInfo ci) {
        ThirdPersonFeature.onPerspectiveToggleKey();
    }
}
