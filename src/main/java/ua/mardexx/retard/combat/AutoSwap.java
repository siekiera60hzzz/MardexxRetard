package ua.mardexx.retard.combat;

import com.google.gson.*;
import com.mojang.serialization.JsonOps;
import java.nio.file.*;
import java.util.function.Predicate;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.*;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.player.mixin.SlotSync;
import ua.mardexx.retard.ui.AutoSwapScreen;
import ua.mardexx.retard.ui.NotificationHud;

/** Reference AutoSwap: two predicates or three component-matched saved items. */
public final class AutoSwap {
    private static final Modules.Entry MODULE=Modules.implement("AutoSwap");
    private static final Modules.Option KEY=MODULE.key("swapKey","Swap key",-1);
    private static final Modules.Option MODE=MODULE.choice("swapMode","Swap mode","Two items","Two items","Three items");
    private static final String[] ITEMS={"Shield","Firework","Rune","Totem","Golden apple","Any food","Sphere"};
    private static final Modules.Option FIRST=MODULE.choice("firstItem","First item","Sphere",ITEMS).visibleWhen(()->!radial());
    private static final Modules.Option SECOND=MODULE.choice("secondItem","Second item","Totem",ITEMS).visibleWhen(()->!radial());
    private static final Modules.Option IGNORE=MODULE.bool("ignoreNormalTotems","Ignore regular totems",false)
            .visibleWhen(()->!radial() && (FIRST.value().equals("Totem") || SECOND.value().equals("Totem")));
    private static final Modules.Option LOG=MODULE.bool("log","Notification",false);
    private static final ItemStack[] saved={ItemStack.EMPTY,ItemStack.EMPTY,ItemStack.EMPTY};
    private static final boolean[] available=new boolean[3];
    private static boolean loaded;
    public static void init() {}
    public static boolean radial(){return MODE.value().equals("Three items");}
    public static int key(){return (int)KEY.number();}
    public static boolean input(Minecraft mc,int code,int action) {
        if(!MODULE.enabled() || mc.player==null || mc.screen!=null || code!=key() || action!=org.lwjgl.glfw.GLFW.GLFW_PRESS)return false;
        if(radial()) {
            load(mc);for(int i=0;i<3;i++){var sample=saved[i];available[i]=!sample.isEmpty() && find(mc,s->ItemStack.isSameItemSameComponents(s,sample))>=0;}
            mc.setScreen(new AutoSwapScreen());
        } else swapPair(mc);
        return true;
    }
    public static ItemStack item(int index){return saved[index].copy();}
    public static boolean available(int index){return available[index];}
    public static void choose(Minecraft mc,int index) {
        if(index<0 || index>=3 || saved[index].isEmpty() || !available[index])return;
        var sample=saved[index];
        if(!ItemStack.isSameItemSameComponents(mc.player.getOffhandItem(),sample))swap(mc,s->ItemStack.isSameItemSameComponents(s,sample));
    }
    public static void remember(Minecraft mc,int index,ItemStack stack) {
        if(index<0 || index>=3 || stack.isEmpty())return;
        saved[index]=stack.copyWithCount(1);persist(mc,index);
    }
    public static void forget(Minecraft mc,int index) {
        if(index<0 || index>=3)return;
        saved[index]=ItemStack.EMPTY;available[index]=false;persist(mc,index);
    }
    private static void swapPair(Minecraft mc) {
        var first=predicate(FIRST.value());var second=predicate(SECOND.value());var offhand=mc.player.getOffhandItem();
        if(first.test(offhand))swap(mc,second);
        else if(second.test(offhand))swap(mc,first);
        else if(!swap(mc,first))swap(mc,second);
    }
    private static Predicate<ItemStack> predicate(String type) {
        return stack->!stack.isEmpty() && switch(type) {
            case "Shield"->stack.is(Items.SHIELD);
            case "Firework"->stack.is(Items.FIREWORK_ROCKET);
            case "Rune"->(stack.is(Items.FIREWORK_STAR)||stack.is(Items.POPPED_CHORUS_FRUIT)) && stack.isEnchanted();
            case "Totem"->stack.is(Items.TOTEM_OF_UNDYING) && (!IGNORE.enabled() || stack.isEnchanted());
            case "Golden apple"->stack.is(Items.GOLDEN_APPLE);
            case "Any food"->stack.has(DataComponents.FOOD);
            case "Sphere"->stack.is(Items.PLAYER_HEAD) && (stack.has(DataComponents.ATTRIBUTE_MODIFIERS)
                    || stack.has(DataComponents.CUSTOM_DATA) && (stack.get(DataComponents.CUSTOM_DATA).copyTag().contains("AttributeModifiers") || stack.get(DataComponents.CUSTOM_DATA).copyTag().contains("sphereEffect")));
            default->false;
        };
    }
    private static int find(Minecraft mc,Predicate<ItemStack> predicate) {
        for(int i=0;i<36;i++)if(predicate.test(mc.player.getInventory().getItem(i)))return i;
        return -1;
    }
    private static boolean swap(Minecraft mc,Predicate<ItemStack> predicate) {
        if(mc.gameMode==null || mc.player.containerMenu!=mc.player.inventoryMenu || !mc.player.inventoryMenu.getCarried().isEmpty())return false;
        int slot=find(mc,predicate);if(slot<0)return false;
        var inv=mc.player.getInventory();var stack=inv.getItem(slot);
        if(LOG.enabled())NotificationHud.show(stack.getHoverName(),"I",0xffffffff,1500);
        if(slot<9) {
            int previous=inv.getSelectedSlot();inv.setSelectedSlot(slot);
            try {
                ((SlotSync)mc.gameMode).mardexx$syncHand();
                mc.player.connection.send(new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.SWAP_ITEM_WITH_OFFHAND,BlockPos.ZERO,Direction.DOWN));
            } finally {inv.setSelectedSlot(previous);((SlotSync)mc.gameMode).mardexx$syncHand();}
        } else mc.gameMode.handleInventoryMouseClick(mc.player.inventoryMenu.containerId,slot,40,ClickType.SWAP,mc.player);
        return true;
    }
    private static Path file(int index){return FabricLoader.getInstance().getConfigDir().resolve("mardexx/swapItem/"+index+".json");}
    private static void load(Minecraft mc) {
        if(loaded)return;loaded=true;
        for(int i=0;i<3;i++)if(Files.isRegularFile(file(i)))try(var reader=Files.newBufferedReader(file(i))) {
            saved[i]=ItemStack.CODEC.parse(mc.level.registryAccess().createSerializationContext(JsonOps.INSTANCE),JsonParser.parseReader(reader)).getOrThrow();
        }catch(Exception e){org.slf4j.LoggerFactory.getLogger(ua.mardexx.retard.ClientBrand.NAME).warn("Could not read AutoSwap item {}",i,e);}
    }
    private static void persist(Minecraft mc,int index) {
        var file=file(index);
        try {
            if(saved[index].isEmpty()){Files.deleteIfExists(file);return;}
            Files.createDirectories(file.getParent());var tmp=Files.createTempFile(file.getParent(),"item-",".tmp");
            try {
                var json=ItemStack.CODEC.encodeStart(mc.level.registryAccess().createSerializationContext(JsonOps.INSTANCE),saved[index]).getOrThrow();
                Files.writeString(tmp,json.toString());Files.move(tmp,file,StandardCopyOption.REPLACE_EXISTING);
            }finally{Files.deleteIfExists(tmp);}
        }catch(Exception e){org.slf4j.LoggerFactory.getLogger(ua.mardexx.retard.ClientBrand.NAME).warn("Could not save AutoSwap item {}",index,e);}
    }
    private AutoSwap() {}
}
