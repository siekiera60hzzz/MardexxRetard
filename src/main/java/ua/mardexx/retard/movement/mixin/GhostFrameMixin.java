package ua.mardexx.retard.movement.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.joml.Matrix4f;
import org.joml.Vector4f;

@Mixin(net.minecraft.client.renderer.LevelRenderer.class)
abstract class GhostFrameMixin {
    @Inject(method="renderLevel",at=@At("HEAD"))
    private void mardexx$captureGhostFrame(com.mojang.blaze3d.resource.GraphicsResourceAllocator allocator,
            net.minecraft.client.DeltaTracker delta,boolean outline,net.minecraft.client.Camera camera,
            Matrix4f view,Matrix4f projection,Matrix4f culling,com.mojang.blaze3d.buffers.GpuBufferSlice fog,
            Vector4f fogColor,boolean sky,CallbackInfo ci) {
        ua.mardexx.retard.player.ghost.GhostRenderEvent.capture(view,projection);
    }
}
