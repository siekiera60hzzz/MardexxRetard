package ua.mardexx.retard.mixin.visual;

import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.FogRenderer;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.mardexx.retard.visual.AmbienceFeature;

import java.nio.ByteBuffer;

@Mixin(FogRenderer.class)
public abstract class FogRendererMixin {
    @Unique
    private Vector4f mardexx$overrideFogColor;
    @Unique
    private float mardexx$lastRenderBlocks = 128.0f;

    @Shadow
    private void updateBuffer(ByteBuffer buf, int offset, Vector4f color, float envStart, float envEnd,
                              float rdStart, float rdEnd, float skyEnd, float cloudEnd) {
    }

    @Inject(method = "setupFog", at = @At("HEAD"))
    private void mardexx$captureRenderDist(Camera camera, int renderDistanceChunks, DeltaTracker delta,
                                             float darken, ClientLevel level, CallbackInfoReturnable<Vector4f> cir) {
        this.mardexx$lastRenderBlocks = Math.max(16.0f, renderDistanceChunks * 16.0f);
        this.mardexx$overrideFogColor = null;
    }

    @Redirect(
        method = "setupFog",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/fog/FogRenderer;updateBuffer(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V"
        )
    )
    private void mardexx$modifyFogBuffer(FogRenderer instance, ByteBuffer buf, int offset, Vector4f color,
                                           float envStart, float envEnd, float rdStart, float rdEnd,
                                           float skyEnd, float cloudEnd) {
        if (!AmbienceFeature.enabled() || "Do nothing".equals(AmbienceFeature.fogMode())) {
            this.updateBuffer(buf, offset, color, envStart, envEnd, rdStart, rdEnd, skyEnd, cloudEnd);
            return;
        }
        FogData data = new FogData();
        data.environmentalStart = envStart;
        data.environmentalEnd = envEnd;
        data.renderDistanceStart = rdStart;
        data.renderDistanceEnd = rdEnd;
        data.skyEnd = skyEnd;
        data.cloudEnd = cloudEnd;
        Vector4f adjustedColor = AmbienceFeature.applyFog(data, color, this.mardexx$lastRenderBlocks);
        if ("Override".equals(AmbienceFeature.fogMode())) {
            this.mardexx$overrideFogColor = adjustedColor;
        }
        this.updateBuffer(buf, offset, adjustedColor, data.environmentalStart, data.environmentalEnd,
            data.renderDistanceStart, data.renderDistanceEnd, data.skyEnd, data.cloudEnd);
    }

    @Inject(method = "setupFog", at = @At("RETURN"), cancellable = true)
    private void mardexx$overrideReturnFogColor(Camera camera, int renderDistanceChunks, DeltaTracker delta,
                                                  float darken, ClientLevel level, CallbackInfoReturnable<Vector4f> cir) {
        if (this.mardexx$overrideFogColor != null) {
            cir.setReturnValue(this.mardexx$overrideFogColor);
            this.mardexx$overrideFogColor = null;
        }
    }
}
