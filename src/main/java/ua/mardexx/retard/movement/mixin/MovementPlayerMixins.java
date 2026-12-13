package ua.mardexx.retard.movement.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.network.protocol.game.ClientboundOpenScreenPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.mardexx.retard.movement.FlightAndSpeedFeature;
import ua.mardexx.retard.movement.FreeCameraFeature;
import ua.mardexx.retard.movement.MovementModules;

@Mixin(Entity.class)
abstract class MovementEntityMixin {
    @Inject(method = "push(Lnet/minecraft/world/entity/Entity;)V", at = @At("HEAD"), cancellable = true)
    private void mardexx$noPushPlayers(Entity other, CallbackInfo ci) {
        var player = Minecraft.getInstance().player;
        if (player != null && ((Object) this == player || other == player) && MovementModules.noPushPlayers()) {
            ci.cancel();
        }
    }

    @Inject(method = "isPushedByFluid()Z", at = @At("HEAD"), cancellable = true)
    private void mardexx$noPushWater(CallbackInfoReturnable<Boolean> cir) {
        if ((Object) this == Minecraft.getInstance().player && MovementModules.noPushWater()) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "makeStuckInBlock", at = @At("HEAD"), cancellable = true)
    private void mardexx$noWeb(BlockState state, Vec3 motionMultiplier, CallbackInfo ci) {
        if ((Object) this instanceof LocalPlayer p && MovementModules.handleStuckInBlock(p, state)) {
            ci.cancel();
        }
    }

    @Inject(method = "turn(DD)V", at = @At("HEAD"), cancellable = true)
    private void mardexx$freeCamTurn(double yaw, double pitch, CallbackInfo ci) {
        if ((Object) this == Minecraft.getInstance().player && FreeCameraFeature.handleMouseTurn(yaw, pitch)) {
            ci.cancel();
        }
    }
}

@Mixin(LivingEntity.class)
abstract class MovementLivingEntityMixin {
    @Inject(method = "travel(Lnet/minecraft/world/phys/Vec3;)V", at = @At("HEAD"), cancellable = true)
    private void mardexx$airStuckTravel(Vec3 travelVector, CallbackInfo ci) {
        if ((Object) this == Minecraft.getInstance().player && MovementModules.isAirStuck()) {
            ci.cancel();
        }
    }
}

@Mixin(LocalPlayer.class)
abstract class MovementLocalPlayerMixin {
    @ModifyVariable(method="move",at=@At("HEAD"),argsOnly=true,ordinal=0)
    private Vec3 mardexx$hvhSpeed(Vec3 movement) {
        return FlightAndSpeedFeature.modifyMovement((LocalPlayer)(Object)this,movement);
    }
    @WrapOperation(method = "modifyInput", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;itemUseSpeedMultiplier()F"))
    private float mardexx$noSlowSpeed(LocalPlayer player, Operation<Float> original) {
        return MovementModules.itemUseSpeedMultiplier(player, original.call(player));
    }

    @Inject(method = "sendPosition", at = @At("HEAD"))
    private void mardexx$beforeSendPos(CallbackInfo ci) {
        MovementModules.beforeSendPosition((LocalPlayer) (Object) this);
    }

    @Inject(method = "moveTowardsClosestSpace", at = @At("HEAD"), cancellable = true)
    private void mardexx$noPushBlocks(double x, double z, CallbackInfo ci) {
        if (MovementModules.noPushBlocks()) {
            ci.cancel();
        }
    }

    @Inject(method = "startUsingItem", at = @At("HEAD"))
    private void mardexx$startUseNoSlow(InteractionHand hand, CallbackInfo ci) {
        MovementModules.resetNoSlowOnStartUse();
    }
}

@Mixin(ClientCommonPacketListenerImpl.class)
abstract class MovementOutboundPacketMixin {
    @Inject(method = "send(Lnet/minecraft/network/protocol/Packet;)V", at = @At("HEAD"), cancellable = true)
    private void mardexx$outbound(Packet<?> packet, CallbackInfo ci) {
        if (FreeCameraFeature.shouldCancelPacket(packet) || MovementModules.shouldInterceptOutboundPacket(packet)) {
            ci.cancel();
        }
    }
}

@Mixin(ClientPacketListener.class)
abstract class MovementInboundPacketMixin {
    @Inject(method="handleMovePlayer",at=@At("HEAD"))
    private void mardexx$resetHvh(net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket packet,CallbackInfo ci) {
        if(Minecraft.getInstance().isSameThread())FlightAndSpeedFeature.resetHvhSpeed();
    }
    @Inject(method = "handleEntityEvent", at = @At("HEAD"), cancellable = true)
    private void mardexx$noPushRods(ClientboundEntityEventPacket packet, CallbackInfo ci) {
        if (packet.getEventId() == 31 && MovementModules.noPushRods()) {
            ci.cancel();
        }
    }

    @Inject(method = "handleSetEntityMotion", at = @At("HEAD"))
    private void mardexx$damageBoost(ClientboundSetEntityMotionPacket packet, CallbackInfo ci) {
        FlightAndSpeedFeature.onPacketReceive(packet);
    }

    @Inject(method = "handleOpenScreen", at = @At("HEAD"))
    private void mardexx$guiMoveOpen(ClientboundOpenScreenPacket packet, CallbackInfo ci) {
        MovementModules.onInboundPacket(packet);
    }
}
