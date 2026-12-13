package ua.mardexx.retard.ui;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.*;
import ua.mardexx.retard.player.FuntimeHelper;
import ua.mardexx.retard.player.FuntimeTraps;

/** The source trap timer uses the fixed two-pixel HUD scale, independently of Interface. */
public final class HelperWorldHud {
    public static void init() {
        HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("mardexx","helper_world"),(g,delta)->{
            var mc=Minecraft.getInstance();
            if (mc.player==null || mc.options.hideGui) return;
            float scale=2f/mc.getWindow().getGuiScale();
            g.pose().pushMatrix();g.pose().scale(scale,scale);
            var font=UiFont.medium(15);
            for(var trap:FuntimeHelper.trapDetect()?FuntimeTraps.traps():java.util.List.<FuntimeTraps.Trap>of()) {
                if (trap.remainingTicks()<0 || mc.player.distanceToSqr(trap.position())>25600) continue;
                String text=trap.name()+" "+Math.max(Math.round(trap.remainingTicks()*.5f)/10f,0)+" sec.";
                if (mc.player.distanceToSqr(trap.position())<=25) mc.gui.setOverlayMessage(Component.literal(text),false);
                var projected=mc.gameRenderer.projectPointToScreen(trap.position());
                if (projected.z<=-1 || projected.z>=1 || !Double.isFinite(projected.x) || !Double.isFinite(projected.y)) continue;
                float width=font.width(text),x=(float)((projected.x+1)*g.guiWidth()/(2*scale))-width/2,
                        y=(float)((1-projected.y)*g.guiHeight()/(2*scale));
                g.fill((int)(x-1),(int)y,(int)(x+width+11),(int)(y+10),0x64000000);
                font.draw(g,text,x+8,y,0xffffffff);
                g.pose().pushMatrix();g.pose().translate(x,y+1);g.pose().scale(.5f,.5f);g.renderItem(new ItemStack(Items.NETHERITE_SCRAP),0,0);g.pose().popMatrix();
            }
            for(var point:ua.mardexx.retard.player.FuntimeAnnouncements.waypoints()) {
                var world=point.position().add(0,.2,0);var projected=mc.gameRenderer.projectPointToScreen(world);
                if(projected.z<=-1 || projected.z>=1 || !Double.isFinite(projected.x) || !Double.isFinite(projected.y))continue;
                float x=(float)((projected.x+1)*g.guiWidth()/(2*scale)),y=(float)((1-projected.y)*g.guiHeight()/(2*scale));
                String text=point.name()+": "+(int)mc.gameRenderer.getMainCamera().position().distanceTo(point.position())+"m";
                var label=UiFont.bold(14);float width=label.width(text);
                label.draw(g,text,x-width/2+.5f,y,0xff000000);label.draw(g,text,x-width/2,y-.5f,0xffffffff);
                String icon=switch(point.name().toLowerCase(java.util.Locale.ROOT)) {
                    case "killer beacon"->"E";case "meteor shower"->"C";case "mystic altar"->"F";
                    case "mystic chest"->"D";case "volcano"->"A";default->"B";
                };
                var symbol=UiFont.waypoints(36);symbol.draw(g,icon,x-8.5f,y-17.5f,0xff000000);symbol.draw(g,icon,x-9,y-18,0xffffffff);
            }
            g.pose().popMatrix();
        });
    }
    private HelperWorldHud() {}
}
