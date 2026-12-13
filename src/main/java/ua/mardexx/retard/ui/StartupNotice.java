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
    private static final String[] LINES={TITLE,AUTHOR,COMMUNITY,VERSION,LINK};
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
        // Start the five seconds on the first visible frame, not behind Minecraft's loading overlay.
        if(shownAt<0 && Minecraft.getInstance().getOverlay()==null) {
            shownAt=Util.getMillis();
        }
        long elapsed=shownAt<0?0:Util.getMillis()-shownAt;
        float visibility=smooth(Math.min(elapsed/350f,(DURATION_MS-elapsed)/350f));
        g.fill(0,0,width,height,Math.round(217*visibility)<<24);
        var noticeFont=UiFont.bold(36);
        float widest=0;
        for(String line:LINES)widest=Math.max(widest,noticeFont.width(line));
        // Match the old block's width, then reduce it by the requested 20 percent.
        int originalWidth=0;
        for(String line:LINES)originalWidth=Math.max(originalWidth,font.width(line));
        float originalScale=Math.min(3f,Math.max(.1f,width*.84f/Math.max(1,originalWidth)));
        float scale=originalWidth*originalScale*.8f/Math.max(1,widest);
        g.pose().pushMatrix();
        g.pose().translate(width/2f,height/2f+8*(1-visibility));
        g.pose().scale(scale,scale);
        float spacing=44,top=-(LINES.length-1)*spacing/2-18;
        try(var opacity=UiOpacity.push(visibility)) {
            for(int i=0;i<LINES.length;i++)
                noticeFont.centered(g,LINES[i],0,top+i*spacing,0xffffffff);
        }
        g.pose().popMatrix();
    }
    private static float smooth(float value) {
        float t=Math.clamp(value,0,1);
        return t*t*(3-2*t);
    }
}
