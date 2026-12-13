package ua.mardexx.retard.visual;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.ui.VisualUi;

/**
 * Crosshair: replaces the vanilla crosshair with a customizable dynamic HUD crosshair.
 */
public final class CrosshairFeature {
    private static Modules.Entry module;
    private static Modules.Option gap;
    private static Modules.Option length;
    private static Modules.Option thickness;
    private static Modules.Option color;
    private static Modules.Option outline;
    private static Modules.Option showCharge;
    private static Modules.Option showCooldown;
    private static Modules.Option expansionStrength;
    private static Modules.Option centerDot;
    private static Modules.Option turnRedOnEntity;
    private static Modules.Option tShape;

    private static float animatedExpand;
    private static float redBlend;

    private CrosshairFeature() {
    }

    public static void init() {
        module = Modules.implement("Crosshair");
        gap = module.number("gap", "Gap", 0.0, 0.0, 6.0, 0.5);
        length = module.number("length", "Length", 2.0, 0.0, 6.0, 0.5);
        thickness = module.number("thickness", "Thickness", 0.5, 0.5, 5.0, 0.5);
        color = module.color("color", "Color", -1);
        outline = module.bool("outline", "Outline", true);
        showCharge = module.bool("showCharge", "Show charge", false);
        showCooldown = module.bool("showCooldown", "Show cooldown", false);
        expansionStrength = module.number("expansionStrength", "Expansion strength", 10.0, 5.0, 15.0, 1.0)
            .visibleWhen(() -> showCharge.enabled() || showCooldown.enabled());
        centerDot = module.bool("centerDot", "Center dot", true);
        turnRedOnEntity = module.bool("turnRedOnEntity", "Turn red on target", false);
        tShape = module.bool("tShape", "T-shaped", false);
    }

    public static boolean enabled() {
        return module != null && module.enabled();
    }

    public static void render(GuiGraphics g) {
        Minecraft mc = Minecraft.getInstance();
        if (!enabled() || mc.player == null || mc.options.hideGui) {
            return;
        }
        int sw = mc.getWindow().getGuiScaledWidth();
        int sh = mc.getWindow().getGuiScaledHeight();
        float cx = sw * 0.5f;
        float cy = sh * 0.5f;

        float expandTarget = 0.0f;
        if (showCooldown.enabled()) {
            float atk = mc.player.getAttackStrengthScale(0.0f);
            expandTarget += (1.0f - atk) * (float) expansionStrength.number() * 0.6f;
        }
        if (showCharge.enabled() && mc.player.isUsingItem()) {
            int max = mc.player.getUseItem().getUseDuration(mc.player);
            if (max > 0) {
                float used = Mth.clamp(mc.player.getTicksUsingItem() / (float) Math.min(20, max), 0.0f, 1.0f);
                expandTarget += (1.0f - used) * (float) expansionStrength.number() * 0.5f;
            }
        }
        animatedExpand = Mth.lerp(0.25f, animatedExpand, expandTarget);

        boolean targetHit = turnRedOnEntity.enabled() && mc.hitResult != null && mc.hitResult.getType() == HitResult.Type.ENTITY
            && mc.hitResult instanceof EntityHitResult ehr && ehr.getEntity().isAlive();
        redBlend = Mth.lerp(0.25f, redBlend, targetHit ? 1.0f : 0.0f);
        int mainColor = VisualUi.lerpColor(color.argb(), 0xFFFF0000, redBlend);
        int border = VisualUi.withAlpha(0xFF000000, ((mainColor >>> 24) & 0xFF));

        float thick = Math.max(0.5f, (float) thickness.number());
        float gVal = (float) gap.number() + animatedExpand + thick;
        float len = (float) length.number();
        float halfThick = thick * 0.5f;
        boolean hasOutline = outline.enabled();

        if (len > 0.0f) {
            if (!tShape.enabled()) {
                drawArm(g, cx - halfThick, cy - gVal - len, thick, len, mainColor, border, hasOutline); // top
            }
            drawArm(g, cx - halfThick, cy + gVal, thick, len, mainColor, border, hasOutline); // bottom
            drawArm(g, cx - gVal - len, cy - halfThick, len, thick, mainColor, border, hasOutline); // left
            drawArm(g, cx + gVal, cy - halfThick, len, thick, mainColor, border, hasOutline); // right
        }

        if (centerDot.enabled()) {
            drawArm(g, cx - halfThick, cy - halfThick, thick, thick, mainColor, border, hasOutline);
        }
    }

    private static void drawArm(GuiGraphics g, float x, float y, float w, float h, int fill, int border, boolean outline) {
        if (outline) {
            VisualUi.fillRect(g, x - 0.5f, y - 0.5f, w + 1.0f, h + 1.0f, border);
        }
        VisualUi.fillRect(g, x, y, w, h, fill);
    }
}
