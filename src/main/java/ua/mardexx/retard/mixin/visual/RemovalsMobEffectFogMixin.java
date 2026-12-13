package ua.mardexx.retard.mixin.visual;

import net.minecraft.client.renderer.fog.environment.MobEffectFogEnvironment;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.material.FogType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.mardexx.retard.visual.RemovalsFeature;

@Mixin(MobEffectFogEnvironment.class)
public abstract class RemovalsMobEffectFogMixin {
    @Inject(method = "isApplicable", at = @At("HEAD"), cancellable = true)
    private void mardexx$removeBadEffectFog(FogType fogType, Entity entity, CallbackInfoReturnable<Boolean> cir) {
        if (RemovalsFeature.badEffects()) {
            cir.setReturnValue(false);
        }
    }
}
