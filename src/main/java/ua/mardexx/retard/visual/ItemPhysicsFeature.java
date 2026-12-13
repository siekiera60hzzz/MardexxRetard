package ua.mardexx.retard.visual;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.entity.state.ItemEntityRenderState;
import ua.mardexx.retard.Modules;

/**
 * ItemPhysics: lays dropped items flat on the ground instead of bobbing vertically and spinning around Y.
 */
public final class ItemPhysicsFeature {
    private static Modules.Entry module;
    private static Modules.Option smallItems;

    private ItemPhysicsFeature() {
    }

    public static void init() {
        module = Modules.implement("ItemPhysics");
        smallItems = module.bool("smallItems", "Small items", false);
    }

    public static boolean enabled() {
        return module != null && module.enabled();
    }

    public static void transformItem(PoseStack poseStack, ItemEntityRenderState state, boolean onGround) {
        float scale = (smallItems != null && smallItems.enabled()) ? 0.5f : 1.0f;
        poseStack.translate(0.0f, onGround ? 0.035f * scale : 0.14f, 0.0f);
        if (scale != 1.0f) {
            poseStack.scale(scale, scale, scale);
        }
        float pitch = onGround ? 90.0f : (state.ageInTicks * 18.0f) % 360.0f;
        poseStack.mulPose(Axis.XP.rotationDegrees(pitch));
        if (!onGround) {
            poseStack.mulPose(Axis.ZP.rotationDegrees((state.ageInTicks * 11.0f) % 360.0f));
        } else {
            poseStack.mulPose(Axis.ZP.rotationDegrees((state.seed % 360)));
        }
    }
}
