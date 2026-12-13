package ua.mardexx.retard.verification.mixin;

import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.network.protocol.Packet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.mardexx.retard.verification.CombatCheck;

@Mixin(ClientCommonPacketListenerImpl.class)
abstract class CombatPacketCheck {
    @Inject(method="send",at=@At("HEAD"))
    private void verify$packetOrder(Packet<?> packet,CallbackInfo ci) {CombatCheck.outbound(packet);}
}
