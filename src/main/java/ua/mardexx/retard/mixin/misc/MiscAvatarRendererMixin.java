package ua.mardexx.retard.mixin.misc;

import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.mardexx.retard.misc.MiscHelpers;

@Mixin(AvatarRenderer.class)
public abstract class MiscAvatarRendererMixin {
    @Inject(method = "getTextureLocation(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;)Lnet/minecraft/resources/Identifier;", at = @At("HEAD"), cancellable = true)
    private void mardexx$hidePlayerSkin(AvatarRenderState state, CallbackInfoReturnable<Identifier> cir) {
        if (MiscHelpers.hideSkins()) {
            cir.setReturnValue(DefaultPlayerSkin.getDefaultTexture());
        }
    }
}
