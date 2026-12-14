package ua.mardexx.retard.ui;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.network.chat.Component;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.mixin.CooldownAccess;
import ua.mardexx.retard.mixin.CooldownTime;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.client.renderer.RenderPipelines;

final class HudPanels {
    private static final Modules.Entry MODULE=Modules.get("Interface");
    private static final Modules.Option POTIONS=MODULE.bool("windows.potions","Potions",false);
    private static final Modules.Option BAD_EFFECTS=MODULE.bool("window.activePotions.showBadEffects","Show negative effects",true);
    private static final Modules.Option INVENTORY=MODULE.bool("windows.inventory","Inventory",false);
    private static final Modules.Option HOTKEYS=MODULE.bool("windows.hotkeys","Hotkeys",false);
    private static final Modules.Option COOLDOWNS=MODULE.bool("windows.delays","Cooldowns",false);
    private static final Modules.Option ITEM_HOTKEYS=MODULE.bool("windows.funtimeHolyWorldBinds","FT / HW binds",false);
    private static final Modules.Option ITEM_HOTKEYS_READY=MODULE.bool("window.itemHotkeys.onlyWithoutCooldown","Ready only",true);
    private static final Modules.Option INVENTORY_CLEAR=MODULE.bool("window.inventory.transparent","Transparent background",true);
    private record Row(String key,String name,String value,ItemStack icon,Identifier sprite) {
        Row(String name,String value) {this(name,name,value,ItemStack.EMPTY,null);}
    }
    private static final class AnimatedRow {
        Row row;
        boolean alive;
        float amount;
        final UiAnimation animation=new UiAnimation(false,false,200);
        AnimatedRow(Row row) {this.row=row;}
    }
    private static final class Table {
        final java.util.LinkedHashMap<String,AnimatedRow> rows=new java.util.LinkedHashMap<>();
        final UiAnimation visibility=new UiAnimation(false,false,200);
        final UiValue width;
        Table(float minimum) {width=new UiValue(minimum,100);}
    }
    private static final java.util.Map<String,Table> tables=new java.util.HashMap<>();
    static void init() {
        net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.DISCONNECT.register((connection,mc)->tables.clear());
    }

    static void render(GuiGraphics g,Minecraft mc) {
        potions(g,mc);
        if(INVENTORY.enabled()) inventory(g,mc);
        hotkeys(g,mc);
        cooldowns(g,mc);
        itemHotkeys(g,mc);
    }
    private static void cooldowns(GuiGraphics g,Minecraft mc) {
        var manager=mc.player.getCooldowns();
        var access=(CooldownAccess)manager;
        List<Row> rows=new ArrayList<>();
        for(var entry:access.mardexx$entries().entrySet()) {
            int ticks=((CooldownTime)entry.getValue()).mardexx$end()-access.mardexx$tick();
            if(ticks<=0) continue;
            ItemStack icon=ItemStack.EMPTY;
            for(int i=0;i<mc.player.getInventory().getContainerSize();i++) {
                var stack=mc.player.getInventory().getItem(i);
                if(!stack.isEmpty() && manager.getCooldownGroup(stack).equals(entry.getKey())) {icon=stack;break;}
            }
            if(icon.isEmpty()) icon=BuiltInRegistries.ITEM.getOptional(entry.getKey()).map(item->item.getDefaultInstance()).orElse(ItemStack.EMPTY);
            String name=icon.isEmpty()?entry.getKey().toString():icon.getHoverName().getString();
            int seconds=(ticks+19)/20%3600;
            String time=seconds>=60?seconds/60+"m "+seconds%60+"s":seconds+"s";
            rows.add(new Row(entry.getKey().toString(),name,time,icon,null));
        }
        table(g,mc,"cooldowns","Cooldowns",rows,168,111,80,COOLDOWNS.enabled());
    }
    private static void potions(GuiGraphics g,Minecraft mc) {
        List<Row> rows=new ArrayList<>();
        for(var effect:mc.player.getActiveEffects().stream().sorted(java.util.Comparator.comparing(e->e.getEffect().value().isBeneficial())).toList()) {
            if(!BAD_EFFECTS.enabled() && !effect.getEffect().value().isBeneficial()) continue;
            String name=Component.translatable(effect.getDescriptionId()).getString();
            int amplifier=Byte.toUnsignedInt((byte)effect.getAmplifier());
            if(amplifier>0) name+=" "+(amplifier+1);
            int seconds=effect.getDuration()/20;
            String duration=effect.isInfiniteDuration() || effect.getDuration()>=32767?"**:**":seconds/60+":"+String.format(java.util.Locale.ROOT,"%02d",seconds%60);
            rows.add(new Row(effect.getDescriptionId(),name,duration,ItemStack.EMPTY,net.minecraft.client.gui.Gui.getMobEffectSprite(effect.getEffect())));
        }
        table(g,mc,"potions","Active potions",rows,357,100,90,POTIONS.enabled());
    }
    private static void hotkeys(GuiGraphics g,Minecraft mc) {
        List<Row> rows=new ArrayList<>();
        for(var module:Modules.all()) {
            if(!module.implemented() || !module.enabled() || module.bind()<0 || UiBindPopup.isHiddenInHud(module)) continue;
            rows.add(new Row(module.label(),HudKeyNames.name(module.bind())));
        }
        table(g,mc,"hotkeys","Hotkeys",rows,574.5f,255.5f,60,HOTKEYS.enabled());
    }
    private static void itemHotkeys(GuiGraphics g,Minecraft mc) {
        List<Row> rows=new ArrayList<>();
        collectItemHotkeys(mc,"FT",ua.mardexx.retard.player.FuntimeHelper.boundHotkeys(),rows);
        collectItemHotkeys(mc,"HW",ua.mardexx.retard.player.HolyWorldHelper.boundHotkeys(),rows);
        table(g,mc,"itemHotkeys","ItemHotkeys",rows,574.5f,140,85,ITEM_HOTKEYS.enabled());
    }
    private static void collectItemHotkeys(Minecraft mc,String scope,List<ua.mardexx.retard.player.FuntimeHelper.BoundHotkey> entries,List<Row> rows) {
        var inv=mc.player.getInventory();
        for(var entry:entries) {
            if(entry.bind()==null || (int)entry.bind().number()<0) continue;
            ItemStack matched=ItemStack.EMPTY;
            for(int i=0;i<inv.getContainerSize();i++) {
                var stack=inv.getItem(i);
                if(!stack.isEmpty() && entry.matcher().test(stack)) {matched=stack;break;}
            }
            ItemStack icon=matched.isEmpty()?entry.icon():matched;
            if(ITEM_HOTKEYS_READY.enabled() && mc.player.getCooldowns().isOnCooldown(icon)) continue;
            rows.add(new Row(scope+":"+entry.name(),entry.name(),HudKeyNames.name((int)entry.bind().number()),icon,null));
        }
    }
    private static void table(GuiGraphics g,Minecraft mc,String id,String title,List<Row> incoming,float defaultX,float defaultY,float minimum,boolean enabled) {
        String styleId=id.equals("potions")?"activePotions":id;
        boolean transparent=HudStyle.transparent(styleId);
        int bg=HudStyle.background(styleId);
        var table=tables.computeIfAbsent(id,key->new Table(minimum));
        table.rows.values().forEach(row->row.alive=false);
        if(enabled) for(var row:incoming) {
            var entry=table.rows.computeIfAbsent(row.key,key->new AnimatedRow(row));
            entry.row=row;entry.alive=true;
        }
        for(var row:table.rows.values())row.amount=row.animation.value(row.alive);
        table.rows.values().removeIf(row->!row.alive && row.animation.finished(false));
        float visibility=table.visibility.value(enabled && (!incoming.isEmpty() || mc.screen instanceof ChatScreen));
        if(visibility<=0)return;
        var font=UiFont.medium(12);
        float desiredWidth=Math.max(minimum,UiFont.medium(14).width(title)+24);
        float height=16;
        for(var entry:table.rows.values()) {
            var row=entry.row;
            desiredWidth=Math.max(desiredWidth,font.width(row.name)+font.width(row.value)+18);
            height+=11*entry.amount+.5f;
        }
        float rightCol=0;boolean iconsCol=false;
        for(var e:table.rows.values()){if(e.row.sprite!=null||!e.row.icon.isEmpty())iconsCol=true;else rightCol=Math.max(rightCol,font.width(e.row.value)+8);desiredWidth=Math.max(desiredWidth,font.width(e.row.name)+(iconsCol?font.width(e.row.value)+20:rightCol+12));}
        float splitOffset=iconsCol?13:rightCol;
        float width=table.width.value(desiredWidth);
        float x=HudLayout.x(id,defaultX,width),y=HudLayout.y(id,defaultY,height);
        try(var panel=HudLayout.panel(g,id,x,y)) {
        try(var layer=UiOpacity.push(visibility)) {
        header(g,title,x,y,width,transparent);
        float rowY=y+16;
        for(var entry:table.rows.values()) {
            var row=entry.row;
            float rowX=x-5*(1-entry.amount);
            try(var rowLayer=UiOpacity.push(entry.amount)) {
            UiShapes.window(g,rowX,rowY,width,11,3,bg,0);
            if(splitOffset>0) UiShapes.divider(g,rowX+width-splitOffset,rowY+3,5,UiShapes.DIVIDER);
            font.draw(g,row.name,rowX+2.5f,rowY+1.5f,UiShapes.WINDOW_TEXT);
            float padding=row.sprite!=null?16:row.icon.isEmpty()?4:17;
            font.draw(g,row.value,rowX+width-font.width(row.value)-padding,rowY+1.5f,UiShapes.WINDOW_TEXT);
            if(row.sprite!=null) g.blitSprite(RenderPipelines.GUI_TEXTURED,row.sprite,(int)(rowX+width-11),(int)(rowY+2),8,8,UiOpacity.color(UiShapes.WINDOW_TEXT));
            if(!row.icon.isEmpty()) {
                g.pose().pushMatrix();g.pose().translate(rowX+width-11,rowY+1.5f);g.pose().scale(.5f*entry.amount,.5f*entry.amount);
                g.renderItem(row.icon,0,0);g.pose().popMatrix();
            }
            }
            rowY+=11*entry.amount+.5f;
        }
        }
        HudLayout.bounds(id,x,y,width,height);
        }
    }
    private static void header(GuiGraphics g,String title,float x,float y,float width,boolean transparent) {
        String icon=switch(title) {
            case "Inventory" -> "A";
            case "Active potions" -> "E";
            case "Cooldowns" -> "T";
            default -> "C";
        };
        UiShapes.header(g,title,icon,x,y,width,transparent);
    }
    private static void inventory(GuiGraphics g,Minecraft mc) {
        float x=HudLayout.x("inventory",787.5f,144),y=HudLayout.y("inventory",103,65);
        try(var panel=HudLayout.panel(g,"inventory",x,y)) {
        boolean transparent=INVENTORY_CLEAR.enabled();
        header(g,"Inventory",x,y,144,transparent);
        for(int row=0;row<3;row++) {
            float rowY=y+16+row*16.5f;
            UiShapes.window(g,x,rowY,144,16,4,HudStyle.background("inventory"),0);
            for(int col=1;col<9;col++) {
                UiShapes.divider(g,x+col*16,rowY+3,9,UiShapes.DIVIDER);

            }
            for(int col=0;col<9;col++) {
                var item=mc.player.getInventory().getItem(9+row*9+col);
                int slotX=(int)(x+col*16),slotY=(int)rowY;
                g.pose().pushMatrix();
                g.pose().translate(slotX+4,slotY+4);
                g.pose().scale(.5f,.5f);
                g.renderItem(item,0,0);
                g.renderItemDecorations(mc.font,item,0,0);
                g.pose().popMatrix();
            }
        }
        HudLayout.bounds("inventory",x,y,144,65);
        }
    }
    private HudPanels() {}
}
