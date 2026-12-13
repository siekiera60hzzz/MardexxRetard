package ua.mardexx.retard.mixin.visual;

import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.environment.LavaFogEnvironment;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.mardexx.retard.visual.RemovalsFeature;

@Mixin(LavaFogEnvironment.class)
public abstract class RemovalsLavaFogMixin {
    @Inject(method = "setupFog", at = @At("TAIL"))
    private void mardexx$clearLavaFog(FogData fogData, Camera camera, ClientLevel level, float renderDist, DeltaTracker delta, CallbackInfo ci) {
        if (RemovalsFeature.lavaVisibility()) {
            fogData.environmentalStart = 3.0f;
            fogData.environmentalEnd = 90.0f;
            fogData.renderDistanceStart = 3.0f;
            fogData.renderDistanceEnd = 90.0f;
        }
    }
}
