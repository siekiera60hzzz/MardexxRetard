package ua.mardexx.retard.visual;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogData;
import org.joml.Vector4f;
import ua.mardexx.retard.Modules;

import java.time.LocalTime;

/**
 * Ambience: overrides client world time and fog color/distances.
 */
public final class AmbienceFeature {
    private static Modules.Entry module;
    private static Modules.Option time;
    private static Modules.Option fog;
    private static Modules.Option fogColor;
    private static Modules.Option fogStart;
    private static Modules.Option fogEnd;

    private AmbienceFeature() {
    }

    public static void init() {
        module = Modules.implement("Ambience");
        time = module.choice("time", "Time", "Night",
            "Unchanged", "Dawn", "Morning", "Day", "Evening", "Sunset", "Night", "Real time");
        fog = module.choice("fog", "Fog", "Do nothing", "Do nothing", "Clear", "Override");
        fogColor = module.color("fogColor", "Fog color", -5332236)
            .visibleWhen(() -> fog.selected("Override"));
        fogStart = module.number("fogStart", "Fog start", 1.0, 0.1, 1.5, 0.1)
            .visibleWhen(() -> fog.selected("Override"));
        fogEnd = module.number("fogEnd", "Fog end", 1.0, 0.1, 1.5, 0.1)
            .visibleWhen(() -> fog.selected("Override"));
    }

    public static boolean enabled() {
        return module != null && module.enabled();
    }

    public static long timeOverride() {
        if (!enabled() || time == null) {
            return -1L;
        }
        return switch (String.valueOf(time.value())) {
            case "Dawn" -> 23100L;
            case "Morning" -> 100L;
            case "Day" -> 5000L;
            case "Evening" -> 12000L;
            case "Sunset" -> 12500L;
            case "Night" -> 17000L;
            case "Real time" -> {
                long raw = (long) (LocalTime.now().toNanoOfDay() / 8.64e13 * 24000.0 - 6000.0);
                yield ((raw % 24000L) + 24000L) % 24000L;
            }
            default -> -1L;
        };
    }

    public static void onTick(Minecraft mc) {
        long target = timeOverride();
        if (target >= 0L && mc.level != null) {
            mc.level.getLevelData().setDayTime(target);
        }
    }

    public static String fogMode() {
        if (!enabled() || fog == null) {
            return "Do nothing";
        }
        return String.valueOf(fog.value());
    }

    public static Vector4f applyFog(FogData data, Vector4f vanillaColor, float renderDistanceBlocks) {
        if (!enabled() || data == null) {
            return vanillaColor;
        }
        String mode = fogMode();
        if ("Clear".equals(mode)) {
            data.environmentalStart = Math.max(data.environmentalStart, renderDistanceBlocks * 10.0f);
            data.environmentalEnd = Math.max(data.environmentalEnd, renderDistanceBlocks * 12.0f);
            data.renderDistanceStart = renderDistanceBlocks * 10.0f;
            data.renderDistanceEnd = renderDistanceBlocks * 12.0f;
            return vanillaColor;
        }
        if ("Override".equals(mode)) {
            float startFrac = (float) fogStart.number();
            float endFrac = (float) fogEnd.number();
            float baseDist = Math.max(16.0f, renderDistanceBlocks);
            float start = baseDist * startFrac * 0.5f;
            float end = Math.max(start + 4.0f, baseDist * endFrac);
            data.environmentalStart = start;
            data.environmentalEnd = end;
            data.renderDistanceStart = start;
            data.renderDistanceEnd = end;
            data.skyEnd = end;
            int argb = fogColor.argb();
            float a = ((argb >>> 24) & 0xFF) / 255.0f;
            float r = ((argb >>> 16) & 0xFF) / 255.0f;
            float g = ((argb >>> 8) & 0xFF) / 255.0f;
            float b = (argb & 0xFF) / 255.0f;
            return new Vector4f(r, g, b, Math.max(0.05f, a));
        }
        return vanillaColor;
    }

    public static boolean shouldLockDayTime(ClientLevel ignored) {
        return timeOverride() >= 0L;
    }
}
