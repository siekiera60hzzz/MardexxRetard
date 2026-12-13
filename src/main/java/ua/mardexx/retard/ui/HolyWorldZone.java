package ua.mardexx.retard.ui;

import com.mojang.blaze3d.pipeline.*;
import com.mojang.blaze3d.vertex.*;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.rendertype.*;
import net.minecraft.resources.Identifier;
import ua.mardexx.retard.player.HolyWorldHelper;

/** Source 30-block stun cube enlarged by .05 on every side. */
public final class HolyWorldZone {
    private static final RenderPipeline PIPE=RenderPipelines.register(RenderPipeline.builder(RenderPipelines.MATRICES_PROJECTION_SNIPPET)
            .withLocation(Identifier.fromNamespaceAndPath("mardexx","pipeline/holy_zone")).withVertexShader("core/position_color").withFragmentShader("core/position_color")
            .withVertexFormat(DefaultVertexFormat.POSITION_COLOR,VertexFormat.Mode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthWrite(false).withCull(false).build());
    private static final RenderType TYPE=RenderType.create("mardexx_holy_zone",RenderSetup.builder(PIPE).createRenderSetup());
    public static void init(){WorldRenderEvents.AFTER_ENTITIES.register(context->{
        var mc=Minecraft.getInstance();if(!HolyWorldHelper.showZone(mc))return;
        var position=mc.player.getPosition(mc.getDeltaTracker().getGameTimeDeltaPartialTick(false)).subtract(context.worldState().cameraRenderState.pos);
        var pose=context.matrices();pose.pushPose();pose.translate(position.x,position.y,position.z);
        var consumers=context.consumers();
        var bufferSource=consumers instanceof MultiBufferSource.BufferSource bs ? bs : null;
        var out=consumers.getBuffer(TYPE);float r=15.05f;
        int accent=AuraVisuals.theme(0),color=accent&0xffffff|0x78000000;
        float[][] vertices={{-r,-r,-r},{r,-r,-r},{r,r,-r},{-r,r,-r},{-r,-r,r},{r,-r,r},{r,r,r},{-r,r,r}};
        int[][] faces={{0,1,2,3},{4,7,6,5},{0,4,5,1},{3,2,6,7},{0,3,7,4},{1,5,6,2}};
        for(var face:faces)for(int i:face){var v=vertices[i];out.addVertex(pose.last(),v[0],v[1],v[2]).setColor(color);}
        if(bufferSource!=null)bufferSource.endBatch(TYPE);
        // Screen-space width two, matching the reference GL line width.
        var lines=consumers.getBuffer(RenderTypes.LINES);
        int[][] edges={{0,1},{1,2},{2,3},{3,0},{4,5},{5,6},{6,7},{7,4},{0,4},{1,5},{2,6},{3,7}};
        for(var edge:edges){var a=vertices[edge[0]];var b=vertices[edge[1]];float x=b[0]-a[0],y=b[1]-a[1],z=b[2]-a[2];float length=(float)Math.sqrt(x*x+y*y+z*z);
            lines.addVertex(pose.last(),a[0],a[1],a[2]).setColor(accent).setNormal(pose.last(),x/length,y/length,z/length).setLineWidth(2);
            lines.addVertex(pose.last(),b[0],b[1],b[2]).setColor(accent).setNormal(pose.last(),x/length,y/length,z/length).setLineWidth(2);
        }
        if(bufferSource!=null)bufferSource.endBatch(RenderTypes.LINES);
        pose.popPose();
    });}
    private HolyWorldZone() {}
}
