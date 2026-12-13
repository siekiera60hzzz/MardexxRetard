package ua.mardexx.retard.mixin.visual;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.block.LiquidBlockRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.mardexx.retard.visual.RemovalsFeature;

@Mixin(LiquidBlockRenderer.class)
public abstract class RemovalsLiquidBlockMixin {
    @Inject(method = "tesselate", at = @At("HEAD"))
    private void mardexx$pushLiquidAlpha(BlockAndTintGetter getter, BlockPos pos, VertexConsumer vc,
                                           BlockState blockState, FluidState fluidState, CallbackInfo ci) {
        RemovalsFeature.pushLiquidRender(fluidState);
    }

    @Inject(method = "tesselate", at = @At("RETURN"))
    private void mardexx$popLiquidAlpha(BlockAndTintGetter getter, BlockPos pos, VertexConsumer vc,
                                          BlockState blockState, FluidState fluidState, CallbackInfo ci) {
        RemovalsFeature.popLiquidRender();
    }

    @ModifyArg(
        method = "vertex",
        at = @At(
            value = "INVOKE",
            target = "Lcom/mojang/blaze3d/vertex/VertexConsumer;setColor(FFFF)Lcom/mojang/blaze3d/vertex/VertexConsumer;"
        ),
        index = 3
    )
    private float mardexx$applyLavaAlpha(float alpha) {
        return RemovalsFeature.currentLiquidAlpha() * alpha;
    }
}
