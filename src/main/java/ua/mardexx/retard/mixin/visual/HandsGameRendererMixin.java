package ua.mardexx.retard.mixin.visual;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.mardexx.retard.visual.HandsAndViewModelFeature;

@Mixin(GameRenderer.class)
public abstract class HandsGameRendererMixin {
    @Shadow
    @Final
    private Minecraft minecraft;

    @Inject(method = "renderItemInHand(FZLorg/joml/Matrix4f;)V", at = @At("HEAD"))
    private void mardexx$beginHandsShader(float partialTick, boolean sleeping, Matrix4f proj, CallbackInfo ci) {
        HandsAndViewModelFeature.beginHandsCapture(this.minecraft);
    }

    @Inject(method = "renderItemInHand(FZLorg/joml/Matrix4f;)V", at = @At("RETURN"))
    private void mardexx$endHandsShader(float partialTick, boolean sleeping, Matrix4f proj, CallbackInfo ci) {
        HandsAndViewModelFeature.endHandsCapture(this.minecraft);
    }
}
