package ua.mardexx.retard.ui;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;
import ua.mardexx.retard.Modules;

public final class MardexxScreen extends Screen {
    private static final List<String> CATEGORIES=List.of("Combat","Movement","Visuals","Player","Miscellaneous");
    private record Row(Modules.Entry entry,Modules.Option option,float top,float height,float bodyTop,float bodyBottom,float amount) {}
    private final List<List<Modules.Entry>> categories=new ArrayList<>();
    private final Set<Modules.Entry> expanded=new HashSet<>();
    private final java.util.Map<Modules.Entry,UiAnimation> expansion=new java.util.HashMap<>(), colors=new java.util.HashMap<>(), moduleHovers=new java.util.HashMap<>();
    private final java.util.Map<Modules.Option,UiAnimation> switches=new java.util.HashMap<>(), optionVisibilities=new java.util.HashMap<>(), actionHovers=new java.util.HashMap<>(), keyStates=new java.util.HashMap<>();
    private final java.util.Map<Modules.Option,UiValue> sliders=new java.util.HashMap<>(), keyWidths=new java.util.HashMap<>();
    private final java.util.Map<String,UiAnimation> chipStates=new java.util.HashMap<>(), chipHovers=new java.util.HashMap<>();
    private final UiAnimation[] scrollHovers={new UiAnimation(false,false,150),new UiAnimation(false,false,150),new UiAnimation(false,false,150),new UiAnimation(false,false,150),new UiAnimation(false,false,150)};
    private final UiAnimation searchFocus=new UiAnimation(false,false,200);
    private final java.util.Map<Modules.Option,Float> marquee=new java.util.HashMap<>();
    private long lastFrameNs=System.nanoTime();
    private final UiColorPicker colorPicker=new UiColorPicker();
    private final UiBindPopup bindPopup=new UiBindPopup();
    private final ThemeEditor themeEditor=new ThemeEditor();
    private final ConfigEditor configEditor=new ConfigEditor();
    public static void openConfigs(){var mc=net.minecraft.client.Minecraft.getInstance();if(mc.screen instanceof MardexxScreen screen)screen.configEditor.open(screen.width/screen.scale(),screen.height/screen.scale());}
    public static void openThemes(){var mc=net.minecraft.client.Minecraft.getInstance();if(mc.screen instanceof MardexxScreen screen)screen.themeEditor.open(screen.height/screen.scale());}
    private final UiAnimation visibility=new UiAnimation(false,true,250);
    private boolean closing;
    private static MardexxScreen fading;
    private final float[] scroll=new float[5],scrollTarget=new float[5];
    // Source sK: 35 units per wheel notch, jy[7] quadratic ease-out over 150 ms.
    private final UiValue[] scrollMotion={new UiValue(0,150),new UiValue(0,150),new UiValue(0,150),new UiValue(0,150),new UiValue(0,150)};
    private String search="";
    private int caret,selection;
    private float searchOffset;
    private boolean searchDragging;
    private boolean searching;


    private Modules.Option slider;
    private float sliderLeft;

    public MardexxScreen() {
        super(Component.literal(ua.mardexx.retard.ClientBrand.NAME));
        var all=Modules.all();
        for(var e:all) {
            boolean open=UiState.flag("expanded."+e.name());
            if(open) expanded.add(e);
            expansion.put(e,new UiAnimation(open,false));
            colors.put(e,new UiAnimation(e.enabled(),true));
            for(var option:e.guiAllOptions()) {
                optionVisibilities.put(option,new UiAnimation(option.isVisible(),false,200));
                if(option.isBoolean())switches.put(option,UiAnimation.out(option.enabled(),300));
                if(option.isNumber())sliders.put(option,new UiValue((float)option.fraction(),100));
            }
        }
        for(String category:CATEGORIES) categories.add(all.stream().filter(e->e.category().equals(category) && !e.hidden())
            .sorted(Comparator.comparing(Modules.Entry::name,String.CASE_INSENSITIVE_ORDER)).toList());
    }
    private float scale() {
        return 2f/minecraft.getWindow().getGuiScale();
    }
    private float left(int i) { return (float)Math.floor(width/scale()/2-308)+i*126; }
    private float top(int i) { return (float)Math.floor(height/scale()/2-137.5f); }
    private float searchX() { return width/scale()/2-56.5f; }
    private float searchY() { return height/scale()/2+147.5f; }
    private List<Row> rows(int i) {
        List<Row> rows=new ArrayList<>();float y=0;
        String query=search.toLowerCase(Locale.ROOT);
        for(var e:categories.get(i)) {
            if(!e.name().toLowerCase(Locale.ROOT).contains(query) && !e.label().toLowerCase(Locale.ROOT).contains(query)) continue;
            float amount=expansion.get(e).value(expanded.contains(e));
            float bodyTop=y+17,bodyBottom=bodyTop;
            var opts=e.guiAllOptions();
            List<Float> visibilities=new ArrayList<>(opts.size());
            for(var opt:opts) {
                float vis=optionVisibilities.computeIfAbsent(opt,o->new UiAnimation(o.isVisible(),false,200)).value(opt.isVisible());
                visibilities.add(vis);
                bodyBottom+=optionHeight(opt)*amount*vis;
            }
            rows.add(new Row(e,null,y,17,bodyTop,bodyBottom,amount));y+=17;
            if(amount>0.001f) for(int idx=0;idx<opts.size();idx++) {
                float vis=visibilities.get(idx);
                if(vis<=0.001f) continue;
                var opt=opts.get(idx);
                float h=optionHeight(opt)*amount*vis;
                rows.add(new Row(e,opt,y,h,bodyTop,bodyBottom,amount*vis));y+=h;
            }
            y+=3;
        }
        return rows;
    }
    private record Chip(String value,float x,float y,float width) {}
    private static List<Chip> chips(Modules.Option option) {
        List<Chip> chips=new ArrayList<>();
        float x=4,y=13;
        var font=UiFont.regular(12);
        for(String value:option.choices()) {
            float w=Math.min(94,font.tightWidth(value+"10"));
            if(x>4 && x+w>98) {x=4;y+=10;}
            chips.add(new Chip(value,x,y,w));x+=w;
        }
        return chips;
    }
    private float optionHeight(Modules.Option option) {
        if(option.isAction())return 19;
        if(option.isColor())return colorPicker.expanded(option)?80:15;
        if(option.isNumber()) return 24;
        if(!option.choices().isEmpty()) return chips(option).getLast().y+12;
        return 15;
    }
    private float scrollMax(List<Row> rows) {
        if(rows.isEmpty()) return 0;
        var last=rows.getLast();return Math.max(0,last.top+last.height-241);
    }
    @Override public void render(GuiGraphics g,int mouseX,int mouseY,float delta) {
        float alpha=visibility.value(!closing);
        try(var opacity=UiOpacity.push(alpha)) {renderContents(g,mouseX,mouseY,delta);}
    }
    private float lastDeltaSec() {
        long now=System.nanoTime();
        float dt=Math.clamp((now-lastFrameNs)/1_000_000_000f,0f,0.1f);
        lastFrameNs=now;
        return dt;
    }
    private void drawSettingLabel(GuiGraphics g,UiFont font,Modules.Option option,String label,float x,float y,float maxWidth,float rowX,float rowY,float rowH,int color,float mx,float my,float panelTop,float panelBottom,float dt) {
        float textW=font.tightWidth(label);
        boolean overflow=textW>maxWidth+0.5f;
        boolean hovered=overflow && hit(mx,my,rowX,rowY,102,Math.max(12,rowH)) && my>=panelTop && my<panelBottom;
        float offset=marquee.getOrDefault(option,0f);
        float gap=16f;
        if(hovered) {
            offset+=dt*28f;
            if(offset>=textW+gap) offset-=textW+gap;
        } else if(offset>0f) {
            offset=Math.max(0f,offset-dt*90f);
        }
        marquee.put(option,offset);
        g.enableScissor((int)x,(int)(y-2),(int)(x+maxWidth),(int)(y+13));
        font.tight(g,label,x-offset,y,color);
        if(overflow && offset>0.5f && (maxWidth-(textW-offset+gap))>0f) {
            font.tight(g,label,x-offset+textW+gap,y,color);
        }
        g.disableScissor();
    }
    private void toggleExpanded(Modules.Entry entry) {
        if(!expanded.remove(entry)) expanded.add(entry);
        expansion.get(entry).value(expanded.contains(entry));
        UiState.flag("expanded."+entry.name(),expanded.contains(entry));
    }
    private void renderContents(GuiGraphics g,int mouseX,int mouseY,float delta) {
        float s=scale();float mx=mouseX/s,my=mouseY/s;
        float dt=lastDeltaSec();
        var header=UiFont.medium(24);var name=UiFont.regular(17);var small=UiFont.regular(14);
        Modules.Entry hover=null;
        g.pose().pushMatrix();g.pose().scale(s,s);
        for(int i=0;i<5;i++) {
            float x=left(i),y=top(i);
            UiShapes.window(g,x,y,120,275,8.5f,UiShapes.PANEL,UiShapes.OUTLINE);
            header.tightCentered(g,CATEGORIES.get(i),x+60,y+5,UiShapes.HEADER_TEXT);
            var rows=rows(i);float max=scrollMax(rows);
            scrollTarget[i]=Math.clamp(scrollTarget[i],0,max);
            scroll[i]=Math.clamp(scrollMotion[i].value(scrollTarget[i]),0,max);
            g.enableScissor((int)(x+5),(int)(y+24),(int)(x+115),(int)(y+270));
            for(var r:rows) {
                float ry=y+28+r.top-scroll[i];float cullH=r.option==null?Math.max(r.height,r.bodyBottom-r.top):r.height;if(ry+cullH<y+24 || ry>y+270) continue;
                float rx=x+9;
                if(r.option!=null) {
                    float clipTop=Math.max(y+28+r.bodyTop-scroll[i],ry);
                    float clipBottom=Math.min(y+28+r.bodyBottom-scroll[i],ry+Math.max(1f,r.height));
                    g.enableScissor((int)rx,(int)clipTop,(int)(rx+102),(int)Math.max(clipTop+1,clipBottom));
                    g.pose().pushMatrix();
                    g.pose().translate(0,-4*(1-r.amount));
                }
                try {
                    if(r.option==null) {
                        float cardHeight=r.bodyBottom-r.top;
                        boolean cardHovered=hit(mx,my,rx,ry,102,17) && hit(mx,my,x+5,y+24,110,246);
                        float en=colors.get(r.entry).value(r.entry.enabled());
                        float hv=moduleHovers.computeIfAbsent(r.entry,k->new UiAnimation(false,false,150)).value(cardHovered);
                        int fill=UiAnimation.blend(UiAnimation.blend(UiShapes.INACTIVE_FIELD,UiShapes.FIELD,en),UiShapes.ACTIVE,hv*0.25f);
                        int border=UiAnimation.blend(UiShapes.OUTLINE,UiShapes.ACCENT,hv*0.35f);
                        int labelColor=UiAnimation.blend(UiShapes.MUTED,UiShapes.TEXT,Math.clamp(0.55f+en*0.45f+hv*0.25f,0f,1f));
                        UiShapes.box(g,rx,ry,102,cardHeight,3.5f,fill,border);
                        name.tight(g,r.entry.label(),rx+4,ry+3,labelColor);
                        if(r.entry.premium()) {
                            var premium=UiFont.regular(12);
                            premium.animated(g,"PREMIUM",rx+98-premium.width("PREMIUM")-(r.entry.guiOptions().isEmpty()?0:9.5f),ry+4.5f,UiShapes.PREMIUM,2,25);
                        }
                        if(!r.entry.guiOptions().isEmpty()) {
                            int dotColor=UiAnimation.blend(UiShapes.MUTED,UiShapes.TEXT,Math.clamp(r.amount*0.7f+hv*0.5f+0.3f,0f,1f));
                            UiFont.bold(17).tight(g,"...",rx+96-UiFont.bold(17).tightWidth("..."),ry+1,dotColor);
                        }
                        if(cardHovered) hover=r.entry;
                    } else {
                        String val=r.option.value();float vw=small.width(val);
                        if(r.option.isColor()){colorPicker.render(g,r.option,rx,ry,r.amount);continue;}
                        if(r.option.isAction()) {
                            boolean aHover=hit(mx,my,rx+4,ry+2,94,13) && my>=y+24 && my<y+270;
                            float hv=actionHovers.computeIfAbsent(r.option,o->UiAnimation.out(false,200)).value(aHover);
                            int aBg=UiAnimation.alpha(UiAnimation.blend(UiShapes.INACTIVE,UiShapes.ACTIVE,hv),r.amount);
                            int aBrd=UiAnimation.alpha(UiShapes.OUTLINE,r.amount);
                            UiShapes.box(g,rx+4,ry+2,94,13,2.5f,aBg,aBrd);
                            String label=r.option.key().equals("openColorEditor") && themeEditor.isOpen()?"Close color editor":r.option.key().equals("openConfigEditor") && configEditor.isOpen()?"Close config editor":r.option.label();
                            UiFont.medium(14).tightCentered(g,label,rx+51,ry+4,UiAnimation.alpha(UiShapes.TEXT,r.amount));
                            continue;
                        }
                        if(r.option.isBoolean()) {
                            drawSettingLabel(g,small,r.option,r.option.label(),rx+4,ry+3,80,rx,ry,r.height,UiAnimation.alpha(UiShapes.TEXT,r.amount),mx,my,y+24,y+270,dt);
                            UiShapes.box(g,rx+88,ry+2.5f,10,10,2.5f,0,UiAnimation.alpha(UiShapes.OUTLINE,r.amount));
                            float switchAmount=switches.computeIfAbsent(r.option,o->UiAnimation.out(o.enabled(),300)).value(r.option.enabled());
                            UiIcons.checkbox(g,true,rx+90,ry+4.5f,switchAmount,UiAnimation.alpha(UiShapes.SWITCH,r.amount*switchAmount));
                            UiIcons.checkbox(g,false,rx+90,ry+4.5f,1-switchAmount,UiAnimation.alpha(UiShapes.INACTIVE_SWITCH,r.amount*(1-switchAmount)));
                            continue;
                        }
                        if(!r.option.choices().isEmpty()) {
                            float titleMax=94;
                            if(r.option.isGroup()) {
                                String count=r.option.choices().stream().filter(r.option::selected).count()+" of "+r.option.choices().size();
                                float countW=small.tightWidth(count);
                                titleMax=Math.max(12,92-countW);
                                small.tight(g,count,rx+98-countW,ry+2,UiAnimation.alpha(UiShapes.TEXT,r.amount));
                            }
                            drawSettingLabel(g,small,r.option,r.option.label(),rx+4,ry+2,titleMax,rx,ry,13,UiAnimation.alpha(UiShapes.TEXT,r.amount),mx,my,y+24,y+270,dt);
                            var chipFont=UiFont.regular(12);
                            for(var chip:chips(r.option)) {
                                String chipKey=r.entry.name()+":"+r.option.key()+":"+chip.value;
                                boolean sel=r.option.selected(chip.value);
                                boolean cHover=hit(mx,my,rx+chip.x,ry+chip.y,chip.width,9) && my>=y+24 && my<y+270;
                                float selAmt=chipStates.computeIfAbsent(chipKey,k->new UiAnimation(sel,false,180)).value(sel);
                                float chHover=chipHovers.computeIfAbsent(chipKey,k->new UiAnimation(false,false,140)).value(cHover);
                                int chipBg=UiAnimation.blend(UiAnimation.blend(UiShapes.FIELD,UiShapes.ACTIVE,selAmt),UiShapes.ACTIVE,chHover*0.35f);
                                int chipBrd=UiAnimation.blend(UiShapes.OUTLINE,UiShapes.ACCENT,chHover*0.45f);
                                int chipText=UiAnimation.blend(UiShapes.MUTED,UiShapes.TEXT,Math.max(selAmt,chHover*0.6f));
                                UiShapes.box(g,rx+chip.x+.5f,ry+chip.y+.5f,chip.width-1,9,2,
                                        UiAnimation.alpha(chipBg,r.amount),UiAnimation.alpha(chipBrd,r.amount));
                                chipFont.tight(g,chip.value,rx+chip.x+chip.width/2-chipFont.tightWidth(chip.value)/2-1,ry+chip.y+1,
                                        UiAnimation.alpha(chipText,r.amount));
                            }
                            continue;
                        }
                        if(r.option.isNumber()) {
                            var valueFont=UiFont.regular(12);
                            float valueWidth=valueFont.tightWidth(val);
                            UiShapes.box(g,rx+94-valueWidth,ry+3,valueWidth+4,10,2,UiAnimation.alpha(UiShapes.SLIDER_WINDOW,r.amount),UiAnimation.alpha(UiShapes.OUTLINE,r.amount));
                            float fill=sliders.computeIfAbsent(r.option,o->new UiValue((float)r.option.fraction(),100)).value((float)r.option.fraction())*92;
                            UiShapes.box(g,rx+5,ry+16,92,4,2,UiAnimation.alpha(UiShapes.FIELD,r.amount),UiAnimation.alpha(UiShapes.OUTLINE,r.amount));
                            if(fill>1) UiShapes.box(g,rx+5.5f,ry+16.5f,fill-1,3,1.5f,UiAnimation.alpha(UiShapes.SLIDER,r.amount),0);
                            UiShapes.box(g,rx+Math.clamp(fill,4,90)+.5f,ry+14.5f,7,7,3.5f,UiAnimation.alpha(UiShapes.SLIDER_CIRCLE,r.amount),0);
                            drawSettingLabel(g,small,r.option,r.option.label(),rx+4,ry+3,Math.max(8,86-valueWidth),rx,ry,r.height,UiAnimation.alpha(UiShapes.TEXT,r.amount),mx,my,y+24,y+270,dt);
                            valueFont.tight(g,val,rx+95-valueWidth,ry+4,UiAnimation.alpha(UiShapes.TEXT,r.amount));
                            continue;
                        }
                        if(r.option.isKey()) {
                            String keyText=bindPopup.isCapturingKey(r.option)?"...":val;
                            var keyFont=UiFont.regular(12);
                            float targetKw=Math.max(11,keyFont.tightWidth(keyText)+6);
                            float kw=keyWidths.computeIfAbsent(r.option,o->new UiValue(targetKw,120)).value(targetKw);
                            float kx=rx+98-kw;
                            boolean keyCapturing=bindPopup.isCapturingKey(r.option);
                            boolean keyActive=keyCapturing || (r.option.bind()>=0 && !val.equals("None"));
                            boolean keyHover=hit(mx,my,kx,ry+2,kw,11) && my>=y+24 && my<y+270;
                            float kState=keyStates.computeIfAbsent(r.option,o->new UiAnimation(keyActive,false,150)).value(keyActive || keyHover);
                            int kBg=UiAnimation.alpha(UiAnimation.blend(UiShapes.FIELD,UiShapes.ACTIVE,kState*(keyHover?0.95f:0.75f)),r.amount);
                            int kBrd=UiAnimation.alpha(UiAnimation.blend(UiShapes.OUTLINE,UiShapes.ACCENT,keyCapturing?0.85f:(keyHover?0.55f:0f)),r.amount);
                            drawSettingLabel(g,small,r.option,r.option.label(),rx+4,ry+3,Math.max(8,kx-rx-6),rx,ry,r.height,UiAnimation.alpha(UiShapes.TEXT,r.amount),mx,my,y+24,y+270,dt);
                            UiShapes.box(g,kx,ry+2,kw,11,3,kBg,kBrd);
                            g.enableScissor((int)(kx+1),(int)(ry+2),(int)(kx+kw-1),(int)(ry+13));
                            keyFont.keyCentered(g,keyText,kx+kw/2f,ry+7.5f,UiAnimation.alpha(UiShapes.TEXT,r.amount));
                            g.disableScissor();
                            continue;
                        }
                        drawSettingLabel(g,small,r.option,r.option.label(),rx+4,ry+2.5f,Math.max(8,90-vw),rx,ry,r.height,UiAnimation.alpha(UiShapes.TEXT,r.amount),mx,my,y+24,y+270,dt);
                        small.draw(g,val,rx+98-vw,ry+2.5f,UiAnimation.alpha(UiShapes.ACCENT,r.amount));
                    }
                } finally {
                    if(r.option!=null) {g.pose().popMatrix();g.disableScissor();}
                }
            }
            g.disableScissor();
            if(max>0) {
                float thumb=Math.max(13,239*241/(241+max));
                float thumbY=y+28+(239-thumb)*scroll[i]/max;
                float sbHover=scrollHovers[i].value(hit(mx,my,x+112,y+26,6,243));
                int sbColor=UiAnimation.blend(UiShapes.SCROLL,UiShapes.ACCENT,sbHover*0.45f);
                UiShapes.box(g,x+114.5f,thumbY,2,thumb,1,sbColor,0);
            }
        }
        float focusAmt=searchFocus.value(searching);
        UiShapes.window(g,searchX(),searchY(),120,24,5,UiShapes.PANEL,UiAnimation.blend(UiShapes.OUTLINE,UiShapes.ACCENT,focusAmt));
        var searchFont=UiFont.medium(17);
        String text=search.isEmpty() && !searching?"Search":search;
        g.enableScissor((int)searchX()+4,(int)searchY(),(int)searchX()+116,(int)searchY()+24);
        float caretWidth=searchFont.width(search.substring(0,caret));
        searchOffset=Math.clamp(searchOffset,Math.max(0,caretWidth-108),caretWidth);
        float textX=searchX()+6-searchOffset;
        if(searching && selection!=caret) {
            float start=searchFont.width(search.substring(0,Math.min(caret,selection)));
            float end=searchFont.width(search.substring(0,Math.max(caret,selection)));
            g.fill((int)(textX+start),(int)(searchY()+4),(int)(textX+end),(int)(searchY()+19),UiOpacity.color(0x8056397f));
        }
        searchFont.draw(g,text,textX,searchY()+5,UiShapes.MUTED);
        if(searching && (System.currentTimeMillis()/400)%2==0)
            g.fill((int)(textX+caretWidth),(int)(searchY()+4),(int)(textX+caretWidth)+1,(int)(searchY()+19),UiOpacity.color(UiShapes.TEXT));
        g.disableScissor();
        var help=UiFont.medium(15);
        boolean hints=com.mojang.blaze3d.platform.InputConstants.isKeyDown(minecraft.getWindow(),GLFW.GLFW_KEY_LEFT_CONTROL)
            && com.mojang.blaze3d.platform.InputConstants.isKeyDown(minecraft.getWindow(),GLFW.GLFW_KEY_G);
        String helpText=hints?"Right-click a module for settings or an option to bind. Middle-click to bind a module.":"Hold CTRL + G for more options";
        help.centered(g,helpText,width/s/2,searchY()+28,UiShapes.MUTED);
        if(hover!=null && !hover.description().isBlank() && !searching) {
            String description=hover.description().replace('\n',' ');
            var tip=UiFont.medium(20);
            tip.centered(g,description,width/s/2,20,UiShapes.TOOLTIP_TEXT);
        }
        colorPicker.renderPopup(g,width/scale(),height/scale(),mx,my);
        bindPopup.render(g,width/scale(),height/scale());
        themeEditor.render(g,mx,my);
        configEditor.render(g,mx,my);
        g.pose().popMatrix();
    }
    @Override public boolean mouseClicked(MouseButtonEvent click,boolean twice) {
        if(configEditor.click((float)click.x()/scale(),(float)click.y()/scale(),click.button(),width/scale(),height/scale()))return true;
        if(themeEditor.click((float)click.x()/scale(),(float)click.y()/scale(),click.button(),width/scale(),height/scale()))return true;
        if(bindPopup.click((float)click.x()/scale(),(float)click.y()/scale(),click.button(),width/scale(),height/scale()))return true;
        if(colorPicker.clickPopup((float)click.x()/scale(),(float)click.y()/scale(),click.button(),width/scale(),height/scale()))return true;


        float mx=(float)click.x()/scale(),my=(float)click.y()/scale();
        searching=hit(mx,my,searchX(),searchY(),120,24);
        if(searching) {

            caret=searchPosition(mx);
            selection=twice?0:caret;
            if(twice) caret=search.length();
            searchDragging=click.button()==0;
            setDragging(searchDragging);
            return true;
        }
        for(int i=4;i>=0;i--) {
            float x=left(i),y=top(i);
            if(!hit(mx,my,x,y,120,275)) continue;
            if(my<y+24) return true;
            if(!hit(mx,my,x+9,y+24,102,246)) return true;
            for(var row:rows(i)) {
                if(row.option!=null && !row.option.isVisible()) continue;
                if(!hit(mx,my,x+9,y+28+row.top-scroll[i],102,row.height)) continue;
                if(click.button()==1 && row.option==null && !row.entry.guiOptions().isEmpty()) {
                    toggleExpanded(row.entry);
                    return true;
                }
                if(row.option!=null) {
                    float rowY=y+28+row.top-scroll[i];
                    if(row.option.isColor()) { if(click.button()==0) colorPicker.click(row.option,x+9,rowY,mx,my); }
                    else if(row.option.isKey()) {
                        if(click.button()==0) bindPopup.openKeyOption(row.option);
                        else if(click.button()==2) row.option.setKey(-1);
                    }
                    else if(row.option.isNumber()) {
                        if(click.button()==0 && my>=rowY+15) {
                            slider=row.option;sliderLeft=x+14;
                            setDragging(true);
                            slider.setFraction((mx-sliderLeft)/92);
                        } else if(click.button()==2) row.option.reset();
                    }
                    else if(!row.option.choices().isEmpty()) {
                        if(click.button()==0) {
                            for(var chip:chips(row.option)) if(hit(mx,my,x+9+chip.x,rowY+chip.y,chip.width,9))
                                row.option.select(chip.value);
                        } else if(click.button()==2) row.option.reset();
                    }
                    else if(row.option.isBoolean()) {
                        if(click.button()==0) row.option.next(1);
                        else if(click.button()==1) bindPopup.openOption(row.option,x+9,rowY);
                    }
                    else if(row.option.isAction() && click.button()==0 && hit(mx,my,x+13,rowY+2,94,13)) row.option.next(1);
                }
                else if(click.button()==0) row.entry.toggle();
                else if(click.button()==2) bindPopup.openModule(row.entry,x+9,y+28+row.top-scroll[i]);
                return true;
            }
            return true;
        }
        return false;
    }
    @Override public boolean mouseDragged(MouseButtonEvent event,double deltaX,double deltaY) {
        if(configEditor.drag((float)event.x()/scale(),(float)event.y()/scale()))return true;
        if(themeEditor.drag((float)event.x()/scale(),(float)event.y()/scale()))return true;
        if(colorPicker.drag((float)event.x()/scale(),(float)event.y()/scale()))return true;
        if(searchDragging) {caret=searchPosition((float)event.x()/scale());return true;}
        if(slider!=null) {slider.setFraction((event.x()/scale()-sliderLeft)/92);return true;}
        return false;
    }
    @Override public boolean mouseReleased(MouseButtonEvent event) {
        configEditor.release();
        themeEditor.release();
        colorPicker.release();
        slider=null;
        searchDragging=false;
        setDragging(false);
        return super.mouseReleased(event);
    }
    @Override public boolean mouseScrolled(double x,double y,double horizontal,double vertical) {
        if(configEditor.scroll((float)x/scale(),(float)y/scale(),vertical))return true;
        if(themeEditor.scroll((float)x/scale(),(float)y/scale(),vertical))return true;
        colorPicker.close();
        if(!bindPopup.isCapturing()) bindPopup.close();
        for(int i=4;i>=0;i--) if(hit(x/scale(),y/scale(),left(i),top(i),120,275)){
            scrollTarget[i]=Math.clamp(scrollTarget[i]-(float)vertical*35,0,scrollMax(rows(i)));
            scrollMotion[i].value(scrollTarget[i]);return true;
        }
        return false;
    }
    @Override public boolean keyPressed(KeyEvent key) {
        if(configEditor.key(key))return true;
        if(themeEditor.key(key))return true;
        if(bindPopup.key(key))return true;
        if(colorPicker.key(key))return true;
        int k=key.key();
        if(false && k==-999) {
            int code=k==GLFW.GLFW_KEY_DELETE || k==GLFW.GLFW_KEY_BACKSPACE || k==GLFW.GLFW_KEY_ESCAPE?-1:k;
            bindPopup.close();return true;



        }
        if(searching && searchKey(key)) return true;
        if(k==GLFW.GLFW_KEY_ESCAPE && searching) {searching=false;return true;}
        if(k==Modules.get("ClickGui").bind() || k==GLFW.GLFW_KEY_ESCAPE){onClose();return true;}
        return super.keyPressed(key);
    }
    @Override public boolean charTyped(CharacterEvent e) {
        if(configEditor.character(e))return true;
        if(themeEditor.character(e))return true;
        if(!searching || Character.isISOControl(e.codepoint())) return false;
        editSearch(e.codepointAsString());
        return true;
    }
    private int searchPosition(float mouseX) {
        float x=mouseX-searchX()-6+searchOffset;
        var font=UiFont.medium(17);
        int position=0;
        while(position<search.length()) {
            int next=search.offsetByCodePoints(position,1);
            float left=font.width(search.substring(0,position));
            float right=font.width(search.substring(0,next));
            if(x<(left+right)/2) return position;
            position=next;
        }
        return position;
    }
    private void editSearch(String insertion) {
        int start=Math.min(caret,selection),end=Math.max(caret,selection);
        int remaining=search.codePointCount(0,start)+search.codePointCount(end,search.length());
        String text=insertion.codePoints().filter(c->!Character.isISOControl(c)).limit(Math.max(0,64-remaining))
                .collect(StringBuilder::new,StringBuilder::appendCodePoint,StringBuilder::append).toString();
        search=search.substring(0,start)+text+search.substring(end);
        caret=start+text.length();selection=caret;
        java.util.Arrays.fill(scroll,0);
        java.util.Arrays.fill(scrollTarget,0);
        for(var motion:scrollMotion)motion.reset(0);
    }
    private boolean searchKey(KeyEvent key) {
        int code=key.key();
        boolean control=(key.modifiers()&GLFW.GLFW_MOD_CONTROL)!=0;
        boolean shift=(key.modifiers()&GLFW.GLFW_MOD_SHIFT)!=0;
        if(control) {
            String selected=search.substring(Math.min(caret,selection),Math.max(caret,selection));
            switch(code) {
                case GLFW.GLFW_KEY_A -> {selection=0;caret=search.length();return true;}
                case GLFW.GLFW_KEY_C -> {minecraft.keyboardHandler.setClipboard(selected);return true;}
                case GLFW.GLFW_KEY_X -> {minecraft.keyboardHandler.setClipboard(selected);editSearch("");return true;}
                case GLFW.GLFW_KEY_V -> {editSearch(minecraft.keyboardHandler.getClipboard());return true;}
            }
        }
        switch(code) {
            case GLFW.GLFW_KEY_BACKSPACE -> {
                if(caret==selection && caret>0) selection=search.offsetByCodePoints(caret,-1);
                editSearch("");return true;
            }
            case GLFW.GLFW_KEY_DELETE -> {
                if(caret==selection && caret<search.length()) selection=search.offsetByCodePoints(caret,1);
                editSearch("");return true;
            }
            case GLFW.GLFW_KEY_LEFT -> {
                if(!shift && caret!=selection) caret=Math.min(caret,selection);
                else if(caret>0) caret=search.offsetByCodePoints(caret,-1);
            }
            case GLFW.GLFW_KEY_RIGHT -> {
                if(!shift && caret!=selection) caret=Math.max(caret,selection);
                else if(caret<search.length()) caret=search.offsetByCodePoints(caret,1);
            }
            case GLFW.GLFW_KEY_HOME -> caret=0;
            case GLFW.GLFW_KEY_END -> caret=search.length();
            default -> {return false;}
        }
        if(!shift) selection=caret;
        return true;
    }
    private static boolean hit(double px,double py,float x,float y,float w,float h) {
        return px>=x && px<x+w && py>=y && py<y+h;
    }
    @Override public void onClose() {
        closing=true;visibility.value(false);fading=this;
        slider=null;bindPopup.close();colorPicker.close();configEditor.close();searchDragging=false;
        UiState.save();minecraft.setScreen(null);
    }
    public static void renderClosing(GuiGraphics g,float delta) {
        var screen=fading;
        if(screen==null)return;
        var mc=net.minecraft.client.Minecraft.getInstance();
        if(mc.level==null || mc.screen!=null || screen.visibility.finished(false)) {fading=null;return;}
        screen.render(g,-1,-1,delta);
    }
    @Override public boolean isPauseScreen() { return false; }
    @Override public void renderBackground(GuiGraphics gui,int mouseX,int mouseY,float delta) {}
}
