package ua.mardexx.retard.ui;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.List;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.util.Util;
import ua.mardexx.retard.Modules;

final class HudLayout {
    private record Rect(float x,float y,float w,float h,long frame) {
        boolean contains(double px,double py) {return px>=x && py>=y && px<x+w && py<y+h;}
    }
    private static final Map<String,Rect> bounds=new LinkedHashMap<>();
    private static String dragging;
    private static float grabX,grabY;
    private static List<Modules.Option> menu=List.of(), renderedMenu=List.of();
    private static float menuX,menuY,menuWidth;
    private static UiAnimation menuAppearance=new UiAnimation(false,true,200);
    private static final Map<Modules.Option,UiAnimation> switches=new java.util.HashMap<>();
    private static final Map<String,UiAnimation> chipStates=new java.util.HashMap<>(), chipHovers=new java.util.HashMap<>();
    private static float controlHeight(Modules.Option option) {
        if(isCompact(option) || !option.choices().isEmpty())return 22;
        return option.key().endsWith(".transparent")?8:10;
    }
    private static boolean isCompact(Modules.Option option) {return option.key().equals("window.logo.logo");}
    private static float menuHeight() {float height=7;for(var option:menu)height+=controlHeight(option);return height;}
    private static List<String> choices(Modules.Option option) {return isCompact(option)?List.of("Full","Compact"):option.choices();}
    private static boolean selected(Modules.Option option,String choice) {return isCompact(option)?option.enabled()==choice.equals("Compact"):option.selected(choice);}
    private static String label(Modules.Option option) {
        if(option.key().endsWith(".transparent")) return "Transparent background";
        if(isCompact(option)) return "Logo";
        return switch(option.key()) {
            case "window.targetInfo.showParticles" -> "Particles";
            case "window.targetInfo.showArmor" -> "Show armor";
            case "window.targetInfo.showFromMouse" -> "On hover";
            case "window.staffOnline.showSkinSetting" -> "Show skin";
            default -> option.label();
        };
    }
    private static float scale() {return 2f/Minecraft.getInstance().getWindow().getGuiScale();}
    static void init() {
        ScreenEvents.AFTER_INIT.register((mc,screen,width,height)->{
            if(!(screen instanceof ChatScreen)) return;
            menu=List.of();
            ScreenMouseEvents.allowMouseClick(screen).register((s,event)->{
                double x=event.x()/scale(),y=event.y()/scale();
                if(!menu.isEmpty()) {
                    if(x>=menuX && x<menuX+menuWidth && y>=menuY && y<menuY+menuHeight()) {
                        float top=menuY+3.5f;
                        for(var option:menu) {
                            if(y>=top && y<top+controlHeight(option)) {
                                if(!choices(option).isEmpty()) {
                                    if(y>=top+10) {
                                        float chipX=menuX+3.5f;
                                        for(String choice:choices(option)) {
                                            float chipWidth=UiFont.medium(12).tightWidth(choice)+5;
                                            if(x>=chipX && x<chipX+chipWidth) {
                                                if(isCompact(option)) {if(option.enabled()!=choice.equals("Compact"))option.next(1);}
                                                else option.select(choice);
                                                break;
                                            }
                                            chipX+=chipWidth+2;
                                        }
                                    }
                                } else option.next(event.button()==1?-1:1);
                                break;
                            }
                            top+=controlHeight(option);
                        }
                        return false;
                    }
                    menu=List.of();
                }
                for(var entry:bounds.entrySet()) {
                    var rect=entry.getValue();
                    if(!rect.contains(x,y)) continue;
                    boolean fixed=entry.getKey().equals("logo") || entry.getKey().equals("notification");
                    if(event.button()==2) {if(!fixed)UiState.remove("hud."+entry.getKey());return false;}
                    if(event.button()==1) {
                        String prefix=switch(entry.getKey()) {
                            case "potions" -> "window.activePotions.";
                            case "target" -> "window.targetInfo.";
                            case "staff" -> "window.staffOnline.";
                            default -> "window."+entry.getKey()+".";
                        };
                        var options=new java.util.ArrayList<>(Modules.get("Interface").options().stream().filter(o->o.key().startsWith(prefix)).toList());
                        options.sort(java.util.Comparator.comparingInt(o->o.key().endsWith(".transparent")?2:isCompact(o)?1:0));
                        menu=List.copyOf(options);
                        menuAppearance=new UiAnimation(false,true,200);switches.clear();
                        for(var option:menu)if(option.isBoolean())switches.put(option,UiAnimation.out(option.enabled(),200));
                        var font=UiFont.medium(12);
                        menuWidth=entry.getKey().equals("notification")?100:entry.getKey().equals("target")?84:75;
                        for(var option:menu) {
                            if(!choices(option).isEmpty()) {
                                float line=5;
                                for(var choice:choices(option))line+=font.tightWidth(choice)+7;
                                menuWidth=Math.max(menuWidth,line);
                            }
                        }
                        menuX=Math.clamp((float)x,0,Math.max(0,s.width/scale()-menuWidth));
                        menuY=Math.clamp((float)y,0,Math.max(0,s.height/scale()-menuHeight()));
                        return false;
                    }
                    if(event.button()!=0) return true;
                    if(fixed)return false;
                    dragging=entry.getKey();grabX=(float)x-rect.x;grabY=(float)y-rect.y;
                    s.setDragging(true);
                    return false;
                }
                return true;
            });
            ScreenMouseEvents.allowMouseDrag(screen).register((s,event,dx,dy)->{
                if(dragging==null) return true;
                var rect=bounds.get(dragging);
                float x=Math.clamp((float)(event.x()/scale())-grabX,0,Math.max(0,s.width/scale()-rect.w));
                float y=Math.clamp((float)(event.y()/scale())-grabY,0,Math.max(0,s.height/scale()-rect.h));
                UiState.put("hud."+dragging,x,y);
                return false;
            });
            ScreenMouseEvents.allowMouseRelease(screen).register((s,event)->{
                if(dragging==null) return true;
                finish();s.setDragging(false);return false;
            });
            ScreenEvents.afterRender(screen).register((s,g,mx,my,delta)->{
                if(!menu.isEmpty()) renderedMenu=menu;
                float menuAlpha=menuAppearance.value(!menu.isEmpty());
                if(renderedMenu.isEmpty() || menuAlpha<=0.001f) {
                    if(menu.isEmpty()) renderedMenu=List.of();
                    return;
                }
                float smx=(float)mx/scale(),smy=(float)my/scale();
                try(var layer=UiOpacity.push(menuAlpha)) {
                g.pose().pushMatrix();g.pose().scale(scale(),scale());
                float h=7;for(var opt:renderedMenu)h+=controlHeight(opt);
                UiShapes.window(g,menuX,menuY,menuWidth,h,3,UiShapes.WINDOW,0);
                var font=UiFont.medium(12);
                float top=menuY+3.5f;
                for(var option:renderedMenu) {
                    font.tight(g,label(option),menuX+2.5f,top,UiShapes.TEXT);
                    if(!choices(option).isEmpty()) {
                        float chipX=menuX+3.5f;
                        for(var choice:choices(option)) {
                            float chipWidth=font.tightWidth(choice)+5;
                            String cKey=option.key()+":"+choice;
                            boolean active=selected(option,choice);
                            boolean hovered=!menu.isEmpty() && smx>=chipX && smx<chipX+chipWidth && smy>=top+10 && smy<top+19;
                            float selAmt=chipStates.computeIfAbsent(cKey,k->new UiAnimation(active,false,160)).value(active);
                            float hvAmt=chipHovers.computeIfAbsent(cKey,k->new UiAnimation(false,false,120)).value(hovered);
                            int bg=UiAnimation.blend(UiAnimation.blend(UiShapes.FIELD,UiShapes.ACTIVE,selAmt),UiShapes.ACTIVE,hvAmt*0.35f);
                            int fg=UiAnimation.blend(UiShapes.MUTED,UiShapes.TEXT,Math.max(selAmt,hvAmt*0.5f));
                            UiShapes.box(g,chipX,top+10,chipWidth,9,1,bg,0);
                            font.tight(g,choice,chipX+2.5f,top+10,fg);
                            chipX+=chipWidth+2;
                        }
                    } else if(option.isBoolean()) {
                        float sx=menuX+menuWidth-18.5f;
                        float amount=switches.computeIfAbsent(option,o->UiAnimation.out(o.enabled(),200)).value(option.enabled());
                        UiShapes.box(g,sx,top+.5f,15,7,3.5f,UiAnimation.blend(UiShapes.FIELD,UiShapes.ACTIVE,amount),UiShapes.OUTLINE);
                        UiShapes.box(g,sx+1+8*amount,top+1.5f,5,5,2.5f,UiShapes.TEXT,0);
                    } else font.draw(g,option.value(),menuX+menuWidth-font.width(option.value())-3.5f,top,UiShapes.ACCENT);
                    top+=controlHeight(option);
                }
                g.pose().popMatrix();
                }
            });
            ScreenEvents.remove(screen).register(s->{finish();menu=List.of();});
        });
    }
    private static void finish() {
        if(dragging!=null) {dragging=null;UiState.save();}
    }
    static float x(String id,float fallback,float width) {
        float screen=Minecraft.getInstance().getWindow().getGuiScaledWidth()/scale();
        if(id.equals("logo"))return fallback;
        return Math.clamp(UiState.read("hud."+id,"x",fallback),0,Math.max(0,screen-width));
    }
    static float y(String id,float fallback,float height) {
        float screen=Minecraft.getInstance().getWindow().getGuiScaledHeight()/scale();
        if(id.equals("logo"))return fallback;
        return Math.clamp(UiState.read("hud."+id,"y",fallback),0,Math.max(0,screen-height));
    }
    static void bounds(String id,float x,float y,float w,float h) {
        bounds.put(id,new Rect(x,y,w,h,Util.getMillis()));
    }
    static void beginFrame() {bounds.clear();}
    private HudLayout() {}
}
