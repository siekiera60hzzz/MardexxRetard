package ua.mardexx.retard.ui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.world.entity.EquipmentSlot;
import ua.mardexx.retard.Modules;

final class ArmorHud {
    private static final Modules.Option ENABLED=Modules.get("Interface").bool("windows.armor","Armor",false);
    private static final EquipmentSlot[] SLOTS={EquipmentSlot.FEET,EquipmentSlot.LEGS,EquipmentSlot.CHEST,EquipmentSlot.HEAD};
    static void init() {}
    static void render(GuiGraphics g,Minecraft mc) {
        if(!ENABLED.enabled())return;
        boolean equipped=false;
        for(var slot:SLOTS)if(!mc.player.getItemBySlot(slot).isEmpty())equipped=true;
        if(!equipped && !(mc.screen instanceof ChatScreen))return;
        float x=HudLayout.x("armor",2,76),y=HudLayout.y("armor",190,24);
        try(var panel=HudLayout.panel(g,"armor",x,y)) {
        UiShapes.window(g,x,y,76,24,4,HudStyle.background("armor"),0);
        for(int i=0;i<SLOTS.length;i++) {
            var item=mc.player.getItemBySlot(SLOTS[i]);
            float left=x+3+i*18;
            g.pose().pushMatrix();g.pose().translate(left,y+2);g.renderItem(item,0,0);g.pose().popMatrix();
            UiShapes.box(g,left,y+17.5f,16,3,.5f,UiShapes.WINDOW,0);
            float durability=item.isEmpty()?0:item.isDamageableItem()?1-item.getDamageValue()/(float)item.getMaxDamage():1;
            if(durability>0)UiShapes.box(g,left,y+17.5f,16*durability,3,.2f,UiShapes.ACCENT,0);
        }
        HudLayout.bounds("armor",x,y,76,24);
        }
    }
    private ArmorHud() {}
}
