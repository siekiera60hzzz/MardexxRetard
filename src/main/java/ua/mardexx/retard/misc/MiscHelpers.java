package ua.mardexx.retard.misc;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket;
import net.minecraft.network.protocol.game.ClientboundLevelEventPacket;
import net.minecraft.network.protocol.game.ClientboundOpenScreenPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityDataPacket;
import net.minecraft.network.protocol.game.ClientboundTakeItemEntityPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerInputPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.throwableitemprojectile.AbstractThrownPotion;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.phys.Vec3;
import org.lwjgl.glfw.GLFW;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.friends.FriendFeatures;
import ua.mardexx.retard.player.InventoryUse;
import ua.mardexx.retard.player.mixin.HelperInputAccess;
import ua.mardexx.retard.ui.NotificationHud;
import ua.mardexx.retard.ui.VisualUi;

/**
 * Item/Elytra/Auction/Server helper & tracker Miscellaneous modules:
 * ElytraHelper, ItemHelper, AuctionHelper, ReallyWorldHelper, StreamerMode, UseTracker, PotionTracker.
 */
public final class MiscHelpers {
    // --- ElytraHelper ---
    private static final Modules.Entry ELYTRA = Modules.implement("ElytraHelper");
    private static final Modules.Option ELYTRA_SWAP_KEY = ELYTRA.key("swapKey", "Swap key", -1);
    private static final Modules.Option ELYTRA_REMOVE_LAND = ELYTRA.bool("removeElytraOnLand", "Remove elytra on landing", false);
    private static final Modules.Option ELYTRA_FW_KEY = ELYTRA.key("fireworkKey", "Firework key", -1);
    private static final Modules.Option ELYTRA_LEGIT = ELYTRA.bool("useLegit", "Legit use", false);
    private static final Modules.Option ELYTRA_TAKEOFF = ELYTRA.bool("autoTakeoff", "Auto takeoff", false);
    private static final Modules.Option ELYTRA_FW_TAKEOFF = ELYTRA.bool("autoFireworkOnTakeoff", "Auto-use firework on takeoff", false)
        .visibleWhen(ELYTRA_TAKEOFF::enabled);

    // --- ItemHelper ---
    private static final Modules.Entry ITEM_HELPER = Modules.implement("ItemHelper");
    private static final Modules.Option IH_CHORUS = ITEM_HELPER.key("chorus", "Chorus fruit", -1);
    private static final Modules.Option IH_GAPPLE = ITEM_HELPER.key("goldenApple", "Golden apple", -1);
    private static final Modules.Option IH_GCARROT = ITEM_HELPER.key("goldenCarrot", "Golden carrot", -1);
    private static final Modules.Option IH_EGAPPLE = ITEM_HELPER.key("enchantedGoldenApple", "Enchanted golden apple", -1);
    private static final Modules.Option IH_TRIDENT = ITEM_HELPER.key("trident", "Trident", -1);
    private static final Modules.Option IH_EXP = ITEM_HELPER.key("expBottle", "Bottle o' Enchanting", -1);
    private static final Modules.Option IH_SHIELD = ITEM_HELPER.key("shield", "Shield", -1);
    private static final Modules.Option IH_MILK = ITEM_HELPER.key("milk", "Milk", -1);
    private static final Modules.Option IH_HEAL_POT = ITEM_HELPER.key("healingPotion", "Potion of Healing", -1);
    private static final Modules.Option IH_JUMP_POT = ITEM_HELPER.key("jumpPotion", "Potion of Leaping", -1);
    private static final Modules.Option IH_HL_HEAL = ITEM_HELPER.bool("highlightHealingPotions", "Highlight healing potions", false);
    private static final Modules.Option IH_HL_HEAL_COL = ITEM_HELPER.color("healingPotionColor", "Healing potion highlight color", 0xFFFF2ACA)
        .visibleWhen(IH_HL_HEAL::enabled);
    private static final Modules.Option IH_HL_EGAPPLE = ITEM_HELPER.bool("highlightEnchantedApples", "Highlight enchanted golden apples", false);
    private static final Modules.Option IH_HL_EGAPPLE_COL = ITEM_HELPER.color("enchantedAppleColor", "Enchanted apple highlight color", 0xFFFFAC93)
        .visibleWhen(IH_HL_EGAPPLE::enabled);
    private static final Modules.Option IH_HL_GAPPLE = ITEM_HELPER.bool("highlightGoldenApples", "Highlight golden apples", false);
    private static final Modules.Option IH_HL_GAPPLE_COL = ITEM_HELPER.color("goldenAppleColor", "Golden apple highlight color", 0xFFE7EA56)
        .visibleWhen(IH_HL_GAPPLE::enabled);
    private static final Modules.Option IH_REDUCE_FOOD = ITEM_HELPER.bool("reduceFoodDelay", "Reduce eating delay", true);
    private static final Modules.Option IH_PICKED_UP = ITEM_HELPER.bool("highlightJustPickedUp", "Highlight recent pickups", true);
    private static final Modules.Option IH_SHOW_NBT = ITEM_HELPER.bool("showNbtTags", "Show item NBT on hover", false);

    // --- AuctionHelper ---
    private static final Modules.Entry AUCTION = Modules.implement("AuctionHelper");
    private static final Modules.Option AH_MODE = AUCTION.choice("mode", "Mode", "Funtime", "Funtime", "HolyWorld");
    private static final Modules.Option AH_COLOR = AUCTION.color("profitableColor", "Best deal color", 0xFF33FF77);
    private static final Modules.Option AH_COUNT = AUCTION.number("profitableItemsCount", "Number of best deals", 3.0, 1.0, 10.0, 1.0);
    private static final Modules.Option AH_SEARCH_KEY = AUCTION.key("openAuctionFromItemKey", "Open auction for held item", -1);
    private static final Modules.Option AH_SHOW_PRICE = AUCTION.bool("showItemPrice", "Show price per item", true);

    // --- ReallyWorldHelper ---
    private static final Modules.Entry RW_HELPER = Modules.implement("ReallyWorldHelper");
    private static final Modules.Option RW_AUTO_POINT = RW_HELPER.bool("autoPoint", "Auto waypoint", true);
    private static final Modules.Option RW_CLOSE_MENU = RW_HELPER.bool("closeServerMenu", "Close server menu", true);
    private static final Modules.Option RW_PICKUP_DONAT = RW_HELPER.bool("notifyPickupDonatItem", "Notify on premium item pickup", true);
    private static final Modules.Option RW_IGNORE_BOOSTERS = RW_HELPER.bool("ignoreActiveBoosters", "Ignore active boosters", true);
    private static final Modules.Option RW_LEGIT = RW_HELPER.bool("useLegit", "Legit use", false);
    private static final Modules.Option RW_TRAP = RW_HELPER.key("trap", "Trap key", -1);
    private static final Modules.Option RW_ANTI_ELYTRA = RW_HELPER.key("antiElytra", "Anti-elytra key", -1);

    // --- StreamerMode ---
    private static final Modules.Entry STREAMER = Modules.implement("StreamerMode");
    private static final Modules.Option SM_HIDE_FRIENDS = STREAMER.bool("hideFriends", "Hide friends", true);
    private static final Modules.Option SM_HIDE_SKINS = STREAMER.bool("hide.skins", "Skins", false).visibleWhen(() -> false);
    private static final Modules.Option SM_HIDE_LINKS = STREAMER.bool("hide.links", "Links", true).visibleWhen(() -> false);
    private static final Modules.Option SM_HIDE_FRAMES = STREAMER.bool("hide.itemFrames", "Item frames", false).visibleWhen(() -> false);
    @SuppressWarnings("unused")
    private static final Modules.Option SM_HIDE_GROUP = STREAMER.group("hide", "Hide", List.of(SM_HIDE_SKINS, SM_HIDE_LINKS, SM_HIDE_FRAMES));
    private static final Modules.Option SM_FT_MODE = STREAMER.bool("funtimeMode", "Override FunTime scoreboard", false);
    private static final Modules.Option SM_SPOOF_RANG = STREAMER.bool("funtimeSpoof.rang", "Rank", true).visibleWhen(() -> false);
    private static final Modules.Option SM_SPOOF_MONEY = STREAMER.bool("funtimeSpoof.money", "Coins", true).visibleWhen(() -> false);
    private static final Modules.Option SM_SPOOF_TOKENS = STREAMER.bool("funtimeSpoof.tokens", "Tokens", true).visibleWhen(() -> false);
    private static final Modules.Option SM_SPOOF_KILLS = STREAMER.bool("funtimeSpoof.kills", "Kills", false).visibleWhen(() -> false);
    private static final Modules.Option SM_SPOOF_DEATHS = STREAMER.bool("funtimeSpoof.deaths", "Deaths", false).visibleWhen(() -> false);
    private static final Modules.Option SM_SPOOF_REGIME = STREAMER.bool("funtimeSpoof.regime", "Mode", false).visibleWhen(() -> false);
    @SuppressWarnings("unused")
    private static final Modules.Option SM_SPOOF_GROUP = STREAMER.group("funtimeSpoof", "Fields to override",
        List.of(SM_SPOOF_RANG, SM_SPOOF_MONEY, SM_SPOOF_TOKENS, SM_SPOOF_KILLS, SM_SPOOF_DEATHS, SM_SPOOF_REGIME))
        .visibleWhen(SM_FT_MODE::enabled);

    // --- UseTracker & PotionTracker ---
    private static final Modules.Entry USE_TRACKER = Modules.implement("UseTracker");
    private static final Modules.Option UT_TOTEMS = USE_TRACKER.bool("totemPopTracker", "Track popped totems", true);

    private static final Modules.Entry POTION_TRACKER = Modules.implement("PotionTracker");
    private static final Modules.Option PT_IGNORE_SELF = POTION_TRACKER.bool("ignoreSelf", "Ignore self", true);
    private static final Modules.Option PT_IGNORE_DEFAULT = POTION_TRACKER.bool("ignoreDefaultSplashPotions", "Ignore regular potions", true);
    private static final Modules.Option PT_FT_BYPASS = POTION_TRACKER.bool("funtimeBypass", "FunTime bypass", true);

    private record CachedPotion(Vec3 pos, ItemStack stack, long seenMs) {}

    private static final Pattern LINK_PATTERN = Pattern.compile("(?i)\\b(?:https?|ftp)://\\S+|\\b[\\w.-]+\\.[a-z]{2,}(?:/\\S*)?");
    private static final Pattern COORD_PATTERN = Pattern.compile("(-?\\d{2,5})\\s+(-?\\d{1,3})\\s+(-?\\d{2,5})");
    private static final Pattern PRICE_PATTERN = Pattern.compile("(?:цена|стоимость|\\$)[\\s:=$]*([\\d\\s,.]+)\\s*([kкmм]?)", Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);
    private static final Pattern TRAILING_PRICE_PATTERN = Pattern.compile("([\\d][\\d\\s,.]*)\\s*(?:\\$|монет)", Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);
    private static final Set<Integer> JUST_PICKED_SLOTS = new HashSet<>();
    private static final Map<Integer, String> LAST_USING_ITEM = new HashMap<>();
    private static final Map<Integer, CachedPotion> RECENT_THROWN_POTIONS = new HashMap<>();
    private static final Set<Integer> PROFITABLE_SLOTS = new HashSet<>();

    private static Item lastChestplate = Items.DIAMOND_CHESTPLATE;
    private static boolean wasGliding;
    private static int takeoffStage;
    private static long lastFwTakeoffMs;
    private static long lastPickupPacketMs;
    private static boolean auctionDirty;

    private MiscHelpers() {}

    public static void init() {
        ClientPlayConnectionEvents.DISCONNECT.register((handler, mc) -> {
            JUST_PICKED_SLOTS.clear();
            LAST_USING_ITEM.clear();
            RECENT_THROWN_POTIONS.clear();
            PROFITABLE_SLOTS.clear();
            wasGliding = false;
            takeoffStage = 0;
            auctionDirty = false;
            lastPickupPacketMs = 0L;
        });

        ClientTickEvents.END_CLIENT_TICK.register(MiscHelpers::tick);
        ClientReceiveMessageEvents.MODIFY_GAME.register((msg, overlay) -> filterIncoming(msg, overlay));
        ClientReceiveMessageEvents.ALLOW_GAME.register((msg, overlay) -> allowIncomingGame(msg));
        ItemTooltipCallback.EVENT.register(MiscHelpers::onTooltip);
    }

    public static void markAuctionDirty() {
        auctionDirty = true;
    }

    private static void tick(Minecraft mc) {
        if (mc.player == null || mc.level == null) return;

        tickElytra(mc);
        tickUseTracker(mc);
        tickThrownPotions(mc);
        if (AUCTION.enabled() && mc.screen instanceof ContainerScreen cs) {
            if (auctionDirty) {
                recomputeAuctionLots(cs);
                auctionDirty = false;
            }
        } else {
            PROFITABLE_SLOTS.clear();
            auctionDirty = false;
        }
    }

    private static void tickThrownPotions(Minecraft mc) {
        if (!POTION_TRACKER.enabled()) {
            RECENT_THROWN_POTIONS.clear();
            return;
        }
        long now = Util.getMillis();
        RECENT_THROWN_POTIONS.values().removeIf(c -> now - c.seenMs() > 1500L);
        for (AbstractThrownPotion pot : mc.level.getEntitiesOfClass(AbstractThrownPotion.class, mc.player.getBoundingBox().inflate(48.0))) {
            ItemStack st = pot.getItem();
            if (!st.isEmpty()) {
                RECENT_THROWN_POTIONS.put(pot.getId(), new CachedPotion(pot.position(), st.copy(), now));
            }
        }
    }

    private static void tickElytra(Minecraft mc) {
        if (!ELYTRA.enabled() || mc.gameMode == null) {
            wasGliding = false;
            takeoffStage = 0;
            return;
        }
        ItemStack chest = mc.player.getItemBySlot(EquipmentSlot.CHEST);
        boolean wearingElytra = chest.is(Items.ELYTRA);
        if (!chest.isEmpty() && isChestplate(chest)) {
            lastChestplate = chest.getItem();
        }

        boolean gliding = mc.player.isFallFlying();
        if (ELYTRA_REMOVE_LAND.enabled() && wasGliding && !gliding && mc.player.onGround() && wearingElytra) {
            swapElytraAndChest(mc);
        }
        wasGliding = gliding;

        if (ELYTRA_TAKEOFF.enabled() && wearingElytra && !gliding) {
            if (mc.player.onGround()) {
                mc.player.jumpFromGround();
                takeoffStage = 1;
            } else if (takeoffStage == 1 && mc.player.getDeltaMovement().y < 0.35 && mc.getConnection() != null) {
                mc.player.startFallFlying();
                mc.getConnection().send(new ServerboundPlayerCommandPacket(mc.player, ServerboundPlayerCommandPacket.Action.START_FALL_FLYING));
                takeoffStage = 2;
                if (ELYTRA_FW_TAKEOFF.enabled() && Util.getMillis() - lastFwTakeoffMs > 800L) {
                    InventoryUse.use(mc, st -> st.is(Items.FIREWORK_ROCKET), ELYTRA_LEGIT.enabled(), null);
                    lastFwTakeoffMs = Util.getMillis();
                }
            }
        } else {
            takeoffStage = 0;
        }
    }

    public static boolean onInput(Minecraft mc, int code, int action) {
        if (action != GLFW.GLFW_PRESS || code < 0 || mc.player == null || mc.level == null) return false;
        if (mc.screen == null) {
            if (ELYTRA.enabled()) {
                if (code == (int) ELYTRA_SWAP_KEY.number()) {
                    return swapElytraAndChest(mc);
                }
                if (code == (int) ELYTRA_FW_KEY.number() && mc.player.isFallFlying()) {
                    return InventoryUse.use(mc, st -> st.is(Items.FIREWORK_ROCKET), ELYTRA_LEGIT.enabled(), null);
                }
            }
            if (ITEM_HELPER.enabled() && handleItemBind(mc, code)) {
                return true;
            }
            if (AUCTION.enabled() && code == (int) AH_SEARCH_KEY.number() && !mc.player.getMainHandItem().isEmpty() && mc.getConnection() != null) {
                String clean = ChatFormatting.stripFormatting(mc.player.getMainHandItem().getHoverName().getString());
                if (clean != null && !clean.isBlank()) {
                    mc.getConnection().sendCommand("ah search " + clean.replaceAll("[^\\p{L}0-9 ]", "").trim());
                    return true;
                }
            }
            if (RW_HELPER.enabled() && mc.getConnection() != null) {
                if (code == (int) RW_TRAP.number()) {
                    return InventoryUse.use(mc, st -> isRwItem(st, "trap", "трапк") || st.is(Items.OBSIDIAN), RW_LEGIT.enabled(), null);
                }
                if (code == (int) RW_ANTI_ELYTRA.number()) {
                    return InventoryUse.use(mc, st -> isRwItem(st, "anti_elytra", "анти-элитр"), RW_LEGIT.enabled(), () -> releaseSneak(mc));
                }
            }
        }
        return false;
    }

    private static boolean handleItemBind(Minecraft mc, int code) {
        if (code == (int) IH_CHORUS.number()) return InventoryUse.use(mc, st -> st.is(Items.CHORUS_FRUIT), false, null);
        if (code == (int) IH_GAPPLE.number()) return InventoryUse.use(mc, st -> st.is(Items.GOLDEN_APPLE), false, null);
        if (code == (int) IH_GCARROT.number()) return InventoryUse.use(mc, st -> st.is(Items.GOLDEN_CARROT), false, null);
        if (code == (int) IH_EGAPPLE.number()) return InventoryUse.use(mc, st -> st.is(Items.ENCHANTED_GOLDEN_APPLE), false, null);
        if (code == (int) IH_TRIDENT.number()) return InventoryUse.use(mc, st -> st.is(Items.TRIDENT), false, null);
        if (code == (int) IH_EXP.number()) return InventoryUse.use(mc, st -> st.is(Items.EXPERIENCE_BOTTLE), false, null);
        if (code == (int) IH_SHIELD.number()) return InventoryUse.use(mc, st -> st.is(Items.SHIELD), false, null);
        if (code == (int) IH_MILK.number()) return InventoryUse.use(mc, st -> st.is(Items.MILK_BUCKET), false, null);
        if (code == (int) IH_HEAL_POT.number()) return InventoryUse.use(mc, MiscHelpers::isHealingPotion, false, null);
        if (code == (int) IH_JUMP_POT.number()) return InventoryUse.use(mc, MiscHelpers::isJumpPotion, false, null);
        return false;
    }

    private static boolean swapElytraAndChest(Minecraft mc) {
        if (mc.player == null || mc.gameMode == null) return false;
        ItemStack current = mc.player.getItemBySlot(EquipmentSlot.CHEST);
        boolean wearingElytra = current.is(Items.ELYTRA);
        int targetInvSlot = -1;
        for (int i = 0; i < 36; i++) {
            ItemStack st = mc.player.getInventory().getItem(i);
            if (wearingElytra) {
                if (isChestplate(st)) {
                    if (st.getItem() == lastChestplate || targetInvSlot < 0) targetInvSlot = i;
                }
            } else if (st.is(Items.ELYTRA)) {
                targetInvSlot = i;
                break;
            }
        }
        if (targetInvSlot < 0) return false;
        int menuSlot = targetInvSlot < 9 ? targetInvSlot + 36 : targetInvSlot;
        int cid = mc.player.inventoryMenu.containerId;
        mc.gameMode.handleInventoryMouseClick(cid, menuSlot, 0, ClickType.PICKUP, mc.player);
        mc.gameMode.handleInventoryMouseClick(cid, 6, 0, ClickType.PICKUP, mc.player);
        mc.gameMode.handleInventoryMouseClick(cid, menuSlot, 0, ClickType.PICKUP, mc.player);
        return true;
    }

    private static boolean isChestplate(ItemStack stack) {
        if (stack.isEmpty() || stack.is(Items.ELYTRA)) return false;
        var eq = stack.get(DataComponents.EQUIPPABLE);
        return eq != null && eq.slot() == EquipmentSlot.CHEST;
    }

    private static void releaseSneak(Minecraft mc) {
        if (mc.player != null && mc.player.isShiftKeyDown()) {
            mc.player.setShiftKeyDown(false);
            if (mc.getConnection() != null) {
                Input ki = mc.player.input.keyPresses;
                Input updated = new Input(ki.forward(), ki.backward(), ki.left(), ki.right(), ki.jump(), false, ki.sprint());
                mc.player.input.keyPresses = updated;
                ((HelperInputAccess) mc.player).mardexx$lastSentInput(updated);
                mc.getConnection().send(new ServerboundPlayerInputPacket(updated));
            }
        }
    }

    private static boolean isHealingPotion(ItemStack st) {
        if (!st.is(Items.SPLASH_POTION) && !st.is(Items.POTION) && !st.is(Items.LINGERING_POTION)) return false;
        PotionContents pc = st.get(DataComponents.POTION_CONTENTS);
        if (pc != null) {
            for (MobEffectInstance inst : pc.getAllEffects()) {
                if (inst.getEffect().is(MobEffects.INSTANT_HEALTH)) {
                    return true;
                }
            }
        }
        String name = st.getHoverName().getString().toLowerCase(Locale.ROOT);
        return name.contains("исцел") || name.contains("healing");
    }

    private static boolean isJumpPotion(ItemStack st) {
        if (!st.is(Items.SPLASH_POTION) && !st.is(Items.POTION) && !st.is(Items.LINGERING_POTION)) return false;
        PotionContents pc = st.get(DataComponents.POTION_CONTENTS);
        if (pc != null) {
            for (MobEffectInstance inst : pc.getAllEffects()) {
                if (inst.getEffect().is(MobEffects.JUMP_BOOST)) {
                    return true;
                }
            }
        }
        String name = st.getHoverName().getString().toLowerCase(Locale.ROOT);
        return name.contains("прыг") || name.contains("jump") || name.contains("leaping");
    }

    public static int modifyFoodCooldown(Identifier group, int duration) {
        if (!ITEM_HELPER.enabled() || !IH_REDUCE_FOOD.enabled() || duration <= 60 || group == null) {
            return duration;
        }
        Item item = BuiltInRegistries.ITEM.getOptional(group).orElse(Items.AIR);
        if (item.components().has(DataComponents.FOOD) && item != Items.CHORUS_FRUIT) {
            return Math.max(0, duration - 30);
        }
        return duration;
    }

    public static void renderSlotHighlight(GuiGraphics g, ItemStack stack, int x, int y, int slotId, boolean container) {
        if (stack.isEmpty()) return;
        if (ITEM_HELPER.enabled()) {
            int pulse = (int) (55.0 + 180.0 * (0.5 + 0.5 * Math.sin(Util.getMillis() / 160.0)));
            if (IH_HL_HEAL.enabled() && isHealingPotion(stack)) {
                g.fill(x, y, x + 16, y + 16, VisualUi.withAlpha(IH_HL_HEAL_COL.argb(), pulse));
            } else if (IH_HL_EGAPPLE.enabled() && stack.is(Items.ENCHANTED_GOLDEN_APPLE)) {
                g.fill(x, y, x + 16, y + 16, VisualUi.withAlpha(IH_HL_EGAPPLE_COL.argb(), pulse));
            } else if (IH_HL_GAPPLE.enabled() && stack.is(Items.GOLDEN_APPLE)) {
                g.fill(x, y, x + 16, y + 16, VisualUi.withAlpha(IH_HL_GAPPLE_COL.argb(), pulse));
            }
        }
        if (container && AUCTION.enabled() && PROFITABLE_SLOTS.contains(slotId)) {
            int pulse = (int) (55.0 + 180.0 * (0.5 + 0.5 * Math.sin(Util.getMillis() / 160.0)));
            g.fill(x, y, x + 16, y + 16, VisualUi.withAlpha(AH_COLOR.argb(), pulse));
        }
    }

    public static void renderSlotOverlay(GuiGraphics g, ItemStack stack, int x, int y, int slotId) {
        if (stack.isEmpty() || !ITEM_HELPER.enabled() || !IH_PICKED_UP.enabled() || !JUST_PICKED_SLOTS.contains(slotId)) {
            return;
        }
        float dy = (float) Math.sin(Util.getMillis() / 250.0);
        g.drawString(Minecraft.getInstance().font, "★", x + 1, (int) (y + dy), 0xFFFFFF55, true);
    }

    public static void onSlotHovered(Slot slot) {
        if (slot != null) JUST_PICKED_SLOTS.remove(slot.index);
    }

    public static void onContainerSetSlot(Minecraft mc, ClientboundContainerSetSlotPacket packet) {
        if (!ITEM_HELPER.enabled() || !IH_PICKED_UP.enabled() || mc.player == null) return;
        if (packet.getContainerId() == 0 && !packet.getItem().isEmpty()
            && Util.getMillis() - lastPickupPacketMs <= 600L) {
            JUST_PICKED_SLOTS.add(packet.getSlot());
        }
    }

    private static void recomputeAuctionLots(ContainerScreen screen) {
        PROFITABLE_SLOTS.clear();
        String title = screen.getTitle().getString().toLowerCase(Locale.ROOT);
        if (!title.contains("аукцион") && !title.contains("auction") && !title.contains("маркет")) return;
        String mode = AH_MODE.value();
        record Lot(int index, double unitPrice) {}
        List<Lot> lots = new ArrayList<>();
        AbstractContainerMenu menu = screen.getMenu();
        int maxSlots = Math.min(45, menu.slots.size());
        for (int i = 0; i < maxSlots; i++) {
            ItemStack st = menu.slots.get(i).getItem();
            if (st.isEmpty()) continue;
            long price = parsePrice(st, mode);
            if (price > 0L) {
                lots.add(new Lot(menu.slots.get(i).index, price / (double) Math.max(1, st.getCount())));
            }
        }
        lots.stream().sorted(Comparator.comparingDouble(Lot::unitPrice)).limit(Math.max(1, (int) AH_COUNT.number()))
            .forEach(l -> PROFITABLE_SLOTS.add(l.index()));
    }

    static long parsePrice(ItemStack stack, String mode) {
        ItemLore lore = stack.get(DataComponents.LORE);
        if (lore == null) return -1L;
        for (Component line : lore.lines()) {
            String raw = ChatFormatting.stripFormatting(line.getString());
            if (raw == null || raw.isBlank()) continue;
            String low = raw.toLowerCase(Locale.ROOT);
            if (low.contains("истека") || low.contains("осталось") || low.contains("время") || low.contains("продавец")) {
                continue;
            }
            Matcher m = PRICE_PATTERN.matcher(raw);
            if (m.find()) {
                long val = parseNumericToken(m.group(1), m.group(2));
                if (val > 0L) return val;
            }
            if ("HolyWorld".equals(mode) || raw.contains("$") || low.contains("монет") || low.contains("coin")) {
                Matcher tm = TRAILING_PRICE_PATTERN.matcher(raw);
                if (tm.find()) {
                    long val = parseNumericToken(tm.group(1), "");
                    if (val > 0L) return val;
                }
            }
        }
        return -1L;
    }

    private static long parseNumericToken(String rawNum, String suffix) {
        if (suffix == null || suffix.isEmpty()) {
            String digits = rawNum.replaceAll("[^0-9]", "");
            if (digits.isEmpty()) return -1L;
            try {
                return Long.parseLong(digits);
            } catch (NumberFormatException e) {
                return -1L;
            }
        }
        String clean = rawNum.replace(" ", "").replace(",", ".");
        try {
            double parsed = Double.parseDouble(clean);
            double mult = switch (suffix.toLowerCase(Locale.ROOT)) {
                case "k", "к" -> 1_000.0;
                case "m", "м" -> 1_000_000.0;
                default -> 1.0;
            };
            return Math.round(parsed * mult);
        } catch (NumberFormatException e) {
            return -1L;
        }
    }

    private static void onTooltip(ItemStack stack, net.minecraft.world.item.Item.TooltipContext ctx, TooltipFlag flag, List<Component> lines) {
        if (AUCTION.enabled() && AH_SHOW_PRICE.enabled() && AH_MODE.value().equals("Funtime") && stack.getCount() > 1) {
            long price = parsePrice(stack, "Funtime");
            if (price > 0L) {
                DecimalFormat df = new DecimalFormat("###,###", DecimalFormatSymbols.getInstance(Locale.US));
                lines.add(Component.literal("$ Each $" + df.format(Math.round(price / (double) stack.getCount() / 10.0) * 10L))
                    .withStyle(ChatFormatting.GREEN));
            }
        }
        if (ITEM_HELPER.enabled() && IH_SHOW_NBT.enabled() && !stack.isEmpty()) {
            var custom = stack.get(DataComponents.CUSTOM_DATA);
            if (custom != null && !custom.isEmpty()) {
                lines.add(Component.literal("NBT: " + custom.copyTag()).withStyle(ChatFormatting.DARK_GRAY));
            }
            int added = 0;
            for (var comp : stack.getComponents()) {
                if (comp.type() == DataComponents.CUSTOM_DATA) continue;
                Identifier key = BuiltInRegistries.DATA_COMPONENT_TYPE.getKey(comp.type());
                String name = key != null ? key.getPath() : comp.type().toString();
                if (name.equals("attribute_modifiers") || name.equals("max_stack_size") || name.equals("rarity") || name.equals("repair_cost")) {
                    continue;
                }
                String val = String.valueOf(comp.value());
                if (val.length() > 64) val = val.substring(0, 61) + "...";
                lines.add(Component.literal("[" + name + "] " + val).withStyle(ChatFormatting.DARK_GRAY));
                if (++added >= 6) break;
            }
        }
    }

    public static void onTakeItemEntity(Minecraft mc, ClientboundTakeItemEntityPacket packet) {
        if (mc.player == null || mc.level == null || packet.getPlayerId() != mc.player.getId()) return;
        lastPickupPacketMs = Util.getMillis();
        Entity e = mc.level.getEntity(packet.getItemId());
        if (!(e instanceof ItemEntity ie)) return;
        ItemStack picked = ie.getItem();
        if (ITEM_HELPER.enabled() && IH_PICKED_UP.enabled()) {
            int slot = mc.player.getInventory().findSlotMatchingItem(picked);
            if (slot >= 0) JUST_PICKED_SLOTS.add(slot < 9 ? slot + 36 : slot);
        }
        if (RW_HELPER.enabled() && RW_PICKUP_DONAT.enabled() && (hasStringKey(picked, "rw_item", "id") || hasStringKey(picked, "rw_unicitem", ""))) {
            NotificationHud.show(Component.literal("Premium item picked up: ").append(picked.getHoverName()), "H", 0xFFFFAA00, 5000);
        }
    }

    public static void onOpenScreen(Minecraft mc, ClientboundOpenScreenPacket packet) {
        if (!RW_HELPER.enabled() || !RW_CLOSE_MENU.enabled()) return;
        String t = packet.getTitle().getString().toLowerCase(Locale.ROOT);
        if (t.contains("меню сервера") && mc.player != null) {
            mc.player.closeContainer();
        }
    }

    private static boolean isRwItem(ItemStack stack, String key, String ruHint) {
        if (hasStringKey(stack, "rw_unicitem", key) || hasStringKey(stack, "rw_item", key)) {
            return true;
        }
        String name = ChatFormatting.stripFormatting(stack.getHoverName().getString());
        return name != null && name.toLowerCase(Locale.ROOT).contains(ruHint);
    }

    private static boolean hasStringKey(ItemStack stack, String prefix, String key) {
        var custom = stack.get(DataComponents.CUSTOM_DATA);
        if (custom == null) return false;
        String nbt = custom.copyTag().toString();
        return nbt.contains(prefix) && (key.isEmpty() || nbt.contains(key));
    }

    private static boolean allowIncomingGame(Component msg) {
        if (RW_HELPER.enabled() && RW_IGNORE_BOOSTERS.enabled() && msg != null) {
            String plain = ChatFormatting.stripFormatting(msg.getString());
            if (plain != null && plain.contains("Активные бустеры")) return false;
        }
        return true;
    }

    private static Component filterIncoming(Component msg, boolean overlay) {
        if (msg == null) return null;
        String plain = ChatFormatting.stripFormatting(msg.getString());
        if (!overlay && RW_HELPER.enabled() && RW_AUTO_POINT.enabled() && plain != null) {
            Matcher m = COORD_PATTERN.matcher(plain);
            if (m.find() && plain.toLowerCase(Locale.ROOT).contains("коорд")) {
                int x = Integer.parseInt(m.group(1));
                int y = Integer.parseInt(m.group(2));
                int z = Integer.parseInt(m.group(3));
                MiscModules.setPartyPoint(new Vec3(x + 0.5, y, z + 0.5), "RW waypoint set: " + x + " " + y + " " + z);
            }
        }
        return overlay ? protectComponent(msg) : msg;
    }

    public static boolean isProtectedName(String name) {
        if (!STREAMER.enabled() || name == null || name.isBlank()) return false;
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null && name.equalsIgnoreCase(mc.player.getGameProfile().name())) return true;
        return SM_HIDE_FRIENDS.enabled() && FriendFeatures.isFriend(name);
    }

    public static Component protectTabName(PlayerInfo info, Component current) {
        if (!STREAMER.enabled()) return current;
        if (info != null && isProtectedName(info.getProfile().name())) {
            return Component.literal("Protected").withStyle(ChatFormatting.GRAY);
        }
        return protectComponent(current);
    }

    public static Component protectComponent(Component input) {
        if (!STREAMER.enabled() || input == null) return input;
        Minecraft mc = Minecraft.getInstance();
        String s = input.getString();
        String updated = s;
        if (mc.player != null) {
            String selfName = mc.player.getGameProfile().name();
            if (selfName != null && !selfName.isEmpty() && updated.contains(selfName)) {
                updated = updated.replace(selfName, "Protected");
            }
        }
        if (SM_HIDE_FRIENDS.enabled()) {
            for (String friend : FriendFeatures.friendNames()) {
                if (friend != null && !friend.isEmpty() && updated.contains(friend)) {
                    updated = updated.replace(friend, "Protected");
                }
            }
        }
        if (SM_HIDE_LINKS.enabled()) {
            updated = LINK_PATTERN.matcher(updated).replaceAll("[Hidden Link]");
        }
        return updated.equals(s) ? input : Component.literal(updated);
    }

    public static MutableComponent spoofScoreboardLine(MutableComponent line) {
        if (!STREAMER.enabled() || line == null) {
            return line;
        }
        String raw = line.getString();
        String stripped = ChatFormatting.stripFormatting(raw);
        if (stripped != null && SM_FT_MODE.enabled()) {
            String low = stripped.toLowerCase(Locale.ROOT);
            if (SM_SPOOF_RANG.enabled() && (low.contains("ранг") || low.contains("rank"))) {
                return Component.literal("┃ Rank: ").withStyle(ChatFormatting.GRAY).append(Component.literal("Protected").withStyle(ChatFormatting.RED));
            }
            if (SM_SPOOF_MONEY.enabled() && (low.contains("монет") || low.contains("баланс") || low.contains("money") || low.contains("coins"))) {
                return Component.literal("┃ Coins: ").withStyle(ChatFormatting.GRAY).append(Component.literal("0$").withStyle(ChatFormatting.GOLD));
            }
            if (SM_SPOOF_TOKENS.enabled() && (low.contains("токен") || low.contains("token"))) {
                return Component.literal("┃ Tokens: ").withStyle(ChatFormatting.GRAY).append(Component.literal("0").withStyle(ChatFormatting.AQUA));
            }
            if (SM_SPOOF_KILLS.enabled() && (low.contains("убийств") || low.contains("kills"))) {
                return Component.literal("┃ Kills: ").withStyle(ChatFormatting.GRAY).append(Component.literal("0").withStyle(ChatFormatting.RED));
            }
            if (SM_SPOOF_DEATHS.enabled() && (low.contains("смерт") || low.contains("deaths"))) {
                return Component.literal("┃ Deaths: ").withStyle(ChatFormatting.GRAY).append(Component.literal("0").withStyle(ChatFormatting.RED));
            }
            if (SM_SPOOF_REGIME.enabled() && (low.contains("режим") || low.contains("анархи") || low.contains("mode"))) {
                return Component.literal("┃ Mode: ").withStyle(ChatFormatting.GRAY).append(Component.literal("Protected").withStyle(ChatFormatting.GREEN));
            }
        }
        Component masked = protectComponent(line);
        return masked == line ? line : masked.copy();
    }

    public static boolean hideItemFrames() {
        return STREAMER.enabled() && SM_HIDE_FRAMES.enabled();
    }

    public static boolean hideSkins() {
        return STREAMER.enabled() && SM_HIDE_SKINS.enabled();
    }

    public static void onTotemPop(Minecraft mc, Entity entity) {
        if (!USE_TRACKER.enabled() || !UT_TOTEMS.enabled() || mc.player == null || entity == mc.player || !(entity instanceof LivingEntity living)) {
            return;
        }
        boolean enchanted = living.getMainHandItem().is(Items.TOTEM_OF_UNDYING)
            ? living.getMainHandItem().isEnchanted()
            : living.getOffhandItem().isEnchanted();
        Component msg = Component.literal(living.getName().getString() + " popped a totem belonging to ")
            .withStyle(ChatFormatting.GRAY)
            .append(Component.literal("●").withStyle(enchanted ? ChatFormatting.GREEN : ChatFormatting.RED));
        mc.gui.getChat().addMessage(msg);
        NotificationHud.show(msg, "K", enchanted ? 0xFF55FF55 : 0xFFFF5555, 2000);
    }

    public static void onEntityData(Minecraft mc, ClientboundSetEntityDataPacket packet) {
        if (!USE_TRACKER.enabled() || mc.level == null || mc.player == null) return;
        Entity e = mc.level.getEntity(packet.id());
        if (e instanceof Player p && p != mc.player) {
            recordPlayerUse(mc, p);
        }
    }

    private static void tickUseTracker(Minecraft mc) {
        if (!USE_TRACKER.enabled()) {
            LAST_USING_ITEM.clear();
            return;
        }
        for (Player p : mc.level.players()) {
            if (p == mc.player) continue;
            recordPlayerUse(mc, p);
        }
    }

    private static void recordPlayerUse(Minecraft mc, Player p) {
        if (p.isUsingItem() && !p.getUseItem().isEmpty()) {
            LAST_USING_ITEM.put(p.getId(), p.getUseItem().getHoverName().getString());
        } else {
            String used = LAST_USING_ITEM.remove(p.getId());
            if (used != null) {
                Component msg = Component.literal(p.getName().getString() + " used " + used).withStyle(ChatFormatting.GRAY);
                mc.gui.getChat().addMessage(msg);
                NotificationHud.show(msg, "J", 0xFFFFFF55, 2000);
            }
        }
    }

    public static void onPotionLevelEvent(Minecraft mc, ClientboundLevelEventPacket packet) {
        if (!POTION_TRACKER.enabled() || mc.level == null || mc.player == null
            || (packet.getType() != 2002 && packet.getType() != 2007)) {
            return;
        }
        BlockPos bp = packet.getPos();
        Vec3 pos = Vec3.atCenterOf(bp);
        List<LivingEntity> hit = mc.level.getEntitiesOfClass(LivingEntity.class,
            new net.minecraft.world.phys.AABB(pos.x - 4, pos.y - 2, pos.z - 4, pos.x + 4, pos.y + 2, pos.z + 4),
            e -> !(PT_IGNORE_SELF.enabled() && e == mc.player) && e.isAlive());
        if (hit.isEmpty()) return;

        ItemStack potionStack = findMatchedPotionStack(pos, packet.getData());
        PotionContents contents = potionStack != null ? potionStack.get(DataComponents.POTION_CONTENTS) : null;
        if (PT_IGNORE_DEFAULT.enabled() && !PT_FT_BYPASS.enabled() && contents == null && packet.getData() == 0) {
            return;
        }
        for (LivingEntity target : hit) {
            double dist = Math.sqrt(target.distanceToSqr(pos));
            if (dist > 4.0) continue;
            double scale = target == mc.player ? 1.0 : Math.max(0.05, 1.0 - dist / 4.0);
            int pct = Mth.clamp((int) Math.round(scale * 100.0), 1, 100);
            MutableComponent msg = Component.literal("Potion hit " + target.getName().getString() + " ")
                .withStyle(ChatFormatting.GRAY)
                .append(Component.literal(pct + "%").withStyle(pct >= 70 ? ChatFormatting.GREEN : pct >= 40 ? ChatFormatting.YELLOW : ChatFormatting.RED));
            if (contents != null) {
                for (MobEffectInstance inst : contents.getAllEffects()) {
                    int scaledTicks = Math.max(1, (int) Math.round(scale * inst.getDuration()));
                    int sec = scaledTicks / 20;
                    String time = String.format(Locale.ROOT, "%d:%02d", sec / 60, sec % 60);
                    String lvl = inst.getAmplifier() > 0 ? " " + (inst.getAmplifier() + 1) : "";
                    msg.append(Component.literal("\n● ").withStyle(ChatFormatting.DARK_GRAY))
                        .append(inst.getEffect().value().getDisplayName().copy().withStyle(ChatFormatting.RED))
                        .append(Component.literal(lvl + " " + time).withStyle(ChatFormatting.GRAY));
                }
            }
            mc.gui.getChat().addMessage(msg);
            NotificationHud.show(Component.literal(target.getName().getString() + " +" + pct + "%"), "P", 0xFFAA55FF, 3000);
        }
    }

    private static ItemStack findMatchedPotionStack(Vec3 pos, int colorRgb) {
        ItemStack best = null;
        double bestDistSq = 9.0;
        for (CachedPotion cached : RECENT_THROWN_POTIONS.values()) {
            double d = cached.pos().distanceToSqr(pos);
            if (d < bestDistSq) {
                bestDistSq = d;
                best = cached.stack();
            }
        }
        if (best != null) return best;
        if (!PT_FT_BYPASS.enabled() && colorRgb == 0) return null;
        int cr = (colorRgb >> 16) & 255;
        int cg = (colorRgb >> 8) & 255;
        int cb = colorRgb & 255;
        for (Holder.Reference<Potion> ref : BuiltInRegistries.POTION.listElements().toList()) {
            PotionContents pc = new PotionContents(ref);
            if (!pc.getAllEffects().iterator().hasNext()) continue;
            int col = pc.getColor();
            if (Math.abs(((col >> 16) & 255) - cr) <= 20
                && Math.abs(((col >> 8) & 255) - cg) <= 20
                && Math.abs((col & 255) - cb) <= 20) {
                ItemStack stack = new ItemStack(Items.SPLASH_POTION);
                stack.set(DataComponents.POTION_CONTENTS, pc);
                return stack;
            }
        }
        return null;
    }
}
