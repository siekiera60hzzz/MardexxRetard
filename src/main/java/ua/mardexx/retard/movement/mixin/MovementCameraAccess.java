package ua.mardexx.retard.movement.mixin;

import net.minecraft.client.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Camera.class)
public interface MovementCameraAccess {
    @Invoker("setPosition")
    void mardexx$setPosition(double x, double y, double z);

    @Invoker("setRotation")
    void mardexx$setRotation(float yaw, float pitch);
}
