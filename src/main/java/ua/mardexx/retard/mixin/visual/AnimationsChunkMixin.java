package ua.mardexx.retard.mixin.visual;

import net.minecraft.client.renderer.DynamicUniforms;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.util.Util;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import ua.mardexx.retard.visual.AnimationsFeature;

@Mixin(LevelRenderer.class)
public abstract class AnimationsChunkMixin {
    @Redirect(
        method = "prepareChunkRenders",
        at = @At(
            value = "NEW",
            target = "(Lorg/joml/Matrix4fc;IIIFII)Lnet/minecraft/client/renderer/DynamicUniforms$ChunkSectionInfo;"
        )
    )
    private DynamicUniforms.ChunkSectionInfo mardexx$animateChunkY(
        Matrix4fc modelView, int x, int y, int z, float visibility, int atlasWidth, int atlasHeight
    ) {
        float dy = AnimationsFeature.chunkOffsetY(x, y, z, Util.getMillis());
        if (dy != 0.0f) {
            Matrix4f shifted = new Matrix4f(modelView);
            shifted.translate(0.0f, dy, 0.0f);
            return new DynamicUniforms.ChunkSectionInfo(shifted, x, y, z, visibility, atlasWidth, atlasHeight);
        }
        return new DynamicUniforms.ChunkSectionInfo(modelView, x, y, z, visibility, atlasWidth, atlasHeight);
    }
}
