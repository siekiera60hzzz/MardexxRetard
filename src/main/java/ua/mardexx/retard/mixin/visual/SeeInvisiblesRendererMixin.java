package ua.mardexx.retard.mixin.visual;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.mardexx.retard.visual.SeeInvisiblesFeature;
import ua.mardexx.retard.visual.SeeInvisiblesStateAccess;

@Mixin(LivingEntityRenderer.class)
public abstract class SeeInvisiblesRendererMixin<T extends LivingEntity, S extends LivingEntityRenderState> {
    @Unique
    private S mardexx$currentState;

    @Shadow
    public abstract Identifier getTextureLocation(S state);

    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;F)V", at = @At("TAIL"))
    private void mardexx$markRevealed(T entity, S state, float partialTick, CallbackInfo ci) {
        if (state instanceof SeeInvisiblesStateAccess access) {
            access.mardexx$setRevealedInvisible(SeeInvisiblesFeature.shouldReveal(entity));
        }
    }

    @Inject(method = "submit(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V", at = @At("HEAD"))
    private void mardexx$captureState(S state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState cam, CallbackInfo ci) {
        this.mardexx$currentState = state;
    }

    @Inject(method = "submit(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V", at = @At("RETURN"))
    private void mardexx$clearState(S state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState cam, CallbackInfo ci) {
        this.mardexx$currentState = null;
    }

    @Inject(method = "getRenderType(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;ZZZ)Lnet/minecraft/client/renderer/rendertype/RenderType;", at = @At("HEAD"), cancellable = true)
    private void mardexx$useTranslucentType(S state, boolean visible, boolean translucent, boolean glowing, CallbackInfoReturnable<RenderType> cir) {
        if (state instanceof SeeInvisiblesStateAccess access && access.mardexx$revealedInvisible()) {
            cir.setReturnValue(RenderTypes.itemEntityTranslucentCull(this.getTextureLocation(state)));
        }
    }

    @ModifyArg(
        method = "submit(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V",
        require = 0,
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V"
        ),
        index = 6
    )
    private int mardexx$overrideInvisibleAlpha(int tintColor) {
        if (this.mardexx$currentState instanceof SeeInvisiblesStateAccess access && access.mardexx$revealedInvisible()) {
            return SeeInvisiblesFeature.tintColor(tintColor);
        }
        return tintColor;
    }
}
