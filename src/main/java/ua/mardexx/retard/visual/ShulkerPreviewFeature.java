package ua.mardexx.retard.visual;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.ui.VisualUi;

/**
 * ShulkerPreview: renders contents tooltip for shulker boxes in inventories and dropped on the ground.
 */
public final class ShulkerPreviewFeature {
    private static Modules.Entry module;

    private ShulkerPreviewFeature() {
    }

    public static void init() {
        module = Modules.implement("ShulkerPreview");
    }

    public static boolean enabled() {
        return module != null && module.enabled();
    }

    public static boolean isShulkerBox(ItemStack stack) {
        return !stack.isEmpty()
            && stack.getItem() instanceof BlockItem blockItem
            && blockItem.getBlock() instanceof ShulkerBoxBlock;
    }

    public static boolean renderTooltip(GuiGraphics g, ItemStack stack, int mouseX, int mouseY, int screenW, int screenH) {
        if (!enabled() || !isShulkerBox(stack)) {
            return false;
        }
        ItemContainerContents contents = stack.get(DataComponents.CONTAINER);
        if (contents == null) {
            return false;
        }
        NonNullList<ItemStack> items = NonNullList.withSize(27, ItemStack.EMPTY);
        contents.copyInto(items);
        if (contents.nonEmptyStream().findAny().isEmpty()) {
            return false;
        }

        int cardW = 176;
        int cardH = 68;
        int x = Mth.clamp(mouseX + 8, 4, Math.max(4, screenW - cardW - 4));
        int y = mouseY - cardH - 8;
        if (y < 4) {
            y = Math.min(Math.max(4, screenH - cardH - 4), mouseY + 14);
        }

        drawShulkerGrid(g, items, x, y, 1.0f);
        return true;
    }

    public static void renderWorldDropped(GuiGraphics g, float partialTick) {
        Minecraft mc = Minecraft.getInstance();
        if (!enabled() || mc.level == null || mc.player == null || mc.options.hideGui) {
            return;
        }
        int sw = mc.getWindow().getGuiScaledWidth();
        int sh = mc.getWindow().getGuiScaledHeight();
        Vec3 camPos = VisualRender.cameraPos(mc);
        Matrix4f projView = VisualRender.createProjViewMatrix(mc, partialTick);
        if (projView == null) {
            return;
        }
        for (Entity entity : mc.level.entitiesForRendering()) {
            if (!(entity instanceof ItemEntity itemEntity)) {
                continue;
            }
            ItemStack stack = itemEntity.getItem();
            if (!isShulkerBox(stack)) {
                continue;
            }
            ItemContainerContents contents = stack.get(DataComponents.CONTAINER);
            if (contents == null || contents.nonEmptyStream().findAny().isEmpty()) {
                continue;
            }
            double dist = camPos.distanceTo(entity.position());
            if (dist > 24.0) {
                continue;
            }
            Vec3 worldPos = VisualRender.interpolatedPos(itemEntity, partialTick).add(0.0, 0.85, 0.0);
            VisualRender.ScreenPoint pt = VisualRender.project(worldPos, camPos, projView, sw, sh);
            if (pt == null || pt.x() < -80 || pt.x() > sw + 80 || pt.y() < -60 || pt.y() > sh + 60) {
                continue;
            }
            NonNullList<ItemStack> items = NonNullList.withSize(27, ItemStack.EMPTY);
            contents.copyInto(items);
            float scale = Mth.clamp((float) (4.0 / Math.max(4.0, dist)), 0.45f, 0.9f);
            g.pose().pushMatrix();
            g.pose().translate(pt.x(), pt.y());
            g.pose().scale(scale, scale);
            drawShulkerGrid(g, items, -88, -68, scale);
            g.pose().popMatrix();
        }
    }

    private static void drawShulkerGrid(GuiGraphics g, NonNullList<ItemStack> items, int x, int y, float unusedScale) {
        Minecraft mc = Minecraft.getInstance();
        VisualUi.blit(g, VisualRender.TEX_SHULKER_TOOLTIP, x, y, 176.0f, 68.0f, 0, 0, 176, 68, 176, 68, 0xFFFFFFFF);
        for (int i = 0; i < 27 && i < items.size(); i++) {
            ItemStack item = items.get(i);
            if (item.isEmpty()) {
                continue;
            }
            int col = i % 9;
            int row = i / 9;
            int ix = x + 8 + col * 18;
            int iy = y + 7 + row * 18;
            g.renderFakeItem(item, ix, iy);
            g.renderItemDecorations(mc.font, item, ix, iy);
        }
    }
}
