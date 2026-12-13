package ua.mardexx.retard.visual;

import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.chunk.SectionRenderDispatcher;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;
import ua.mardexx.retard.Modules;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Animations (premium): smooth transitions for tab list, containers, FOV zoom, chunk loading, and perspective switching.
 */
public final class AnimationsFeature {
    private static Modules.Entry module;
    private static Modules.Option playerList;
    private static Modules.Option inventory;
    private static Modules.Option cameraZoom;
    private static Modules.Option chunkUpdate;
    private static Modules.Option perspectiveChange;
    private static Modules.Option chunkAnimationSpeed;

    private static float smoothedFov = -1.0f;
    private static long lastFovTimeMs = Util.getMillis();
    private static long containerOpenTimeMs;
    private static Screen lastScreen;
    private static long tabOpenTimeMs;
    private static boolean tabWasDown;

    private static boolean lastPerspectiveFront;
    private static CameraType lastCameraType = CameraType.FIRST_PERSON;
    private static boolean lastThirdPersonMod;
    private static long perspectiveSwitchTimeMs;

    private static boolean tabPushed;
    private static boolean invPushed;

    private AnimationsFeature() {
    }

    public static void init() {
        module = Modules.implement("Animations");
        playerList = VisualRender.groupBool(module, "whatToAnimate", "playerList", "Player list", true);
        inventory = VisualRender.groupBool(module, "whatToAnimate", "inventory", "Inventory", true);
        cameraZoom = VisualRender.groupBool(module, "whatToAnimate", "cameraZoom", "Camera zoom", true);
        chunkUpdate = VisualRender.groupBool(module, "whatToAnimate", "chunkUpdate", "Chunk loading", true);
        perspectiveChange = VisualRender.groupBool(module, "whatToAnimate", "perspectiveChange", "Perspective change", true);
        module.group("whatToAnimate", "Animate", List.of(playerList, inventory, cameraZoom, chunkUpdate, perspectiveChange));
        chunkAnimationSpeed = module.number("chunkAnimationSpeed", "Chunk speed", 8.0, 3.0, 10.0, 1.0)
            .visibleWhen(() -> chunkUpdate.enabled());
    }

    public static boolean enabled() {
        return module != null && module.enabled();
    }

    public static boolean animateTab() {
        return enabled() && playerList != null && playerList.enabled();
    }

    public static boolean animateInventory() {
        return enabled() && inventory != null && inventory.enabled();
    }

    public static boolean animateCameraZoom() {
        return enabled() && cameraZoom != null && cameraZoom.enabled();
    }

    public static boolean animateChunks() {
        return enabled() && chunkUpdate != null && chunkUpdate.enabled();
    }

    public static boolean animatePerspective() {
        return enabled() && perspectiveChange != null && perspectiveChange.enabled();
    }

    private static final Map<Long, Long> CHUNK_APPEAR_TIMES = new HashMap<>();

    public static void markContainerOpened() {
        containerOpenTimeMs = Util.getMillis();
    }

    private static void syncPerspectiveState(Minecraft mc) {
        if (mc == null) {
            return;
        }
        CameraType cam = mc.options.getCameraType();
        boolean thirdMod = ThirdPersonFeature.enabled();
        boolean frontMod = thirdMod && ThirdPersonFeature.isFrontPerspective();
        if (cam != lastCameraType || thirdMod != lastThirdPersonMod || frontMod != lastPerspectiveFront) {
            lastCameraType = cam;
            lastThirdPersonMod = thirdMod;
            lastPerspectiveFront = frontMod;
            perspectiveSwitchTimeMs = Util.getMillis();
        }
    }
    public static void onTick(Minecraft mc) {
        if (mc.screen != lastScreen) {
            lastScreen = mc.screen;
            if (mc.screen instanceof AbstractContainerScreen<?>) {
                containerOpenTimeMs = Util.getMillis();
            }
        }
        boolean tabDown = mc.options.keyPlayerList.isDown();
        if (tabDown && !tabWasDown) {
            tabOpenTimeMs = Util.getMillis();
        }
        tabWasDown = tabDown;

        syncPerspectiveState(mc);
        if (mc.level == null) {
            CHUNK_APPEAR_TIMES.clear();
            smoothedFov = -1.0f;
        }
    }

    public static float filterFov(float targetFov) {
        long now = Util.getMillis();
        if (!animateCameraZoom()) {
            smoothedFov = targetFov;
            lastFovTimeMs = now;
            return targetFov;
        }
        float dt = Math.clamp((now - lastFovTimeMs) / 1000.0f, 0.0f, 0.05f);
        lastFovTimeMs = now;
        if (smoothedFov < 0.0f || Math.abs(smoothedFov - targetFov) > 60.0f) {
            smoothedFov = targetFov;
        } else if (dt > 0.0f) {
            float alpha = 1.0f - (float) Math.exp(-dt * 14.0f);
            smoothedFov = Mth.lerp(alpha, smoothedFov, targetFov);
        }
        return smoothedFov;
    }

    public static float animateCameraDistance(float targetDistance) {
        if (!animatePerspective()) {
            return targetDistance;
        }
        syncPerspectiveState(Minecraft.getInstance());
        long elapsed = Util.getMillis() - perspectiveSwitchTimeMs;
        if (elapsed >= 300L) {
            return targetDistance;
        }
        float t = Mth.clamp(elapsed / 300.0f, 0.0f, 1.0f);
        float ease = 1.0f - (float) Math.pow(1.0f - t, 3.0);
        return Math.max(0.15f, targetDistance * ease);
    }

    public static void beginTabAnimation(GuiGraphics g, int width) {
        if (!animateTab()) {
            tabPushed = false;
            return;
        }
        float t = Mth.clamp((Util.getMillis() - tabOpenTimeMs) / 220.0f, 0.0f, 1.0f);
        float ease = 1.0f - (float) Math.pow(1.0f - t, 3.0);
        float scale = 0.78f + 0.22f * ease;
        float cx = width * 0.5f;
        g.pose().pushMatrix();
        g.pose().translate(cx, 10.0f);
        g.pose().scale(scale, scale);
        g.pose().translate(-cx, -10.0f);
        tabPushed = true;
    }

    public static void endTabAnimation(GuiGraphics g) {
        if (tabPushed) {
            g.pose().popMatrix();
            tabPushed = false;
        }
    }

    public static void beginInventoryAnimation(GuiGraphics g, int width, int height) {
        if (!animateInventory()) {
            invPushed = false;
            return;
        }
        float t = Mth.clamp((Util.getMillis() - containerOpenTimeMs) / 220.0f, 0.0f, 1.0f);
        float ease = 1.0f - (float) Math.pow(1.0f - t, 3.0);
        float scale = Math.max(0.05f, ease);
        float cx = width * 0.5f;
        float cy = height * 0.5f;
        g.pose().pushMatrix();
        g.pose().translate(cx, cy);
        g.pose().scale(scale, scale);
        g.pose().translate(-cx, -cy);
        invPushed = true;
    }

    public static void endInventoryAnimation(GuiGraphics g) {
        if (invPushed) {
            g.pose().popMatrix();
            invPushed = false;
        }
    }

    public static float chunkOffsetY(int x, int y, int z, long nowMs) {
        if (!animateChunks()) {
            return 0.0f;
        }
        long key = SectionPos.asLong(x >> 4, y >> 4, z >> 4);
        Long started = CHUNK_APPEAR_TIMES.computeIfAbsent(key, ignored -> nowMs);
        double speed = chunkAnimationSpeed != null ? chunkAnimationSpeed.number() : 8.0;
        long duration = (long) Math.max(200.0, 1100.0 - speed * 85.0);
        long elapsed = nowMs - started;
        if (elapsed >= duration) {
            return 0.0f;
        }
        float t = Mth.clamp(elapsed / (float) duration, 0.0f, 1.0f);
        float ease = 1.0f - (float) Math.pow(1.0f - t, 4.0);
        return -36.0f * (1.0f - ease);
    }

    public static void markSectionCompiled(SectionRenderDispatcher.RenderSection section) {
        if (section != null && animateChunks()) {
            BlockPos pos = section.getRenderOrigin();
            CHUNK_APPEAR_TIMES.putIfAbsent(SectionPos.asLong(pos.getX() >> 4, pos.getY() >> 4, pos.getZ() >> 4), Util.getMillis());
        }
    }

    public static void resetChunkSection(SectionRenderDispatcher.RenderSection section) {
        if (section != null) {
            BlockPos pos = section.getRenderOrigin();
            CHUNK_APPEAR_TIMES.remove(SectionPos.asLong(pos.getX() >> 4, pos.getY() >> 4, pos.getZ() >> 4));
        }
    }
}
