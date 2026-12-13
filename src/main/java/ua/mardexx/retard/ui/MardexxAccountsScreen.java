package ua.mardexx.retard.ui;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.User;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.core.UUIDUtil;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import org.lwjgl.glfw.GLFW;
import ua.mardexx.retard.mixin.MinecraftUserAccess;

/**
 * 1.16.5-faithful Accounts screen (NotificationManager.java):
 * 380x232 rounded panel, search bar, 2-column offline account cards,
 * Add / Clear / Random / Close controls, and IAS Microsoft button.
 */
public final class MardexxAccountsScreen extends Screen {
    public record AccountEntry(String name, String createdAt) {}

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Type LIST_TYPE = new TypeToken<List<AccountEntry>>() {}.getType();
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");
    private static final List<AccountEntry> ACCOUNTS = new ArrayList<>();
    private static boolean loaded;

    private static final String PATH_MICROSOFT = "icons/alts/microsoft.png";
    private static final String PATH_CLOSE = "icons/alts/close.png";
    private static final String PATH_COPY = "icons/alts/copy.png";

    private static final String[] ADJECTIVES = {"Dark", "Swift", "Cyber", "Frost", "Shadow", "Silent", "Neon", "Royal", "Void", "Nova"};
    private static final String[] NOUNS = {"Wolf", "Blade", "Fox", "Ghost", "Hawk", "Knight", "Storm", "Lynx", "Viper", "Core"};

    private final Screen parent;
    private UiAnimation anim = new UiAnimation(false, false, 350);
    private boolean closing;
    private Runnable onExit;

    private String searchQuery = "";
    private boolean searchFocused;
    private float scrollTarget;
    private float scrollCurrent;

    private boolean addModalOpen;
    private String addInput = "";
    private String statusText;

    public MardexxAccountsScreen(Screen parent) {
        super(Component.literal("Accounts"));
        this.parent = parent;
        ensureLoaded();
    }

    public static synchronized void ensureLoaded() {
        if (loaded) return;
        loaded = true;
        Path file = accountsFile();
        if (Files.isRegularFile(file)) {
            try {
                List<AccountEntry> read = GSON.fromJson(Files.readString(file, StandardCharsets.UTF_8), LIST_TYPE);
                if (read != null) {
                    ACCOUNTS.clear();
                    ACCOUNTS.addAll(read);
                }
            } catch (Exception ignored) {
            }
        }
    }

    private static Path accountsFile() {
        return FabricLoader.getInstance().getConfigDir().resolve("mardexx/accounts.json");
    }

    private static void saveAccounts() {
        try {
            Path file = accountsFile();
            Files.createDirectories(file.getParent());
            Files.writeString(file, GSON.toJson(ACCOUNTS), StandardCharsets.UTF_8);
        } catch (IOException ignored) {
        }
    }

    public static boolean addAccount(String name) {
        ensureLoaded();
        if (name == null || !name.matches("^[а-яА-Яa-zA-Z0-9_Ёё]{3,16}$")) {
            return false;
        }
        if (ACCOUNTS.stream().anyMatch(a -> a.name().equalsIgnoreCase(name))) {
            return false;
        }
        ACCOUNTS.add(0, new AccountEntry(name, LocalDateTime.now().format(FMT)));
        saveAccounts();
        return true;
    }

    public static void loginOffline(String name) {
        if (name == null || name.isBlank()) return;
        Minecraft mc = Minecraft.getInstance();
        User next = new User(name, UUIDUtil.createOfflinePlayerUUID(name), "0", Optional.empty(), Optional.empty());
        ((MinecraftUserAccess) mc).mardexx$setUser(next);
    }

    public static boolean removeAccount(String name) {
        ensureLoaded();
        boolean removed = ACCOUNTS.removeIf(a -> a.name().equalsIgnoreCase(name));
        if (removed) saveAccounts();
        return removed;
    }

    public static List<AccountEntry> accounts() {
        ensureLoaded();
        return List.copyOf(ACCOUNTS);
    }

    @Override
    protected void init() {
        closing = false;
        onExit = null;
        anim = new UiAnimation(false, false, 350);
        addModalOpen = false;
        addInput = "";
        statusText = null;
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
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        float scale = fixedScale();
        float w = fixedWidth();
        float h = fixedHeight();
        float mx = mouseX / scale;
        float my = mouseY / scale;
        float a = anim.value(!closing);

        if (closing && a <= 0.001f) {
            Runnable act = onExit != null ? onExit : () -> Minecraft.getInstance().setScreen(parent);
            onExit = null;
            closing = false;
            act.run();
            return;
        }

        scrollCurrent += (scrollTarget - scrollCurrent) * 0.25f;

        g.pose().pushMatrix();
        g.pose().scale(scale, scale);

        MardexxMainMenuScreen.renderBackdrop(g, w, h, mx, my);

        float cx = w / 2.0f;
        float cy = h / 2.0f;
        float panelW = 380.0f;
        float panelH = 232.0f;
        float panelX = cx - panelW / 2.0f;
        float panelY = cy - panelH / 2.0f;
        int alpha255 = Math.round(255.0f * a);

        // Microsoft button (top-left 32x32)
        Identifier msTex = UiShapes.linearIcon(PATH_MICROSOFT);
        UiShapes.texturedRect(g, msTex, 2.0f, 2.0f, 32.0f, 32.0f,
            MardexxMainMenuScreen.withAlpha(0xFFFFFFFF, alpha255));

        // Title and current user subtitle
        UiFont titleFont = UiFont.medium(27);
        UiFont subFont = UiFont.medium(18);
        String title = "Accounts";
        titleFont.draw(g, title, cx - titleFont.width(title) / 2.0f, panelY - 38.0f,
            MardexxMainMenuScreen.withAlpha(0xFFFFFFFF, alpha255));
        String subtitle = statusText != null
            ? statusText
            : "Click an account to sign in (Current: " + Minecraft.getInstance().getUser().getName() + ")";
        subFont.draw(g, subtitle, cx - subFont.width(subtitle) / 2.0f, panelY - 20.0f,
            MardexxMainMenuScreen.withAlpha(0xFF474747, alpha255));

        // Search input box above panel
        float searchW = 172.0f;
        float searchH = 24.0f;
        float searchX = panelX + 190.0f - searchW / 2.0f;
        float searchY = 4.0f;
        UiShapes.roundedGradient(g, searchX, searchY, searchW, searchH, 6.0f,
            0xFF0C0C10, searchFocused ? 0xFF282834 : 0xFF18181F, 0xFF0C0C10, 0xFF0C0C10, a);
        UiFont cardSubFont = UiFont.medium(14);
        String searchDisp = searchQuery.isEmpty() && !searchFocused ? "Search..." : searchQuery + (searchFocused && (System.currentTimeMillis() / 500) % 2 == 0 ? "|" : "");
        cardSubFont.draw(g, searchDisp, searchX + 8.0f, searchY + 7.5f,
            MardexxMainMenuScreen.withAlpha(searchQuery.isEmpty() && !searchFocused ? 0xFF70707A : 0xFFDEDEDE, alpha255));

        // Main panel container
        UiShapes.roundedGradient(g, panelX, panelY, panelW, panelH, 10.0f,
            0xFF090909, 0xFF232323, 0xFF090909, 0xFF090909, a);

        List<AccountEntry> visible = filteredAccounts();
        float pad = 10.0f;
        float cardXStart = panelX + pad;
        float cardW = 190.0f - pad * 2.0f;
        float cardH = 58.0f;
        int rows = (visible.size() + 1) / 2;
        float contentHeight = rows * (cardH + pad);
        float maxScroll = Math.max(0.0f, contentHeight - panelH + pad);
        scrollTarget = Mth.clamp(scrollTarget, -maxScroll, 0.0f);

        g.enableScissor(Math.round(panelX * scale), Math.round(panelY * scale),
            Math.round((panelX + panelW) * scale), Math.round((panelY + panelH) * scale));

        UiFont cardTitleFont = UiFont.medium(16);
        String activeName = Minecraft.getInstance().getUser().getName();
        Identifier copyTex = UiShapes.linearIcon(PATH_COPY);
        Identifier closeTex = UiShapes.linearIcon(PATH_CLOSE);

        for (int i = 0; i < visible.size(); i++) {
            AccountEntry entry = visible.get(i);
            int col = i % 2;
            int row = i / 2;
            float cxCard = cardXStart + col * (cardW + pad * 2.0f);
            float cyCard = panelY + pad + row * (cardH + pad) + scrollCurrent;
            if (cyCard + cardH < panelY || cyCard > panelY + panelH) continue;

            boolean isCurrent = entry.name().equalsIgnoreCase(activeName);
            boolean cardHover = !addModalOpen && mx >= cxCard && mx <= cxCard + cardW && my >= cyCard && my <= cyCard + cardH;
            int bg = isCurrent ? 0xFF1A2538 : (cardHover ? 0xFF1C1C22 : 0xFF161616);
            UiShapes.roundedGradient(g, cxCard, cyCard, cardW, cardH, 13.0f, bg, bg, bg, bg, a);

            // Avatar tile 48x48
            float av = 48.0f;
            float avX = cxCard + 5.0f;
            float avY = cyCard + 5.0f;
            UiShapes.roundedGradient(g, avX, avY, av, av, 8.0f, 0xFF1E3254, 0xFF121C30, 0xFF121C30, 0xFF121C30, a);
            String initial = entry.name().substring(0, 1).toUpperCase(Locale.ROOT);
            titleFont.draw(g, initial, avX + av / 2.0f - titleFont.width(initial) / 2.0f, avY + 13.0f,
                MardexxMainMenuScreen.withAlpha(0xFF9AC5FF, alpha255));

            // Top-right badge for Copy / Remove icons (NotificationManager.java:371)
            float badgeW = 46.0f;
            UiShapes.roundedGradient(g, cxCard + cardW - badgeW, cyCard, badgeW, 18.0f, 6.0f,
                0xFF2581CE, 0xFF2581CE, 0xFF2581CE, 0xFF2581CE, a);
            UiShapes.texturedRect(g, copyTex, cxCard + cardW - 38.0f, cyCard + 4.0f, 10.0f, 10.0f,
                MardexxMainMenuScreen.withAlpha(0xFFFFFFFF, alpha255));
            UiShapes.texturedRect(g, closeTex, cxCard + cardW - 20.0f, cyCard + 4.0f, 10.0f, 10.0f,
                MardexxMainMenuScreen.withAlpha(0xFFFFFFFF, alpha255));

            float tx = avX + av + 7.0f;
            cardTitleFont.draw(g, trimTo(cardTitleFont, entry.name(), 62.0f), tx, cyCard + av / 4.0f + 4.0f,
                MardexxMainMenuScreen.withAlpha(isCurrent ? 0xFFFFFFFF : 0xFFA9A9A9, alpha255));
            cardSubFont.draw(g, "Created on", tx, cyCard + av / 2.0f + 3.0f,
                MardexxMainMenuScreen.withAlpha(0xFF474747, alpha255));
            cardSubFont.draw(g, entry.createdAt(), tx, cyCard + av / 2.0f + 13.0f,
                MardexxMainMenuScreen.withAlpha(0xFF474747, alpha255));
        }

        g.disableScissor();

        // 4 bottom buttons (84x26 with 12.5 gap, panelY + panelH + 10)
        float bW = 84.0f;
        float bH = 26.0f;
        float bStep = bW + 12.5f;
        float bY = panelY + panelH + 10.0f;
        UiFont btnFont = UiFont.medium(26);
        String[] labels = {"Add", "Clear", "Random", "Close"};
        for (int i = 0; i < labels.length; i++) {
            float bx = panelX + (i == 0 ? 2.0f : bStep * i);
            boolean hov = !addModalOpen && mx >= bx && mx <= bx + bW && my >= bY && my <= bY + bH;
            UiShapes.roundedGradient(g, bx, bY, bW, bH, 5.0f, 0xFF080808, hov ? 0xFF303030 : 0xFF232323, 0xFF080808, 0xFF080808, a);
            int tc = hov ? 0xFFDEDEDE : MardexxMainMenuScreen.scaleRgb(0xFFDEDEDE, 0.7f);
            btnFont.draw(g, labels[i], bx + bW / 2.0f - btnFont.width(labels[i]) / 2.0f, bY + bH / 4.0f - 2.0f,
                MardexxMainMenuScreen.withAlpha(tc, alpha255));
        }

        // Modal dialog for adding an offline account
        if (addModalOpen) {
            UiShapes.gradient(g, 0, 0, w, h, 0xB0000000, 0xB0000000, 0xB0000000, 0xB0000000);
            float mw = 190.0f, mh = 76.0f;
            float mx0 = cx - mw / 2.0f, my0 = cy - mh / 2.0f;
            UiShapes.roundedGradient(g, mx0, my0, mw, mh, 8.0f, 0xFF101016, 0xFF1F1F2B, 0xFF101016, 0xFF101016, 1.0f);
            cardTitleFont.draw(g, "Enter a username", mx0 + 12.0f, my0 + 10.0f, 0xFFE0E0EA);
            UiShapes.roundedGradient(g, mx0 + 12.0f, my0 + 25.0f, mw - 24.0f, 18.0f, 4.0f, 0xFF1B1B24, 0xFF1B1B24, 0xFF1B1B24, 0xFF1B1B24, 1.0f);
            String inp = addInput + ((System.currentTimeMillis() / 500) % 2 == 0 ? "|" : "");
            cardSubFont.draw(g, inp, mx0 + 17.0f, my0 + 30.5f, 0xFFFFFFFF);
            UiShapes.roundedGradient(g, mx0 + 12.0f, my0 + 49.0f, 80.0f, 18.0f, 4.0f, 0xFF1E5090, 0xFF2872CE, 0xFF1E5090, 0xFF1E5090, 1.0f);
            cardSubFont.draw(g, "Confirm", mx0 + 52.0f - cardSubFont.width("Confirm") / 2.0f, my0 + 54.0f, 0xFFFFFFFF);
            UiShapes.roundedGradient(g, mx0 + mw - 92.0f, my0 + 49.0f, 80.0f, 18.0f, 4.0f, 0xFF262630, 0xFF323240, 0xFF262630, 0xFF262630, 1.0f);
            cardSubFont.draw(g, "Cancel", mx0 + mw - 52.0f - cardSubFont.width("Cancel") / 2.0f, my0 + 54.0f, 0xFFD0D0DA);
        }

        g.pose().popMatrix();
    }

    private List<AccountEntry> filteredAccounts() {
        ensureLoaded();
        if (searchQuery.isBlank()) return ACCOUNTS;
        String q = searchQuery.toLowerCase(Locale.ROOT);
        return ACCOUNTS.stream().filter(a -> a.name().toLowerCase(Locale.ROOT).contains(q)).toList();
    }

    private static String trimTo(UiFont font, String s, float maxW) {
        if (font.width(s) <= maxW) return s;
        String t = s;
        while (t.length() > 1 && font.width(t + "..") > maxW) {
            t = t.substring(0, t.length() - 1);
        }
        return t + "..";
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        scrollTarget += (float) scrollY * 24.0f;
        return true;
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (event.button() != 0 || closing) return super.mouseClicked(event, doubleClick);
        float scale = fixedScale();
        float w = fixedWidth();
        float h = fixedHeight();
        float mx = (float) event.x() / scale;
        float my = (float) event.y() / scale;
        float cx = w / 2.0f;
        float cy = h / 2.0f;

        if (addModalOpen) {
            float mw = 190.0f, mh = 76.0f;
            float mx0 = cx - mw / 2.0f, my0 = cy - mh / 2.0f;
            if (mx >= mx0 + 12.0f && mx <= mx0 + 92.0f && my >= my0 + 49.0f && my <= my0 + 67.0f) {
                confirmAddModal();
                return true;
            }
            if (mx >= mx0 + mw - 92.0f && mx <= mx0 + mw - 12.0f && my >= my0 + 49.0f && my <= my0 + 67.0f) {
                addModalOpen = false;
                return true;
            }
            return true;
        }

        // Microsoft button -> IAS if installed
        if (mx >= 2.0f && mx <= 34.0f && my >= 2.0f && my <= 34.0f) {
            try {
                Class<?> cls = Class.forName("ru.vidtu.ias.screen.AccountScreen");
                Screen ias = (Screen) cls.getConstructor(Screen.class).newInstance(this);
                closing = true;
                onExit = () -> Minecraft.getInstance().setScreen(ias);
            } catch (Throwable ignored) {
                statusText = "Install IAS to sign in with Microsoft";
            }
            return true;
        }

        float panelW = 380.0f, panelH = 232.0f;
        float panelX = cx - panelW / 2.0f, panelY = cy - panelH / 2.0f;

        // Search click
        float searchX = panelX + 190.0f - 86.0f;
        searchFocused = mx >= searchX && mx <= searchX + 172.0f && my >= 4.0f && my <= 28.0f;
        if (searchFocused) return true;

        // Cards click
        if (mx >= panelX && mx <= panelX + panelW && my >= panelY && my <= panelY + panelH) {
            List<AccountEntry> visible = filteredAccounts();
            float pad = 10.0f;
            float cardXStart = panelX + pad;
            float cardW = 190.0f - pad * 2.0f;
            float cardH = 58.0f;
            for (int i = 0; i < visible.size(); i++) {
                AccountEntry entry = visible.get(i);
                int col = i % 2;
                int row = i / 2;
                float cxCard = cardXStart + col * (cardW + pad * 2.0f);
                float cyCard = panelY + pad + row * (cardH + pad) + scrollCurrent;
                if (mx >= cxCard && mx <= cxCard + cardW && my >= cyCard && my <= cyCard + cardH) {
                    // Copy icon
                    if (mx >= cxCard + cardW - 42.0f && mx <= cxCard + cardW - 24.0f && my <= cyCard + 18.0f) {
                        Minecraft.getInstance().keyboardHandler.setClipboard(entry.name());
                        statusText = "Username copied: " + entry.name();
                        return true;
                    }
                    // Delete icon
                    if (mx >= cxCard + cardW - 24.0f && my <= cyCard + 18.0f) {
                        removeAccount(entry.name());
                        return true;
                    }
                    loginOffline(entry.name());
                    statusText = null;
                    return true;
                }
            }
        }

        // Bottom buttons
        float bW = 84.0f, bH = 26.0f, bStep = bW + 12.5f, bY = panelY + panelH + 10.0f;
        for (int i = 0; i < 4; i++) {
            float bx = panelX + (i == 0 ? 2.0f : bStep * i);
            if (mx >= bx && mx <= bx + bW && my >= bY && my <= bY + bH) {
                switch (i) {
                    case 0 -> {
                        addModalOpen = true;
                        addInput = "";
                        searchFocused = false;
                    }
                    case 1 -> {
                        ACCOUNTS.clear();
                        saveAccounts();
                    }
                    case 2 -> {
                        String rnd = generateRandomNick();
                        addAccount(rnd);
                        loginOffline(rnd);
                        statusText = null;
                    }
                    case 3 -> closing = true;
                }
                return true;
            }
        }

        return super.mouseClicked(event, doubleClick);
    }

    private void confirmAddModal() {
        String trimmed = addInput.trim();
        if (addAccount(trimmed)) {
            loginOffline(trimmed);
            statusText = null;
        } else {
            statusText = "Invalid username (3–16 characters, A-Z/0-9/_)";
        }
        addModalOpen = false;
    }

    public static String generateRandomNick() {
        var r = ThreadLocalRandom.current();
        return ADJECTIVES[r.nextInt(ADJECTIVES.length)] + NOUNS[r.nextInt(NOUNS.length)] + (10 + r.nextInt(90));
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        int code = event.key();
        if (addModalOpen) {
            if (code == GLFW.GLFW_KEY_ESCAPE) {
                addModalOpen = false;
                return true;
            }
            if (code == GLFW.GLFW_KEY_ENTER || code == GLFW.GLFW_KEY_KP_ENTER) {
                confirmAddModal();
                return true;
            }
            if (code == GLFW.GLFW_KEY_BACKSPACE && !addInput.isEmpty()) {
                addInput = addInput.substring(0, addInput.length() - 1);
                return true;
            }
            return true;
        }
        if (code == GLFW.GLFW_KEY_ESCAPE) {
            closing = true;
            return true;
        }
        if (searchFocused && code == GLFW.GLFW_KEY_BACKSPACE && !searchQuery.isEmpty()) {
            searchQuery = searchQuery.substring(0, searchQuery.length() - 1);
            return true;
        }
        return super.keyPressed(event);
    }

    @Override
    public boolean charTyped(CharacterEvent event) {
        if (Character.isISOControl(event.codepoint())) return false;
        String ch = event.codepointAsString();
        if (addModalOpen) {
            if (addInput.length() < 16 && ch.matches("[а-яА-Яa-zA-Z0-9_Ёё]")) {
                addInput += ch;
            }
            return true;
        }
        if (searchFocused) {
            if (searchQuery.length() < 24) searchQuery += ch;
            return true;
        }
        return super.charTyped(event);
    }
}
