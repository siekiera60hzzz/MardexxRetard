package ua.mardexx.retard.ui;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Util;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import ua.mardexx.retard.Modules;

public final class NotificationHud {
    private static final Modules.Entry MODULE=Modules.get("Interface");
    private static final Modules.Option ENABLED=MODULE.bool("windows.notifications","Notifications",false);
    private static final Modules.Option TOGGLES=MODULE.bool("window.notification.moduleToggles","Module/setting status",true);
    private static final Modules.Option SHIELD_BREAK=MODULE.bool("window.notification.shieldBreak","Shield break",true);
    private static final Modules.Option ASK_FOR_SPEC=MODULE.bool("window.notification.askForSpec","Spectate requests",true);
    private static final Modules.Option WARP=MODULE.bool("window.notification.warp","Warp teleport",true);
    private static final Modules.Option LOW_DURABILITY=MODULE.bool("window.notification.lowItemDurability","Low durability",true);
    private static final Modules.Option REMOVED_POTION=MODULE.bool("window.notification.removedPotion","Potion expiration",true);
    private static final Modules.Option TRANSPARENT=MODULE.bool("window.notification.transparent","Transparent notifications",true);
    private static final List<Notice> notices=new ArrayList<>();
    private static final Map<String,Long> durabilityCooldowns=new HashMap<>();
    private static final Set<Holder<MobEffect>> activeBeneficial=new HashSet<>();
    private static final String[] WARP_KEYWORDS={"варп","/warp","warp"};
    private static final String[] SPEC_KEYWORDS={"спек","spec"};
    private static String lastChatMsg="";
    private static long lastChatMs;
    private static boolean ready;
    private static final class Notice {
        final Component text;
        final String icon;
        final long born=Util.getMillis(),duration;
        final int color;
        Notice(Component text,String icon,int color,long duration) {
            this.text=text.copy();this.icon=icon;this.color=color;this.duration=duration;
        }
        float visibility(long now) {
            float enter=Math.clamp((now-born)/300f,0,1);
            float leave=Math.clamp((born+duration-50-now)/300f,0,1);
            float progress=Math.min(enter,leave);
            return 1-(1-progress)*(1-progress);
        }
    }
    static void init() {
        ready=true;
        ClientPlayConnectionEvents.DISCONNECT.register((connection,mc)->{
            notices.clear();durabilityCooldowns.clear();activeBeneficial.clear();lastChatMsg="";lastChatMs=0L;
        });
        ClientTickEvents.END_CLIENT_TICK.register(NotificationHud::tickAlerts);
        ClientReceiveMessageEvents.GAME.register((message,overlay)->{if(!overlay)onChatMessage(message.getString());});
        ClientReceiveMessageEvents.CHAT.register((message,signedMessage,sender,params,receptionTimestamp)->onChatMessage(message.getString()));
    }
    public static void toggled(String label,boolean enabled) {
        ua.mardexx.retard.misc.MiscModules.onModuleToggle(enabled);
        if(!ready || !TOGGLES.enabled()) return;
        show(Component.literal(label),enabled?"J":"K",enabled?0xff00ff66:0xffff1f00,2500);
    }
    public static void onShieldBreak(Minecraft mc,Entity target) {
        if(!ready || !SHIELD_BREAK.enabled() || mc.player==null || target==null || target==mc.player) return;
        if(mc.player.distanceToSqr(target)<=256.0) {
            show(Component.literal("Shield broken: "+target.getName().getString()),"K",0xffff6644,2500);
        }
    }
    public static void onChatMessage(String raw) {
        if(!ready || raw==null || raw.isBlank() || !MODULE.enabled() || !ENABLED.enabled()) return;
        long now=Util.getMillis();
        String stripped=raw.replaceAll("§[0-9A-Za-z]","").trim();
        if(stripped.equals(lastChatMsg) && now-lastChatMs<250L) return;
        lastChatMsg=stripped;lastChatMs=now;
        String lower=stripped.toLowerCase(Locale.ROOT);
        if(ASK_FOR_SPEC.enabled()) {
            for(String key:SPEC_KEYWORDS) {
                if(containsWord(lower,key)) {
                    show(Component.literal("Spectate request: "+truncate(stripped,36)),"I",0xff55ccff,3500);
                    break;
                }
            }
        }
        if(WARP.enabled()) {
            for(String key:WARP_KEYWORDS) {
                if(containsWord(lower,key)) {
                    show(Component.literal("Warp: "+truncate(stripped,36)),"I",0xff66ff88,3000);
                    break;
                }
            }
        }
    }
    private static boolean containsWord(String text,String token) {
        int idx=text.indexOf(token);
        while(idx>=0) {
            boolean startOk=idx==0 || !Character.isLetterOrDigit(text.charAt(idx-1));
            int end=idx+token.length();
            boolean endOk=end>=text.length() || !Character.isLetterOrDigit(text.charAt(end));
            if(startOk && endOk) return true;
            idx=text.indexOf(token,idx+1);
        }
        return false;
    }
    private static String truncate(String s,int max) {
        return s.length()<=max?s:s.substring(0,max-3)+"...";
    }
    private static void tickAlerts(Minecraft mc) {
        if(!ready || !MODULE.enabled() || !ENABLED.enabled() || mc.level==null || mc.player==null || !mc.player.isAlive()) {
            activeBeneficial.clear();
            return;
        }
        long now=Util.getMillis();
        durabilityCooldowns.entrySet().removeIf(entry->now-entry.getValue()>7000L);
        if(LOW_DURABILITY.enabled()) {
            checkDurability("held",mc.player.getMainHandItem(),now);
            checkDurability("helmet",mc.player.getItemBySlot(EquipmentSlot.HEAD),now);
            checkDurability("chestplate",mc.player.getItemBySlot(EquipmentSlot.CHEST),now);
            checkDurability("leggings",mc.player.getItemBySlot(EquipmentSlot.LEGS),now);
            checkDurability("boots",mc.player.getItemBySlot(EquipmentSlot.FEET),now);
        }
        if(REMOVED_POTION.enabled()) {
            Set<Holder<MobEffect>> current=new HashSet<>();
            for(var inst:mc.player.getActiveEffects()) {
                if(inst.getEffect().value().isBeneficial()) current.add(inst.getEffect());
            }
            for(var prev:activeBeneficial) {
                if(!current.contains(prev)) {
                    show(Component.literal("Effect expired: "+prev.value().getDisplayName().getString()),"E",0xffffaa44,3000);
                }
            }
            activeBeneficial.clear();
            activeBeneficial.addAll(current);
        } else {
            activeBeneficial.clear();
        }
    }
    private static void checkDurability(String slotKey,ItemStack stack,long now) {
        if(stack.isEmpty() || !stack.isDamageableItem()) return;
        int remaining=stack.getMaxDamage()-stack.getDamageValue();
        if(remaining>0 && remaining<=7) {
            Long prev=durabilityCooldowns.get(slotKey);
            if(prev==null || now-prev>7000L) {
                durabilityCooldowns.put(slotKey,now);
                show(Component.literal("Almost broken: "+stack.getHoverName().getString()+" ("+remaining+")"),"H",0xffff4444,3000);
            }
        }
    }
    public static void show(Component text,String icon,int color,long duration) {
        if(!ready || !MODULE.enabled() || !ENABLED.enabled() || Minecraft.getInstance().player==null) return;
        notices.addFirst(new Notice(text,icon,color,Math.max(600,duration)));
        if(notices.size()>11) notices.removeLast();
    }
    static void render(GuiGraphics g,Minecraft mc) {
        long now=Util.getMillis();
        notices.removeIf(notice->now-notice.born>=notice.duration);
        if(!ENABLED.enabled()) {notices.clear();return;}
        var font=UiFont.medium(12);
        float scale=MardexxHud.renderScale();
        float screenWidth=g.guiWidth()/scale;
        float height=notices.size()*13.5f;
        boolean preview=notices.isEmpty() && mc.screen instanceof ChatScreen;
        if(preview)height=13;
        if(height==0)return;
        float y=g.guiHeight()/scale/2+26,top=y,maxWidth=13;
        try(var panel=HudLayout.panel(g,"notification",screenWidth/2,y)) {
        if(preview) {
            String[] icons={"G","S","J","K","I","H","M","L"};
            String icon=icons[(int)(now/500%icons.length)];
            var text=Component.literal("Click this notification to customize it");
            maxWidth=font.width(text)+24;
            draw(g,text,icon,UiShapes.ACCENT,(screenWidth-maxWidth)/2,top,maxWidth,1);
        } else for(var notice:notices) {
            float width=font.width(notice.text)+24;
            float amount=notice.visibility(now);
            draw(g,notice.text,notice.icon,notice.color,(screenWidth-width)/2,top,width,amount);
            top+=13.5f*Math.min(amount*1.5f,1);
            maxWidth=Math.max(maxWidth,width);
        }
        HudLayout.bounds("notification",(screenWidth-maxWidth)/2,y,maxWidth,Math.max(13,top-y));
        }
    }
    private static void draw(GuiGraphics g,Component text,String icon,int color,float x,float y,float width,float visibility) {
        int background=HudStyle.background("notification");
        UiShapes.window(g,x,y,width,13,3,UiAnimation.alpha(background,visibility),0,visibility);
        UiShapes.divider(g,x+16,y+3,7,UiAnimation.alpha(UiShapes.DIVIDER,visibility));

        UiFont.icons(15).draw(g,icon,x+3.5f,y+2.5f,UiAnimation.alpha(color,visibility));
        UiFont.medium(12).draw(g,text,x+18,y+2.5f,UiAnimation.alpha(UiShapes.WINDOW_TEXT,visibility));
    }
    private NotificationHud() {}
}
