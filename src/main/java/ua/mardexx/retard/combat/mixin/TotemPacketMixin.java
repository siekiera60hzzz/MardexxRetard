package ua.mardexx.retard.combat.mixin;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.mardexx.retard.combat.AutoTotem;
@Mixin(ClientPacketListener.class)
abstract class TotemPacketMixin {
    @Inject(method="handleEntityEvent",at=@At("TAIL"))
    private void mardexx$totem(ClientboundEntityEventPacket packet,CallbackInfo ci) {
        var mc=Minecraft.getInstance();if(packet.getEventId()==35 && mc.level!=null)AutoTotem.popped(packet.getEntity(mc.level));
    }
}
