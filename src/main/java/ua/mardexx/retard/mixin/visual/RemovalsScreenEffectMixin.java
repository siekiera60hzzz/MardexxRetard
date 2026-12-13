package ua.mardexx.retard.mixin.visual;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.ScreenEffectRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.mardexx.retard.visual.RemovalsFeature;

@Mixin(ScreenEffectRenderer.class)
public abstract class RemovalsScreenEffectMixin {
    @Inject(method = "renderWater", at = @At("HEAD"), cancellable = true)
    private static void mardexx$removeWaterOverlay(Minecraft mc, PoseStack poseStack, MultiBufferSource bufferSource, CallbackInfo ci) {
        if (RemovalsFeature.underwaterBlur()) {
            ci.cancel();
        }
    }

    @Inject(method = "renderFire", at = @At("HEAD"), cancellable = true)
    private static void mardexx$removeFireOverlay(PoseStack poseStack, MultiBufferSource bufferSource, TextureAtlasSprite sprite, CallbackInfo ci) {
        if (RemovalsFeature.fire()) {
            ci.cancel();
        }
    }
}
