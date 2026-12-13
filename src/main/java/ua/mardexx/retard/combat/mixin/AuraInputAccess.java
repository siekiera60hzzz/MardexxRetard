package ua.mardexx.retard.combat.mixin;

import net.minecraft.client.player.ClientInput;
import net.minecraft.world.phys.Vec2;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ClientInput.class)
public interface AuraInputAccess {
    @Accessor("moveVector") void mardexx$moveVector(Vec2 value);
}
