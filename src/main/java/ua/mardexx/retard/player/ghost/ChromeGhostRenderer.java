package ua.mardexx.retard.player.ghost;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import ua.mardexx.retard.player.ghost.GhostRenderEvent;
import net.minecraft.client.Minecraft;
import com.mojang.blaze3d.shaders.UniformType;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

/** Cached beveled geometry with separately blurred chrome and an emissive edge mask. */
public final class ChromeGhostRenderer implements AutoCloseable {
    private static final int UNIFORMS=208;
    private final ByteBuffer mesh=ByteBuffer.allocateDirect(RoundedGhostMesh.BYTES).order(ByteOrder.nativeOrder());
    private final ByteBuffer edges=ByteBuffer.allocateDirect(GhostEdgeMesh.BYTES).order(ByteOrder.nativeOrder());
    private final ByteBuffer data=ByteBuffer.allocateDirect(UNIFORMS).order(ByteOrder.nativeOrder());
    private final ByteBuffer filterData=ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder());
    private final Matrix4f projection=new Matrix4f(),view=new Matrix4f(),combined=new Matrix4f();
    private RenderPipeline surface,surfaceMask,columns,columnMask,filter,composite;
    private GpuBuffer vertices,edgeVertices,uniform,filterUniform;
    private GpuTexture scene;
    private GpuTextureView sceneView;
    private GpuTexture mask,ping,pong;
    private GpuTextureView maskView,pingView,pongView;
    private GpuTexture glowPing,glowPong;
    private GpuTextureView glowPingView,glowPongView;
    private int width,height;
    private float hx,hy,hz,rounding;
    private float edgeRadius;
    private final ChromePlayerPose playerPose=new ChromePlayerPose();
    private final GpuBuffer[] playerVertices=new GpuBuffer[6],playerEdges=new GpuBuffer[6];
    private final float[] playerDimensions=new float[24];
    private final Matrix4f worldView=new Matrix4f(),worldCombined=new Matrix4f(),partModel=new Matrix4f();
    private int drawPart=-1;
    private float drawHx,drawHy,drawHz,drawR;
    private boolean maskNeedsClear;
    private float opacity=1F;
    public void setOpacity(float value){opacity=Float.isFinite(value)?Math.max(0F,Math.min(1F,value)):1F;}

    public void render(GhostRenderEvent event,AABB bounds,Vec3 position,int color,float alpha,
                       boolean fill,float blur,float glow,float radius) {
        Minecraft mc=Minecraft.getInstance();
        if(alpha<=0.001F || !event.copyProjectionMatrix(projection))return;
        Vec3 camera=mc.gameRenderer.getMainCamera().position();
        float x=(float)(position.x+(bounds.minX+bounds.maxX)*.5-mc.player.getX()-camera.x);
        float y=(float)(position.y+(bounds.minY+bounds.maxY)*.5-mc.player.getY()-camera.y);
        float z=(float)(position.z+(bounds.minZ+bounds.maxZ)*.5-mc.player.getZ()-camera.z);
        if(x*x+y*y+z*z>16384F)return;
        init();
        float nx=(float)bounds.getXsize()*.5F,ny=(float)bounds.getYsize()*.5F,nz=(float)bounds.getZsize()*.5F;
        float r=Math.max(.005F,Math.min(radius,Math.min(nx,Math.min(ny,nz))*.4F));
        var encoder=RenderSystem.getDevice().createCommandEncoder();
        if(nx!=hx || ny!=hy || nz!=hz || rounding!=r) {
            hx=nx;hy=ny;hz=nz;rounding=r;RoundedGhostMesh.write(mesh,hx,hy,hz,r);
            encoder.writeToBuffer(vertices.slice(),mesh);
            GhostEdgeMesh.write(edges,hx-r*.55F,hy-r*.55F,hz-r*.55F);
            encoder.writeToBuffer(edgeVertices.slice(),edges);
        }
        var fb=mc.getMainRenderTarget();
        ensureScene(fb.width,fb.height);
        encoder.copyTextureToTexture(fb.getColorTexture(),scene,0,0,0,0,0,width,height);
        view.set(event.getStack().last().pose());combined.set(projection).mul(view);
        drawPart=-1;drawHx=hx;drawHy=hy;drawHz=hz;drawR=rounding;
        float clipW=Math.abs(combined.m03()*x+combined.m13()*y+combined.m23()*z+combined.m33());
        edgeRadius=Math.max(r*.6F,4.6F*Math.max(.01F,clipW)/(height*Math.max(.001F,Math.abs(projection.m11()))));
        GpuTextureView chrome=chromeTexture(fill,blur);
        draw(surface,x,y,z,color,alpha,fill,blur,glow,false,fb.getColorTextureView(),chrome,false);
        if(glow>0F && !fill)draw(columns,x,y,z,color,alpha,false,blur,glow,false,fb.getColorTextureView(),sceneView,true);
        if(glow>0F) {
            maskNeedsClear=true;
            draw(fill?surfaceMask:columnMask,x,y,z,color,alpha,fill,blur,glow,true,maskView,sceneView,!fill);
            // Unit-texel Gaussian kernels prevent repeated/striped copies of thin edges.
            compositeGlow(color,alpha,glow,fill);
        }
    }
    /** The same scene/material and bloom are prepared once for all six animated body parts. */
    public void renderPlayer(GhostRenderEvent event,AbstractClientPlayer player,Vec3 position,int color,float alpha,
                             boolean fill,float blur,float glow,float radius) {
        Minecraft mc=Minecraft.getInstance();
        if(alpha<=.001F || !event.copyProjectionMatrix(projection))return;
        Vec3 camera=mc.gameRenderer.getMainCamera().position();
        float x=(float)(position.x-camera.x),y=(float)(position.y-camera.y),z=(float)(position.z-camera.z);
        if(x*x+y*y+z*z>16384F || !playerPose.update(player,event.getPartialTicks()))return;
        init();var fb=mc.getMainRenderTarget();ensureScene(fb.width,fb.height);
        var encoder=RenderSystem.getDevice().createCommandEncoder();
        encoder.copyTextureToTexture(fb.getColorTexture(),scene,0,0,0,0,0,width,height);
        GpuTextureView chrome=chromeTexture(fill,blur);
        worldView.set(event.getStack().last().pose());worldCombined.set(projection).mul(worldView);
        for(int i=0;i<6;i++) {
            preparePart(i,x,y,z,radius);
            draw(surface,0,0,0,color,alpha,fill,blur,glow,false,fb.getColorTextureView(),chrome,false);
            if(glow>0F && !fill)draw(columns,0,0,0,color,alpha,false,blur,glow,false,fb.getColorTextureView(),sceneView,true);
        }
        if(glow>0F) {
            maskNeedsClear=true;
            for(int i=0;i<6;i++) {
                preparePart(i,x,y,z,radius);
                draw(fill?surfaceMask:columnMask,0,0,0,color,alpha,fill,blur,glow,true,maskView,sceneView,!fill);
            }
            compositeGlow(color,alpha,glow,fill);
        }
        drawPart=-1;
    }
    private void preparePart(int index,float x,float y,float z,float radius) {
        drawPart=index;drawHx=playerPose.half[index*3];drawHy=playerPose.half[index*3+1];drawHz=playerPose.half[index*3+2];
        drawR=Math.max(.005F,Math.min(radius,Math.min(drawHx,Math.min(drawHy,drawHz))*.4F));
        int at=index*4;
        if(playerVertices[index]==null || playerDimensions[at]!=drawHx || playerDimensions[at+1]!=drawHy || playerDimensions[at+2]!=drawHz || playerDimensions[at+3]!=drawR) {
            if(playerVertices[index]==null)playerVertices[index]=RenderSystem.getDevice().createBuffer(() -> "Chrome player part",40,RoundedGhostMesh.BYTES);
            if(playerEdges[index]==null)playerEdges[index]=RenderSystem.getDevice().createBuffer(() -> "Chrome player edges",40,GhostEdgeMesh.BYTES);
            RoundedGhostMesh.write(mesh,drawHx,drawHy,drawHz,drawR);GhostEdgeMesh.write(edges,drawHx-drawR*.55F,drawHy-drawR*.55F,drawHz-drawR*.55F);
            var encoder=RenderSystem.getDevice().createCommandEncoder();encoder.writeToBuffer(playerVertices[index].slice(),mesh);encoder.writeToBuffer(playerEdges[index].slice(),edges);
            playerDimensions[at]=drawHx;playerDimensions[at+1]=drawHy;playerDimensions[at+2]=drawHz;playerDimensions[at+3]=drawR;
        }
        partModel.identity().translate(x,y,z).mul(playerPose.parts[index]);
        combined.set(worldCombined).mul(partModel);view.set(worldView).mul(partModel);
        float scale=(float)Math.sqrt(view.m00()*view.m00()+view.m01()*view.m01()+view.m02()*view.m02());
        edgeRadius=Math.max(drawR*.6F,4.6F*Math.max(.01F,Math.abs(combined.m33()))/(height*Math.max(.001F,Math.abs(projection.m11())*scale)));
    }
    private void init() {
        if(surface==null) {
            VertexFormat format=VertexFormat.builder().add("Position",VertexFormatElement.POSITION).build();
            surface=pipeline("chrome_ghost",format,BlendFunction.TRANSLUCENT,true,"chrome_ghost");
            surfaceMask=pipeline("chrome_ghost_surface_mask",format,BlendFunction.LIGHTNING,true,"chrome_ghost");
            VertexFormat edgeFormat=VertexFormat.builder().add("Position",VertexFormatElement.POSITION).add("Color",VertexFormatElement.COLOR).build();
            columns=pipeline("chrome_ghost_columns",edgeFormat,BlendFunction.TRANSLUCENT,true,"chrome_ghost_edges");
            columnMask=pipeline("chrome_ghost_column_mask",edgeFormat,BlendFunction.LIGHTNING,false,"chrome_ghost_edges");
            filter=filterPipeline("chrome_filter",false);
            composite=filterPipeline("chrome_bloom",true);
        }
        if(vertices==null)vertices=RenderSystem.getDevice().createBuffer(() -> "FakeLag rounded ghost",40,RoundedGhostMesh.BYTES);
        if(edgeVertices==null)edgeVertices=RenderSystem.getDevice().createBuffer(() -> "FakeLag round light columns",40,GhostEdgeMesh.BYTES);
        if(uniform==null)uniform=RenderSystem.getDevice().createBuffer(() -> "FakeLag chrome data",136,UNIFORMS);
        if(filterUniform==null)filterUniform=RenderSystem.getDevice().createBuffer(() -> "FakeLag filter data",136,32);
    }
    private GpuTextureView chromeTexture(boolean fill,float blur) {
        if(!fill || blur<=.001F)return sceneView;
        GpuTextureView source=sceneView;
        for(int level=0;level<4;level++) {
            float spread=4F*(1F+blur*((1<<level)-1F));
            filter(source,pingView,spread/width,0F,false,0,1F,false);
            filter(pingView,pongView,0F,spread/height,false,0,1F,false);source=pongView;
        }
        return pongView;
    }
    private void compositeGlow(int color,float alpha,float glow,boolean filled) {
        filter(maskView,glowPingView,2F/width,0F,false,0,1F,false);
        filter(glowPingView,glowPongView,0F,2F/height,false,0,1F,false);
        filter(glowPongView,glowPingView,2F/width,0F,false,0,1F,false);
        filter(glowPingView,glowPongView,0F,2F/height,false,0,1F,false);
        filter(glowPongView,Minecraft.getInstance().getMainRenderTarget().getColorTextureView(),0F,0F,true,color,alpha*glow*opacity,filled);
    }
    private static RenderPipeline filterPipeline(String name,boolean additive) {
        var builder=RenderPipeline.builder(new RenderPipeline.Snippet[0]).withLocation(Identifier.fromNamespaceAndPath("mardexx","3d/"+name))
            .withVertexShader(Identifier.fromNamespaceAndPath("mardexx","3d/ghost_filter")).withFragmentShader(Identifier.fromNamespaceAndPath("mardexx","3d/ghost_filter"))
            .withVertexFormat(VertexFormat.builder().build(),VertexFormat.Mode.TRIANGLES)
            .withUniform("FilterData",UniformType.UNIFORM_BUFFER).withSampler("SourceTexture")
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false);
        if(additive)builder.withBlend(BlendFunction.LIGHTNING);
        return builder.build();
    }
    private static RenderPipeline pipeline(String name,VertexFormat format,BlendFunction blend,boolean cull,String vertexShader) {
        return RenderPipeline.builder(new RenderPipeline.Snippet[0]).withLocation(Identifier.fromNamespaceAndPath("mardexx","3d/"+name))
            .withVertexShader(Identifier.fromNamespaceAndPath("mardexx","3d/"+vertexShader))
            .withFragmentShader(Identifier.fromNamespaceAndPath("mardexx","3d/chrome_ghost"))
            .withVertexFormat(format,VertexFormat.Mode.TRIANGLES).withUniform("GhostData",UniformType.UNIFORM_BUFFER)
            .withSampler("SceneTexture").withBlend(blend).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withDepthWrite(false).withCull(cull).build();
    }
    private void draw(RenderPipeline pipeline,float x,float y,float z,int color,float alpha,boolean fill,float blur,
                      float glow,boolean shell,GpuTextureView target,GpuTextureView source,boolean edgePass) {
        data.clear();combined.get(0,data);view.get(64,data);data.position(128);
        data.putFloat(x).putFloat(y).putFloat(z).putFloat(opacity);
        data.putFloat(drawHx).putFloat(drawHy).putFloat(drawHz).putFloat(drawR);
        data.putFloat((color>>16&255)/255F).putFloat((color>>8&255)/255F).putFloat((color&255)/255F).putFloat(alpha);
        data.putFloat(width).putFloat(height).putFloat(blur).putFloat(fill?1F:0F);
        data.putFloat(edgePass?edgeRadius:0F).putFloat(1F).putFloat(glow).putFloat(edgePass?(shell?3F:2F):(shell?1F:0F));data.flip();
        var encoder=RenderSystem.getDevice().createCommandEncoder();encoder.writeToBuffer(uniform.slice(),data);
        var fb=Minecraft.getInstance().getMainRenderTarget();
        boolean clear=shell && maskNeedsClear;if(shell)maskNeedsClear=false;
        try(RenderPass pass=encoder.createRenderPass(() -> "Chrome ghost",target,clear?OptionalInt.of(0):OptionalInt.empty(),shell?null:fb.getDepthTextureView(),OptionalDouble.empty())) {
            pass.setPipeline(pipeline);pass.setUniform("GhostData",uniform);
            pass.setVertexBuffer(0,drawPart<0 ? (edgePass?edgeVertices:vertices) : (edgePass?playerEdges[drawPart]:playerVertices[drawPart]));
            pass.bindTexture("SceneTexture",source,RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            pass.draw(0,edgePass?GhostEdgeMesh.VERTICES:RoundedGhostMesh.VERTICES);
        }
    }
    private void filter(GpuTextureView source,GpuTextureView target,float dx,float dy,boolean bloom,int color,float strength,boolean silhouette) {
        filterData.clear();filterData.putFloat(dx).putFloat(dy).putFloat(bloom?1F:0F).putFloat(silhouette?1F:0F);
        filterData.putFloat((color>>16&255)/255F).putFloat((color>>8&255)/255F).putFloat((color&255)/255F).putFloat(strength);filterData.flip();
        var encoder=RenderSystem.getDevice().createCommandEncoder();encoder.writeToBuffer(filterUniform.slice(),filterData);
        try(RenderPass pass=encoder.createRenderPass(() -> "FakeLag soft chrome/bloom",target,OptionalInt.empty(),null,OptionalDouble.empty())) {
            pass.setPipeline(bloom?composite:filter);pass.setUniform("FilterData",filterUniform);
            pass.bindTexture("SourceTexture",source,RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            pass.draw(0,3);
        }
    }
    private void ensureScene(int w,int h) {
        if(scene!=null && w==width && h==height)return;
        releaseScene();width=w;height=h;
        scene=RenderSystem.getDevice().createTexture(() -> "FakeLag chrome scene",5,TextureFormat.RGBA8,w,h,1,1);
        sceneView=RenderSystem.getDevice().createTextureView(scene);
        int smallW=Math.max(1,w/4),smallH=Math.max(1,h/4);
        int glowW=Math.max(1,w/2),glowH=Math.max(1,h/2);
        mask=RenderSystem.getDevice().createTexture(() -> "FakeLag glow mask",13,TextureFormat.RGBA8,glowW,glowH,1,1);
        ping=RenderSystem.getDevice().createTexture(() -> "FakeLag blur ping",13,TextureFormat.RGBA8,smallW,smallH,1,1);
        pong=RenderSystem.getDevice().createTexture(() -> "FakeLag blur pong",13,TextureFormat.RGBA8,smallW,smallH,1,1);
        maskView=RenderSystem.getDevice().createTextureView(mask);pingView=RenderSystem.getDevice().createTextureView(ping);pongView=RenderSystem.getDevice().createTextureView(pong);
        glowPing=RenderSystem.getDevice().createTexture(() -> "FakeLag bloom ping",13,TextureFormat.RGBA8,glowW,glowH,1,1);
        glowPong=RenderSystem.getDevice().createTexture(() -> "FakeLag bloom pong",13,TextureFormat.RGBA8,glowW,glowH,1,1);
        glowPingView=RenderSystem.getDevice().createTextureView(glowPing);glowPongView=RenderSystem.getDevice().createTextureView(glowPong);
    }
    private void releaseScene(){
        if(sceneView!=null){sceneView.close();sceneView=null;}if(scene!=null){scene.close();scene=null;}
        if(maskView!=null){maskView.close();maskView=null;}if(mask!=null){mask.close();mask=null;}
        if(pingView!=null){pingView.close();pingView=null;}if(ping!=null){ping.close();ping=null;}
        if(pongView!=null){pongView.close();pongView=null;}if(pong!=null){pong.close();pong=null;}
        if(glowPingView!=null){glowPingView.close();glowPingView=null;}if(glowPing!=null){glowPing.close();glowPing=null;}
        if(glowPongView!=null){glowPongView.close();glowPongView=null;}if(glowPong!=null){glowPong.close();glowPong=null;}
    }
    @Override public void close() {
        releaseScene();if(vertices!=null){vertices.close();vertices=null;}if(uniform!=null){uniform.close();uniform=null;}
        if(edgeVertices!=null){edgeVertices.close();edgeVertices=null;}
        if(filterUniform!=null){filterUniform.close();filterUniform=null;}
        for(int i=0;i<6;i++) {
            if(playerVertices[i]!=null){playerVertices[i].close();playerVertices[i]=null;}
            if(playerEdges[i]!=null){playerEdges[i].close();playerEdges[i]=null;}
        }
        drawPart=-1;
        opacity=1F;
        hx=hy=hz=rounding=0F;
    }
}
