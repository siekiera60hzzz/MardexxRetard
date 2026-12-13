package ua.mardexx.retard.player.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import ua.mardexx.retard.player.Sprint;

@Mixin(Player.class)
abstract class KeepSprintMixin {
    @WrapOperation(method="causeExtraKnockback",at=@At(value="INVOKE",target="Lnet/minecraft/world/phys/Vec3;multiply(DDD)Lnet/minecraft/world/phys/Vec3;"))
    private Vec3 mardexx$keepSpeed(Vec3 velocity,double x,double y,double z,Operation<Vec3> original){
        return Sprint.keep((Player)(Object)this)?velocity:original.call(velocity,x,y,z);
    }
    @WrapOperation(method="causeExtraKnockback",at=@At(value="INVOKE",target="Lnet/minecraft/world/entity/player/Player;setSprinting(Z)V"))
    private void mardexx$keepSprint(Player player,boolean value,Operation<Void> original){if(!Sprint.keep(player))original.call(player,value);}
}
