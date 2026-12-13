package ua.mardexx.retard.ui;

import com.mojang.blaze3d.platform.NativeImage;
import java.io.InputStream;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import org.joml.Matrix3x2f;

final class UiShapes {
    // The supplied Iconic theme, stored in Mardexx/temp/Theme.file.
    static int PANEL=0xe1130c19, ACTIVE=0xff4e3366, INACTIVE=0x783b264c,
        OUTLINE=0x32674599,FIELD=0x3356397f,TEXT=0xffffffff,MUTED=0xafffffff,ACCENT=0xffc685ff,
        WINDOW=0xa7130c19,DIVIDER=0x23ffffff;
    static int SLIDER=0xff764c99, SWITCH=0xffbdff00, INACTIVE_SWITCH=0xffff0000, SCROLL=0x1eb37efd;
    static int HEADER_TEXT=TEXT,PREMIUM=0xffbda966,SLIDER_CIRCLE=TEXT,SLIDER_WINDOW=SLIDER,
            INACTIVE_FIELD=0x0356397f,LOGO_TEXT=TEXT,TOOLTIP_TEXT=TEXT,WINDOW_TEXT=TEXT,VISUAL=0xffad738f;
    static void gradient(GuiGraphics g,float x,float y,float w,float h,int tl,int tr,int br,int bl) {
        var pose=new Matrix3x2f(g.pose());
        var bounds=new ScreenRectangle((int)x,(int)y,(int)Math.ceil(w),(int)Math.ceil(h)).transformMaxBounds(pose);
        g.guiRenderState.submitGuiElement(new Gradient(pose,x,y,w,h,UiOpacity.color(tl),UiOpacity.color(tr),UiOpacity.color(br),UiOpacity.color(bl),bounds));
    }
    private record Gradient(Matrix3x2f pose,float x,float y,float w,float h,int tl,int tr,int br,int bl,ScreenRectangle bounds) implements GuiElementRenderState {
        public RenderPipeline pipeline(){return RenderPipelines.GUI;}
        public TextureSetup textureSetup(){return TextureSetup.noTexture();}
        public ScreenRectangle scissorArea(){return null;}
        public void buildVertices(VertexConsumer out){
            out.addVertexWith2DPose(pose,x,y).setColor(tl);out.addVertexWith2DPose(pose,x,y+h).setColor(bl);
            out.addVertexWith2DPose(pose,x+w,y+h).setColor(br);out.addVertexWith2DPose(pose,x+w,y).setColor(tr);
        }
    }
    private record Key(int w,int h,float r,int fill,int stroke) {}
    private static final Map<Key,Identifier> textures=new LinkedHashMap<>(64,.75f,true);
    private static int textureId;
    private static final Identifier COLOR_SQUARE=Identifier.fromNamespaceAndPath("mardexx","ui/theme_color_square");
    private static UiTexture colorSquare;
    private static int colorSquareHue;
    static void colorSquare(GuiGraphics g,float x,float y,float hue) {
        int key=Float.floatToIntBits(hue),size=138;
        if(colorSquare==null || key!=colorSquareHue) {
            NativeImage pixels=colorSquare==null?new NativeImage(size,size,false):colorSquare.getPixels();
            for(int py=0;py<size;py++)for(int px=0;px<size;px++) {
                double qx=Math.abs(px+.5-size*.5)-size*.5+6,qy=Math.abs(py+.5-size*.5)-size*.5+6;
                double distance=Math.min(Math.max(qx,qy),0)+Math.hypot(Math.max(qx,0),Math.max(qy,0))-6;
                int alpha=(int)Math.round((1-smooth(distance+.5))*255);
                int rgb=java.awt.Color.HSBtoRGB(hue,(px+.5f)/size,1-(py+.5f)/size)&0xffffff;
                pixels.setPixel(px,py,alpha<<24|rgb);
            }
            if(colorSquare==null) {
                colorSquare=new UiTexture("Theme color square",pixels);
                Minecraft.getInstance().getTextureManager().register(COLOR_SQUARE,colorSquare);
            }else colorSquare.upload();
            colorSquareHue=key;
        }
        g.pose().pushMatrix();g.pose().translate(x,y);g.pose().scale(.5f,.5f);
        g.blit(RenderPipelines.GUI_TEXTURED,COLOR_SQUARE,0,0,0,0,size,size,size,size,UiOpacity.color(-1));g.pose().popMatrix();
    }
    private static final RenderPipeline BLURRED=RenderPipelines.register(RenderPipeline.builder(RenderPipelines.GUI_TEXTURED_SNIPPET)
            .withLocation(Identifier.fromNamespaceAndPath("mardexx","pipeline/ui_blur_mask"))
            .withVertexShader(Identifier.fromNamespaceAndPath("mardexx","core/ui_blur_mask"))
            .withFragmentShader(Identifier.fromNamespaceAndPath("mardexx","core/ui_blur_mask"))
            .withSampler("Sampler1").build());
    static void window(GuiGraphics g,float x,float y,float w,float h,float radius,int fill,int stroke) {
        window(g,x,y,w,h,radius,fill,stroke,1);
    }
    static void window(GuiGraphics g,float x,float y,float w,float h,float radius,int fill,int stroke,float opacity) {
        var blurred=UiBlur.view();
        int pw=Math.round(w*2),ph=Math.round(h*2);
        if(blurred!=null && pw>0 && ph>0) {
            var mask=Minecraft.getInstance().getTextureManager().getTexture(shape(pw,ph,radius,-1,0));
            var pose=new Matrix3x2f(g.pose());
            var bounds=new ScreenRectangle((int)Math.floor(x),(int)Math.floor(y),(int)Math.ceil(w),(int)Math.ceil(h)).transformMaxBounds(pose);
            var texture=TextureSetup.doubleTexture(mask.getTextureView(),mask.getSampler(),blurred,
                    com.mojang.blaze3d.systems.RenderSystem.getSamplerCache().getClampToEdge(com.mojang.blaze3d.textures.FilterMode.LINEAR));
            g.guiRenderState.submitGuiElement(new BlurMask(pose,x,y,w,h,UiOpacity.color(UiAnimation.alpha(-1,opacity)),texture,bounds,g.scissorStack.peek()));
        }
        box(g,x,y,w,h,radius,fill,stroke);
    }
    private record BlurMask(Matrix3x2f pose,float x,float y,float w,float h,int color,TextureSetup textureSetup,
                            ScreenRectangle bounds,ScreenRectangle scissorArea) implements GuiElementRenderState {
        public RenderPipeline pipeline() {return BLURRED;}
        public void buildVertices(VertexConsumer out) {
            out.addVertexWith2DPose(pose,x,y).setUv(0,0).setColor(color);
            out.addVertexWith2DPose(pose,x,y+h).setUv(0,1).setColor(color);
            out.addVertexWith2DPose(pose,x+w,y+h).setUv(1,1).setColor(color);
            out.addVertexWith2DPose(pose,x+w,y).setUv(1,0).setColor(color);
        }
    }
    static void divider(GuiGraphics g,float x,float y,float height,int color) {
        g.pose().pushMatrix();g.pose().translate(x,y);g.pose().scale(.5f,.5f);
        g.fill(0,0,1,Math.round(height*2),UiOpacity.color(color));g.pose().popMatrix();
    }
    static void header(GuiGraphics g,String title,String icon,float x,float y,float width,boolean transparent) {
        int background=transparent?(WINDOW&0xffffff)|(UiBlur.view()==null?0x32000000:0):WINDOW;
        window(g,x,y,width,15,3,background,0);
        UiFont.icons(15).draw(g,icon,x+4,y+3.5f,UiShapes.TEXT);
        divider(g,x+16,y+4,7,DIVIDER);
        UiFont.medium(14).draw(g,title,x+19.5f,y+3.5f,UiShapes.TEXT);
    }
    static void roundedImage(GuiGraphics g,Identifier id,float x,float y,float w,float h,float radius,
                             float u,float v,float uvWidth,float uvHeight,int color) {
        var texture=Minecraft.getInstance().getTextureManager().getTexture(id);
        if(texture==null) return;
        var pose=new Matrix3x2f(g.pose());
        var bounds=new ScreenRectangle((int)Math.floor(x),(int)Math.floor(y),(int)Math.ceil(w),(int)Math.ceil(h)).transformMaxBounds(pose);
        g.guiRenderState.submitGuiElement(new RoundedImage(pose,x,y,w,h,radius,u,v,uvWidth,uvHeight,UiOpacity.color(color),
                TextureSetup.singleTexture(texture.getTextureView(),texture.getSampler()),bounds));
    }
    private record RoundedImage(Matrix3x2f pose,float x,float y,float w,float h,float radius,
                                float u,float v,float uvWidth,float uvHeight,int color,
                                TextureSetup textureSetup,ScreenRectangle bounds) implements GuiElementRenderState {
        public RenderPipeline pipeline() {return RenderPipelines.GUI_TEXTURED;}
        public ScreenRectangle scissorArea() {return null;}
        public void buildVertices(VertexConsumer out) {
            float r=Math.min(radius,Math.min(w,h)/2);
            float firstX=0,firstY=0,previousX=0,previousY=0;
            for(int corner=0;corner<4;corner++) for(int step=0;step<=8;step++) {
                double angle=Math.toRadians(corner*90-90+step*90.0/8);
                float cx=corner<2?w-r:r,cy=corner==0 || corner==3?r:h-r;
                float px=cx+(float)Math.cos(angle)*r,py=cy+(float)Math.sin(angle)*r;
                if(corner==0 && step==0) {firstX=px;firstY=py;}
                else triangle(out,previousX,previousY,px,py);
                previousX=px;previousY=py;
            }
            triangle(out,previousX,previousY,firstX,firstY);
        }
        private void triangle(VertexConsumer out,float ax,float ay,float bx,float by) {
            vertex(out,w/2,h/2);vertex(out,bx,by);vertex(out,ax,ay);vertex(out,ax,ay);
        }
        private void vertex(VertexConsumer out,float px,float py) {
            out.addVertexWith2DPose(pose,x+px,y+py).setUv(u+px/w*uvWidth,v+py/h*uvHeight).setColor(color);
        }
    }
    static void box(GuiGraphics g,float x,float y,float w,float h,float radius,int fill,int stroke) {
        fill=UiOpacity.color(fill);stroke=UiOpacity.color(stroke);
        int pw=Math.round(w*2),ph=Math.round(h*2);
        if(pw<=0 || ph<=0) return;
        var id=shape(pw,ph,radius,fill,stroke);
        g.pose().pushMatrix();g.pose().translate(x,y);g.pose().scale(.5f,.5f);
        g.blit(RenderPipelines.GUI_TEXTURED,id,0,0,0,0,pw,ph,pw,ph);g.pose().popMatrix();
    }
    private static Identifier shape(int width,int height,float radius,int fill,int stroke) {
        var key=new Key(width,height,radius*2,fill,stroke);
        var id=textures.get(key);
        if(id==null){id=texture(key);textures.put(key,id);}
        return id;
    }
    private static final java.util.List<Identifier> evictingReady=new java.util.ArrayList<>();
    private static final java.util.List<Identifier> evictingPending=new java.util.ArrayList<>();
    static void flushReleasedTextures() {
        if(!evictingReady.isEmpty()) {
            var tm=Minecraft.getInstance().getTextureManager();
            for(var id:evictingReady)tm.release(id);
            evictingReady.clear();
        }
        if(!evictingPending.isEmpty()) {
            evictingReady.addAll(evictingPending);
            evictingPending.clear();
        }
    }
    private static Identifier texture(Key key) {
        // Bounded by the distinct text widths and panel dimensions across recent frames; defer release until future frame.
        if(textures.size()>=512) {
            var it=textures.entrySet().iterator();var oldest=it.next();
            evictingPending.add(oldest.getValue());it.remove();
        }
        var image=new NativeImage(key.w,key.h,false);
        double bx=key.w*.5-.5,by=key.h*.5-.5,r=Math.min(key.r,Math.min(bx,by));
        for(int y=0;y<key.h;y++) for(int x=0;x<key.w;x++) {
            double qx=Math.abs(x+.5-key.w*.5)-bx+r,qy=Math.abs(y+.5-key.h*.5)-by+r;
            double d=Math.min(Math.max(qx,qy),0)+Math.hypot(soft(qx,Math.min(.7*r,bx-r)),soft(qy,Math.min(.7*r,by-r)))-r;
            double stroke=key.stroke==0?0:smooth(d+1)*(key.stroke>>>24)/255.;
            double fill=(key.fill>>>24)/255.*(1-stroke),alpha=stroke+fill;
            int pixel=(int)Math.round(alpha*(1-smooth(d))*255)<<24;
            if(alpha>0) for(int s=0;s<=16;s+=8) pixel|=(int)Math.round((((key.fill>>s)&255)*fill+((key.stroke>>s)&255)*stroke)/alpha)<<s;
            image.setPixel(x,y,pixel);
        }
        var id=Identifier.fromNamespaceAndPath("mardexx","ui/shape_"+textureId++);
        Minecraft.getInstance().getTextureManager().register(id,new UiTexture(id.toString(),image));
        return id;
    }
    private static final Map<String,Identifier> resourceIcons=new HashMap<>();
    static Identifier linearIcon(String path) {
        var cached=resourceIcons.get(path);
        if(cached!=null) return cached;
        var id=Identifier.fromNamespaceAndPath("mardexx","ui/res_"+path.replace('/','_'));
        try {
            var res=Minecraft.getInstance().getResourceManager().getResource(Identifier.fromNamespaceAndPath("mardexx",path));
            if(res.isPresent()) try(InputStream in=res.get().open()) {
                var img=NativeImage.read(in);
                Minecraft.getInstance().getTextureManager().register(id,new UiTexture(id.toString(),img));
                resourceIcons.put(path,id);
                return id;
            }
        } catch(Exception ignored) {}
        return Identifier.fromNamespaceAndPath("mardexx",path);
    }
    static void texturedRect(GuiGraphics g,Identifier id,float x,float y,float w,float h,int color) {
        roundedImage(g,id,x,y,w,h,0,0,0,1,1,color);
    }
    private record GradKey(int w,int h,float r,int tl,int tr,int br,int bl) {}
    private static final Map<GradKey,Identifier> gradTextures=new LinkedHashMap<>(64,.75f,true);
    static void roundedGradient(GuiGraphics g,float x,float y,float w,float h,float radius,int tl,int tr,int br,int bl,float opacity) {
        int pw=Math.round(w*2),ph=Math.round(h*2);
        if(pw<=0 || ph<=0 || opacity<=0) return;
        var key=new GradKey(pw,ph,radius*2,tl,tr,br,bl);
        var id=gradTextures.get(key);
        if(id==null) {
            if(gradTextures.size()>=256) {
                var it=gradTextures.entrySet().iterator();var oldest=it.next();
                evictingPending.add(oldest.getValue());it.remove();
            }
            var image=new NativeImage(pw,ph,false);
            double bx=pw*.5-.5,by=ph*.5-.5,r=Math.min(key.r,Math.min(bx,by));
            for(int py=0;py<ph;py++) {
                float ty=ph<=1?0:(float)py/(ph-1);
                for(int px=0;px<pw;px++) {
                    float tx=pw<=1?0:(float)px/(pw-1);
                    double qx=Math.abs(px+.5-pw*.5)-bx+r,qy=Math.abs(py+.5-ph*.5)-by+r;
                    double d=Math.min(Math.max(qx,qy),0)+Math.hypot(soft(qx,Math.min(.7*r,bx-r)),soft(qy,Math.min(.7*r,by-r)))-r;
                    double alpha=1-smooth(d);
                    int top=lerpColor(tl,tr,tx),bot=lerpColor(bl,br,tx),col=lerpColor(top,bot,ty);
                    int a=Math.clamp(Math.round(((col>>>24)&255)*alpha),0,255);
                    image.setPixel(px,py,(a<<24)|(col&0xffffff));
                }
            }
            id=Identifier.fromNamespaceAndPath("mardexx","ui/grad_"+textureId++);
            Minecraft.getInstance().getTextureManager().register(id,new UiTexture(id.toString(),image));
            gradTextures.put(key,id);
        }
        texturedRect(g,id,x,y,w,h,UiAnimation.alpha(-1,opacity));
    }
    static int lerpColor(int a,int b,float t) {
        t=Math.clamp(t,0,1);
        int aa=(a>>>24)&255,ar=(a>>16)&255,ag=(a>>8)&255,ab=a&255;
        int ba=(b>>>24)&255,br=(b>>16)&255,bg=(b>>8)&255,bb=b&255;
        return (Math.round(aa+(ba-aa)*t)<<24)|(Math.round(ar+(br-ar)*t)<<16)|(Math.round(ag+(bg-ag)*t)<<8)|Math.round(ab+(bb-ab)*t);
    }
    static int waveColor(int speed,int offset,int c1,int c2) {
        int cyc=(int)((System.currentTimeMillis()/Math.max(1,speed)+offset)%360L);
        float t=(cyc>=180?360-cyc:cyc)/180f;
        return lerpColor(c1,c2,t);
    }
    static void waveText(GuiGraphics g,UiFont font,String text,float x,float y,int c1,int c2,int speed,int step,int alpha) {
        float cx=x;
        for(int i=0;i<text.length();) {
            int cp=text.codePointAt(i);
            String glyph=new String(Character.toChars(cp));
            int col=(waveColor(speed,i*step,c1,c2)&0xffffff)|((Math.clamp(alpha,0,255))<<24);
            font.draw(g,glyph,cx,y,col);
            cx+=font.width(glyph);
            i+=Character.charCount(cp);
        }
    }
    private static double smooth(double x) { x=Math.clamp(x,0,1);return x*x*(3-2*x); }
    private static double soft(double x,double k) {
        double h=Math.max(k-Math.abs(x),0)/Math.max(k,.000001);
        return Math.max(x,0)+.25*k*h*h;
    }
}
