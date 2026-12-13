package ua.mardexx.retard.mixin.visual;

import com.mojang.blaze3d.pipeline.RenderTarget;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.mardexx.retard.visual.HandsAndViewModelFeature;

@Mixin(Minecraft.class)
public abstract class HandsMinecraftMixin {
    @Inject(method = "getMainRenderTarget", at = @At("HEAD"), cancellable = true)
    private void mardexx$redirectHandsRenderTarget(CallbackInfoReturnable<RenderTarget> cir) {
        RenderTarget override = HandsAndViewModelFeature.overrideMainRenderTarget();
        if (override != null) {
            cir.setReturnValue(override);
        }
    }
}
