package ua.mardexx.retard.player.mixin;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Input;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(LocalPlayer.class)
public interface HelperInputAccess {
    @Accessor("lastSentInput") void mardexx$lastSentInput(Input input);
}
