package ua.mardexx.retard.mixin.visual;

import net.minecraft.client.renderer.entity.state.ItemEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import ua.mardexx.retard.visual.ItemPhysicsStateAccess;

@Mixin(ItemEntityRenderState.class)
public abstract class ItemEntityRenderStateMixin implements ItemPhysicsStateAccess {
    @Unique
    private boolean mardexx$onGround;

    @Override
    public boolean mardexx$onGround() {
        return this.mardexx$onGround;
    }

    @Override
    public void mardexx$setOnGround(boolean value) {
        this.mardexx$onGround = value;
    }
}
