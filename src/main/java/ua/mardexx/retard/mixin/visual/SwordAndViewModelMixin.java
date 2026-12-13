package ua.mardexx.retard.mixin.visual;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.mardexx.retard.visual.HandsAndViewModelFeature;

@Mixin(ItemInHandRenderer.class)
public abstract class SwordAndViewModelMixin {
    @Unique
    private boolean mardexx$customSwordActive;
    @Unique
    private HumanoidArm mardexx$arm = HumanoidArm.RIGHT;
    @Unique
    private float mardexx$equip;
    @Unique
    private float mardexx$swing;
    @Unique
    private float mardexx$partialTick;

    @Shadow
    private void applyItemArmTransform(PoseStack poseStack, HumanoidArm arm, float equipProgress) {
    }

    @Shadow
    private void applyItemArmAttackTransform(PoseStack poseStack, HumanoidArm arm, float swingProgress) {
    }

    @Shadow
    private void swingArm(float swingProgress, PoseStack poseStack, int armSign, HumanoidArm arm) {
    }

    @Inject(method = "renderArmWithItem", at = @At("HEAD"))
    private void mardexx$prepareHandState(AbstractClientPlayer player, float partialTick, float xRot, InteractionHand hand,
                                            float swingProgress, ItemStack stack, float equipProgress, PoseStack poseStack,
                                            SubmitNodeCollector collector, int light, CallbackInfo ci) {
        HumanoidArm arm = hand == InteractionHand.MAIN_HAND ? player.getMainArm() : player.getMainArm().getOpposite();
        this.mardexx$arm = arm;
        this.mardexx$equip = equipProgress;
        this.mardexx$swing = swingProgress;
        this.mardexx$partialTick = partialTick;
        this.mardexx$customSwordActive = !player.isUsingItem()
            && !player.isAutoSpinAttack()
            && !stack.isEmpty()
            && !stack.has(DataComponents.MAP_ID)
            && HandsAndViewModelFeature.swordAnimationsActive(arm, hand, stack);
    }

    @Inject(
        method = "renderArmWithItem",
        at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;pushPose()V", shift = At.Shift.AFTER)
    )
    private void mardexx$applyViewModel(AbstractClientPlayer player, float partialTick, float xRot, InteractionHand hand,
                                          float swingProgress, ItemStack stack, float equipProgress, PoseStack poseStack,
                                          SubmitNodeCollector collector, int light, CallbackInfo ci) {
        HandsAndViewModelFeature.applyViewModel(poseStack, this.mardexx$arm);
    }

    @Redirect(
        method = "renderArmWithItem",
        require = 0,
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;applyItemArmTransform(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/entity/HumanoidArm;F)V"
        )
    )
    private void mardexx$skipArmTransform(ItemInHandRenderer instance, PoseStack poseStack, HumanoidArm arm, float equipProgress) {
        if (!this.mardexx$customSwordActive) {
            this.applyItemArmTransform(poseStack, arm, equipProgress);
        }
    }

    @Redirect(
        method = "renderArmWithItem",
        require = 0,
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;applyItemArmAttackTransform(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/entity/HumanoidArm;F)V"
        )
    )
    private void mardexx$skipAttackTransform(ItemInHandRenderer instance, PoseStack poseStack, HumanoidArm arm, float swingProgress) {
        if (!this.mardexx$customSwordActive) {
            this.applyItemArmAttackTransform(poseStack, arm, swingProgress);
        }
    }

    @Redirect(
        method = "renderArmWithItem",
        require = 0,
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;swingArm(FLcom/mojang/blaze3d/vertex/PoseStack;ILnet/minecraft/world/entity/HumanoidArm;)V"
        )
    )
    private void mardexx$skipSwingArm(ItemInHandRenderer instance, float swingProgress, PoseStack poseStack, int armSign, HumanoidArm arm) {
        if (!this.mardexx$customSwordActive) {
            this.swingArm(swingProgress, poseStack, armSign, arm);
        }
    }

    @Inject(
        method = "renderArmWithItem",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V"
        )
    )
    private void mardexx$applyCustomSwordBeforeRender(AbstractClientPlayer player, float partialTick, float xRot, InteractionHand hand,
                                                        float swingProgress, ItemStack stack, float equipProgress, PoseStack poseStack,
                                                        SubmitNodeCollector collector, int light, CallbackInfo ci) {
        if (this.mardexx$customSwordActive) {
            HandsAndViewModelFeature.applySwordAnimation(poseStack, this.mardexx$arm, this.mardexx$equip, this.mardexx$swing, this.mardexx$partialTick);
        }
    }

    @Inject(method = "renderArmWithItem", at = @At("RETURN"))
    private void mardexx$clearHandState(AbstractClientPlayer player, float partialTick, float xRot, InteractionHand hand,
                                          float swingProgress, ItemStack stack, float equipProgress, PoseStack poseStack,
                                          SubmitNodeCollector collector, int light, CallbackInfo ci) {
        this.mardexx$customSwordActive = false;
    }
}
