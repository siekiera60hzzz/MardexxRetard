package ua.mardexx.retard.player.mixin;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.network.DisconnectionDetails;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.mardexx.retard.player.FuntimeAnnouncements;
@Mixin(ClientCommonPacketListenerImpl.class)
abstract class HelperDisconnectMixin {
    @Inject(method="onDisconnect",at=@At("HEAD"))
    private void mardexx$banNotice(DisconnectionDetails details,CallbackInfo ci){FuntimeAnnouncements.disconnected(details.reason());}
}
