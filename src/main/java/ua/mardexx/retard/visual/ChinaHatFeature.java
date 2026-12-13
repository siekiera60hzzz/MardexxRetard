package ua.mardexx.retard.visual;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.friends.FriendFeatures;
import ua.mardexx.retard.ui.VisualUi;

/**
 * ChinaHat: 1.16.5-faithful 90-segment gradient cone anchored smoothly to head pose & helmet height.
 */
public final class ChinaHatFeature {
    private static final int SEGMENTS = 90;
    private static Modules.Entry module;
    private static Modules.Option showOnFriends;

    private ChinaHatFeature() {
    }

    public static void init() {
        module = Modules.implement("ChinaHat");
        showOnFriends = module.bool("showOnFriends", "Show on friends", true);
    }

    public static boolean enabled() {
        return module != null && module.enabled();
    }

    public static void renderWorld(Minecraft mc, PoseStack poseStack, MultiBufferSource consumers, float partialTick) {
        if (!enabled() || mc.level == null || mc.player == null) {
            return;
        }
        boolean showSelf = !mc.options.getCameraType().isFirstPerson() || ThirdPersonFeature.enabled();
        boolean friends = showOnFriends == null || showOnFriends.enabled();
        Vec3 cam = VisualRender.cameraPos(mc);
        RenderType triType = VisualRender.triangles(true);
        RenderType lineType = VisualRender.lines(true);

        for (boolean drawTris : new boolean[]{true, false}) {
            RenderType type = drawTris ? triType : lineType;
            VertexConsumer vc = consumers.getBuffer(type);
            try {
                for (Player p : mc.level.players()) {
                    if (p == mc.player) {
                        if (!showSelf) {
                            continue;
                        }
                    } else if (!friends || !FriendFeatures.isFriend(p.getScoreboardName())) {
                        continue;
                    }
                    if (!p.isAlive() || p.isInvisible()) {
                        continue;
                    }
                    renderHatOnPlayer(p, cam, poseStack, vc, drawTris, partialTick);
                }
            } finally {
                VisualRender.endBatch(consumers, type);
            }
        }
    }

    private static void renderHatOnPlayer(Player player, Vec3 cam, PoseStack poseStack,
                                          VertexConsumer vc, boolean drawTris, float partialTick) {
        Vec3 base = VisualRender.interpolatedPos(player, partialTick);
        boolean hasHelmet = !player.getItemBySlot(EquipmentSlot.HEAD).isEmpty();
        double eyeHeight = player.isCrouching() ? 1.27 : 1.62;
        double topOfHead = base.y + eyeHeight + (hasHelmet ? 0.34 : 0.25);
        float headYaw = Mth.lerp(partialTick, player.yHeadRotO, player.yHeadRot);
        float headPitch = Mth.lerp(partialTick, player.xRotO, player.getXRot());

        poseStack.pushPose();
        poseStack.translate(base.x - cam.x, topOfHead - cam.y, base.z - cam.z);
        poseStack.mulPose(Axis.YP.rotationDegrees(-headYaw));
        poseStack.mulPose(Axis.XP.rotationDegrees(headPitch));
        PoseStack.Pose pose = poseStack.last();

        float radius = 0.62f;
        float tipY = 0.30f;
        int tipColor = VisualUi.withAlpha(VisualUi.theme(0.0f), 255);

        for (int i = 0; i < SEGMENTS; i++) {
            float a0 = (float) (i * Math.PI * 2.0 / SEGMENTS);
            float a1 = (float) ((i + 1) * Math.PI * 2.0 / SEGMENTS);
            float x0 = -Mth.cos(a0) * radius;
            float z0 = Mth.sin(a0) * radius;
            float x1 = -Mth.cos(a1) * radius;
            float z1 = Mth.sin(a1) * radius;

            int base0 = VisualUi.theme(i * 4.0f);
            int base1 = VisualUi.theme((i + 1) * 4.0f);

            if (drawTris) {
                vc.addVertex(pose, 0.0f, tipY, 0.0f).setColor(tipColor);
                vc.addVertex(pose, x0, 0.0f, z0).setColor(VisualUi.withAlpha(base0, 200));
                vc.addVertex(pose, x1, 0.0f, z1).setColor(VisualUi.withAlpha(base1, 200));
            } else {
                VisualRender.line(vc, pose, x0, 0.0f, z0, x1, 0.0f, z1, VisualUi.withAlpha(base0, 255), 3.0f);
            }
        }

        poseStack.popPose();
    }
}
