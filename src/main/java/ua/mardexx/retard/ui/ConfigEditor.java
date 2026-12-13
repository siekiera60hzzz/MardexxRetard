package ua.mardexx.retard.ui;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import org.lwjgl.glfw.GLFW;
import ua.mardexx.retard.Modules;

/**
 * 1.16.5-style Config Editor window (xn.java, 120x150) for managing saved JSON configs.
 */
final class ConfigEditor {
    private static final float WIDTH = 120, HEIGHT = 150, LIST_TOP = 39.5f, LIST_HEIGHT = 104, ROW_TOP = 41.5f, ROW_STEP = 16;

    private boolean open, naming, moving, positioned;
    private float x, y, scroll, target, dx, dy;
    private final UiValue motion = new UiValue(0, 150);
    private final UiSine appearance = new UiSine(250);
    private final UiSine contextFade = new UiSine(180);
    private final UiAnimation namingFocus = new UiAnimation(false, false, 180);
    private final UiAnimation createState = new UiAnimation(false, false, 180);
    private final UiAnimation createHover = new UiAnimation(false, false, 150);
    private final java.util.Map<String, UiAnimation> rowStates = new java.util.HashMap<>();
    private final java.util.Map<String, UiAnimation> rowHovers = new java.util.HashMap<>();
    private final List<String> configs = new ArrayList<>();
    private String name = "", error = "", activeConfig = "", contextConfig, renderedContext;
    private float contextX, contextY, contextWidth;

    void open(float width, float height) {
        open = !open;
        if (!positioned) {
            x = width / 2 - WIDTH / 2;
            y = height / 2 - HEIGHT / 2;
            positioned = true;
        }
        naming = false;
        moving = false;
        contextConfig = null;
        error = "";
        if (open) refresh();
    }

    void close() {
        open = false;
        naming = false;
        moving = false;
        contextConfig = null;
    }

    boolean isOpen() {
        return open;
    }

    List<String> listNames() {
        refresh();
        return List.copyOf(configs);
    }

    void createNamed(String raw) {
        name = raw == null ? "" : raw;
        if (canCreate()) createConfig();
    }

    boolean loadNamed(String cfg) {
        return loadConfig(cfg);
    }

    void deleteNamed(String cfg) {
        deleteConfig(cfg);
    }

    private static Path directory() {
        return FabricLoader.getInstance().getConfigDir().resolve("mardexx/configs");
    }

    private Path fileFor(String cfg) {
        return directory().resolve(cfg + ".json");
    }

    private void refresh() {
        configs.clear();
        Path dir = directory();
        if (!Files.isDirectory(dir)) return;
        try (var stream = Files.list(dir)) {
            stream.filter(Files::isRegularFile)
                .map(p -> p.getFileName().toString())
                .filter(n -> n.toLowerCase().endsWith(".json"))
                .map(n -> n.substring(0, n.length() - 5))
                .sorted(Comparator.comparing(String::toLowerCase))
                .forEach(configs::add);
        } catch (IOException ignored) {
        }
        target = Math.clamp(target, 0, maxScroll());
    }

    private float row(int i) {
        return y + ROW_TOP + i * ROW_STEP - scroll;
    }

    private float maxScroll() {
        return Math.max(0, configs.size() * ROW_STEP - LIST_HEIGHT);
    }

    void render(GuiGraphics g, float mx, float my) {
        float amount = appearance.value(open);
        if (amount < .001f) return;
        try (var opacity = UiOpacity.push(amount)) {
            scroll = motion.value(target);
            UiShapes.window(g, x, y, WIDTH, HEIGHT, 8.5f, UiShapes.PANEL, UiShapes.OUTLINE);
            UiFont.medium(24).centered(g, "Configs", x + WIDTH / 2, y + 7, UiShapes.HEADER_TEXT);

            float focus = namingFocus.value(naming);
            UiShapes.box(g, x + 5, y + 25, 75, 12, 3, UiShapes.INACTIVE_FIELD, UiAnimation.blend(UiShapes.OUTLINE, UiShapes.ACCENT, focus * 0.65f));
            g.enableScissor((int) (x + 6), (int) (y + 25), (int) (x + 79), (int) (y + 37));
            String value = name.isEmpty() && !naming
                ? "Name"
                : name + (naming && System.currentTimeMillis() % 1000 < 500 ? "|" : "");
            UiFont.medium(16).draw(g, value, x + 6.5f, y + 26.5f, name.isEmpty() && !naming ? UiShapes.MUTED : UiShapes.TEXT);
            g.disableScissor();

            boolean create = canCreate();
            float cState = createState.value(create);
            float cHover = createHover.value(create && hit(mx, my, x + 85, y + 25, 30, 12));
            int cBg = UiAnimation.blend(UiAnimation.blend(UiShapes.INACTIVE, UiShapes.ACTIVE, cState), UiShapes.ACCENT, cHover * 0.25f);
            int cBrd = UiAnimation.blend(UiShapes.OUTLINE, UiShapes.ACCENT, cHover * 0.55f);
            UiShapes.box(g, x + 85, y + 25, 30, 12, 3, cBg, cBrd);
            UiFont.medium(12).centered(g, "Create", x + 100, y + 27, UiAnimation.blend(UiShapes.MUTED, UiShapes.TEXT, cState));

            g.enableScissor((int) (x + 4), (int) (y + LIST_TOP), (int) (x + 116), (int) (y + LIST_TOP + LIST_HEIGHT));
            boolean inList = hit(mx, my, x + 4, y + LIST_TOP, 112, LIST_HEIGHT);
            for (int i = 0; i < configs.size(); i++) {
                String cfg = configs.get(i);
                float ry = row(i);
                if (ry + 14 < y + LIST_TOP || ry > y + LIST_TOP + LIST_HEIGHT) continue;
                boolean active = cfg.equals(activeConfig);
                boolean hovered = inList && contextConfig == null && hit(mx, my, x + 5, ry, 108, 14);
                float st = rowStates.computeIfAbsent(cfg, k -> new UiAnimation(active, false, 180)).value(active);
                float hv = rowHovers.computeIfAbsent(cfg, k -> new UiAnimation(false, false, 150)).value(hovered);
                int rBg = UiAnimation.blend(UiAnimation.blend(UiShapes.INACTIVE_FIELD, UiShapes.ACTIVE, st), UiShapes.ACTIVE, hv * 0.45f);
                int rBrd = UiAnimation.blend(UiShapes.OUTLINE, UiShapes.ACCENT, hv * 0.4f);
                UiShapes.box(g, x + 5, ry, 108, 14, 3, rBg, rBrd);
                UiFont.medium(14).draw(g, cfg, x + 8, ry + 2, UiShapes.TEXT);
            }
            if (maxScroll() > 0) {
                float thumb = Math.max(12, LIST_HEIGHT * LIST_HEIGHT / (configs.size() * ROW_STEP));
                UiShapes.box(g, x + 115.5f, y + LIST_TOP + scroll / maxScroll() * (LIST_HEIGHT - thumb), .5f, thumb, .5f, UiShapes.SCROLL, 0);
            }
            g.disableScissor();

            if (configs.isEmpty()) {
                UiFont.regular(13).centered(g, "No configs", x + WIDTH / 2, y + 84, UiShapes.MUTED);
            }
            if (!error.isBlank()) {
                UiFont.medium(12).draw(g, error, x, y + HEIGHT + 3, 0xffff5555);
            }
            if (contextConfig != null) renderedContext = contextConfig;
            float ctxFade = contextFade.value(contextConfig != null);
            if (renderedContext != null && ctxFade > 0.001f) {
                try (var ctxOpacity = UiOpacity.push(ctxFade)) {
                    UiShapes.window(g, contextX, contextY, contextWidth, 43, 4, UiShapes.PANEL, UiShapes.OUTLINE);
                    UiFont.medium(12).draw(g, "Load", contextX + 4, contextY + 3, UiShapes.TEXT);
                    UiShapes.box(g, contextX + 3, contextY + 14, contextWidth - 6, .5f, 0, UiShapes.DIVIDER, 0);
                    UiFont.medium(12).draw(g, "Save", contextX + 4, contextY + 17.5f, UiShapes.TEXT);
                    UiShapes.box(g, contextX + 3, contextY + 28, contextWidth - 6, .5f, 0, UiShapes.DIVIDER, 0);
                    UiFont.medium(12).draw(g, "Delete", contextX + 4, contextY + 31.5f, 0xffff6666);
                }
            } else if (contextConfig == null) {
                renderedContext = null;
            }
        }
    }

    boolean click(float mx, float my, int button, float width, float height) {
        if (!open) return false;
        if (contextConfig != null && hit(mx, my, contextX, contextY, contextWidth, 43)) {
            if (button == 0) {
                if (my < contextY + 14) loadConfig(contextConfig);
                else if (my < contextY + 28) saveConfig(contextConfig);
                else deleteConfig(contextConfig);
                contextConfig = null;
            }
            return true;
        }
        String previousContext = contextConfig;
        contextConfig = null;

        if (!hit(mx, my, x, y, WIDTH, HEIGHT)) {
            naming = false;
            return false;
        }

        if (hit(mx, my, x + 4, y + LIST_TOP, 112, LIST_HEIGHT)) {
            for (int i = 0; i < configs.size(); i++) {
                float ry = row(i);
                if (ry + 14 < y + LIST_TOP || ry > y + LIST_TOP + LIST_HEIGHT) continue;
                if (hit(mx, my, x + 5, ry, 108, 14)) {
                    String cfg = configs.get(i);
                    if (button == 0) {
                        loadConfig(cfg);
                    } else if (button == 1 && !cfg.equals(previousContext)) {
                        contextConfig = cfg;
                        contextWidth = Math.max(UiFont.medium(12).width("Load"), UiFont.medium(12).width("Save")) + 16;
                        contextX = Math.clamp(mx + 2, 0, Math.max(0, width - contextWidth));
                        contextY = Math.clamp(my, 0, Math.max(0, height - 43));
                    }
                    return true;
                }
            }
        }

        if (button != 0) return true;
        naming = hit(mx, my, x + 5, y + 25, 75, 12);
        if (my < y + 23) {
            moving = true;
            dx = mx - x;
            dy = my - y;
            return true;
        }
        if (hit(mx, my, x + 85, y + 25, 30, 12)) {
            if (canCreate()) createConfig();
            return true;
        }
        return true;
    }

    boolean drag(float mx, float my) {
        if (!open || !moving) return false;
        x = mx - dx;
        y = my - dy;
        return true;
    }

    void release() {
        moving = false;
    }

    boolean scroll(float mx, float my, double amount) {
        if (!open || !hit(mx, my, x, y, WIDTH, HEIGHT)) return false;
        if (hit(mx, my, x + 4, y + LIST_TOP, 112, LIST_HEIGHT)) {
            target = Math.clamp(target - (float) amount * 35, 0, maxScroll());
        }
        return true;
    }

    boolean key(KeyEvent event) {
        if (!open) return false;
        if (event.key() == GLFW.GLFW_KEY_ESCAPE) {
            if (contextConfig != null) contextConfig = null;
            else if (naming) naming = false;
            else open = false;
            return true;
        }
        if (!naming) return false;
        if (event.key() == GLFW.GLFW_KEY_BACKSPACE && !name.isEmpty()) {
            name = name.substring(0, name.offsetByCodePoints(name.length(), -1));
        } else if (event.key() == GLFW.GLFW_KEY_ENTER && canCreate()) {
            createConfig();
        }
        return true;
    }

    boolean character(CharacterEvent event) {
        if (!open || !naming) return false;
        if (!Character.isISOControl(event.codepoint()) && "\\/:*?\"<>|".indexOf(event.codepoint()) < 0 && name.length() < 48) {
            name += event.codepointAsString();
            error = "";
        }
        return true;
    }

    private boolean canCreate() {
        String trimmed = name.trim();
        return !trimmed.isBlank() && configs.stream().noneMatch(c -> c.equalsIgnoreCase(trimmed));
    }

    private void createConfig() {
        String trimmed = name.trim();
        if (saveConfig(trimmed)) {
            activeConfig = trimmed;
            name = "";
            naming = false;
            refresh();
        }
    }

    private boolean saveConfig(String cfg) {
        try {
            Modules.saveConfig(fileFor(cfg));
            error = "";
            return true;
        } catch (IOException | RuntimeException e) {
            error = e.getMessage() == null ? "Save failed" : e.getMessage();
            return false;
        }
    }

    private boolean loadConfig(String cfg) {
        try {
            Modules.loadConfig(fileFor(cfg));
            activeConfig = cfg;
            error = "";
            return true;
        } catch (IOException | RuntimeException e) {
            error = e.getMessage() == null ? "Load failed" : e.getMessage();
            return false;
        }
    }

    private void deleteConfig(String cfg) {
        try {
            Files.deleteIfExists(fileFor(cfg));
            if (cfg.equals(activeConfig)) activeConfig = "";
            error = "";
            refresh();
        } catch (IOException e) {
            error = e.getMessage() == null ? "Delete failed" : e.getMessage();
        }
    }

    private static boolean hit(float mx, float my, float x, float y, float w, float h) {
        return mx >= x && mx < x + w && my >= y && my < y + h;
    }
}
