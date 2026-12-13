package ua.mardexx.retard.player.mixin;

import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Minecraft.class)
public interface PlayerMinecraftAccess {
    @Accessor("rightClickDelay")
    void mardexx$rightClickDelay(int delay);

    @Accessor("rightClickDelay")
    int mardexx$getRightClickDelay();
}
