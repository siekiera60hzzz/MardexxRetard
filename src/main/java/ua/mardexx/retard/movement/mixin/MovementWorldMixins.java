package ua.mardexx.retard.movement.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import it.unimi.dsi.fastutil.floats.FloatUnaryOperator;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ua.mardexx.retard.movement.FreeCameraFeature;
import ua.mardexx.retard.movement.MovementModules;

@Mixin(DeltaTracker.Timer.class)
abstract class MovementTimerMixin {
    @WrapOperation(
        method = "advanceGameTime(J)I",
        at = @At(value = "INVOKE", target = "Lit/unimi/dsi/fastutil/floats/FloatUnaryOperator;apply(F)F", remap = false)
    )
    private float mardexx$timerSpeed(FloatUnaryOperator op, float vanilla, Operation<Float> original) {
        return original.call(op, vanilla) / Math.max(0.05f, MovementModules.timerSpeed());
    }
}

@Mixin(FireworkRocketEntity.class)
abstract class MovementFireworkMixin {
    @Shadow
    private LivingEntity attachedToEntity;

    @ModifyConstant(method = "tick", constant = @Constant(doubleValue = 1.5))
    private double mardexx$superFireworkPower(double vanilla) {
        return MovementModules.superFireworkPower(vanilla, this.attachedToEntity);
    }
}

@Mixin(Camera.class)
abstract class MovementCameraMixin {
    @Inject(method = "setup", at = @At("TAIL"))
    private void mardexx$freeCamSetup(Level level, Entity entity, boolean detached, boolean mirrored, float partialTick, CallbackInfo ci) {
        FreeCameraFeature.applyCamera((Camera) (Object) this, partialTick);
    }

    @Inject(method = "isDetached", at = @At("HEAD"), cancellable = true)
    private void mardexx$freeCamDetached(CallbackInfoReturnable<Boolean> cir) {
        if (FreeCameraFeature.enabled()) {
            cir.setReturnValue(true);
        }
    }
}

@Mixin(GameRenderer.class)
abstract class MovementGameRendererMixin {
    @Inject(method = "pick", at = @At("HEAD"))
    private void mardexx$beforePick(float partialTick, CallbackInfo ci) {
        FreeCameraFeature.beforePick(Minecraft.getInstance());
    }

    @Inject(method = "pick", at = @At("RETURN"))
    private void mardexx$afterPick(float partialTick, CallbackInfo ci) {
        FreeCameraFeature.afterPick(Minecraft.getInstance());
    }
}

@Mixin(Minecraft.class)
abstract class MovementMinecraftMixin {
    @Shadow
    public Screen screen;

    @Inject(method = "setScreen", at = @At("HEAD"))
    private void mardexx$guiMoveClose(Screen next, CallbackInfo ci) {
        if (this.screen instanceof AbstractContainerScreen<?> && next == null) {
            MovementModules.onGuiMoveCloseScreen(Minecraft.getInstance(), true);
        }
    }
}
