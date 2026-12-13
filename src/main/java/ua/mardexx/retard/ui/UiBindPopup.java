package ua.mardexx.retard.ui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.input.KeyEvent;
import org.lwjgl.glfw.GLFW;
import ua.mardexx.retard.Modules;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 1.16.5-style ClickGUI module bind popup (70x30 xO) and fullscreen key capture overlay (kD).
 */
public final class UiBindPopup {
    private static final float POPUP_W = 70.0f;
    private static final float POPUP_H = 30.0f;

    private static final Set<String> HOLD_MODULES = ConcurrentHashMap.newKeySet();
    private static final Set<String> HOLD_OPTIONS = ConcurrentHashMap.newKeySet();
    private static final Set<String> HIDDEN_HUD_MODULES = ConcurrentHashMap.newKeySet();
    private static final Map<String, Boolean> PREV_HELD_DOWN = new HashMap<>();

    private Modules.Entry bindModule;
    private Modules.Option bindOption;
    private Modules.Entry renderedBindModule;
    private Modules.Option renderedBindOption;
    private Modules.Entry waitingModule;
    private Modules.Option waitingOption;
    private float px;
    private float py;
    private final UiSine popupFade = new UiSine(200);
    private final UiSine captureFade = new UiSine(200);
    private final UiAnimation holdToggle = new UiAnimation(false, false, 150);
    private final UiAnimation keyBoundAnim = new UiAnimation(false, false, 150);
    private final UiAnimation eyeHiddenAnim = new UiAnimation(false, false, 150);

    static boolean isHiddenInHud(Modules.Entry entry) {
        if (entry == null) {
            return false;
        }
        if (HIDDEN_HUD_MODULES.contains(entry.name())) {
            return true;
        }
        boolean flag = UiState.flag("hide." + entry.name());
        if (flag) {
            HIDDEN_HUD_MODULES.add(entry.name());
        }
        return flag;
    }

    private static void setHiddenInHud(Modules.Entry entry, boolean hidden) {
        if (hidden) {
            HIDDEN_HUD_MODULES.add(entry.name());
        } else {
            HIDDEN_HUD_MODULES.remove(entry.name());
        }
        UiState.flag("hide." + entry.name(), hidden);
    }

    void openModule(Modules.Entry entry, float left, float top) {
        if (bindModule == entry && bindOption == null) {
            bindModule = null;
            return;
        }
        bindModule = entry;
        bindOption = null;
        waitingModule = null;
        waitingOption = null;
        px = left + 104.0f;
        py = top;
    }

    void openOption(Modules.Option option, float left, float top) {
        if (bindOption == option) {
            bindOption = null;
            return;
        }
        bindModule = null;
        bindOption = option;
        waitingModule = null;
        waitingOption = null;
        px = left + 104.0f;
        py = top;
    }

    void openKeyOption(Modules.Option option) {
        bindModule = null;
        bindOption = null;
        waitingModule = null;
        waitingOption = option;
    }

    boolean isCapturingKey(Modules.Option option) {
        return waitingOption == option && option != null && option.isKey();
    }

    boolean isCapturing() {
        return waitingModule != null || waitingOption != null;
    }

    void render(GuiGraphics g, float screenW, float screenH) {
        boolean showPopup = (bindModule != null || bindOption != null) && !isCapturing();
        if (showPopup) {
            renderedBindModule = bindModule;
            renderedBindOption = bindOption;
        }
        float pFade = popupFade.value(showPopup);
        if ((renderedBindModule != null || renderedBindOption != null) && pFade > 0.001f) {
            try (var opacity = UiOpacity.push(pFade)) {
                float x = Math.clamp(px, 0.0f, Math.max(0.0f, screenW - POPUP_W));
                float y = Math.clamp(py, 0.0f, Math.max(0.0f, screenH - POPUP_H));
                px = x;
                py = y;

                UiShapes.window(g, x, y, POPUP_W, POPUP_H, 4.0f, UiShapes.PANEL, UiShapes.OUTLINE);

                // Row 1 (y + 4): "Keybind", hide-in-hud eye toggle (xP, modules), clear bind (xU), key button (kA)
                UiFont.regular(13).tight(g, "Keybind", x + 4.0f, y + 5.0f, UiShapes.TEXT);

                if (renderedBindModule != null) {
                    boolean hiddenHud = isHiddenInHud(renderedBindModule);
                    float hideAmt = eyeHiddenAnim.value(hiddenHud);
                    int eyeColor = UiAnimation.blend(UiShapes.TEXT, UiShapes.MUTED, hideAmt);
                    UiFont.icons(14).centered(g, "Z", x + 28.0f, y + 5.0f, eyeColor);
                    if (hideAmt > 0.01f) {
                        g.pose().pushMatrix();
                        g.pose().translate(x + 28.0f, y + 9.0f);
                        g.pose().rotate((float) Math.toRadians(45.0));
                        UiShapes.box(g, -4.0f * hideAmt, -0.45f, 8.0f * hideAmt, 0.9f, 0.3f, UiAnimation.alpha(eyeColor, hideAmt), 0);
                        g.pose().popMatrix();
                    }
                }

                UiFont.icons(14).centered(g, "Y", x + 38.0f, y + 5.0f, UiShapes.TEXT);

                int code = renderedBindOption != null ? renderedBindOption.bind() : renderedBindModule.bind();
                boolean waiting = renderedBindOption != null ? waitingOption == renderedBindOption : waitingModule == renderedBindModule;
                String keyName = waiting ? "..." : (code >= 0 ? HudKeyNames.name(code) : "None");
                if (keyName.length() > 6) {
                    keyName = keyName.substring(0, 6);
                }
                float keyFill = keyBoundAnim.value(code >= 0 || waiting);
                UiShapes.box(g, x + 44.0f, y + 4.0f, 22.0f, 10.0f, 2.0f,
                    UiAnimation.blend(UiShapes.INACTIVE_FIELD, UiShapes.ACTIVE, keyFill), UiShapes.OUTLINE);
                UiFont keyFont = UiFont.medium(11);
                keyFont.draw(g, keyName, x + 55.0f - keyFont.width(keyName) / 2.0f - 1.0f, y + 5.0f, UiShapes.TEXT);

                // Row 2 (y + 16): two 30x10 segmented mode pills ("Toggle" | "Hold") matching 1.16.5 kH
                boolean hold = renderedBindOption != null ? isHold(renderedBindOption) : isHold(renderedBindModule);
                float holdAmt = holdToggle.value(hold);
                UiShapes.box(g, x + 4.0f, y + 16.0f, 30.0f, 10.0f, 2.0f,
                    UiAnimation.blend(UiShapes.ACTIVE, UiShapes.INACTIVE_FIELD, holdAmt), UiShapes.OUTLINE);
                UiFont.medium(11).centered(g, "Toggle", x + 19.0f, y + 17.0f, UiAnimation.blend(UiShapes.TEXT, UiShapes.MUTED, holdAmt));

                UiShapes.box(g, x + 36.0f, y + 16.0f, 30.0f, 10.0f, 2.0f,
                    UiAnimation.blend(UiShapes.INACTIVE_FIELD, UiShapes.ACTIVE, holdAmt), UiShapes.OUTLINE);
                UiFont.medium(11).centered(g, "Hold", x + 51.0f, y + 17.0f, UiAnimation.blend(UiShapes.MUTED, UiShapes.TEXT, holdAmt));
            }
        } else if (!showPopup) {
            renderedBindModule = null;
            renderedBindOption = null;
        }

        boolean cap = isCapturing();
        float cFade = captureFade.value(cap);
        if (cFade > 0.001f) {
            try (var opacity = UiOpacity.push(cFade)) {
                UiShapes.box(g, 0.0f, 0.0f, screenW, screenH, 0.0f, 0x94000000, 0);
                UiFont.medium(32).centered(g, "Press any key", screenW * 0.5f, screenH * 0.5f - 10.0f, UiShapes.TEXT);
            }
        }
    }

    boolean click(float mx, float my, int button, float screenW, float screenH) {
        if (isCapturing()) {
            applyBind(button);
            return true;
        }
        if (bindModule == null && bindOption == null) {
            return false;
        }
        float x = Math.clamp(px, 0.0f, Math.max(0.0f, screenW - POPUP_W));
        float y = Math.clamp(py, 0.0f, Math.max(0.0f, screenH - POPUP_H));
        px = x;
        py = y;
        if (!hit(mx, my, x, y, POPUP_W, POPUP_H)) {
            bindModule = null;
            bindOption = null;
            return false;
        }
        if (button != 0) {
            return true;
        }
        if (bindModule != null && hit(mx, my, x + 24.0f, y + 4.0f, 8.0f, 10.0f)) {
            setHiddenInHud(bindModule, !isHiddenInHud(bindModule));
        } else if (hit(mx, my, x + 34.0f, y + 4.0f, 8.0f, 10.0f)) {
            if (bindOption != null) bindOption.setBind(-1);
            else bindModule.setBind(-1);
        } else if (hit(mx, my, x + 44.0f, y + 4.0f, 22.0f, 10.0f)) {
            if (bindOption != null) waitingOption = bindOption;
            else waitingModule = bindModule;
        } else if (hit(mx, my, x + 4.0f, y + 16.0f, 30.0f, 10.0f)) {
            if (bindOption != null) setHold(bindOption, false);
            else setHold(bindModule, false);
        } else if (hit(mx, my, x + 36.0f, y + 16.0f, 30.0f, 10.0f)) {
            if (bindOption != null) setHold(bindOption, true);
            else setHold(bindModule, true);
        }
        return true;
    }

    boolean key(KeyEvent event) {
        if (isCapturing()) {
            int k = event.key();
            int code = (k == GLFW.GLFW_KEY_DELETE || k == GLFW.GLFW_KEY_BACKSPACE || k == GLFW.GLFW_KEY_ESCAPE) ? -1 : k;
            applyBind(code);
            return true;
        }
        if ((bindModule != null || bindOption != null) && event.key() == GLFW.GLFW_KEY_ESCAPE) {
            bindModule = null;
            bindOption = null;
            return true;
        }
        return false;
    }

    void close() {
        bindModule = null;
        bindOption = null;
        waitingModule = null;
        waitingOption = null;
    }

    private void applyBind(int code) {
        if (waitingOption != null) {
            if (waitingOption.isKey()) waitingOption.setKey(code);
            else waitingOption.setBind(code);
        } else if (waitingModule != null) {
            waitingModule.setBind(code);
        }
        waitingOption = null;
        waitingModule = null;
    }

    public static boolean isHold(Modules.Entry entry) {
        if (HOLD_MODULES.contains(entry.name())) {
            return true;
        }
        boolean flag = UiState.flag("hold." + entry.name());
        if (flag) {
            HOLD_MODULES.add(entry.name());
        }
        return flag;
    }

    public static void setHold(Modules.Entry entry, boolean hold) {
        if (hold) {
            HOLD_MODULES.add(entry.name());
        } else {
            HOLD_MODULES.remove(entry.name());
        }
        UiState.flag("hold." + entry.name(), hold);
    }

    private static String optionHoldKey(Modules.Option opt) {
        return opt != null && opt.owner() != null ? "opt." + opt.owner().name() + "." + opt.key() : "";
    }

    public static boolean isHold(Modules.Option opt) {
        String key = optionHoldKey(opt);
        if (key.isEmpty()) return false;
        if (HOLD_OPTIONS.contains(key)) return true;
        boolean flag = UiState.flag("hold." + key);
        if (flag) HOLD_OPTIONS.add(key);
        return flag;
    }

    public static void setHold(Modules.Option opt, boolean hold) {
        String key = optionHoldKey(opt);
        if (key.isEmpty()) return;
        if (hold) HOLD_OPTIONS.add(key);
        else HOLD_OPTIONS.remove(key);
        UiState.flag("hold." + key, hold);
    }

    static void tickHold(Minecraft mc) {
        if (mc == null || mc.getWindow() == null || mc.screen != null) {
            return;
        }
        long win = mc.getWindow().handle();
        for (Modules.Entry e : Modules.all()) {
            if (!e.implemented()) continue;
            if (e.bind() >= 0 && isHold(e)) {
                int code = e.bind();
                boolean down = code <= 7
                    ? GLFW.glfwGetMouseButton(win, code) == GLFW.GLFW_PRESS
                    : GLFW.glfwGetKey(win, code) == GLFW.GLFW_PRESS;
                boolean prev = Boolean.TRUE.equals(PREV_HELD_DOWN.put(e.name(), down));
                if (prev && !down && e.enabled()) {
                    e.toggle();
                }
            }
            for (Modules.Option opt : e.allOptions()) {
                if (!opt.isBoolean() || opt.bind() < 0 || !isHold(opt)) continue;
                int code = opt.bind();
                boolean down = code <= 7
                    ? GLFW.glfwGetMouseButton(win, code) == GLFW.GLFW_PRESS
                    : GLFW.glfwGetKey(win, code) == GLFW.GLFW_PRESS;
                boolean prev = Boolean.TRUE.equals(PREV_HELD_DOWN.put(optionHoldKey(opt), down));
                if (prev && !down && opt.enabled()) {
                    opt.setEnabled(false);
                }
            }
        }
    }

    private static boolean hit(float mx, float my, float x, float y, float w, float h) {
        return mx >= x && mx < x + w && my >= y && my < y + h;
    }
}
