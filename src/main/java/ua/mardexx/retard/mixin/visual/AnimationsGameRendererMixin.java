package ua.mardexx.retard.mixin.visual;

import net.minecraft.client.Camera;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.mardexx.retard.visual.AnimationsFeature;

@Mixin(GameRenderer.class)
public abstract class AnimationsGameRendererMixin {
    @Inject(method = "getFov(Lnet/minecraft/client/Camera;FZ)F", at = @At("RETURN"), cancellable = true)
    private void mardexx$smoothZoomFov(Camera camera, float partialTick, boolean useFovSetting, CallbackInfoReturnable<Float> cir) {
        if (useFovSetting && AnimationsFeature.animateCameraZoom()) {
            cir.setReturnValue(AnimationsFeature.filterFov(cir.getReturnValueF()));
        }
    }
}
