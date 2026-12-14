package ua.mardexx.retard.ui;

import java.util.Locale;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.util.Util;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.EntityHitResult;
import ua.mardexx.retard.Modules;

final class TargetInfo {
    private static final Modules.Entry MODULE=Modules.get("Interface");
    private static final Modules.Option ENABLED=MODULE.bool("windows.targetInfo","Target info",false);
    private static final Modules.Option ABSORPTION=MODULE.bool("window.targetInfo.showAbsorption","Golden hearts",false);
    private static final Modules.Option ARMOR=MODULE.bool("window.targetInfo.showArmor","Show target armor",false);
    private static final Modules.Option PARTICLES=MODULE.bool("window.targetInfo.showParticles","Hit particles",true);
    private static final Modules.Option FROM_MOUSE=MODULE.bool("window.targetInfo.showFromMouse","Target under crosshair",false);
    private static final Modules.Option COLORED=MODULE.choice("window.targetInfo.coloredHealth","Health color","Client","Client","Health");
    private static LivingEntity combatTarget,shown;
    private static long frame;
    private static float health,absorption,visibility;
    private static UiAnimation appearance=new UiAnimation(false,false,200);
    private static UiValue healthMotion=new UiValue(0,200),absorptionMotion=new UiValue(0,200);
    private record Particle(long born,double dx,double dy,float distance) {}
    private static final java.util.List<Particle> particles=new java.util.ArrayList<>();
    private static int lastHurt;

    static void init() {
        ClientPlayConnectionEvents.DISCONNECT.register((connection,mc)->{
            combatTarget=null;shown=null;frame=0;visibility=0;particles.clear();lastHurt=0;
            appearance=new UiAnimation(false,false,200);healthMotion=new UiValue(0,200);absorptionMotion=new UiValue(0,200);
        });
    }
    static void target(LivingEntity target) {combatTarget=target;}
    private static LivingEntity current(Minecraft mc) {
        if(combatTarget!=null && combatTarget.level()==mc.level && combatTarget.isAlive()) return combatTarget;
        if(mc.screen instanceof ChatScreen) return mc.player;
        if(FROM_MOUSE.enabled() && mc.hitResult instanceof EntityHitResult hit &&
                hit.getEntity() instanceof LivingEntity living && living.isAlive() && !living.isInvisible()) return living;
        return null;
    }
    static void render(GuiGraphics g,Minecraft mc) {
        long now=Util.getMillis();
        float elapsed=frame==0?0:Math.min(100,now-frame);
        frame=now;
        var target=ENABLED.enabled()?current(mc):null;
        if(target!=null && target!=shown) {
            shown=target;
            particles.clear();lastHurt=0;
        }
        visibility=appearance.value(target!=null);
        if(shown==null || visibility<=0) return;
        if(PARTICLES.enabled() && shown.hurtTime==9 && lastHurt!=9) {
            var random=java.util.concurrent.ThreadLocalRandom.current();
            for(int i=0;i<20;i++) {
                double angle=random.nextDouble(Math.PI*2);
                particles.add(new Particle(now,Math.sin(angle),Math.cos(angle),random.nextFloat(25,50)));
            }
        }
        lastHurt=shown.hurtTime;
        particles.removeIf(p->now-p.born>=2000);
        float resolvedHp = ua.mardexx.retard.misc.MiscModules.resolveHealth(shown);
        health=healthMotion.value(ratio(resolvedHp,shown.getMaxHealth()));
        absorption=absorptionMotion.value(Math.clamp(shown.getAbsorptionAmount()/32,0,1));
        float x=HudLayout.x("target",425,100),y=HudLayout.y("target",270,38);
        try(var panel=HudLayout.panel(g,"target",x,y)) {
        int alpha=(int)(255*visibility);
        g.pose().pushMatrix();
        UiShapes.window(g,x,y,100,38,8,tint(HudStyle.background("targetInfo"),alpha),0,visibility);
        if(PARTICLES.enabled()) for(var p:particles) {
            float progress=(now-p.born)/2000f;
            int px=(int)(x+21.5+p.dx*p.distance*progress),py=(int)(y+21+p.dy*p.distance*progress);
            g.fill(px,py,px+1,py+1,tint(UiShapes.ACCENT,(int)(alpha*(1-progress))));
        }
        if(shown instanceof AbstractClientPlayer player) {
            var skin = ua.mardexx.retard.misc.MiscHelpers.hideSkins()
                ? net.minecraft.client.resources.DefaultPlayerSkin.getDefaultTexture()
                : player.getSkin().body().texturePath();
            float hurt=Math.max(0,player.hurtTime)/20f;
            int red=0xff0000|((int)(255*(1-hurt))<<8)|(int)(255*(1-hurt));
            UiShapes.roundedImage(g,skin,x+3,y+3,32,32,5,8/64f,8/64f,8/64f,8/64f,(alpha<<24)|red);
            UiShapes.roundedImage(g,skin,x+3,y+3,32,32,5,40/64f,8/64f,8/64f,8/64f,(alpha<<24)|red);
        }
        var nameFont=UiFont.medium(18);
        String rawName=shown.getName().getString();
        String name=ua.mardexx.retard.misc.MiscHelpers.isProtectedName(rawName)?"Protected":rawName;
        g.enableScissor((int)(x+37),(int)y,(int)(x+85),(int)(y+15));
        nameFont.draw(g,name,x+37,y+4,tint(UiShapes.WINDOW_TEXT,alpha));g.disableScissor();
        var font=UiFont.medium(14);
        String hp="HP: "+String.format(Locale.ROOT,"%.1f",resolvedHp);
        if(resolvedHp>shown.getMaxHealth()*5) hp="Unknown";
        else if(ABSORPTION.enabled() && shown.getAbsorptionAmount()>0) hp+=" ("+String.format(Locale.ROOT,"%.1f",shown.getAbsorptionAmount())+")";
        font.draw(g,hp,x+37,y+15.5f,tint(UiShapes.WINDOW_TEXT,alpha));
        int color=COLORED.value().equals("Health")?healthColor(health):UiShapes.ACCENT;
        UiShapes.box(g,x+38,y+27,58,7,3.5f,tint(color,50*alpha/255),0);
        if(health>0) UiShapes.box(g,x+38,y+27,58*health,7,3.5f,tint(color,alpha),0);
        if(ABSORPTION.enabled() && absorption>0) UiShapes.box(g,x+38,y+27,58*absorption,7,3.5f,tint(0xffffff00,alpha),0);
        if(ARMOR.enabled()) {
            float itemX=x+100;
            for(var slot:new EquipmentSlot[]{EquipmentSlot.HEAD,EquipmentSlot.CHEST,EquipmentSlot.LEGS,EquipmentSlot.FEET}) {
                var item=shown.getItemBySlot(slot);
                if(item.isEmpty()) continue;
                itemX-=9.5f;
                g.pose().pushMatrix();g.pose().translate(itemX,y-10);g.pose().scale(.5f,.5f);
                g.renderItem(item,0,0);g.renderItemDecorations(mc.font,item,0,0);g.pose().popMatrix();
            }
        }
        g.pose().popMatrix();
        HudLayout.bounds("target",x,y,100,38);
        }
    }
    private static float ratio(float health,float max) {return Math.clamp(health/Math.max(.000001f,Math.max(health,max)),0,1);}
    private static int tint(int rgb,int alpha) {return ((alpha*(rgb>>>24)/255)<<24)|(rgb&0xffffff);}
    private static int healthColor(float ratio) {
        int a=-40876,b=-16721108;
        int color=0xff000000;
        for(int shift=0;shift<=16;shift+=8) color|=(int)(((a>>shift)&255)*(1-ratio)+((b>>shift)&255)*ratio)<<shift;
        return color;
    }
    private TargetInfo() {}
}
