package ua.mardexx.retard.visual;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.friends.FriendFeatures;
import ua.mardexx.retard.ui.VisualUi;

/**
 * EntityESP: 2D square/corner boxes, 3D boxes, health bars, and shader-based glow outlines for selected entity groups.
 */
public final class EntityEspFeature {
    private static Modules.Entry module;

    private static Modules.Option players;
    private static Modules.Option naked;
    private static Modules.Option self;
    private static Modules.Option friends;
    private static Modules.Option mobs;
    private static Modules.Option animals;
    private static Modules.Option items;

    private static Modules.Option mode;
    private static Modules.Option colorMode;
    private static Modules.Option staticColor;
    private static Modules.Option healthBar;
    private static Modules.Option healthBarColor;

    private static Modules.Option glowOutline;
    private static Modules.Option glowFill;

    private EntityEspFeature() {
    }

    public static void init() {
        module = Modules.implement("EntityESP");
        players = VisualRender.groupBool(module, "applyTo", "players", "Players", true);
        naked = VisualRender.groupBool(module, "applyTo", "naked", "Unarmored", true);
        self = VisualRender.groupBool(module, "applyTo", "self", "Self", false);
        friends = VisualRender.groupBool(module, "applyTo", "friends", "Friends", true);
        mobs = VisualRender.groupBool(module, "applyTo", "mobs", "Mobs", false);
        animals = VisualRender.groupBool(module, "applyTo", "animals", "Animals", false);
        items = VisualRender.groupBool(module, "applyTo", "items", "Items", false);
        VisualRender.group(module, "applyTo", "Show", players, naked, self, friends, mobs, animals, items);

        mode = module.choice("mode", "Mode", "Corners", "Square", "Corners", "Box", "Disabled");
        colorMode = module.choice("colorMode", "Color mode", "Client", "Static", "Client");
        staticColor = module.color("staticColor", "Color", -1)
            .visibleWhen(() -> colorMode.selected("Static"));
        healthBar = module.choice("healthBar", "Health bar", "Health status", "Health status", "Custom", "Client", "Disabled");
        healthBarColor = module.color("healthBarColor", "Health color", -16711936)
            .visibleWhen(() -> healthBar.selected("Custom"));

        glowOutline = VisualRender.groupBool(module, "glow", "outline", "Glow outline", false);
        glowFill = VisualRender.groupBool(module, "glow", "fill", "Fill", false);
        VisualRender.group(module, "glow", "Glow", glowOutline, glowFill);
    }

    public static boolean enabled() {
        return module != null && module.enabled();
    }

    public static boolean matches(Minecraft mc, Entity entity) {
        if (!enabled() || mc.player == null) {
            return false;
        }
        boolean firstPerson = mc.options.getCameraType().isFirstPerson() && !ThirdPersonFeature.enabled();
        return VisualRender.matchesTarget(entity, mc.player, firstPerson,
            players::enabled, naked::enabled, self::enabled, friends::enabled, mobs::enabled, animals::enabled, items::enabled);
    }

    public static int resolveColor(Entity entity, float idxOffset) {
        boolean isFriend = entity instanceof Player p && FriendFeatures.isFriend(p.getScoreboardName());
        return VisualRender.resolveColorMode(String.valueOf(colorMode.value()), staticColor.argb(), isFriend, idxOffset);
    }

    public static boolean shouldGlow(Entity entity) {
        return enabled() && glowOutline != null && glowOutline.enabled() && matches(Minecraft.getInstance(), entity);
    }

    public static int glowColor(Entity entity) {
        return resolveColor(entity, 0.0f) & 0x00FFFFFF;
    }

    public static void renderWorld(Minecraft mc, PoseStack poseStack, MultiBufferSource consumers, float partialTick) {
        if (!enabled() || mc.level == null || mc.player == null) {
            return;
        }
        boolean isBox = mode.selected("Box");
        boolean doFill = glowFill != null && glowFill.enabled();
        if (!isBox && !doFill) {
            return;
        }
        Vec3 cam = VisualRender.cameraPos(mc);
        PoseStack.Pose pose = poseStack.last();

        if (doFill) {
            RenderType fillType = VisualRender.fill(false);
            VertexConsumer quads = consumers.getBuffer(fillType);
            try {
                float idx = 0.0f;
                for (Entity entity : mc.level.entitiesForRendering()) {
                    if (!matches(mc, entity)) continue;
                    AABB aabb = VisualRender.interpolatedBox(entity, partialTick);
                    VisualRender.fillBox(quads, pose, aabb, cam, VisualUi.withAlpha(resolveColor(entity, idx), 48));
                    idx += 20.0f;
                }
            } finally {
                VisualRender.endBatch(consumers, fillType);
            }
        }

        if (isBox) {
            RenderType lineType = VisualRender.lines(false);
            VertexConsumer lines = consumers.getBuffer(lineType);
            try {
                float idx = 0.0f;
                for (Entity entity : mc.level.entitiesForRendering()) {
                    if (!matches(mc, entity)) continue;
                    AABB aabb = VisualRender.interpolatedBox(entity, partialTick);
                    VisualRender.outlineBox(lines, pose, aabb, cam, VisualUi.withAlpha(resolveColor(entity, idx), 230), 2.0f);
                    idx += 20.0f;
                }
            } finally {
                VisualRender.endBatch(consumers, lineType);
            }
        }
    }

    public static void renderHud(GuiGraphics g, float partialTick) {
        Minecraft mc = Minecraft.getInstance();
        if (!enabled() || mc.level == null || mc.player == null || mc.options.hideGui) {
            return;
        }
        boolean drawSquare = mode.selected("Square");
        boolean drawCorners = mode.selected("Corners");
        boolean drawHealth = !healthBar.selected("Disabled");
        if (!drawSquare && !drawCorners && !drawHealth) {
            return;
        }
        int sw = mc.getWindow().getGuiScaledWidth();
        int sh = mc.getWindow().getGuiScaledHeight();
        Vec3 cam = VisualRender.cameraPos(mc);
        Matrix4f projView = VisualRender.createProjViewMatrix(mc, partialTick);
        if (projView == null) {
            return;
        }

        float idx = 0.0f;
        for (Entity entity : mc.level.entitiesForRendering()) {
            if (!matches(mc, entity)) {
                continue;
            }
            AABB box = VisualRender.interpolatedBox(entity, partialTick).inflate(0.05);
            VisualRender.Box2D rect = VisualRender.projectBox(box, cam, projView, sw, sh);
            if (rect == null) {
                continue;
            }
            float x = rect.minX();
            float y = rect.minY();
            float w = rect.width();
            float h = rect.height();
            if (w < 2.0f || h < 2.0f) {
                continue;
            }

            int col = VisualUi.withAlpha(resolveColor(entity, idx), 255);
            int dark = 0xFF000000;

            if (drawSquare) {
                VisualUi.outlineRect(g, x - 0.5f, y - 0.5f, w + 1.0f, h + 1.0f, 1.5f, dark);
                VisualUi.outlineRect(g, x, y, w, h, 0.5f, col);
            } else if (drawCorners) {
                float cw = Math.min(10.0f, Math.min(w / 3.0f, h / 3.0f));
                drawCornerPair(g, x, y, w, h, cw, cw, col, dark);
            }

            if (drawHealth && entity instanceof LivingEntity living) {
                float maxHp = Math.max(1.0f, living.getMaxHealth());
                float hp = Mth.clamp(living.getHealth() / maxHp, 0.0f, 1.0f);
                float bx = x - 2.5f;
                VisualUi.fillRect(g, bx - 0.5f, y - 0.5f, 1.5f, h + 1.0f, dark);
                float fillH = h * hp;
                int hpCol = resolveHealthColor(hp);
                VisualUi.fillRect(g, bx, y + (h - fillH), 0.75f, fillH, hpCol);
            }
            idx += 20.0f;
        }
    }

    private static int resolveHealthColor(float ratio) {
        return switch (String.valueOf(healthBar.value())) {
            case "Custom" -> VisualUi.withAlpha(healthBarColor.argb(), 240);
            case "Client" -> VisualUi.withAlpha(VisualUi.theme(0.0f), 240);
            default -> VisualUi.healthColor(ratio);
        };
    }

    private static void drawCornerPair(GuiGraphics g, float x, float y, float w, float h, float cw, float ch, int c, int bg) {
        float t = 0.5f;
        // Top-left
        VisualUi.fillRect(g, x - 0.5f, y - 0.5f, cw + 1.0f, t + 1.0f, bg);
        VisualUi.fillRect(g, x - 0.5f, y - 0.5f, t + 1.0f, ch + 1.0f, bg);
        VisualUi.fillRect(g, x, y, cw, t, c);
        VisualUi.fillRect(g, x, y, t, ch, c);
        // Top-right
        VisualUi.fillRect(g, x + w - cw - 0.5f, y - 0.5f, cw + 1.0f, t + 1.0f, bg);
        VisualUi.fillRect(g, x + w - t - 0.5f, y - 0.5f, t + 1.0f, ch + 1.0f, bg);
        VisualUi.fillRect(g, x + w - cw, y, cw, t, c);
        VisualUi.fillRect(g, x + w - t, y, t, ch, c);
        // Bottom-left
        VisualUi.fillRect(g, x - 0.5f, y + h - t - 0.5f, cw + 1.0f, t + 1.0f, bg);
        VisualUi.fillRect(g, x - 0.5f, y + h - ch - 0.5f, t + 1.0f, ch + 1.0f, bg);
        VisualUi.fillRect(g, x, y + h - t, cw, t, c);
        VisualUi.fillRect(g, x, y + h - ch, t, ch, c);
        // Bottom-right
        VisualUi.fillRect(g, x + w - cw - 0.5f, y + h - t - 0.5f, cw + 1.0f, t + 1.0f, bg);
        VisualUi.fillRect(g, x + w - t - 0.5f, y + h - ch - 0.5f, t + 1.0f, ch + 1.0f, bg);
        VisualUi.fillRect(g, x + w - cw, y + h - t, cw, t, c);
        VisualUi.fillRect(g, x + w - t, y + h - ch, t, ch, c);
    }
}
