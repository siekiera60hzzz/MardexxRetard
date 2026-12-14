package ua.mardexx.retard.combat.mixin;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.mardexx.retard.combat.AttackAura;

@Mixin(LocalPlayer.class)
abstract class AuraPlayerMixin {
    @Inject(method="tick",at=@At("HEAD"))
    private void mardexx$fakeLagTick(CallbackInfo ci){ua.mardexx.retard.player.FakeLag.tick();}
    @Inject(method="sendPosition",at=@At("HEAD"))
    private void mardexx$aim(CallbackInfo ci) {AttackAura.beforePosition();}
    @Inject(method="sendPosition",at=@At("RETURN"))
    private void mardexx$attack(CallbackInfo ci) {AttackAura.afterPosition();}
    @Inject(method="tick",at=@At("TAIL"))
    private void mardexx$finishVehicle(CallbackInfo ci) {AttackAura.afterPosition();}
    @Inject(method="aiStep",at=@At(value="INVOKE",target="Lnet/minecraft/client/player/ClientInput;tick()V",shift=At.Shift.AFTER))
    private void mardexx$input(CallbackInfo ci) {
        LocalPlayer player=(LocalPlayer)(Object)this;
        // One ordered pipeline: camera-relative correction, movement overrides, then combat overrides.
        AttackAura.correctInput(player);
        ua.mardexx.retard.movement.MovementModules.applyPlayerInput(player);
        ua.mardexx.retard.combat.CombatModules.applyInput(player);
    }
    @Inject(method="applyInput",at=@At("HEAD"))
    private void mardexx$cameraInput(CallbackInfo ci) {AttackAura.beforeCameraInput((LocalPlayer)(Object)this);}
    @Inject(method="applyInput",at=@At("RETURN"))
    private void mardexx$restoreInputAim(CallbackInfo ci) {AttackAura.afterCameraInput((LocalPlayer)(Object)this);}
}

@Mixin(net.minecraft.client.Minecraft.class)
abstract class AuraClientTickMixin {
    @Inject(method="tick",at=@At("HEAD"))
    private void mardexx$beginCombatTick(CallbackInfo ci) {
        ua.mardexx.retard.combat.CombatPacketPhase.beginTick();
    }
    // Prepare interactions before any entity can emit this tick's movement packets.
    @Inject(method="tick",at=@At(value="INVOKE",target="Lnet/minecraft/client/multiplayer/ClientLevel;tickEntities()V"))
    private void mardexx$combatPhase(CallbackInfo ci) {
        var mc=net.minecraft.client.Minecraft.getInstance();
        if(mc.player!=null){
            AttackAura.tick(mc.player);
            ua.mardexx.retard.combat.CombatModules.updateVelocityJumpReset(mc.player);
        }
    }
}

@Mixin(MultiPlayerGameMode.class)
abstract class AuraAttackMixin {
    @Inject(method="attack",at=@At("HEAD"))
    private void mardexx$timer(CallbackInfo ci) {AttackAura.attacked();}
}

@Mixin(net.minecraft.world.entity.Entity.class)
abstract class AuraSprintMixin {
    @Inject(method="setSprinting",at=@At("HEAD"),cancellable=true)
    private void mardexx$sprintReset(boolean sprinting,CallbackInfo ci) {
        if(sprinting && AttackAura.sprintBlocked((net.minecraft.world.entity.Entity)(Object)this))ci.cancel();
    }
}

@Mixin(net.minecraft.client.renderer.entity.LivingEntityRenderer.class)
abstract class AuraRenderMixin {
    @Inject(method="extractRenderState(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;F)V",at=@At("TAIL"))
    private void mardexx$pose(net.minecraft.world.entity.LivingEntity entity,
            net.minecraft.client.renderer.entity.state.LivingEntityRenderState state,float partialTick,CallbackInfo ci) {
        AttackAura.renderRotation(entity,state,partialTick);
    }
}
