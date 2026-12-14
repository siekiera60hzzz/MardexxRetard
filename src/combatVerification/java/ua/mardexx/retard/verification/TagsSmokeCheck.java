package ua.mardexx.retard.verification;

import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemContainerContents;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.ui.UiFont;
import ua.mardexx.retard.visual.TagsFeature;

/** Isolated title-screen rendering; no accounts or multiplayer connections. */
final class TagsSmokeCheck {
    static int frames;
    static boolean done;
    static void init() {
        ScreenEvents.AFTER_INIT.register((mc,screen,w,h)->ScreenEvents.afterRender(screen).register((s,g,mx,my,delta)->{
            if(done || mc.getOverlay()!=null)return;
            try {
                check(TagsFeature.normalizeName("ᴀʙᴄ Żółć").equals("ABC Żółć"),"Name normalization and Polish characters");
                check(TagsFeature.roundedHealth(Float.NaN).equals("1.0"),"Non-finite health fallback");
                check(TagsFeature.roundedHealth(2.35f).equals("2.4"),"Decimal half-up health rounding");
                check(TagsFeature.duration(1220).equals("1:01"),"Potion duration");
                if(frames==0) {
                    Class<?> local=Class.forName("net.minecraft.client.player.LocalPlayer");
                    if(!ua.mardexx.retard.combat.mixin.AuraPlayerAccess.class.isAssignableFrom(local))throw new AssertionError("Reported position/rotation accessor mixin is missing");
                    System.out.println("AURA_REPORTED_STATE_MIXIN_PASS");
                    int options=Modules.get("Tags").allOptions().size();
                    check(options>=20,"CatLean settings registered");
                    check(Modules.get("Tags").allOptions().stream().noneMatch(o->o.label().equals("Show last position")),"Legacy settings removed");
                }
                UiFont.catlean(true).draw(g,"CatLean / Żółć / MardexxRetard",20,35,0xffffffff);
                check(UiFont.catlean(false).width("Potion 1:01")>0,"Both supplied fonts load");
                invoke("plate",new Class<?>[]{GuiGraphics.class,Component.class,float.class,float.class,boolean.class},g,Component.literal("CatLean 20.0 5.0m"),180f,75f,false);
                var options=Modules.get("Tags").allOptions();
                var healthMode=options.stream().filter(o->o.label().equals("Health mode")).findFirst().orElseThrow();
                healthMode.select(frames%2==0?"Hearts":"Dots");
                invoke("healthIcons",new Class<?>[]{GuiGraphics.class,float.class,float.class,float.class,float.class},g,25f,5f,180f,80f);
                ItemStack box=new ItemStack(Items.SHULKER_BOX);
                var contents=NonNullList.withSize(27,ItemStack.EMPTY);
                contents.set(0,new ItemStack(Items.DIAMOND,64));contents.set(26,new ItemStack(Items.TOTEM_OF_UNDYING));
                box.set(DataComponents.CONTAINER,ItemContainerContents.fromItems(contents));
                invoke("shulker",new Class<?>[]{GuiGraphics.class,Minecraft.class,ItemStack.class,float.class,float.class},g,mc,box,180f,115f);
                if(++frames>=24){done=true;CombatCheck.result("PASS");System.out.println("TAGS_SMOKE_PASS fonts, settings, plates, health sprites, sparse shulker contents");mc.stop();}
            } catch(Throwable failure){done=true;CombatCheck.result("FAIL");failure.printStackTrace();mc.stop();}
        }));
    }
    static void check(boolean value,String message){if(!value)throw new AssertionError(message);}
    static Object invoke(String name,Class<?>[] signature,Object... args)throws Exception {
        var m=TagsFeature.class.getDeclaredMethod(name,signature);m.setAccessible(true);return m.invoke(null,args);
    }
}
