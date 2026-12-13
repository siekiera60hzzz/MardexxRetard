package ua.mardexx.retard.player.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.mardexx.retard.player.PlayerCombatHelpers;
import ua.mardexx.retard.player.PlayerWorldHelpers;

@Mixin(LocalPlayer.class)
public abstract class PlayerEntityTraceMixin {
    @Inject(method = "drop", at = @At("HEAD"), cancellable = true)
    private void mardexx$preventLockedDrop(boolean entireStack, CallbackInfoReturnable<Boolean> cir) {
        if (PlayerCombatHelpers.blocksHotbarDrop(Minecraft.getInstance())) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "raycastHitResult", at = @At("RETURN"), cancellable = true)
    private void mardexx$ignoreEntityTrace(float partialTick, Entity camera, CallbackInfoReturnable<HitResult> cir) {
        HitResult current = cir.getReturnValue();
        if (current instanceof EntityHitResult ehr && camera != null
            && PlayerWorldHelpers.shouldIgnoreEntityHit(ehr.getEntity())) {
            LocalPlayer self = (LocalPlayer) (Object) this;
            cir.setReturnValue(camera.pick(self.blockInteractionRange(), partialTick, false));
        }
    }
}
