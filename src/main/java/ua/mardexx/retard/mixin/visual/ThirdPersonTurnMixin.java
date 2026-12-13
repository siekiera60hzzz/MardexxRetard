package ua.mardexx.retard.mixin.visual;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.mardexx.retard.visual.ThirdPersonFeature;

@Mixin(Entity.class)
public abstract class ThirdPersonTurnMixin {
    @Inject(method = "turn(DD)V", at = @At("HEAD"), cancellable = true)
    private void mardexx$interceptFreeCamTurn(double xRotDelta, double yRotDelta, CallbackInfo ci) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null && (Object) this == mc.player && ThirdPersonFeature.isFreeCameraControl()) {
            ThirdPersonFeature.turnFreeCamera(xRotDelta, yRotDelta);
            ci.cancel();
        }
    }
}
