package ua.mardexx.retard.combat.mixin;

import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(LocalPlayer.class)
public interface AuraPlayerAccess {
    @Accessor("wasSprinting") boolean mardexx$reportedSprinting();
}
