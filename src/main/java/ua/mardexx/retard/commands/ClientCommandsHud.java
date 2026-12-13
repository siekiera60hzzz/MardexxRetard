package ua.mardexx.retard.commands;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import ua.mardexx.retard.ui.UiFont;
import ua.mardexx.retard.ui.VisualUi;
import ua.mardexx.retard.visual.VisualRender;

/** Renders active .gps radar arrow and persistent .waypoint markers from ClientCommands. */
public final class ClientCommandsHud {
    private ClientCommandsHud() {}

    public static void init() {
        HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("mardexx", "commands_world"), ClientCommandsHud::render);
    }

    private static void render(GuiGraphics g, net.minecraft.client.DeltaTracker delta) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null || mc.options.hideGui) {
            return;
        }
        if (ClientCommands.gpsActive()) {
            renderGpsArrow(g, mc);
        }
        String dim = mc.level.dimension().identifier().toString();
        var waypoints = ClientCommands.waypointsForDimension(dim);
        if (!waypoints.isEmpty()) {
            renderWaypoints(g, mc, waypoints);
        }
    }

    private static void renderGpsArrow(GuiGraphics g, Minecraft mc) {
        Camera camera = mc.gameRenderer.getMainCamera();
        if (camera == null || !camera.isInitialized()) {
            return;
        }
        Vec3 camPos = camera.position();
        double dx = ClientCommands.gpsX() - camPos.x;
        double dz = ClientCommands.gpsZ() - camPos.z;
        double dist = Math.hypot(dx, dz);

        int sw = mc.getWindow().getGuiScaledWidth();
        int sh = mc.getWindow().getGuiScaledHeight();
        float cx = sw * 0.5f;
        float cy = sh * 0.5f;

        float camYawRad = camera.yRot() * Mth.DEG_TO_RAD;
        float cos = Mth.cos(camYawRad);
        float sin = Mth.sin(camYawRad);
        double rotY = -(dz * cos - dx * sin);
        double rotX = -(dx * cos + dz * sin);
        float rad = (float) Math.atan2(rotY, rotX);
        float radius = 38.0f;
        float ax = cx + Mth.cos(rad) * radius;
        float ay = cy + Mth.sin(rad) * radius;

        int accent = VisualUi.theme(0.0f);
        g.pose().pushMatrix();
        g.pose().translate(ax, ay);
        g.pose().rotate(rad);
        VisualUi.blit(g, VisualRender.TEX_ARROW_GPS, -9.0f, -9.0f, 18.0f, 18.0f, 0, 0, 32, 32, 32, 32, VisualUi.withAlpha(accent, 240));
        g.pose().popMatrix();

        float scale = 2.0f / mc.getWindow().getGuiScale();
        g.pose().pushMatrix();
        g.pose().scale(scale, scale);
        String label = "GPS: " + (int) dist + "m";
        float lx = (ax / scale) - UiFont.bold(13).width(label) * 0.5f;
        float ly = (ay / scale) + 12.0f;
        UiFont.bold(13).draw(g, label, lx + 0.5f, ly + 0.5f, 0xCC000000);
        UiFont.bold(13).draw(g, label, lx, ly, 0xFFFFFFFF);
        g.pose().popMatrix();
    }

    private static void renderWaypoints(GuiGraphics g, Minecraft mc, java.util.List<ClientCommands.UserWaypoint> points) {
        float scale = 2.0f / mc.getWindow().getGuiScale();
        Vec3 camPos = mc.gameRenderer.getMainCamera().position();
        g.pose().pushMatrix();
        g.pose().scale(scale, scale);
        var font = UiFont.bold(14);
        var symbol = UiFont.waypoints(32);
        for (ClientCommands.UserWaypoint wp : points) {
            Vec3 world = new Vec3(wp.x(), wp.y() + 1.2, wp.z());
            Vec3 projected = mc.gameRenderer.projectPointToScreen(world);
            if (projected.z <= -1 || projected.z >= 1 || !Double.isFinite(projected.x) || !Double.isFinite(projected.y)) {
                continue;
            }
            float x = (float) ((projected.x + 1) * g.guiWidth() / (2 * scale));
            float y = (float) ((1 - projected.y) * g.guiHeight() / (2 * scale));
            int dist = (int) camPos.distanceTo(world);
            String text = wp.name() + ": " + dist + "m";
            float width = font.width(text);
            font.draw(g, text, x - width * 0.5f + 0.5f, y, 0xFF000000);
            font.draw(g, text, x - width * 0.5f, y - 0.5f, 0xFFFFFFFF);
            symbol.draw(g, "B", x - 8.0f, y - 16.5f, 0xFF000000);
            symbol.draw(g, "B", x - 8.5f, y - 17.0f, VisualUi.theme(0.0f));
        }
        g.pose().popMatrix();
    }
}
