package ua.mardexx.retard.player.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.*;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Input;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import ua.mardexx.retard.player.Sprint;

@Mixin(LocalPlayer.class)
abstract class SprintMixin {
    @WrapOperation(method="aiStep",at=@At(value="INVOKE",target="Lnet/minecraft/world/entity/player/Input;sprint()Z"))
    private boolean mardexx$autoSprint(Input input,Operation<Boolean> original){return Sprint.enabled() || original.call(input);}
    @WrapOperation(method="isSprintingPossible",at=@At(value="INVOKE",target="Lnet/minecraft/client/player/LocalPlayer;hasEnoughFoodToDoExhaustiveManoeuvres()Z"))
    private boolean mardexx$ignoreHunger(LocalPlayer player,Operation<Boolean> original){return Sprint.ignoreHunger() || original.call(player);}
    @WrapOperation(method={"aiStep","canStartSprinting"},at=@At(value="INVOKE",target="Lnet/minecraft/client/player/LocalPlayer;isSlowDueToUsingItem()Z"))
    private boolean mardexx$ignoreItem(LocalPlayer player,Operation<Boolean> original){return !Sprint.ignoreItem() && original.call(player);}
}
