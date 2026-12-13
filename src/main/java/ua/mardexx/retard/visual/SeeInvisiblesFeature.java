package ua.mardexx.retard.visual;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import ua.mardexx.retard.Modules;

/**
 * SeeInvisibles: reveals invisible players (and optionally armor stands) with configurable alpha transparency.
 */
public final class SeeInvisiblesFeature {
    private static Modules.Entry module;
    private static Modules.Option transparency;
    private static Modules.Option showArmorStands;

    private SeeInvisiblesFeature() {
    }

    public static void init() {
        module = Modules.implement("SeeInvisibles");
        transparency = module.number("transparency", "Opacity", 0.5, 0.1, 1.0, 0.05);
        showArmorStands = module.bool("showArmorStands", "Armor stands", false);
    }

    public static boolean enabled() {
        return module != null && module.enabled();
    }

    public static boolean shouldReveal(Entity entity) {
        if (!enabled() || entity == null || !entity.isInvisible()) {
            return false;
        }
        Minecraft mc = Minecraft.getInstance();
        if (entity == mc.player) {
            return false;
        }
        if (entity instanceof Player) {
            return true;
        }
        return entity instanceof ArmorStand && showArmorStands != null && showArmorStands.enabled();
    }

    public static int tintColor(int originalTint) {
        if (!enabled() || transparency == null) {
            return originalTint;
        }
        int alpha = Math.max(25, Math.min(255, (int) Math.round(transparency.number() * 255.0)));
        return (alpha << 24) | 0x00FFFFFF;
    }
}
