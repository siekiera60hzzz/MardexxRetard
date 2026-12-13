package ua.mardexx.retard.player;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import ua.mardexx.retard.Modules;

public final class AutoFood {
    private static final Modules.Entry EAT = Modules.implement("AutoEat");
    private static final Modules.Option NO_AURA = EAT.bool("dontUseWithAttackAura", "Disable with AttackAura", false);
    private static final Modules.Option HUNGER = EAT.number("hungerAmount", "Hunger level", 19, 3, 20, 1);
    private static InteractionHand ownedHand;
    private static ItemStack eating = ItemStack.EMPTY;
    private static int previous = -1, selectedFood = -1;

    static void init() {}

    static void reset(LocalPlayer player) {
        if (previous >= 0 && player.getInventory().getSelectedSlot() == selectedFood) player.getInventory().setSelectedSlot(previous);
        previous = -1;
        selectedFood = -1;
        ownedHand = null;
        eating = ItemStack.EMPTY;
    }

    public static boolean holdingUse(LocalPlayer player) {
        return EAT.enabled() && ownedHand != null && player.isUsingItem() && player.getUsedItemHand() == ownedHand
                && (ownedHand != InteractionHand.MAIN_HAND || player.getInventory().getSelectedSlot() == selectedFood)
                && ItemStack.isSameItemSameComponents(player.getUseItem(), eating);
    }

    static void tick(Minecraft mc) {
        var player = mc.player;
        if (ownedHand != null) {
            if (holdingUse(player)) return;
            reset(player);
        }
        if (!EAT.enabled() || player.isUsingItem() || !player.canEat(false)) return;
        int hunger = player.getFoodData().getFoodLevel();
        if (hunger >= HUNGER.number()) return;
        if (NO_AURA.enabled() && Modules.get("AttackAura").enabled()) return;
        var inv = player.getInventory();
        var hand = InteractionHand.OFF_HAND;
        if (!food(player.getOffhandItem())) {
            int best = -1, priority = Integer.MAX_VALUE;
            double difference = Double.MAX_VALUE;
            for (int slot = 0; slot < 9; slot++) {
                var stack = inv.getItem(slot);
                if (!food(stack)) continue;
                int rarity = stack.is(Items.ENCHANTED_GOLDEN_APPLE) ? 2 : stack.is(Items.GOLDEN_APPLE) ? 1 : 0;
                double gap = Math.abs(HUNGER.number() - hunger - stack.get(DataComponents.FOOD).nutrition());
                if (rarity < priority || rarity == priority && gap < difference) {
                    best = slot;
                    priority = rarity;
                    difference = gap;
                }
            }
            if (best < 0) return;
            hand = InteractionHand.MAIN_HAND;
            previous = inv.getSelectedSlot();
            selectedFood = best;
            inv.setSelectedSlot(best);
        }
        mc.gameMode.useItem(player, hand);
        if (player.isUsingItem() && player.getUsedItemHand() == hand) {
            ownedHand = hand;
            eating = player.getUseItem();
        } else {
            reset(player);
        }
    }

    private static boolean food(ItemStack stack) {
        return !stack.isEmpty() && stack.has(DataComponents.FOOD) && stack.has(DataComponents.CONSUMABLE);
    }
}
