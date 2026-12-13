package ua.mardexx.retard.player.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.network.protocol.Packet;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.mardexx.retard.player.PlayerNetworkHelpers;
import ua.mardexx.retard.player.PlayerWorldHelpers;

@Mixin(ClientCommonPacketListenerImpl.class)
public abstract class PlayerPacketSendMixin {
    @Shadow
    @Final
    protected Minecraft minecraft;

    @Inject(method = "send(Lnet/minecraft/network/protocol/Packet;)V", at = @At("HEAD"), cancellable = true)
    private void mardexx$onSendPlayerPacket(Packet<?> packet, CallbackInfo ci) {
        PlayerWorldHelpers.onOutboundPacket(minecraft, packet);
        if (PlayerNetworkHelpers.interceptBlinkPacket(minecraft, packet)) {
            ci.cancel();
        }
    }
}
