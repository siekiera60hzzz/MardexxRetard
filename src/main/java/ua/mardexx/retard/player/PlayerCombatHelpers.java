package ua.mardexx.retard.player;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Util;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.lwjgl.glfw.GLFW;
import ua.mardexx.retard.Modules;

/**
 * Combat/survival Player modules: ClickPearl, AutoPotion, AutoArmor,
 * AutoEatGApple, AutoInvisible, LockSlots, ItemScroller.
 */
public final class PlayerCombatHelpers {
    private static final Modules.Entry CLICK_PEARL = Modules.implement("ClickPearl");
    private static final Modules.Option CP_LEGIT = CLICK_PEARL.bool("throwLegit", "Legit throw", true);
    private static final Modules.Option CP_KEY = CLICK_PEARL.key("throwKey", "Throw key", -1);

    private static final Modules.Entry AUTO_POTION = Modules.implement("AutoPotion");
    private static final Modules.Option AP_ONLY_PVP = AUTO_POTION.bool("onlyInPvp", "Only in PvP", true);
    private static final Modules.Option AP_AUTO_DISABLE = AUTO_POTION.bool("autoDisable", "Auto disable", true);
    private static final Modules.Option AP_HEAL = AUTO_POTION.bool("healingPotions", "Healing potions", false);
    private static final Modules.Option AP_HEAL_KEY = AUTO_POTION.key("throwKey", "Throw key", -1).visibleWhen(AP_HEAL::enabled);
    private static final Modules.Option AP_HEALTH = AUTO_POTION.number("health", "Health", 12.0, 5.0, 20.0, 1.0).visibleWhen(AP_HEAL::enabled);

    private static final Modules.Entry AUTO_ARMOR = Modules.implement("AutoArmor");
    private static final Modules.Option AA_DELAY = AUTO_ARMOR.number("delay", "Delay", 250.0, 0.0, 1000.0, 50.0);
    private static final Modules.Option AA_STANDING = AUTO_ARMOR.bool("onlyWhenStanding", "Only while stationary", false);
    private static final Modules.Option AA_INVENTORY = AUTO_ARMOR.bool("onlyInInventory", "Inventory only", false);

    private static final Modules.Entry EAT_GAPPLE = Modules.implement("AutoEatGApple");
    private static final Modules.Option EG_HEALTH = EAT_GAPPLE.number("health", "Health", 14.0, 5.0, 20.0, 0.5);

    private static final Modules.Entry AUTO_INVISIBLE = Modules.implement("AutoInvisible");
    private static final Modules.Option AI_NO_AURA = AUTO_INVISIBLE.bool("dontUseWithAttackAura", "Disable with AttackAura", false);

    private static final Modules.Entry LOCK_SLOTS = Modules.implement("LockSlots");
    private static final List<Modules.Option> LOCKED_SLOTS = new ArrayList<>();
    static {
        for (int i = 1; i <= 9; i++) {
            LOCKED_SLOTS.add(LOCK_SLOTS.bool("slots." + i, String.valueOf(i), false).visibleWhen(() -> false));
        }
    }
    @SuppressWarnings("unused")
    private static final Modules.Option LS_SLOTS_GROUP = LOCK_SLOTS.group("slots", "Slots", LOCKED_SLOTS);
    private static final Modules.Option LS_FROM_INV = LOCK_SLOTS.bool("fromInventory", "Prevent dropping from inventory", false);

    private static final Modules.Entry ITEM_SCROLLER = Modules.implement("ItemScroller");
    private static final Modules.Option IS_DELAY = ITEM_SCROLLER.number("delay", "Delay", 1.0, 0.0, 5.0, 1.0);

    private static long lastArmorSwapMs;
    private static long lastPotionThrowMs;
    private static int scrollerCooldown;
    private static InteractionHand gappleHand;
    private static InteractionHand invisHand;
    private static int invisPrevSlot = -1;

    private PlayerCombatHelpers() {}

    public static void init() {}

    public static void reset() {
        scrollerCooldown = 0;
        gappleHand = null;
        invisHand = null;
        invisPrevSlot = -1;
    }

    public static boolean onInput(Minecraft mc, int code, int action) {
        if (action != GLFW.GLFW_PRESS || code < 0 || mc.player == null || mc.level == null || mc.screen != null) {
            return false;
        }
        if (CLICK_PEARL.enabled() && code == (int) CP_KEY.number()) {
            return throwPearl(mc);
        }
        if (AUTO_POTION.enabled() && AP_HEAL.enabled() && code == (int) AP_HEAL_KEY.number()) {
            return throwSinglePotion(mc, MobEffects.INSTANT_HEALTH);
        }
        return false;
    }

    public static boolean throwPearl(Minecraft mc) {
        if (mc.player == null || mc.gameMode == null) return false;
        if (mc.player.getCooldowns().isOnCooldown(new ItemStack(Items.ENDER_PEARL))) return false;
        if (mc.player.getOffhandItem().is(Items.ENDER_PEARL)) {
            var res = mc.gameMode.useItem(mc.player, InteractionHand.OFF_HAND);
            if (res.consumesAction()) {
                mc.player.swing(InteractionHand.OFF_HAND);
                return true;
            }
        }
        return InventoryUse.use(mc, st -> st.is(Items.ENDER_PEARL), CP_LEGIT.enabled(), null);
    }

    public static void tick(Minecraft mc) {
        if (mc.player == null || mc.level == null) return;

        if (!mc.player.isAlive() || mc.player.isSpectator()) {
            gappleHand = null;
            invisHand = null;
            return;
        }

        tickAutoArmor(mc);
        tickAutoPotion(mc);
        tickEatGApple(mc);
        tickAutoInvisible(mc);
    }

    public static void onContainerTick(Minecraft mc, Slot hoveredSlot) {
        if (scrollerCooldown > 0) scrollerCooldown--;
        if (!ITEM_SCROLLER.enabled() || mc.player == null || mc.gameMode == null || !(mc.screen instanceof AbstractContainerScreen<?>)) {
            return;
        }
        long win = mc.getWindow().handle();
        boolean shift = GLFW.glfwGetKey(win, GLFW.GLFW_KEY_LEFT_SHIFT) == GLFW.GLFW_PRESS
            || GLFW.glfwGetKey(win, GLFW.GLFW_KEY_RIGHT_SHIFT) == GLFW.GLFW_PRESS;
        boolean lmb = GLFW.glfwGetMouseButton(win, GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS;
        if (shift && lmb && scrollerCooldown == 0 && hoveredSlot != null && hoveredSlot.hasItem()) {
            mc.gameMode.handleInventoryMouseClick(mc.player.containerMenu.containerId, hoveredSlot.index, 0, ClickType.QUICK_MOVE, mc.player);
            scrollerCooldown = Math.max(0, (int) IS_DELAY.number());
        }
    }

    private static void tickAutoArmor(Minecraft mc) {
        if (!AUTO_ARMOR.enabled() || mc.gameMode == null) return;
        if (mc.player.containerMenu != mc.player.inventoryMenu || mc.screen instanceof CreativeModeInventoryScreen) return;
        if (AA_INVENTORY.enabled() && !(mc.screen instanceof InventoryScreen)) return;
        if (AA_STANDING.enabled() && mc.player.getDeltaMovement().horizontalDistanceSqr() > 1.0e-4) return;
        long now = Util.getMillis();
        if (now - lastArmorSwapMs < (long) AA_DELAY.number()) return;

        EquipmentSlot[] slots = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
        int[] armorContainerSlots = {5, 6, 7, 8};

        for (int s = 0; s < slots.length; s++) {
            EquipmentSlot targetSlot = slots[s];
            ItemStack equipped = mc.player.getItemBySlot(targetSlot);
            if (targetSlot == EquipmentSlot.CHEST && equipped.is(Items.ELYTRA)) {
                continue;
            }
            double currentScore = armorScore(mc, equipped, targetSlot);
            int bestInvIdx = -1;
            double bestScore = currentScore;

            for (int i = 0; i < 36; i++) {
                ItemStack candidate = mc.player.getInventory().getItem(i);
                var eq = candidate.get(DataComponents.EQUIPPABLE);
                if (eq == null || eq.slot() != targetSlot || candidate.is(Items.ELYTRA)) continue;
                double sc = armorScore(mc, candidate, targetSlot);
                if (sc > bestScore) {
                    bestScore = sc;
                    bestInvIdx = i;
                }
            }
            if (bestInvIdx >= 0) {
                int containerSlot = bestInvIdx < 9 ? bestInvIdx + 36 : bestInvIdx;
                int cid = mc.player.inventoryMenu.containerId;
                mc.gameMode.handleInventoryMouseClick(cid, containerSlot, 0, ClickType.PICKUP, mc.player);
                mc.gameMode.handleInventoryMouseClick(cid, armorContainerSlots[s], 0, ClickType.PICKUP, mc.player);
                if (!mc.player.inventoryMenu.getCarried().isEmpty()) {
                    mc.gameMode.handleInventoryMouseClick(cid, containerSlot, 0, ClickType.PICKUP, mc.player);
                }
                lastArmorSwapMs = now;
                return;
            }
        }
    }

    static double armorScore(Minecraft mc, ItemStack stack, EquipmentSlot slot) {
        if (stack.isEmpty()) return -1.0;
        var eq = stack.get(DataComponents.EQUIPPABLE);
        if (eq == null || eq.slot() != slot) return -1.0;
        ItemAttributeModifiers mods = stack.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, ItemAttributeModifiers.EMPTY);
        double armor = mods.compute(Attributes.ARMOR, 0.0, slot);
        double tough = mods.compute(Attributes.ARMOR_TOUGHNESS, 0.0, slot);
        int prot = enchLevel(mc, stack, Enchantments.PROTECTION);
        int unb = enchLevel(mc, stack, Enchantments.UNBREAKING);
        double dura = stack.isDamageableItem() ? 1.0 - stack.getDamageValue() / (double) stack.getMaxDamage() : 1.0;
        return armor * 100.0 + tough * 20.0 + prot * 15.0 + unb * 2.0 + dura;
    }

    private static int enchLevel(Minecraft mc, ItemStack item, ResourceKey<Enchantment> key) {
        if (mc.level == null) return 0;
        return mc.level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).get(key)
            .map(e -> item.getEnchantments().getLevel(e)).orElse(0);
    }

    private static void tickAutoPotion(Minecraft mc) {
        if (!AUTO_POTION.enabled() || mc.player.isUsingItem()) return;
        if (AP_ONLY_PVP.enabled() && !FuntimeHelper.inPvp()) return;
        if (!mc.player.onGround()) return;
        long now = Util.getMillis();
        if (now - lastPotionThrowMs < 600L) return;

        // Verify ground solid underneath before pitching down
        Vec3 eye = mc.player.getEyePosition();
        HitResult downHit = mc.level.clip(new ClipContext(eye, eye.add(0, -3.0, 0), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, mc.player));
        if (downHit.getType() == HitResult.Type.MISS) return;

        List<Holder<MobEffect>> needed = new ArrayList<>();
        if (!mc.player.hasEffect(MobEffects.STRENGTH)) needed.add(MobEffects.STRENGTH);
        if (!mc.player.hasEffect(MobEffects.SPEED)) needed.add(MobEffects.SPEED);
        if (!mc.player.hasEffect(MobEffects.FIRE_RESISTANCE)) needed.add(MobEffects.FIRE_RESISTANCE);
        if (AP_HEAL.enabled() && mc.player.getHealth() + mc.player.getAbsorptionAmount() <= AP_HEALTH.number()) {
            needed.add(MobEffects.INSTANT_HEALTH);
        }

        boolean threwAny = false;
        for (Holder<MobEffect> eff : needed) {
            if (throwSinglePotion(mc, eff)) {
                threwAny = true;
                lastPotionThrowMs = now;
                break;
            }
        }
        if (threwAny && AP_AUTO_DISABLE.enabled() && needed.size() <= 1 && AUTO_POTION.enabled()) {
            AUTO_POTION.toggle();
        }
    }

    private static boolean throwSinglePotion(Minecraft mc, Holder<MobEffect> effect) {
        if (mc.player == null || mc.gameMode == null || mc.getConnection() == null) return false;
        boolean found = hasSplashPotion(mc.player.getOffhandItem(), effect);
        if (!found) {
            for (int i = 0; i < 36; i++) {
                if (hasSplashPotion(mc.player.getInventory().getItem(i), effect)) {
                    found = true;
                    break;
                }
            }
        }
        if (!found) return false;

        float yaw = mc.player.getYRot();
        float oldPitch = mc.player.getXRot();
        mc.player.setXRot(90.0f);
        mc.getConnection().send(new ServerboundMovePlayerPacket.Rot(yaw, 90.0f, mc.player.onGround(), mc.player.horizontalCollision));
        boolean used;
        if (hasSplashPotion(mc.player.getOffhandItem(), effect)) {
            used = mc.gameMode.useItem(mc.player, InteractionHand.OFF_HAND).consumesAction();
        } else {
            used = InventoryUse.use(mc, st -> hasSplashPotion(st, effect), false, null);
        }
        mc.player.setXRot(oldPitch);
        mc.getConnection().send(new ServerboundMovePlayerPacket.Rot(yaw, oldPitch, mc.player.onGround(), mc.player.horizontalCollision));
        return used;
    }

    private static boolean hasSplashPotion(ItemStack stack, Holder<MobEffect> effect) {
        if (!stack.is(Items.SPLASH_POTION)) return false;
        PotionContents pc = stack.get(DataComponents.POTION_CONTENTS);
        if (pc == null) return false;
        for (MobEffectInstance inst : pc.getAllEffects()) {
            if (inst.getEffect().equals(effect)) return true;
        }
        return false;
    }

    private static void tickEatGApple(Minecraft mc) {
        if (!EAT_GAPPLE.enabled() || mc.gameMode == null) {
            gappleHand = null;
            return;
        }
        if (gappleHand != null) {
            if (holdingUse(mc.player)) return;
            gappleHand = null;
        }
        if (mc.player.isUsingItem() || mc.player.getHealth() + mc.player.getAbsorptionAmount() >= EG_HEALTH.number()) return;
        if (mc.player.getCooldowns().isOnCooldown(new ItemStack(Items.GOLDEN_APPLE))) return;

        for (InteractionHand hand : InteractionHand.values()) {
            if (mc.player.getItemInHand(hand).is(Items.GOLDEN_APPLE)) {
                mc.gameMode.useItem(mc.player, hand);
                if (mc.player.isUsingItem()) gappleHand = hand;
                return;
            }
        }
        for (int slot = 0; slot < 9; slot++) {
            if (mc.player.getInventory().getItem(slot).is(Items.GOLDEN_APPLE)) {
                mc.player.getInventory().setSelectedSlot(slot);
                mc.gameMode.useItem(mc.player, InteractionHand.MAIN_HAND);
                if (mc.player.isUsingItem()) gappleHand = InteractionHand.MAIN_HAND;
                return;
            }
        }
    }

    private static void tickAutoInvisible(Minecraft mc) {
        if (!AUTO_INVISIBLE.enabled() || mc.gameMode == null) {
            invisHand = null;
            invisPrevSlot = -1;
            return;
        }
        if (AI_NO_AURA.enabled() && Modules.get("AttackAura").enabled()) return;
        if (mc.player.hasEffect(MobEffects.INVISIBILITY)) {
            if (invisPrevSlot >= 0) {
                mc.player.getInventory().setSelectedSlot(invisPrevSlot);
                invisPrevSlot = -1;
            }
            invisHand = null;
            return;
        }
        if (invisHand != null) {
            if (holdingUse(mc.player)) return;
            if (invisPrevSlot >= 0) {
                mc.player.getInventory().setSelectedSlot(invisPrevSlot);
                invisPrevSlot = -1;
            }
            invisHand = null;
        }
        if (mc.player.isUsingItem()) return;

        if (isInvisBottle(mc.player.getOffhandItem())) {
            mc.gameMode.useItem(mc.player, InteractionHand.OFF_HAND);
            if (mc.player.isUsingItem()) invisHand = InteractionHand.OFF_HAND;
            return;
        }
        for (int slot = 0; slot < 9; slot++) {
            if (isInvisBottle(mc.player.getInventory().getItem(slot))) {
                invisPrevSlot = mc.player.getInventory().getSelectedSlot();
                mc.player.getInventory().setSelectedSlot(slot);
                mc.gameMode.useItem(mc.player, InteractionHand.MAIN_HAND);
                if (mc.player.isUsingItem()) invisHand = InteractionHand.MAIN_HAND;
                else invisPrevSlot = -1;
                return;
            }
        }
    }

    private static boolean isInvisBottle(ItemStack stack) {
        if (!stack.is(Items.POTION)) return false;
        PotionContents pc = stack.get(DataComponents.POTION_CONTENTS);
        if (pc == null) return false;
        for (MobEffectInstance inst : pc.getAllEffects()) {
            if (inst.getEffect().is(MobEffects.INVISIBILITY)) return true;
        }
        return false;
    }

    public static boolean holdingUse(LocalPlayer player) {
        if (player == null || !player.isUsingItem()) return false;
        if (gappleHand != null && EAT_GAPPLE.enabled() && player.getUsedItemHand() == gappleHand
            && player.getHealth() + player.getAbsorptionAmount() < EG_HEALTH.number()) {
            return true;
        }
        if (invisHand != null && AUTO_INVISIBLE.enabled() && player.getUsedItemHand() == invisHand
            && !player.hasEffect(MobEffects.INVISIBILITY)) {
            return true;
        }
        return false;
    }

    public static boolean blocksHotbarDrop(Minecraft mc) {
        if (!LOCK_SLOTS.enabled() || mc.player == null) return false;
        int slot = mc.player.getInventory().getSelectedSlot();
        return isSlotLocked(slot);
    }

    public static boolean blocksInventoryDrop(Player player, int slotId, ClickType clickType) {
        if (!LOCK_SLOTS.enabled() || player == null) return false;
        if (clickType == ClickType.THROW || (clickType == ClickType.PICKUP && slotId == -999)) {
            if (LS_FROM_INV.enabled()) return true;
            if (slotId >= 0 && slotId < player.containerMenu.slots.size()) {
                Slot slot = player.containerMenu.getSlot(slotId);
                if (slot.container == player.getInventory()) {
                    return isSlotLocked(slot.getContainerSlot());
                }
            }
            if (slotId == -999 && !player.containerMenu.getCarried().isEmpty()) {
                return false;
            }
        }
        return false;
    }

    public static boolean isSlotLocked(int hotbarSlot) {
        return hotbarSlot >= 0 && hotbarSlot < LOCKED_SLOTS.size() && LOCKED_SLOTS.get(hotbarSlot).enabled();
    }
}
