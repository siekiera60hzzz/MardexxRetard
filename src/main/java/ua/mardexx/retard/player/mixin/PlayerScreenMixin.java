package ua.mardexx.retard.player.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.mardexx.retard.player.PlayerCombatHelpers;

@Mixin(AbstractContainerScreen.class)
public abstract class PlayerScreenMixin {
    @Shadow
    protected Slot hoveredSlot;

    @Inject(method = "containerTick", at = @At("TAIL"))
    private void mardexx$itemScrollerTick(CallbackInfo ci) {
        PlayerCombatHelpers.onContainerTick(Minecraft.getInstance(), hoveredSlot);
    }
}
