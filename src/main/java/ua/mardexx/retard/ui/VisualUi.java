package ua.mardexx.retard.ui;

import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

/** Public bridge exposing Mardexx's UI fonts, shapes, blur, and theme colors to visual modules. */
public final class VisualUi {
    public enum Font {
        REGULAR, MEDIUM, BOLD, ICONS, WAYPOINTS
    }

    private VisualUi() {}

    public static float guiScale2x(Minecraft mc) {
        return Math.max(1f, (float) mc.getWindow().getGuiScale()) / 2f;
    }

    public static int theme(float offset) {
        return AuraVisuals.theme(offset);
    }

    public static int visualColor() {
        return UiShapes.VISUAL;
    }

    public static int textColor() {
        return UiShapes.TEXT;
    }

    public static int backgroundColor() {
        return UiShapes.WINDOW;
    }

    public static GpuTextureView blurView() {
        return UiBlur.view();
    }

    public static int withAlpha(int argb, int alpha) {
        return (Mth.clamp(alpha, 0, 255) << 24) | (argb & 0x00FFFFFF);
    }

    public static int withAlpha(int argb, float alpha) {
        return withAlpha(argb, Math.round(Mth.clamp(alpha, 0f, 1f) * 255f));
    }

    public static int mulAlpha(int argb, float factor) {
        int a = (argb >>> 24) & 0xFF;
        return withAlpha(argb, Math.round(a * Mth.clamp(factor, 0f, 1f)));
    }

    public static int lerpColor(int a, int b, float t) {
        t = Mth.clamp(t, 0f, 1f);
        int aa = (a >>> 24) & 0xFF, ar = (a >> 16) & 0xFF, ag = (a >> 8) & 0xFF, ab = a & 0xFF;
        int ba = (b >>> 24) & 0xFF, br = (b >> 16) & 0xFF, bg = (b >> 8) & 0xFF, bb = b & 0xFF;
        int ca = Math.round(aa + (ba - aa) * t);
        int cr = Math.round(ar + (br - ar) * t);
        int cg = Math.round(ag + (bg - ag) * t);
        int cb = Math.round(ab + (bb - ab) * t);
        return (ca << 24) | (cr << 16) | (cg << 8) | cb;
    }

    public static int healthColor(float ratio) {
        float t = Mth.clamp(ratio, 0f, 1f);
        if (t >= 0.5f) {
            return lerpColor(0xFFFFFF00, 0xFF00FF40, (t - 0.5f) * 2f);
        }
        return lerpColor(0xFFFF2020, 0xFFFFFF00, t * 2f);
    }

    private static UiFont font(Font kind, int size) {
        return switch (kind) {
            case REGULAR -> UiFont.regular(size);
            case MEDIUM -> UiFont.medium(size);
            case BOLD -> UiFont.bold(size);
            case ICONS -> UiFont.icons(size);
            case WAYPOINTS -> UiFont.waypoints(size);
        };
    }

    public static float textWidth(Font kind, int size, String text) {
        return font(kind, size).width(text);
    }

    public static float textWidth(Font kind, int size, Component text) {
        return font(kind, size).width(text);
    }

    public static void drawText(GuiGraphics g, Font kind, int size, String text, float x, float y, int color) {
        font(kind, size).draw(g, text, x, y, color);
    }

    public static void drawText(GuiGraphics g, Font kind, int size, Component text, float x, float y, int color) {
        font(kind, size).draw(g, text, x, y, color);
    }

    public static void drawCenteredText(GuiGraphics g, Font kind, int size, String text, float cx, float y, int color) {
        font(kind, size).centered(g, text, cx, y, color);
    }

    public static void gradient(GuiGraphics g, float x, float y, float w, float h, int tl, int tr, int bl, int br) {
        UiShapes.gradient(g, x, y, w, h, tl, tr, bl, br);
    }

    public static void window(GuiGraphics g, float x, float y, float w, float h, float r, int bg, int outline) {
        UiShapes.window(g, x, y, w, h, r, bg, outline);
    }

    public static void box(GuiGraphics g, float x, float y, float w, float h, float r, int bg, int outline) {
        UiShapes.box(g, x, y, w, h, r, bg, outline);
    }

    public static void roundedImage(GuiGraphics g, Identifier tex, float x, float y, float w, float h, float r, float u, float v, float uw, float vh, int color) {
        UiShapes.roundedImage(g, tex, x, y, w, h, r, u, v, uw, vh, color);
    }

    public static void fillRect(GuiGraphics g, float x, float y, float w, float h, int color) {
        if (w <= 0f || h <= 0f || ((color >>> 24) & 0xFF) == 0) {
            return;
        }
        g.pose().pushMatrix();
        g.pose().translate(x, y);
        g.pose().scale(w, h);
        g.fill(0, 0, 1, 1, color);
        g.pose().popMatrix();
    }

    public static void outlineRect(GuiGraphics g, float x, float y, float w, float h, float stroke, int color) {
        fillRect(g, x, y, w, stroke, color);
        fillRect(g, x, y + h - stroke, w, stroke, color);
        fillRect(g, x, y + stroke, stroke, Math.max(0f, h - stroke * 2f), color);
        fillRect(g, x + w - stroke, y + stroke, stroke, Math.max(0f, h - stroke * 2f), color);
    }

    public static void blit(GuiGraphics g, Identifier tex, float x, float y, float w, float h, int u, int v, int regW, int regH, int texW, int texH, int color) {
        g.pose().pushMatrix();
        g.pose().translate(x, y);
        g.pose().scale(w / Math.max(1, regW), h / Math.max(1, regH));
        g.blit(RenderPipelines.GUI_TEXTURED, tex, 0, 0, (float) u, (float) v, regW, regH, regW, regH, texW, texH, color);
        g.pose().popMatrix();
    }

    public static Identifier mardexx(String path) {
        return Identifier.fromNamespaceAndPath("mardexx", path);
    }

    public static void tickBindHold(Minecraft mc) {
        UiBindPopup.tickHold(mc);
    }
}
