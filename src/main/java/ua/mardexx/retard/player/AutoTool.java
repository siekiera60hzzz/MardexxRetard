package ua.mardexx.retard.player;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import java.util.Comparator;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.player.mixin.SlotSync;

public final class AutoTool {
    private static final Modules.Entry TOOL = Modules.implement("AutoTool");
    private static final Modules.Option STEALTH = TOOL.bool("stealth", "Silent", false);
    private static final Modules.Option HIDE = TOOL.bool("hideFromOthers", "Hide from other players", false);
    private static final Modules.Option SWORD = TOOL.bool("takeBestSwordFromHotbar", "Select best sword in hotbar", false);
    private static int previous = -1, selected = -1;
    private static int miningDepth;
    private record Rating(boolean harvest, float speed, boolean shears, float durability) {}
    private static final Comparator<Rating> QUALITY = Comparator.comparing(Rating::harvest)
            .thenComparingDouble(Rating::speed)
            .thenComparing(Rating::shears)
            .thenComparingDouble(Rating::durability);

    static void init() {}

    public static void reset(LocalPlayer player) {
        if (previous >= 0 && player.getInventory().getSelectedSlot() == selected) player.getInventory().setSelectedSlot(previous);
        previous = -1;
        selected = -1;
        miningDepth = 0;
    }

    static void tick(Minecraft mc) {
        if (previous >= 0 && (!TOOL.enabled() || !mc.options.keyAttack.isDown() || mc.player.getInventory().getSelectedSlot() != selected)) {
            reset(mc.player);
        }
    }

    public static boolean beforeBlock(Minecraft mc, BlockPos pos) {
        miningDepth++;
        if (miningDepth != 1 || !TOOL.enabled() || !PlayerFeatures.usable(mc, mc.player) || mc.player.isUsingItem()) return false;
        var state = mc.level.getBlockState(pos);
        var inv = mc.player.getInventory();
        int best = -1;
        Rating bestRating = null;
        for (int slot = 0; slot < 9; slot++) {
            var item = inv.getItem(slot);
            float speed = item.getDestroySpeed(state);
            if (speed <= 1) continue;
            int efficiency = level(mc, item, Enchantments.EFFICIENCY);
            if (efficiency > 0) speed += 1 + efficiency * efficiency;
            boolean drops = item.isCorrectToolForDrops(state);
            boolean shears = item.is(Items.SHEARS);
            float durability = item.isDamageableItem() ? 1f - (float)item.getDamageValue() / item.getMaxDamage() : 1f;
            var rating = new Rating(drops, speed, shears, durability);
            if (bestRating == null || QUALITY.compare(rating, bestRating) > 0) {
                best = slot;
                bestRating = rating;
            }
        }
        if (best < 0 || inv.getSelectedSlot() == best) return false;
        if (previous < 0 || inv.getSelectedSlot() != selected) previous = inv.getSelectedSlot();
        inv.setSelectedSlot(best);
        selected = best;
        return true;
    }

    public static void afterBlock(Minecraft mc) {
        if (--miningDepth > 0) return;
        miningDepth = 0;
        if (mc.player != null && STEALTH.enabled() && previous >= 0) {
            reset(mc.player);
            if (HIDE.enabled() && mc.gameMode != null) ((SlotSync)mc.gameMode).mardexx$syncHand();
        }
    }

    public static void sword(Minecraft mc, Entity target) {
        if (!TOOL.enabled() || !SWORD.enabled() || !PlayerFeatures.usable(mc, mc.player)
                || mc.player.isUsingItem() && mc.player.getUsedItemHand() == net.minecraft.world.InteractionHand.MAIN_HAND) return;
        double best = Double.NEGATIVE_INFINITY;
        int chosen = -1;
        var inventory = mc.player.getInventory();
        for (int slot = 0; slot < 9; slot++) {
            var item = inventory.getItem(slot);
            if (!item.is(ItemTags.SWORDS)) continue;
            var mods = item.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);
            double damage = mods.compute(Attributes.ATTACK_DAMAGE, 1, EquipmentSlot.MAINHAND);
            int sharpness = level(mc, item, Enchantments.SHARPNESS);
            damage += sharpness == 0 ? 0 : .5 * sharpness + .5;
            if (target.getType().is(EntityTypeTags.SENSITIVE_TO_SMITE)) damage += 2.5 * level(mc,item,Enchantments.SMITE);
            if (target.getType().is(EntityTypeTags.SENSITIVE_TO_BANE_OF_ARTHROPODS)) damage += 2.5 * level(mc,item,Enchantments.BANE_OF_ARTHROPODS);
            if (damage > best) { chosen = slot; best = damage; }
        }
        if (chosen >= 0) {
            previous = -1;
            selected = -1;
            inventory.setSelectedSlot(chosen);
        }
    }

    private static int level(Minecraft mc, ItemStack item, ResourceKey<Enchantment> key) {
        return mc.level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).get(key)
                .map(e -> item.getEnchantments().getLevel(e)).orElse(0);
    }
}
