package ua.mardexx.retard.visual;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.projectile.arrow.ThrownTrident;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.ui.VisualUi;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Particles: 1.16.5-faithful upright glowing particles (Hearts, Snowflakes, Dollars, Stars, Jingle).
 */
public final class ParticlesFeature {
    private static final class CustomParticle {
        double x, y, z;
        double px, py, pz;
        double vx, vy, vz;
        float colorOffset;
        long createdMs;
        long lifeMs;
        boolean gravity;
    }

    private static Modules.Entry module;
    private static Modules.Option mode;
    private static Modules.Option idle;
    private static Modules.Option running;
    private static Modules.Option fallingPearl;
    private static Modules.Option fallingTrident;
    private static Modules.Option fallingArrow;
    private static Modules.Option totemBreak;
    private static Modules.Option crit;
    private static Modules.Option amount;
    private static Modules.Option brightness;

    private static final List<CustomParticle> PARTICLES = new ArrayList<>();

    private ParticlesFeature() {
    }

    public static void init() {
        module = Modules.implement("Particles");
        mode = module.choice("mode", "Mode", "Stars", "Hearts", "Snowflakes", "Dollars", "Stars", "Bells");
        idle = VisualRender.groupBool(module, "addOn", "idle", "Idle", true);
        running = VisualRender.groupBool(module, "addOn", "running", "Running", false);
        fallingPearl = VisualRender.groupBool(module, "addOn", "fallingPearl", "Pearl landing", false);
        fallingTrident = VisualRender.groupBool(module, "addOn", "fallingTrident", "Trident landing", false);
        fallingArrow = VisualRender.groupBool(module, "addOn", "fallingArrow", "Arrow landing", false);
        totemBreak = VisualRender.groupBool(module, "addOn", "totemBreak", "Totem pop", false);
        crit = VisualRender.groupBool(module, "addOn", "crit", "Critical hit", false);
        VisualRender.group(module, "addOn", "Spawn on",
            idle, running, fallingPearl, fallingTrident, fallingArrow, totemBreak, crit);
        amount = module.number("amount", "Count", 10.0, 10.0, 50.0, 5.0)
            .visibleWhen(() -> idle.enabled());
        brightness = module.number("brightness", "Brightness", 1.0, 1.0, 2.0, 0.1);

        AttackEntityCallback.EVENT.register((player, world, hand, target, hit) -> {
            if (world.isClientSide() && enabled() && crit.enabled() && player == Minecraft.getInstance().player) {
                if (player.fallDistance > 0.0f && !player.onGround() && !player.onClimbable()) {
                    spawnCritBurst(target);
                }
            }
            return InteractionResult.PASS;
        });
    }

    public static boolean enabled() {
        return module != null && module.enabled();
    }

    public static void onCrit(double x, double y, double z) {
        if (enabled() && crit != null && crit.enabled()) {
            spawnBurst(x, y, z, 12, 0.09, true);
        }
    }

    public static void onTotemPop(double x, double y, double z) {
        if (enabled() && totemBreak != null && totemBreak.enabled()) {
            spawnBurst(x, y + 1.0, z, 30, 0.14, true);
        }
    }

    public static void spawnCritBurst(Entity target) {
        if (target != null) {
            spawnBurst(target.getX(), target.getY() + target.getBbHeight() * 0.5, target.getZ(), 20, 0.11, true);
        }
    }

    public static void onTick(Minecraft mc) {
        if (!enabled() || mc.level == null || mc.player == null) {
            PARTICLES.clear();
            return;
        }
        long now = Util.getMillis();
        ThreadLocalRandom rng = ThreadLocalRandom.current();

        double speedSq = mc.player.getDeltaMovement().horizontalDistanceSqr();
        boolean moving = speedSq > 0.002;
        if (moving && running.enabled()) {
            spawnSingle(
                mc.player.getX() + rng.nextDouble(-0.35, 0.35),
                mc.player.getY() + rng.nextDouble(0.1, 1.4),
                mc.player.getZ() + rng.nextDouble(-0.35, 0.35),
                rng.nextDouble(-0.02, 0.02), rng.nextDouble(0.01, 0.035), rng.nextDouble(-0.02, 0.02),
                2000L, false
            );
        }

        if (idle.enabled()) {
            int maxAmbient = (int) Math.round(amount.number());
            int spawns = Math.max(1, maxAmbient / 10);
            if (PARTICLES.size() < maxAmbient * 4) {
                for (int i = 0; i < spawns; i++) {
                    if (rng.nextInt(3) == 0) {
                        spawnSingle(
                            mc.player.getX() + rng.nextDouble(-5.5, 5.5),
                            mc.player.getY() + rng.nextDouble(0.2, 3.2),
                            mc.player.getZ() + rng.nextDouble(-5.5, 5.5),
                            rng.nextDouble(-0.015, 0.015), rng.nextDouble(-0.01, 0.015), rng.nextDouble(-0.015, 0.015),
                            3200L, false
                        );
                    }
                }
            }
        }

        for (Entity e : mc.level.entitiesForRendering()) {
            if (e.getDeltaMovement().lengthSqr() < 0.004) {
                continue;
            }
            if ((fallingPearl.enabled() && e instanceof ThrownEnderpearl)
                || (fallingTrident.enabled() && e instanceof ThrownTrident)
                || (fallingArrow.enabled() && e instanceof AbstractArrow)) {
                spawnSingle(e.getX(), e.getY(), e.getZ(),
                    rng.nextDouble(-0.02, 0.02), rng.nextDouble(-0.01, 0.03), rng.nextDouble(-0.02, 0.02),
                    1800L, false);
            }
        }

        Iterator<CustomParticle> it = PARTICLES.iterator();
        while (it.hasNext()) {
            CustomParticle p = it.next();
            if (now - p.createdMs >= p.lifeMs) {
                it.remove();
                continue;
            }
            stepParticle(mc, p);
        }
    }

    private static void spawnBurst(double x, double y, double z, int count, double speed, boolean gravity) {
        ThreadLocalRandom rng = ThreadLocalRandom.current();
        for (int i = 0; i < count; i++) {
            spawnSingle(x, y, z,
                rng.nextDouble(-speed, speed),
                rng.nextDouble(0.02, speed * 1.25),
                rng.nextDouble(-speed, speed),
                2200L, gravity);
        }
    }

    private static void spawnSingle(double x, double y, double z, double vx, double vy, double vz, long lifeMs, boolean gravity) {
        if (PARTICLES.size() > 450) {
            PARTICLES.remove(0);
        }
        ThreadLocalRandom rng = ThreadLocalRandom.current();
        CustomParticle p = new CustomParticle();
        p.x = x;
        p.y = y;
        p.z = z;
        p.px = x;
        p.py = y;
        p.pz = z;
        p.vx = vx;
        p.vy = vy;
        p.vz = vz;
        p.colorOffset = rng.nextFloat() * 360.0f;
        p.createdMs = Util.getMillis();
        p.lifeMs = lifeMs;
        p.gravity = gravity;
        PARTICLES.add(p);
    }

    public static void renderWorld(Minecraft mc, PoseStack poseStack, MultiBufferSource consumers) {
        if (!enabled() || mc.level == null || PARTICLES.isEmpty()) {
            return;
        }
        long now = Util.getMillis();
        float partial = mc.getDeltaTracker().getGameTimeDeltaPartialTick(true);
        Camera camera = mc.gameRenderer.getMainCamera();
        if (camera == null || !camera.isInitialized()) {
            return;
        }
        Identifier tex = textureForMode();
        RenderType type = VisualRender.textured(tex, true, true);
        VertexConsumer vc = consumers.getBuffer(type);
        float bright = brightness != null ? (float) brightness.number() : 1.0f;
        // 1.16.5 scale(-0.04) * 6x6 quad => 0.24 diameter => 0.12 halfSize
        float halfSize = 0.12f;

        try {
            for (CustomParticle p : PARTICLES) {
                long age = now - p.createdMs;
                if (age >= p.lifeMs) {
                    continue;
                }
                float t = Mth.clamp(age / (float) p.lifeMs, 0.0f, 1.0f);
                float fade = t < 0.1f ? (t / 0.1f) : (1.0f - (t - 0.1f) / 0.9f);
                int baseAlpha = Mth.clamp((int) (fade * 255.0f), 0, 255);
                if (baseAlpha <= 3) {
                    continue;
                }
                double ix = Mth.lerp(partial, p.px, p.x);
                double iy = Mth.lerp(partial, p.py, p.y) + 0.205;
                double iz = Mth.lerp(partial, p.pz, p.z);

                int themeCol = VisualUi.theme(p.colorOffset);
                int col1 = VisualUi.withAlpha(themeCol, baseAlpha);
                int col2 = VisualUi.withAlpha(themeCol, Mth.clamp((int) (baseAlpha * (0.45f + (bright - 1.0f) * 0.55f)), 0, 255));

                // Draw upright two-layer additive glow just like 1.16.5 Particles (no Z spin)
                VisualRender.texturedBillboard(vc, poseStack, camera, ix, iy, iz, halfSize, 0.0f, col1);
                VisualRender.texturedBillboard(vc, poseStack, camera, ix, iy, iz, halfSize, 0.0f, col2);
            }
        } finally {
            VisualRender.endBatch(consumers, type);
        }
    }

    private static void stepParticle(Minecraft mc, CustomParticle p) {
        p.px = p.x;
        p.py = p.y;
        p.pz = p.z;
        if (p.gravity) {
            p.vy -= 0.0025;
        }
        double nx = p.x + p.vx;
        double ny = p.y + p.vy;
        double nz = p.z + p.vz;

        if (!mc.level.getBlockState(BlockPos.containing(p.x, ny, p.z)).isAir()) {
            p.vy = -p.vy * 0.6;
        } else {
            p.y = ny;
        }
        if (!mc.level.getBlockState(BlockPos.containing(nx, p.y, p.z)).isAir()) {
            p.vx = -p.vx * 0.65;
        } else {
            p.x = nx;
        }
        if (!mc.level.getBlockState(BlockPos.containing(p.x, p.y, nz)).isAir()) {
            p.vz = -p.vz * 0.65;
        } else {
            p.z = nz;
        }
        p.vx *= 0.985;
        p.vz *= 0.985;
        if (!p.gravity) {
            p.vy *= 0.985;
        }
    }

    private static Identifier textureForMode() {
        return switch (String.valueOf(mode.value())) {
            case "Hearts" -> VisualRender.TEX_HEART;
            case "Snowflakes" -> VisualRender.TEX_SNOWFLAKE;
            case "Dollars" -> VisualRender.TEX_DOLLAR;
            case "Bells" -> VisualRender.TEX_GLOW;
            default -> VisualRender.TEX_STAR;
        };
    }
}
