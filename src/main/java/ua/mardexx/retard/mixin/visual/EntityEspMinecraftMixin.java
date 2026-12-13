package ua.mardexx.retard.mixin.visual;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.mardexx.retard.visual.EntityEspFeature;

@Mixin(Minecraft.class)
public abstract class EntityEspMinecraftMixin {
    @Inject(method = "shouldEntityAppearGlowing(Lnet/minecraft/world/entity/Entity;)Z", at = @At("HEAD"), cancellable = true)
    private void mardexx$enableEspGlow(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        if (EntityEspFeature.shouldGlow(entity)) {
            cir.setReturnValue(true);
        }
    }
}
