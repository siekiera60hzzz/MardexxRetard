package ua.mardexx.retard.mixin.visual;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import ua.mardexx.retard.visual.SeeInvisiblesStateAccess;

@Mixin(LivingEntityRenderState.class)
public abstract class SeeInvisiblesRenderStateMixin implements SeeInvisiblesStateAccess {
    @Unique
    private boolean mardexx$revealedInvisible;

    @Override
    public boolean mardexx$revealedInvisible() {
        return this.mardexx$revealedInvisible;
    }

    @Override
    public void mardexx$setRevealedInvisible(boolean value) {
        this.mardexx$revealedInvisible = value;
    }
}
