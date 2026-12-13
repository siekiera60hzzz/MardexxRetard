package ua.mardexx.retard.mixin.misc;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.mardexx.retard.misc.MiscHelpers;

@Mixin(AbstractContainerScreen.class)
public abstract class MiscContainerScreenMixin {
    @Shadow
    protected Slot hoveredSlot;

    @Inject(method = "renderSlot", at = @At("HEAD"))
    private void mardexx$highlightSlot(GuiGraphics g, Slot slot, int mouseX, int mouseY, CallbackInfo ci) {
        if (slot == hoveredSlot) {
            MiscHelpers.onSlotHovered(slot);
        }
        MiscHelpers.renderSlotHighlight(g, slot.getItem(), slot.x, slot.y, slot.index, true);
    }

    @Inject(method = "renderSlot", at = @At("TAIL"))
    private void mardexx$renderSlotOverlay(GuiGraphics g, Slot slot, int mouseX, int mouseY, CallbackInfo ci) {
        MiscHelpers.renderSlotOverlay(g, slot.getItem(), slot.x, slot.y, slot.index);
    }
}
