package ua.mardexx.retard.mixin.visual;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.mardexx.retard.visual.HandsAndViewModelFeature;

@Mixin(LivingEntity.class)
public abstract class SwingSpeedMixin {
    @Inject(method = "getCurrentSwingDuration()I", at = @At("RETURN"), cancellable = true)
    private void mardexx$modifySwingSpeed(CallbackInfoReturnable<Integer> cir) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null && (Object) this == mc.player) {
            cir.setReturnValue(HandsAndViewModelFeature.customSwingDuration(cir.getReturnValueI()));
        }
    }
}
