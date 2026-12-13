package ua.mardexx.retard.player;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ServerboundClientInformationPacket;
import net.minecraft.network.protocol.common.ServerboundKeepAlivePacket;
import net.minecraft.network.protocol.common.ServerboundPongPacket;
import net.minecraft.network.protocol.game.ServerboundChatCommandPacket;
import net.minecraft.network.protocol.game.ServerboundChatPacket;
import net.minecraft.util.Util;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.ui.VisualUi;
import ua.mardexx.retard.visual.VisualRender;

/**
 * Network, packet-buffer, AFK, Myst chest, and AutoJoin Player modules:
 * AntiAFK, Blink, AutoMyst, AutoJoin.
 */
public final class PlayerNetworkHelpers {
    private static final Modules.Entry ANTI_AFK = Modules.implement("AntiAFK");
    private static final Modules.Option AFK_MODE = ANTI_AFK.choice("mode", "Mode", "Funtime", "Funtime", "Custom");
    private static final Modules.Option AFK_JUMP = ANTI_AFK.bool("action.jump", "Jump", false).visibleWhen(() -> false);
    private static final Modules.Option AFK_CMD = ANTI_AFK.bool("action.command", "Command", true).visibleWhen(() -> false);
    private static final Modules.Option AFK_FT = ANTI_AFK.bool("action.funtime", "Funtime", false).visibleWhen(() -> false);
    private static final Modules.Option AFK_SWING = ANTI_AFK.bool("action.swing", "Swing hand", false).visibleWhen(() -> false);
    @SuppressWarnings("unused")
    private static final Modules.Option AFK_ACTION_GROUP = ANTI_AFK.group("action", "Action",
        List.of(AFK_JUMP, AFK_CMD, AFK_FT, AFK_SWING)).visibleWhen(() -> AFK_MODE.value().equals("Custom"));

    private static final Modules.Entry BLINK = Modules.implement("Blink");
    private static final Modules.Option BL_RELEASE_HIT = BLINK.bool("releasePacketsOnHit", "Send attack packets", true);
    private static final Modules.Option BL_RENDER_BOX = BLINK.bool("renderBox", "Show position", true);
    private static final Modules.Option BL_BOX_COLOR = BLINK.color("boxColor", "Box color", 0xFFFF5555).visibleWhen(BL_RENDER_BOX::enabled);
    private static final Modules.Option BL_AUTO_RELEASE = BLINK.bool("autoReleasePackets", "Auto-send packets", false);
    private static final Modules.Option BL_RELEASE_TICKS = BLINK.number("releasePacketsTicks", "Ticks between sends", 20.0, 5.0, 100.0, 5.0)
        .visibleWhen(BL_AUTO_RELEASE::enabled);

    private static final Modules.Entry AUTO_MYST = Modules.implement("AutoMyst");

    private static final Modules.Entry AUTO_JOIN = Modules.implement("AutoJoin");
    private static final Modules.Option AJ_MODE = AUTO_JOIN.choice("mode", "Mode", "ReallyWorld", "ReallyWorld", "Spooky duels");
    private static final Modules.Option AJ_GRIEF = AUTO_JOIN.number("griefWorld", "Grief world", 1.0, 1.0, 54.0, 1.0)
        .visibleWhen(() -> AJ_MODE.value().equals("ReallyWorld"));
    private static final Modules.Option AJ_SPEED = AUTO_JOIN.number("speed", "Speed", 3.0, 1.0, 10.0, 1.0)
        .visibleWhen(() -> AJ_MODE.value().equals("ReallyWorld"));
    private static final Modules.Option AJ_SHOW_ONLINE = AUTO_JOIN.bool("showOnline", "Show player count", true)
        .visibleWhen(() -> AJ_MODE.value().equals("ReallyWorld"));

    private static final List<Packet<?>> BLINK_QUEUE = new LinkedList<>();
    private static AABB blinkBox;
    private static boolean blinkWasEnabled;
    private static boolean flushingBlink;
    private static int blinkElapsedTicks;

    private static int idleTicks;
    private static Vec3 lastIdlePos;
    private static float lastIdleYaw, lastIdlePitch;

    private static int mystCooldownTicks;
    private static int mystEmptyTicks;
    private static long lastJoinClickMs;

    private PlayerNetworkHelpers() {}

    public static void init() {}

    public static void reset() {
        synchronized (BLINK_QUEUE) {
            BLINK_QUEUE.clear();
        }
        blinkBox = null;
        blinkWasEnabled = false;
        blinkElapsedTicks = 0;
        idleTicks = 0;
        lastIdlePos = null;
        mystCooldownTicks = 0;
        mystEmptyTicks = 0;
    }

    public static void onRespawnPacket() {
        flushBlink(Minecraft.getInstance());
    }

    public static void onBlinkHit(Minecraft mc) {
        if (BLINK.enabled() && BL_RELEASE_HIT.enabled()) {
            flushBlink(mc);
            blinkElapsedTicks = 0;
        }
    }

    public static boolean interceptBlinkPacket(Minecraft mc, Packet<?> packet) {
        if (!BLINK.enabled() || flushingBlink || mc.player == null || mc.level == null) {
            return false;
        }
        if (packet instanceof ServerboundKeepAlivePacket
            || packet instanceof ServerboundPongPacket
            || packet instanceof ServerboundClientInformationPacket
            || packet instanceof ServerboundChatPacket
            || packet instanceof ServerboundChatCommandPacket) {
            return false;
        }
        synchronized (BLINK_QUEUE) {
            BLINK_QUEUE.add(packet);
        }
        return true;
    }

    public static void flushBlink(Minecraft mc) {
        List<Packet<?>> copy;
        synchronized (BLINK_QUEUE) {
            if (BLINK_QUEUE.isEmpty()) {
                if (mc.player != null) blinkBox = mc.player.getBoundingBox();
                return;
            }
            copy = new ArrayList<>(BLINK_QUEUE);
            BLINK_QUEUE.clear();
        }
        if (mc.getConnection() != null) {
            flushingBlink = true;
            try {
                for (Packet<?> p : copy) {
                    mc.getConnection().send(p);
                }
            } finally {
                flushingBlink = false;
            }
        }
        if (mc.player != null) {
            blinkBox = mc.player.getBoundingBox();
        }
    }

    public static void tick(Minecraft mc) {
        if (mc.player == null || mc.level == null) {
            blinkWasEnabled = BLINK.enabled();
            return;
        }

        // Blink lifecycle & auto-release
        boolean blinkOn = BLINK.enabled();
        if (blinkOn && !blinkWasEnabled) {
            synchronized (BLINK_QUEUE) {
                BLINK_QUEUE.clear();
            }
            blinkBox = mc.player.getBoundingBox();
            blinkElapsedTicks = 0;
        } else if (!blinkOn && blinkWasEnabled) {
            flushBlink(mc);
            blinkBox = null;
        } else if (blinkOn) {
            blinkElapsedTicks++;
            if (BL_AUTO_RELEASE.enabled() && blinkElapsedTicks >= (int) BL_RELEASE_TICKS.number()) {
                flushBlink(mc);
                blinkElapsedTicks = 0;
            }
        }
        blinkWasEnabled = blinkOn;

        tickAntiAfk(mc);
        tickAutoMyst(mc);
        tickAutoJoin(mc);
    }

    private static void tickAntiAfk(Minecraft mc) {
        if (!ANTI_AFK.enabled() || FuntimeHelper.inPvp()) {
            idleTicks = 0;
            return;
        }
        Vec3 pos = mc.player.position();
        float yaw = mc.player.getYRot();
        float pitch = mc.player.getXRot();
        if (lastIdlePos != null && lastIdlePos.distanceToSqr(pos) < 1.0e-5
            && Math.abs(yaw - lastIdleYaw) < 0.01f && Math.abs(pitch - lastIdlePitch) < 0.01f) {
            idleTicks++;
        } else {
            idleTicks = 0;
        }
        lastIdlePos = pos;
        lastIdleYaw = yaw;
        lastIdlePitch = pitch;

        if (idleTicks >= 600) {
            idleTicks = 0;
            if (AFK_MODE.value().equals("Funtime")) {
                float dYaw = ThreadLocalRandom.current().nextBoolean() ? 1.0f : -1.0f;
                float dPitch = ThreadLocalRandom.current().nextBoolean() ? 1.0f : -1.0f;
                mc.player.setYRot(yaw + dYaw);
                mc.player.setXRot(Math.clamp(pitch + dPitch, -90.0f, 90.0f));
            } else {
                if (AFK_JUMP.enabled() && mc.player.onGround()) {
                    mc.player.jumpFromGround();
                }
                if (AFK_CMD.enabled() && mc.getConnection() != null) {
                    mc.getConnection().sendCommand("ping");
                }
                if (AFK_FT.enabled()) {
                    mc.player.setYRot(yaw + (ThreadLocalRandom.current().nextBoolean() ? 2.0f : -2.0f));
                }
                if (AFK_SWING.enabled()) {
                    mc.player.swing(InteractionHand.MAIN_HAND);
                }
            }
        }
    }

    public static boolean autoMystEnabled() {
        return AUTO_MYST.enabled();
    }

    private static void tickAutoMyst(Minecraft mc) {
        if (mystCooldownTicks > 0) mystCooldownTicks--;
        if (!AUTO_MYST.enabled() || mc.gameMode == null) {
            mystEmptyTicks = 0;
            return;
        }
        if (!(mc.screen instanceof ContainerScreen cs) || !(mc.player.containerMenu instanceof ChestMenu menu)) {
            mystEmptyTicks = 0;
            return;
        }
        String title = ChatFormatting.stripFormatting(cs.getTitle().getString());
        if (title == null || title.isBlank() || title.toLowerCase(Locale.ROOT).contains("аукцион")) {
            return;
        }
        int containerSlots = Math.max(0, menu.slots.size() - 36);
        boolean anyItem = false;
        for (int i = containerSlots - 1; i >= 0; i--) {
            ItemStack st = menu.slots.get(i).getItem();
            if (!st.isEmpty()) {
                anyItem = true;
                if (mystCooldownTicks == 0) {
                    mc.gameMode.handleInventoryMouseClick(menu.containerId, i, 0, ClickType.QUICK_MOVE, mc.player);
                    mystCooldownTicks = 1;
                    mystEmptyTicks = 0;
                }
                break;
            }
        }
        if (!anyItem) {
            if (++mystEmptyTicks > 20) {
                mc.player.closeContainer();
                mystEmptyTicks = 0;
            }
        } else {
            mystEmptyTicks = 0;
        }
    }

    private static void tickAutoJoin(Minecraft mc) {
        if (!AUTO_JOIN.enabled() || mc.gameMode == null || mc.getConnection() == null) return;
        long now = Util.getMillis();
        long delayMs = Math.max(50L, Math.round(600.0 / Math.max(1.0, AJ_SPEED.number())));
        if (now - lastJoinClickMs < delayMs) return;

        if (AJ_MODE.value().equals("ReallyWorld")) {
            if (mc.screen instanceof ContainerScreen cs && mc.player.containerMenu instanceof ChestMenu menu) {
                int targetGrief = (int) AJ_GRIEF.number();
                int limit = Math.max(0, menu.slots.size() - 36);
                for (int i = 0; i < limit; i++) {
                    ItemStack st = menu.slots.get(i).getItem();
                    if (st.isEmpty()) continue;
                    String name = ChatFormatting.stripFormatting(st.getHoverName().getString());
                    if (name == null) continue;
                    String low = name.toLowerCase(Locale.ROOT);
                    if (low.contains("выбор") && (low.contains("гриф") || low.contains("режим"))
                        || low.contains("гриф #" + targetGrief) || low.contains("grief-" + targetGrief)
                        || low.matches(".*\\b" + targetGrief + "\\b.*гриф.*")) {
                        mc.gameMode.handleInventoryMouseClick(menu.containerId, i, 0, ClickType.PICKUP, mc.player);
                        lastJoinClickMs = now;
                        if (AJ_SHOW_ONLINE.enabled() && low.contains(String.valueOf(targetGrief))) {
                            mc.gui.getChat().addMessage(Component.literal("[AutoJoin] Joining Grief #" + targetGrief).withStyle(ChatFormatting.GRAY));
                        }
                        return;
                    }
                }
            } else if (mc.player.getMainHandItem().is(Items.COMPASS) && mc.screen == null) {
                mc.gameMode.useItem(mc.player, InteractionHand.MAIN_HAND);
                lastJoinClickMs = now;
            }
        } else {
            if (mc.screen instanceof ContainerScreen && mc.player.containerMenu instanceof ChestMenu menu) {
                int limit = Math.max(0, menu.slots.size() - 36);
                for (int i = 0; i < limit; i++) {
                    ItemStack st = menu.slots.get(i).getItem();
                    if (st.isEmpty()) continue;
                    String name = ChatFormatting.stripFormatting(st.getHoverName().getString());
                    if (name != null && (name.toLowerCase(Locale.ROOT).contains("дуэл") || name.toLowerCase(Locale.ROOT).contains("duel"))) {
                        mc.gameMode.handleInventoryMouseClick(menu.containerId, i, 0, ClickType.PICKUP, mc.player);
                        lastJoinClickMs = now;
                        return;
                    }
                }
            }
        }
    }

    public static void renderWorld(Minecraft mc, PoseStack poseStack, MultiBufferSource consumers) {
        if (!BLINK.enabled() || !BL_RENDER_BOX.enabled() || blinkBox == null || mc.level == null) return;
        Camera camera = mc.gameRenderer.getMainCamera();
        if (camera == null || !camera.isInitialized()) return;
        Vec3 cam = camera.position();
        PoseStack.Pose pose = poseStack.last();
        int col = BL_BOX_COLOR.argb();

        RenderType fillType = VisualRender.fill(false);
        VertexConsumer quads = consumers.getBuffer(fillType);
        try {
            VisualRender.fillBox(quads, pose, blinkBox, cam, VisualUi.withAlpha(col, 45));
        } finally {
            VisualRender.endBatch(consumers, fillType);
        }

        RenderType lineType = VisualRender.lines(false);
        VertexConsumer lines = consumers.getBuffer(lineType);
        try {
            VisualRender.outlineBox(lines, pose, blinkBox, cam, VisualUi.withAlpha(col, 220), 2.0f);
        } finally {
            VisualRender.endBatch(consumers, lineType);
        }
    }

    public static int queuedPacketCount() {
        synchronized (BLINK_QUEUE) {
            return BLINK_QUEUE.size();
        }
    }
}
