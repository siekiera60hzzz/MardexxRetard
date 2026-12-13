package ua.mardexx.retard.visual;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.friends.FriendFeatures;
import ua.mardexx.retard.ui.VisualUi;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;

/**
 * Trails: 1.16.5-faithful translucent multi-player theme trails with bright top and bottom strips.
 */
public final class TrailsFeature {
    private static final class Sample {
        final Vec3 pos;
        final float height;
        final long timeMs;

        Sample(Vec3 pos, float height, long timeMs) {
            this.pos = pos;
            this.height = height;
            this.timeMs = timeMs;
        }
    }

    private static Modules.Entry module;
    private static Modules.Option showPlayers, showFriends, showInvisibles, showSelf;
    private static Modules.Option length;
    private static final Map<UUID, Deque<Sample>> TRAILS = new HashMap<>();

    private TrailsFeature() {
    }

    public static void init() {
        module = Modules.implement("Trails");
        showPlayers = VisualRender.groupBool(module, "show", "players", "Players", false);
        showFriends = VisualRender.groupBool(module, "show", "friends", "Friends", true);
        showInvisibles = VisualRender.groupBool(module, "show", "invisibles", "Invisible", false);
        showSelf = VisualRender.groupBool(module, "show", "self", "Self", true);
        VisualRender.group(module, "show", "Show", showPlayers, showFriends, showInvisibles, showSelf);
        length = module.number("length", "Length", 2.0, 2.0, 4.0, 0.5);
    }

    public static boolean enabled() {
        return module != null && module.enabled();
    }

    private static boolean shouldTrack(Minecraft mc, Player p) {
        if (!p.isAlive()) {
            return false;
        }
        if (p == mc.player) {
            return showSelf.enabled();
        }
        if (!showInvisibles.enabled() && p.isInvisible()) {
            return false;
        }
        if (FriendFeatures.isFriend(p.getScoreboardName())) {
            return showFriends.enabled();
        }
        return showPlayers.enabled();
    }

    public static void onTick(Minecraft mc) {
        if (!enabled() || mc.level == null || mc.player == null) {
            TRAILS.clear();
            return;
        }
        long now = Util.getMillis();
        long maxAgeMs = Math.max(200L, (long) ((length != null ? length.number() : 2.0) * 140.0 + 180.0));

        for (Player p : mc.level.players()) {
            boolean isLocal = p == mc.player;
            boolean firstPerson = mc.options.getCameraType().isFirstPerson() && !ThirdPersonFeature.enabled();
            if ((isLocal && firstPerson) || !shouldTrack(mc, p)) {
                TRAILS.remove(p.getUUID());
                continue;
            }
            Deque<Sample> list = TRAILS.computeIfAbsent(p.getUUID(), k -> new ArrayDeque<>());
            while (!list.isEmpty() && now - list.peekFirst().timeMs > maxAgeMs) {
                list.removeFirst();
            }
            Vec3 pos = p.position();
            float h = p.isCrouching() ? p.getBbHeight() - 0.15f : p.getBbHeight();
            if (list.isEmpty() || list.peekLast().pos.distanceToSqr(pos) > 0.0025) {
                list.addLast(new Sample(pos, h, now));
            }
        }

        Iterator<Map.Entry<UUID, Deque<Sample>>> it = TRAILS.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<UUID, Deque<Sample>> e = it.next();
            if (mc.level.getPlayerByUUID(e.getKey()) == null && e.getValue().isEmpty()) {
                it.remove();
            } else {
                while (!e.getValue().isEmpty() && now - e.getValue().peekFirst().timeMs > maxAgeMs) {
                    e.getValue().removeFirst();
                }
            }
        }
    }

    public static void renderWorld(Minecraft mc, PoseStack poseStack, MultiBufferSource consumers, float partialTick) {
        if (!enabled() || mc.level == null || mc.player == null || TRAILS.isEmpty()) {
            return;
        }
        boolean firstPerson = mc.options.getCameraType().isFirstPerson() && !ThirdPersonFeature.enabled();
        long now = Util.getMillis();
        long maxAgeMs = Math.max(200L, (long) ((length != null ? length.number() : 2.0) * 140.0 + 180.0));
        Vec3 cam = VisualRender.cameraPos(mc);
        RenderType fillType = VisualRender.fill(true);
        PoseStack.Pose pose = poseStack.last();

        VertexConsumer vc = consumers.getBuffer(fillType);
        try {
            for (Map.Entry<UUID, Deque<Sample>> entry : TRAILS.entrySet()) {
                Deque<Sample> samples = entry.getValue();
                if (samples.size() < 2) {
                    continue;
                }
                boolean isLocal = entry.getKey().equals(mc.player.getUUID());
                if (isLocal && firstPerson) {
                    continue;
                }
                Sample prev = null;
                int prevWallCol = 0;
                int prevEdgeCol = 0;
                int idx = 0;

                for (Sample cur : samples) {
                    if (isLocal && firstPerson && cur.pos.distanceToSqr(cam) < 0.4) {
                        prev = null;
                        continue;
                    }
                    float ageFrac = Mth.clamp(1.0f - (now - cur.timeMs) / (float) maxAgeMs, 0.0f, 1.0f);
                    int themeCol = VisualUi.theme(idx * 14.0f);
                    int wallCol = VisualUi.withAlpha(themeCol, (int) (ageFrac * 115.0f));
                    int edgeCol = VisualUi.withAlpha(themeCol, (int) (ageFrac * 220.0f));

                    if (prev != null) {
                        float x0 = (float) (prev.pos.x - cam.x);
                        float y0 = (float) (prev.pos.y - cam.y);
                        float z0 = (float) (prev.pos.z - cam.z);
                        float h0 = prev.height;

                        float x1 = (float) (cur.pos.x - cam.x);
                        float y1 = (float) (cur.pos.y - cam.y);
                        float z1 = (float) (cur.pos.z - cam.z);
                        float h1 = cur.height;

                        // Main translucent ribbon
                        vc.addVertex(pose, x0, y0, z0).setColor(prevWallCol);
                        vc.addVertex(pose, x0, y0 + h0, z0).setColor(prevWallCol);
                        vc.addVertex(pose, x1, y1 + h1, z1).setColor(wallCol);
                        vc.addVertex(pose, x1, y1, z1).setColor(wallCol);

                        // Crisp bottom strip (1.5% height)
                        float bh0 = h0 * 0.015f;
                        float bh1 = h1 * 0.015f;
                        vc.addVertex(pose, x0, y0, z0).setColor(prevEdgeCol);
                        vc.addVertex(pose, x0, y0 + bh0, z0).setColor(prevEdgeCol);
                        vc.addVertex(pose, x1, y1 + bh1, z1).setColor(edgeCol);
                        vc.addVertex(pose, x1, y1, z1).setColor(edgeCol);

                        // Crisp top strip (1.5% height)
                        vc.addVertex(pose, x0, y0 + h0, z0).setColor(prevEdgeCol);
                        vc.addVertex(pose, x0, y0 + h0 - bh0, z0).setColor(prevEdgeCol);
                        vc.addVertex(pose, x1, y1 + h1 - bh1, z1).setColor(edgeCol);
                        vc.addVertex(pose, x1, y1 + h1, z1).setColor(edgeCol);
                    }
                    prev = cur;
                    prevWallCol = wallCol;
                    prevEdgeCol = edgeCol;
                    idx++;
                }
            }
        } finally {
            VisualRender.endBatch(consumers, fillType);
        }
    }
}
