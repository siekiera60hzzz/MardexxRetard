package ua.mardexx.retard.mixin.visual;

import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.mardexx.retard.visual.RemovalsFeature;
import ua.mardexx.retard.visual.TagsFeature;

@Mixin(LivingEntityRenderer.class)
public abstract class RemovalsLivingEntityRendererMixin<T extends LivingEntity, S extends LivingEntityRenderState> {
    @Inject(method = "shouldShowName(Lnet/minecraft/world/entity/LivingEntity;D)Z", at = @At("HEAD"), cancellable = true)
    private void mardexx$hideLivingNameTag(T entity, double distSq, CallbackInfoReturnable<Boolean> cir) {
        if ((RemovalsFeature.holograms() && entity instanceof ArmorStand) || TagsFeature.hidesVanillaNameTag(entity)) {
            cir.setReturnValue(false);
        }
    }
}
