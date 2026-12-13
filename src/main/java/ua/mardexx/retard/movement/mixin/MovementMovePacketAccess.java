package ua.mardexx.retard.movement.mixin;

import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ServerboundMovePlayerPacket.class)
public interface MovementMovePacketAccess {
    @Accessor("onGround")
    boolean mardexx$onGround();

    @Mutable
    @Accessor("onGround")
    void mardexx$onGround(boolean value);

    @Mutable
    @Accessor("x")
    void mardexx$x(double value);

    @Mutable
    @Accessor("z")
    void mardexx$z(double value);
}
