package ua.mardexx.retard.ui;

import com.mojang.blaze3d.pipeline.*;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.vertex.*;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.rendertype.*;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Matrix3x2f;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import ua.mardexx.retard.combat.AttackAura;

/** Reference pm ring, pY spirits and pT target sprite on the current render pipeline. */
public final class AuraVisuals {
    private static final BlendFunction ADD_ALPHA=new BlendFunction(SourceFactor.SRC_ALPHA,DestFactor.ONE);
    private static final RenderPipeline SPRITE_PIPE=RenderPipelines.register(RenderPipeline.builder(RenderPipelines.MATRICES_PROJECTION_SNIPPET)
            .withLocation(id("pipeline/aura_sprite")).withVertexShader("core/position_tex_color").withFragmentShader("core/position_tex_color")
            .withSampler("Sampler0").withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR,VertexFormat.Mode.QUADS)
            .withBlend(ADD_ALPHA).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).build());
    private static final RenderPipeline RING_PIPE=RenderPipelines.register(RenderPipeline.builder(RenderPipelines.MATRICES_PROJECTION_SNIPPET)
            .withLocation(id("pipeline/aura_ring")).withVertexShader("core/position_color").withFragmentShader("core/position_color")
            .withVertexFormat(DefaultVertexFormat.POSITION_COLOR,VertexFormat.Mode.QUADS).withBlend(ADD_ALPHA)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).build());
    private static final RenderType SPIRITS=sprite("glow"),RHOMBUS=sprite("target");
    private static final RenderType RING=RenderType.create("mardexx_aura_ring",RenderSetup.builder(RING_PIPE).createRenderSetup());
    private static final UiAnimation fade=new UiAnimation(false,false,500);
    private static LivingEntity last;
    private static double phase;
    private static long previous=System.nanoTime();
    private static Identifier id(String path) {return Identifier.fromNamespaceAndPath("mardexx",path);}
    private static RenderType sprite(String texture) {return RenderType.create("mardexx_aura_"+texture,RenderSetup.builder(SPRITE_PIPE)
            .withTexture("Sampler0",id("icons/world_render/"+texture+".png")).createRenderSetup());}
    public static void init() {
        WorldRenderEvents.AFTER_ENTITIES.register(AuraVisuals::world);
        HudElementRegistry.addLast(id("aura_fov"),(g,delta)->fov(g));
        net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.DISCONNECT.register((connection,mc)->last=null);
    }
    private static void world(WorldRenderContext context) {
        var mc=Minecraft.getInstance();var current=AttackAura.target();var mode=AttackAura.visualMode();
        boolean shown=AttackAura.active() && current!=null && !mode.equals("None");float amount=fade.value(shown);
        if(current!=null)last=current;
        long now=System.nanoTime();double elapsed=Math.min((now-previous)/1_000_000d,100);previous=now;
        if(amount<=0 || last==null || mc.level==null || last.level()!=mc.level || !last.isAlive() || mode.equals("None")){if(amount<=0)last=null;return;}
        float partial=mc.getDeltaTracker().getGameTimeDeltaPartialTick(false);
        var p=last.getPosition(partial).subtract(context.worldState().cameraRenderState.pos);
        float healthWave=Mth.sin(Math.max((last.hurtTime-partial)/10f*(float)Math.PI/2,0));
        float blend=(1-healthWave)*.3f+.7f;
        var pose=context.matrices();pose.pushPose();pose.translate(p.x,p.y,p.z);
        if(mode.equals("Ghosts")) {
            float hurt=(1-healthWave)*.5f+.5f;phase=(phase+5*elapsed/(1000*hurt))%360;
            var out=context.consumers().getBuffer(SPIRITS);var camera=context.worldState().cameraRenderState.orientation;
            for(int i=0;i<9;i+=3)for(int j=0;j<12;j++) {
                double angle=phase+j*.1;float half=25*(.005f+j/2000f)*amount;
                pose.pushPose();pose.translate(.8*Math.sin(angle+i*i),.5+.3*Math.sin(phase+j*.2)+.2*i,.8*Math.cos(angle-i*i));
                pose.mulPose(camera);quad(out,pose,half,UiAnimation.alpha(UiAnimation.blend(0xffff0000,theme(j*15),hurt),amount));pose.popPose();
            }
            if(context.consumers() instanceof net.minecraft.client.renderer.MultiBufferSource.BufferSource bs)bs.endBatch(SPIRITS);
        } else if(mode.equals("Diamond")) {
            float turn=Mth.sin((System.currentTimeMillis()%5000L)/5000f*(float)Math.PI*2)*360;
            float half=1.28f*blend*.5f*(2-amount);pose.translate(0,last.getBbHeight()*.6,0);
            pose.mulPose(context.worldState().cameraRenderState.orientation);pose.mulPose(new Quaternionf().rotationZ(turn*Mth.DEG_TO_RAD));
            var out=context.consumers().getBuffer(RHOMBUS);
            int c0=UiAnimation.alpha(UiAnimation.blend(0xffff0000,theme(0),blend),amount);
            int c1=UiAnimation.alpha(UiAnimation.blend(0xffff0000,theme(90),blend),amount);
            int c2=UiAnimation.alpha(UiAnimation.blend(0xffff0000,theme(180),blend),amount);
            int c3=UiAnimation.alpha(UiAnimation.blend(0xffff0000,theme(270),blend),amount);
            for(int copy=0;copy<2;copy++)quad(out,pose,half,c0,c1,c2,c3);
            if(context.consumers() instanceof net.minecraft.client.renderer.MultiBufferSource.BufferSource bs)bs.endBatch(RHOMBUS);
        } else if(mode.equals("Ring")) {
            var out=context.consumers().getBuffer(RING);float time=(mc.player.tickCount+partial)/4.5f;
            float y=(Mth.sin(time)+1)*.5f*last.getBbHeight(),tail=Mth.cos(time)*.5f;
            for(int i=0;i<60;i++) {
                double a=Math.toRadians(i*6),b=Math.toRadians((i+1)*6);int c=UiAnimation.blend(0xffff0000,theme(i*3),blend);
                int visible=UiAnimation.alpha(c,amount*((i%5==0?160:200)/255f));
                vertex(out,pose,(float)Math.cos(a)*.6f,y-tail*.5f,(float)Math.sin(a)*.6f,c&0xffffff);
                vertex(out,pose,(float)Math.cos(b)*.6f,y-tail*.5f,(float)Math.sin(b)*.6f,c&0xffffff);
                vertex(out,pose,(float)Math.cos(b)*.6f,y,(float)Math.sin(b)*.6f,visible);
                vertex(out,pose,(float)Math.cos(a)*.6f,y,(float)Math.sin(a)*.6f,visible);
                // The original two-pixel line strip is represented by a narrow world-space ribbon.
                float edge=.012f;
                vertex(out,pose,(float)Math.cos(a)*.6f,y-edge,(float)Math.sin(a)*.6f,UiAnimation.alpha(c,amount));
                vertex(out,pose,(float)Math.cos(b)*.6f,y-edge,(float)Math.sin(b)*.6f,UiAnimation.alpha(c,amount));
                vertex(out,pose,(float)Math.cos(b)*.6f,y+edge,(float)Math.sin(b)*.6f,UiAnimation.alpha(c,amount));
                vertex(out,pose,(float)Math.cos(a)*.6f,y+edge,(float)Math.sin(a)*.6f,UiAnimation.alpha(c,amount));
            }
            if(context.consumers() instanceof net.minecraft.client.renderer.MultiBufferSource.BufferSource bs)bs.endBatch(RING);
        }
        pose.popPose();
    }
    static int theme(float offset) {
        int color=UiShapes.VISUAL,light=color&0xff000000,dark=light;
        for(int shift=0;shift<=16;shift+=8){int c=color>>>shift&255;light|=Math.min(255,(int)(Math.max(c,5)/.8f))<<shift;dark|=(int)(c*.5f)<<shift;}
        int angle=(int)((System.currentTimeMillis()/4+(int)offset)%360);float fraction=(angle>=180?360-angle:angle)/180f;
        return UiAnimation.blend(light,dark,fraction);
    }
    private static void quad(VertexConsumer out,PoseStack pose,float half,int color) {quad(out,pose,half,color,color,color,color);}
    private static void quad(VertexConsumer out,PoseStack pose,float half,int c0,int c1,int c2,int c3) {
        out.addVertex(pose.last(),-half,half,0).setUv(0,1).setColor(c0);
        out.addVertex(pose.last(),half,half,0).setUv(1,1).setColor(c1);
        out.addVertex(pose.last(),half,-half,0).setUv(1,0).setColor(c2);
        out.addVertex(pose.last(),-half,-half,0).setUv(0,0).setColor(c3);
    }
    private static void vertex(VertexConsumer out,PoseStack pose,float x,float y,float z,int color) {out.addVertex(pose.last(),x,y,z).setColor(color);}
    private static void fov(GuiGraphics g) {
        var mc=Minecraft.getInstance();if(!AttackAura.showFov() || mc.player==null || mc.options.hideGui || !mc.options.getCameraType().isFirstPerson())return;
        float width=g.guiWidth(),height=g.guiHeight();
        double fov=((ua.mardexx.retard.combat.mixin.AuraFovAccess)mc.gameRenderer).mardexx$fov(mc.gameRenderer.getMainCamera(),mc.getDeltaTracker().getGameTimeDeltaPartialTick(false),true);
        float radius=(float)(Math.tan(Math.toRadians(15))/Math.tan(Math.toRadians(fov/2)))*(width/2);
        float pixel=1f/mc.getWindow().getGuiScale();
        var bounds=new ScreenRectangle((int)(width/2-radius-2),(int)(height/2-radius-2),(int)Math.ceil(radius*2+4),(int)Math.ceil(radius*2+4));
        g.guiRenderState.submitGuiElement(new FovCircle(new Matrix3x2f(g.pose()),width/2,height/2,radius,pixel,AttackAura.renderColor(),bounds));
    }
    private record FovCircle(Matrix3x2f pose,float x,float y,float radius,float pixel,int color,ScreenRectangle bounds) implements GuiElementRenderState {
        public RenderPipeline pipeline(){return RenderPipelines.GUI;}
        public TextureSetup textureSetup(){return TextureSetup.noTexture();}
        public ScreenRectangle scissorArea(){return null;}
        public void buildVertices(VertexConsumer out) {
            int segments=Math.max(64,(int)Math.ceil(radius*Math.PI));
            float[] radii={radius-pixel,radius-pixel*.5f,radius+pixel*.5f,radius+pixel};
            int[] colors={color&0xffffff,color,color,color&0xffffff};
            for(int i=0;i<segments;i++) {
                double a=i*Math.PI*2/segments,b=(i+1)*Math.PI*2/segments;
                for(int band=0;band<3;band++) {
                    point(out,a,radii[band],colors[band]);point(out,b,radii[band],colors[band]);
                    point(out,b,radii[band+1],colors[band+1]);point(out,a,radii[band+1],colors[band+1]);
                }
            }
        }
        private void point(VertexConsumer out,double angle,float r,int color){out.addVertexWith2DPose(pose,x+(float)Math.cos(angle)*r,y+(float)Math.sin(angle)*r).setColor(color);}
    }
    private AuraVisuals() {}
}
