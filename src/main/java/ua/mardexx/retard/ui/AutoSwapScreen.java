package ua.mardexx.retard.ui;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import org.joml.Matrix3x2f;
import ua.mardexx.retard.combat.AutoSwap;

/** Original three 120-degree sectors, five-unit dead zone and inventory item capture. */
public final class AutoSwapScreen extends Screen {
    private int selected=-1;
    public AutoSwapScreen(){super(Component.literal("Auto Swap"));}
    @Override public boolean isPauseScreen(){return false;}
    @Override public void renderBackground(GuiGraphics g,int x,int y,float delta) {}
    public static int sector(float dx,float dy) {
        if(Math.hypot(dx,dy)<=5)return -1;
        return (int)Math.floor((Math.toDegrees(Math.atan2(-dx,dy))+180)%360/120);
    }
    @Override public void render(GuiGraphics g,int mouseX,int mouseY,float delta) {
        float scale=2f/minecraft.getWindow().getGuiScale(),x=width/scale/2,y=height/scale/2;
        selected=sector(mouseX/scale-x,mouseY/scale-y);
        g.pose().pushMatrix();g.pose().scale(scale,scale);
        for(int i=0;i<3;i++) {
            var item=AutoSwap.item(i);boolean missing=!item.isEmpty()&&!AutoSwap.available(i);
            float offset=selected==i&&!missing?5:0;
            int color=missing?-1597231056:selected==i?-1597191120:-2139654281;
            var pose=new Matrix3x2f(g.pose());
            var bounds=new ScreenRectangle((int)(x-156),(int)(y-156),312,312).transformMaxBounds(pose);
            g.guiRenderState.submitGuiElement(new Sector(pose,x,y,50+offset,150+offset,i,color,bounds));
            double angle=Math.toRadians(i*120+60);float distance=125+offset/2;
            float ix=x+(float)Math.sin(angle)*distance,iy=y-(float)Math.cos(angle)*distance;
            if(item.isEmpty()) {
                g.fill((int)(ix-1),(int)(iy-8),(int)(ix+1),(int)(iy+8),0xffaaaaaa);
                g.fill((int)(ix-8),(int)(iy-1),(int)(ix+8),(int)(iy+1),0xffaaaaaa);
            } else {
                g.pose().pushMatrix();g.pose().translate((float)(Math.floor((ix-16)*2)/2),(float)(Math.floor((iy-16)*2)/2));g.pose().scale(2,2);
                g.renderItem(item,0,0);g.pose().popMatrix();
            }
        }
        g.pose().popMatrix();
    }
    private record Sector(Matrix3x2f pose,float x,float y,float inner,float outer,int index,int color,ScreenRectangle bounds) implements GuiElementRenderState {
        public RenderPipeline pipeline(){return RenderPipelines.GUI;}
        public TextureSetup textureSetup(){return TextureSetup.noTexture();}
        public ScreenRectangle scissorArea(){return null;}
        public void buildVertices(VertexConsumer out) {
            double start=index*120+.5-90,end=(index+1)*120-.5-90;
            for(int j=0;j<24;j++) {
                double a=Math.toRadians(start+(end-start)*j/24),b=Math.toRadians(start+(end-start)*(j+1)/24);
                vertex(out,a,inner);vertex(out,b,inner);vertex(out,b,outer);vertex(out,a,outer);
            }
        }
        private void vertex(VertexConsumer out,double angle,float r){out.addVertexWith2DPose(pose,x+(float)Math.cos(angle)*r,y+(float)Math.sin(angle)*r).setColor(color);}
    }
    public void released() {
        var mc=Minecraft.getInstance();int index=selected;
        mc.setScreen(null);
        if(index<0)return;
        if(AutoSwap.item(index).isEmpty())mc.setScreen(new Capture(index));
        else AutoSwap.choose(mc,index);
    }
    @Override public boolean keyPressed(KeyEvent key) {
        if(key.key()==261 || key.key()==259){AutoSwap.forget(minecraft,selected);return true;}
        return super.keyPressed(key);
    }
    private static final class Capture extends InventoryScreen {
        private final int index;
        Capture(int index){super(Minecraft.getInstance().player);this.index=index;}
        @Override protected void slotClicked(Slot slot,int id,int button,ClickType type) {
            if(slot!=null && slot.hasItem()) {AutoSwap.remember(minecraft,index,slot.getItem());minecraft.setScreen(null);}
        }
    }
}
