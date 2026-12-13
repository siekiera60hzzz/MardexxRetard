package ua.mardexx.retard.mixin.visual;

import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.WeatherEffectRenderer;
import net.minecraft.client.renderer.state.WeatherRenderState;
import net.minecraft.server.level.ParticleStatus;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.mardexx.retard.visual.RemovalsFeature;

@Mixin(WeatherEffectRenderer.class)
public abstract class RemovalsWeatherMixin {
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void mardexx$cancelWeatherRender(MultiBufferSource bufferSource, Vec3 camPos, WeatherRenderState state, CallbackInfo ci) {
        if (RemovalsFeature.rain()) {
            ci.cancel();
        }
    }

    @Inject(method = "tickRainParticles", at = @At("HEAD"), cancellable = true)
    private void mardexx$cancelRainParticles(ClientLevel level, Camera camera, int ticks, ParticleStatus status, int radius, CallbackInfo ci) {
        if (RemovalsFeature.rain()) {
            ci.cancel();
        }
    }
}
