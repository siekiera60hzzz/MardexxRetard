package ua.mardexx.retard.verification;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.combat.AttackAura;
import ua.mardexx.retard.movement.FlightAndSpeedFeature;
import ua.mardexx.retard.movement.FreeCameraFeature;
import ua.mardexx.retard.movement.MovementModules;

import java.util.List;

/**
 * Live verification for all 21 Movement modules, runtime hooks, FreeCamera,
 * TargetESP modes, and .wallclimb chat command.
 */
final class MovementCheck {
    private static final List<String> ALL_MOVEMENT = List.of(
        "TargetStrafe", "Sprint", "GuiMove", "NoSlow", "FreeCamera", "NoPush", "NoJumpDelay",
        "Timer", "WallClimb", "AirJump", "Flight", "Strafe", "Speed", "AutoJump",
        "SuperFirework", "NoWeb", "ElytraTarget", "MovementHelper", "AirStuck", "WaterLeave", "NoFall"
    );

    private MovementCheck() {
    }

    static boolean tick(Minecraft mc) {
        for (String name : ALL_MOVEMENT) {
            Modules.Entry entry = Modules.get(name);
            CombatCheck.check(entry != null && entry.implemented(), "Movement module implemented: " + name);
        }

        // 1. Timer hook
        Modules.Entry timer = Modules.get("Timer");
        if (!timer.enabled()) timer.toggle();
        CombatCheck.check(MovementModules.timerSpeed() > 1.5f, "Timer overrides game clock multiplier");
        timer.toggle();
        CombatCheck.check(Math.abs(MovementModules.timerSpeed() - 1.0f) < 1e-4f, "Timer resets multiplier on disable");

        // 2. SuperFirework power hook
        Modules.Entry sf = Modules.get("SuperFirework");
        if (!sf.enabled()) sf.toggle();
        CombatCheck.check(MovementModules.superFireworkPower(1.5, mc.player) > 1.55, "SuperFirework increases firework boost");
        sf.toggle();

        // 3. NoPush flags
        Modules.Entry np = Modules.get("NoPush");
        if (!np.enabled()) np.toggle();
        CombatCheck.check(MovementModules.noPushPlayers(), "NoPush applies to players by default");
        CombatCheck.check(MovementModules.noPushBlocks(), "NoPush applies to blocks by default");
        np.toggle();

        // 4. NoSlow itemUseSpeedMultiplier hook
        Modules.Entry ns = Modules.get("NoSlow");
        if (!ns.enabled()) ns.toggle();
        float slowMul = MovementModules.itemUseSpeedMultiplier(mc.player, 0.2f);
        CombatCheck.check(slowMul >= 0.5f, "NoSlow increases item-use speed multiplier (" + slowMul + ")");
        ns.toggle();

        // 5. NoWeb hook
        Modules.Entry nw = Modules.get("NoWeb");
        if (!nw.enabled()) nw.toggle();
        CombatCheck.check(MovementModules.handleStuckInBlock(mc.player, Blocks.COBWEB.defaultBlockState()),
            "NoWeb cancels cobweb slowdown");
        nw.toggle();

        // 6. AirStuck travel & packet cancellation
        Modules.Entry as = Modules.get("AirStuck");
        if (!as.enabled()) as.toggle();
        double yBefore = mc.player.getY();
        mc.player.setPos(mc.player.getX(), yBefore + 5.0, mc.player.getZ());
        double frozenY = mc.player.getY();
        mc.player.travel(new net.minecraft.world.phys.Vec3(0.0, 0.0, 1.0));
        CombatCheck.check(Math.abs(mc.player.getY() - frozenY) < 1e-6, "AirStuck cancels LivingEntity.travel without vertical drift");
        mc.player.setPos(mc.player.getX(), yBefore, mc.player.getZ());
        CombatCheck.check(MovementModules.shouldInterceptOutboundPacket(
            new ServerboundMovePlayerPacket.StatusOnly(true, false)), "AirStuck cancels movement packets");
        as.toggle();

        // 7. FreeCamera toggle, brightness, packet cancellation, and clean restore
        Modules.Entry fc = Modules.get("FreeCamera");
        if (!fc.enabled()) fc.toggle();
        CombatCheck.check(FreeCameraFeature.enabled(), "FreeCamera activates cleanly");
        CombatCheck.check(FreeCameraFeature.increaseBrightness(), "FreeCamera enables brightness boost");
        CombatCheck.check(FreeCameraFeature.shouldCancelPacket(
            new ServerboundMovePlayerPacket.StatusOnly(true, false)), "FreeCamera cancels player position packets");
        fc.toggle();
        CombatCheck.check(!FreeCameraFeature.enabled(), "FreeCamera disables and restores camera cleanly");

        // 8. AirJump zero delay hook
        Modules.Entry aj = Modules.get("AirJump");
        if (!aj.enabled()) aj.toggle();
        CombatCheck.check(MovementModules.shouldZeroJumpDelay(), "AirJump clears vanilla jump cooldown");
        aj.toggle();

        // 9. WallClimb chat command
        CombatCheck.check(FlightAndSpeedFeature.handleChatCommand(".wallclimb set stone"),
            "WallClimb command handles .wallclimb set stone");

        // 10. GuiMove opens, queues/flushes container clicks while moving without infinite loop, and closes cleanly
        Modules.Entry gm = Modules.get("GuiMove");
        if (!gm.enabled()) gm.toggle();
        mc.setScreen(new InventoryScreen(mc.player));
        mc.player.setDeltaMovement(0.2, 0.0, 0.0);
        if (mc.gameMode != null) {
            mc.gameMode.handleInventoryMouseClick(mc.player.inventoryMenu.containerId, 9, 0, net.minecraft.world.inventory.ClickType.PICKUP, mc.player);
            mc.gameMode.handleInventoryMouseClick(mc.player.inventoryMenu.containerId, 9, 0, net.minecraft.world.inventory.ClickType.PICKUP, mc.player);
        }
        mc.setScreen(null);
        // Force immediate flush across 5 end-of-tick frames cleanly without spinning.
        try {
            var m = MovementModules.class.getDeclaredMethod("tickGuiMoveFlush", Minecraft.class);
            m.setAccessible(true);
            for (int t = 0; t < 5; t++) {
                m.invoke(null, mc);
            }
            var qField = MovementModules.class.getDeclaredField("GM_PACKETS");
            qField.setAccessible(true);
            var q = (java.util.Collection<?>) qField.get(null);
            CombatCheck.check(q.isEmpty(), "GuiMove flushed queued container clicks without re-queuing");
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(e);
        }
        gm.toggle();

        // 11. AttackAura TargetESP active/visualMode consistency
        CombatCheck.check(AttackAura.visualMode() != null && !AttackAura.visualMode().isEmpty(),
            "AttackAura exposes persistent visualMode for fade-out");

        mc.player.setDeltaMovement(Vec3.ZERO);
        System.out.println("MOVEMENT_CHECK_PASSED");
        System.out.flush();
        CombatCheck.result("PASS");
        mc.stop();
        return true;
    }
}
