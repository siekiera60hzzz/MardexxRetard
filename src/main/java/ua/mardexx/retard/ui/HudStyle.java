package ua.mardexx.retard.ui;

import java.util.LinkedHashMap;
import java.util.Map;
import ua.mardexx.retard.Modules;

final class HudStyle {
    private static final Map<String,Modules.Option> transparency=new LinkedHashMap<>();
    static void init() {
        var module=Modules.get("Interface");
        for(String id:new String[]{"logo","inventory","activePotions","hotkeys","cooldowns","itemHotkeys","staffOnline","targetInfo","notification","armor"}) {
            String key="window."+id+".transparent";
            var existing=module.options().stream().filter(o->o.key().equals(key)).findFirst();
            boolean initial=id.equals("logo") || id.equals("hotkeys") || id.equals("inventory") || id.equals("notification") || id.equals("itemHotkeys");
            transparency.put(id,existing.orElseGet(()->module.bool(key,"Transparent background",initial)));
        }
    }
    static boolean transparent(String id) {
        var option=transparency.get(id);
        return option!=null && option.enabled();
    }
    static int background(String id) {return transparent(id)?(UiShapes.WINDOW&0xffffff)|(UiBlur.view()==null?0x32000000:0):UiShapes.WINDOW;}
    private HudStyle() {}
}
