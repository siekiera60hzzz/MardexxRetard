package ua.mardexx.retard.mixin.visual;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.scores.Objective;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.mardexx.retard.visual.RemovalsFeature;

@Mixin(Gui.class)
public abstract class RemovalsGuiMixin {
    @Inject(method = "displayScoreboardSidebar", at = @At("HEAD"), cancellable = true)
    private void mardexx$hideScoreboard(GuiGraphics g, Objective objective, CallbackInfo ci) {
        if (RemovalsFeature.scoreboard()) {
            ci.cancel();
        }
    }

    @Inject(method = "renderVignette", at = @At("HEAD"), cancellable = true)
    private void mardexx$hideVignette(GuiGraphics g, Entity entity, CallbackInfo ci) {
        if (RemovalsFeature.vignette() || RemovalsFeature.healthEffect()) {
            ci.cancel();
        }
    }

    @Inject(method = "renderEffects", at = @At("HEAD"), cancellable = true)
    private void mardexx$hideEffectsHud(GuiGraphics g, DeltaTracker delta, CallbackInfo ci) {
        if (RemovalsFeature.badEffects()) {
            ci.cancel();
        }
    }

    @Inject(method = "renderConfusionOverlay", at = @At("HEAD"), cancellable = true)
    private void mardexx$hideConfusion(GuiGraphics g, float intensity, CallbackInfo ci) {
        if (RemovalsFeature.badEffects()) {
            ci.cancel();
        }
    }
}
