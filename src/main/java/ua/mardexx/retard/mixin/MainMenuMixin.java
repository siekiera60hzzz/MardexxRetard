package ua.mardexx.retard.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import ua.mardexx.retard.ui.MardexxMainMenuScreen;

@Mixin(Minecraft.class)
public abstract class MainMenuMixin {
    @org.spongepowered.asm.mixin.injection.Inject(method="createTitle",at=@At("RETURN"),cancellable=true)
    private void mardexx$clientTitle(org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable<String> cir) {
        cir.setReturnValue(ua.mardexx.retard.ClientBrand.NAME+" | "+cir.getReturnValue());
    }
    @ModifyVariable(method = "setScreen", at = @At("HEAD"), argsOnly = true)
    private Screen mardexx$replaceTitleScreen(Screen screen) {
        if (screen instanceof TitleScreen
            && System.getProperty("mardexx.verification.focus", "").isEmpty()
            && !Boolean.getBoolean("mardexx.vanillaTitle")) {
            return new MardexxMainMenuScreen();
        }
        return screen;
    }
}
