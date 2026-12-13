package ua.mardexx.retard.mixin.visual;

import net.minecraft.client.Camera;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.mardexx.retard.visual.AnimationsFeature;
import ua.mardexx.retard.visual.ThirdPersonFeature;

@Mixin(Camera.class)
public abstract class ThirdPersonCameraMixin {
    @Unique
    private int mardexx$rotCallIndex;

    @Shadow
    protected void setRotation(float yRot, float xRot) {
    }

    @Shadow
    protected abstract float getMaxZoom(float maxZoom);

    @Inject(method = "setup", at = @At("HEAD"))
    private void mardexx$resetRotCount(Level level, Entity entity, boolean detached, boolean mirror, float partialTick, CallbackInfo ci) {
        this.mardexx$rotCallIndex = 0;
    }

    @ModifyVariable(method = "setup", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private boolean mardexx$forceDetached(boolean detached) {
        return ThirdPersonFeature.enabled() || detached;
    }

    @ModifyVariable(method = "setup", at = @At("HEAD"), argsOnly = true, ordinal = 1)
    private boolean mardexx$overrideMirror(boolean mirror) {
        return ThirdPersonFeature.enabled() ? ThirdPersonFeature.isFrontPerspective() : mirror;
    }

    @Redirect(
        method = "setup",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/Camera;getMaxZoom(F)F"
        )
    )
    private float mardexx$overrideCameraDistance(Camera instance, float vanillaMaxDistance) {
        float target = ThirdPersonFeature.enabled() ? ThirdPersonFeature.cameraDistance() : vanillaMaxDistance;
        float adjusted = AnimationsFeature.animatePerspective() ? AnimationsFeature.animateCameraDistance(target) : target;
        return this.getMaxZoom(adjusted);
    }

    @Redirect(
        method = "setup",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/Camera;setRotation(FF)V"
        )
    )
    private void mardexx$redirectFreeCameraRot(Camera instance, float yRot, float xRot) {
        int idx = this.mardexx$rotCallIndex++;
        if (ThirdPersonFeature.isFreeCameraControl()) {
            ThirdPersonFeature.syncInitialAngles(yRot, xRot);
            if (idx <= 1) {
                this.setRotation(ThirdPersonFeature.freeYaw(), ThirdPersonFeature.freePitch());
                return;
            }
            if (idx == 2) {
                this.setRotation(ThirdPersonFeature.freeYaw() + 180.0f, -ThirdPersonFeature.freePitch());
                return;
            }
        }
        this.setRotation(yRot, xRot);
    }
}
