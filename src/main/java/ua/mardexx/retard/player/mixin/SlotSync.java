package ua.mardexx.retard.player.mixin;

import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(MultiPlayerGameMode.class)
public interface SlotSync {
    @Invoker("ensureHasSentCarriedItem")
    void mardexx$syncHand();
}
