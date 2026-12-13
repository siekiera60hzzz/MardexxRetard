package ua.mardexx.retard.player.ghost;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import org.joml.Matrix4f;
import ua.mardexx.retard.mixin.visual.GameRendererAccess;

public record GhostRenderEvent(PoseStack getStack,float getPartialTicks,Matrix4f projection) {
    public static GhostRenderEvent from(WorldRenderContext context) {
        var mc=Minecraft.getInstance();
        float delta=mc.getDeltaTracker().getGameTimeDeltaPartialTick(false);
        float fov=((GameRendererAccess)mc.gameRenderer).mardexx$getFov(mc.gameRenderer.getMainCamera(),delta,true);
        return new GhostRenderEvent(context.matrices(),delta,mc.gameRenderer.getProjectionMatrix(fov));
    }
    public boolean copyProjectionMatrix(Matrix4f target){target.set(projection);return true;}
}
