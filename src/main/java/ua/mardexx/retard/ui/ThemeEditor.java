package ua.mardexx.retard.ui;

import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.input.*;
import org.lwjgl.glfw.GLFW;

/** Original xS layout and vertical xv/xY/xL/xm color controls. */
final class ThemeEditor {
    private static final float LIST_TOP=38.5f,LIST_HEIGHT=210,ROW_TOP=40.5f,ROW_STEP=16;
    private boolean open,naming,moving,picking;
    private long pickRequest;
    private float x=10,y,scroll,target,hue,px,py,dx,dy,presetScroll;
    private final UiValue motion=new UiValue(0,150);
    private final UiSine appearance=new UiSine(250);
    private final UiSine pickerFade=new UiSine(200);
    private final UiSine contextFade=new UiSine(180);
    private final UiAnimation namingFocus=new UiAnimation(false,false,180);
    private final UiAnimation createState=new UiAnimation(false,false,180);
    private final UiAnimation createHover=new UiAnimation(false,false,150);
    private final UiAnimation copyHover=new UiAnimation(false,false,150), pasteHover=new UiAnimation(false,false,150), pickHover=new UiAnimation(false,false,150), pickState=new UiAnimation(false,false,150);
    private final java.util.Map<String,UiAnimation> rowHovers=new java.util.HashMap<>();
    private final ThemeSwatches swatches=new ThemeSwatches();
    private String selector,renderedSelector,name="",error="";
    private int channel=-1;
    private Themes.Theme contextTheme,renderedContext;
    private float contextX,contextY,contextWidth;
    void open(float height){open=!open;y=height/2-138;selector=null;contextTheme=null;naming=false;picking=false;pickRequest++;release();if(open)swatches.reset();}
    boolean isOpen(){return open;}
    private float row(int i){return y+ROW_TOP+i*ROW_STEP-scroll;}
    private float maxScroll(){return Math.max(0,Themes.selectors().size()*ROW_STEP-LIST_HEIGHT);}
    private boolean alpha(){return !"selector.visualModules".equals(selector);}
    private float pickerWidth(){return alpha()?93:87;}
    void render(GuiGraphics g,float mx,float my) {
        float amount=appearance.value(open);if(amount<.001f)return;
        try(var opacity=UiOpacity.push(amount)) {
            scroll=motion.value(target);
            UiShapes.window(g,x,y,120,276,8.5f,UiShapes.PANEL,UiShapes.OUTLINE);
            UiFont.medium(24).centered(g,"Theme Editor",x+60,y+7,UiShapes.HEADER_TEXT);
            float focus=namingFocus.value(naming);
            UiShapes.box(g,x+5,y+25,75,12,3,UiShapes.INACTIVE_FIELD,UiAnimation.blend(UiShapes.OUTLINE,UiShapes.ACCENT,focus*0.65f));
            g.enableScissor((int)(x+6),(int)(y+25),(int)(x+79),(int)(y+37));
            String value=name.isEmpty()&&!naming?"Name":name+(naming && System.currentTimeMillis()%1000<500?"|":"");
            UiFont.medium(16).draw(g,value,x+6.5f,y+26.5f,name.isEmpty()&&!naming?UiShapes.MUTED:UiShapes.TEXT);g.disableScissor();
            boolean create=canCreate();
            float cState=createState.value(create);
            float cHover=createHover.value(create && hit(mx,my,x+85,y+25,30,12));
            int cBg=UiAnimation.blend(UiAnimation.blend(UiShapes.INACTIVE,UiShapes.ACTIVE,cState),UiShapes.ACCENT,cHover*0.25f);
            int cBrd=UiAnimation.blend(UiShapes.OUTLINE,UiShapes.ACCENT,cHover*0.55f);
            UiShapes.box(g,x+85,y+25,30,12,3,cBg,cBrd);
            UiFont.medium(12).centered(g,"Create",x+100,y+27,UiAnimation.blend(UiShapes.MUTED,UiShapes.TEXT,cState));
            g.enableScissor((int)(x+4),(int)(y+LIST_TOP),(int)(x+116),(int)(y+LIST_TOP+LIST_HEIGHT));
            boolean inList=hit(mx,my,x+4,y+LIST_TOP,112,LIST_HEIGHT);
            for(int i=0;i<Themes.selectors().size();i++) {
                var option=Themes.selectors().get(i);float ry=row(i);
                if(ry+14<y+LIST_TOP || ry>y+LIST_TOP+LIST_HEIGHT)continue;
                boolean selRow=option.key().equals(selector);
                boolean hvRow=inList && hit(mx,my,x+5,ry,108,14);
                float hv=rowHovers.computeIfAbsent(option.key(),k->new UiAnimation(false,false,150)).value(selRow || hvRow);
                int rBg=UiAnimation.blend(UiShapes.INACTIVE_FIELD,UiShapes.ACTIVE,hv*(selRow?0.75f:0.4f));
                int rBrd=UiAnimation.blend(UiShapes.OUTLINE,UiShapes.ACCENT,hv*(selRow?0.6f:0.35f));
                UiShapes.box(g,x+5,ry,108,14,3,rBg,rBrd);
                UiFont.medium(14).draw(g,option.label(),x+8,ry+2,UiShapes.TEXT);
                // Original xI deliberately shows opaque RGB, irrespective of the edited alpha.
                UiShapes.box(g,x+100,ry+2.5f,9,9,4.5f,Themes.color(option.key())|0xff000000,UiShapes.OUTLINE);
            }
            float thumb=LIST_HEIGHT*LIST_HEIGHT/(Themes.selectors().size()*ROW_STEP);
            UiShapes.box(g,x+115.5f,y+LIST_TOP+scroll/maxScroll()*(LIST_HEIGHT-thumb),.5f,thumb,.5f,UiShapes.SCROLL,0);
            g.disableScissor();UiShapes.box(g,x+5,y+249,110,.5f,0,UiShapes.DIVIDER,0);
            presetScroll=swatches.update(Themes.all(),x+5,y+254,presetScroll);String tooltip=null;
            g.enableScissor((int)(x+4),(int)(y+253),(int)(x+116),(int)(y+273));
            for(var sample:swatches.items()) {
                var theme=sample.theme;int alpha=(int)(sample.alpha*255)<<24;
                UiShapes.box(g,sample.x,sample.y,sample.width,10,5,alpha|theme.values().get("selector.logo")&0xffffff,0);
                if(theme.name().equals(Themes.current().name()))UiShapes.box(g,sample.x+sample.width/2-2.5f,sample.y+2.5f,5,5,2.5f,alpha|theme.values().get("selector.basic")&0xffffff,0);
            }
            var hovered=swatches.at(mx,my);
            if(hovered!=null && hit(mx,my,x+4,y+253,112,20))tooltip="Name: "+hovered.name()+"\nAuthor: "+hovered.author();
            g.disableScissor();if(tooltip!=null && contextTheme==null){String[] lines=tooltip.split("\n");for(int i=0;i<lines.length;i++)UiFont.medium(12).draw(g,lines[i],mx+3,my+8+i*8,UiShapes.TOOLTIP_TEXT);}
            if(!error.isBlank())UiFont.medium(12).draw(g,error,x,y+279,0xffff5555);
            if(selector!=null)renderedSelector=selector;
            float pFade=pickerFade.value(selector!=null);
            if(renderedSelector!=null && pFade>0.001f) try(var pOpacity=UiOpacity.push(pFade)) {picker(g,renderedSelector,mx,my);}
            else if(selector==null) renderedSelector=null;
            if(contextTheme!=null)renderedContext=contextTheme;
            float ctxFade=contextFade.value(contextTheme!=null);
            if(renderedContext!=null && ctxFade>0.001f) try(var ctxOpacity=UiOpacity.push(ctxFade)) {
                UiShapes.window(g,contextX,contextY,contextWidth,29,4,UiShapes.PANEL,UiShapes.OUTLINE);
                UiFont.medium(12).draw(g,"Delete",contextX+4,contextY+3,UiShapes.TEXT);
                UiShapes.box(g,contextX+3,contextY+14,contextWidth-6,.5f,0,UiShapes.DIVIDER,0);
                UiFont.medium(12).draw(g,"Copy",contextX+4,contextY+17.5f,UiShapes.TEXT);
            } else if(contextTheme==null) renderedContext=null;
        }
    }
    private void picker(GuiGraphics g,String targetSelector,float mx,float my) {
        boolean hasAlpha=!"selector.visualModules".equals(targetSelector);
        float pw=hasAlpha?93:87;
        int color=Themes.color(targetSelector);float[] hsv=Color.RGBtoHSB(color>>>16&255,color>>>8&255,color&255,null);
        UiShapes.window(g,px,py,pw,90,4,UiShapes.PANEL,UiShapes.OUTLINE);
        UiShapes.colorSquare(g,px+3.5f,py+3.5f,hue);
        float cx=Math.clamp(px+hsv[1]*70,px+5,px+67),cy=Math.clamp(py+(1-hsv[2])*70,py+5,py+67);
        UiShapes.box(g,cx-1,cy-1,6,6,3,0x64000000,0);UiShapes.box(g,cx,cy,4,4,2,color|0xff000000,0xffffffff);
        for(int i=0;i<50;i++) {
            int top=Color.HSBtoRGB(i/50f,1,1),bottom=Color.HSBtoRGB((i+1)/50f,1,1);
            UiShapes.gradient(g,px+75,py+4+i*68/50f,4,68/50f,top,top,bottom,bottom);
        }
        UiShapes.box(g,px+74,py+4+Math.min(67,hue*68),6,1,.5f,0xffdedede,0);
        if(hasAlpha) {
            UiShapes.gradient(g,px+81,py+4,4,68,0xffffffff,0xffffffff,0x00ffffff,0x00ffffff);
            UiShapes.box(g,px+80,py+4+Math.min(67,(1-(color>>>24)/255f)*68),6,1,.5f,0xffdedede,0);
        }
        boolean allowHover=selector!=null;
        button(g,"Copy",px+3,py+77,38,copyHover.value(allowHover && hit(mx,my,px+3,py+77,38,10)));
        button(g,"Paste",px+43,py+77,hasAlpha?36:30,pasteHover.value(allowHover && hit(mx,my,px+43,py+77,hasAlpha?36:30,10)));
        float pSt=pickState.value(picking);
        float pHv=pickHover.value(allowHover && hit(mx,my,px+pw-12,py+77,10,10));
        int pBg=UiAnimation.blend(UiAnimation.blend(UiShapes.INACTIVE,UiShapes.ACTIVE,pSt),UiShapes.ACCENT,pHv*0.25f);
        int pBrd=UiAnimation.blend(UiShapes.OUTLINE,UiShapes.ACCENT,Math.max(pSt,pHv)*0.55f);
        UiShapes.box(g,px+pw-12,py+77,10,10,3,pBg,pBrd);
        var icon=UiFont.icons(12);icon.draw(g,"R",px+pw-7-icon.width("R")/2-1.5f,py+79,UiShapes.TEXT);
    }
    private void button(GuiGraphics g,String text,float bx,float by,float width,float hover) {
        int bg=UiAnimation.blend(UiShapes.ACTIVE,UiShapes.ACCENT,hover*0.3f);
        int border=UiAnimation.blend(UiShapes.OUTLINE,UiShapes.ACCENT,hover*0.55f);
        UiShapes.box(g,bx,by,width,10,3,bg,border);
        UiFont.medium(12).centered(g,text,bx+width/2,by+1,UiShapes.TEXT);
    }
    boolean click(float mx,float my,int button,float width,float height) {
        if(!open)return false;
        if(picking){picking=false;pick(mx,my,width,height);return true;}
        if(contextTheme!=null && hit(mx,my,contextX,contextY,contextWidth,29)) {
            if(button==0)try {
                if(my<contextY+13)Themes.delete(contextTheme);else if(my>contextY+15)Themes.copyFile(contextTheme);
                contextTheme=null;
            }catch(java.io.IOException|RuntimeException e){error=e.getMessage();contextTheme=null;}
            return true;
        }
        Themes.Theme previousContext=contextTheme;contextTheme=null;
        if(hit(mx,my,x+4,y+253,112,20) && button==1) {
            var theme=swatches.at(mx,my);if(theme!=null) {
                if(Themes.canManage(theme) && (previousContext==null || !previousContext.name().equals(theme.name()))) {
                    contextTheme=theme;contextWidth=Math.max(UiFont.medium(12).width("Delete"),UiFont.medium(12).width("Copy"))+20;
                    contextX=Math.clamp(mx+2,0,Math.max(0,width-contextWidth));contextY=Math.clamp(my,0,Math.max(0,height-29));selector=null;
                }
                return true;
            }
        }
        if(selector!=null && hit(mx,my,px,py,pickerWidth(),90)) {
            if(button!=0)return true;
            if(hit(mx,my,px+3,py+3,70,70))channel=0;
            else if(hit(mx,my,px+75,py+4,4,68))channel=1;
            else if(alpha() && hit(mx,my,px+81,py+4,4,68))channel=2;
            else if(hit(mx,my,px+3,py+77,38,10))copy();
            else if(hit(mx,my,px+43,py+77,alpha()?36:30,10))paste();
            else if(hit(mx,my,px+pickerWidth()-12,py+77,10,10))picking=true;
            if(channel>=0)drag(mx,my);return true;
        }
        String previousSelector=selector;selector=null;channel=-1;
        if(!hit(mx,my,x,y,120,276)){naming=false;return false;}if(button!=0)return true;
        naming=hit(mx,my,x+5,y+25,75,12);
        if(my<y+23){moving=true;dx=mx-x;dy=my-y;return true;}
        if(hit(mx,my,x+85,y+25,30,12)){if(canCreate())save();return true;}
        if(hit(mx,my,x+4,y+LIST_TOP,112,LIST_HEIGHT) && !Themes.current().builtin()) {
            for(int i=0;i<Themes.selectors().size();i++)if(hit(mx,my,x+100,row(i)+2,9,9)) {
                if(Themes.selectors().get(i).key().equals(previousSelector))return true;
                selector=Themes.selectors().get(i).key();int color=Themes.color(selector);
                hue=Color.RGBtoHSB(color>>>16&255,color>>>8&255,color&255,null)[0];
                px=Math.clamp(x+110,0,Math.max(0,width-pickerWidth()));py=Math.clamp(row(i)+2,0,Math.max(0,height-90));return true;
            }
        }
        if(hit(mx,my,x+4,y+253,112,20)) {
            var theme=swatches.at(mx,my);if(theme!=null) {
                Themes.select(theme);target=scroll=0;motion.reset(0);
            }
        }
        return true;
    }
    boolean drag(float mx,float my) {
        if(!open)return false;if(picking)return true;if(moving){x=mx-dx;y=my-dy;return true;}if(selector==null || channel<0)return false;
        int color=Themes.color(selector),opacity=color>>>24;float[] hsv=Color.RGBtoHSB(color>>>16&255,color>>>8&255,color&255,null);
        if(channel==0){hsv[1]=Math.clamp((mx-px-3)/70,0,1);hsv[2]=1-Math.clamp((my-py-3)/70,0,1);}
        else if(channel==1)hue=Math.clamp((my-py-4)/68,0,1);
        else opacity=(int)((1-Math.clamp((my-py-4)/68,0,1))*255);
        Themes.setColor(selector,opacity<<24|Color.HSBtoRGB(hue,hsv[1],hsv[2])&0xffffff);return true;
    }
    void release(){channel=-1;moving=false;}
    boolean scroll(float mx,float my,double amount) {
        if(open && picking)return true;
        if(!open || !hit(mx,my,x,y,120,276))return false;
        if(hit(mx,my,x+4,y+253,112,20))presetScroll=Math.clamp(presetScroll-(float)amount*35,0,swatches.maxScroll());
        else if(hit(mx,my,x+4,y+LIST_TOP,112,LIST_HEIGHT))target=Math.clamp(target-(float)amount*35,0,maxScroll());
        return true;
    }
    boolean key(KeyEvent event) {
        if(!open)return false;
        if(picking){picking=false;pickRequest++;return true;}
        if(event.key()==GLFW.GLFW_KEY_ESCAPE){if(contextTheme!=null)contextTheme=null;else if(selector!=null)selector=null;else if(naming)naming=false;else open=false;return true;}if(!naming)return false;
        if(event.key()==GLFW.GLFW_KEY_BACKSPACE && !name.isEmpty())name=name.substring(0,name.offsetByCodePoints(name.length(),-1));
        else if(event.key()==GLFW.GLFW_KEY_ENTER && canCreate())save();return true;
    }
    boolean character(CharacterEvent event) {
        if(!open || !naming)return false;
        if(!Character.isISOControl(event.codepoint()) && "\\/:*?\"<>|".indexOf(event.codepoint())<0 && name.length()<80){name+=event.codepointAsString();error="";}return true;
    }
    private boolean canCreate(){return !name.isBlank() && !name.trim().equalsIgnoreCase("Theme") && Themes.all().stream().noneMatch(t->t.name().equalsIgnoreCase(name.trim()));}
    private static String formatColor(int color,boolean alpha){long value=alpha?Integer.toUnsignedLong(Integer.rotateLeft(color,8)):color&0xffffff;return String.format(alpha?"#%08X":"#%06X",value);}
    private void copy(){Minecraft.getInstance().keyboardHandler.setClipboard(formatColor(Themes.color(selector),alpha()));}
    private void paste() {
        Integer color=parseColor(Minecraft.getInstance().keyboardHandler.getClipboard(),Themes.color(selector));if(color==null)return;
        Themes.setColor(selector,color);hue=Color.RGBtoHSB(color>>>16&255,color>>>8&255,color&255,null)[0];
    }
    private static Integer parseColor(String input,int previous) {
        String value=input.replace("#","");if(!value.matches("(?i)[0-9a-f]{6}([0-9a-f]{2})?"))return null;
        long parsed=Long.parseLong(value,16);return value.length()==8?Integer.rotateRight((int)parsed,8):previous&0xff000000|(int)parsed;
    }
    private void pick(float mx,float my,float width,float height) {
        String key=selector;int previous=Themes.color(key);long request=++pickRequest;var mc=Minecraft.getInstance();var screen=mc.screen;
        try{net.minecraft.client.Screenshot.takeScreenshot(mc.getMainRenderTarget(),image->{
            try(image) {
                int color=sample(image,mx,my,width,height,previous);
                mc.execute(()->{if(open && mc.screen==screen && request==pickRequest && key.equals(selector)){Themes.setColor(key,color);hue=Color.RGBtoHSB(color>>>16&255,color>>>8&255,color&255,null)[0];}});
            }
        });}catch(RuntimeException e){error="Could not get color: "+e.getMessage();}
    }
    private static int sample(com.mojang.blaze3d.platform.NativeImage image,float mx,float my,float width,float height,int previous) {
        int ix=Math.clamp((int)(mx/Math.max(1,width)*image.getWidth()),0,image.getWidth()-1);
        int iy=Math.clamp((int)(my/Math.max(1,height)*image.getHeight()),0,image.getHeight()-1);
        return previous&0xff000000|image.getPixel(ix,iy)&0xffffff;
    }
    private void save(){try{Themes.saveAs(name,Minecraft.getInstance().getUser().getName());presetScroll=swatches.update(Themes.all(),x+5,y+254,presetScroll);error="";naming=false;}catch(java.io.IOException e){error=e.getMessage();}}
    private static boolean hit(float mx,float my,float x,float y,float w,float h){return mx>=x && mx<x+w && my>=y && my<y+h;}
}
