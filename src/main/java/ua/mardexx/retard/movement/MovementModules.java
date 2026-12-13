package ua.mardexx.retard.movement;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.inventory.AbstractCommandBlockEditScreen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen;
import net.minecraft.client.gui.screens.inventory.AnvilScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundOpenScreenPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BubbleColumnBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import org.lwjgl.glfw.GLFW;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.combat.AttackAura;
import ua.mardexx.retard.combat.AuraMovement;
import ua.mardexx.retard.combat.mixin.AuraInputAccess;
import ua.mardexx.retard.movement.mixin.MovementKeyAccess;
import ua.mardexx.retard.movement.mixin.MovementMovePacketAccess;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Core Movement modules ported 1:1 from Mardexx 1.16.5:
 * TargetStrafe, GuiMove, NoSlow, NoPush, Timer, AirJump, AutoJump,
 * SuperFirework, NoWeb, MovementHelper, AirStuck, WaterLeave, and NoFall.
 */
public final class MovementModules {
    // 1. TargetStrafe
    private static final Modules.Entry TARGET_STRAFE = Modules.implement("TargetStrafe");
    private static final Modules.Option TS_AUTO_JUMP = TARGET_STRAFE.bool("autoJump", "Auto jump", true);
    private static final Modules.Option TS_SQUEEZE = TARGET_STRAFE.bool("squeezeInTarget", "Push into target", true);

    // 2. GuiMove
    private static final Modules.Entry GUI_MOVE = Modules.implement("GuiMove");
    private static final Modules.Option GM_MODE = GUI_MOVE.choice("mode", "Mode", "Funtime", "Funtime", "Grim/Spooky", "Vanilla");
    private static final Deque<ServerboundContainerClickPacket> GM_PACKETS = new ArrayDeque<>();
    private static final ThreadLocal<Boolean> GM_FLUSHING = ThreadLocal.withInitial(() -> Boolean.FALSE);
    private static int gmPauseTicks;
    private static boolean gmContainerOpen;

    // 3. NoSlow
    private static final Modules.Entry NO_SLOW = Modules.implement("NoSlow");
    private static final Modules.Option NS_BYPASS = NO_SLOW.choice("bypass", "Bypass", "ReallyWorld",
        "Normal", "SpookyTime duels", "FunTime crossbow", "ReallyWorld", "Grim");
    private static final Modules.Option NS_SPEED = NO_SLOW.number("speed", "Speed", 1.0, 0.3, 1.0, 0.01)
        .visibleWhen(() -> NS_BYPASS.value().equals("Normal"));
    private static int nsUseTicks;

    // 4. NoPush
    private static final Modules.Entry NO_PUSH = Modules.implement("NoPush");
    private static final Modules.Option NP_PLAYERS = NO_PUSH.bool("applyTo.players", "Players", true);
    private static final Modules.Option NP_WATER = NO_PUSH.bool("applyTo.water", "Water", false);
    private static final Modules.Option NP_RODS = NO_PUSH.bool("applyTo.rods", "Fishing rods", false);
    private static final Modules.Option NP_BLOCKS = NO_PUSH.bool("applyTo.blocks", "Blocks", true);
    private static final Modules.Option NP_APPLY = NO_PUSH.group("applyTo", "Apply to",
        List.of(NP_PLAYERS, NP_WATER, NP_RODS, NP_BLOCKS));

    // 5. Timer
    private static final Modules.Entry TIMER = Modules.implement("Timer");
    private static final Modules.Option TIMER_SPEED = TIMER.number("speed", "Speed", 2.7, 0.1, 20.0, 0.1);

    // 6. AirJump
    private static final Modules.Entry AIR_JUMP = Modules.implement("AirJump");
    private static boolean ajCooldown;

    // 7. AutoJump
    private static final Modules.Entry AUTO_JUMP = Modules.implement("AutoJump");
    private static final Modules.Option AJ_AURA = AUTO_JUMP.bool("jumpIf.attackAuraActive", "Attack Aura active", false);
    private static final Modules.Option AJ_SLOW = AUTO_JUMP.bool("jumpIf.slowPotionActive", "Slowness active", true);
    private static final Modules.Option AJ_GROUP = AUTO_JUMP.group("jumpIf", "Jump when", List.of(AJ_AURA, AJ_SLOW));

    // 8. SuperFirework
    private static final Modules.Entry SUPER_FIREWORK = Modules.implement("SuperFirework");
    private static final Modules.Option SF_POWER = SUPER_FIREWORK.number("power", "Strength", 1.6, 1.5, 2.0, 0.01);

    // 9. NoWeb
    private static final Modules.Entry NO_WEB = Modules.implement("NoWeb");
    private static final Modules.Option NW_MODE = NO_WEB.choice("mode", "Mode", "ReallyWorld", "ReallyWorld", "Normal");

    // 10. MovementHelper
    private static final Modules.Entry MOVEMENT_HELPER = Modules.implement("MovementHelper");
    private static final Modules.Option MH_STEALTH_JUMPS = MOVEMENT_HELPER.bool("stealthJumps", "Subtle jumps", true);
    private static final Modules.Option MH_EDGE_JUMP = MOVEMENT_HELPER.bool("jumpOnBlockEdge", "Jump at block edges", false);
    private static final Modules.Option MH_BACK_SNEAK = MOVEMENT_HELPER.bool("sneakOnBlockEdgeBack",
        "Sneak at block edges (only when running backwards)", false);

    // 11. AirStuck
    private static final Modules.Entry AIR_STUCK = Modules.implement("AirStuck");

    // 12. WaterLeave
    private static final Modules.Entry WATER_LEAVE = Modules.implement("WaterLeave");

    // 13. NoFall
    private static final Modules.Entry NO_FALL = Modules.implement("NoFall");
    private static boolean nfShouldJump;
    private static double nfPrevFall;

    private MovementModules() {
    }

    public static void init() {
        for (var opt : List.of(NP_PLAYERS, NP_WATER, NP_RODS, NP_BLOCKS, AJ_AURA, AJ_SLOW)) {
            opt.visibleWhen(() -> false);
        }

        FreeCameraFeature.init();
        FlightAndSpeedFeature.init();

        ClientTickEvents.START_CLIENT_TICK.register(MovementModules::onStartTick);
        ClientTickEvents.END_CLIENT_TICK.register(MovementModules::onEndTick);
        ClientPlayConnectionEvents.DISCONNECT.register((handler, mc) -> {
            GM_PACKETS.clear();
            gmPauseTicks = 0;
            gmContainerOpen = false;
            nsUseTicks = 0;
            nfShouldJump = false;
            nfPrevFall = 0;
        });
        ClientSendMessageEvents.ALLOW_CHAT.register(msg -> !FlightAndSpeedFeature.handleChatCommand(msg));
    }

    private static void onStartTick(Minecraft mc) {
        if (mc.player == null || mc.level == null) {
            return;
        }
        if (GUI_MOVE.enabled()) {
            tickGuiMoveKeys(mc);
        }
    }

    public static boolean isAirStuck() {
        return AIR_STUCK.enabled();
    }

    private static void onEndTick(Minecraft mc) {
        if (mc.player == null || mc.level == null) {
            return;
        }
        if (GUI_MOVE.enabled()) {
            tickGuiMoveFlush(mc);
        } else if (!GM_PACKETS.isEmpty()) {
            flushGuiMovePackets(mc);
        }
        if (NO_SLOW.enabled()) {
            tickNoSlow(mc);
        } else {
            nsUseTicks = 0;
        }
        if (WATER_LEAVE.enabled()) {
            tickWaterLeave(mc);
        }
        if (AIR_JUMP.enabled()) {
            tickAirJump(mc);
        } else {
            ajCooldown = false;
        }
        FlightAndSpeedFeature.onEndTick(mc);
    }

    // --- GuiMove ---
    private static void tickGuiMoveKeys(Minecraft mc) {
        if (mc.screen == null || mc.screen instanceof ChatScreen || mc.screen instanceof AbstractSignEditScreen
            || mc.screen instanceof AbstractCommandBlockEditScreen || mc.screen instanceof AnvilScreen
            || (mc.screen.getFocused() instanceof EditBox)) {
            return;
        }
        long win = mc.getWindow().handle();
        KeyMapping[] keys = {
            mc.options.keyUp, mc.options.keyDown, mc.options.keyLeft, mc.options.keyRight,
            mc.options.keyJump, mc.options.keyShift, mc.options.keySprint
        };
        for (KeyMapping k : keys) {
            InputConstants.Key bound = ((MovementKeyAccess) k).mardexx$key();
            if (bound.getType() == InputConstants.Type.KEYSYM) {
                k.setDown(GLFW.glfwGetKey(win, bound.getValue()) == GLFW.GLFW_PRESS);
            } else if (bound.getType() == InputConstants.Type.MOUSE) {
                k.setDown(GLFW.glfwGetMouseButton(win, bound.getValue()) == GLFW.GLFW_PRESS);
            }
        }
    }

    private static void tickGuiMoveFlush(Minecraft mc) {
        if (gmPauseTicks > 0) {
            gmPauseTicks--;
        }
        if (GM_MODE.value().equals("Vanilla") || GM_PACKETS.isEmpty() || mc.getConnection() == null) {
            return;
        }
        if (mc.screen instanceof AbstractContainerScreen<?> && gmPauseTicks == 0) {
            return;
        }
        int targetTick = GM_MODE.value().equals("Funtime") ? 2 : 0;
        if (gmPauseTicks <= targetTick) {
            flushGuiMovePackets(mc);
            GM_FLUSHING.set(Boolean.TRUE);
            try {
                mc.getConnection().send(new ServerboundContainerClosePacket(mc.player.containerMenu.containerId));
            } finally {
                GM_FLUSHING.set(Boolean.FALSE);
            }
            gmContainerOpen = false;
        }
    }

    private static void flushGuiMovePackets(Minecraft mc) {
        if (mc.getConnection() == null || GM_PACKETS.isEmpty()) {
            GM_PACKETS.clear();
            return;
        }
        var batch = new java.util.ArrayList<>(GM_PACKETS);
        GM_PACKETS.clear();
        GM_FLUSHING.set(Boolean.TRUE);
        try {
            for (ServerboundContainerClickPacket packet : batch) {
                mc.getConnection().send(packet);
            }
        } finally {
            GM_FLUSHING.set(Boolean.FALSE);
        }
    }

    public static void onGuiMoveCloseScreen(Minecraft mc, boolean closingContainer) {
        gmContainerOpen = false;
        if (!GUI_MOVE.enabled() || GM_MODE.value().equals("Vanilla") || mc.player == null || mc.getConnection() == null) {
            return;
        }
        if (closingContainer && !GM_PACKETS.isEmpty()) {
            gmPauseTicks = GM_MODE.value().equals("Funtime") ? 4 : 1;
        }
    }

    public static boolean shouldInterceptOutboundPacket(Packet<?> packet) {
        var mc = Minecraft.getInstance();
        if (AIR_STUCK.enabled() && packet instanceof ServerboundMovePlayerPacket) {
            return true;
        }
        if (!GM_FLUSHING.get() && GUI_MOVE.enabled() && !GM_MODE.value().equals("Vanilla") && mc.player != null && isPlayerMoving(mc.player)) {
            if (packet instanceof ServerboundContainerClickPacket click) {
                if (mc.screen instanceof AbstractContainerScreen<?> || gmContainerOpen) {
                    GM_PACKETS.addLast(click);
                    return true;
                }
            } else if (packet instanceof ServerboundContainerClosePacket && GM_PACKETS.isEmpty() && !gmContainerOpen) {
                return true;
            }
        }
        if (NO_FALL.enabled() && packet instanceof ServerboundMovePlayerPacket move && mc.player != null) {
            if (mc.player.fallDistance > 2.7f && ((MovementMovePacketAccess) move).mardexx$onGround() && !mc.player.onGround()) {
                // Keep exact ground spoof behavior if moving off-ground
            }
            if (nfPrevFall > 2.7 && !mc.player.onGround() && ((MovementMovePacketAccess) move).mardexx$onGround()) {
                ((MovementMovePacketAccess) move).mardexx$x(move.getX(mc.player.getX()) + 0.1);
                ((MovementMovePacketAccess) move).mardexx$z(move.getZ(mc.player.getZ()) + 0.1);
                mc.player.fallDistance = 0.0f;
                nfPrevFall = 0.0;
                nfShouldJump = true;
            }
        }
        return false;
    }

    public static void onInboundPacket(Packet<?> packet) {
        if (packet instanceof ClientboundOpenScreenPacket) {
            gmContainerOpen = true;
        }
    }

    public static boolean isGuiMovePaused() {
        return GUI_MOVE.enabled() && !GM_MODE.value().equals("Vanilla") && gmPauseTicks > 1;
    }

    // --- NoSlow ---
    private static void tickNoSlow(Minecraft mc) {
        var player = mc.player;
        if (!player.isUsingItem()) {
            nsUseTicks = 0;
            return;
        }
        nsUseTicks++;
        if (mc.getConnection() == null) {
            return;
        }
        String bypass = NS_BYPASS.value();
        InteractionHand active = player.getUsedItemHand();
        InteractionHand other = active == InteractionHand.OFF_HAND ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
        if (bypass.equals("FunTime crossbow") && player.onGround() && isItemNoSlowable(player.getItemInHand(active))) {
            mc.getConnection().send(new ServerboundUseItemPacket(other, 0, player.getYRot(), player.getXRot()));
        } else if (bypass.equals("ReallyWorld") && !player.isFallFlying() && !player.isAutoSpinAttack()) {
            boolean cycle = nsUseTicks >= 31 && nsUseTicks < 33;
            if (!isItemNoSlowable(player.getItemInHand(other)) && (nsUseTicks % 2 == 0 || cycle)) {
                mc.getConnection().send(new ServerboundUseItemPacket(other, 0, player.getYRot(), player.getXRot()));
            }
        } else if (bypass.equals("Grim") && (player.tickCount % 2 == 0)) {
            mc.getConnection().send(new ServerboundUseItemPacket(InteractionHand.MAIN_HAND, 0, player.getYRot(), player.getXRot()));
            mc.getConnection().send(new ServerboundUseItemPacket(InteractionHand.OFF_HAND, 0, player.getYRot(), player.getXRot()));
        }
    }

    public static float itemUseSpeedMultiplier(LocalPlayer player, float vanilla) {
        if (!NO_SLOW.enabled() || player != Minecraft.getInstance().player) {
            return vanilla;
        }
        return switch (NS_BYPASS.value()) {
            case "Normal" -> (float) NS_SPEED.number();
            case "SpookyTime duels" -> (player.getMainHandItem().getItem() instanceof CrossbowItem
                || player.getOffhandItem().getItem() instanceof CrossbowItem) ? 1.0f : vanilla;
            case "FunTime crossbow" -> 1.0f;
            case "ReallyWorld" -> {
                if (player.isFallFlying() || player.isAutoSpinAttack()) yield 1.0f;
                InteractionHand other = player.getUsedItemHand() == InteractionHand.OFF_HAND
                    ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
                float mult = (nsUseTicks > 2 || nsUseTicks <= 0) && !isItemNoSlowable(player.getItemInHand(other)) ? 0.6f : 0.2f;
                if (nsUseTicks > 2 && player.getTicksUsingItem() > 4) {
                    mult = Math.abs(player.input.getMoveVector().y) > 0.0f ? 0.25f : 0.35f;
                }
                yield mult;
            }
            case "Grim" -> (player.getTicksUsingItem() > 2 && player.tickCount % 2 == 0) ? 1.0f : 0.2f;
            default -> vanilla;
        };
    }

    public static boolean resetNoSlowOnStartUse() {
        nsUseTicks = 0;
        return NO_SLOW.enabled();
    }

    private static boolean isItemNoSlowable(ItemStack stack) {
        return !stack.isEmpty() && stack.getUseDuration(Minecraft.getInstance().player) > 0;
    }

    // --- TargetStrafe, AutoJump, MovementHelper, AirJump, Input ---
    public static void applyPlayerInput(LocalPlayer player) {
        var mc = Minecraft.getInstance();
        if (player != mc.player) {
            return;
        }
        if (FreeCameraFeature.applyInput(player) || FlightAndSpeedFeature.suppressInput(player) || isGuiMovePaused()) {
            setInput(player, false, false, false, false, false, false, false);
            return;
        }
        Input cur = player.input.keyPresses;
        boolean fwd = cur.forward();
        boolean back = cur.backward();
        boolean left = cur.left();
        boolean right = cur.right();
        boolean jump = cur.jump();
        boolean shift = cur.shift();
        boolean sprint = cur.sprint();
        Vec2 move = player.input.getMoveVector();

        // TargetStrafe
        if (TARGET_STRAFE.enabled()) {
            LivingEntity target = AttackAura.target();
            if (target != null && target.isAlive()) {
                double dx = target.getX() - player.getX();
                double dz = target.getZ() - player.getZ();
                float targetYaw = (float) (Math.toDegrees(Math.atan2(dz, dx)) - 90.0)
                    + (float) ThreadLocalRandom.current().nextDouble(-10.0, 10.0)
                    + (TS_SQUEEZE.enabled() ? 0.0f : 45.0f);
                // Keyboard input is discrete; the packet and physics must describe the same direction.
                Input directed = AuraMovement.toward(cur, player.getYRot(), targetYaw);
                fwd = directed.forward();
                back = directed.backward();
                left = directed.left();
                right = directed.right();
                move = AuraMovement.vector(directed);
                if (TS_AUTO_JUMP.enabled()) {
                    jump = true;
                }
            }
        }

        // AutoJump
        if (AUTO_JUMP.enabled() && ((AJ_AURA.enabled() && AttackAura.active() && AttackAura.target() != null)
            || (AJ_SLOW.enabled() && player.hasEffect(MobEffects.SLOWNESS)))) {
            jump = true;
        }

        // MovementHelper
        if (MOVEMENT_HELPER.enabled() && player.onGround()) {
            if (MH_STEALTH_JUMPS.enabled() && player.isShiftKeyDown() && hasSolidAhead(mc, player, 2.0)) {
                jump = true;
                player.setSprinting(false);
            }
            if (MH_EDGE_JUMP.enabled() && !shift && !isBlockBelow(mc, player, 1.0)) {
                jump = true;
                player.setSprinting(false);
            }
            if (MH_BACK_SNEAK.enabled() && !player.isSprinting() && move.y <= 0.0f
                && !isBlockBelowOffset(mc, player, 2)) {
                shift = true;
            }
        }

        // NoFall jump impulse
        if (nfShouldJump) {
            jump = true;
            nfShouldJump = false;
        }

        // Flight & WallClimb jump/input overrides
        if (FlightAndSpeedFeature.shouldForceJump()) {
            jump = true;
        }

        setInput(player, fwd, back, left, right, jump, shift, sprint, move);
        FlightAndSpeedFeature.onAfterInput(player);
    }

    private static void setInput(LocalPlayer p, boolean f, boolean b, boolean l, boolean r, boolean j, boolean sh, boolean sp) {
        setInput(p, f, b, l, r, j, sh, sp, Vec2.ZERO);
    }

    private static void setInput(LocalPlayer p, boolean f, boolean b, boolean l, boolean r, boolean j, boolean sh, boolean sp, Vec2 vec) {
        p.input.keyPresses = new Input(f, b, l, r, j, sh, sp);
        ((AuraInputAccess) p.input).mardexx$moveVector(vec);
    }

    private static boolean hasSolidAhead(Minecraft mc, LocalPlayer player, double dist) {
        Vec3 look = Vec3.directionFromRotation(0, player.getYRot()).scale(dist * 0.5);
        AABB box = player.getBoundingBox().move(look.x, 0.5, look.z);
        return !mc.level.noCollision(player, box);
    }

    private static boolean isBlockBelow(Minecraft mc, LocalPlayer player, double offset) {
        AABB box = player.getBoundingBox().move(0, -offset, 0).inflate(-0.15, 0, -0.15);
        return !mc.level.noCollision(player, box);
    }

    private static boolean isBlockBelowOffset(Minecraft mc, LocalPlayer player, int steps) {
        Vec3 dir = player.getDeltaMovement();
        AABB box = player.getBoundingBox().move(dir.x * steps, -0.5, dir.z * steps);
        return !mc.level.noCollision(player, box);
    }

    private static void tickAirJump(Minecraft mc) {
        var player = mc.player;
        if (!player.onGround() && isPlayerMoving(player) && mc.options.keyJump.isDown()
            && mc.level.noCollision(player, player.getBoundingBox().move(0, -1.0, 0))) {
            if (!ajCooldown) {
                player.setOnGround(true);
                player.jumpFromGround();
                player.fallDistance = 0.0f;
                ajCooldown = true;
            }
        } else {
            ajCooldown = false;
        }
    }

    private static void tickWaterLeave(Minecraft mc) {
        var player = mc.player;
        BlockPos pos = player.blockPosition();
        BlockState state = mc.level.getBlockState(pos);
        if (state.getBlock() instanceof BubbleColumnBlock || state.is(Blocks.SOUL_SAND)
            || mc.level.getBlockState(pos.below()).is(Blocks.SOUL_SAND)
            || mc.level.getBlockState(pos.below()).is(Blocks.MAGMA_BLOCK)) {
            if (player.isInWater()) {
                Vec3 vel = player.getDeltaMovement();
                player.setDeltaMovement(vel.x, 1.7, vel.z);
            }
        }
    }

    // --- Hooks called from mixins ---
    public static boolean shouldZeroJumpDelay() {
        return AIR_JUMP.enabled();
    }

    public static float timerSpeed() {
        return TIMER.enabled() ? (float) TIMER_SPEED.number() : FlightAndSpeedFeature.speedTimerOverride();
    }

    public static boolean noPushPlayers() {
        return NO_PUSH.enabled() && NP_PLAYERS.enabled();
    }

    public static boolean noPushWater() {
        return NO_PUSH.enabled() && NP_WATER.enabled();
    }

    public static boolean noPushRods() {
        return NO_PUSH.enabled() && NP_RODS.enabled();
    }

    public static boolean noPushBlocks() {
        return NO_PUSH.enabled() && NP_BLOCKS.enabled();
    }

    public static double superFireworkPower(double vanilla, LivingEntity attached) {
        if (attached != null && attached == Minecraft.getInstance().player && SUPER_FIREWORK.enabled()) {
            return SF_POWER.number();
        }
        return vanilla;
    }

    public static boolean handleStuckInBlock(LocalPlayer player, BlockState state) {
        if (!NO_WEB.enabled() || player != Minecraft.getInstance().player || !state.is(Blocks.COBWEB)) {
            return false;
        }
        if (NW_MODE.value().equals("ReallyWorld") && Minecraft.getInstance().getConnection() != null) {
            BlockPos pos = player.blockPosition();
            Minecraft.getInstance().getConnection().send(
                new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.STOP_DESTROY_BLOCK, pos, Direction.DOWN)
            );
        }
        return true;
    }

    public static void beforeSendPosition(LocalPlayer player) {
        if (NO_FALL.enabled()) {
            nfPrevFall = player.fallDistance;
            if (player.fallDistance > 2.7f && !player.onGround()) {
                // On impact frames, spoof offset and reset fall distance
                AABB probe = player.getBoundingBox().move(0, player.getDeltaMovement().y, 0);
                if (!Minecraft.getInstance().level.noCollision(player, probe)) {
                    player.setOnGround(true);
                }
            }
        }
    }

    public static boolean isPlayerMoving(LocalPlayer player) {
        return player != null && (Math.abs(player.input.getMoveVector().x) > 1e-4f
            || Math.abs(player.input.getMoveVector().y) > 1e-4f);
    }

    public static void resetNoFallJump() {
        nfShouldJump = false;
    }

    public static void onGuiMoveTicked() {
        gmContainerOpen = false;
    }
}
