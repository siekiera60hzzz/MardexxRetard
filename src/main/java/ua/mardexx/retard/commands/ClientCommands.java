package ua.mardexx.retard.commands;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.context.ParsedCommandNode;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.*;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Scoreboard;
import org.lwjgl.glfw.GLFW;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.friends.FriendFeatures;
import ua.mardexx.retard.misc.MiscAutomation;
import ua.mardexx.retard.misc.MiscModules;
import ua.mardexx.retard.movement.FlightAndSpeedFeature;
import ua.mardexx.retard.player.PlayerWorldHelpers;
import ua.mardexx.retard.ui.HudKeyNames;
import ua.mardexx.retard.ui.StaffOnline;
import ua.mardexx.retard.ui.UiBindPopup;
import ua.mardexx.retard.visual.BlockScanFeature;

/** 1.16.5 Mardexx dot-commands (AccountManager / vP subclasses) with Brigadier completion and custom prefix. */
public final class ClientCommands {
    public record UserWaypoint(String name, double x, double y, double z, String dimension) {}
    public record MacroEntry(String name, int keyCode, String message) {}

    private static final class PersistedState {
        String prefix = ".";
        List<UserWaypoint> waypoints = new ArrayList<>();
        List<MacroEntry> macros = new ArrayList<>();
    }

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path STATE_FILE = FabricLoader.getInstance().getConfigDir().resolve("mardexx/commands.json");
    private static final Pattern INVALID_CFG_NAME = Pattern.compile("[\\\\/:*?\"<>|.]");
    private static final Pattern SCOREBOARD_ANARCHY = Pattern.compile("(?:Анархия|Anarchy|an)\\s*#?(\\d+)", Pattern.CASE_INSENSITIVE);
    private static final Pattern CLEAN_NICK = Pattern.compile("[^A-Za-z0-9_]");

    private static final CommandDispatcher<ClientSuggestionProvider> DISPATCHER = new CommandDispatcher<>();
    private static final Map<String, Integer> KEY_ALIASES = buildKeyAliases();

    private static char prefix = '.';
    private static final List<UserWaypoint> WAYPOINTS = new ArrayList<>();
    private static final List<MacroEntry> MACROS = new ArrayList<>();

    private static boolean gpsActive;
    private static double gpsX;
    private static double gpsZ;

    private static boolean clanInvestActive;
    private static int clanInvestAmount;
    private static int clanInvestTick;

    private static boolean rctPending;
    private static int rctAnarchyId = -1;
    private static long rctStartedMs;
    private static int rctJoinDelayTicks;
    private static boolean initialized;

    private ClientCommands() {}

    public static void init() {
        if (initialized) {
            return;
        }
        initialized = true;
        loadState();
        registerAll();

        ClientSendMessageEvents.ALLOW_CHAT.register(ClientCommands::onAllowChat);
        ClientTickEvents.END_CLIENT_TICK.register(ClientCommands::onTick);
        ClientPlayConnectionEvents.JOIN.register((handler, sender, mc) -> {
            if (rctPending && rctAnarchyId > 0) {
                rctJoinDelayTicks = 15;
            }
        });
        ClientPlayConnectionEvents.DISCONNECT.register((handler, mc) -> {
            clanInvestActive = false;
        });
        ClientReceiveMessageEvents.GAME.register((msg, overlay) -> {
            if (!overlay && clanInvestActive) {
                onClanInvestChat(msg.getString());
            }
        });
    }

    public static char prefix() {
        return prefix;
    }

    public static boolean isCommandPrefix(char ch) {
        return ch == prefix;
    }

    public static boolean startsWithPrefix(String text) {
        return text != null && text.length() >= 1 && text.charAt(0) == prefix;
    }

    public static CommandDispatcher<ClientSuggestionProvider> dispatcher() {
        return DISPATCHER;
    }

    public static boolean gpsActive() {
        return gpsActive;
    }

    public static double gpsX() {
        return gpsX;
    }

    public static double gpsZ() {
        return gpsZ;
    }

    public static List<UserWaypoint> waypointsForDimension(String dimension) {
        List<UserWaypoint> list = new ArrayList<>();
        for (UserWaypoint w : WAYPOINTS) {
            if (w.dimension().equals(dimension)) {
                list.add(w);
            }
        }
        return list;
    }

    public static List<MacroEntry> macros() {
        return List.copyOf(MACROS);
    }

    public static boolean onInput(Minecraft mc, int code, int action) {
        if (action != GLFW.GLFW_PRESS || code < 0 || mc.player == null || mc.screen != null || mc.getConnection() == null) {
            return false;
        }
        boolean matched = false;
        for (MacroEntry macro : MACROS) {
            if (macro.keyCode() == code) {
                matched = true;
                String msg = macro.message();
                if (msg != null && !msg.isEmpty()) {
                    if (msg.startsWith("/")) {
                        mc.getConnection().sendCommand(msg.substring(1));
                    } else if (startsWithPrefix(msg) && handleChatCommand(msg)) {
                        // handled locally
                    } else {
                        mc.getConnection().sendChat(msg);
                    }
                }
            }
        }
        return matched;
    }

    public static void executeLocalClick(String command) {
        if (command == null || command.isEmpty()) {
            return;
        }
        if (startsWithPrefix(command)) {
            handleChatCommand(command);
        } else {
            handleChatCommand(prefix + command);
        }
    }

    private static boolean onAllowChat(String message) {
        if (message == null) {
            return true;
        }
        String trimmed = message.trim();
        if (trimmed.length() < 2 || trimmed.charAt(0) != prefix) {
            return true;
        }
        // Let "..." ellipsis pass through untouched.
        if (!Character.isLetter(trimmed.charAt(1))) {
            return true;
        }
        return !handleChatCommand(trimmed);
    }

    public static boolean handleChatCommand(String raw) {
        if (raw == null || raw.isEmpty()) {
            return false;
        }
        String trimmed = raw.trim();
        String withoutPrefix = trimmed.charAt(0) == prefix ? trimmed.substring(1) : trimmed;
        String dotForm = "." + withoutPrefix;

        // When user customized prefix != '.', also normalize module commands to dotForm.
        if (prefix != '.') {
            if (MiscAutomation.handleTradeCommand(dotForm)) return true;
            if (MiscModules.handleIrcCommand(dotForm)) return true;
            if (FlightAndSpeedFeature.handleChatCommand(dotForm)) return true;
            if (!PlayerWorldHelpers.onNukerCommand(dotForm)) return true;
            if (BlockScanFeature.handleChatCommand(dotForm)) return true;
            if (StaffOnline.handleCommand(dotForm)) return true;
        } else {
            String first = withoutPrefix.split("\\s+")[0].toLowerCase(Locale.ROOT);
            if (first.equals("trade") || first.equals("irc") || first.equals("wallclimb")
                || first.equals("nuker") || first.equals("blockesp") || first.equals("staff")) {
                return false;
            }
        }

        Minecraft mc = Minecraft.getInstance();
        ClientSuggestionProvider source = mc.getConnection() != null ? mc.getConnection().getSuggestionsProvider() : null;
        try {
            DISPATCHER.execute(new StringReader(withoutPrefix), source);
        } catch (Exception ex) {
            chat(Component.literal("Invalid arguments - \"" + trimmed + "\"").withStyle(ChatFormatting.RED));
            chat(Component.literal("For help use " + prefix + "help").withStyle(ChatFormatting.RED));
        }
        return true;
    }

    private static void onTick(Minecraft mc) {
        if (mc.player == null || mc.level == null) {
            return;
        }
        if (rctPending) {
            if (Util.getMillis() - rctStartedMs > 12000L) {
                rctPending = false;
                rctAnarchyId = -1;
                rctJoinDelayTicks = 0;
            } else if (rctJoinDelayTicks > 0) {
                rctJoinDelayTicks--;
                if (rctJoinDelayTicks == 0 && mc.getConnection() != null && rctAnarchyId > 0) {
                    mc.getConnection().sendCommand("an" + rctAnarchyId);
                    rctPending = false;
                    rctAnarchyId = -1;
                }
            }
        }
        if (clanInvestActive && mc.getConnection() != null) {
            clanInvestTick++;
            if (clanInvestTick >= 20) {
                clanInvestTick = 0;
                mc.getConnection().sendCommand("clan invest " + clanInvestAmount);
            }
        }
    }

    private static void onClanInvestChat(String plain) {
        String low = plain.toLowerCase(Locale.ROOT);
        if (low.contains("не состоите в клане") || low.contains("нет клана")) {
            clanInvestActive = false;
            chatGray("You are not in a clan. Auto clan invest disabled");
        } else if (low.contains("лимит") || low.contains("превышен") || low.contains("достаточно денег")) {
            clanInvestActive = false;
            chatGray("Clan limit exceeded. Auto clan invest disabled");
        }
    }

    // --- Brigadier Registrations ---

    private static LiteralArgumentBuilder<ClientSuggestionProvider> lit(String name) {
        return LiteralArgumentBuilder.literal(name);
    }

    private static <T> RequiredArgumentBuilder<ClientSuggestionProvider, T> arg(
        String name, com.mojang.brigadier.arguments.ArgumentType<T> type) {
        return RequiredArgumentBuilder.argument(name, type);
    }

    private static final SuggestionProvider<ClientSuggestionProvider> MODULE_SUGGEST = (ctx, b) -> {
        String rem = b.getRemaining().toLowerCase(Locale.ROOT);
        for (Modules.Entry e : Modules.all()) {
            if (e.implemented() && e.name().toLowerCase(Locale.ROOT).startsWith(rem)) {
                b.suggest(e.name());
            }
        }
        return b.buildFuture();
    };

    private static final SuggestionProvider<ClientSuggestionProvider> KEY_SUGGEST = (ctx, b) -> {
        String rem = b.getRemaining().toUpperCase(Locale.ROOT);
        for (String k : KEY_ALIASES.keySet()) {
            if (k.startsWith(rem)) {
                b.suggest(k);
            }
        }
        return b.buildFuture();
    };

    private static final SuggestionProvider<ClientSuggestionProvider> CFG_SUGGEST = (ctx, b) -> {
        String rem = b.getRemaining().toLowerCase(Locale.ROOT);
        for (String cfg : listConfigs()) {
            if (cfg.toLowerCase(Locale.ROOT).startsWith(rem)) {
                b.suggest(cfg);
            }
        }
        return b.buildFuture();
    };

    private static final SuggestionProvider<ClientSuggestionProvider> WAYPOINT_SUGGEST = (ctx, b) -> {
        String rem = b.getRemaining().toLowerCase(Locale.ROOT);
        for (UserWaypoint w : WAYPOINTS) {
            if (w.name().toLowerCase(Locale.ROOT).startsWith(rem)) {
                b.suggest(w.name());
            }
        }
        return b.buildFuture();
    };

    private static final SuggestionProvider<ClientSuggestionProvider> MACRO_SUGGEST = (ctx, b) -> {
        String rem = b.getRemaining().toLowerCase(Locale.ROOT);
        for (MacroEntry m : MACROS) {
            if (m.name().toLowerCase(Locale.ROOT).startsWith(rem)) {
                b.suggest(m.name());
            }
        }
        return b.buildFuture();
    };

    private static final SuggestionProvider<ClientSuggestionProvider> FRIEND_SUGGEST = (ctx, b) -> {
        String rem = b.getRemaining().toLowerCase(Locale.ROOT);
        for (String f : FriendFeatures.friendNames()) {
            if (f.toLowerCase(Locale.ROOT).startsWith(rem)) {
                b.suggest(f);
            }
        }
        return b.buildFuture();
    };

    private static void registerAll() {
        registerHelp();
        registerPrefix();
        registerBind();
        registerConfig();
        registerFriend();
        registerMacro();
        registerGps();
        registerWaypoint();
        registerPanic();
        registerHClip();
        registerVClip();
        registerParse();
        registerRct();
        registerClanInvest();
        registerModuleCommandStubs();
    }

    private static void registerHelp() {
        DISPATCHER.register(lit("help")
            .executes(ctx -> showAllHelp(ctx.getSource()))
            .then(arg("command", StringArgumentType.greedyString())
                .executes(ctx -> showCommandHelp(ctx.getSource(), StringArgumentType.getString(ctx, "command")))));
    }

    private static int showAllHelp(ClientSuggestionProvider source) {
        Map<com.mojang.brigadier.tree.CommandNode<ClientSuggestionProvider>, String> usage =
            DISPATCHER.getSmartUsage(DISPATCHER.getRoot(), source);
        for (String line : usage.values()) {
            String normalized = line.replace("(", "<").replace(")", ">");
            int space = normalized.indexOf(' ');
            String cmdPart = space >= 0 ? normalized.substring(0, space) : normalized;
            String argsPart = space >= 0 ? normalized.substring(space) : "";
            MutableComponent row = Component.literal(prefix + cmdPart).withStyle(ChatFormatting.AQUA)
                .append(Component.literal(argsPart).withStyle(ChatFormatting.GRAY));
            chat(row);
        }
        return usage.size();
    }

    private static int showCommandHelp(ClientSuggestionProvider source, String query) {
        ParseResults<ClientSuggestionProvider> parsed = DISPATCHER.parse(query, source);
        if (parsed.getContext().getNodes().isEmpty()) {
            chat(Component.literal("Unknown command: " + query).withStyle(ChatFormatting.RED));
            return 0;
        }
        ParsedCommandNode<ClientSuggestionProvider> last = parsed.getContext().getNodes().getLast();
        Map<com.mojang.brigadier.tree.CommandNode<ClientSuggestionProvider>, String> usage =
            DISPATCHER.getSmartUsage(last.getNode(), source);
        for (String s : usage.values()) {
            chat(Component.literal(prefix + parsed.getReader().getString() + " ").withStyle(ChatFormatting.AQUA)
                .append(Component.literal(s).withStyle(ChatFormatting.GRAY)));
        }
        return Math.max(1, usage.size());
    }

    private static void registerPrefix() {
        DISPATCHER.register(lit("prefix")
            .then(arg("prefix", StringArgumentType.greedyString())
                .executes(ctx -> {
                    String token = StringArgumentType.getString(ctx, "prefix").trim();
                    if (token.length() != 1 || token.charAt(0) == '/') {
                        chat(Component.literal("Enter one character (except '/').").withStyle(ChatFormatting.RED));
                        return 0;
                    }
                    prefix = token.charAt(0);
                    saveState();
                    chat(Component.literal("Command prefix set to ").withStyle(ChatFormatting.GRAY)
                        .append(Component.literal("'" + prefix + "'").withStyle(ChatFormatting.WHITE)));
                    return 1;
                })));
    }

    private static void registerBind() {
        var root = lit("bind")
            .then(lit("add")
                .then(arg("module", StringArgumentType.word()).suggests(MODULE_SUGGEST)
                    .then(arg("key", StringArgumentType.word()).suggests(KEY_SUGGEST)
                        .executes(ctx -> cmdBindAdd(
                            StringArgumentType.getString(ctx, "module"),
                            StringArgumentType.getString(ctx, "key"),
                            false))
                        .then(lit("hold").executes(ctx -> cmdBindAdd(
                            StringArgumentType.getString(ctx, "module"),
                            StringArgumentType.getString(ctx, "key"),
                            true))))))
            .then(lit("remove")
                .then(arg("module", StringArgumentType.word()).suggests(MODULE_SUGGEST)
                    .executes(ctx -> cmdBindRemove(StringArgumentType.getString(ctx, "module")))))
            .then(lit("list").executes(ctx -> cmdBindList()))
            .then(lit("clear").executes(ctx -> cmdBindClear()));
        DISPATCHER.register(root);
    }

    private static int cmdBindAdd(String modName, String keyName, boolean hold) {
        Modules.Entry entry = findModule(modName);
        if (entry == null) {
            chat(Component.literal("Module '" + modName + "' not found!").withStyle(ChatFormatting.RED));
            return 0;
        }
        int code = parseKeyCode(keyName);
        if (code < 0 && !keyName.equalsIgnoreCase("NONE")) {
            chat(Component.literal("Unknown key '" + keyName + "'!").withStyle(ChatFormatting.RED));
            return 0;
        }
        entry.setBind(code);
        UiBindPopup.setHold(entry, hold && code >= 0);
        String display = HudKeyNames.name(code);
        chat(Component.literal("Bound ").withStyle(ChatFormatting.GRAY)
            .append(Component.literal(display).withStyle(ChatFormatting.WHITE))
            .append(Component.literal(" to module '").withStyle(ChatFormatting.GRAY))
            .append(Component.literal(entry.name()).withStyle(ChatFormatting.WHITE))
            .append(Component.literal("'!" + (hold ? " (Hold)" : "")).withStyle(ChatFormatting.GRAY)));
        return 1;
    }

    private static int cmdBindRemove(String modName) {
        Modules.Entry entry = findModule(modName);
        if (entry == null) {
            chat(Component.literal("Module '" + modName + "' not found!").withStyle(ChatFormatting.RED));
            return 0;
        }
        entry.setBind(-1);
        UiBindPopup.setHold(entry, false);
        chat(Component.literal("Module '").withStyle(ChatFormatting.GRAY)
            .append(Component.literal(entry.name()).withStyle(ChatFormatting.WHITE))
            .append(Component.literal("' is now unbound!").withStyle(ChatFormatting.GRAY)));
        return 1;
    }

    private static int cmdBindList() {
        List<Modules.Entry> bound = new ArrayList<>();
        for (Modules.Entry e : Modules.all()) {
            if (e.implemented() && e.bind() >= 0) {
                bound.add(e);
            }
        }
        if (bound.isEmpty()) {
            chatGray("No keybinds!");
            return 1;
        }
        for (Modules.Entry e : bound) {
            MutableComponent del = Component.literal("[Remove]").withStyle(s -> s
                .withColor(ChatFormatting.RED)
                .withClickEvent(new ClickEvent.RunCommand(prefix + "bind remove " + e.name()))
                .withHoverEvent(new HoverEvent.ShowText(Component.literal("Click to remove keybind"))));
            chat(Component.literal(e.name()).withStyle(ChatFormatting.WHITE)
                .append(Component.literal(" Key: ").withStyle(ChatFormatting.GRAY))
                .append(Component.literal(HudKeyNames.name(e.bind()) + (UiBindPopup.isHold(e) ? " (Hold) " : " ")).withStyle(ChatFormatting.WHITE))
                .append(del));
        }
        return bound.size();
    }

    private static int cmdBindClear() {
        for (Modules.Entry e : Modules.all()) {
            if (e.implemented() && !e.name().equals("ClickGui")) {
                e.setBind(-1);
                UiBindPopup.setHold(e, false);
            }
        }
        chatGray("Keybinds cleared!");
        return 1;
    }

    private static void registerConfig() {
        var cfg = lit("cfg")
            .then(lit("load").then(arg("name", StringArgumentType.word()).suggests(CFG_SUGGEST)
                .executes(ctx -> cmdConfigLoad(StringArgumentType.getString(ctx, "name")))))
            .then(lit("save").then(arg("name", StringArgumentType.word()).suggests(CFG_SUGGEST)
                .executes(ctx -> cmdConfigSave(StringArgumentType.getString(ctx, "name")))))
            .then(lit("remove").then(arg("name", StringArgumentType.word()).suggests(CFG_SUGGEST)
                .executes(ctx -> cmdConfigRemove(StringArgumentType.getString(ctx, "name")))))
            .then(lit("reset").executes(ctx -> cmdConfigReset()))
            .then(lit("list").executes(ctx -> cmdConfigList()))
            .then(lit("clear").executes(ctx -> cmdConfigClear()))
            .then(lit("dir").executes(ctx -> cmdConfigDir()));
        var node = DISPATCHER.register(cfg);
        DISPATCHER.register(lit("config").redirect(node));
    }

    private static int cmdConfigLoad(String name) {
        if (INVALID_CFG_NAME.matcher(name).find()) {
            chatGray("Config '" + name + "' contains invalid characters!");
            return 0;
        }
        Path file = Modules.configsDir().resolve(name + ".json");
        if (!Files.isRegularFile(file)) {
            chatGray("Config '" + name + "' not found!");
            return 0;
        }
        try {
            Modules.loadConfig(file);
            chat(Component.literal("Config '").withStyle(ChatFormatting.GRAY)
                .append(Component.literal(name).withStyle(ChatFormatting.WHITE))
                .append(Component.literal("' loaded!").withStyle(ChatFormatting.GRAY)));
            return 1;
        } catch (IOException | RuntimeException ex) {
            chat(Component.literal("Error loading config '" + name + "'").withStyle(ChatFormatting.RED));
            return 0;
        }
    }

    private static int cmdConfigSave(String name) {
        if (INVALID_CFG_NAME.matcher(name).find()) {
            chatGray("Config '" + name + "' contains invalid characters!");
            return 0;
        }
        Path file = Modules.configsDir().resolve(name + ".json");
        boolean existed = Files.isRegularFile(file);
        try {
            Modules.saveConfig(file);
            chat(Component.literal("Config '").withStyle(ChatFormatting.GRAY)
                .append(Component.literal(name).withStyle(ChatFormatting.WHITE))
                .append(Component.literal(existed ? "' updated!" : "' saved!").withStyle(ChatFormatting.GRAY)));
            return 1;
        } catch (IOException ex) {
            chat(Component.literal("Error saving config '" + name + "'").withStyle(ChatFormatting.RED));
            return 0;
        }
    }

    private static int cmdConfigRemove(String name) {
        Path file = Modules.configsDir().resolve(name + ".json");
        try {
            if (Files.deleteIfExists(file)) {
                chatGray("Config '" + name + "' deleted!");
                return 1;
            }
            chatGray("Config '" + name + "' not found!");
            return 0;
        } catch (IOException ex) {
            chatGray("Error deleting config '" + name + "'");
            return 0;
        }
    }

    private static int cmdConfigReset() {
        Modules.resetAll();
        chatGray("Config reset!");
        return 1;
    }

    private static int cmdConfigList() {
        List<String> cfgs = listConfigs();
        if (cfgs.isEmpty()) {
            chatGray("No configs!");
            return 1;
        }
        chatGray("Configs:");
        for (String name : cfgs) {
            MutableComponent loadBtn = Component.literal("[Load]").withStyle(s -> s
                .withColor(ChatFormatting.GREEN)
                .withClickEvent(new ClickEvent.RunCommand(prefix + "cfg load " + name))
                .withHoverEvent(new HoverEvent.ShowText(Component.literal("Click to load"))));
            MutableComponent delBtn = Component.literal("[Remove]").withStyle(s -> s
                .withColor(ChatFormatting.RED)
                .withClickEvent(new ClickEvent.RunCommand(prefix + "cfg remove " + name))
                .withHoverEvent(new HoverEvent.ShowText(Component.literal("Click to load"))));
            chat(Component.literal(" - " + name + " ").withStyle(ChatFormatting.WHITE)
                .append(loadBtn).append(Component.literal(" ")).append(delBtn));
        }
        return cfgs.size();
    }

    private static int cmdConfigClear() {
        Path dir = Modules.configsDir();
        if (!Files.isDirectory(dir)) {
            chatGray("No configs!");
            return 1;
        }
        try (Stream<Path> s = Files.list(dir)) {
            for (Path p : s.filter(Files::isRegularFile).toList()) {
                Files.deleteIfExists(p);
            }
        } catch (IOException ignored) {}
        chatGray("Configs cleared!");
        return 1;
    }

    private static int cmdConfigDir() {
        try {
            Files.createDirectories(Modules.configsDir());
            Util.getPlatform().openPath(Modules.configsDir());
            chatGray("Opened config folder.");
        } catch (IOException ignored) {}
        return 1;
    }

    private static List<String> listConfigs() {
        Path dir = Modules.configsDir();
        if (!Files.isDirectory(dir)) {
            return List.of();
        }
        try (Stream<Path> s = Files.list(dir)) {
            return s.filter(Files::isRegularFile)
                .map(p -> p.getFileName().toString())
                .filter(n -> n.toLowerCase(Locale.ROOT).endsWith(".json"))
                .map(n -> n.substring(0, n.length() - 5))
                .sorted(Comparator.comparing(String::toLowerCase))
                .toList();
        } catch (IOException e) {
            return List.of();
        }
    }

    private static void registerFriend() {
        var root = lit("friend")
            .then(lit("add").then(arg("name", StringArgumentType.word())
                .executes(ctx -> {
                    String name = StringArgumentType.getString(ctx, "name");
                    if (FriendFeatures.isFriend(name)) {
                        chatGray("Friend '" + name + "' already exists!");
                        return 0;
                    }
                    FriendFeatures.addFriend(name);
                    chatGray("Friend '" + name + "' added!");
                    return 1;
                })))
            .then(lit("remove").then(arg("name", StringArgumentType.word()).suggests(FRIEND_SUGGEST)
                .executes(ctx -> {
                    String name = StringArgumentType.getString(ctx, "name");
                    if (!FriendFeatures.removeFriend(name)) {
                        chatGray("Friend '" + name + "' not found!");
                        return 0;
                    }
                    chatGray("Friend '" + name + "' deleted!");
                    return 1;
                })))
            .then(lit("list").executes(ctx -> {
                var names = FriendFeatures.friendNames();
                if (names.isEmpty()) {
                    chatGray("No friends!");
                    return 1;
                }
                chatGray("Friends:");
                for (String name : names) {
                    String date = FriendFeatures.friendCreated(name);
                    MutableComponent del = Component.literal("[Remove]").withStyle(s -> s
                        .withColor(ChatFormatting.RED)
                        .withClickEvent(new ClickEvent.RunCommand(prefix + "friend remove " + name))
                        .withHoverEvent(new HoverEvent.ShowText(Component.literal("Click to load"))));
                    chat(Component.literal(name + " ").withStyle(ChatFormatting.WHITE)
                        .append(Component.literal("Added: " + date + " ").withStyle(ChatFormatting.GRAY))
                        .append(del));
                }
                return names.size();
            }))
            .then(lit("clear").executes(ctx -> {
                if (FriendFeatures.friendNames().isEmpty()) {
                    chatGray("Friends list is already empty!");
                    return 1;
                }
                FriendFeatures.clearFriends();
                chatGray("Friends list cleared!");
                return 1;
            }));
        var node = DISPATCHER.register(root);
        DISPATCHER.register(lit("fr").redirect(node));
    }

    private static void registerMacro() {
        var root = lit("macro")
            .then(lit("add")
                .then(arg("name", StringArgumentType.word())
                    .then(arg("key", StringArgumentType.word()).suggests(KEY_SUGGEST)
                        .then(arg("message", StringArgumentType.greedyString())
                            .executes(ctx -> cmdMacroAdd(
                                StringArgumentType.getString(ctx, "name"),
                                StringArgumentType.getString(ctx, "key"),
                                StringArgumentType.getString(ctx, "message")))))))
            .then(lit("remove").then(arg("name", StringArgumentType.word()).suggests(MACRO_SUGGEST)
                .executes(ctx -> cmdMacroRemove(StringArgumentType.getString(ctx, "name")))))
            .then(lit("list").executes(ctx -> cmdMacroList()))
            .then(lit("clear").executes(ctx -> cmdMacroClear()));
        var node = DISPATCHER.register(root);
        DISPATCHER.register(lit("macros").redirect(node));
    }

    private static int cmdMacroAdd(String name, String keyName, String message) {
        if (MACROS.stream().anyMatch(m -> m.name().equalsIgnoreCase(name))) {
            chatGray("Macro '" + name + "' already exists!");
            return 0;
        }
        int code = parseKeyCode(keyName);
        if (code < 0) {
            chat(Component.literal("Unknown key '" + keyName + "'!").withStyle(ChatFormatting.RED));
            return 0;
        }
        MACROS.add(new MacroEntry(name, code, message));
        saveState();
        chatGray("Macro '" + name + "' with activation key " + HudKeyNames.name(code) + " added!");
        return 1;
    }

    private static int cmdMacroRemove(String name) {
        boolean removed = MACROS.removeIf(m -> m.name().equalsIgnoreCase(name));
        if (!removed) {
            chatGray("Macro '" + name + "' not found!");
            return 0;
        }
        saveState();
        chatGray("Macro '" + name + "' deleted!");
        return 1;
    }

    private static int cmdMacroList() {
        if (MACROS.isEmpty()) {
            chatGray("No macros!");
            return 1;
        }
        chatGray("Macros:");
        for (MacroEntry m : MACROS) {
            MutableComponent del = Component.literal("[Remove]").withStyle(s -> s
                .withColor(ChatFormatting.RED)
                .withClickEvent(new ClickEvent.RunCommand(prefix + "macro remove " + m.name()))
                .withHoverEvent(new HoverEvent.ShowText(Component.literal("Click to load"))));
            chat(Component.literal("Name: " + m.name() + " Key: " + HudKeyNames.name(m.keyCode()) + " Text: " + m.message() + " ")
                .withStyle(ChatFormatting.GRAY).append(del));
        }
        return MACROS.size();
    }

    private static int cmdMacroClear() {
        if (MACROS.isEmpty()) {
            chatGray("Macro list is already empty!");
            return 1;
        }
        MACROS.clear();
        saveState();
        chatGray("Macros cleared!");
        return 1;
    }

    private static void registerGps() {
        DISPATCHER.register(lit("gps")
            .executes(ctx -> {
                Minecraft mc = Minecraft.getInstance();
                if (mc.player == null) return 0;
                return setGps(mc.player.getX(), mc.player.getZ());
            })
            .then(lit("off").executes(ctx -> {
                gpsActive = false;
                chatGray("GPS disabled.");
                return 1;
            }))
            .then(lit("info").executes(ctx -> {
                if (gpsActive) {
                    chatGray("Current GPS coordinates - x: " + gpsX + " z: " + gpsZ + ".");
                } else {
                    chatGray("GPS is currently disabled!");
                }
                return 1;
            }))
            .then(arg("x", DoubleArgumentType.doubleArg())
                .then(arg("z", DoubleArgumentType.doubleArg())
                    .executes(ctx -> setGps(
                        DoubleArgumentType.getDouble(ctx, "x"),
                        DoubleArgumentType.getDouble(ctx, "z")))
                    .then(arg("realZ", DoubleArgumentType.doubleArg())
                        .executes(ctx -> setGps(
                            DoubleArgumentType.getDouble(ctx, "x"),
                            DoubleArgumentType.getDouble(ctx, "realZ")))))));
    }

    private static int setGps(double x, double z) {
        gpsX = Math.floor(x) + 0.5;
        gpsZ = Math.floor(z) + 0.5;
        gpsActive = true;
        chatGray("GPS set to x: " + gpsX + " z: " + gpsZ + ".");
        return 1;
    }

    private static void registerWaypoint() {
        var root = lit("waypoint")
            .then(lit("add")
                .then(arg("name", StringArgumentType.word())
                    .executes(ctx -> {
                        Minecraft mc = Minecraft.getInstance();
                        if (mc.player == null) return 0;
                        return cmdWaypointAdd(
                            StringArgumentType.getString(ctx, "name"),
                            Math.floor(mc.player.getX()) + 0.5,
                            Math.floor(mc.player.getY()),
                            Math.floor(mc.player.getZ()) + 0.5);
                    })
                    .then(arg("x", DoubleArgumentType.doubleArg())
                        .then(arg("y", DoubleArgumentType.doubleArg())
                            .then(arg("z", DoubleArgumentType.doubleArg())
                                .executes(ctx -> cmdWaypointAdd(
                                    StringArgumentType.getString(ctx, "name"),
                                    DoubleArgumentType.getDouble(ctx, "x"),
                                    DoubleArgumentType.getDouble(ctx, "y"),
                                    DoubleArgumentType.getDouble(ctx, "z"))))))))
            .then(lit("remove").then(arg("name", StringArgumentType.word()).suggests(WAYPOINT_SUGGEST)
                .executes(ctx -> cmdWaypointRemove(StringArgumentType.getString(ctx, "name")))))
            .then(lit("list").executes(ctx -> cmdWaypointList()))
            .then(lit("clear").executes(ctx -> cmdWaypointClear()));
        var node = DISPATCHER.register(root);
        DISPATCHER.register(lit("way").redirect(node));
    }

    private static int cmdWaypointAdd(String name, double x, double y, double z) {
        String dim = currentDimension();
        for (UserWaypoint w : WAYPOINTS) {
            if (w.dimension().equals(dim)) {
                double distSq = Math.pow(w.x() - x, 2) + Math.pow(w.y() - y, 2) + Math.pow(w.z() - z, 2);
                if (distSq <= 100.0) {
                    chatGray("A waypoint already exists within 10 blocks of this location!");
                    return 0;
                }
            }
        }
        WAYPOINTS.add(new UserWaypoint(name, x, y, z, dim));
        saveState();
        chatGray("Waypoint '" + name + "' set!");
        return 1;
    }

    private static int cmdWaypointRemove(String name) {
        if (!WAYPOINTS.removeIf(w -> w.name().equalsIgnoreCase(name))) {
            chatGray("Waypoint '" + name + "' not found!");
            return 0;
        }
        saveState();
        chatGray("Waypoint '" + name + "' removed!");
        return 1;
    }

    private static int cmdWaypointList() {
        if (WAYPOINTS.isEmpty()) {
            chatGray("No waypoints!");
            return 1;
        }
        chatGray("Waypoints:");
        for (UserWaypoint w : WAYPOINTS) {
            MutableComponent del = Component.literal("[Remove]").withStyle(s -> s
                .withColor(ChatFormatting.RED)
                .withClickEvent(new ClickEvent.RunCommand(prefix + "way remove " + w.name()))
                .withHoverEvent(new HoverEvent.ShowText(Component.literal("Click to load"))));
            chat(Component.literal(String.format(Locale.ROOT, "%s (%.0f, %.0f, %.0f) ", w.name(), w.x(), w.y(), w.z()))
                .withStyle(ChatFormatting.WHITE).append(del));
        }
        return WAYPOINTS.size();
    }

    private static int cmdWaypointClear() {
        WAYPOINTS.clear();
        saveState();
        chatGray("Waypoints cleared!");
        return 1;
    }

    private static void registerPanic() {
        DISPATCHER.register(lit("panic").executes(ctx -> {
            int disabled = 0;
            for (Modules.Entry e : Modules.all()) {
                if (e.implemented() && e.enabled() && !e.name().equals("ClickGui")) {
                    e.toggle();
                    disabled++;
                }
            }
            if (disabled == 0) {
                chatGray("No modules enabled");
            } else {
                chatGray(String.format("Disabled %d modules", disabled));
            }
            return 1;
        }));
    }

    private static void registerHClip() {
        DISPATCHER.register(lit("hclip")
            .then(arg("value", DoubleArgumentType.doubleArg(-100.0, 100.0))
                .executes(ctx -> {
                    Minecraft mc = Minecraft.getInstance();
                    if (mc.player == null || mc.getConnection() == null) return 0;
                    double dist = DoubleArgumentType.getDouble(ctx, "value");
                    double rad = Math.toRadians(mc.player.getYRot());
                    double nx = mc.player.getX() - Math.sin(rad) * dist;
                    double ny = mc.player.getY();
                    double nz = mc.player.getZ() + Math.cos(rad) * dist;
                    teleportPlayer(mc, nx, ny, nz);
                    return 1;
                })));
    }

    private static void registerVClip() {
        var root = lit("vclip")
            .then(lit("up").executes(ctx -> vclipAuto(true)))
            .then(lit("down").executes(ctx -> vclipAuto(false)))
            .then(arg("value", DoubleArgumentType.doubleArg(-256.0, 256.0))
                .executes(ctx -> {
                    Minecraft mc = Minecraft.getInstance();
                    if (mc.player == null || mc.getConnection() == null) return 0;
                    double delta = DoubleArgumentType.getDouble(ctx, "value");
                    teleportPlayer(mc, mc.player.getX(), mc.player.getY() + delta, mc.player.getZ());
                    return 1;
                }));
        var node = DISPATCHER.register(root);
        DISPATCHER.register(lit("bd").redirect(node));
    }

    private static int vclipAuto(boolean up) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null || mc.getConnection() == null) {
            return 0;
        }
        int baseX = Mth.floor(mc.player.getX());
        int baseY = Mth.floor(mc.player.getY());
        int baseZ = Mth.floor(mc.player.getZ());
        int minY = mc.level.getMinY();
        int maxY = mc.level.getMaxY() - 2;

        if (up) {
            for (int y = baseY + 2; y <= maxY; y++) {
                if (isStandableClipTarget(mc, baseX, y, baseZ)) {
                    teleportPlayer(mc, mc.player.getX(), y, mc.player.getZ());
                    return 1;
                }
            }
        } else {
            for (int y = baseY - 2; y >= minY + 1; y--) {
                if (isStandableClipTarget(mc, baseX, y, baseZ)) {
                    teleportPlayer(mc, mc.player.getX(), y, mc.player.getZ());
                    return 1;
                }
            }
        }
        chatGray("No suitable clip position found.");
        return 0;
    }

    private static boolean isStandableClipTarget(Minecraft mc, int x, int y, int z) {
        BlockPos feet = new BlockPos(x, y, z);
        BlockPos head = feet.above();
        BlockPos below = feet.below();
        BlockState f = mc.level.getBlockState(feet);
        BlockState h = mc.level.getBlockState(head);
        BlockState b = mc.level.getBlockState(below);
        return !f.blocksMotion() && !h.blocksMotion() && b.blocksMotion();
    }

    private static void teleportPlayer(Minecraft mc, double x, double y, double z) {
        mc.player.setPos(x, y, z);
        mc.getConnection().send(new ServerboundMovePlayerPacket.Pos(
            x, y, z, mc.player.onGround(), mc.player.horizontalCollision));
    }

    private static void registerParse() {
        DISPATCHER.register(lit("parse").executes(ctx -> {
            Minecraft mc = Minecraft.getInstance();
            if (mc.player == null || mc.getConnection() == null) {
                return 0;
            }
            Map<String, List<String>> grouped = new LinkedHashMap<>();
            String localName = mc.player.getGameProfile().name();
            for (PlayerInfo info : mc.getConnection().getListedOnlinePlayers()) {
                String nick = info.getProfile().name();
                if (nick.equals(localName)) continue;
                PlayerTeam team = info.getTeam();
                if (team == null) continue;
                String pref = ChatFormatting.stripFormatting(team.getPlayerPrefix().getString());
                if (pref == null || pref.isBlank() || pref.trim().equalsIgnoreCase(nick)) continue;
                String cleanPref = pref.replace("●", "").replace("▪", "").trim();
                grouped.computeIfAbsent(cleanPref, k -> new ArrayList<>()).add(nick);
            }
            if (grouped.isEmpty()) {
                chatGray("No premium players in the tab list");
                return 0;
            }
            try {
                Path dir = FabricLoader.getInstance().getConfigDir().resolve("mardexx/parses");
                Files.createDirectories(dir);
                String server = mc.getCurrentServer() != null
                    ? mc.getCurrentServer().ip.replaceAll("[^a-zA-Z0-9._-]", "_")
                    : "local";
                int index = 1;
                Path out;
                do {
                    out = dir.resolve(server + "-" + index++ + ".txt");
                } while (Files.exists(out));
                StringBuilder sb = new StringBuilder();
                grouped.forEach((rank, players) ->
                    sb.append(rank).append(": ").append(String.join(", ", players)).append('\n'));
                Files.writeString(out, sb.toString().trim(), StandardCharsets.UTF_8);
                Path finalOut = out;
                MutableComponent link = Component.literal("Player list file " + finalOut.getFileName() + " created ")
                    .withStyle(ChatFormatting.GRAY)
                    .append(Component.literal("[Open]").withStyle(s -> s
                        .withColor(ChatFormatting.AQUA)
                        .withClickEvent(new ClickEvent.OpenFile(finalOut))
                        .withHoverEvent(new HoverEvent.ShowText(Component.literal("Click to open file")))));
                chat(link);
                return grouped.size();
            } catch (IOException ex) {
                chatGray("Error creating file");
                return 0;
            }
        }));
    }

    private static void registerRct() {
        DISPATCHER.register(lit("rct").executes(ctx -> {
            Minecraft mc = Minecraft.getInstance();
            if (mc.player == null || mc.level == null || mc.getConnection() == null) {
                return 0;
            }
            if (hasPvpScoreboard(mc.level.getScoreboard())) {
                chat(Component.literal("Cannot reconnect during PvP").withStyle(ChatFormatting.RED));
                return 0;
            }
            int anarchy = extractAnarchyId(mc.level.getScoreboard());
            if (anarchy <= 0) {
                chat(Component.literal("This command only works on FunTime").withStyle(ChatFormatting.RED));
                return 0;
            }
            rctAnarchyId = anarchy;
            rctPending = true;
            rctStartedMs = Util.getMillis();
            rctJoinDelayTicks = 0;
            mc.getConnection().sendCommand("hub");
            return 1;
        }));
    }

    private static boolean hasPvpScoreboard(Scoreboard sb) {
        if (sb == null) return false;
        Objective obj = sb.getDisplayObjective(DisplaySlot.SIDEBAR);
        if (obj == null) return false;
        for (var entry : sb.listPlayerScores(obj)) {
            String line = entry.owner().toLowerCase(Locale.ROOT);
            if (line.contains("режим пвп") || line.contains("pvp") || line.contains("пвп:")) {
                return true;
            }
        }
        return false;
    }

    private static int extractAnarchyId(Scoreboard sb) {
        if (sb == null) return -1;
        Objective obj = sb.getDisplayObjective(DisplaySlot.SIDEBAR);
        if (obj == null) return -1;
        for (var entry : sb.listPlayerScores(obj)) {
            String raw = ChatFormatting.stripFormatting(entry.owner());
            if (raw == null) continue;
            Matcher m = SCOREBOARD_ANARCHY.matcher(raw);
            if (m.find()) {
                try {
                    return Integer.parseInt(m.group(1));
                } catch (NumberFormatException ignored) {}
            }
        }
        return -1;
    }

    private static void registerClanInvest() {
        DISPATCHER.register(lit("claninvest")
            .then(lit("off").executes(ctx -> {
                if (!clanInvestActive) {
                    chatGray("Auto clan invest is inactive");
                    return 0;
                }
                clanInvestActive = false;
                chatGray("Auto clan invest disabled");
                return 1;
            }))
            .then(arg("amount", IntegerArgumentType.integer(1))
                .executes(ctx -> {
                    clanInvestAmount = IntegerArgumentType.getInteger(ctx, "amount");
                    clanInvestActive = true;
                    clanInvestTick = 20;
                    chatGray("Auto clan invest enabled");
                    return 1;
                })));
    }

    private static void registerModuleCommandStubs() {
        DISPATCHER.register(lit("trade").executes(ctx -> MiscAutomation.handleTradeCommand(".trade") ? 1 : 0));
        DISPATCHER.register(lit("wallclimb")
            .then(lit("set").then(arg("item", StringArgumentType.word())
                .executes(ctx -> FlightAndSpeedFeature.handleChatCommand(".wallclimb set " + StringArgumentType.getString(ctx, "item")) ? 1 : 0))));
        DISPATCHER.register(lit("nuker")
            .then(lit("add").then(arg("block", StringArgumentType.word()).executes(ctx -> 1)))
            .then(lit("del").then(arg("block", StringArgumentType.word()).executes(ctx -> 1)))
            .then(lit("clear").executes(ctx -> 1)));
        DISPATCHER.register(lit("blockesp")
            .then(lit("add").then(arg("block", StringArgumentType.word()).executes(ctx -> 1)))
            .then(lit("remove").then(arg("block", StringArgumentType.word()).executes(ctx -> 1)))
            .then(lit("list").executes(ctx -> 1))
            .then(lit("clear").executes(ctx -> 1)));
        DISPATCHER.register(lit("staff")
            .then(lit("add").then(arg("name", StringArgumentType.word()).executes(ctx -> 1)))
            .then(lit("remove").then(arg("name", StringArgumentType.word()).executes(ctx -> 1)))
            .then(lit("list").executes(ctx -> 1))
            .then(lit("clear").executes(ctx -> 1)));
        DISPATCHER.register(lit("irc")
            .then(arg("message", StringArgumentType.greedyString()).executes(ctx -> 1)));
    }

    // --- Helpers & Persistence ---

    private static Modules.Entry findModule(String raw) {
        String needle = CLEAN_NICK.matcher(raw).replaceAll("");
        for (Modules.Entry e : Modules.all()) {
            if (e.implemented() && (e.name().equalsIgnoreCase(raw) || e.name().equalsIgnoreCase(needle))) {
                return e;
            }
        }
        return null;
    }

    public static int parseKeyCode(String raw) {
        if (raw == null || raw.isBlank()) return -1;
        String clean = raw.trim().toUpperCase(Locale.ROOT).replace(" ", "").replace("_", "");
        Integer hit = KEY_ALIASES.get(clean);
        if (hit != null) return hit;
        if (clean.length() == 1) {
            char c = clean.charAt(0);
            if ((c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9')) {
                return c;
            }
        }
        return -1;
    }

    private static Map<String, Integer> buildKeyAliases() {
        Map<String, Integer> m = new LinkedHashMap<>();
        for (char c = 'A'; c <= 'Z'; c++) m.put(String.valueOf(c), (int) c);
        for (char c = '0'; c <= '9'; c++) m.put(String.valueOf(c), (int) c);
        for (int i = 1; i <= 12; i++) m.put("F" + i, GLFW.GLFW_KEY_F1 + i - 1);
        for (int i = 1; i <= 5; i++) m.put("MOUSE" + i, i - 1);
        for (int i = 1; i <= 5; i++) m.put("M" + i, i - 1);
        m.put("SPACE", GLFW.GLFW_KEY_SPACE);
        m.put("ENTER", GLFW.GLFW_KEY_ENTER);
        m.put("TAB", GLFW.GLFW_KEY_TAB);
        m.put("ESCAPE", GLFW.GLFW_KEY_ESCAPE);
        m.put("ESC", GLFW.GLFW_KEY_ESCAPE);
        m.put("BACKSPACE", GLFW.GLFW_KEY_BACKSPACE);
        m.put("INSERT", GLFW.GLFW_KEY_INSERT);
        m.put("DELETE", GLFW.GLFW_KEY_DELETE);
        m.put("DEL", GLFW.GLFW_KEY_DELETE);
        m.put("HOME", GLFW.GLFW_KEY_HOME);
        m.put("END", GLFW.GLFW_KEY_END);
        m.put("PAGEUP", GLFW.GLFW_KEY_PAGE_UP);
        m.put("PAGEDOWN", GLFW.GLFW_KEY_PAGE_DOWN);
        m.put("UP", GLFW.GLFW_KEY_UP);
        m.put("DOWN", GLFW.GLFW_KEY_DOWN);
        m.put("LEFT", GLFW.GLFW_KEY_LEFT);
        m.put("RIGHT", GLFW.GLFW_KEY_RIGHT);
        m.put("LSHIFT", GLFW.GLFW_KEY_LEFT_SHIFT);
        m.put("LEFTSHIFT", GLFW.GLFW_KEY_LEFT_SHIFT);
        m.put("RSHIFT", GLFW.GLFW_KEY_RIGHT_SHIFT);
        m.put("RIGHTSHIFT", GLFW.GLFW_KEY_RIGHT_SHIFT);
        m.put("LCTRL", GLFW.GLFW_KEY_LEFT_CONTROL);
        m.put("LEFTCTRL", GLFW.GLFW_KEY_LEFT_CONTROL);
        m.put("RCTRL", GLFW.GLFW_KEY_RIGHT_CONTROL);
        m.put("RIGHTCTRL", GLFW.GLFW_KEY_RIGHT_CONTROL);
        m.put("LALT", GLFW.GLFW_KEY_LEFT_ALT);
        m.put("LEFTALT", GLFW.GLFW_KEY_LEFT_ALT);
        m.put("RALT", GLFW.GLFW_KEY_RIGHT_ALT);
        m.put("RIGHTALT", GLFW.GLFW_KEY_RIGHT_ALT);
        m.put("NONE", -1);
        return m;
    }

    private static String currentDimension() {
        Minecraft mc = Minecraft.getInstance();
        return mc.level != null ? mc.level.dimension().identifier().toString() : "minecraft:overworld";
    }

    private static void chatGray(String text) {
        chat(Component.literal(text).withStyle(ChatFormatting.GRAY));
    }

    private static void chat(Component component) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.gui != null) {
            mc.gui.getChat().addMessage(component);
        }
    }

    private static void loadState() {
        if (!Files.isRegularFile(STATE_FILE)) return;
        try (var reader = Files.newBufferedReader(STATE_FILE, StandardCharsets.UTF_8)) {
            PersistedState st = GSON.fromJson(reader, PersistedState.class);
            if (st != null) {
                if (st.prefix != null && st.prefix.length() == 1 && st.prefix.charAt(0) != '/') {
                    prefix = st.prefix.charAt(0);
                }
                if (st.waypoints != null) {
                    WAYPOINTS.clear();
                    WAYPOINTS.addAll(st.waypoints);
                }
                if (st.macros != null) {
                    MACROS.clear();
                    MACROS.addAll(st.macros);
                }
            }
        } catch (IOException | RuntimeException ignored) {}
    }

    private static void saveState() {
        try {
            Files.createDirectories(STATE_FILE.getParent());
            PersistedState st = new PersistedState();
            st.prefix = String.valueOf(prefix);
            st.waypoints.addAll(WAYPOINTS);
            st.macros.addAll(MACROS);
            Files.writeString(STATE_FILE, GSON.toJson(st), StandardCharsets.UTF_8);
        } catch (IOException ignored) {}
    }
}
