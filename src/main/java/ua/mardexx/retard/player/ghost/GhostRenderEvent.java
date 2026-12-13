package ua.mardexx.retard.player.ghost;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import org.joml.Matrix4f;
import ua.mardexx.retard.mixin.visual.GameRendererAccess;

public record GhostRenderEvent(PoseStack getStack,float getPartialTicks,Matrix4f projection) {
    private static final Matrix4f frameView=new Matrix4f(),frameProjection=new Matrix4f();
    public static void capture(Matrix4f view,Matrix4f projection){frameView.set(view);frameProjection.set(projection);}
    public static GhostRenderEvent from(WorldRenderContext context) {
        var mc=Minecraft.getInstance();
        float delta=mc.getDeltaTracker().getGameTimeDeltaPartialTick(false);
        var matrices=new PoseStack();
        matrices.last().pose().set(frameView);
        return new GhostRenderEvent(matrices,delta,new Matrix4f(frameProjection));
    }
    public boolean copyProjectionMatrix(Matrix4f target){target.set(projection);return true;}
}
