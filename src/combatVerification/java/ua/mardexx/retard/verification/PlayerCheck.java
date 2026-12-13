package ua.mardexx.retard.verification;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.player.PlayerCombatHelpers;
import ua.mardexx.retard.player.PlayerNetworkHelpers;
import ua.mardexx.retard.player.PlayerWorldHelpers;
import ua.mardexx.retard.player.mixin.PlayerMinecraftAccess;

/**
 * End-to-end verification suite for all 21 Player category modules.
 */
final class PlayerCheck {
    private static final BlockPos CHEST_POS = new BlockPos(1001, 100, 1001);
    private static int stage;
    private static int wait;

    private PlayerCheck() {}

    static boolean tick(Minecraft mc) throws Exception {
        switch (stage) {
            case 0 -> {
                verifyCatalog();
                verifyLockSlots(mc);
                verifyFastBreakAndExp(mc);
                verifyAutoArmorAndNuker(mc);
                verifyBlink(mc);
                mc.getSingleplayerServer().execute(() -> {
                    var level = mc.getSingleplayerServer().getPlayerList().getPlayers().getFirst().level();
                    level.setBlockAndUpdate(CHEST_POS, Blocks.CHEST.defaultBlockState());
                });
                stage = 1;
                wait = 0;
                return false;
            }
            case 1 -> {
                if (!mc.level.getBlockState(CHEST_POS).is(Blocks.CHEST)) {
                    if (++wait < 60) return false;
                }
                verifyNoInteractAndTrace(mc);
                mc.getSingleplayerServer().execute(() -> {
                    var level = mc.getSingleplayerServer().getPlayerList().getPlayers().getFirst().level();
                    level.setBlockAndUpdate(CHEST_POS, Blocks.AIR.defaultBlockState());
                });
                stage = 2;
                wait = 0;
                return false;
            }
            case 2 -> {
                if (++wait < 3) return false;
                System.out.println("PLAYER_CHECK_PASSED");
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
        List<Modules.Entry> player = Modules.all().stream()
            .filter(e -> "Player".equals(e.category()))
            .toList();
        CombatCheck.check(player.size() == 21, "Catalog contains all 21 Player modules (found " + player.size() + ")");
        for (Modules.Entry e : player) {
            CombatCheck.check(e.implemented(), "Player module implemented: " + e.name());
        }
        CombatCheck.check(Modules.get("AutoMyst").premium(), "AutoMyst is marked premium=true");
    }

    private static void verifyLockSlots(Minecraft mc) throws Exception {
        Modules.Entry ls = Modules.get("LockSlots");
        boolean prev = ls.enabled();
        if (!prev) ls.toggle();
        setBool(ls, "slots.1", true);
        setBool(ls, "slots.2", false);
        mc.player.getInventory().setSelectedSlot(0);
        CombatCheck.check(PlayerCombatHelpers.blocksHotbarDrop(mc), "LockSlots blocks drop on locked slot 1");
        mc.player.getInventory().setSelectedSlot(1);
        CombatCheck.check(!PlayerCombatHelpers.blocksHotbarDrop(mc), "LockSlots allows drop on unlocked slot 2");
        mc.player.getInventory().setSelectedSlot(0);
        setBool(ls, "slots.1", false);
        if (ls.enabled() != prev) ls.toggle();
    }

    private static void verifyFastBreakAndExp(Minecraft mc) throws Exception {
        Modules.Entry fb = Modules.get("FastBreak");
        boolean prevFb = fb.enabled();
        if (!prevFb) fb.toggle();
        CombatCheck.check(PlayerWorldHelpers.modifyDestroyDelay(5) == 0, "FastBreak zeroes block destroy delay");
        CombatCheck.check(PlayerWorldHelpers.modifyDestroyProgress(0.5f) == 1.0f, "FastBreak snaps destroyProgress above threshold to 1.0");
        if (fb.enabled() != prevFb) fb.toggle();

        Modules.Entry fe = Modules.get("FastExp");
        boolean prevFe = fe.enabled();
        if (!prevFe) fe.toggle();
        setBool(fe, "onlyWithoutPvp", false);
        ((PlayerMinecraftAccess) mc).mardexx$rightClickDelay(4);
        mc.player.getInventory().setItem(0, new ItemStack(Items.EXPERIENCE_BOTTLE));
        mc.player.getInventory().setSelectedSlot(0);
        PlayerWorldHelpers.tick(mc);
        int delay = ((PlayerMinecraftAccess) mc).mardexx$getRightClickDelay();
        CombatCheck.check(delay <= 1, "FastExp reduces rightClickDelay for exp bottle (delay=" + delay + ")");
        mc.player.getInventory().setItem(0, new ItemStack(Items.DIAMOND_SWORD));
        if (fe.enabled() != prevFe) fe.toggle();
    }

    private static void verifyNoInteractAndTrace(Minecraft mc) throws Exception {
        Modules.Entry net = Modules.get("NoEntityTrace");
        boolean prevNet = net.enabled();
        if (!prevNet) net.toggle();
        CombatCheck.check(PlayerWorldHelpers.shouldIgnoreEntityHit(mc.player), "NoEntityTrace ignores entity traces");
        if (net.enabled() != prevNet) net.toggle();

        Modules.Entry ni = Modules.get("NoInteract");
        boolean prevNi = ni.enabled();
        if (!prevNi) ni.toggle();
        setBool(ni, "allBlocks", false);
        setBool(ni, "onlyWithAttackAura", false);
        setBool(ni, "onlyInPvp", false);
        setBool(ni, "armorStands", true);
        setBool(ni, "boats", true);
        setBool(ni, "blocks.chests", true);
        BlockHitResult hit = new BlockHitResult(Vec3.atCenterOf(CHEST_POS), Direction.UP, CHEST_POS, false);
        boolean chestBlocked = PlayerWorldHelpers.blocksBlockInteract(mc, mc.player, InteractionHand.MAIN_HAND, hit);
        CombatCheck.check(chestBlocked,
            "NoInteract blocks Chest interaction (block=" + mc.level.getBlockState(CHEST_POS).getBlock() + ")");

        ArmorStand stand = new ArmorStand(EntityType.ARMOR_STAND, mc.level);
        Boat boat = new Boat(EntityType.OAK_BOAT, mc.level, () -> Items.OAK_BOAT);
        CombatCheck.check(PlayerWorldHelpers.blocksEntityInteract(stand), "NoInteract blocks ArmorStand interaction");
        CombatCheck.check(PlayerWorldHelpers.blocksEntityAttack(boat), "NoInteract blocks Boat attack");
        if (ni.enabled() != prevNi) ni.toggle();
    }

    private static void verifyAutoArmorAndNuker(Minecraft mc) throws Exception {
        Modules.Entry aa = Modules.get("AutoArmor");
        boolean prevAa = aa.enabled();
        if (!prevAa) aa.toggle();
        mc.player.setItemSlot(EquipmentSlot.HEAD, ItemStack.EMPTY);
        mc.player.getInventory().setItem(9, new ItemStack(Items.DIAMOND_HELMET));
        PlayerCombatHelpers.tick(mc);
        CombatCheck.check(mc.player.getItemBySlot(EquipmentSlot.HEAD).is(Items.DIAMOND_HELMET),
            "AutoArmor equips diamond helmet from inventory");
        mc.player.setItemSlot(EquipmentSlot.HEAD, ItemStack.EMPTY);
        mc.player.getInventory().setItem(9, ItemStack.EMPTY);
        if (aa.enabled() != prevAa) aa.toggle();

        Modules.Entry nk = Modules.get("Nuker");
        boolean prevNk = nk.enabled();
        if (!prevNk) nk.toggle();
        var method = PlayerWorldHelpers.class.getDeclaredMethod("onNukerCommand", String.class);
        method.setAccessible(true);
        boolean blockedChat = !(Boolean) method.invoke(null, ".nuker add stone");
        CombatCheck.check(blockedChat, "Nuker command handles .nuker add stone");
        method.invoke(null, ".nuker clear");
        if (nk.enabled() != prevNk) nk.toggle();
    }

    private static void verifyBlink(Minecraft mc) {
        Modules.Entry bl = Modules.get("Blink");
        boolean prevBl = bl.enabled();
        if (!prevBl) bl.toggle();
        PlayerNetworkHelpers.tick(mc);
        boolean queued = PlayerNetworkHelpers.interceptBlinkPacket(mc, new ServerboundSwingPacket(InteractionHand.MAIN_HAND))
            && PlayerNetworkHelpers.interceptBlinkPacket(mc, new ServerboundMovePlayerPacket.StatusOnly(true, false));
        CombatCheck.check(queued && PlayerNetworkHelpers.queuedPacketCount() == 2,
            "Blink queues outbound movement/swing packets (" + PlayerNetworkHelpers.queuedPacketCount() + ")");
        PlayerNetworkHelpers.flushBlink(mc);
        CombatCheck.check(PlayerNetworkHelpers.queuedPacketCount() == 0, "Blink flushes queue cleanly");
        if (bl.enabled() != prevBl) {
            bl.toggle();
            PlayerNetworkHelpers.tick(mc);
        }
    }

    private static void setBool(Modules.Entry entry, String key, boolean desired) throws Exception {
        var f = Modules.Entry.class.getDeclaredField("settings");
        f.setAccessible(true);
        @SuppressWarnings("unchecked")
        var map = (Map<String, Modules.Option>) f.get(entry);
        Optional.ofNullable(map.get(key)).ifPresent(opt -> {
            if (opt.enabled() != desired) opt.next(1);
        });
    }
}
