package ua.mardexx.retard.combat.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.common.ClientboundPingPacket;
import net.minecraft.network.protocol.game.*;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.mardexx.retard.combat.CombatAutomation;
import ua.mardexx.retard.combat.CombatModules;

@Mixin(Entity.class)
abstract class CombatEntityHitboxMixin {
    @Inject(method = "getPickRadius", at = @At("RETURN"), cancellable = true)
    private void mardexx$expandHitbox(CallbackInfoReturnable<Float> cir) {
        cir.setReturnValue(CombatModules.pickRadius((Entity) (Object) this, cir.getReturnValue()));
    }
}

@Mixin(LocalPlayer.class)
abstract class CombatLocalPlayerInputMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    private void mardexx$prePlayerTick(CallbackInfo ci) {
        CombatAutomation.onPlayerTick((LocalPlayer) (Object) this);
    }

}

@Mixin(MultiPlayerGameMode.class)
abstract class CombatGameModeMixin {
    @Inject(method = "attack", at = @At("HEAD"), cancellable = true)
    private void mardexx$onAttack(Player player, Entity target, CallbackInfo ci) {
        if (CombatModules.blocksInteraction(target)) {
            ci.cancel();
            return;
        }
        CombatModules.beforeAttack(player, target);
    }

    @Inject(method="attack",at=@At("TAIL"))
    private void mardexx$hitSound(Player player,Entity target,CallbackInfo ci) {
        if(player==Minecraft.getInstance().player)ua.mardexx.retard.misc.HitSound.onAttack(target);
    }

    @Inject(method = "interact", at = @At("HEAD"), cancellable = true)
    private void mardexx$onInteract(Player player, Entity target, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {
        if (CombatModules.blocksInteraction(target)) {
            cir.setReturnValue(InteractionResult.FAIL);
        }
    }

    @Inject(method = "interactAt", at = @At("HEAD"), cancellable = true)
    private void mardexx$onInteractAt(Player player, Entity target, EntityHitResult hit, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {
        if (CombatModules.blocksInteraction(target)) {
            cir.setReturnValue(InteractionResult.FAIL);
        }
    }

    @Inject(method = "useItemOn", at = @At("HEAD"))
    private void mardexx$onUseItemOn(LocalPlayer player, InteractionHand hand, BlockHitResult hit, CallbackInfoReturnable<InteractionResult> cir) {
        CombatAutomation.beforeUseItemOn(player, hand, hit);
    }
}

@Mixin(ClientPacketListener.class)
abstract class CombatInboundPacketMixin {
    @Inject(method = "handleSetEntityMotion", at = @At("HEAD"), cancellable = true)
    private void mardexx$noVelocityMotion(ClientboundSetEntityMotionPacket packet, CallbackInfo ci) {
        if (CombatModules.onVelocityPacket(packet)) {
            ci.cancel();
        }
    }

    @Inject(method = "handleSetHeldSlot", at = @At("HEAD"), cancellable = true)
    private void mardexx$noSlotChange(ClientboundSetHeldSlotPacket packet, CallbackInfo ci) {
        if (CombatModules.onHeldSlotPacket(packet)) {
            ci.cancel();
        }
    }

    @WrapOperation(method = "handleExplosion", at = @At(value = "INVOKE", target = "Lnet/minecraft/network/protocol/game/ClientboundExplodePacket;playerKnockback()Ljava/util/Optional;"))
    private Optional<Vec3> mardexx$noVelocityExplosion(ClientboundExplodePacket packet, Operation<Optional<Vec3>> original) {
        if (CombatModules.onExplodeKnockback(packet)) {
            return Optional.empty();
        }
        return original.call(packet);
    }

    @Inject(method = "handleMovePlayer", at = @At("HEAD"))
    private void mardexx$onTeleport(ClientboundPlayerPositionPacket packet, CallbackInfo ci) {
        CombatModules.onTeleportPacket();
    }

    @Inject(method = "handleAddEntity", at = @At("TAIL"))
    private void mardexx$onAddEntity(ClientboundAddEntityPacket packet, CallbackInfo ci) {
        CombatAutomation.onEntityAdded(packet);
        Minecraft mc = Minecraft.getInstance();
        mc.execute(() -> {
            if (mc.level != null) {
                CombatModules.evaluatePlayer(mc, mc.level.getEntity(packet.getId()));
            }
        });
    }
}

@Mixin(ClientCommonPacketListenerImpl.class)
abstract class CombatCommonInboundMixin {
    @Inject(method = "handlePing", at = @At("HEAD"))
    private void mardexx$onPing(ClientboundPingPacket packet, CallbackInfo ci) {
        CombatModules.onPingPacket();
    }
}
