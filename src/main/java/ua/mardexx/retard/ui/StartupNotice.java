package ua.mardexx.retard.ui;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Util;

/** One notice per client process, after loading has finished. */
public final class StartupNotice extends Screen {
    private static final String TITLE="MardexxRetard";
    private static final String AUTHOR="Zrobione przez Siekierę";
    private static final String COMMUNITY="Właściciela MotiveWare";
    private static final String VERSION="Minecraft 1.21.11";
    private static final String LINK="dc.gg/motiveware";
    private static final long DURATION_MS=5000;
    private final Screen next;
    private long shownAt=-1;

    private StartupNotice(Screen next){super(Component.literal(TITLE));this.next=next;}

    public static void register() {
        // Automated fixture launches skip the startup notice.
        if(!System.getProperty("mardexx.verification.focus","").isEmpty())return;
        ClientTickEvents.END_CLIENT_TICK.register(new java.util.function.Consumer<Minecraft>() {
            private boolean shown;
            public void accept(Minecraft mc) {
                if(shown || mc.getOverlay()!=null)return;
                if(mc.screen instanceof MardexxMainMenuScreen || mc.screen instanceof TitleScreen || mc.player!=null && mc.screen==null) {
                    shown=true;mc.setScreen(new StartupNotice(mc.screen));
                }
            }
        }::accept);
    }

    @Override public void tick() {
        if(shownAt>=0 && Util.getMillis()-shownAt>=DURATION_MS && minecraft.screen==this)minecraft.setScreen(next);
    }
    @Override public boolean shouldCloseOnEsc(){return false;}
    @Override public boolean isPauseScreen(){return false;}
    @Override protected void init(){if(next!=null)next.resize(width,height);}
    @Override public void renderBackground(GuiGraphics g,int mouseX,int mouseY,float delta){}

    @Override public void render(GuiGraphics g,int mouseX,int mouseY,float delta) {
        if(next!=null)next.render(g,-1000,-1000,delta);
        g.fill(0,0,width,height,0xd9000000);
        // Start the five seconds on the first visible frame, not behind Minecraft's loading overlay.
        if(shownAt<0 && Minecraft.getInstance().getOverlay()==null) {
            shownAt=Util.getMillis();
        }
        var titleFont=UiFont.bold(28);
        var authorFont=UiFont.medium(18);
        var detailFont=UiFont.medium(14);
        var linkFont=UiFont.medium(20);
        float widest=Math.max(titleFont.width(TITLE),linkFont.width(LINK));
        widest=Math.max(widest,Math.max(authorFont.width(AUTHOR),detailFont.width(COMMUNITY)));
        float scale=Math.min(1.5f,Math.max(.1f,width*.84f/Math.max(1,widest)));
        g.pose().pushMatrix();g.pose().translate(width/2f,height/2f);g.pose().scale(scale,scale);
        titleFont.centered(g,TITLE,0,-64,0xfff0f4ff);
        g.fill(-28,-27,28,-26,0xff659bff);
        authorFont.centered(g,AUTHOR,0,-12,0xffe1e7f2);
        detailFont.centered(g,COMMUNITY,0,11,0xffa5b1c8);
        detailFont.centered(g,VERSION,0,42,0xff8795ad);
        linkFont.centered(g,LINK,0,64,0xff86b7ff);
        g.pose().popMatrix();
    }
}
