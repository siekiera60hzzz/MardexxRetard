package ua.mardexx.retard.friends.mixin;

import java.util.function.Predicate;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import ua.mardexx.retard.friends.FriendFeatures;

@Mixin(LocalPlayer.class)
abstract class FriendRayMixin {
    @ModifyArg(method = "pick", at = @At(value = "INVOKE", target =
            "Lnet/minecraft/world/entity/projectile/ProjectileUtil;getEntityHitResult(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;D)Lnet/minecraft/world/phys/EntityHitResult;"), index = 4)
    private static Predicate<Entity> mardexx$filterAim(Predicate<Entity> vanilla) {
        return FriendFeatures.filter(vanilla);
    }

    @ModifyArg(method = "raycastHitResult", at = @At(value = "INVOKE", target =
            "Lnet/minecraft/world/item/component/AttackRange;getClosesetHit(Lnet/minecraft/world/entity/Entity;FLjava/util/function/Predicate;)Lnet/minecraft/world/phys/HitResult;"), index = 2)
    private Predicate<Entity> mardexx$filterWeaponAim(Predicate<Entity> vanilla) {
        return FriendFeatures.filter(vanilla);
    }
}
