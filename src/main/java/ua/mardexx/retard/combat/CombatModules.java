package ua.mardexx.retard.combat;

import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.vertex.PoseStack;
import io.netty.channel.ChannelFutureListener;
import java.util.*;
import java.util.regex.Pattern;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.debug.DebugScreenEntries;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.core.Direction;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ServerboundPongPacket;
import net.minecraft.network.protocol.game.*;
import net.minecraft.util.Util;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.combat.mixin.AuraInputAccess;
import ua.mardexx.retard.friends.FriendFeatures;

/** Source NoVelocity, AntiBot, WTap, NoSlotChange, HitBoxes, and PacketCriticals. */
public final class CombatModules {
    private static final Pattern VALID_BOT_NAME = Pattern.compile("^[а-яА-Яa-zA-Z0-9_ёЁ]+$");
    private static final double CRITICAL_OFFSET = 1.0E-10D;

    private static final Modules.Entry NO_VELOCITY = Modules.implement("NoVelocity");
    private static final Modules.Option NV_TYPE = NO_VELOCITY.choice(
        "type", "Type", "Normal", "Grim", "Grim 2", "Grim 3", "Jump reset", "Normal");

    private static final Modules.Entry ANTI_BOT = Modules.implement("AntiBot");
    private static final Modules.Option AB_DISABLE_INTERACT = ANTI_BOT.bool(
        "disableBotInteraction", "Disable bot interaction", false);

    private static final Modules.Entry W_TAP = Modules.implement("WTap");
    private static final Modules.Entry NO_SLOT_CHANGE = Modules.implement("NoSlotChange");

    private static final Modules.Entry HIT_BOXES = Modules.implement("HitBoxes");
    private static final Modules.Option HB_SIZE = HIT_BOXES.number("size", "Size", 0.2, 0.0, 0.6, 0.05);
    private static final Modules.Option HB_SHOW_SIZE = HIT_BOXES.bool("showSize", "Show size", true);

    private static final Modules.Entry PACKET_CRITS = Modules.implement("PacketCriticals");
    private static final Modules.Option PC_IN_AIR_ONLY = PACKET_CRITS.bool("inAirOnly", "Airborne only", true);

    private record DeferredPong(Packet<?> packet, ChannelFutureListener listener, boolean flush) {}

    private static final Set<UUID> BOTS = new HashSet<>();
    private static final ArrayDeque<DeferredPong> PONG_QUEUE = new ArrayDeque<>();
    private static final ThreadLocal<Boolean> REPLAYING_PONG = ThreadLocal.withInitial(() -> Boolean.FALSE);

    private static Connection trackedConnection;
    private static long grimWindowUntilMs;
    private static int grimSkipTicks;
    private static boolean jumpResetPending;
    private static int suppressForwardTicks;
    private static boolean prevAntiBotEnabled;
    private static boolean prevNoVelocityEnabled;
    private static boolean initialized;

    private CombatModules() {}

    public static void init() {
        if (initialized) {
            return;
        }
        initialized = true;
        ClientTickEvents.END_CLIENT_TICK.register(CombatModules::onTick);
        ClientPlayConnectionEvents.DISCONNECT.register((handler, mc) -> resetAll());
        WorldRenderEvents.AFTER_ENTITIES.register(context -> renderHitBoxes(Minecraft.getInstance(), context.matrices(), context.consumers()));
    }

    private static synchronized void resetAll() {
        BOTS.clear();
        PONG_QUEUE.clear();
        trackedConnection = null;
        grimWindowUntilMs = 0L;
        grimSkipTicks = 0;
        jumpResetPending = false;
        suppressForwardTicks = 0;
    }

    private static void onTick(Minecraft mc) {
        if (mc.player == null || mc.level == null) {
            resetAll();
            return;
        }
        syncModuleLifecycle(mc);
        if (NO_VELOCITY.enabled()) {
            tickVelocity(mc);
        }
        if (ANTI_BOT.enabled()) {
            for (Player player : mc.level.players()) {
                evaluatePlayer(mc, player);
            }
        }
    }

    private static void syncModuleLifecycle(Minecraft mc) {
        boolean abNow = ANTI_BOT.enabled();
        if (abNow != prevAntiBotEnabled) {
            prevAntiBotEnabled = abNow;
            BOTS.clear();
            if (abNow && mc.level != null) {
                for (Player player : mc.level.players()) {
                    evaluatePlayer(mc, player);
                }
            }
        }

        boolean nvNow = NO_VELOCITY.enabled();
        if (nvNow != prevNoVelocityEnabled) {
            prevNoVelocityEnabled = nvNow;
            flushDeferredPongs();
            grimWindowUntilMs = 0L;
            grimSkipTicks = 0;
            jumpResetPending = false;
        }
    }

    private static void tickVelocity(Minecraft mc) {
        if (!PONG_QUEUE.isEmpty() && Util.getMillis() >= grimWindowUntilMs) {
            flushDeferredPongs();
        }
        if (grimSkipTicks > 0 && mc.getConnection() != null && mc.player != null) {
            grimSkipTicks--;
            mc.getConnection().send(new ServerboundMovePlayerPacket.PosRot(
                mc.player.getX(),
                mc.player.getY(),
                mc.player.getZ(),
                mc.player.getYRot(),
                mc.player.getXRot(),
                mc.player.onGround(),
                mc.player.horizontalCollision
            ));
            mc.getConnection().send(new ServerboundPlayerActionPacket(
                ServerboundPlayerActionPacket.Action.STOP_DESTROY_BLOCK,
                mc.player.blockPosition(),
                Direction.UP
            ));
        }
    }

    // --- AntiBot ---

    public static void evaluatePlayer(Minecraft mc, Entity entity) {
        if (!ANTI_BOT.enabled() || mc == null || mc.player == null || !(entity instanceof Player player)) {
            return;
        }
        if (player == mc.player || player.isSpectator()) {
            return;
        }
        if (isBotCandidate(mc, player)) {
            BOTS.add(player.getUUID());
        }
    }

    private static boolean isBotCandidate(Minecraft mc, Player player) {
        GameProfile profile = player.getGameProfile();
        String name = profile.name();
        if (name == null || !VALID_BOT_NAME.matcher(name).find()) {
            return true;
        }
        if (mc.isSingleplayer()) {
            return false;
        }
        boolean hasArmor = false;
        for (EquipmentSlot slot : List.of(EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET)) {
            if (!player.getItemBySlot(slot).isEmpty()) {
                hasArmor = true;
                break;
            }
        }
        double maxHealth = player.getAttributeValue(Attributes.MAX_HEALTH);
        boolean suspiciousGear = hasArmor && Math.abs(maxHealth - 20.0D) < 1.0E-4D;
        int version = profile.id().version();
        return suspiciousGear && ((version == 3 && profile.properties().isEmpty()) || (version == 4 && profile.properties().isEmpty()));
    }

    public static boolean isBot(Entity entity) {
        return ANTI_BOT.enabled() && entity instanceof Player && BOTS.contains(entity.getUUID());
    }

    public static boolean blocksInteraction(Entity entity) {
        return ANTI_BOT.enabled() && AB_DISABLE_INTERACT.enabled() && isBot(entity);
    }

    // --- NoVelocity ---

    public static boolean onVelocityPacket(ClientboundSetEntityMotionPacket packet) {
        if (!NO_VELOCITY.enabled()) {
            return false;
        }
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || packet.getId() != mc.player.getId()) {
            return false;
        }
        return switch (NV_TYPE.value()) {
            case "Normal" -> true;
            case "Jump reset" -> {
                jumpResetPending = true;
                yield false;
            }
            case "Grim" -> {
                grimWindowUntilMs = Util.getMillis() + 200L;
                yield true;
            }
            case "Grim 2" -> {
                grimSkipTicks = 1;
                yield true;
            }
            case "Grim 3" -> {
                grimWindowUntilMs = Util.getMillis() + 200L;
                grimSkipTicks = 1;
                yield true;
            }
            default -> false;
        };
    }

    public static boolean onExplodeKnockback(ClientboundExplodePacket packet) {
        if (!NO_VELOCITY.enabled() || packet.playerKnockback().isEmpty()) {
            return false;
        }
        return switch (NV_TYPE.value()) {
            case "Normal", "Grim 2" -> true;
            case "Grim", "Grim 3" -> {
                grimWindowUntilMs = Util.getMillis() + 200L;
                yield true;
            }
            case "Jump reset" -> {
                jumpResetPending = true;
                yield false;
            }
            default -> false;
        };
    }

    public static void onPingPacket() {
        if (NO_VELOCITY.enabled() && (NV_TYPE.value().equals("Grim") || NV_TYPE.value().equals("Grim 3"))) {
            long now = Util.getMillis();
            if (now >= grimWindowUntilMs) {
                flushDeferredPongs();
            }
        }
    }

    public static void onTeleportPacket() {
        if (NO_VELOCITY.enabled() && (NV_TYPE.value().equals("Grim") || NV_TYPE.value().equals("Grim 3"))) {
            grimWindowUntilMs = 0L;
            flushDeferredPongs();
        }
    }

    public static boolean interceptOutbound(Connection sender, Packet<?> packet, ChannelFutureListener listener, boolean flush) {
        if (REPLAYING_PONG.get() || !NO_VELOCITY.enabled()) {
            return false;
        }
        String mode = NV_TYPE.value();
        if (!(mode.equals("Grim") || mode.equals("Grim 3"))) {
            return false;
        }
        synchronized (CombatModules.class) {
            trackedConnection = sender;
            if (packet instanceof ServerboundPongPacket && Util.getMillis() < grimWindowUntilMs) {
                PONG_QUEUE.addLast(new DeferredPong(packet, listener, flush));
                return true;
            }
        }
        return false;
    }

    private static void flushDeferredPongs() {
        Connection conn;
        List<DeferredPong> batch;
        synchronized (CombatModules.class) {
            if (trackedConnection == null || !trackedConnection.isConnected()) {
                PONG_QUEUE.clear();
                return;
            }
            if (PONG_QUEUE.isEmpty()) {
                return;
            }
            conn = trackedConnection;
            batch = new java.util.ArrayList<>(PONG_QUEUE);
            PONG_QUEUE.clear();
        }
        REPLAYING_PONG.set(Boolean.TRUE);
        try {
            for (DeferredPong pong : batch) {
                conn.send(pong.packet(), pong.listener(), pong.flush());
            }
        } finally {
            REPLAYING_PONG.set(Boolean.FALSE);
        }
    }

    // --- NoSlotChange ---

    public static boolean onHeldSlotPacket(ClientboundSetHeldSlotPacket packet) {
        if (!NO_SLOT_CHANGE.enabled()) {
            return false;
        }
        Minecraft mc = Minecraft.getInstance();
        mc.execute(() -> {
            if (mc.player == null || mc.getConnection() == null) {
                return;
            }
            int current = mc.player.getInventory().getSelectedSlot();
            if (packet.slot() != current) {
                mc.getConnection().send(new ServerboundSetCarriedItemPacket(packet.slot()));
                mc.getConnection().send(new ServerboundSetCarriedItemPacket(current));
            }
        });
        return true;
    }

    // --- HitBoxes ---

    public static float pickRadius(Entity entity, float vanilla) {
        if (!HIT_BOXES.enabled() || entity == null || AttackAura.active()) {
            return vanilla;
        }
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || entity == mc.player) {
            return vanilla;
        }
        if (entity instanceof Player p && FriendFeatures.isFriend(p.getGameProfile().name())) {
            return vanilla;
        }
        if (isBot(entity)) {
            return vanilla;
        }
        return vanilla + (float) HB_SIZE.number();
    }

    private static void renderHitBoxes(Minecraft mc, PoseStack poseStack, MultiBufferSource consumers) {
        if (!HIT_BOXES.enabled() || !HB_SHOW_SIZE.enabled() || mc.player == null || mc.level == null) {
            return;
        }
        if (!mc.debugEntries.isCurrentlyEnabled(DebugScreenEntries.ENTITY_HITBOXES) || AttackAura.active()) {
            return;
        }
        float extra = (float) HB_SIZE.number();
        if (extra <= 0.0f) {
            return;
        }
        float pt = mc.getDeltaTracker().getGameTimeDeltaPartialTick(false);
        Vec3 cam = mc.gameRenderer.getMainCamera().position();
        var vc = consumers.getBuffer(RenderTypes.LINES);
        PoseStack.Pose pose = poseStack.last();
        try {
            for (Entity e : mc.level.entitiesForRendering()) {
                if (e == mc.player || !e.isAlive() || e.distanceToSqr(mc.player) > 64.0 * 64.0) {
                    continue;
                }
                if (e instanceof Player p && FriendFeatures.isFriend(p.getGameProfile().name())) {
                    continue;
                }
                if (isBot(e)) {
                    continue;
                }
                Vec3 pos = e.getPosition(pt);
                Vec3 cur = e.position();
                AABB box = e.getBoundingBox()
                    .move(pos.x - cur.x - cam.x, pos.y - cur.y - cam.y, pos.z - cur.z - cam.z)
                    .inflate(extra);
                drawWireBox(vc, pose, box, 0xFFFF6666);
            }
        } finally {
            if (consumers instanceof MultiBufferSource.BufferSource bs) {
                bs.endBatch(RenderTypes.LINES);
            }
        }
    }

    private static void drawWireBox(com.mojang.blaze3d.vertex.VertexConsumer vc, PoseStack.Pose pose, AABB b, int argb) {
        float x0 = (float) b.minX, y0 = (float) b.minY, z0 = (float) b.minZ;
        float x1 = (float) b.maxX, y1 = (float) b.maxY, z1 = (float) b.maxZ;
        line(vc, pose, x0, y0, z0, x1, y0, z0, argb);
        line(vc, pose, x1, y0, z0, x1, y0, z1, argb);
        line(vc, pose, x1, y0, z1, x0, y0, z1, argb);
        line(vc, pose, x0, y0, z1, x0, y0, z0, argb);
        line(vc, pose, x0, y1, z0, x1, y1, z0, argb);
        line(vc, pose, x1, y1, z0, x1, y1, z1, argb);
        line(vc, pose, x1, y1, z1, x0, y1, z1, argb);
        line(vc, pose, x0, y1, z1, x0, y1, z0, argb);
        line(vc, pose, x0, y0, z0, x0, y1, z0, argb);
        line(vc, pose, x1, y0, z0, x1, y1, z0, argb);
        line(vc, pose, x1, y0, z1, x1, y1, z1, argb);
        line(vc, pose, x0, y0, z1, x0, y1, z1, argb);
    }

    private static void line(com.mojang.blaze3d.vertex.VertexConsumer vc, PoseStack.Pose pose,
                             float x0, float y0, float z0, float x1, float y1, float z1, int argb) {
        float dx = x1 - x0, dy = y1 - y0, dz = z1 - z0;
        float len = (float) Math.sqrt(dx * dx + dy * dy + dz * dz);
        if (len < 1.0E-5f) return;
        vc.addVertex(pose, x0, y0, z0).setColor(argb).setNormal(pose, dx / len, dy / len, dz / len).setLineWidth(1.5f);
        vc.addVertex(pose, x1, y1, z1).setColor(argb).setNormal(pose, dx / len, dy / len, dz / len).setLineWidth(1.5f);
    }

    // --- PacketCriticals & WTap & Input ---

    public static boolean canPacketCrit(Player player) {
        return PACKET_CRITS.enabled() && player != null && (!PC_IN_AIR_ONLY.enabled() || !player.onGround());
    }

    public static void beforeAttack(Player player, Entity target) {
        Minecraft mc = Minecraft.getInstance();
        if (player == null || player != mc.player || mc.getConnection() == null) {
            return;
        }
        // Aura uses a real falling tick. An extra movement packet here splits the attack's tick.
        if (canPacketCrit(player) && !AttackAura.automatedAttack()) {
            mc.getConnection().send(new ServerboundMovePlayerPacket.PosRot(
                player.getX(),
                player.getY() - CRITICAL_OFFSET,
                player.getZ(),
                player.getYRot(),
                player.getXRot(),
                false,
                player.horizontalCollision
            ));
        }
        if (W_TAP.enabled() && player.isSprinting() && player.getAttackStrengthScale(0.5f) > 0.9f) {
            suppressForwardTicks = Math.max(suppressForwardTicks, 1);
        }
    }

    public static void requestForwardSuppress(int ticks) {
        if (ticks > 0) {
            suppressForwardTicks = Math.max(suppressForwardTicks, ticks);
        }
    }

    public static void applyInput(LocalPlayer player) {
        Minecraft mc = Minecraft.getInstance();
        if (player == null || player != mc.player || player.input == null) {
            return;
        }
        if (suppressForwardTicks > 0) {
            suppressForwardTicks--;
            Vec2 mv = player.input.getMoveVector();
            if (mv.y > 0.0f) {
                Input ki = player.input.keyPresses;
                Input suppressed = AuraMovement.withoutForward(ki);
                player.input.keyPresses = suppressed;
                ((AuraInputAccess) player.input).mardexx$moveVector(AuraMovement.vector(suppressed));
            }
        }
        if (jumpResetPending && NO_VELOCITY.enabled() && NV_TYPE.value().equals("Jump reset")) {
            if (player.onGround()) {
                jumpResetPending = false;
                Input ki = player.input.keyPresses;
                player.input.keyPresses = new Input(ki.forward(), ki.backward(), ki.left(), ki.right(), true, ki.shift(), ki.sprint());
            } else if (player.hurtTime <= 0) {
                jumpResetPending = false;
            }
        }
    }
}
