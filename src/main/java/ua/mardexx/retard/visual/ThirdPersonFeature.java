package ua.mardexx.retard.visual;

import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import ua.mardexx.retard.Modules;

/**
 * ThirdPerson: custom third-person perspective, distance, and free camera mode.
 */
public final class ThirdPersonFeature {
    private static Modules.Entry module;
    private static Modules.Option freeCamera;
    private static Modules.Option control;
    private static Modules.Option perspective;
    private static Modules.Option cameraDistance;

    private static boolean initializedAngles;
    private static float freeYaw;
    private static float freePitch;
    private static boolean lastEnabled;
    private static boolean lastFreeCam;

    private ThirdPersonFeature() {
    }

    public static void init() {
        module = Modules.implement("ThirdPerson");
        freeCamera = module.bool("freeCamera", "Free camera", false);
        control = module.choice("control", "Control", "Camera", "Camera", "Player")
            .visibleWhen(() -> freeCamera.enabled());
        perspective = module.choice("perspective", "Perspective", "Rear", "Rear", "Front");
        cameraDistance = module.number("cameraDistance", "Distance", 4.0, 2.0, 10.0, 0.5);
    }

    public static boolean enabled() {
        return module != null && module.enabled();
    }

    public static boolean isFrontPerspective() {
        return perspective != null && perspective.selected("Front");
    }

    public static boolean isFreeCameraControl() {
        return enabled() && freeCamera != null && freeCamera.enabled() && control != null && control.selected("Camera");
    }

    public static float cameraDistance() {
        float dist = cameraDistance != null ? (float) cameraDistance.number() : 4.0f;
        return AnimationsFeature.animateCameraDistance(dist);
    }

    public static void onTick(Minecraft mc) {
        boolean on = enabled();
        if (on && !lastEnabled && mc.player != null) {
            freeYaw = mc.player.getYRot();
            freePitch = mc.player.getXRot();
            initializedAngles = true;
        }
        if (on && freeCamera.enabled() && !lastFreeCam && mc.player != null) {
            freeYaw = mc.player.getYRot();
            freePitch = mc.player.getXRot();
            initializedAngles = true;
        }
        if (!on || mc.player == null) {
            initializedAngles = false;
        }
        lastEnabled = on;
        lastFreeCam = freeCamera != null && freeCamera.enabled();
    }

    public static void syncInitialAngles(float yaw, float pitch) {
        if (!initializedAngles) {
            freeYaw = yaw;
            freePitch = pitch;
            initializedAngles = true;
        }
    }

    public static void turnFreeCamera(double dx, double dy) {
        freeYaw += (float) (dx * 0.15);
        freePitch = Mth.clamp(freePitch + (float) (dy * 0.15), -90.0f, 90.0f);
    }

    public static float freeYaw() {
        return freeYaw;
    }

    public static float freePitch() {
        return freePitch;
    }

    public static void onPerspectiveToggleKey() {
        if (enabled()) {
            module.toggle();
        }
    }
}
