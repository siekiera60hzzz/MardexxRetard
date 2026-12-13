package ua.mardexx.retard.movement;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Camera;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.lwjgl.glfw.GLFW;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.movement.mixin.MovementCameraAccess;
import ua.mardexx.retard.ui.VisualUi;

/**
 * FreeCamera ported 1:1 from Mardexx 1.16.5.
 */
public final class FreeCameraFeature {
    private static final Modules.Entry MODULE = Modules.implement("FreeCamera");
    private static final Modules.Option SPEED_XZ = MODULE.number("speedXZ", "XZ speed", 1.0, 0.1, 3.0, 0.1);
    private static final Modules.Option SPEED_Y = MODULE.number("speedY", "Y speed", 0.6, 0.1, 1.0, 0.1);
    private static final Modules.Option ARROWS_INPUT = MODULE.bool("arrowsInput", "Allow arrow key movement", true);
    private static final Modules.Option INCREASE_BRIGHTNESS = MODULE.bool("increaseBrightness", "Increase brightness", true);
    private static final Modules.Option CLICK_SPOOF = MODULE.bool("clickSpoof", "Override block clicks", true);
    private static final Modules.Option SHOW_DIFF = MODULE.bool("showPositionDifference", "Show position difference", false);

    private static Vec3 camPos = Vec3.ZERO;
    private static Vec3 prevCamPos = Vec3.ZERO;
    private static float camYaw;
    private static float camPitch;
    private static CameraType savedCameraType;
    private static boolean active;

    // Saved player state for clickSpoof raycast
    private static Vec3 spoofSavedPos;
    private static float spoofSavedYaw;
    private static float spoofSavedPitch;

    private FreeCameraFeature() {
    }

    public static void init() {
        ClientTickEvents.END_CLIENT_TICK.register(FreeCameraFeature::onTick);
        HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("mardexx", "freecam_hud"),
            (g, delta) -> renderHud(g));
        ClientPlayConnectionEvents.DISCONNECT.register((handler, mc) -> disableCleanly());
    }

    private static void syncState(Minecraft mc) {
        boolean want = MODULE.enabled();
        if (want && !active) {
            if (mc.player == null || mc.level == null) {
                MODULE.toggle();
                return;
            }
            Vec3 eye = mc.player.getEyePosition(1.0f);
            camPos = eye;
            prevCamPos = eye;
            camYaw = mc.player.getYRot();
            camPitch = mc.player.getXRot();
            savedCameraType = mc.options.getCameraType();
            mc.options.setCameraType(CameraType.THIRD_PERSON_BACK);
            active = true;
        } else if (!want && active) {
            disableCleanly();
        }
    }

    public static void disableCleanly() {
        if (!active) {
            return;
        }
        active = false;
        var mc = Minecraft.getInstance();
        if (savedCameraType != null && mc != null && mc.options != null) {
            mc.options.setCameraType(savedCameraType);
            savedCameraType = null;
        }
    }

    private static void onTick(Minecraft mc) {
        syncState(mc);
        if (!active || !MODULE.enabled()) {
            return;
        }
        if (mc.player == null || mc.level == null) {
            if (MODULE.enabled()) {
                MODULE.toggle();
            }
            disableCleanly();
            return;
        }
        prevCamPos = camPos;
        if (mc.screen != null) {
            return;
        }
        boolean f = mc.options.keyUp.isDown();
        boolean b = mc.options.keyDown.isDown();
        boolean l = mc.options.keyLeft.isDown();
        boolean r = mc.options.keyRight.isDown();
        float forward = (f == b) ? 0.0f : (f ? 1.0f : -1.0f);
        float strafe = (l == r) ? 0.0f : (l ? 1.0f : -1.0f);
        double dx = 0.0;
        double dy = 0.0;
        double dz = 0.0;
        if (mc.options.keyJump.isDown()) {
            dy += SPEED_Y.number();
        } else if (mc.options.keyShift.isDown()) {
            dy -= SPEED_Y.number();
        }
        if (forward != 0.0f || strafe != 0.0f) {
            float rad = (float) Math.toRadians(camYaw + Math.toDegrees(Math.atan2(-strafe, forward)));
            dx = -Math.sin(rad) * SPEED_XZ.number();
            dz = Math.cos(rad) * SPEED_XZ.number();
        }
        camPos = camPos.add(dx, dy, dz);
    }

    public static boolean handleMouseTurn(double yawDelta, double pitchDelta) {
        if (!active || !MODULE.enabled()) {
            return false;
        }
        camYaw += (float) (yawDelta * 0.15);
        camPitch = Mth.clamp(camPitch + (float) (pitchDelta * 0.15), -90.0f, 90.0f);
        return true;
    }

    public static void applyCamera(Camera camera, float partialTick) {
        if (!active || !MODULE.enabled()) {
            return;
        }
        double x = Mth.lerp(partialTick, prevCamPos.x, camPos.x);
        double y = Mth.lerp(partialTick, prevCamPos.y, camPos.y);
        double z = Mth.lerp(partialTick, prevCamPos.z, camPos.z);
        ((MovementCameraAccess) camera).mardexx$setRotation(camYaw, camPitch);
        ((MovementCameraAccess) camera).mardexx$setPosition(x, y, z);
    }

    public static boolean applyInput(LocalPlayer player) {
        if (!active || !MODULE.enabled()) {
            return false;
        }
        var mc = Minecraft.getInstance();
        if (ARROWS_INPUT.enabled() && mc.screen == null) {
            long win = mc.getWindow().handle();
            boolean f = GLFW.glfwGetKey(win, GLFW.GLFW_KEY_UP) == GLFW.GLFW_PRESS;
            boolean b = GLFW.glfwGetKey(win, GLFW.GLFW_KEY_DOWN) == GLFW.GLFW_PRESS;
            boolean l = GLFW.glfwGetKey(win, GLFW.GLFW_KEY_LEFT) == GLFW.GLFW_PRESS;
            boolean r = GLFW.glfwGetKey(win, GLFW.GLFW_KEY_RIGHT) == GLFW.GLFW_PRESS;
            float fwd = (f == b) ? 0.0f : (f ? 1.0f : -1.0f);
            float str = (l == r) ? 0.0f : (l ? 1.0f : -1.0f);
            player.input.keyPresses = new net.minecraft.world.entity.player.Input(f, b, l, r, false, false, false);
            ((ua.mardexx.retard.combat.mixin.AuraInputAccess) player.input)
                .mardexx$moveVector(new net.minecraft.world.phys.Vec2(str, fwd));
            return false;
        }
        return true;
    }

    public static void beforePick(Minecraft mc) {
        if (!active || !MODULE.enabled() || !CLICK_SPOOF.enabled() || mc.player == null) {
            return;
        }
        spoofSavedPos = mc.player.position();
        spoofSavedYaw = mc.player.getYRot();
        spoofSavedPitch = mc.player.getXRot();
        mc.player.setPosRaw(camPos.x, camPos.y - mc.player.getEyeHeight(), camPos.z);
        mc.player.setYRot(camYaw);
        mc.player.setXRot(camPitch);
    }

    public static void afterPick(Minecraft mc) {
        if (spoofSavedPos == null || mc.player == null) {
            return;
        }
        mc.player.setPosRaw(spoofSavedPos.x, spoofSavedPos.y, spoofSavedPos.z);
        mc.player.setYRot(spoofSavedYaw);
        mc.player.setXRot(spoofSavedPitch);
        spoofSavedPos = null;
    }

    public static boolean shouldCancelPacket(Packet<?> packet) {
        return active && MODULE.enabled() && packet instanceof ServerboundMovePlayerPacket;
    }

    public static boolean increaseBrightness() {
        return active && MODULE.enabled() && INCREASE_BRIGHTNESS.enabled();
    }

    public static boolean enabled() {
        syncState(Minecraft.getInstance());
        return active && MODULE.enabled();
    }

    private static void renderHud(GuiGraphics g) {
        var mc = Minecraft.getInstance();
        syncState(mc);
        if (!active || !MODULE.enabled() || !SHOW_DIFF.enabled() || mc.player == null || mc.options.hideGui) {
            return;
        }
        int dx = (int) (camPos.x - mc.player.getX());
        int dy = (int) (camPos.y - mc.player.getEyeY());
        int dz = (int) (camPos.z - mc.player.getZ());
        String diff = "x: " + dx + " y: " + dy + " z: " + dz;
        String coords = (int) camPos.x + " " + (int) camPos.y + " " + (int) camPos.z;
        float cx = g.guiWidth() * 0.5f;
        float cy = g.guiHeight() * 0.5f;
        VisualUi.drawCenteredText(g, VisualUi.Font.MEDIUM, 15, diff, cx, cy + 10.0f, 0xFFFFFFFF);
        VisualUi.drawCenteredText(g, VisualUi.Font.MEDIUM, 15, coords, cx, cy + 20.0f, 0xFFFFFFFF);
    }
}
