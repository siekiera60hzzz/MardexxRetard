package ua.mardexx.retard.verification;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import ua.mardexx.retard.ClientBrand;
import ua.mardexx.retard.player.ghost.ChromeGhostRenderer;

/** Exercises all copied ghost shaders on the title screen, without joining a server. */
final class FakeLagSmokeCheck {
    static void init() {
        ClientTickEvents.END_CLIENT_TICK.register(new java.util.function.Consumer<net.minecraft.client.Minecraft>() {
            int frames;
            boolean done;
            public void accept(net.minecraft.client.Minecraft mc) {
                if(done || mc.getOverlay()!=null || mc.screen==null || ++frames<8)return;
                done=true;
                try(var renderer=new ChromeGhostRenderer()) {
                    var type=ChromeGhostRenderer.class;
                    var init=type.getDeclaredMethod("init");init.setAccessible(true);init.invoke(renderer);
                    var target=mc.getMainRenderTarget();
                    var scene=type.getDeclaredMethod("ensureScene",int.class,int.class);scene.setAccessible(true);scene.invoke(renderer,target.width,target.height);
                    var source=(GpuTextureView)get(renderer,"sceneView");
                    var mask=(GpuTextureView)get(renderer,"maskView");
                    var draw=type.getDeclaredMethod("draw",RenderPipeline.class,float.class,float.class,float.class,int.class,float.class,boolean.class,float.class,float.class,boolean.class,GpuTextureView.class,GpuTextureView.class,boolean.class);
                    draw.setAccessible(true);
                    for(String pipeline:new String[]{"surface","surfaceMask","columns","columnMask"}) {
                        draw.invoke(renderer,get(renderer,pipeline),0f,0f,0f,0xb4ffffff,.5f,true,.65f,1.3f,false,mask,source,pipeline.contains("column"));
                    }
                    var filter=type.getDeclaredMethod("filter",GpuTextureView.class,GpuTextureView.class,float.class,float.class,boolean.class,int.class,float.class,boolean.class);
                    filter.setAccessible(true);
                    filter.invoke(renderer,source,get(renderer,"pingView"),.001f,0f,false,0xffffffff,1f,false);
                    filter.invoke(renderer,mask,target.getColorTextureView(),0f,0f,true,0xffffffff,.001f,true);
                    if(!ClientBrand.NAME.equals("MardexxRetard"))throw new AssertionError("Brand name");
                    CombatCheck.result("PASS");
                    System.out.println("FAKELAG_SHADER_SMOKE_PASS "+ClientBrand.NAME);
                } catch(Throwable failure) {
                    CombatCheck.result("FAIL");failure.printStackTrace();
                } finally {mc.stop();}
            }
        }::accept);
    }
    private static Object get(Object instance,String name)throws Exception {
        var field=instance.getClass().getDeclaredField(name);field.setAccessible(true);return field.get(instance);
    }
}
