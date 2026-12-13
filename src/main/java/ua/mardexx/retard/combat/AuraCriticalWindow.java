package ua.mardexx.retard.combat;

import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/** Predicts only the sprint reset. Actual attacks still check current reach and falling state. */
public final class AuraCriticalWindow {
    public static boolean withinNextTick(Vec3 eye, Vec3 playerMotion, AABB targetBox,
                                         Vec3 targetMotion, double range) {
        if (range < 0 || !Double.isFinite(range)) return false;
        return distanceSquared(eye, targetBox) <= range * range
            || distanceSquared(eye.add(playerMotion), targetBox.move(targetMotion)) <= range * range;
    }

    private static double distanceSquared(Vec3 point, AABB box) {
        double dx = Math.max(box.minX - point.x, Math.max(0, point.x - box.maxX));
        double dy = Math.max(box.minY - point.y, Math.max(0, point.y - box.maxY));
        double dz = Math.max(box.minZ - point.z, Math.max(0, point.z - box.maxZ));
        return dx * dx + dy * dy + dz * dz;
    }

    private AuraCriticalWindow() {}
}
