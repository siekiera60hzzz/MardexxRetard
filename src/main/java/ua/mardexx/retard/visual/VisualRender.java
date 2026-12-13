package ua.mardexx.retard.visual;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector4f;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.friends.FriendFeatures;
import ua.mardexx.retard.mixin.visual.GameRendererAccess;
import ua.mardexx.retard.ui.VisualUi;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BooleanSupplier;

/**
 * Shared 3D/2D rendering primitives, pipelines, projection, and target filtering for ported Visuals modules.
 */
public final class VisualRender {
    public record ScreenPoint(float x, float y, float z) {
    }

    public record Box2D(float minX, float minY, float maxX, float maxY) {
        public float width() {
            return maxX - minX;
        }

        public float height() {
            return maxY - minY;
        }

        public float centerX() {
            return (minX + maxX) * 0.5f;
        }
    }

    public static final Identifier TEX_ARROW = VisualUi.mardexx("icons/world_render/arrow.png");
    public static final Identifier TEX_ARROW_GPS = VisualUi.mardexx("icons/world_render/arrow_gps.png");
    public static final Identifier TEX_CIRCLE = VisualUi.mardexx("icons/world_render/circle.png");
    public static final Identifier TEX_DOLLAR = VisualUi.mardexx("icons/world_render/dollar.png");
    public static final Identifier TEX_GLOW = VisualUi.mardexx("icons/world_render/glow.png");
    public static final Identifier TEX_HEART = VisualUi.mardexx("icons/world_render/heart.png");
    public static final Identifier TEX_JUMP = VisualUi.mardexx("icons/world_render/jump.png");
    public static final Identifier TEX_MAP = VisualUi.mardexx("icons/world_render/map.png");
    public static final Identifier TEX_PUMPKIN = VisualUi.mardexx("icons/world_render/pumpkin.png");
    public static final Identifier TEX_SNOWFLAKE = VisualUi.mardexx("icons/world_render/snowflake.png");
    public static final Identifier TEX_STAR = VisualUi.mardexx("icons/world_render/star.png");
    public static final Identifier TEX_TARGET = VisualUi.mardexx("icons/world_render/target.png");
    public static final Identifier TEX_SHULKER_TOOLTIP = VisualUi.mardexx("icons/shulker_view/shulker_box_tooltip.png");

    private static volatile boolean pipelinesReady;
    private static RenderPipeline fillDepthPipe;
    private static RenderPipeline fillXrayPipe;
    private static RenderPipeline fillAdditiveDepthPipe;
    private static RenderPipeline fillAdditiveXrayPipe;
    private static RenderPipeline trisDepthPipe;
    private static RenderPipeline trisXrayPipe;
    private static RenderPipeline linesDepthPipe;
    private static RenderPipeline linesXrayPipe;
    private static RenderPipeline texDepthPipe;
    private static RenderPipeline texXrayPipe;
    private static RenderPipeline texAdditiveDepthPipe;
    private static RenderPipeline texAdditiveXrayPipe;

    private static RenderType fillDepthType;
    private static RenderType fillXrayType;
    private static RenderType fillAdditiveDepthType;
    private static RenderType fillAdditiveXrayType;
    private static RenderType trisDepthType;
    private static RenderType trisXrayType;
    private static RenderType linesDepthType;
    private static RenderType linesXrayType;
    private static final Map<String, RenderType> TEXTURED_TYPES = new ConcurrentHashMap<>();

    private VisualRender() {
    }

    private static synchronized void ensurePipelines() {
        if (pipelinesReady) {
            return;
        }
        fillDepthPipe = RenderPipelines.register(colorPipeline("pipeline/visual_fill_depth", VertexFormat.Mode.QUADS, BlendFunction.TRANSLUCENT, true));
        fillXrayPipe = RenderPipelines.register(colorPipeline("pipeline/visual_fill_xray", VertexFormat.Mode.QUADS, BlendFunction.TRANSLUCENT, false));
        BlendFunction addAlpha = new BlendFunction(SourceFactor.SRC_ALPHA, DestFactor.ONE);
        fillAdditiveDepthPipe = RenderPipelines.register(colorPipeline("pipeline/visual_fill_add_depth", VertexFormat.Mode.QUADS, addAlpha, true));
        fillAdditiveXrayPipe = RenderPipelines.register(colorPipeline("pipeline/visual_fill_add_xray", VertexFormat.Mode.QUADS, addAlpha, false));
        trisDepthPipe = RenderPipelines.register(colorPipeline("pipeline/visual_tris_depth", VertexFormat.Mode.TRIANGLES, BlendFunction.TRANSLUCENT, true));
        trisXrayPipe = RenderPipelines.register(colorPipeline("pipeline/visual_tris_xray", VertexFormat.Mode.TRIANGLES, BlendFunction.TRANSLUCENT, false));
        linesDepthPipe = RenderPipelines.register(linePipeline("pipeline/visual_lines_depth", true));
        linesXrayPipe = RenderPipelines.register(linePipeline("pipeline/visual_lines_xray", false));
        texDepthPipe = RenderPipelines.register(texturedPipeline("pipeline/visual_tex_depth", BlendFunction.TRANSLUCENT, true));
        texXrayPipe = RenderPipelines.register(texturedPipeline("pipeline/visual_tex_xray", BlendFunction.TRANSLUCENT, false));
        texAdditiveDepthPipe = RenderPipelines.register(texturedPipeline("pipeline/visual_tex_add_depth", addAlpha, true));
        texAdditiveXrayPipe = RenderPipelines.register(texturedPipeline("pipeline/visual_tex_add_xray", addAlpha, false));

        fillDepthType = RenderType.create("mardexx_fill_depth", RenderSetup.builder(fillDepthPipe).createRenderSetup());
        fillXrayType = RenderType.create("mardexx_fill_xray", RenderSetup.builder(fillXrayPipe).createRenderSetup());
        fillAdditiveDepthType = RenderType.create("mardexx_fill_add_depth", RenderSetup.builder(fillAdditiveDepthPipe).createRenderSetup());
        fillAdditiveXrayType = RenderType.create("mardexx_fill_add_xray", RenderSetup.builder(fillAdditiveXrayPipe).createRenderSetup());
        trisDepthType = RenderType.create("mardexx_tris_depth", RenderSetup.builder(trisDepthPipe).createRenderSetup());
        trisXrayType = RenderType.create("mardexx_tris_xray", RenderSetup.builder(trisXrayPipe).createRenderSetup());
        linesDepthType = RenderType.create("mardexx_lines_depth", RenderSetup.builder(linesDepthPipe).createRenderSetup());
        linesXrayType = RenderType.create("mardexx_lines_xray", RenderSetup.builder(linesXrayPipe).createRenderSetup());
        pipelinesReady = true;
    }

    private static RenderPipeline colorPipeline(String path, VertexFormat.Mode mode, BlendFunction blend, boolean depth) {
        return RenderPipeline.builder(RenderPipelines.MATRICES_PROJECTION_SNIPPET)
            .withLocation(VisualUi.mardexx(path))
            .withVertexShader("core/position_color")
            .withFragmentShader("core/position_color")
            .withBlend(blend)
            .withDepthTestFunction(depth ? DepthTestFunction.LEQUAL_DEPTH_TEST : DepthTestFunction.NO_DEPTH_TEST)
            .withDepthWrite(false)
            .withCull(false)
            .withVertexFormat(DefaultVertexFormat.POSITION_COLOR, mode)
            .build();
    }

    private static RenderPipeline linePipeline(String path, boolean depth) {
        return RenderPipeline.builder(RenderPipelines.LINES_SNIPPET)
            .withLocation(VisualUi.mardexx(path))
            .withDepthTestFunction(depth ? DepthTestFunction.LEQUAL_DEPTH_TEST : DepthTestFunction.NO_DEPTH_TEST)
            .withDepthWrite(false)
            .withCull(false)
            .build();
    }

    private static RenderPipeline texturedPipeline(String path, BlendFunction blend, boolean depth) {
        return RenderPipeline.builder(RenderPipelines.MATRICES_PROJECTION_SNIPPET)
            .withLocation(VisualUi.mardexx(path))
            .withVertexShader("core/position_tex_color")
            .withFragmentShader("core/position_tex_color")
            .withSampler("Sampler0")
            .withBlend(blend)
            .withDepthTestFunction(depth ? DepthTestFunction.LEQUAL_DEPTH_TEST : DepthTestFunction.NO_DEPTH_TEST)
            .withDepthWrite(false)
            .withCull(false)
            .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, VertexFormat.Mode.QUADS)
            .build();
    }

    public static RenderType fill(boolean depthTest) {
        ensurePipelines();
        return depthTest ? fillDepthType : fillXrayType;
    }

    public static RenderType fillAdditive(boolean depthTest) {
        ensurePipelines();
        return depthTest ? fillAdditiveDepthType : fillAdditiveXrayType;
    }

    public static RenderType triangles(boolean depthTest) {
        ensurePipelines();
        return depthTest ? trisDepthType : trisXrayType;
    }

    public static RenderType lines(boolean depthTest) {
        ensurePipelines();
        return depthTest ? linesDepthType : linesXrayType;
    }

    public static RenderType textured(Identifier texture, boolean depthTest, boolean additive) {
        ensurePipelines();
        String key = texture + "|" + depthTest + "|" + additive;
        return TEXTURED_TYPES.computeIfAbsent(key, ignored -> {
            RenderPipeline pipe = additive
                ? (depthTest ? texAdditiveDepthPipe : texAdditiveXrayPipe)
                : (depthTest ? texDepthPipe : texXrayPipe);
            return RenderType.create("mardexx_tex_" + key, RenderSetup.builder(pipe).withTexture("Sampler0", texture).createRenderSetup());
        });
    }

    public static void endBatch(MultiBufferSource consumers, RenderType type) {
        if (consumers instanceof MultiBufferSource.BufferSource bufferSource) {
            bufferSource.endBatch(type);
        }
    }

    public static Vec3 interpolatedPos(Entity entity, float partialTick) {
        return new Vec3(
            Mth.lerp(partialTick, entity.xo, entity.getX()),
            Mth.lerp(partialTick, entity.yo, entity.getY()),
            Mth.lerp(partialTick, entity.zo, entity.getZ())
        );
    }

    public static AABB interpolatedBox(Entity entity, float partialTick) {
        Vec3 pos = interpolatedPos(entity, partialTick);
        Vec3 offset = pos.subtract(entity.position());
        return entity.getBoundingBox().move(offset);
    }

    public static Vec3 cameraPos(Minecraft mc) {
        Camera camera = mc.gameRenderer.getMainCamera();
        return camera != null && camera.isInitialized() ? camera.position() : Vec3.ZERO;
    }

    public static Matrix4f createProjViewMatrix(Minecraft mc, float partialTick) {
        Camera camera = mc.gameRenderer.getMainCamera();
        if (camera == null || !camera.isInitialized()) {
            return null;
        }
        float fov = ((GameRendererAccess) mc.gameRenderer).mardexx$getFov(camera, partialTick, true);
        Matrix4f proj = mc.gameRenderer.getProjectionMatrix(fov);
        Quaternionf conj = camera.rotation().conjugate(new Quaternionf());
        Matrix4f view = new Matrix4f().rotation(conj);
        return proj.mul(view);
    }

    public static ScreenPoint project(Vec3 worldPos, Vec3 camPos, Matrix4f projView, int guiWidth, int guiHeight) {
        if (projView == null || guiWidth <= 0 || guiHeight <= 0) {
            return null;
        }
        float rx = (float) (worldPos.x - camPos.x);
        float ry = (float) (worldPos.y - camPos.y);
        float rz = (float) (worldPos.z - camPos.z);
        Vector4f clip = projView.transform(new Vector4f(rx, ry, rz, 1.0f));
        if (clip.w <= 0.001f) {
            return null;
        }
        float invW = 1.0f / clip.w;
        float ndcX = clip.x * invW;
        float ndcY = clip.y * invW;
        float ndcZ = clip.z * invW;
        float sx = (ndcX * 0.5f + 0.5f) * guiWidth;
        float sy = (0.5f - ndcY * 0.5f) * guiHeight;
        return new ScreenPoint(sx, sy, ndcZ);
    }

    public static Box2D projectBox(AABB box, Vec3 camPos, Matrix4f projView, int guiWidth, int guiHeight) {
        if (projView == null) {
            return null;
        }
        float minX = Float.MAX_VALUE;
        float minY = Float.MAX_VALUE;
        float maxX = -Float.MAX_VALUE;
        float maxY = -Float.MAX_VALUE;
        boolean any = false;
        double[] xs = {box.minX, box.maxX};
        double[] ys = {box.minY, box.maxY};
        double[] zs = {box.minZ, box.maxZ};
        for (double x : xs) {
            for (double y : ys) {
                for (double z : zs) {
                    ScreenPoint pt = project(new Vec3(x, y, z), camPos, projView, guiWidth, guiHeight);
                    if (pt != null) {
                        any = true;
                        if (pt.x < minX) minX = pt.x;
                        if (pt.y < minY) minY = pt.y;
                        if (pt.x > maxX) maxX = pt.x;
                        if (pt.y > maxY) maxY = pt.y;
                    }
                }
            }
        }
        if (!any || maxX < 0 || maxY < 0 || minX > guiWidth || minY > guiHeight) {
            return null;
        }
        return new Box2D(minX, minY, maxX, maxY);
    }

    public static void line(VertexConsumer vc, PoseStack.Pose pose, float x1, float y1, float z1, float x2, float y2, float z2, int argb, float width) {
        float dx = x2 - x1;
        float dy = y2 - y1;
        float dz = z2 - z1;
        float len = (float) Math.sqrt(dx * dx + dy * dy + dz * dz);
        float nx = len > 1e-5f ? dx / len : 0.0f;
        float ny = len > 1e-5f ? dy / len : 1.0f;
        float nz = len > 1e-5f ? dz / len : 0.0f;
        vc.addVertex(pose, x1, y1, z1).setColor(argb).setNormal(pose, nx, ny, nz).setLineWidth(width);
        vc.addVertex(pose, x2, y2, z2).setColor(argb).setNormal(pose, nx, ny, nz).setLineWidth(width);
    }

    public static void outlineBox(VertexConsumer vc, PoseStack.Pose pose, AABB b, Vec3 cam, int argb, float lineWidth) {
        float x0 = (float) (b.minX - cam.x);
        float y0 = (float) (b.minY - cam.y);
        float z0 = (float) (b.minZ - cam.z);
        float x1 = (float) (b.maxX - cam.x);
        float y1 = (float) (b.maxY - cam.y);
        float z1 = (float) (b.maxZ - cam.z);

        line(vc, pose, x0, y0, z0, x1, y0, z0, argb, lineWidth);
        line(vc, pose, x1, y0, z0, x1, y0, z1, argb, lineWidth);
        line(vc, pose, x1, y0, z1, x0, y0, z1, argb, lineWidth);
        line(vc, pose, x0, y0, z1, x0, y0, z0, argb, lineWidth);

        line(vc, pose, x0, y1, z0, x1, y1, z0, argb, lineWidth);
        line(vc, pose, x1, y1, z0, x1, y1, z1, argb, lineWidth);
        line(vc, pose, x1, y1, z1, x0, y1, z1, argb, lineWidth);
        line(vc, pose, x0, y1, z1, x0, y1, z0, argb, lineWidth);

        line(vc, pose, x0, y0, z0, x0, y1, z0, argb, lineWidth);
        line(vc, pose, x1, y0, z0, x1, y1, z0, argb, lineWidth);
        line(vc, pose, x1, y0, z1, x1, y1, z1, argb, lineWidth);
        line(vc, pose, x0, y0, z1, x0, y1, z1, argb, lineWidth);
    }

    public static void fillBox(VertexConsumer vc, PoseStack.Pose pose, AABB b, Vec3 cam, int argb) {
        float x0 = (float) (b.minX - cam.x);
        float y0 = (float) (b.minY - cam.y);
        float z0 = (float) (b.minZ - cam.z);
        float x1 = (float) (b.maxX - cam.x);
        float y1 = (float) (b.maxY - cam.y);
        float z1 = (float) (b.maxZ - cam.z);

        quad(vc, pose, x0, y0, z0, x1, y0, z0, x1, y0, z1, x0, y0, z1, argb); // bottom
        quad(vc, pose, x0, y1, z1, x1, y1, z1, x1, y1, z0, x0, y1, z0, argb); // top
        quad(vc, pose, x0, y0, z0, x0, y1, z0, x1, y1, z0, x1, y0, z0, argb); // north
        quad(vc, pose, x1, y0, z1, x1, y1, z1, x0, y1, z1, x0, y0, z1, argb); // south
        quad(vc, pose, x0, y0, z1, x0, y1, z1, x0, y1, z0, x0, y0, z0, argb); // west
        quad(vc, pose, x1, y0, z0, x1, y1, z0, x1, y1, z1, x1, y0, z1, argb); // east
    }

    public static void quad(VertexConsumer vc, PoseStack.Pose pose,
                            float x1, float y1, float z1,
                            float x2, float y2, float z2,
                            float x3, float y3, float z3,
                            float x4, float y4, float z4,
                            int argb) {
        vc.addVertex(pose, x1, y1, z1).setColor(argb);
        vc.addVertex(pose, x2, y2, z2).setColor(argb);
        vc.addVertex(pose, x3, y3, z3).setColor(argb);
        vc.addVertex(pose, x4, y4, z4).setColor(argb);
    }

    public static void texturedBillboard(VertexConsumer vc, PoseStack poseStack, Camera camera,
                                         double wx, double wy, double wz, float halfSize, float rollDeg, int argb) {
        Vec3 cam = camera.position();
        poseStack.pushPose();
        poseStack.translate(wx - cam.x, wy - cam.y, wz - cam.z);
        poseStack.mulPose(camera.rotation());
        if (rollDeg != 0.0f) {
            poseStack.mulPose(com.mojang.math.Axis.ZP.rotationDegrees(rollDeg));
        }
        PoseStack.Pose pose = poseStack.last();
        vc.addVertex(pose, -halfSize, -halfSize, 0.0f).setUv(0.0f, 1.0f).setColor(argb);
        vc.addVertex(pose, halfSize, -halfSize, 0.0f).setUv(1.0f, 1.0f).setColor(argb);
        vc.addVertex(pose, halfSize, halfSize, 0.0f).setUv(1.0f, 0.0f).setColor(argb);
        vc.addVertex(pose, -halfSize, halfSize, 0.0f).setUv(0.0f, 0.0f).setColor(argb);
        poseStack.popPose();
    }

    public static Modules.Option groupBool(Modules.Entry module, String groupKey, String memberKey, String label, boolean init) {
        return module.bool(groupKey + "." + memberKey, label, init).visibleWhen(() -> false);
    }

    public static Modules.Option group(Modules.Entry module, String groupKey, String label, Modules.Option... members) {
        return module.group(groupKey, label, List.of(members));
    }

    public static int resolveColorMode(String mode, int customColor, boolean isFriend, float offset) {
        if (isFriend) {
            return 0xFF55FF55;
        }
        if ("client".equals(mode) || "Client".equals(mode)) {
            return VisualUi.theme(offset);
        }
        return customColor;
    }

    public static boolean matchesTarget(Entity entity, Player localPlayer, boolean isSelfFirstPerson,
                                        BooleanSupplier players, BooleanSupplier naked, BooleanSupplier self,
                                        BooleanSupplier friends, BooleanSupplier mobs, BooleanSupplier animals,
                                        BooleanSupplier items) {
        if (entity == null || entity instanceof ArmorStand) {
            return false;
        }
        if (entity instanceof Player p) {
            if (!players.getAsBoolean()) {
                return false;
            }
            if (p == localPlayer) {
                return self.getAsBoolean() && !isSelfFirstPerson;
            }
            if (FriendFeatures.isFriend(p.getScoreboardName())) {
                return friends.getAsBoolean();
            }
            if (!naked.getAsBoolean() && isNaked(p)) {
                return false;
            }
            return true;
        }
        if (entity instanceof Animal) {
            return animals.getAsBoolean();
        }
        if (entity instanceof Mob) {
            return mobs.getAsBoolean();
        }
        if (entity instanceof ItemEntity) {
            return items.getAsBoolean();
        }
        return false;
    }

    public static boolean isNaked(Player p) {
        return p.getItemBySlot(EquipmentSlot.FEET).isEmpty()
            && p.getItemBySlot(EquipmentSlot.LEGS).isEmpty()
            && p.getItemBySlot(EquipmentSlot.CHEST).isEmpty()
            && p.getItemBySlot(EquipmentSlot.HEAD).isEmpty();
    }
}
