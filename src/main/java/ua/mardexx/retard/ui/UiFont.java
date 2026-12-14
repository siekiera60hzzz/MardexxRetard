package ua.mardexx.retard.ui;

import com.mojang.blaze3d.platform.NativeImage;
import java.awt.Color;
import java.awt.Font;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;

public final class UiFont {
    private record Glyph(int x,int y,int w,int h) {}
    private static final Map<String,UiFont> fonts=new HashMap<>();
    public static UiFont regular(int size) { return get("sf_regular",size); }
    public static UiFont medium(int size) { return get("sf_medium",size); }
    public static UiFont bold(int size) {return get("sf_bold",size);}
    public static UiFont catlean(boolean bold) {
        String family=bold?"catlean_bold":"catlean_medium";int size=bold?16:15;
        return fonts.computeIfAbsent(family+"_smooth"+size,k->new UiFont(family,size,true));
    }
    public static UiFont smoothBold(int size) {
        return fonts.computeIfAbsent("sf_bold_smooth"+size,k->new UiFont("sf_bold",size,true));
    }
    public static UiFont icons(int size) { return get("icons",size); }
    public static UiFont waypoints(int size) {return get("waypoint_icons",size);}
    private static UiFont get(String family,int size) {
        return fonts.computeIfAbsent(family+size,k->new UiFont(family,size));
    }
    private final Map<Integer,Glyph> glyphs=new HashMap<>();
    private final Map<Integer,java.awt.Rectangle> inkBounds=new HashMap<>();
    private final Identifier texture;
    private final int side;
    private final String family;
    private final int fontSize;
    private UiFont(String family,int size) {
        this(family,size,false);
    }
    private UiFont(String family,int size,boolean smooth) {
        this.family=family;this.fontSize=size;
        this.side = size >= 60 ? 2048 : size >= 30 ? 1024 : size >= 20 ? 768 : 512;
        var canvas=new BufferedImage(side,side,BufferedImage.TYPE_INT_ARGB);
        var graphics=canvas.createGraphics();
        try(var in=UiFont.class.getResourceAsStream("/assets/mardexx/fonts/"+family+".ttf")) {
            graphics.setFont(Font.createFont(Font.TRUETYPE_FONT,Objects.requireNonNull(in)).deriveFont((float)size));
            graphics.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS,RenderingHints.VALUE_FRACTIONALMETRICS_ON);
            graphics.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
            graphics.setColor(Color.WHITE);
            var metrics=graphics.getFontMetrics();
            int x=0,y=0,row=0;
            for(int c=32;c<=0x221e;c++) {
                if(family.equals("waypoint_icons") && c>126)continue;
                if(c>126 && (c<0x400 || c>0x45f) && "ĄąĆćĘęŁłŃńÓóŚśŹźŻż".indexOf(c)<0 && c!=0x00a9 && c!=0x2026 && c!=0x2116 && c!=0x221e) continue;
                String text=Character.toString(c);
                var bounds=metrics.getStringBounds(text,graphics).getBounds();
                int w=bounds.width+8,h=bounds.height;
                if(x+w>=side) { x=0;y+=row+2;row=0; }
                if(y+h>side) throw new IllegalStateException("Font atlas overflow: "+family+size);
                graphics.drawString(text,x+2,y+metrics.getAscent());
                int left=w,top=h,right=0,bottom=0;
                for(int iy=0;iy<h;iy++)for(int ix=0;ix<w;ix++)if((canvas.getRGB(x+ix,y+iy)>>>24)>0){left=Math.min(left,ix);top=Math.min(top,iy);right=Math.max(right,ix+1);bottom=Math.max(bottom,iy+1);}
                inkBounds.put(c,new java.awt.Rectangle(left,top,Math.max(0,right-left),Math.max(0,bottom-top)));
                glyphs.put(c,new Glyph(x,y,w,h)); x+=w;row=Math.max(row,h);
            }
        } catch(Exception ex) { throw new IllegalStateException("Cannot load "+family,ex); }
        finally { graphics.dispose(); }
        var image=new NativeImage(side,side,false);
        for(int y=0;y<side;y++) for(int x=0;x<side;x++) image.setPixel(x,y,canvas.getRGB(x,y));
        texture=Identifier.fromNamespaceAndPath("mardexx","ui/"+family+size+(smooth?"_smooth":""));
        // The original uploads its glyph atlas without linear filtering.
        Minecraft.getInstance().getTextureManager().register(texture,smooth?new UiTexture(texture.toString(),image):new DynamicTexture(()->texture.toString(),image));
    }
    private Glyph glyph(char c) { return glyphs.getOrDefault((int)c,glyphs.get((int)'?')); }
    public float width(String text) {
        int w=0;
        for(int i=0;i<text.length();i++) w+=glyph(text.charAt(i)).w-8;
        return w*.5f;
    }
    public float width(net.minecraft.network.chat.Component text) {
        float[] width={0};
        text.visit((style,part)->{
            width[0]+=width(net.minecraft.ChatFormatting.stripFormatting(part));
            return java.util.Optional.empty();
        },net.minecraft.network.chat.Style.EMPTY);
        return width[0];
    }
    public void draw(GuiGraphics g,net.minecraft.network.chat.Component text,float x,float y,int argb) {
        float[] cursor={x};
        text.visit((style,part)->{
            String value=net.minecraft.ChatFormatting.stripFormatting(part);
            int color=style.getColor()==null?argb:(argb&0xff000000)|style.getColor().getValue();
            draw(g,value,cursor[0],y,color);
            cursor[0]+=width(value);
            return java.util.Optional.empty();
        },net.minecraft.network.chat.Style.EMPTY);
    }
    public void draw(GuiGraphics g,String text,float x,float y,int argb) {
        draw(g,text,x,y,index->argb);
    }
    public float tightWidth(String text) {return width(text)-text.length()*.5f;}
    public void tight(GuiGraphics g,String text,float x,float y,int argb) {
        draw(g,text,x,y,index->argb,1);
    }
    void animated(GuiGraphics g,String text,float x,float y,int color) {
        animated(g,text,x,y,color,4,30);
    }
    void animated(GuiGraphics g,String text,float x,float y,int color,int speed,int spacing) {
        int light=adjust(color,.8f,true),dark=adjust(color,.5f,false);
        long phase=System.currentTimeMillis()/speed;
        draw(g,text,x,y,index->{
            int angle=(int)((phase+(long)index*spacing)%360);
            float fraction=(angle>=180?360-angle:angle)/180f;
            return UiAnimation.blend(light,dark,fraction);
        },1);
    }
    private static int adjust(int color,float factor,boolean brighten) {
        int result=color&0xff000000;
        for(int shift=0;shift<=16;shift+=8) {
            int channel=(color>>>shift)&255;
            result|=(brighten?Math.min(255,(int)(channel/factor)):(int)(channel*factor))<<shift;
        }
        return result;
    }
    private void draw(GuiGraphics g,String text,float x,float y,java.util.function.IntUnaryOperator colors) {
        draw(g,text,x,y,colors,0);
    }
    private void draw(GuiGraphics g,String text,float x,float y,java.util.function.IntUnaryOperator colors,int tracking) {
        int density=HudLayout.detailScale()>1?5:1;
        UiFont detail=density==1?this:fonts.computeIfAbsent(family+"_hud5_"+fontSize,k->new UiFont(family,fontSize*5,true));
        // The 1.16.5 renderer rounds the atlas-space origin before submitting glyphs.
        var pose=g.pose();pose.pushMatrix();pose.translate(Math.round(x*2)/2f,Math.round(y*2)/2f);pose.scale(.5f/density,.5f/density);
        int cursor=0;
        for(int i=0;i<text.length();i++) {
            char c=text.charAt(i);
            var glyph=detail.glyph(c);
            if(c!=' ') g.blit(RenderPipelines.GUI_TEXTURED,detail.texture,cursor+(density-1)*2,0,glyph.x,glyph.y,glyph.w,glyph.h,detail.side,detail.side,UiOpacity.color(colors.applyAsInt(i)));
            cursor+=(glyph(c).w-8-tracking)*density;
        }
        pose.popMatrix();
    }
    public void centered(GuiGraphics g,String text,float x,float y,int color) { draw(g,text,x-width(text)/2,y,color); }
    public void tightCentered(GuiGraphics g,String text,float x,float y,int color) {tight(g,text,x-tightWidth(text)/2,y,color);}
    /** Center the visible pixels of a key name, excluding the atlas's asymmetric padding. */
    void keyCentered(GuiGraphics g,String text,float cx,float cy,int color) {
        int cursor=0,left=Integer.MAX_VALUE,top=Integer.MAX_VALUE,right=Integer.MIN_VALUE,bottom=Integer.MIN_VALUE;
        for(int i=0;i<text.length();i++) {
            char c=text.charAt(i);var glyph=glyph(c);var ink=inkBounds.getOrDefault((int)c,inkBounds.get((int)'?'));
            if(ink.width>0 && ink.height>0){left=Math.min(left,cursor+ink.x);right=Math.max(right,cursor+ink.x+ink.width);top=Math.min(top,ink.y);bottom=Math.max(bottom,ink.y+ink.height);}
            cursor+=glyph.w-9;
        }
        if(left!=Integer.MAX_VALUE)tight(g,text,cx-(left+right)/4f,cy-(top+bottom)/4f,color);
    }
}
