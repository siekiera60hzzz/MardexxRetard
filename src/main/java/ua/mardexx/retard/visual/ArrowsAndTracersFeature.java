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
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3fc;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.friends.FriendFeatures;
import ua.mardexx.retard.ui.VisualUi;

/**
 * Arrows (1.16.5-faithful 16px HUD radar arrows with per-type colors/radii & visibility check) and Tracers.
 */
public final class ArrowsAndTracersFeature {
    private static Modules.Entry arrowsModule;
    private static Modules.Option arrPlayers, arrFriends, arrNaked, arrItems;
    private static Modules.Option arrPlayersColor, arrFriendsColor, arrItemsColor;
    private static Modules.Option arrShowOnlyIfNotVisible;
    private static Modules.Option arrEntityRadius;
    private static Modules.Option arrItemRadius;

    private static Modules.Entry tracersModule;
    private static Modules.Option trNetheriteOnly;
    private static Modules.Option trPlayers, trNaked, trFriends, trMobs, trAnimals, trItems;
    private static Modules.Option trColorMode;
    private static Modules.Option trColor;
    private static Modules.Option trFriendsColor;
    private static Modules.Option trWidth;

    private ArrowsAndTracersFeature() {
    }

    public static void init() {
        arrowsModule = Modules.implement("Arrows");
        arrPlayers = VisualRender.groupBool(arrowsModule, "show", "players", "Players", true);
        arrFriends = VisualRender.groupBool(arrowsModule, "show", "friends", "Friends", true);
        arrNaked = VisualRender.groupBool(arrowsModule, "show", "naked", "Unarmored", true);
        arrItems = VisualRender.groupBool(arrowsModule, "show", "items", "Items", false);
        VisualRender.group(arrowsModule, "show", "Show",
            arrPlayers, arrFriends, arrNaked, arrItems);

        arrPlayersColor = arrowsModule.color("playersColor", "Player color", -1)
            .visibleWhen(() -> arrPlayers.enabled());
        arrFriendsColor = arrowsModule.color("friendsColor", "Friend color", -16711936)
            .visibleWhen(() -> arrFriends.enabled());
        arrItemsColor = arrowsModule.color("itemsColor", "Item color", -65536)
            .visibleWhen(() -> arrItems.enabled());
        arrShowOnlyIfNotVisible = arrowsModule.bool("showOnlyIfNotVisible", "Only when out of sight", true);
        arrEntityRadius = arrowsModule.number("entityRenderRadius", "Entity display range", 40.0, 20.0, 60.0, 10.0);
        arrItemRadius = arrowsModule.number("itemRenderRadius", "Item display range", 20.0, 20.0, 60.0, 10.0)
            .visibleWhen(() -> arrItems.enabled());

        tracersModule = Modules.implement("Tracers");
        trNetheriteOnly = tracersModule.bool("showPlayersInNetheriteOnly", "Netherite armor only", false);
        trPlayers = VisualRender.groupBool(tracersModule, "applyTo", "players", "Players", true);
        trNaked = VisualRender.groupBool(tracersModule, "applyTo", "naked", "Unarmored", true);
        trFriends = VisualRender.groupBool(tracersModule, "applyTo", "friends", "Friends", true);
        trMobs = VisualRender.groupBool(tracersModule, "applyTo", "mobs", "Mobs", false);
        trAnimals = VisualRender.groupBool(tracersModule, "applyTo", "animals", "Animals", false);
        trItems = VisualRender.groupBool(tracersModule, "applyTo", "items", "Items", false);
        VisualRender.group(tracersModule, "applyTo", "Show",
            trPlayers, trNaked, trFriends, trMobs, trAnimals, trItems)
            .visibleWhen(() -> !trNetheriteOnly.enabled());
        trColorMode = tracersModule.choice("colorMode", "Color mode", "Client", "Client", "Static");
        trColor = tracersModule.color("color", "Color", -1)
            .visibleWhen(() -> trColorMode.selected("Static"));
        trFriendsColor = tracersModule.color("friendsColor", "Friend color", 0xFF68FF8E)
            .visibleWhen(() -> trFriends.enabled() && !trNetheriteOnly.enabled());
        trWidth = tracersModule.number("lineWidth", "Thickness", 1.5, 0.5, 4.0, 0.5);
    }

    public static void renderArrowsHud(GuiGraphics g, float partialTick) {
        Minecraft mc = Minecraft.getInstance();
        if (arrowsModule == null || !arrowsModule.enabled() || mc.level == null || mc.player == null || mc.options.hideGui) {
            return;
        }
        Camera camera = mc.gameRenderer.getMainCamera();
        if (camera == null || !camera.isInitialized()) {
            return;
        }
        int sw = mc.getWindow().getGuiScaledWidth();
        int sh = mc.getWindow().getGuiScaledHeight();
        float cx = sw * 0.5f;
        float cy = sh * 0.5f;
        Vec3 camPos = camera.position();
        float camYawRad = camera.yRot() * Mth.DEG_TO_RAD;
        float cos = Mth.cos(camYawRad);
        float sin = Mth.sin(camYawRad);
        float size = 16.0f;

        boolean onlyInvisible = arrShowOnlyIfNotVisible != null && arrShowOnlyIfNotVisible.enabled();
        Matrix4f projView = onlyInvisible ? VisualRender.createProjViewMatrix(mc, partialTick) : null;

        for (Entity entity : mc.level.entitiesForRendering()) {
            if (!entity.isAlive() || entity == mc.player) {
                continue;
            }
            boolean isItem = entity instanceof ItemEntity;
            boolean isPlayer = entity instanceof Player;
            if (!isItem && !isPlayer) {
                continue;
            }
            if (isItem && !arrItems.enabled()) {
                continue;
            }
            boolean isFriend = false;
            int col;
            float radius;
            if (isItem) {
                col = arrItemsColor.argb();
                radius = (float) arrItemRadius.number();
            } else {
                Player p = (Player) entity;
                isFriend = FriendFeatures.isFriend(p.getScoreboardName());
                if (isFriend) {
                    if (!arrFriends.enabled()) continue;
                    col = arrFriendsColor.argb();
                } else {
                    if (!arrPlayers.enabled()) continue;
                    if (!arrNaked.enabled() && VisualRender.isNaked(p)) continue;
                    col = arrPlayersColor.argb();
                }
                radius = (float) arrEntityRadius.number();
            }

            if (onlyInvisible && projView != null) {
                Vec3 center = VisualRender.interpolatedPos(entity, partialTick).add(0.0, entity.getBbHeight() * 0.5, 0.0);
                VisualRender.ScreenPoint screen = VisualRender.project(center, camPos, projView, sw, sh);
                if (screen != null && screen.x() >= 0.0f && screen.x() <= sw && screen.y() >= 0.0f && screen.y() <= sh
                    && mc.player.hasLineOfSight(entity)) {
                    continue;
                }
            }

            Vec3 target = VisualRender.interpolatedPos(entity, partialTick);
            double dx = target.x - camPos.x;
            double dz = target.z - camPos.z;
            double rotY = -(dz * cos - dx * sin);
            double rotX = -(dx * cos + dz * sin);
            float deg = (float) Math.toDegrees(Math.atan2(rotY, rotX));
            float rad = deg * Mth.DEG_TO_RAD;
            float ax = cx + Mth.cos(rad) * radius;
            float ay = cy + Mth.sin(rad) * radius;

            g.pose().pushMatrix();
            g.pose().translate(ax, ay);
            // arrow.png points +X (0 deg = right), matching atan2(rotY, rotX) directly!
            g.pose().rotate(rad);
            VisualUi.blit(g, VisualRender.TEX_ARROW, -size * 0.5f, -size * 0.5f, size, size, 0, 0, 32, 32, 32, 32, VisualUi.withAlpha(col, 240));
            g.pose().popMatrix();
        }
    }

    private static boolean shouldTraceEntity(Entity entity, Player self) {
        if (trNetheriteOnly != null && trNetheriteOnly.enabled()) {
            if (!(entity instanceof Player p) || p == self || p.isSpectator() || FriendFeatures.isFriend(p.getScoreboardName())) {
                return false;
            }
            return p.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.HEAD).is(net.minecraft.world.item.Items.NETHERITE_HELMET)
                && p.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.CHEST).is(net.minecraft.world.item.Items.NETHERITE_CHESTPLATE)
                && p.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.LEGS).is(net.minecraft.world.item.Items.NETHERITE_LEGGINGS)
                && p.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.FEET).is(net.minecraft.world.item.Items.NETHERITE_BOOTS);
        }
        return VisualRender.matchesTarget(entity, self, true,
            trPlayers::enabled, trNaked::enabled, () -> false, trFriends::enabled, trMobs::enabled, trAnimals::enabled, trItems::enabled);
    }

    public static void renderTracersWorld(Minecraft mc, PoseStack poseStack, MultiBufferSource consumers, float partialTick) {
        if (tracersModule == null || !tracersModule.enabled() || mc.level == null || mc.player == null) {
            return;
        }
        Camera camera = mc.gameRenderer.getMainCamera();
        if (camera == null || !camera.isInitialized()) {
            return;
        }
        Vec3 cam = camera.position();
        Vector3fc fwd = camera.forwardVector();
        float sx = fwd.x() * 0.45f;
        float sy = fwd.y() * 0.45f;
        float sz = fwd.z() * 0.45f;

        RenderType type = VisualRender.lines(false);
        VertexConsumer vc = consumers.getBuffer(type);
        PoseStack.Pose pose = poseStack.last();
        float width = (float) trWidth.number();
        float idx = 0.0f;

        try {
            for (Entity entity : mc.level.entitiesForRendering()) {
                if (!shouldTraceEntity(entity, mc.player)) {
                    continue;
                }
                Vec3 pos = VisualRender.interpolatedPos(entity, partialTick);
                float tx = (float) (pos.x - cam.x);
                float ty = (float) (pos.y + entity.getBbHeight() * 0.5 - cam.y);
                float tz = (float) (pos.z - cam.z);

                boolean friend = entity instanceof Player p && FriendFeatures.isFriend(p.getScoreboardName());
                int baseCol = friend && trFriendsColor != null
                    ? trFriendsColor.argb()
                    : VisualRender.resolveColorMode(String.valueOf(trColorMode.value()), trColor.argb(), false, idx);
                int col = VisualUi.withAlpha(baseCol, 220);
                VisualRender.line(vc, pose, sx, sy, sz, tx, ty, tz, col, width);
                idx += 20.0f;
            }
        } finally {
            VisualRender.endBatch(consumers, type);
        }
    }
}
