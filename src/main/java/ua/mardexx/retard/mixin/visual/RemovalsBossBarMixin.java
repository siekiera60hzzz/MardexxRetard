package ua.mardexx.retard.mixin.visual;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.BossHealthOverlay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.mardexx.retard.visual.RemovalsFeature;

@Mixin(BossHealthOverlay.class)
public abstract class RemovalsBossBarMixin {
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void mardexx$hideBossBar(GuiGraphics g, CallbackInfo ci) {
        if (RemovalsFeature.bossBar()) {
            ci.cancel();
        }
    }
}
