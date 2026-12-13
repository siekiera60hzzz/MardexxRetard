package ua.mardexx.retard.visual;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.MultiBufferSource;
import ua.mardexx.retard.ui.VisualUi;

/**
 * Coordinates registration and world/HUD/tick/chat event dispatch for all ported Visuals modules.
 */
public final class Visuals {
    private static boolean initialized;

    private Visuals() {
    }

    public static void init() {
        if (initialized) {
            return;
        }
        initialized = true;

        AmbienceFeature.init();
        ExtendedTabFeature.init();
        ThirdPersonFeature.init();
        CrosshairFeature.init();
        AnimationsFeature.init();
        HandsAndViewModelFeature.init();
        ShulkerPreviewFeature.init();
        SeeInvisiblesFeature.init();
        ItemPhysicsFeature.init();
        RemovalsFeature.init();

        ChinaHatFeature.init();
        JumpCirclesFeature.init();
        TrailsFeature.init();
        ParticlesFeature.init();
        EntityEspFeature.init();
        TagsFeature.init();
        ArrowsAndTracersFeature.init();
        ProjectileVisualsFeature.init();
        BlockScanFeature.init();

        ClientTickEvents.END_CLIENT_TICK.register(Visuals::onTick);
        WorldRenderEvents.AFTER_ENTITIES.register(Visuals::onWorldRender);
        HudElementRegistry.attachElementBefore(VanillaHudElements.CHAT, VisualUi.mardexx("visual_hud"), Visuals::onHudRender);
        ClientSendMessageEvents.ALLOW_CHAT.register(Visuals::onChatSend);
    }

    private static void onTick(Minecraft mc) {
        VisualUi.tickBindHold(mc);
        AmbienceFeature.onTick(mc);
        ThirdPersonFeature.onTick(mc);
        AnimationsFeature.onTick(mc);
        RemovalsFeature.onTick(mc);
        JumpCirclesFeature.onTick(mc);
        TrailsFeature.onTick(mc);
        ParticlesFeature.onTick(mc);
        TagsFeature.onTick(mc);
        BlockScanFeature.onTick(mc);
    }

    private static void onWorldRender(WorldRenderContext context) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) {
            return;
        }
        PoseStack poseStack = context.matrices();
        MultiBufferSource consumers = context.consumers();
        float partialTick = mc.getDeltaTracker().getGameTimeDeltaPartialTick(true);

        ChinaHatFeature.renderWorld(mc, poseStack, consumers, partialTick);
        JumpCirclesFeature.renderWorld(mc, poseStack, consumers);
        TrailsFeature.renderWorld(mc, poseStack, consumers, partialTick);
        ParticlesFeature.renderWorld(mc, poseStack, consumers);
        EntityEspFeature.renderWorld(mc, poseStack, consumers, partialTick);
        ArrowsAndTracersFeature.renderTracersWorld(mc, poseStack, consumers, partialTick);
        ProjectileVisualsFeature.renderWorld(mc, poseStack, consumers, partialTick);
        BlockScanFeature.renderWorld(mc, poseStack, consumers);
        ua.mardexx.retard.player.PlayerNetworkHelpers.renderWorld(mc, poseStack, consumers);
    }

    private static void onHudRender(GuiGraphics g, DeltaTracker deltaTracker) {
        float partialTick = deltaTracker.getGameTimeDeltaPartialTick(true);
        EntityEspFeature.renderHud(g, partialTick);
        TagsFeature.renderHud(g, partialTick);
        ArrowsAndTracersFeature.renderArrowsHud(g, partialTick);
        ProjectileVisualsFeature.renderHud(g, partialTick);
        ShulkerPreviewFeature.renderWorldDropped(g, partialTick);
    }

    private static boolean onChatSend(String message) {
        return !BlockScanFeature.handleChatCommand(message);
    }
}
