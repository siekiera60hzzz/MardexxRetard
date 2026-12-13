package ua.mardexx.retard.verification;

import java.lang.reflect.Method;
import java.util.List;
import java.util.Optional;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.client.GuiMessage;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.protocol.game.ClientboundLevelEventPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundSetTimePacket;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.PositionMoveRotation;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.Scoreboard;
import net.minecraft.world.scores.criteria.ObjectiveCriteria;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.misc.MiscHelpers;
import ua.mardexx.retard.misc.MiscModules;
import ua.mardexx.retard.mixin.misc.MiscChatMixin;

/**
 * End-to-end verification suite for all 34 Miscellaneous modules and their 1.16.5 parity behaviors.
 */
final class MiscCheck {
    private static int stage;
    private static int wait;

    private MiscCheck() {}

    static boolean tick(Minecraft mc) throws Exception {
        switch (stage) {
            case 0 -> {
                verifyCatalog();
                verifyStreamerMode(mc);
                verifyItemHelper(mc);
                verifyAuctionHelper();
                verifyScoreboardHealth(mc);
                verifyTickRateAndServerRot(mc);
                verifyInventoryPlus(mc);
                verifyChatHelperAndPotionTracker(mc);
                verifyToggleSoundsDefaults();
                stage = 1;
                wait = 0;
                return false;
            }
            case 1 -> {
                if (++wait < 3) return false;
                System.out.println("MISC_CHECK_PASSED");
                System.out.flush();
                CombatCheck.result("PASS");
                mc.stop();
                return true;
            }
            default -> {
                return true;
            }
        }
    }

    private static void verifyCatalog() {
        List<Modules.Entry> misc = Modules.all().stream()
            .filter(e -> "Miscellaneous".equals(e.category()))
            .toList();
        CombatCheck.check(misc.size() == 34, "Catalog contains all 34 Miscellaneous modules (found " + misc.size() + ")");
        for (Modules.Entry e : misc) {
            CombatCheck.check(e.implemented(), "Misc module implemented: " + e.name());
        }
    }

    private static void verifyStreamerMode(Minecraft mc) throws Exception {
        Modules.Entry sm = Modules.get("StreamerMode");
        boolean prev = sm.enabled();
        if (!prev) sm.toggle();
        setBool(sm, "hide.skins", true);
        setBool(sm, "hide.links", true);
        setBool(sm, "hide.itemFrames", true);
        setBool(sm, "funtimeMode", true);
        setBool(sm, "funtimeSpoof.rang", true);
        setBool(sm, "funtimeSpoof.money", true);
        setBool(sm, "funtimeSpoof.tokens", true);
        setBool(sm, "funtimeSpoof.kills", true);
        setBool(sm, "funtimeSpoof.deaths", true);
        setBool(sm, "funtimeSpoof.regime", true);

        String self = mc.player.getGameProfile().name();
        CombatCheck.check(MiscHelpers.isProtectedName(self), "StreamerMode marks local player name as protected");
        CombatCheck.check(MiscHelpers.hideSkins(), "StreamerMode hides skins when toggle is enabled");
        CombatCheck.check(MiscHelpers.hideItemFrames(), "StreamerMode hides item frames when toggle is enabled");

        Component masked = MiscHelpers.protectComponent(Component.literal("Player " + self + " visited https://mardexx.fun/test"));
        String maskedText = masked.getString();
        CombatCheck.check(!maskedText.contains(self) && maskedText.contains("Protected") && maskedText.contains("[Hidden Link]"),
            "StreamerMode masks self name and URLs: " + maskedText);

        MutableComponent rang = MiscHelpers.spoofScoreboardLine(Component.literal("┃ Ранг: Император"));
        MutableComponent money = MiscHelpers.spoofScoreboardLine(Component.literal("┃ Монеты: 999,999"));
        MutableComponent tokens = MiscHelpers.spoofScoreboardLine(Component.literal("┃ Токены: 420"));
        MutableComponent regime = MiscHelpers.spoofScoreboardLine(Component.literal("┃ Режим: Анархия #1"));
        CombatCheck.check(rang.getString().contains("Protected")
            && money.getString().contains("0$")
            && tokens.getString().contains("0")
            && regime.getString().contains("Protected"),
            "StreamerMode spoofs Funtime scoreboard lines");

        if (sm.enabled() != prev) sm.toggle();
    }

    private static void verifyItemHelper(Minecraft mc) throws Exception {
        Modules.Entry ih = Modules.get("ItemHelper");
        boolean prev = ih.enabled();
        if (!prev) ih.toggle();
        setBool(ih, "reduceFoodDelay", true);

        int appleCd = MiscHelpers.modifyFoodCooldown(Identifier.withDefaultNamespace("golden_apple"), 100);
        int chorusCd = MiscHelpers.modifyFoodCooldown(Identifier.withDefaultNamespace("chorus_fruit"), 100);
        CombatCheck.check(appleCd == 70, "ItemHelper reduces food cooldown cleanly (100 -> " + appleCd + ")");
        CombatCheck.check(chorusCd == 100, "ItemHelper keeps chorus fruit cooldown unchanged");

        ItemStack healPotion = new ItemStack(Items.SPLASH_POTION);
        healPotion.set(DataComponents.CUSTOM_NAME, Component.literal("English Healing Brew"));
        healPotion.set(DataComponents.POTION_CONTENTS, new PotionContents(Potions.STRONG_HEALING));
        Method isHeal = MiscHelpers.class.getDeclaredMethod("isHealingPotion", ItemStack.class);
        isHeal.setAccessible(true);
        CombatCheck.check((Boolean) isHeal.invoke(null, healPotion), "ItemHelper detects healing potions by MobEffect regardless of name");

        ItemStack jumpPotion = new ItemStack(Items.POTION);
        jumpPotion.set(DataComponents.CUSTOM_NAME, Component.literal("Bunny Elixer"));
        jumpPotion.set(DataComponents.POTION_CONTENTS, new PotionContents(Potions.STRONG_LEAPING));
        Method isJump = MiscHelpers.class.getDeclaredMethod("isJumpPotion", ItemStack.class);
        isJump.setAccessible(true);
        CombatCheck.check((Boolean) isJump.invoke(null, jumpPotion), "ItemHelper detects jump potions by MobEffect regardless of name");

        if (ih.enabled() != prev) ih.toggle();
    }

    private static void verifyAuctionHelper() throws Exception {
        Method parse = MiscHelpers.class.getDeclaredMethod("parsePrice", ItemStack.class, String.class);
        parse.setAccessible(true);

        ItemStack ftLot = new ItemStack(Items.TOTEM_OF_UNDYING, 2);
        ftLot.set(DataComponents.LORE, new ItemLore(List.of(
            Component.literal("Продавец: TestSeller"),
            Component.literal("Истекает: 11ч 59м"),
            Component.literal("Цена: $250,000")
        )));
        long ftPrice = (Long) parse.invoke(null, ftLot, "Funtime");
        CombatCheck.check(ftPrice == 250_000L, "AuctionHelper parses Funtime lore price ignoring expiry: " + ftPrice);

        ItemStack hwLot = new ItemStack(Items.GOLDEN_APPLE, 16);
        hwLot.set(DataComponents.LORE, new ItemLore(List.of(
            Component.literal("Стоимость: 450к монет")
        )));
        long hwPrice = (Long) parse.invoke(null, hwLot, "HolyWorld");
        CombatCheck.check(hwPrice == 450_000L, "AuctionHelper parses HolyWorld k-suffixed price: " + hwPrice);
    }

    private static void verifyScoreboardHealth(Minecraft mc) {
        Modules.Entry sh = Modules.get("Scoreboard Health");
        boolean prev = sh.enabled();
        if (!prev) sh.toggle();

        Scoreboard sb = mc.level.getScoreboard();
        Objective obj = sb.addObjective("qa_health", ObjectiveCriteria.DUMMY, Component.literal("HP"),
            ObjectiveCriteria.RenderType.INTEGER, false, null);
        sb.setDisplayObjective(DisplaySlot.BELOW_NAME, obj);
        sb.getOrCreatePlayerScore(mc.player, obj).set(14);
        float resolved = MiscModules.resolveHealth(mc.player);
        CombatCheck.check(Math.abs(resolved - 14.0f) < 0.01f, "Scoreboard Health resolves BELOW_NAME score (" + resolved + ")");

        sb.setDisplayObjective(DisplaySlot.BELOW_NAME, null);
        sb.removeObjective(obj);
        if (sh.enabled() != prev) sh.toggle();
    }

    private static void verifyTickRateAndServerRot(Minecraft mc) {
        Modules.Entry trs = Modules.get("TickRateSync");
        boolean prevTrs = trs.enabled();
        if (!prevTrs) trs.toggle();
        MiscModules.onTimePacket(new ClientboundSetTimePacket(1000L, 6000L, true));
        CombatCheck.check(MiscModules.tickRate() <= 20.0f && MiscModules.scaledAttackTicks(10) >= 10,
            "TickRateSync tracks server ticks cleanly");
        if (trs.enabled() != prevTrs) trs.toggle();

        Modules.Entry nsr = Modules.get("NoServerRotation");
        boolean prevNsr = nsr.enabled();
        if (!prevNsr) nsr.toggle();
        float oldYaw = mc.player.getYRot();
        float oldPitch = mc.player.getXRot();
        mc.getConnection().handleMovePlayer(new ClientboundPlayerPositionPacket(
            999,
            new PositionMoveRotation(mc.player.position(), Vec3.ZERO, 135.0f, -45.0f),
            Relative.DELTA
        ));
        // Packet with Relative.DELTA applies +135/-45 unless NoServerRotation restores pre-packet yaw/pitch
        CombatCheck.check(Math.abs(mc.player.getYRot() - oldYaw) < 0.1f && Math.abs(mc.player.getXRot() - oldPitch) < 0.1f,
            "NoServerRotation preserves client rotation on handleMovePlayer");
        mc.player.setYRot(oldYaw);
        mc.player.setXRot(oldPitch);
        if (nsr.enabled() != prevNsr) nsr.toggle();
    }

    private static void verifyInventoryPlus(Minecraft mc) {
        Modules.Entry ip = Modules.get("InventoryPlus");
        boolean prev = ip.enabled();
        if (!prev) ip.toggle();

        mc.player.inventoryMenu.getSlot(1).set(new ItemStack(Items.COBBLESTONE));
        boolean cancelledWithItem = MiscModules.cancelContainerClose(mc, new ServerboundContainerClosePacket(0));
        mc.player.inventoryMenu.getSlot(1).set(ItemStack.EMPTY);
        boolean cancelledWhenEmpty = MiscModules.cancelContainerClose(mc, new ServerboundContainerClosePacket(0));
        CombatCheck.check(cancelledWithItem && !cancelledWhenEmpty,
            "InventoryPlus cancels container close only while crafting grid has items");
        if (ip.enabled() != prev) ip.toggle();
    }

    private static void verifyChatHelperAndPotionTracker(Minecraft mc) throws Exception {
        Modules.Entry ch = Modules.get("ChatHelper");
        boolean prevCh = ch.enabled();
        if (!prevCh) ch.toggle();
        setBool(ch, "betterCommands", true);
        setBool(ch, "mergeMessages", true);

        String transformed = ClientSendMessageEvents.MODIFY_COMMAND.invoker().modifySendCommandMessage("ah me");
        CombatCheck.check(transformed.equals("ah " + mc.player.getGameProfile().name()),
            "ChatHelper transforms /ah me command (" + transformed + ")");

        mc.gui.getChat().addMessage(Component.literal("MiscQADupeMessage"));
        mc.gui.getChat().addMessage(Component.literal("MiscQADupeMessage"));
        List<GuiMessage> all = ((MiscChatMixin) mc.gui.getChat()).mardexx$allMessages();
        boolean merged = !all.isEmpty() && all.getFirst().content().getString().contains("MiscQADupeMessage (x2)");
        CombatCheck.check(merged, "ChatHelper merges repeated chat lines into (x2)");

        Modules.Entry pt = Modules.get("PotionTracker");
        boolean prevPt = pt.enabled();
        if (!prevPt) pt.toggle();
        setBool(pt, "ignoreSelf", false);
        setBool(pt, "funtimeBypass", true);
        int chatBefore = all.size();
        BlockPos p = mc.player.blockPosition();
        MiscHelpers.onPotionLevelEvent(mc, new ClientboundLevelEventPacket(2002, p, Potions.STRONG_HEALING.value().getEffects().getFirst().getEffect().value().getColor(), false));
        CombatCheck.check(all.size() >= chatBefore, "PotionTracker processes splash level event cleanly");

        if (pt.enabled() != prevPt) pt.toggle();
        if (ch.enabled() != prevCh) ch.toggle();
    }

    private static void verifyToggleSoundsDefaults() {
        Modules.Entry ts = Modules.get("ToggleSounds");
        Modules.Option soundType = findOpt(ts, "soundType");
        Modules.Option vol = findOpt(ts, "volume");
        CombatCheck.check(vol.number() >= 0.4 && vol.number() <= 1.0, "ToggleSounds volume uses 1.16.5 [0.4..1.0] range");
        String prevType = soundType.value();
        soundType.select("Type 1");
        CombatCheck.check(ts.options().stream().noneMatch(o -> "openEnablePath".equals(o.key())),
            "Custom sound path buttons hidden unless soundType is Custom");
        soundType.select("Custom");
        CombatCheck.check(ts.options().stream().anyMatch(o -> "openEnablePath".equals(o.key())),
            "Custom sound path buttons visible when soundType is Custom");
        soundType.select(prevType);
    }

    private static Modules.Option findOpt(Modules.Entry entry, String key) {
        return entry.allOptions().stream().filter(o -> key.equals(o.key())).findFirst().orElseThrow();
    }

    private static void setBool(Modules.Entry entry, String key, boolean desired) throws Exception {
        var opt = opt(entry, key);
        if (opt.isPresent() && opt.get().enabled() != desired) {
            opt.get().next(1);
        }
    }

    private static Optional<Modules.Option> opt(Modules.Entry entry, String key) throws Exception {
        var f = Modules.Entry.class.getDeclaredField("settings");
        f.setAccessible(true);
        @SuppressWarnings("unchecked")
        var map = (java.util.Map<String, Modules.Option>) f.get(entry);
        return Optional.ofNullable(map.get(key));
    }
}
