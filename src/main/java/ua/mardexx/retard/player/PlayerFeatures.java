package ua.mardexx.retard.player;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.player.mixin.FishingHookAccessor;

public final class PlayerFeatures {
    private static final Modules.Entry FISH = Modules.implement("AutoFish");
    private static final Modules.Option AUTO_ROD = FISH.bool("autoRodPick", "Auto-select fishing rod", true);
    private static LocalPlayer owner;
    private static int castDelay;

    public static void init() {
        FakeLag.init();
        Sprint.init();
        AutoFood.init();
        AutoTool.init();
        PlayerCombatHelpers.init();
        PlayerWorldHelpers.init();
        PlayerNetworkHelpers.init();
        ClientTickEvents.START_CLIENT_TICK.register(PlayerFeatures::tick);
        ClientPlayConnectionEvents.DISCONNECT.register((handler, mc) -> reset());
    }

    private static void reset() {
        if (owner != null) {
            AutoFood.reset(owner);
            AutoTool.reset(owner);
        }
        PlayerCombatHelpers.reset();
        PlayerWorldHelpers.reset();
        PlayerNetworkHelpers.reset();
        owner = null;
        castDelay = 0;
    }

    private static void tick(Minecraft mc) {
        if (owner != mc.player) {
            reset();
            owner = mc.player;
        }
        if (mc.player == null || mc.gameMode == null || mc.level == null) return;
        if (mc.isPaused()) return;
        PlayerCombatHelpers.tick(mc);
        PlayerNetworkHelpers.tick(mc);
        if (!mc.player.isAlive() || mc.player.isSpectator()) {
            AutoFood.reset(owner);
            AutoTool.reset(owner);
            castDelay = 0;
            return;
        }
        AutoTool.tick(mc);
        AutoFood.tick(mc);
        PlayerWorldHelpers.tick(mc);
        if (!FISH.enabled()) {
            castDelay = 0;
            return;
        }
        if (mc.player.isUsingItem()) return;
        var inv = mc.player.getInventory();
        if (AUTO_ROD.enabled() && !mc.player.getMainHandItem().is(Items.FISHING_ROD)) {
            for (int slot = 0; slot < 9; slot++) {
                if (inv.getItem(slot).is(Items.FISHING_ROD)) {
                    inv.setSelectedSlot(slot);
                    break;
                }
            }
        }
        for (var hand : InteractionHand.values()) {
            if (!mc.player.getItemInHand(hand).is(Items.FISHING_ROD)) continue;
            if (--castDelay >= 0) return;
            var hook = mc.player.fishing;
            if (hook == null || hook.getHookedIn() != null || ((FishingHookAccessor) hook).mardexx$biting()) {
                var result = mc.gameMode.useItem(mc.player, hand);
                if (result.consumesAction()) mc.player.swing(hand);
                castDelay = hook == null ? 30 : 10;
            }
            return;
        }
    }

    static boolean usable(Minecraft mc, Player player) {
        return player == mc.player && player != null && mc.level != null && mc.gameMode != null
                && player.isAlive() && !player.isSpectator();
    }
}
