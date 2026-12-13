package ua.mardexx.retard.visual;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.projectile.arrow.ThrownTrident;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.EggItem;
import net.minecraft.world.item.EnderpearlItem;
import net.minecraft.world.item.ExperienceBottleItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SnowballItem;
import net.minecraft.world.item.ThrowablePotionItem;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.ui.VisualUi;

import java.util.ArrayList;
import java.util.List;

/**
 * Projectile visuals: FireworkESP, Prediction (300-tick flight simulation), and held-item Trajectory preview.
 */
public final class ProjectileVisualsFeature {
    private record SimPath(List<Vec3> points, Vec3 landing, int ticks, ItemStack icon, String subText, int lineColor, int hitColor) {
    }

    private static final ItemStack FIREWORK_ICON = new ItemStack(Items.FIREWORK_ROCKET);
    private static final ItemStack PEARL_ICON = new ItemStack(Items.ENDER_PEARL);
    private static final ItemStack TRIDENT_ICON = new ItemStack(Items.TRIDENT);
    private static final ItemStack ARROW_ICON = new ItemStack(Items.ARROW);

    private static Modules.Entry fireworkModule;
    private static Modules.Option fwShowTime;

    private static Modules.Entry predictionModule;
    private static Modules.Option predPearl;
    private static Modules.Option predArrow;
    private static Modules.Option predItems;
    private static Modules.Option predTrident;
    private static Modules.Option predColor;
    private static Modules.Option showTime;

    private static Modules.Entry trajectoryModule;
    private static Modules.Option trajLineColor;
    private static Modules.Option trajHitColor;
    private static Modules.Option trajLandingBox;

    private ProjectileVisualsFeature() {
    }

    public static void init() {
        fireworkModule = Modules.implement("FireworkESP");
        fwShowTime = fireworkModule.bool("showTime", "Show time", true);

        predictionModule = Modules.implement("Prediction");
        predPearl = VisualRender.groupBool(predictionModule, "applyTo", "enderPearl", "Ender pearl", true);
        predArrow = VisualRender.groupBool(predictionModule, "applyTo", "arrow", "Arrows", true);
        predItems = VisualRender.groupBool(predictionModule, "applyTo", "items", "Items", false);
        predTrident = VisualRender.groupBool(predictionModule, "applyTo", "trident", "Tridents", true);
        VisualRender.group(predictionModule, "applyTo", "Show for", predPearl, predArrow, predItems, predTrident);
        predColor = predictionModule.color("color", "Color", 0xFF4A8FFF);
        showTime = predictionModule.bool("showTime", "Show time", true);

        trajectoryModule = Modules.implement("Trajectory");
        trajLineColor = trajectoryModule.color("lineColor", "Line color", 0xFF4A8FFF);
        trajHitColor = trajectoryModule.color("hitColor", "Impact color", 0xFF4A8FFF);
        trajLandingBox = trajectoryModule.bool("showLandingBox", "Landing box", true);
    }

    public static void renderWorld(Minecraft mc, PoseStack poseStack, MultiBufferSource consumers, float partialTick) {
        if (mc.level == null || mc.player == null) {
            return;
        }
        Camera camera = mc.gameRenderer.getMainCamera();
        if (camera == null || !camera.isInitialized()) {
            return;
        }
        Vec3 cam = camera.position();
        PoseStack.Pose pose = poseStack.last();

        List<SimPath> predPaths = (predictionModule != null && predictionModule.enabled()) ? collectPredictions(mc, partialTick) : List.of();
        SimPath heldPath = (trajectoryModule != null && trajectoryModule.enabled()) ? simulateHeldTrajectory(mc, partialTick) : null;
        boolean needFill = !predPaths.isEmpty() || (heldPath != null && trajLandingBox.enabled());
        boolean needLines = !predPaths.isEmpty() || heldPath != null;

        if (needFill) {
            // Pass 1: filled landing boxes
            RenderType fillType = VisualRender.fill(false);
            VertexConsumer quads = consumers.getBuffer(fillType);
            try {
                for (SimPath path : predPaths) {
                    drawSimFill(path, cam, pose, quads);
                }
                if (heldPath != null && trajLandingBox.enabled()) {
                    drawSimFill(heldPath, cam, pose, quads);
                }
            } finally {
                VisualRender.endBatch(consumers, fillType);
            }
        }

        if (needLines) {
            // Pass 2: trajectories + outlines
            RenderType lineType = VisualRender.lines(false);
            VertexConsumer lines = consumers.getBuffer(lineType);
            try {
                for (SimPath path : predPaths) {
                    drawSimLines(path, cam, pose, lines, true);
                }
                if (heldPath != null) {
                    drawSimLines(heldPath, cam, pose, lines, trajLandingBox.enabled());
                }
            } finally {
                VisualRender.endBatch(consumers, lineType);
            }
        }
    }

    public static void renderHud(GuiGraphics g, float partialTick) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null || mc.options.hideGui) {
            return;
        }
        boolean fwOn = fireworkModule != null && fireworkModule.enabled();
        boolean predOn = predictionModule != null && predictionModule.enabled() && showTime.enabled();
        if (!fwOn && !predOn) {
            return;
        }
        float scale = 2.0f / Math.max(1, mc.getWindow().getGuiScale());
        int sw = Math.max(1, Math.round(g.guiWidth() / scale));
        int sh = Math.max(1, Math.round(g.guiHeight() / scale));
        Vec3 cam = VisualRender.cameraPos(mc);
        Matrix4f projView = VisualRender.createProjViewMatrix(mc, partialTick);
        if (projView == null) {
            return;
        }

        g.pose().pushMatrix();
        g.pose().scale(scale, scale);
        try {
            if (fwOn) {
                for (Entity e : mc.level.entitiesForRendering()) {
                    if (e instanceof FireworkRocketEntity fw) {
                        Vec3 p = VisualRender.interpolatedPos(fw, partialTick).add(0, 0.25, 0);
                        VisualRender.ScreenPoint pt = VisualRender.project(p, cam, projView, sw, sh);
                        if (pt == null || pt.x() < -60 || pt.x() > sw + 60 || pt.y() < -30 || pt.y() > sh + 30) {
                            continue;
                        }
                        int remainingTicks = Math.max(0, 100 - fw.tickCount);
                        float opacity = Math.clamp(1.0f - Math.max(0, fw.tickCount - 95) / 10.0f, 0.05f, 1.0f);
                        drawBadge(g, formatSeconds(remainingTicks), null, pt.x(), pt.y(), FIREWORK_ICON, fwShowTime.enabled(), opacity);
                    }
                }
            }

            if (predOn) {
                for (SimPath path : collectPredictions(mc, partialTick)) {
                    if (path.landing == null) continue;
                    VisualRender.ScreenPoint pt = VisualRender.project(path.landing.add(0, 0.25, 0), cam, projView, sw, sh);
                    if (pt == null || pt.x() < -60 || pt.x() > sw + 60 || pt.y() < -30 || pt.y() > sh + 30) {
                        continue;
                    }
                    drawBadge(g, formatSeconds(path.ticks), path.subText, pt.x(), pt.y(), path.icon, showTime.enabled(), 1.0f);
                }
            }
        } finally {
            g.pose().popMatrix();
        }
    }

    private static List<SimPath> collectPredictions(Minecraft mc, float partialTick) {
        List<SimPath> result = new ArrayList<>();
        int baseColor = predColor != null ? predColor.argb() : 0xFF4A8FFF;
        for (Entity e : mc.level.entitiesForRendering()) {
            if (e.getDeltaMovement().lengthSqr() < 0.002) {
                continue;
            }
            if (e instanceof ThrownEnderpearl && predPearl.enabled()) {
                result.add(simulate(mc, e, partialTick, 0.99, 0.03, PEARL_ICON, null, baseColor));
            } else if (e instanceof ThrownTrident && predTrident.enabled()) {
                result.add(simulate(mc, e, partialTick, 0.99, 0.05, TRIDENT_ICON, null, baseColor));
            } else if (e instanceof AbstractArrow && !(e instanceof ThrownTrident) && predArrow.enabled()) {
                result.add(simulate(mc, e, partialTick, 0.99, 0.05, ARROW_ICON, null, baseColor));
            } else if (e instanceof ItemEntity ie && predItems.enabled()) {
                result.add(simulate(mc, e, partialTick, 0.98, 0.04, ItemStack.EMPTY, ie.getItem().getHoverName().getString(), baseColor));
            }
        }
        return result;
    }

    private static SimPath simulate(Minecraft mc, Entity e, float partialTick, double drag, double gravity, ItemStack icon, String subText, int color) {
        Vec3 pos = VisualRender.interpolatedPos(e, partialTick);
        Vec3 vel = e.getDeltaMovement();
        return integratePath(mc, pos, vel, drag, gravity, e, icon, subText, color, color);
    }

    private static SimPath simulateHeldTrajectory(Minecraft mc, float partialTick) {
        ItemStack main = mc.player.getMainHandItem();
        Item item = main.getItem();
        double speed;
        double gravity;
        double drag = 0.99;

        if (item instanceof BowItem) {
            if (!mc.player.isUsingItem()) return null;
            float power = BowItem.getPowerForTime(mc.player.getTicksUsingItem());
            if (power < 0.1f) return null;
            speed = power * 3.0;
            gravity = 0.05;
        } else if (item instanceof CrossbowItem) {
            if (!CrossbowItem.isCharged(main)) return null;
            speed = 3.15;
            gravity = 0.05;
        } else if (item instanceof TridentItem) {
            if (!mc.player.isUsingItem() || mc.player.getTicksUsingItem() < 10) return null;
            speed = 2.5;
            gravity = 0.05;
        } else if (item instanceof EnderpearlItem || item instanceof SnowballItem || item instanceof EggItem) {
            speed = 1.5;
            gravity = 0.03;
        } else if (item instanceof ThrowablePotionItem || item instanceof ExperienceBottleItem) {
            speed = item instanceof ExperienceBottleItem ? 0.7 : 0.5;
            gravity = item instanceof ExperienceBottleItem ? 0.07 : 0.05;
        } else {
            return null;
        }

        Vec3 eye = mc.player.getEyePosition(partialTick).add(0, -0.1, 0);
        float yaw = mc.player.getViewYRot(partialTick);
        float pitch = mc.player.getViewXRot(partialTick);
        float f = yaw * Mth.DEG_TO_RAD;
        float g = pitch * Mth.DEG_TO_RAD;
        Vec3 dir = new Vec3(-Mth.sin(f) * Mth.cos(g), -Mth.sin(g), Mth.cos(f) * Mth.cos(g)).normalize();
        Vec3 vel = dir.scale(speed);
        return integratePath(mc, eye, vel, drag, gravity, mc.player, main, null, trajLineColor.argb(), trajHitColor.argb());
    }

    private static SimPath integratePath(Minecraft mc, Vec3 start, Vec3 vel, double drag, double gravity, Entity shooter, ItemStack icon, String subText, int lineColor, int hitColor) {
        List<Vec3> points = new ArrayList<>(64);
        Vec3 pos = start;
        Vec3 landing = null;
        points.add(pos);
        int ticks = 0;

        for (int i = 1; i <= 300; i++) {
            ticks = i;
            Vec3 next = pos.add(vel);
            BlockHitResult hit = mc.level.clip(new ClipContext(pos, next, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, shooter));
            if (hit.getType() != HitResult.Type.MISS) {
                landing = hit.getLocation();
                points.add(landing);
                break;
            }
            pos = next;
            points.add(pos);
            vel = vel.scale(drag).add(0.0, -gravity, 0.0);
        }
        return new SimPath(points, landing, ticks, icon, subText, lineColor, hitColor);
    }

    private static void drawSimFill(SimPath path, Vec3 cam, PoseStack.Pose pose, VertexConsumer quads) {
        if (path.landing != null) {
            AABB box = new AABB(path.landing.x - 0.25, path.landing.y - 0.05, path.landing.z - 0.25,
                path.landing.x + 0.25, path.landing.y + 0.05, path.landing.z + 0.25);
            VisualRender.fillBox(quads, pose, box, cam, VisualUi.withAlpha(path.hitColor, 75));
        }
    }

    private static void drawSimLines(SimPath path, Vec3 cam, PoseStack.Pose pose, VertexConsumer lines, boolean drawBox) {
        int lineCol = VisualUi.withAlpha(path.lineColor, 230);
        int hitCol = VisualUi.withAlpha(path.hitColor, 230);
        for (int i = 1; i < path.points.size(); i++) {
            Vec3 a = path.points.get(i - 1);
            Vec3 b = path.points.get(i);
            VisualRender.line(lines, pose,
                (float) (a.x - cam.x), (float) (a.y - cam.y), (float) (a.z - cam.z),
                (float) (b.x - cam.x), (float) (b.y - cam.y), (float) (b.z - cam.z),
                lineCol, 2.0f);
        }
        if (drawBox && path.landing != null) {
            AABB box = new AABB(path.landing.x - 0.25, path.landing.y - 0.05, path.landing.z - 0.25,
                path.landing.x + 0.25, path.landing.y + 0.05, path.landing.z + 0.25);
            VisualRender.outlineBox(lines, pose, box, cam, hitCol, 2.0f);
        }
    }

    private static String formatSeconds(int ticks) {
        float sec = Math.max(Math.round(ticks * 0.5f) / 10.0f, 0.0f);
        return sec + " sec";
    }

    private static void drawBadge(GuiGraphics g, String timeText, String subText, float sx, float sy,
                                  ItemStack icon, boolean drawTime, float opacity) {
        String topText = drawTime ? timeText : "";
        boolean hasIcon = icon != null && !icon.isEmpty();
        if (topText.isEmpty() && !hasIcon && (subText == null || subText.isEmpty())) {
            return;
        }
        float topW = topText.isEmpty() ? 0.0f : VisualUi.textWidth(VisualUi.Font.MEDIUM, 15, topText);
        float iconSpace = hasIcon ? (topText.isEmpty() ? 6.0f : 9.0f) : 0.0f;
        int bg = VisualUi.withAlpha(0xFF000000, Math.round(100.0f * opacity));
        int fg = VisualUi.withAlpha(0xFFFFFFFF, Math.round(255.0f * opacity));

        if (!topText.isEmpty() || hasIcon) {
            float pillW = topW + 5.0f + iconSpace;
            float pillX = sx - pillW * 0.5f;
            VisualUi.box(g, pillX, sy, pillW, 11.0f, 0.0f, bg, 0);
            if (!topText.isEmpty()) {
                VisualUi.drawText(g, VisualUi.Font.MEDIUM, 15, topText, pillX + 2.5f + iconSpace, sy + 1.0f, fg);
            }
            if (hasIcon) {
                g.pose().pushMatrix();
                g.pose().translate(pillX + 1.5f, sy + 1.5f);
                g.pose().scale(0.5f, 0.5f);
                g.renderFakeItem(icon, 0, 0);
                g.pose().popMatrix();
            }
        }
        if (subText != null && !subText.isEmpty()) {
            float subW = VisualUi.textWidth(VisualUi.Font.MEDIUM, 15, subText);
            float subPillW = subW + 5.0f;
            float subPillX = sx - subPillW * 0.5f;
            VisualUi.box(g, subPillX, sy + 11.5f, subPillW, 11.0f, 0.0f, bg, 0);
            VisualUi.drawText(g, VisualUi.Font.MEDIUM, 15, subText, subPillX + 2.5f, sy + 12.5f, fg);
        }
    }
}
