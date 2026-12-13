package ua.mardexx.retard.ui;

import com.mojang.blaze3d.platform.NativeImage;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

final class UiIcons {
    private record Icon(Identifier texture,int width,int height) {}
    private static final Map<String,Icon> textures=new HashMap<>();
    private static Icon load(String name) {
        try(var stream=UiIcons.class.getResourceAsStream("/assets/mardexx/icons/gui/"+name+".png")) {
            var pixels=NativeImage.read(java.util.Objects.requireNonNull(stream));
            var id=Identifier.fromNamespaceAndPath("mardexx","ui/icon_"+name);
            var icon=new Icon(id,pixels.getWidth(),pixels.getHeight());
            Minecraft.getInstance().getTextureManager().register(id,new UiTexture(id.toString(),pixels));
            return icon;
        } catch(java.io.IOException ex) {throw new IllegalStateException("Cannot read original GUI icon "+name,ex);}
    }
    static void checkbox(GuiGraphics g,boolean checked,float x,float y,float amount,int color) {
        if(amount<=0)return;
        var icon=textures.computeIfAbsent(checked?"check":"xmark",UiIcons::load);
        float size=checked?6:4;
        if(!checked){x++;y++;}
        g.pose().pushMatrix();g.pose().translate(x+size/2,y+size/2);g.pose().scale(amount,amount);
        g.pose().translate(-size/2,-size/2);g.pose().scale(size/icon.width,size/icon.height);
        g.blit(RenderPipelines.GUI_TEXTURED,icon.texture,0,0,0,0,icon.width,icon.height,icon.width,icon.height,UiOpacity.color(color));
        g.pose().popMatrix();
    }
    private UiIcons() {}
}
