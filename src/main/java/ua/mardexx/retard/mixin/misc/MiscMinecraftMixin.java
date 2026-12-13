package ua.mardexx.retard.mixin.misc;

import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.mardexx.retard.misc.MiscModules;

@Mixin(Minecraft.class)
public abstract class MiscMinecraftMixin {
    @Inject(method = "startUseItem", at = @At("HEAD"), cancellable = true)
    private void mardexx$onStartUseItem(CallbackInfo ci) {
        if (MiscModules.onStartUseItem((Minecraft) (Object) this)) {
            ci.cancel();
        }
    }
}
