package ua.mardexx.retard.misc;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.GuiMessage;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.client.gui.screens.inventory.MerchantScreen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundOpenScreenPacket;
import net.minecraft.network.protocol.game.ClientboundSetExperiencePacket;
import net.minecraft.network.protocol.game.ServerboundSelectTradePacket;
import net.minecraft.util.Util;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.MerchantMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CauldronBlock;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.friends.FriendFeatures;
import ua.mardexx.retard.mixin.misc.MiscChatMixin;
import ua.mardexx.retard.mixin.misc.MiscMinecraftAccess;
import ua.mardexx.retard.player.FuntimeHelper;
import ua.mardexx.retard.ui.NotificationHud;
import ua.mardexx.retard.ui.StaffOnline;

/**
 * Chat, automation, and farm Miscellaneous modules: AutoAccept, AutoAuth, ChatHelper, AutoLeave,
 * AutoTrade, AutoClanUpgrade, ExpCollect, AutoCreeperFarm, FarmBuilder.
 */
public final class MiscAutomation {
    private static final Modules.Entry AUTO_ACCEPT = Modules.implement("AutoAccept");
    private static final Modules.Option ACCEPT_FRIENDS_ONLY = AUTO_ACCEPT.bool("acceptFromFriendsOnly", "Only accept requests from friends", true);
    private static final Modules.Option ACCEPT_DUEL = AUTO_ACCEPT.bool("acceptCommandDuel", "Auto-accept duel team invites", true);
    private static final Modules.Option ACCEPT_CLAN = AUTO_ACCEPT.bool("acceptClanInvite", "Auto-accept clan invites", true);

    private static final Modules.Entry AUTO_AUTH = Modules.implement("AutoAuth");

    private static final Modules.Entry CHAT_HELPER = Modules.implement("ChatHelper");
    private static final Modules.Option BETTER_CMDS = CHAT_HELPER.bool("betterCommands", "Enhanced commands", true);
    private static final Modules.Option MERGE_MESSAGES = CHAT_HELPER.bool("mergeMessages", "Merge messages", true);
    private static final Modules.Option AUTO_EVENT_DELAY = CHAT_HELPER.bool("autoCheckOnWorldLoad", "Check /event delay on world load", true);

    private static final Modules.Entry AUTO_LEAVE = Modules.implement("AutoLeave");
    private static final Modules.Option LEAVE_TYPE = AUTO_LEAVE.choice("leaveType", "Leave method", "Disconnect", "Disconnect", "Home", "Hub", "Spawn");
    private static final Modules.Option LEAVE_REASON = AUTO_LEAVE.choice("leaveReason", "Leave triggers", "Distance", "Distance", "HP", "Staff spectating", "When PvP ends");
    private static final Modules.Option LEAVE_DIST = AUTO_LEAVE.number("distanceToTarget", "Distance to target", 20.0, 20.0, 100.0, 1.0)
        .visibleWhen(() -> LEAVE_REASON.value().equals("Distance"));
    private static final Modules.Option LEAVE_HP = AUTO_LEAVE.number("health", "HP", 10.0, 1.0, 20.0, 1.0)
        .visibleWhen(() -> LEAVE_REASON.value().equals("HP"));
    private static final Modules.Option DISABLE_BARITONE = AUTO_LEAVE.bool("disableBaritone", "Disable Baritone", true);

    private static final Modules.Entry AUTO_TRADE = Modules.implement("AutoTrade");
    private static final Modules.Entry AUTO_CLAN_UPGRADE = Modules.implement("AutoClanUpgrade");

    private static final Modules.Entry EXP_COLLECT = Modules.implement("ExpCollect");
    private static final Modules.Option FILL_WHEN_ACC = EXP_COLLECT.bool("fillWhenAccumulated", "Fill bottle at level", true);

    private static final Modules.Entry AUTO_CREEPER_FARM = Modules.implement("AutoCreeperFarm");
    private static final Modules.Entry FARM_BUILDER = Modules.implement("FarmBuilder");

    private static final Pattern TPA_PATTERN = Pattern.compile(".*(просит телепортироваться|хочет телепортироваться).*", Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);
    private static final Pattern[] DUEL_PATTERNS = {
        Pattern.compile("Игрок\\s+(\\S+)\\s+приглашает вас в свою дуэльную команду"),
        Pattern.compile("Игрок\\s+(\\S+)\\s+пригласил вас в команду")
    };
    private static final Pattern CLAN_PATTERN = Pattern.compile("\\[⚔\\]\\s*(\\S+)\\s+приглашает\\s+Вас\\s+в\\s+клан");
    private static final Pattern BALANCE_PATTERN = Pattern.compile("(?:Баланс|Монет|Balance)\\D*(\\d[\\d\\s,.]*)", Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);

    private static long lastAuthAtMs;
    private static long worldJoinedAtMs;
    private static boolean eventDelayChecked;
    private static boolean wasInPvp;
    private static int pvpCooldownTicks;
    private static long lastBalance = -1L;
    private static Item targetTradeItem;
    private static boolean wasAutoTradeEnabled;
    private static long lastTradeMs;
    private static long lastClanUpgradeMs;
    private static int expState; // 0 idle, 1 wait menu, 2 click fill
    private static long expActionAtMs;
    private static final Map<String, Integer> MERGED_COUNTS = new HashMap<>();

    private MiscAutomation() {}

    public static void init() {
        AUTO_AUTH.action("openPasswordsFolder", "Open password folder", () -> {
            try {
                Path dir = authDir();
                Files.createDirectories(dir);
                Util.getPlatform().openPath(dir);
                MiscModules.chat("Password folder: " + dir);
            } catch (IOException e) {
                MiscModules.chat("Error: " + e.getMessage());
            }
        });

        ClientPlayConnectionEvents.JOIN.register((handler, sender, mc) -> {
            lastAuthAtMs = 0L;
            worldJoinedAtMs = Util.getMillis();
            eventDelayChecked = false;
            wasInPvp = false;
            pvpCooldownTicks = 0;
            expState = 0;
            expActionAtMs = 0L;
        });
        ClientPlayConnectionEvents.DISCONNECT.register((handler, mc) -> {
            lastAuthAtMs = 0L;
            expState = 0;
            expActionAtMs = 0L;
            MERGED_COUNTS.clear();
        });

        ClientSendMessageEvents.ALLOW_CHAT.register(msg -> !handleTradeCommand(msg));
        ClientSendMessageEvents.MODIFY_COMMAND.register(MiscAutomation::onModifyCommand);
        ClientReceiveMessageEvents.MODIFY_GAME.register((msg, overlay) -> {
            onReceiveMessage(msg, overlay);
            return msg;
        });
        ClientReceiveMessageEvents.ALLOW_CHAT.register((msg, signed, profile, params, instant) -> {
            onReceiveMessage(msg, false);
            return true;
        });
        ClientTickEvents.END_CLIENT_TICK.register(MiscAutomation::tick);
    }

    public static boolean handleTradeCommand(String message) {
        if (message == null) return false;
        String trimmed = message.trim();
        if (trimmed.equalsIgnoreCase(".trade")) {
            Minecraft mc = Minecraft.getInstance();
            if (mc.player != null && !mc.player.getMainHandItem().isEmpty()) {
                targetTradeItem = mc.player.getMainHandItem().getItem();
                MiscModules.chat("AutoTrade: selected item " + mc.player.getMainHandItem().getHoverName().getString());
            } else {
                MiscModules.chat("AutoTrade: hold the target item in your main hand before using .trade");
            }
            return true;
        }
        return false;
    }

    private static String onModifyCommand(String command) {
        if (!CHAT_HELPER.enabled() || !BETTER_CMDS.enabled() || command == null) {
            return command;
        }
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return command;
        String trimmed = command.trim();
        if (trimmed.equalsIgnoreCase("ah me")) {
            return "ah " + mc.player.getGameProfile().name();
        }
        for (String prefix : new String[]{"tpa ", "call "}) {
            if (trimmed.toLowerCase(Locale.ROOT).startsWith(prefix)) {
                String nick = trimmed.substring(prefix.length()).trim();
                for (var playerInfo : mc.getConnection() != null ? mc.getConnection().getOnlinePlayers() : List.<net.minecraft.client.multiplayer.PlayerInfo>of()) {
                    String name = playerInfo.getProfile().name();
                    if (FriendFeatures.isFriend(name) && name.toLowerCase(Locale.ROOT).startsWith(nick.toLowerCase(Locale.ROOT))) {
                        return prefix + name;
                    }
                }
            }
        }
        if (lastBalance > 1L && (trimmed.toLowerCase(Locale.ROOT).startsWith("pay ") || trimmed.toLowerCase(Locale.ROOT).startsWith("clan invest "))) {
            for (String kw : new String[]{" full", " max", " all"}) {
                if (trimmed.toLowerCase(Locale.ROOT).endsWith(kw)) {
                    return trimmed.substring(0, trimmed.length() - kw.length()) + " " + (lastBalance - 1L);
                }
            }
        }
        return command;
    }

    private static void onReceiveMessage(Component msg, boolean overlay) {
        if (msg == null) return;
        String plain = ChatFormatting.stripFormatting(msg.getString());
        if (plain == null || plain.isBlank()) return;

        Matcher bal = BALANCE_PATTERN.matcher(plain);
        if (bal.find()) {
            try {
                lastBalance = Long.parseLong(bal.group(1).replaceAll("[^0-9]", ""));
            } catch (NumberFormatException ignored) {
            }
        }

        if (!overlay) {
            if (AUTO_ACCEPT.enabled()) handleAutoAccept(plain);
            if (AUTO_AUTH.enabled()) handleAutoAuth(plain);
        }

        if (EXP_COLLECT.enabled() && FILL_WHEN_ACC.enabled() && expState != 0
            && (plain.contains("[✔] Успешный обмен") || plain.contains("[✘] Ошибка"))) {
            expState = 0;
            Minecraft mc = Minecraft.getInstance();
            if (mc.player != null && mc.screen != null) {
                mc.execute(() -> mc.player.closeContainer());
            }
        }
    }

    public static void onTitleText(Component text) {
        if (!AUTO_AUTH.enabled() || text == null) return;
        String plain = ChatFormatting.stripFormatting(text.getString());
        if (plain != null && !plain.isBlank()) {
            handleAutoAuth(plain);
        }
    }

    public static Component mergeChatLine(Component msg) {
        if (msg == null || !CHAT_HELPER.enabled() || !MERGE_MESSAGES.enabled()) {
            return msg;
        }
        String plain = ChatFormatting.stripFormatting(msg.getString());
        if (plain == null || plain.isBlank()) return msg;
        Minecraft mc = Minecraft.getInstance();
        if (mc.gui == null) return msg;
        String basePlain = stripCountSuffix(plain);
        List<GuiMessage> list = ((MiscChatMixin) mc.gui.getChat()).mardexx$allMessages();
        int count = MERGED_COUNTS.getOrDefault(basePlain, 1);
        boolean found = false;
        for (int i = 0; i < Math.min(list.size(), 16); i++) {
            String existing = ChatFormatting.stripFormatting(list.get(i).content().getString());
            if (existing != null && stripCountSuffix(existing).equals(basePlain)) {
                found = true;
                list.remove(i);
                break;
            }
        }
        if (found) {
            count++;
            MERGED_COUNTS.put(basePlain, count);
            ((MiscChatMixin) mc.gui.getChat()).mardexx$refreshTrimmedMessages();
            return msg.copy().append(Component.literal(" (x" + count + ")").withStyle(ChatFormatting.GRAY));
        }
        MERGED_COUNTS.put(basePlain, 1);
        return msg;
    }

    private static String stripCountSuffix(String text) {
        int idx = text.lastIndexOf(" (x");
        if (idx > 0 && text.endsWith(")")) {
            return text.substring(0, idx);
        }
        return text;
    }

    private static void handleAutoAccept(String plain) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.getConnection() == null) return;
        boolean friendsOnly = ACCEPT_FRIENDS_ONLY.enabled();

        if (ACCEPT_DUEL.enabled()) {
            for (Pattern p : DUEL_PATTERNS) {
                Matcher m = p.matcher(plain);
                if (m.find()) {
                    String sender = m.group(1);
                    if (!friendsOnly || FriendFeatures.isFriend(sender)) {
                        mc.getConnection().sendCommand("duel team accept " + sender);
                    }
                    return;
                }
            }
        }
        if (ACCEPT_CLAN.enabled() && plain.contains("приглашает Вас в клан")) {
            Matcher m = CLAN_PATTERN.matcher(plain);
            if (m.find()) {
                String sender = m.group(1);
                if (!friendsOnly || FriendFeatures.isFriend(sender)) {
                    mc.getConnection().sendCommand("clan accept " + sender);
                }
                return;
            }
        }
        if (TPA_PATTERN.matcher(plain).matches()) {
            boolean fromFriend = !friendsOnly;
            if (!fromFriend) {
                for (String token : plain.split(" ")) {
                    if (FriendFeatures.isFriend(token.replaceAll("[^A-Za-z0-9_]", ""))) {
                        fromFriend = true;
                        break;
                    }
                }
            }
            if (fromFriend) {
                mc.getConnection().sendCommand("tpaccept");
            }
        }
    }

    private static void handleAutoAuth(String plain) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.getConnection() == null) return;
        long now = Util.getMillis();
        if (now - lastAuthAtMs < 2500L) return;
        String low = plain.toLowerCase(Locale.ROOT);
        boolean register = low.contains("/reg") || low.contains("зарегистр") || low.contains("придумайте пароль");
        boolean login = low.contains("/login") || low.contains("/l ") || low.contains("войдите в игру") || low.contains("введите пароль") || low.contains("авториз");
        if (!register && !login) return;

        String server = mc.getCurrentServer() != null ? mc.getCurrentServer().ip : "localhost";
        String nick = mc.player.getGameProfile().name();
        String pass = getOrCreatePassword(server, nick);
        lastAuthAtMs = now;
        if (register) {
            mc.getConnection().sendCommand("reg " + pass + " " + pass);
        } else {
            mc.getConnection().sendCommand("l " + pass);
        }
    }

    private static Path authDir() {
        return FabricLoader.getInstance().getConfigDir().resolve("mardexx/autoauth");
    }

    private static String normalizeServer(String server) {
        return server.replaceAll("[\\\\/:*?\"<>|]", "_").replace("-", "");
    }

    private static String getOrCreatePassword(String server, String nick) {
        String cleanServer = normalizeServer(server);
        Path serverDir = authDir().resolve(cleanServer);
        Path serverFile = serverDir.resolve("AutoAuth.txt");
        try {
            Files.createDirectories(serverDir);
            if (Files.isRegularFile(serverFile)) {
                for (String line : Files.readAllLines(serverFile, StandardCharsets.UTF_8)) {
                    String normalized = line.replace("Username: ", "");
                    String[] parts = normalized.split(" Password: ", 2);
                    if (parts.length == 2 && parts[0].trim().equals(nick)) {
                        return parts[1].trim();
                    }
                }
            }
            Path legacyFile = authDir().resolve("passwords.txt");
            String legacyKey = server.replaceAll("[^A-Za-z0-9._-]", "_") + "_" + nick;
            if (Files.isRegularFile(legacyFile)) {
                for (String line : Files.readAllLines(legacyFile, StandardCharsets.UTF_8)) {
                    if (line.startsWith(legacyKey + "=")) {
                        return line.substring(legacyKey.length() + 1).trim();
                    }
                }
            }
            String pass = UUID.nameUUIDFromBytes((cleanServer + ":" + nick + ":mardexx").getBytes(StandardCharsets.UTF_8))
                .toString().replace("-", "").substring(0, 12);
            Files.writeString(serverFile, "Username: " + nick + " Password: " + pass + System.lineSeparator(), StandardCharsets.UTF_8,
                Files.exists(serverFile) ? java.nio.file.StandardOpenOption.APPEND : java.nio.file.StandardOpenOption.CREATE);
            MiscModules.chat("AutoAuth: password saved (" + pass + ")");
            NotificationHud.show(Component.literal("AutoAuth: password saved"), "A", 0xFF55FF55, 4000);
            return pass;
        } catch (IOException e) {
            return "Mardexx123";
        }
    }

    private static void tick(Minecraft mc) {
        if (mc.player == null || mc.level == null) return;

        if (CHAT_HELPER.enabled() && AUTO_EVENT_DELAY.enabled() && !eventDelayChecked && mc.getConnection() != null
            && Util.getMillis() - worldJoinedAtMs >= 1500L) {
            eventDelayChecked = true;
            if (!mc.isLocalServer()) {
                mc.getConnection().sendCommand("event delay");
            }
        }

        if (AUTO_LEAVE.enabled()) tickAutoLeave(mc);
        boolean tradeOn = AUTO_TRADE.enabled();
        if (tradeOn && !wasAutoTradeEnabled && targetTradeItem == null) {
            NotificationHud.show(Component.literal("Hold an item and enter .trade"), "T", 0xFFAAAAAA, 6000);
        }
        wasAutoTradeEnabled = tradeOn;
        if (tradeOn) tickAutoTrade(mc);
        if (AUTO_CLAN_UPGRADE.enabled()) tickAutoClanUpgrade(mc);
        if (EXP_COLLECT.enabled()) tickExpCollect(mc);
        if (AUTO_CREEPER_FARM.enabled() || FARM_BUILDER.enabled()) tickCreeperAndFarm(mc);
    }

    private static void tickAutoLeave(Minecraft mc) {
        boolean trigger = switch (LEAVE_REASON.value()) {
            case "Distance" -> {
                double r = LEAVE_DIST.number();
                yield !mc.level.getEntitiesOfClass(Player.class, mc.player.getBoundingBox().inflate(r),
                    p -> p != mc.player && p.isAlive() && !FriendFeatures.isFriend(p.getGameProfile().name())).isEmpty();
            }
            case "HP" -> mc.player.getHealth() + mc.player.getAbsorptionAmount() <= LEAVE_HP.number();
            case "Staff spectating" -> StaffOnline.hasSpectator();
            case "When PvP ends" -> {
                boolean pvp = FuntimeHelper.inPvp();
                if (pvp) {
                    wasInPvp = true;
                    pvpCooldownTicks = 0;
                    yield false;
                }
                yield wasInPvp && ++pvpCooldownTicks >= 10;
            }
            default -> false;
        };
        if (!trigger) return;

        wasInPvp = false;
        pvpCooldownTicks = 0;
        if (DISABLE_BARITONE.enabled() && mc.getConnection() != null && mc.player.isUsingItem()) {
            mc.player.stopUsingItem();
        }
        switch (LEAVE_TYPE.value()) {
            case "Home" -> sendCmd(mc, "home");
            case "Hub" -> sendCmd(mc, "hub");
            case "Spawn" -> sendCmd(mc, "spawn");
            default -> {
                if (mc.getConnection() != null) {
                    mc.getConnection().getConnection().disconnect(Component.literal("AutoLeave"));
                }
            }
        }
        if (AUTO_LEAVE.enabled()) AUTO_LEAVE.toggle();
    }

    private static void sendCmd(Minecraft mc, String cmd) {
        if (mc.getConnection() != null) mc.getConnection().sendCommand(cmd);
    }

    private static void tickAutoTrade(Minecraft mc) {
        if (!(mc.screen instanceof MerchantScreen) || !(mc.player.containerMenu instanceof MerchantMenu menu) || mc.gameMode == null) {
            return;
        }
        if (targetTradeItem == null) return;
        long now = Util.getMillis();
        if (now - lastTradeMs < 150L) return;

        var offers = menu.getOffers();
        for (int i = 0; i < offers.size(); i++) {
            var offer = offers.get(i);
            if (offer.isOutOfStock()) continue;
            if (offer.getResult().getItem() != targetTradeItem) continue;
            if (offer.getCostA().getItem() == Items.EMERALD && mc.player.getInventory().countItem(Items.EMERALD) < offer.getCostA().getCount()) {
                continue;
            }
            if (mc.getConnection() != null) {
                mc.getConnection().send(new ServerboundSelectTradePacket(i));
            }
            mc.gameMode.handleInventoryMouseClick(menu.containerId, 2, 0, ClickType.QUICK_MOVE, mc.player);
            lastTradeMs = now;
            break;
        }
    }

    private static void tickAutoClanUpgrade(Minecraft mc) {
        if (mc.gameMode == null) return;
        ItemStack main = mc.player.getMainHandItem();
        ItemStack off = mc.player.getOffhandItem();
        boolean hasDust = main.is(Items.GLOWSTONE_DUST) || off.is(Items.GLOWSTONE_DUST)
            || main.is(Items.NETHERITE_SCRAP) || off.is(Items.NETHERITE_SCRAP);
        if (!hasDust) {
            MiscModules.chat("No clan upgrade materials in hand.");
            if (AUTO_CLAN_UPGRADE.enabled()) AUTO_CLAN_UPGRADE.toggle();
            return;
        }
        long now = Util.getMillis();
        if (now - lastClanUpgradeMs < 120L) return;
        mc.player.setXRot(90.0f);
        HitResult hit = mc.player.pick(3.0, mc.getDeltaTracker().getGameTimeDeltaPartialTick(false), true);
        if (hit instanceof BlockHitResult bhr && !(mc.level.getBlockState(bhr.getBlockPos()).getBlock() instanceof CauldronBlock)) {
            mc.gameMode.useItemOn(mc.player, InteractionHand.MAIN_HAND, bhr);
            mc.player.swing(InteractionHand.MAIN_HAND);
            lastClanUpgradeMs = now;
        }
    }

    public static void onExperiencePacket(Minecraft mc, ClientboundSetExperiencePacket packet) {
        if (!EXP_COLLECT.enabled() || !FILL_WHEN_ACC.enabled() || mc.player == null || mc.getConnection() == null) {
            return;
        }
        long now = Util.getMillis();
        if (expState == 0 && now - expActionAtMs >= 3000L && packet.getExperienceLevel() >= 30
            && mc.player.getInventory().countItem(Items.GLASS_BOTTLE) > 0) {
            mc.getConnection().sendCommand("exp");
            expState = 1;
            expActionAtMs = now;
        }
    }

    private static void tickExpCollect(Minecraft mc) {
        if (!FILL_WHEN_ACC.enabled()) {
            expState = 0;
            return;
        }
        if (expState != 0 && Util.getMillis() - expActionAtMs > 5000L) {
            expState = 0;
        }
        if (mc.screen instanceof ContainerScreen && mc.player.containerMenu instanceof ChestMenu menu && expState >= 1) {
            String title = mc.screen.getTitle().getString();
            if (title.contains("Что вы хотите") || title.contains("Опыт") || expState == 2) {
                for (int i = 0; i < menu.slots.size(); i++) {
                    ItemStack st = menu.slots.get(i).getItem();
                    if (st.isEmpty() || mc.gameMode == null) continue;
                    String name = ChatFormatting.stripFormatting(st.getHoverName().getString());
                    if (name != null && (name.contains("Заполнить бутылку") || name.contains("30 ур") || name.contains("15 ур"))) {
                        mc.gameMode.handleInventoryMouseClick(menu.containerId, i, 0, ClickType.PICKUP, mc.player);
                        expActionAtMs = Util.getMillis();
                        if (name.contains("Заполнить бутылку")) {
                            expState = 2;
                        } else {
                            expState = 0;
                        }
                        break;
                    }
                }
            }
        }
    }

    public static void onOpenScreen(ClientboundOpenScreenPacket packet) {
        if (EXP_COLLECT.enabled() && FILL_WHEN_ACC.enabled() && packet.getTitle().getString().contains("Что вы хотите")) {
            expState = 1;
            expActionAtMs = Util.getMillis();
        }
    }

    private static void tickCreeperAndFarm(Minecraft mc) {
        if (mc.gameMode == null) return;
        AABB ground = mc.player.getBoundingBox().move(0, -0.05, 0);
        if (mc.level.noCollision(mc.player, ground) && mc.player.onGround()) {
            mc.player.jumpFromGround();
        }
        List<Creeper> creepers = mc.level.getEntitiesOfClass(Creeper.class, mc.player.getBoundingBox().inflate(6.0),
            c -> c.isAlive() && mc.player.distanceTo(c) <= 5.0f);
        if (creepers.isEmpty()) return;
        Creeper target = creepers.stream().min(Comparator.comparingDouble(mc.player::distanceToSqr)).orElse(null);
        if (target != null && mc.player.getAttackStrengthScale(0.5f) >= 0.9f && mc.player.fallDistance > 0.05f) {
            mc.gameMode.attack(mc.player, target);
            mc.player.swing(InteractionHand.MAIN_HAND);
        } else if (FARM_BUILDER.enabled() && target != null && mc.player.onGround() && mc.player.tickCount % 8 == 0) {
            ((MiscMinecraftAccess) mc).mardexx$startAttack();
        }
    }

    public static boolean isFarmScaffold(BlockPos pos, Minecraft mc) {
        return (AUTO_CREEPER_FARM.enabled() || FARM_BUILDER.enabled()) && mc.level != null
            && mc.level.getBlockState(pos).is(Blocks.SCAFFOLDING);
    }
}
