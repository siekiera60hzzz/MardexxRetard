package ua.mardexx.retard.ui;

import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import ua.mardexx.retard.Modules;

public final class HudScaleSmokeCheck {
    private static int frames;
    private static boolean done;
    public static void init() {
        ScreenEvents.AFTER_INIT.register((mc,screen,w,h)->ScreenEvents.afterRender(screen).register((s,g,mx,my,delta)->{
            if(done || mc.getOverlay()!=null)return;
            try {
                var opt=Modules.get("Interface").allOptions().stream().filter(o->o.key().equals("window.scale.logo")).findFirst().orElseThrow();
                float wanted=frames<8?1:frames<16?2:5;
                opt.setFraction((wanted-1)/4);
                if(HudLayout.elementScale("logo")!=wanted || HudLayout.elementScale("armor")!=1)throw new AssertionError("Independent scale values");
                try(var panel=HudLayout.panel(g,"logo",10,10)) {
                    if(HudLayout.detailScale()!=wanted)throw new AssertionError("Panel rendering scale");
                    UiShapes.window(g,10,10,70,30,4,0xdd303030,0xffffffff);
                    UiFont.medium(12).draw(g,"Żółć HUD",12,11,0xffffffff);
                    UiFont.medium(14).tight(g,"Scale "+wanted,12,20,0xffffffff);
                    UiFont.icons(14).draw(g,"C",12,29,0xffffffff);
                    HudLayout.bounds("logo",10,10,70,30);
                }
                if(HudLayout.detailScale()!=1)throw new AssertionError("Panel scale leaked to following elements");
                var field=HudLayout.class.getDeclaredField("bounds");field.setAccessible(true);
                Object rect=((java.util.Map<?,?>)field.get(null)).get("logo");
                var width=rect.getClass().getDeclaredMethod("w");width.setAccessible(true);
                if((float)width.invoke(rect)!=70*wanted)throw new AssertionError("Mouse hit bounds follow scaled size");
                if(++frames>=24){done=true;result("PASS");System.out.println("HUD_SCALE_SMOKE_PASS independent 1x/2x/5x scale, 5x font atlases, scaled mouse bounds and transform restoration");mc.stop();}
            } catch(Throwable failure){done=true;result("FAIL");failure.printStackTrace();mc.stop();}
        }));
    }
    private static void result(String value){try{java.nio.file.Files.writeString(java.nio.file.Path.of(System.getProperty("mardexx.verification.result")),value);}catch(Exception e){throw new RuntimeException(e);}}
}
