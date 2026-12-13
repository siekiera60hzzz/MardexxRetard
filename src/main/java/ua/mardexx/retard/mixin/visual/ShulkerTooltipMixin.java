package ua.mardexx.retard.mixin.visual;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.mardexx.retard.visual.ShulkerPreviewFeature;

@Mixin(AbstractContainerScreen.class)
public abstract class ShulkerTooltipMixin extends Screen {
    @Shadow
    protected Slot hoveredSlot;

    protected ShulkerTooltipMixin(Component title) {
        super(title);
    }

    @Inject(method = "renderTooltip(Lnet/minecraft/client/gui/GuiGraphics;II)V", at = @At("HEAD"), cancellable = true)
    private void mardexx$renderShulkerTooltip(GuiGraphics guiGraphics, int mouseX, int mouseY, CallbackInfo ci) {
        if (this.hoveredSlot != null && this.hoveredSlot.hasItem() && !this.hoveredSlot.getItem().isEmpty()) {
            if (ShulkerPreviewFeature.renderTooltip(guiGraphics, this.hoveredSlot.getItem(), mouseX, mouseY, this.width, this.height)) {
                ci.cancel();
            }
        }
    }
}
