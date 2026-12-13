package ua.mardexx.retard.verification;

import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.*;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.combat.AutoSwap;
import ua.mardexx.retard.ui.AutoSwapScreen;
import static ua.mardexx.retard.verification.CombatCheck.*;

/** Real server inventory transactions, component matching and radial input lifecycle. */
final class AutoSwapCheck {
    private static int tick,stage,at;
    private static volatile boolean prepared;
    private static volatile ItemStack off=ItemStack.EMPTY,slot3=ItemStack.EMPTY,slot12=ItemStack.EMPTY;
    private static volatile int selected;
    private static ItemStack namedShield;
    private static Modules.Option option(String key)throws Exception{return (Modules.Option)((Map<?,?>)get(Modules.get("AutoSwap"),"settings")).get(key);}
    private static void press(Minecraft mc){AutoSwap.input(mc,75,org.lwjgl.glfw.GLFW.GLFW_PRESS);}
    private static void advance(){stage++;at=tick;}
    static boolean tick(Minecraft mc)throws Exception {
        tick++;
        if(tick>600)throw new AssertionError("AutoSwap timeout at stage "+stage);
        if(stage==0) {
            if(!prepared) {
                prepared=true;enabled(false);
                if(!Modules.get("AutoSwap").enabled())Modules.get("AutoSwap").toggle();
                option("swapKey").setKey(75);option("firstItem").select("Shield");option("secondItem").select("Totem");option("swapMode").select("Two items");
                mc.getSingleplayerServer().execute(()->{
                    var p=mc.getSingleplayerServer().getPlayerList().getPlayers().getFirst();
                    p.getInventory().clearContent();p.getInventory().setItem(0,new ItemStack(Items.DIAMOND_SWORD));
                    p.getInventory().setItem(3,new ItemStack(Items.SHIELD));p.getInventory().setItem(12,new ItemStack(Items.TOTEM_OF_UNDYING));
                    p.setItemSlot(EquipmentSlot.OFFHAND,new ItemStack(Items.STONE));p.getInventory().setSelectedSlot(0);p.inventoryMenu.broadcastChanges();
                });
            }
            if(tick>=25){check(mc.player.getInventory().getItem(3).is(Items.SHIELD),"AutoSwap inventory setup reached client");press(mc);advance();}
        } else if(tick-at>=12) {
            if(stage==1) {
                check(off.is(Items.SHIELD) && slot3.is(Items.STONE),"Hotbar packet swaps first item with offhand on server");
                check(selected==0,"Hotbar swap restores selected sword slot on server");press(mc);advance();
            } else if(stage==2) {
                check(off.is(Items.TOTEM_OF_UNDYING) && slot12.is(Items.SHIELD),"Inventory click switches shield to totem on server");press(mc);advance();
            } else if(stage==3) {
                check(off.is(Items.SHIELD) && slot12.is(Items.TOTEM_OF_UNDYING),"Repeated press alternates back without losing items");
                if(!option("ignoreNormalTotems").enabled())option("ignoreNormalTotems").next(1);press(mc);advance();
            } else if(stage==4) {
                check(off.is(Items.SHIELD),"Ignore-normal-totems rejects ordinary totem");
                option("ignoreNormalTotems").next(1);
                namedShield=new ItemStack(Items.SHIELD);namedShield.set(DataComponents.CUSTOM_NAME,Component.literal("Saved shield"));
                AutoSwap.remember(mc,0,namedShield);
                AutoSwap.remember(mc,1,new ItemStack(Items.TOTEM_OF_UNDYING));
                mc.getSingleplayerServer().execute(()->{
                    var p=mc.getSingleplayerServer().getPlayerList().getPlayers().getFirst();p.getInventory().setItem(15,namedShield.copy());p.inventoryMenu.broadcastChanges();
                });
                option("swapMode").select("Three items");advance();
            } else if(stage==5) {
                press(mc);check(mc.screen instanceof AutoSwapScreen,"Holding radial bind opens three-item selector");
                check(AutoSwap.available(0),"Saved named shield found by its components");
                check(AutoSwap.item(0).getHoverName().getString().equals("Saved shield"),"Radial icon preserves custom item name");
                mc.setScreen(null);AutoSwap.choose(mc,0);advance();
            } else if(stage==6) {
                check(ItemStack.isSameItemSameComponents(off,namedShield),"Radial selection equips exact saved item rather than plain shield");
                var cache=AutoSwap.class.getDeclaredField("loaded");cache.setAccessible(true);cache.setBoolean(null,false);
                var templates=(ItemStack[])get(AutoSwap.class,"saved");java.util.Arrays.fill(templates,ItemStack.EMPTY);
                press(mc);check(ItemStack.isSameItemSameComponents(AutoSwap.item(0),namedShield),"Saved item components survive disk reload");mc.setScreen(null);
                check(AutoSwapScreen.sector(0,0)==-1 && AutoSwapScreen.sector(0,-4)==-1,"Radial center has original five-unit dead zone");
                check(AutoSwapScreen.sector(100,-50)==0 && AutoSwapScreen.sector(0,100)==1 && AutoSwapScreen.sector(-100,-50)==2,"Radial sectors follow original angular ordering");
                AutoSwap.forget(mc,0);check(AutoSwap.item(0).isEmpty(),"Deleting a radial item clears the saved template");
                var path=net.fabricmc.loader.api.FabricLoader.getInstance().getConfigDir().resolve("mardexx/swapItem/0.json");
                check(!java.nio.file.Files.exists(path),"Deleting radial item also removes its persisted file");
                check(net.fabricmc.loader.api.FabricLoader.getInstance().isModLoaded("ias"),"IAS loads alongside port and Fabric API");
                System.out.println("AUTO_SWAP_TEST_COMPLETE");result("PASS");mc.stop();return true;
            }
        }
        mc.getSingleplayerServer().execute(()->{
            var p=mc.getSingleplayerServer().getPlayerList().getPlayers().getFirst();off=p.getOffhandItem().copy();slot3=p.getInventory().getItem(3).copy();slot12=p.getInventory().getItem(12).copy();selected=p.getInventory().getSelectedSlot();
        });
        return false;
    }
    private AutoSwapCheck() {}
}
