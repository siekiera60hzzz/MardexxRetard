package ua.mardexx.retard.mixin.visual;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.mardexx.retard.visual.RemovalsFeature;

@Mixin(Screen.class)
public abstract class RemovalsContainerBgMixin {
    @Inject(method = "renderTransparentBackground", at = @At("HEAD"), cancellable = true)
    private void mardexx$removeContainerDarkBg(GuiGraphics g, CallbackInfo ci) {
        if (Minecraft.getInstance().level != null && RemovalsFeature.containerBackground()) {
            ci.cancel();
        }
    }

    @Inject(method = "renderBlurredBackground", at = @At("HEAD"), cancellable = true)
    private void mardexx$removeContainerBlurBg(GuiGraphics g, CallbackInfo ci) {
        if (Minecraft.getInstance().level != null && RemovalsFeature.containerBackground()) {
            ci.cancel();
        }
    }
}
