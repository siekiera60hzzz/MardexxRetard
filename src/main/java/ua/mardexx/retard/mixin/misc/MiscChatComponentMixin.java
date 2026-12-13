package ua.mardexx.retard.mixin.misc;

import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import ua.mardexx.retard.misc.MiscAutomation;
import ua.mardexx.retard.misc.MiscHelpers;

@Mixin(ChatComponent.class)
public abstract class MiscChatComponentMixin {
    @ModifyVariable(
        method = "addMessage(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/GuiMessageTag;)V",
        at = @At("HEAD"),
        argsOnly = true
    )
    private Component mardexx$filterAndMergeChat(Component message) {
        Component masked = MiscHelpers.protectComponent(message);
        return MiscAutomation.mergeChatLine(masked);
    }
}
