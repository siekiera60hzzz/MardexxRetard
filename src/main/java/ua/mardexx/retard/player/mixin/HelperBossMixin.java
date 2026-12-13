package ua.mardexx.retard.player.mixin;

import net.minecraft.client.gui.components.BossHealthOverlay;
import net.minecraft.network.protocol.game.ClientboundBossEventPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.mardexx.retard.player.FuntimeHelper;

@Mixin(BossHealthOverlay.class)
abstract class HelperBossMixin {
    @Inject(method="update",at=@At("TAIL"))
    private void mardexx$helperBoss(ClientboundBossEventPacket packet,CallbackInfo ci) { FuntimeHelper.boss(packet); }
}
