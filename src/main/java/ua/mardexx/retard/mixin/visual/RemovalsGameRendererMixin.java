package ua.mardexx.retard.mixin.visual;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.mardexx.retard.visual.RemovalsFeature;

@Mixin(GameRenderer.class)
public abstract class RemovalsGameRendererMixin {
    @Inject(method = "bobHurt", at = @At("HEAD"), cancellable = true)
    private void mardexx$removeHurtCameraShake(PoseStack poseStack, float partialTick, CallbackInfo ci) {
        if (RemovalsFeature.cameraShake()) {
            ci.cancel();
        }
    }

    @Inject(method = "displayItemActivation", at = @At("HEAD"), cancellable = true)
    private void mardexx$removeTotemAnimation(ItemStack stack, CallbackInfo ci) {
        if (RemovalsFeature.totemBreak() && stack.is(Items.TOTEM_OF_UNDYING)) {
            ci.cancel();
        }
    }
}
