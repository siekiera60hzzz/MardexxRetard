package ua.mardexx.retard.verification;

import java.util.*;
import net.minecraft.client.Minecraft;
import net.minecraft.client.input.*;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.ui.MardexxScreen;
import static ua.mardexx.retard.verification.CombatCheck.*;

final class GuiInputCheck {
    private static int ticks;
    static boolean tick(Minecraft mc)throws Exception {
        if(++ticks==1){enabled(false);mc.setScreen(new MardexxScreen());return false;}
        if(ticks<12)return false;
        var screen=(MardexxScreen)mc.screen;var module=Modules.get("Sprint");
        var option=module.guiAllOptions().stream().filter(o->o.isBoolean() && o.isVisible()).findFirst().orElseThrow();
        var search=screen.getClass().getDeclaredField("search");search.setAccessible(true);search.set(screen,"Sprint");
        var expanded=(Set<Modules.Entry>)get(screen,"expanded");expanded.add(module);
        var animations=(Map<Modules.Entry,Object>)get(screen,"expansion");
        var animation=Class.forName("ua.mardexx.retard.ui.UiAnimation").getDeclaredConstructor(boolean.class,boolean.class);animation.setAccessible(true);animations.put(module,animation.newInstance(true,false));
        var rows=screen.getClass().getDeclaredMethod("rows",int.class);rows.setAccessible(true);
        var left=screen.getClass().getDeclaredMethod("left",int.class);left.setAccessible(true);
        var top=screen.getClass().getDeclaredMethod("top",int.class);top.setAccessible(true);
        Object row=null;int category=-1;
        for(int i=0;i<5;i++)for(var candidate:(List<?>)rows.invoke(screen,i))if(get(candidate,"option")==option){row=candidate;category=i;}
        check(row!=null,"Visible Sprint setting is reachable in actual ClickGUI layout");
        float scale=2f/mc.getWindow().getGuiScale();
        double x=((float)left.invoke(screen,category)+30)*scale,y=((float)top.invoke(screen,category)+28+(float)get(row,"top")+6)*scale;
        var popup=get(screen,"bindPopup");boolean previous=option.enabled();
        screen.mouseClicked(new MouseButtonEvent(x,y,new MouseButtonInfo(1,0)),false);
        check(get(popup,"bindOption")==option,"RMB on actual boolean setting opens its bind popup");
        check(expanded.contains(module),"RMB on setting keeps parent module expanded");
        check(option.enabled()==previous,"Opening setting bind popup does not toggle its value");
        screen.keyPressed(new KeyEvent(org.lwjgl.glfw.GLFW.GLFW_KEY_ESCAPE,0,0));
        screen.mouseClicked(new MouseButtonEvent(x,y,new MouseButtonInfo(2,0)),false);
        check(get(popup,"bindOption")==null,"Middle click no longer opens setting bind popup");
        mc.setScreen(null);result("PASS");mc.stop();return true;
    }
}
