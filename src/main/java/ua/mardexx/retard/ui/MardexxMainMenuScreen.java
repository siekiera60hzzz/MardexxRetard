package ua.mardexx.retard.ui;

import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;

/**
 * 1.16.5-faithful Mardexx main menu (DiscordManager + ck + xM):
 * parallax night backdrop, glowing N logo + outline, wave-gradient title,
 * 5 right-aligned gradient buttons, smooth 350ms open/close transitions.
 */
public final class MardexxMainMenuScreen extends Screen {
    private static final int LOGO_COLOR = 0xFF006EEF;
    private static final int BTN_DARK = 0xFF080808;
    private static final int BTN_LIGHT = 0xFF232323;
    private static final int TEXT_BASE = 0xFFDEDEDE;
    private static final int WAVE_START = 0xFF00E5FF;
    private static final int WAVE_END = 0xFF1200FF;

    private static final String PATH_BG = "icons/mainmenu/background.png";
    private static final String PATH_ICON = "icons/mainmenu/icon.png";
    private static final String PATH_OUTLINE = "icons/mainmenu/outline.png";

    private static float parallaxX;
    private static float parallaxY;
    private static long lastParallaxMs;

    private static final class MenuButton {
        final String label;
        final Runnable action;
        float x, y, w, h;
        long hoverMs = Util.getMillis();
        boolean hovered;
        float hoverVal;

        MenuButton(String label, Runnable action) {
            this.label = label;
            this.action = action;
        }
    }

    private final List<MenuButton> buttons = new ArrayList<>();
    private UiAnimation screenAnim = new UiAnimation(false, false, 350);
    private boolean closing;
    private Runnable pendingAction;

    public MardexxMainMenuScreen() {
        super(Component.literal(ua.mardexx.retard.ClientBrand.NAME));
    }

    @Override
    protected void init() {
        buttons.clear();
        closing = false;
        pendingAction = null;
        screenAnim = new UiAnimation(false, false, 350);

        Minecraft mc = Minecraft.getInstance();
        buttons.add(new MenuButton("Singleplayer", () -> mc.setScreen(new SelectWorldScreen(this))));
        buttons.add(new MenuButton("Multiplayer", () -> mc.setScreen(new JoinMultiplayerScreen(this))));
        buttons.add(new MenuButton("Accounts", () -> mc.setScreen(new MardexxAccountsScreen(this))));
        buttons.add(new MenuButton("Options", () -> mc.setScreen(new OptionsScreen(this, mc.options))));
        buttons.add(new MenuButton("Quit", mc::stop));

        layoutButtons();
    }

    private float fixedScale() {
        Minecraft mc = Minecraft.getInstance();
        return 2.0f / Math.max(1, mc.getWindow().getGuiScale());
    }

    private float fixedWidth() {
        return width / fixedScale();
    }

    private float fixedHeight() {
        return height / fixedScale();
    }

    private void layoutButtons() {
        float w = fixedWidth();
        float h = fixedHeight();
        float btnW = Math.clamp(160.0f * (w * 2.0f / 3456.0f), 130.0f, 160.0f);
        float btnH = 26.0f;
        float gap = 3.0f;
        float step = btnH + gap;
        float scaleY = h * 2.0f / 1440.0f;
        float topOffset = (step * 5.0f - gap) / 2.0f - step + step * scaleY / 2.0f;
        float btnX = w < 600.0f
            ? w / 2.0f - btnW / 2.0f
            : Math.clamp(w - btnW - (btnW - 40.0f) * (w * 2.0f / 3456.0f), w / 2.0f + 8.0f, w);
        float btnY = h / 2.0f - topOffset;

        for (int i = 0; i < buttons.size(); i++) {
            MenuButton b = buttons.get(i);
            b.x = btnX;
            b.w = btnW;
            b.h = btnH;
            b.y = i < 4 ? btnY + step * i : btnY + step * 4.0f + step * scaleY;
        }
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return false;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void renderBackground(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        // Replaced completely by Mardexx backdrop in render()
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        float scale = fixedScale();
        float w = fixedWidth();
        float h = fixedHeight();
        float mx = mouseX / scale;
        float my = mouseY / scale;
        float anim = screenAnim.value(!closing);

        if (closing && anim <= 0.001f && pendingAction != null) {
            Runnable act = pendingAction;
            pendingAction = null;
            closing = false;
            act.run();
            return;
        }

        layoutButtons();

        g.pose().pushMatrix();
        g.pose().scale(scale, scale);

        float[] par = renderBackdrop(g, w, h, mx, my);
        float px = par[0];
        float py = par[1];
        float cx = w / 2.0f;
        float cy = h / 2.0f;
        float scaleY = h * 2.0f / 1440.0f;

        g.pose().pushMatrix();
        g.pose().translate((1.0f - anim) * -(660.0f * scaleY), 0.0f);

        if (w > 600.0f) {
            Identifier outlineTex = UiShapes.linearIcon(PATH_OUTLINE);
            float ow = (1945.0f / 2.0f) * scaleY;
            float oh = (1415.0f / 2.0f) * scaleY;
            UiShapes.texturedRect(g, outlineTex,
                px * 0.05f - 330.0f * scaleY,
                py * 0.05f + 30.0f * scaleY,
                ow, oh,
                withAlpha(LOGO_COLOR, Math.round(50.0f * anim)));

            Identifier iconTex = UiShapes.linearIcon(PATH_ICON);
            float iw = 983.0f;
            float ih = 781.0f;
            UiShapes.texturedRect(g, iconTex,
                iw * 0.1f * scaleY + px * 0.4f,
                cy - iw * 0.2f * scaleY + py * 0.4f,
                iw * 0.5f * scaleY,
                ih * 0.5f * scaleY,
                withAlpha(LOGO_COLOR, Math.round(255.0f * anim)));
        }

        g.pose().popMatrix();

        float btnW = Math.clamp(160.0f * (w * 2.0f / 3456.0f), 130.0f, 160.0f);
        float colX = w < 600.0f
            ? cx - btnW / 2.0f
            : Math.clamp(w - btnW - (btnW - 40.0f) * (w * 2.0f / 3456.0f), cx + 8.0f, w);

        String copy = "Copyright © MardexxRetard " + Year.now().getValue();
        UiFont copyFont = UiFont.medium(13);
        copyFont.draw(g, copy, cx - copyFont.width(copy) / 2.0f, h - 10.0f,
            withAlpha(TEXT_BASE, Math.round(100.0f * anim)));

        UiFont titleFont = UiFont.bold(36);
        if(titleFont.width(ua.mardexx.retard.ClientBrand.NAME)>btnW+20)
            titleFont=UiFont.bold(Math.max(18,(int)(36*(btnW+20)/titleFont.width(ua.mardexx.retard.ClientBrand.NAME))));
        float titleY = cy - 75.0f - 26.0f;
        int titleAlpha = Math.round(255.0f * anim);
        UiShapes.waveText(g, titleFont, ua.mardexx.retard.ClientBrand.NAME,
            colX + btnW / 2.0f - titleFont.width(ua.mardexx.retard.ClientBrand.NAME) / 2.0f,
            titleY, WAVE_START, WAVE_END, 10, 30, titleAlpha);
        UiShapes.waveText(g, titleFont, "Client",
            colX + btnW / 2.0f - titleFont.width("Client") / 2.0f,
            titleY + 16.0f, WAVE_START, WAVE_END, 10, 30, titleAlpha);

        UiFont btnFont = UiFont.medium(26);
        for (MenuButton b : buttons) {
            boolean nowHover = !closing && mx >= b.x && mx <= b.x + b.w && my >= b.y && my <= b.y + b.h;
            long now = Util.getMillis();
            float dt = Math.min(0.1f, (now - b.hoverMs) / 1000.0f);
            b.hoverMs = now;
            b.hovered = nowHover;
            b.hoverVal = Mth.clamp(b.hoverVal + (nowHover ? 1.0f : -1.0f) * dt * 6.0f, 0.0f, 1.0f);

            float rx = Math.round(b.x * 2.0f) / 2.0f;
            float ry = Math.round(b.y * 2.0f) / 2.0f;
            UiShapes.roundedGradient(g, rx, ry, b.w, b.h, 5.0f, BTN_DARK, BTN_LIGHT, BTN_DARK, BTN_DARK, anim);

            int textCol = UiShapes.lerpColor(scaleRgb(TEXT_BASE, 0.6f), TEXT_BASE, b.hoverVal);
            btnFont.draw(g, b.label,
                rx + b.w / 2.0f - btnFont.width(b.label) / 2.0f,
                ry + b.h / 4.0f - 2.0f,
                withAlpha(textCol, Math.round(255.0f * anim)));
        }

        g.pose().popMatrix();
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (event.button() == 0 && !closing && screenAnim.value(true) >= 0.4f) {
            float scale = fixedScale();
            float mx = (float) event.x() / scale;
            float my = (float) event.y() / scale;
            for (MenuButton b : buttons) {
                if (mx >= b.x && mx <= b.x + b.w && my >= b.y && my <= b.y + b.h) {
                    pendingAction = b.action;
                    closing = true;
                    return true;
                }
            }
        }
        return super.mouseClicked(event, doubleClick);
    }

    /**
     * Shared 1.16.5 ck backdrop with mouse parallax and dim overlay, reused by AccountsScreen.
     */
    static float[] renderBackdrop(GuiGraphics g, float w, float h, float mx, float my) {
        long now = Util.getMillis();
        float dt = lastParallaxMs == 0 ? 0.016f : Math.min(0.1f, (now - lastParallaxMs) / 1000.0f);
        lastParallaxMs = now;

        float targetPx = (mx - w / 2.0f) * 0.015f;
        float targetPy = (my - h / 2.0f) * 0.015f;
        float blend = 1.0f - (float) Math.exp(-dt * 12.0f);
        parallaxX += (targetPx - parallaxX) * blend;
        parallaxY += (targetPy - parallaxY) * blend;

        UiShapes.gradient(g, 0, 0, w, h, 0xFF06080D, 0xFF06080D, 0xFF06080D, 0xFF06080D);

        g.pose().pushMatrix();
        g.pose().translate(-(parallaxX + 8.0f), -(parallaxY + 8.0f));
        g.pose().scale(1.1f, 1.1f);
        Identifier bgTex = UiShapes.linearIcon(PATH_BG);
        UiShapes.texturedRect(g, bgTex, 0.0f, 0.0f, w, h, 0xFFFFFFFF);
        UiShapes.gradient(g, 0, 0, w, h, 0xC8090910, 0xC8090910, 0xC8090910, 0xC8090910);
        g.pose().popMatrix();

        return new float[]{parallaxX, parallaxY};
    }

    static int withAlpha(int argb, int alpha) {
        return (Math.clamp(alpha, 0, 255) << 24) | (argb & 0x00FFFFFF);
    }

    static int scaleRgb(int argb, float factor) {
        int r = Math.clamp(Math.round(((argb >> 16) & 255) * factor), 0, 255);
        int g = Math.clamp(Math.round(((argb >> 8) & 255) * factor), 0, 255);
        int b = Math.clamp(Math.round((argb & 255) * factor), 0, 255);
        return (argb & 0xFF000000) | (r << 16) | (g << 8) | b;
    }
}
