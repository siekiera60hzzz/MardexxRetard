package ua.mardexx.retard.mixin.misc;

import java.util.List;
import net.minecraft.client.GuiMessage;
import net.minecraft.client.gui.components.ChatComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ChatComponent.class)
public interface MiscChatMixin {
    @Accessor("allMessages")
    List<GuiMessage> mardexx$allMessages();

    @Invoker("refreshTrimmedMessages")
    void mardexx$refreshTrimmedMessages();
}
