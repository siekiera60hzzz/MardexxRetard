package ua.mardexx.retard.player.mixin;

import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.mardexx.retard.player.FuntimeEvents;
import ua.mardexx.retard.player.FuntimeTraps;
import ua.mardexx.retard.player.PlayerNetworkHelpers;

@Mixin(ClientPacketListener.class)
abstract class HelperPacketMixin {
    @Inject(method="handleTakeItemEntity",at=@At("HEAD"))
    private void mardexx$pickup(ClientboundTakeItemEntityPacket packet,CallbackInfo ci){FuntimeEvents.take(packet);}
    @Inject(method="handleContainerSetSlot",at=@At("HEAD"))
    private void mardexx$container(ClientboundContainerSetSlotPacket packet,CallbackInfo ci){FuntimeEvents.slot(packet);}
    @Inject(method="handleChunkBlocksUpdate",at=@At("TAIL"))
    private void mardexx$blocks(ClientboundSectionBlocksUpdatePacket packet,CallbackInfo ci){FuntimeTraps.changed(packet);}
    @Inject(method="handleRespawn",at=@At("HEAD"))
    private void mardexx$respawnReset(ClientboundRespawnPacket packet,CallbackInfo ci){PlayerNetworkHelpers.onRespawnPacket();}
}
