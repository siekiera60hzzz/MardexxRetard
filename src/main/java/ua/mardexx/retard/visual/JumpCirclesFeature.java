package ua.mardexx.retard.visual;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;
import net.minecraft.world.phys.Vec3;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.ui.VisualUi;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * JumpCircles: 1.16.5-faithful two-pass additive neon ground ring when the local player jumps.
 */
public final class JumpCirclesFeature {
    private static final class Circle {
        final Vec3 pos;
        final long createdMs;

        Circle(Vec3 pos, long createdMs) {
            this.pos = pos;
            this.createdMs = createdMs;
        }
    }

    private static final long EXPAND_MS = 1500L;
    private static final long LIFETIME_MS = 2700L;
    private static Modules.Entry module;
    private static Modules.Option radiusOpt;
    private static final List<Circle> CIRCLES = new ArrayList<>();
    private static boolean wasOnGround = true;

    private JumpCirclesFeature() {
    }

    public static void init() {
        module = Modules.implement("JumpCircles");
        radiusOpt = module.number("radius", "Radius", 1.5, 1.0, 2.0, 0.1);
    }

    public static boolean enabled() {
        return module != null && module.enabled();
    }

    public static void onTick(Minecraft mc) {
        if (!enabled() || mc.level == null || mc.player == null) {
            CIRCLES.clear();
            wasOnGround = true;
            return;
        }
        long now = Util.getMillis();
        CIRCLES.removeIf(c -> now - c.createdMs > LIFETIME_MS);

        boolean onGround = mc.player.onGround();
        if (wasOnGround && !onGround && mc.player.getDeltaMovement().y > 0.08) {
            CIRCLES.add(new Circle(new Vec3(mc.player.getX(), mc.player.getY() + 0.002, mc.player.getZ()), now));
        }
        wasOnGround = onGround;
    }

    public static void renderWorld(Minecraft mc, PoseStack poseStack, MultiBufferSource consumers) {
        if (!enabled() || CIRCLES.isEmpty() || mc.level == null) {
            return;
        }
        long now = Util.getMillis();
        Vec3 cam = VisualRender.cameraPos(mc);
        RenderType type = VisualRender.textured(VisualRender.TEX_JUMP, true, true);
        VertexConsumer vc = consumers.getBuffer(type);
        float maxRadius = radiusOpt != null ? (float) radiusOpt.number() : 1.5f;

        try {
            Iterator<Circle> it = CIRCLES.iterator();
            while (it.hasNext()) {
                Circle c = it.next();
                long age = now - c.createdMs;
                if (age >= LIFETIME_MS) {
                    continue;
                }
                float growT = Mth.clamp(age / (float) EXPAND_MS, 0.0f, 1.0f);
                float growEase = 1.0f - (float) Math.pow(1.0f - growT, 3.0);
                float size = maxRadius * growEase * 1.9f;
                float half = size * 0.5f;

                float fade = age < EXPAND_MS
                    ? 1.0f
                    : 1.0f - Mth.clamp((age - EXPAND_MS) / (float) (LIFETIME_MS - EXPAND_MS), 0.0f, 1.0f);
                int alphaByte = Mth.clamp((int) (fade * 255.0f), 0, 255);
                if (alphaByte <= 2) {
                    continue;
                }

                poseStack.pushPose();
                poseStack.translate(c.pos.x - cam.x, c.pos.y - cam.y, c.pos.z - cam.z);
                PoseStack.Pose pose = poseStack.last();

                int c0 = VisualUi.withAlpha(VisualUi.theme(0.0f), alphaByte);
                int c1 = VisualUi.withAlpha(VisualUi.theme(90.0f), alphaByte);
                int c2 = VisualUi.withAlpha(VisualUi.theme(180.0f), alphaByte);
                int c3 = VisualUi.withAlpha(VisualUi.theme(270.0f), alphaByte);

                for (int layer = 0; layer < 2; layer++) {
                    vc.addVertex(pose, -half, 0.0f, -half).setUv(0.0f, 0.0f).setColor(c0);
                    vc.addVertex(pose, -half, 0.0f, half).setUv(0.0f, 1.0f).setColor(c1);
                    vc.addVertex(pose, half, 0.0f, half).setUv(1.0f, 1.0f).setColor(c2);
                    vc.addVertex(pose, half, 0.0f, -half).setUv(1.0f, 0.0f).setColor(c3);
                }

                poseStack.popPose();
            }
        } finally {
            VisualRender.endBatch(consumers, type);
        }
    }
}
