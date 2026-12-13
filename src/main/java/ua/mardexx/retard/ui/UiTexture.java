package ua.mardexx.retard.ui;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import net.minecraft.client.renderer.texture.DynamicTexture;

/** Linear sampling preserves the original antialiasing when the GUI is scaled. */
final class UiTexture extends DynamicTexture {
    UiTexture(String name,NativeImage pixels) {
        super(()->name,pixels);
        sampler=RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
    }
}
