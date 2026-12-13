package ua.mardexx.retard.mixin.visual;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.ItemEntityRenderer;
import net.minecraft.client.renderer.entity.state.ItemClusterRenderState;
import net.minecraft.client.renderer.entity.state.ItemEntityRenderState;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.item.ItemEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.mardexx.retard.visual.ItemPhysicsFeature;
import ua.mardexx.retard.visual.ItemPhysicsStateAccess;

@Mixin(ItemEntityRenderer.class)
public abstract class ItemPhysicsRendererMixin {
    @Shadow
    @Final
    private RandomSource random;

    @Shadow
    public static void submitMultipleFromCount(PoseStack poseStack, SubmitNodeCollector collector, int light,
                                               ItemClusterRenderState state, RandomSource random) {
    }

    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/item/ItemEntity;Lnet/minecraft/client/renderer/entity/state/ItemEntityRenderState;F)V", at = @At("TAIL"))
    private void mardexx$captureOnGround(ItemEntity entity, ItemEntityRenderState state, float partialTick, CallbackInfo ci) {
        if (state instanceof ItemPhysicsStateAccess access) {
            access.mardexx$setOnGround(entity.onGround());
        }
    }

    @Inject(method = "submit(Lnet/minecraft/client/renderer/entity/state/ItemEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V", at = @At("HEAD"), cancellable = true)
    private void mardexx$renderFlatPhysics(ItemEntityRenderState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState cam, CallbackInfo ci) {
        if (!ItemPhysicsFeature.enabled()) {
            return;
        }
        boolean onGround = state instanceof ItemPhysicsStateAccess access && access.mardexx$onGround();
        poseStack.pushPose();
        ItemPhysicsFeature.transformItem(poseStack, state, onGround);
        submitMultipleFromCount(poseStack, collector, state.lightCoords, state, this.random);
        poseStack.popPose();
        ci.cancel();
    }
}
