package ua.mardexx.retard.mixin.visual;

import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.mardexx.retard.visual.RemovalsFeature;

@Mixin(ItemBlockRenderTypes.class)
public abstract class RemovalsFluidLayerMixin {
    @Inject(method = "getRenderLayer(Lnet/minecraft/world/level/material/FluidState;)Lnet/minecraft/client/renderer/chunk/ChunkSectionLayer;", at = @At("HEAD"), cancellable = true)
    private static void mardexx$translucentLavaLayer(FluidState state, CallbackInfoReturnable<ChunkSectionLayer> cir) {
        if (state.is(FluidTags.LAVA) && RemovalsFeature.isTransparentLavaActive()) {
            cir.setReturnValue(ChunkSectionLayer.TRANSLUCENT);
        }
    }
}
