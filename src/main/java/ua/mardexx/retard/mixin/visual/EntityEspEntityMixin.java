package ua.mardexx.retard.mixin.visual;

import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.mardexx.retard.visual.EntityEspFeature;

@Mixin(Entity.class)
public abstract class EntityEspEntityMixin {
    @Inject(method = "getTeamColor()I", at = @At("HEAD"), cancellable = true)
    private void mardexx$overrideGlowColor(CallbackInfoReturnable<Integer> cir) {
        Entity self = (Entity) (Object) this;
        if (EntityEspFeature.shouldGlow(self)) {
            cir.setReturnValue(EntityEspFeature.glowColor(self));
        }
    }
}
