package ua.mardexx.retard.mixin.misc;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ClientboundResourcePackPushPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.mardexx.retard.misc.MiscModules;

@Mixin(ClientCommonPacketListenerImpl.class)
public abstract class MiscCommonPacketMixin {
    @Shadow
    @Final
    protected Minecraft minecraft;

    @Inject(method = "handleResourcePackPush", at = @At("HEAD"), cancellable = true)
    private void mardexx$spoofResourcePack(ClientboundResourcePackPushPacket packet, CallbackInfo ci) {
        if (MiscModules.handleResourcePackPush(minecraft, packet)) {
            ci.cancel();
        }
    }

    @Inject(method = "send(Lnet/minecraft/network/protocol/Packet;)V", at = @At("HEAD"), cancellable = true)
    private void mardexx$onSendPacket(Packet<?> packet, CallbackInfo ci) {
        if (packet instanceof ServerboundContainerClosePacket close && MiscModules.cancelContainerClose(minecraft, close)) {
            ci.cancel();
        }
    }
}
