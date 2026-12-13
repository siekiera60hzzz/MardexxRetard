package ua.mardexx.retard.misc;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.LineEvent;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.common.ClientboundResourcePackPushPacket;
import net.minecraft.network.protocol.common.ServerboundResourcePackPacket;
import net.minecraft.network.protocol.game.ClientboundSetTimePacket;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.entity.BarrelBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BrewingStandBlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.DispenserBlockEntity;
import net.minecraft.world.level.block.entity.EnderChestBlockEntity;
import net.minecraft.world.level.block.entity.HopperBlockEntity;
import net.minecraft.world.level.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.ReadOnlyScoreInfo;
import net.minecraft.world.scores.Scoreboard;
import org.joml.Matrix4f;
import org.lwjgl.glfw.GLFW;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.mixin.misc.MiscMinecraftAccess;
import ua.mardexx.retard.ui.NotificationHud;
import ua.mardexx.retard.ui.VisualUi;
import ua.mardexx.retard.visual.VisualRender;

/**
 * Core Miscellaneous modules: NoServerRotation, SRPSpoofer, InventoryPlus, AirPlace, OpenWalls,
 * TapeMouse, KTLeave, TickRateSync, Scoreboard Health, ToggleSounds, PartyPoint, DiscordActivity, IRC, VoiceChat.
 */
public final class MiscModules {
    private static final Modules.Entry NO_SERVER_ROT = Modules.implement("NoServerRotation");

    private static final Modules.Entry SRP_SPOOFER = Modules.implement("SRPSpoofer");
    private static final Modules.Option UNLOCK_RP = SRP_SPOOFER.bool("unlockResourcepackChange", "Allow resource pack changes", true);

    private static final Modules.Entry INVENTORY_PLUS = Modules.implement("InventoryPlus");

    private static final Modules.Entry AIR_PLACE = Modules.implement("AirPlace");
    private static final Modules.Option AIR_DIST = AIR_PLACE.number("distance", "Distance", 4.5, 3.0, 4.5, 0.5);

    private static final Modules.Entry OPEN_WALLS = Modules.implement("OpenWalls");

    private static final Modules.Entry TAPE_MOUSE = Modules.implement("TapeMouse");
    private static final Modules.Option TAPE_DELAY = TAPE_MOUSE.number("delaySeconds", "Delay (sec)", 26.0, 0.1, 60.0, 0.5);
    private static final Modules.Option TAPE_RANDOM = TAPE_MOUSE.bool("randomize", "Randomization", false);
    private static final Modules.Option TAPE_STRENGTH = TAPE_MOUSE.number("randomizeStrength", "Randomization strength", 1.0, 1.0, 10.0, 1.0)
        .visibleWhen(TAPE_RANDOM::enabled);
    private static final Modules.Option TAPE_KEY = TAPE_MOUSE.choice("key", "Key", "Right", "Left", "Right");

    private static final Modules.Entry TICK_RATE_SYNC = Modules.implement("TickRateSync");
    private static final Modules.Entry SCOREBOARD_HEALTH = Modules.implement("Scoreboard Health");

    private static final Modules.Entry TOGGLE_SOUNDS = Modules.implement("ToggleSounds");
    private static final Modules.Option SOUND_TYPE = TOGGLE_SOUNDS.choice(
        "soundType", "Sound type", "Type 4", "Type 1", "Type 2", "Type 3", "Type 4", "Type 5", "Custom");
    private static final Modules.Option SOUND_VOLUME = TOGGLE_SOUNDS.number("volume", "Volume", 0.8, 0.4, 1.0, 0.1);

    private static final Modules.Entry PARTY_POINT = Modules.implement("PartyPoint");
    private static final Modules.Option POINT_KEY = PARTY_POINT.key("pointKey", "Marker key", -1);

    private static final Modules.Entry DISCORD_ACTIVITY = Modules.implement("DiscordActivity");
    private static final Modules.Entry IRC = Modules.implement("IRC");
    private static final Modules.Entry VOICE_CHAT = Modules.implement("VoiceChat");

    private static long lastTapeMs;
    private static long nextTapeDelayMs;
    private static long lastTimePacketMs = -1L;
    private static long lastWorldTick = -1L;
    private static float estimatedTps = 20.0f;
    private static Vec3 partyPointPos;
    private static long partyPointAtMs;
    private static long lastPointPressMs;

    private MiscModules() {}

    public static void init() {
        TOGGLE_SOUNDS.action("openEnablePath", "Enable sound", () -> openSoundFolder(true))
            .visibleWhen(() -> SOUND_TYPE.value().equals("Custom"));
        TOGGLE_SOUNDS.action("openDisablePath", "Disable sound", () -> openSoundFolder(false))
            .visibleWhen(() -> SOUND_TYPE.value().equals("Custom"));
        VOICE_CHAT.action("openGuide", "Open guide", () -> chat("VoiceChat: use the client keybinds to control the microphone and local voice channel."));
        VOICE_CHAT.action("openSettings", "Open settings", () -> chat("VoiceChat: local proxy channel " + (VOICE_CHAT.enabled() ? "active" : "off") + "."));

        ClientPlayConnectionEvents.JOIN.register((handler, sender, mc) -> resetState());
        ClientPlayConnectionEvents.DISCONNECT.register((handler, mc) -> resetState());
        ClientTickEvents.END_CLIENT_TICK.register(MiscModules::tick);
        ClientSendMessageEvents.ALLOW_CHAT.register(msg -> !handleIrcCommand(msg));
        HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("mardexx", "party_point"), MiscModules::renderPartyPointHud);
    }

    public static boolean handleIrcCommand(String msg) {
        if (IRC.enabled() && msg != null && msg.toLowerCase(Locale.ROOT).startsWith(".irc")) {
            String text = msg.length() > 4 ? msg.substring(4).trim() : "";
            chat(text.isEmpty() ? "Usage: .irc <message>" : "[IRC] " + text);
            return true;
        }
        return false;
    }

    private static void tick(Minecraft mc) {
        if (mc.player == null || mc.level == null) {
            return;
        }
        if (TAPE_MOUSE.enabled() && mc.screen == null && !mc.player.isUsingItem()) {
            long now = Util.getMillis();
            if (nextTapeDelayMs <= 0L) {
                scheduleTapeDelay();
            }
            if (now - lastTapeMs >= nextTapeDelayMs) {
                lastTapeMs = now;
                scheduleTapeDelay();
                MiscMinecraftAccess access = (MiscMinecraftAccess) mc;
                if (TAPE_KEY.value().equals("Left")) {
                    access.mardexx$startAttack();
                } else {
                    access.mardexx$startUseItem();
                }
            }
        }
    }

    private static void scheduleTapeDelay() {
        long base = Math.round(TAPE_DELAY.number() * 1000.0);
        long jitter = TAPE_RANDOM.enabled()
            ? Math.round(ThreadLocalRandom.current().nextDouble() * Math.max(1.0, TAPE_STRENGTH.number()) * 100.0)
            : 0L;
        nextTapeDelayMs = Math.max(50L, base + jitter);
    }

    public static boolean onInput(Minecraft mc, int code, int action) {
        if (action != GLFW.GLFW_PRESS || code < 0 || mc.player == null || mc.level == null || mc.screen != null) {
            return false;
        }
        if (PARTY_POINT.enabled() && code == (int) POINT_KEY.number()) {
            long now = Util.getMillis();
            if (now - lastPointPressMs >= 750L) {
                Vec3 eye = mc.player.getEyePosition();
                Vec3 dir = mc.player.getViewVector(1.0f);
                Vec3 end = eye.add(dir.scale(256.0));
                var eHit = ProjectileUtil.getEntityHitResult(mc.player, eye, end,
                    new AABB(eye, end).inflate(1.0), e -> e != mc.player && e.isPickable(), 256.0 * 256.0);
                if (eHit != null) {
                    partyPointPos = eHit.getLocation();
                    partyPointAtMs = now;
                    lastPointPressMs = now;
                    chat("Marker placed on " + eHit.getEntity().getName().getString());
                    return true;
                }
                BlockHitResult bHit = mc.level.clip(new ClipContext(eye, end, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, mc.player));
                if (bHit.getType() != HitResult.Type.MISS) {
                    partyPointPos = bHit.getLocation();
                    partyPointAtMs = now;
                    lastPointPressMs = now;
                    BlockPos bp = BlockPos.containing(partyPointPos);
                    chat("Marker placed: " + bp.getX() + ", " + bp.getY() + ", " + bp.getZ());
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean onStartUseItem(Minecraft mc) {
        if (mc.player == null || mc.level == null || mc.gameMode == null || mc.player.isUsingItem()) {
            return false;
        }
        if (OPEN_WALLS.enabled() && tryOpenThroughWall(mc)) {
            return true;
        }
        if (AIR_PLACE.enabled() && tryAirPlace(mc)) {
            return true;
        }
        return false;
    }

    private static void resetState() {
        lastTimePacketMs = -1L;
        lastWorldTick = -1L;
        estimatedTps = 20.0f;
        partyPointPos = null;
    }

    private static boolean tryAirPlace(Minecraft mc) {
        if (mc.hitResult != null && mc.hitResult.getType() != HitResult.Type.MISS) {
            return false;
        }
        double dist = AIR_DIST.number();
        Vec3 eye = mc.player.getEyePosition();
        Vec3 dir = mc.player.getViewVector(1.0f);
        BlockPos targetPos = BlockPos.containing(eye.add(dir.scale(dist)));
        if (!mc.level.isInWorldBounds(targetPos) || !mc.level.getBlockState(targetPos).canBeReplaced()) {
            return false;
        }
        Direction face = Direction.getApproximateNearest(dir.x, dir.y, dir.z).getOpposite();
        BlockHitResult bhr = new BlockHitResult(Vec3.atCenterOf(targetPos), face, targetPos, false);
        for (InteractionHand hand : InteractionHand.values()) {
            if (!(mc.player.getItemInHand(hand).getItem() instanceof BlockItem)) {
                continue;
            }
            var res = mc.gameMode.useItemOn(mc.player, hand, bhr);
            if (res.consumesAction()) {
                mc.player.swing(hand);
                return true;
            }
        }
        return false;
    }

    private static boolean tryOpenThroughWall(Minecraft mc) {
        if (mc.hitResult instanceof BlockHitResult direct && direct.getType() == HitResult.Type.BLOCK
            && isContainerEntity(mc.level.getBlockEntity(direct.getBlockPos()))) {
            return false;
        }
        Vec3 eye = mc.player.getEyePosition();
        Vec3 dir = mc.player.getViewVector(1.0f);
        double reach = mc.player.blockInteractionRange() + 0.5;
        Vec3 end = eye.add(dir.scale(reach));
        BlockPos bestPos = null;
        BlockHitResult bestHit = null;
        double bestDistSq = Double.MAX_VALUE;

        BlockPos center = mc.player.blockPosition();
        int r = (int) Math.ceil(reach);
        for (BlockPos pos : BlockPos.betweenClosed(center.offset(-r, -r, -r), center.offset(r, r, r))) {
            BlockEntity be = mc.level.getBlockEntity(pos);
            if (!isContainerEntity(be)) {
                continue;
            }
            if (eye.distanceToSqr(Vec3.atCenterOf(pos)) > reach * reach) {
                continue;
            }
            var shape = mc.level.getBlockState(pos).getShape(mc.level, pos);
            BlockHitResult hit = shape.clip(eye, end, pos);
            if (hit != null) {
                double dSq = eye.distanceToSqr(hit.getLocation());
                if (dSq < bestDistSq) {
                    bestDistSq = dSq;
                    bestPos = pos.immutable();
                    bestHit = hit;
                }
            }
        }
        if (bestPos != null && bestHit != null) {
            var res = mc.gameMode.useItemOn(mc.player, InteractionHand.MAIN_HAND, bestHit);
            if (res.consumesAction()) {
                mc.player.swing(InteractionHand.MAIN_HAND);
                return true;
            }
        }
        return false;
    }

    private static boolean isContainerEntity(BlockEntity be) {
        return be instanceof ChestBlockEntity
            || be instanceof EnderChestBlockEntity
            || be instanceof ShulkerBoxBlockEntity
            || be instanceof BarrelBlockEntity
            || be instanceof AbstractFurnaceBlockEntity
            || be instanceof HopperBlockEntity
            || be instanceof DispenserBlockEntity
            || be instanceof BrewingStandBlockEntity;
    }

    public static boolean noServerRotation() {
        return NO_SERVER_ROT.enabled();
    }

    public static boolean handleResourcePackPush(Minecraft mc, ClientboundResourcePackPushPacket packet) {
        if (!SRP_SPOOFER.enabled() || mc.getConnection() == null) {
            return false;
        }
        mc.getConnection().send(new ServerboundResourcePackPacket(packet.id(), ServerboundResourcePackPacket.Action.ACCEPTED));
        mc.getConnection().send(new ServerboundResourcePackPacket(packet.id(), ServerboundResourcePackPacket.Action.SUCCESSFULLY_LOADED));
        if (UNLOCK_RP.enabled() && mc.getCurrentServer() != null) {
            mc.getCurrentServer().setResourcePackStatus(net.minecraft.client.multiplayer.ServerData.ServerPackStatus.ENABLED);
        }
        return true;
    }

    public static boolean cancelContainerClose(Minecraft mc, ServerboundContainerClosePacket packet) {
        if (!INVENTORY_PLUS.enabled() || mc.player == null || packet.getContainerId() != 0) {
            return false;
        }
        for (int slot = 1; slot <= 4; slot++) {
            if (!mc.player.inventoryMenu.getSlot(slot).getItem().isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public static void onTimePacket(ClientboundSetTimePacket packet) {
        long now = Util.getMillis();
        long worldTick = packet.gameTime();
        if (lastTimePacketMs > 0L && worldTick > lastWorldTick) {
            long elapsedMs = Math.max(50L, now - lastTimePacketMs);
            float tps = (worldTick - lastWorldTick) * 1000.0f / elapsedMs;
            estimatedTps = Mth.clamp(estimatedTps * 0.6f + Mth.clamp(tps, 1.0f, 20.0f) * 0.4f, 1.0f, 20.0f);
        }
        lastTimePacketMs = now;
        lastWorldTick = worldTick;
    }

    public static float tickRate() {
        return TICK_RATE_SYNC.enabled() ? estimatedTps : 20.0f;
    }

    public static int scaledAttackTicks(int baseTicks) {
        if (!TICK_RATE_SYNC.enabled()) {
            return baseTicks;
        }
        float tps = Mth.clamp(estimatedTps, 1.0f, 20.0f);
        return Math.max(baseTicks, Math.round(baseTicks * (20.0f / tps)));
    }

    public static float resolveHealth(LivingEntity entity) {
        float vanilla = entity.getHealth();
        if (!SCOREBOARD_HEALTH.enabled() || !(entity instanceof Player player) || Minecraft.getInstance().level == null) {
            return vanilla;
        }
        Scoreboard sb = Minecraft.getInstance().level.getScoreboard();
        Objective obj = sb.getDisplayObjective(DisplaySlot.BELOW_NAME);
        if (obj == null) {
            for (Objective candidate : sb.getObjectives()) {
                String name = candidate.getName().toLowerCase(Locale.ROOT);
                if (name.contains("health") || name.equals("hp")) {
                    obj = candidate;
                    break;
                }
            }
        }
        if (obj == null) {
            return vanilla;
        }
        ReadOnlyScoreInfo score = sb.getPlayerScoreInfo(player, obj);
        if (score == null || score.value() <= 0) {
            return vanilla;
        }
        return score.value();
    }

    public static void onModuleToggle(boolean enabled) {
        Minecraft mc = Minecraft.getInstance();
        if (!TOGGLE_SOUNDS.enabled() || mc.level == null) {
            return;
        }
        String mode = SOUND_TYPE.value();
        float vol = (float) Math.clamp(SOUND_VOLUME.number(), 0.4, 1.0);
        if ("Custom".equals(mode)) {
            Path primary = soundDir().resolve(enabled ? "custom-enable-sound.wav" : "custom-disable-sound.wav");
            Path fallback = soundDir().resolve(enabled ? "custom_enable.wav" : "custom_disable.wav");
            Path file = Files.isRegularFile(primary) ? primary : fallback;
            if (Files.isRegularFile(file)) {
                playFileSound(file, vol);
                return;
            }
            chat(enabled ? "custom-enable-sound.wav was not found in the sounds folder." : "custom-disable-sound.wav was not found in the sounds folder.");
            return;
        }
        int idx = switch (mode) {
            case "Type 2" -> 1;
            case "Type 3" -> 2;
            case "Type 4" -> 3;
            case "Type 5" -> 4;
            default -> 0;
        };
        String resource = (enabled ? "enable" : "disable") + (idx == 0 ? "" : String.valueOf(idx));
        playResourceSound(resource, vol);
    }

    private static Path soundDir() {
        return FabricLoader.getInstance().getConfigDir().resolve("mardexx/sounds");
    }

    private static void openSoundFolder(boolean enable) {
        try {
            Path dir = soundDir();
            Files.createDirectories(dir);
            Util.getPlatform().openPath(dir);
            chat("Sounds folder: " + dir + " (" + (enable ? "custom-enable-sound.wav" : "custom-disable-sound.wav") + ")");
        } catch (IOException e) {
            chat("Could not open sounds folder: " + e.getMessage());
        }
    }

    private static void playResourceSound(String name, float volume) {
        Thread.ofVirtual().start(() -> {
            try (InputStream data = MiscModules.class.getResourceAsStream("/assets/mardexx/sounds/" + name + ".wav")) {
                if (data != null) playClip(new BufferedInputStream(data), volume);
            } catch (Exception ignored) {
            }
        });
    }

    private static void playFileSound(Path file, float volume) {
        Thread.ofVirtual().start(() -> {
            try (InputStream data = new BufferedInputStream(Files.newInputStream(file))) {
                playClip(data, volume);
            } catch (Exception ignored) {
            }
        });
    }

    private static void playClip(InputStream stream, float volume) throws Exception {
        try (var audio = AudioSystem.getAudioInputStream(stream)) {
            Clip clip = AudioSystem.getClip();
            try {
                clip.open(audio);
                if (clip.isControlSupported(FloatControl.Type.MASTER_GAIN)) {
                    FloatControl gain = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
                    float dB = gain.getMinimum() + Math.clamp(volume, 0.0f, 1.0f) * (gain.getMaximum() - gain.getMinimum());
                    gain.setValue(Math.clamp(dB, gain.getMinimum(), gain.getMaximum()));
                }
                clip.addLineListener(ev -> {
                    if (ev.getType() == LineEvent.Type.STOP) clip.close();
                });
                clip.start();
            } catch (Exception ex) {
                clip.close();
                throw ex;
            }
        }
    }

    private static void renderPartyPointHud(GuiGraphics g, net.minecraft.client.DeltaTracker delta) {
        Minecraft mc = Minecraft.getInstance();
        if (!PARTY_POINT.enabled() || partyPointPos == null || mc.player == null || mc.level == null || mc.options.hideGui) {
            return;
        }
        long elapsed = Util.getMillis() - partyPointAtMs;
        if (elapsed > 15000L) {
            partyPointPos = null;
            return;
        }
        float scale = 2.0f / Math.max(1, mc.getWindow().getGuiScale());
        int sw = Math.max(1, Math.round(g.guiWidth() / scale));
        int sh = Math.max(1, Math.round(g.guiHeight() / scale));
        Matrix4f projView = VisualRender.createProjViewMatrix(mc, delta.getGameTimeDeltaPartialTick(false));
        if (projView == null) return;
        var pt = VisualRender.project(partyPointPos, VisualRender.cameraPos(mc), projView, sw, sh);
        if (pt == null) return;
        int dist = (int) Math.round(mc.player.position().distanceTo(partyPointPos));
        String label = "Marker (" + dist + "m)";
        g.pose().pushMatrix();
        g.pose().scale(scale, scale);
        float w = VisualUi.textWidth(VisualUi.Font.MEDIUM, 14, label) + 8.0f;
        VisualUi.box(g, pt.x() - w * 0.5f, pt.y() - 12.0f, w, 12.0f, 3.0f, 0x90101018, VisualUi.withAlpha(VisualUi.theme(0), 220));
        VisualUi.drawCenteredText(g, VisualUi.Font.MEDIUM, 14, label, pt.x(), pt.y() - 10.5f, 0xFFFFFFFF);
        g.pose().popMatrix();
    }

    static void setPartyPoint(Vec3 pos, String label) {
        partyPointPos = pos;
        partyPointAtMs = Util.getMillis();
        if (label != null && !label.isBlank()) {
            chat(label);
        }
    }

    static void chat(String msg) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.gui != null) {
            mc.gui.getChat().addMessage(Component.literal("[MardexxRetard] ").withStyle(ChatFormatting.AQUA).append(Component.literal(msg).withStyle(ChatFormatting.GRAY)));
        }
    }
}
