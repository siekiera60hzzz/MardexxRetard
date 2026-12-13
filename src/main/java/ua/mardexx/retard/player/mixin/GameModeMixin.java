package ua.mardexx.retard.player.mixin;

import ua.mardexx.retard.player.AutoFood;
import ua.mardexx.retard.player.AutoTool;
import ua.mardexx.retard.player.PlayerCombatHelpers;
import ua.mardexx.retard.player.PlayerNetworkHelpers;
import ua.mardexx.retard.player.PlayerWorldHelpers;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.phys.EntityHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MultiPlayerGameMode.class)
abstract class GameModeMixin {
    @Shadow
    private float destroyProgress;
    @Shadow
    private int destroyDelay;

    @Inject(method="useItemOn",at=@At("HEAD"),cancellable=true)
    private void mardexx$sit(net.minecraft.client.player.LocalPlayer player,net.minecraft.world.InteractionHand hand,net.minecraft.world.phys.BlockHitResult hit,CallbackInfoReturnable<net.minecraft.world.InteractionResult> cir) {
        if (PlayerWorldHelpers.blocksBlockInteract(Minecraft.getInstance(), player, hand, hit)) {
            cir.setReturnValue(InteractionResult.PASS);
            return;
        }
        ua.mardexx.retard.player.FuntimeHelper.beforeBlockUse(Minecraft.getInstance(),hand,hit);
    }

    @Inject(method="interact", at=@At("HEAD"), cancellable=true)
    private void mardexx$noInteractEntity(Player player, Entity target, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {
        if (PlayerWorldHelpers.blocksEntityInteract(target)) {
            cir.setReturnValue(InteractionResult.PASS);
        }
    }

    @Inject(method="interactAt", at=@At("HEAD"), cancellable=true)
    private void mardexx$noInteractAtEntity(Player player, Entity target, EntityHitResult hit, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {
        if (PlayerWorldHelpers.blocksEntityInteract(target)) {
            cir.setReturnValue(InteractionResult.PASS);
        }
    }

    @Inject(method="handleInventoryMouseClick", at=@At("HEAD"), cancellable=true)
    private void mardexx$lockSlotsClick(int containerId, int slotId, int button, ClickType clickType, Player player, CallbackInfo ci) {
        if (PlayerCombatHelpers.blocksInventoryDrop(player, slotId, clickType)) {
            ci.cancel();
        }
    }

    @Inject(method={"startDestroyBlock","continueDestroyBlock"}, at=@At("HEAD"))
    private void mardexx$chooseTool(BlockPos pos, Direction side, CallbackInfoReturnable<Boolean> ci) {
        if (AutoTool.beforeBlock(Minecraft.getInstance(), pos)) ((SlotSync)this).mardexx$syncHand();
        destroyDelay = PlayerWorldHelpers.modifyDestroyDelay(destroyDelay);
    }

    @Inject(method={"startDestroyBlock","continueDestroyBlock"}, at=@At("RETURN"))
    private void mardexx$restoreTool(BlockPos pos, Direction side, CallbackInfoReturnable<Boolean> ci) {
        destroyProgress = PlayerWorldHelpers.modifyDestroyProgress(destroyProgress);
        AutoTool.afterBlock(Minecraft.getInstance());
    }

    @Inject(method="stopDestroyBlock", at=@At("TAIL"))
    private void mardexx$endMining(CallbackInfo ci) {
        var mc = Minecraft.getInstance();
        if (mc.player != null) AutoTool.reset(mc.player);
    }

    @Inject(method="attack", at=@At("HEAD"), cancellable=true)
    private void mardexx$chooseSword(Player player, Entity target, CallbackInfo ci) {
        if (PlayerWorldHelpers.blocksEntityAttack(target)) {
            ci.cancel();
            return;
        }
        PlayerNetworkHelpers.onBlinkHit(Minecraft.getInstance());
        AutoTool.sword(Minecraft.getInstance(), target);
    }

    @Inject(method="releaseUsingItem", at=@At("HEAD"), cancellable=true)
    private void mardexx$finishEating(Player player, CallbackInfo ci) {
        var mc = Minecraft.getInstance();
        if (mc.player != null && mc.player == player && (AutoFood.holdingUse(mc.player) || PlayerCombatHelpers.holdingUse(mc.player))) ci.cancel();
        else if(ua.mardexx.retard.combat.AimBot.beforeRelease(player))ci.cancel();
    }
}
