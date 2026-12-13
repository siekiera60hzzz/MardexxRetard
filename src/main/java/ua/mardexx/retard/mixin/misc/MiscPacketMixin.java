package ua.mardexx.retard.mixin.misc;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket;
import net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket;
import net.minecraft.network.protocol.game.ClientboundCooldownPacket;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.network.protocol.game.ClientboundLevelEventPacket;
import net.minecraft.network.protocol.game.ClientboundOpenScreenPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityDataPacket;
import net.minecraft.network.protocol.game.ClientboundSetExperiencePacket;
import net.minecraft.network.protocol.game.ClientboundSetSubtitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTimePacket;
import net.minecraft.network.protocol.game.ClientboundSetTitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundTakeItemEntityPacket;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ua.mardexx.retard.misc.MiscAutomation;
import ua.mardexx.retard.misc.MiscHelpers;
import ua.mardexx.retard.misc.MiscModules;

@Mixin(ClientPacketListener.class)
public abstract class MiscPacketMixin {
    @Unique
    private boolean mardexx$savedRot;
    @Unique
    private float mardexx$prevYaw, mardexx$prevPitch, mardexx$prevYawO, mardexx$prevPitchO;

    @Inject(method = "handleMovePlayer", at = @At("HEAD"))
    private void mardexx$saveRotation(ClientboundPlayerPositionPacket packet, CallbackInfo ci) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.isSameThread() && MiscModules.noServerRotation() && mc.player != null) {
            mardexx$prevYaw = mc.player.getYRot();
            mardexx$prevPitch = mc.player.getXRot();
            mardexx$prevYawO = mc.player.yRotO;
            mardexx$prevPitchO = mc.player.xRotO;
            mardexx$savedRot = true;
        } else {
            mardexx$savedRot = false;
        }
    }

    @Inject(method = "handleMovePlayer", at = @At("TAIL"))
    private void mardexx$restoreRotation(ClientboundPlayerPositionPacket packet, CallbackInfo ci) {
        if (mardexx$savedRot) {
            mardexx$savedRot = false;
            Minecraft mc = Minecraft.getInstance();
            if (mc.player != null) {
                mc.player.setYRot(mardexx$prevYaw);
                mc.player.setXRot(mardexx$prevPitch);
                mc.player.yRotO = mardexx$prevYawO;
                mc.player.xRotO = mardexx$prevPitchO;
            }
        }
    }

    @Inject(method = "handleSetTime", at = @At("TAIL"))
    private void mardexx$onSetTime(ClientboundSetTimePacket packet, CallbackInfo ci) {
        if (Minecraft.getInstance().isSameThread()) {
            MiscModules.onTimePacket(packet);
        }
    }

    @Redirect(
        method = "handleItemCooldown",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/network/protocol/game/ClientboundCooldownPacket;duration()I")
    )
    private int mardexx$reduceFoodCooldown(ClientboundCooldownPacket packet) {
        return MiscHelpers.modifyFoodCooldown(packet.cooldownGroup(), packet.duration());
    }

    @Inject(method = "handleEntityEvent", at = @At("TAIL"))
    private void mardexx$onEntityEventMisc(ClientboundEntityEventPacket packet, CallbackInfo ci) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level != null) {
            Entity e = packet.getEntity(mc.level);
            if (e != null) {
                if (packet.getEventId() == 35) {
                    ua.mardexx.retard.visual.TagsFeature.onTotemPop(e);
                    MiscHelpers.onTotemPop(mc, e);
                } else if (packet.getEventId() == 30) {
                    ua.mardexx.retard.ui.NotificationHud.onShieldBreak(mc, e);
                }
            }
        }
    }

    @Inject(method = "handleLevelEvent", at = @At("TAIL"))
    private void mardexx$onLevelEvent(ClientboundLevelEventPacket packet, CallbackInfo ci) {
        MiscHelpers.onPotionLevelEvent(Minecraft.getInstance(), packet);
    }

    @Inject(method = "handleTakeItemEntity", at = @At("TAIL"))
    private void mardexx$onTakeItem(ClientboundTakeItemEntityPacket packet, CallbackInfo ci) {
        MiscHelpers.onTakeItemEntity(Minecraft.getInstance(), packet);
    }

    @Inject(method = "handleOpenScreen", at = @At("TAIL"))
    private void mardexx$onOpenScreen(ClientboundOpenScreenPacket packet, CallbackInfo ci) {
        Minecraft mc = Minecraft.getInstance();
        MiscAutomation.onOpenScreen(packet);
        MiscHelpers.onOpenScreen(mc, packet);
        MiscHelpers.markAuctionDirty();
    }

    @Inject(method = "handleContainerContent", at = @At("TAIL"))
    private void mardexx$onContainerContent(ClientboundContainerSetContentPacket packet, CallbackInfo ci) {
        MiscHelpers.markAuctionDirty();
    }

    @Inject(method = "handleContainerSetSlot", at = @At("TAIL"))
    private void mardexx$onContainerSetSlot(ClientboundContainerSetSlotPacket packet, CallbackInfo ci) {
        MiscHelpers.onContainerSetSlot(Minecraft.getInstance(), packet);
        MiscHelpers.markAuctionDirty();
    }

    @Inject(method = "handleSetExperience", at = @At("TAIL"))
    private void mardexx$onSetExperience(ClientboundSetExperiencePacket packet, CallbackInfo ci) {
        MiscAutomation.onExperiencePacket(Minecraft.getInstance(), packet);
    }

    @Inject(method = "setTitleText", at = @At("TAIL"))
    private void mardexx$onTitleText(ClientboundSetTitleTextPacket packet, CallbackInfo ci) {
        MiscAutomation.onTitleText(packet.text());
    }

    @Inject(method = "setSubtitleText", at = @At("TAIL"))
    private void mardexx$onSubtitleText(ClientboundSetSubtitleTextPacket packet, CallbackInfo ci) {
        MiscAutomation.onTitleText(packet.text());
    }

    @Inject(method = "handleSetEntityData", at = @At("TAIL"))
    private void mardexx$onEntityData(ClientboundSetEntityDataPacket packet, CallbackInfo ci) {
        MiscHelpers.onEntityData(Minecraft.getInstance(), packet);
    }
}
