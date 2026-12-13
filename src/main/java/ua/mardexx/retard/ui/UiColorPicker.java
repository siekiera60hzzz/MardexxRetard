package ua.mardexx.retard.ui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.input.KeyEvent;
import org.lwjgl.glfw.GLFW;
import ua.mardexx.retard.Modules;

import java.awt.Color;

/**
 * ClickGUI color option swatch and floating 1.16.5-style (93x90) HSB + Alpha + Copy/Paste/Pipette popup.
 */
final class UiColorPicker {
    private static final float POPUP_W = 93.0f;
    private static final float POPUP_H = 90.0f;

    private Modules.Option open;
    private Modules.Option renderedOpen;
    private Modules.Option justClosed;
    private Modules.Option dragging;
    private int channel = -1;
    private float px;
    private float py;
    private float hue;
    private boolean picking;
    private long pickRequest;
    private final UiSine popupFade = new UiSine(200);
    private final UiAnimation copyHover = new UiAnimation(false, false, 150);
    private final UiAnimation pasteHover = new UiAnimation(false, false, 150);
    private final UiAnimation pickHover = new UiAnimation(false, false, 150);
    private final UiAnimation pickState = new UiAnimation(false, false, 150);
    private final java.util.Map<Modules.Option, UiAnimation> swatchHovers = new java.util.HashMap<>();

    boolean expanded(Modules.Option option) {
        return false;
    }

    void render(GuiGraphics g, Modules.Option option, float left, float top, float alpha) {
        UiFont.regular(14).tight(g, option.label(), left + 4.0f, top + 3.0f, UiAnimation.alpha(UiShapes.TEXT, alpha));
        float active = swatchHovers.computeIfAbsent(option, o -> new UiAnimation(false, false, 150)).value(open == option);
        int outline = UiAnimation.alpha(UiAnimation.blend(UiShapes.OUTLINE, UiShapes.ACCENT, active * 0.7f), alpha);
        int swatchColor = UiAnimation.alpha(option.argb(), alpha);
        int bgCheck = UiAnimation.alpha(0xFF282834, alpha);
        UiShapes.box(g, left + 89.0f, top + 3.5f, 8.0f, 8.0f, 4.0f, bgCheck, outline);
        UiShapes.box(g, left + 89.0f, top + 3.5f, 8.0f, 8.0f, 4.0f, swatchColor, outline);
    }

    void renderPopup(GuiGraphics g, float screenW, float screenH, float mx, float my) {
        if (open != null) {
            renderedOpen = open;
        }
        float fade = popupFade.value(open != null);
        if (renderedOpen == null || fade <= 0.001f) {
            if (open == null) {
                renderedOpen = null;
            }
            return;
        }
        try (var opacity = UiOpacity.push(fade)) {
            float x = Math.clamp(px, 0.0f, Math.max(0.0f, screenW - POPUP_W));
            float y = Math.clamp(py, 0.0f, Math.max(0.0f, screenH - POPUP_H));
            px = x;
            py = y;

            int color = renderedOpen.argb();
            float[] hsv = Color.RGBtoHSB((color >>> 16) & 255, (color >>> 8) & 255, color & 255, null);

            UiShapes.window(g, x, y, POPUP_W, POPUP_H, 4.0f, UiShapes.PANEL, UiShapes.OUTLINE);
            UiShapes.colorSquare(g, x + 3.5f, y + 3.5f, hue);

            float cx = Math.clamp(x + hsv[1] * 70.0f, x + 5.0f, x + 67.0f);
            float cy = Math.clamp(y + (1.0f - hsv[2]) * 70.0f, y + 5.0f, y + 67.0f);
            UiShapes.box(g, cx - 1.0f, cy - 1.0f, 6.0f, 6.0f, 3.0f, 0x64000000, 0);
            UiShapes.box(g, cx, cy, 4.0f, 4.0f, 2.0f, color | 0xFF000000, 0xFFFFFFFF);

            for (int i = 0; i < 50; i++) {
                int top = Color.HSBtoRGB(i / 50.0f, 1.0f, 1.0f);
                int bottom = Color.HSBtoRGB((i + 1) / 50.0f, 1.0f, 1.0f);
                UiShapes.gradient(g, x + 75.0f, y + 4.0f + i * 68.0f / 50.0f, 4.0f, 68.0f / 50.0f, top, top, bottom, bottom);
            }
            UiShapes.box(g, x + 74.0f, y + 4.0f + Math.min(67.0f, hue * 68.0f), 6.0f, 1.0f, 0.5f, 0xFFDEDEDE, 0);

            UiShapes.gradient(g, x + 81.0f, y + 4.0f, 4.0f, 68.0f, 0xFFFFFFFF, 0xFFFFFFFF, 0x00FFFFFF, 0x00FFFFFF);
            UiShapes.box(g, x + 80.0f, y + 4.0f + Math.min(67.0f, (1.0f - ((color >>> 24) & 255) / 255.0f) * 68.0f), 6.0f, 1.0f, 0.5f, 0xFFDEDEDE, 0);

            boolean allowHover = open != null;
            button(g, "Copy", x + 3.0f, y + 77.0f, 38.0f, copyHover.value(allowHover && hit(mx, my, x + 3.0f, y + 77.0f, 38.0f, 10.0f)));
            button(g, "Paste", x + 43.0f, y + 77.0f, 36.0f, pasteHover.value(allowHover && hit(mx, my, x + 43.0f, y + 77.0f, 36.0f, 10.0f)));
            float pState = pickState.value(picking);
            float pHv = pickHover.value(allowHover && hit(mx, my, x + POPUP_W - 12.0f, y + 77.0f, 10.0f, 10.0f));
            int pBg = UiAnimation.blend(UiAnimation.blend(UiShapes.INACTIVE, UiShapes.ACTIVE, pState), UiShapes.ACCENT, pHv * 0.25f);
            int pBorder = UiAnimation.blend(UiShapes.OUTLINE, UiShapes.ACCENT, Math.max(pState, pHv) * 0.55f);
            UiShapes.box(g, x + POPUP_W - 12.0f, y + 77.0f, 10.0f, 10.0f, 3.0f, pBg, pBorder);
            UiFont icon = UiFont.icons(12);
            icon.draw(g, "R", x + POPUP_W - 7.0f - icon.width("R") / 2.0f - 1.5f, y + 79.0f, UiShapes.TEXT);
        }
    }

    private static void button(GuiGraphics g, String text, float bx, float by, float width, float hover) {
        int bg = UiAnimation.blend(UiShapes.ACTIVE, UiShapes.ACCENT, hover * 0.3f);
        int border = UiAnimation.blend(UiShapes.OUTLINE, UiShapes.ACCENT, hover * 0.55f);
        UiShapes.box(g, bx, by, width, 10.0f, 3.0f, bg, border);
        UiFont.medium(12).centered(g, text, bx + width / 2.0f, by + 1.0f, UiShapes.TEXT);
    }

    void click(Modules.Option option, float left, float top, float mx, float my) {
        if (justClosed == option || open == option) {
            justClosed = null;
            open = null;
            picking = false;
            dragging = null;
            return;
        }
        justClosed = null;
        open = option;
        picking = false;
        dragging = null;
        channel = -1;
        int argb = option.argb();
        hue = Color.RGBtoHSB((argb >>> 16) & 255, (argb >>> 8) & 255, argb & 255, null)[0];
        px = left + 104.0f;
        py = top;
    }

    boolean clickPopup(float mx, float my, int button, float screenW, float screenH) {
        justClosed = null;
        if (picking) {
            picking = false;
            pick(mx, my, screenW, screenH);
            return true;
        }
        if (open == null) {
            return false;
        }
        float x = Math.clamp(px, 0.0f, Math.max(0.0f, screenW - POPUP_W));
        float y = Math.clamp(py, 0.0f, Math.max(0.0f, screenH - POPUP_H));
        px = x;
        py = y;
        if (!hit(mx, my, x, y, POPUP_W, POPUP_H)) {
            justClosed = open;
            open = null;
            dragging = null;
            return false;
        }
        if (button != 0) {
            return true;
        }
        channel = -1;
        if (hit(mx, my, x + 3.0f, y + 3.0f, 70.0f, 70.0f)) {
            channel = 0;
        } else if (hit(mx, my, x + 75.0f, y + 4.0f, 4.0f, 68.0f)) {
            channel = 1;
        } else if (hit(mx, my, x + 81.0f, y + 4.0f, 4.0f, 68.0f)) {
            channel = 2;
        } else if (hit(mx, my, x + 3.0f, y + 77.0f, 38.0f, 10.0f)) {
            copy();
            return true;
        } else if (hit(mx, my, x + 43.0f, y + 77.0f, 36.0f, 10.0f)) {
            paste();
            return true;
        } else if (hit(mx, my, x + POPUP_W - 12.0f, y + 77.0f, 10.0f, 10.0f)) {
            picking = true;
            return true;
        }
        if (channel >= 0) {
            dragging = open;
            drag(mx, my);
        }
        return true;
    }

    boolean drag(float mx, float my) {
        if (open == null || dragging == null || channel < 0) {
            return false;
        }
        int color = dragging.argb();
        int opacity = color >>> 24;
        float[] hsv = Color.RGBtoHSB((color >>> 16) & 255, (color >>> 8) & 255, color & 255, null);
        if (channel == 0) {
            hsv[1] = Math.clamp((mx - px - 3.0f) / 70.0f, 0.0f, 1.0f);
            hsv[2] = 1.0f - Math.clamp((my - py - 3.0f) / 70.0f, 0.0f, 1.0f);
        } else if (channel == 1) {
            hue = Math.clamp((my - py - 4.0f) / 68.0f, 0.0f, 1.0f);
        } else {
            opacity = (int) ((1.0f - Math.clamp((my - py - 4.0f) / 68.0f, 0.0f, 1.0f)) * 255.0f);
        }
        dragging.setColor((opacity << 24) | (Color.HSBtoRGB(hue, hsv[1], hsv[2]) & 0xFFFFFF));
        return true;
    }

    void release() {
        dragging = null;
        channel = -1;
    }

    void close() {
        open = null;
        dragging = null;
        picking = false;
        channel = -1;
        pickRequest++;
    }

    boolean key(KeyEvent event) {
        if (open == null) {
            return false;
        }
        if (picking) {
            picking = false;
            pickRequest++;
            return true;
        }
        if (event.key() == GLFW.GLFW_KEY_ESCAPE) {
            open = null;
            dragging = null;
            return true;
        }
        return false;
    }

    private void copy() {
        if (open == null) {
            return;
        }
        long rgba = Integer.toUnsignedLong(Integer.rotateLeft(open.argb(), 8));
        Minecraft.getInstance().keyboardHandler.setClipboard(String.format("#%08X", rgba));
    }

    private void paste() {
        if (open == null) {
            return;
        }
        String clip = Minecraft.getInstance().keyboardHandler.getClipboard();
        if (clip == null) {
            return;
        }
        String value = clip.trim().replace("#", "");
        if (!value.matches("(?i)[0-9a-f]{6}([0-9a-f]{2})?")) {
            return;
        }
        long parsed = Long.parseLong(value, 16);
        int next = value.length() == 8 ? Integer.rotateRight((int) parsed, 8) : ((open.argb() & 0xFF000000) | (int) parsed);
        open.setColor(next);
        hue = Color.RGBtoHSB((next >>> 16) & 255, (next >>> 8) & 255, next & 255, null)[0];
    }

    private void pick(float mx, float my, float screenW, float screenH) {
        Modules.Option target = open;
        if (target == null) {
            return;
        }
        int previous = target.argb();
        long req = ++pickRequest;
        Minecraft mc = Minecraft.getInstance();
        var screen = mc.screen;
        try {
            Screenshot.takeScreenshot(mc.getMainRenderTarget(), image -> {
                try (image) {
                    int ix = Math.clamp((int) (mx / Math.max(1.0f, screenW) * image.getWidth()), 0, image.getWidth() - 1);
                    int iy = Math.clamp((int) (my / Math.max(1.0f, screenH) * image.getHeight()), 0, image.getHeight() - 1);
                    int col = (previous & 0xFF000000) | (image.getPixel(ix, iy) & 0xFFFFFF);
                    mc.execute(() -> {
                        if (mc.screen == screen && req == pickRequest && open == target) {
                            target.setColor(col);
                            hue = Color.RGBtoHSB((col >>> 16) & 255, (col >>> 8) & 255, col & 255, null)[0];
                        }
                    });
                }
            });
        } catch (RuntimeException ignored) {
        }
    }

    private static boolean hit(float mx, float my, float x, float y, float w, float h) {
        return mx >= x && mx < x + w && my >= y && my < y + h;
    }
}
