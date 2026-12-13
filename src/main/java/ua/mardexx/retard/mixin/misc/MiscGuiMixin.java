package ua.mardexx.retard.mixin.misc;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Team;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.mardexx.retard.misc.MiscHelpers;

@Mixin(Gui.class)
public abstract class MiscGuiMixin {
    @Inject(method = "renderSlot", at = @At("HEAD"))
    private void mardexx$highlightHotbarSlot(GuiGraphics g, int x, int y, DeltaTracker delta, Player player, ItemStack stack, int seed, CallbackInfo ci) {
        MiscHelpers.renderSlotHighlight(g, stack, x, y, -1, false);
    }

    @Redirect(
        method = "method_55439",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/world/scores/PlayerTeam;formatNameForTeam(Lnet/minecraft/world/scores/Team;Lnet/minecraft/network/chat/Component;)Lnet/minecraft/network/chat/MutableComponent;")
    )
    private MutableComponent mardexx$spoofScoreboardEntry(Team team, Component name) {
        return MiscHelpers.spoofScoreboardLine(PlayerTeam.formatNameForTeam(team, name));
    }
}
