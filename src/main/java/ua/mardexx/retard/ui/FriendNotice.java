package ua.mardexx.retard.ui;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import net.minecraft.world.entity.player.PlayerSkin;

public final class FriendNotice {
    private static PlayerSkin skin;
    private static Component message;
    private static long shown;

    public static void init() {
        ClientPlayConnectionEvents.DISCONNECT.register((connection,mc) -> message=null);
        HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("mardexx","friend_notice"),(g,delta) -> {
            var mc=Minecraft.getInstance();
            if (message==null || mc.player==null || Util.getMillis()-shown>=2000) return;
            float scale=2f/mc.getWindow().getGuiScale();
            var font=UiFont.regular(16);
            String text=message.getString();
            float width=font.width(text)+24;
            float x=g.guiWidth()/scale-width-6, y=g.guiHeight()/scale-26;
            g.pose().pushMatrix();
            g.pose().scale(scale,scale);
            UiShapes.box(g,x,y,width,14,4,UiShapes.WINDOW,UiShapes.OUTLINE);
            g.blit(RenderPipelines.GUI_TEXTURED,skin.body().texturePath(),(int)x+4,(int)y+3,8,8,8,8,8,8,64,64);
            g.blit(RenderPipelines.GUI_TEXTURED,skin.body().texturePath(),(int)x+4,(int)y+3,40,8,8,8,8,8,64,64);
            font.draw(g,text,x+18,y+2.5f,UiShapes.TEXT);
            g.pose().popMatrix();
        });
    }
    public static void show(PlayerSkin playerSkin,Component text) {
        skin=playerSkin;
        message=text.copy();
        shown=Util.getMillis();
    }
    private FriendNotice() {}
}
