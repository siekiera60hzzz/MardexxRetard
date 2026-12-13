package ua.mardexx.retard.player;

import net.minecraft.client.Minecraft;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.*;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.ItemContainerContents;
import ua.mardexx.retard.ui.NotificationHud;

/** Reference item pickup events are observed before vanilla removes/replaces their data. */
public final class FuntimeEvents {
    public static void init() {FuntimeAnnouncements.init();}
    private static boolean pickupEnabled(){return FuntimeHelper.enabled() && FuntimeHelper.PICKUP.enabled();}
    private static boolean donate(ItemStack stack) {
        var data=stack.get(DataComponents.CUSTOM_DATA);
        if(stack.isEmpty() || data==null)return false;
        var tag=data.copyTag();
        return tag.contains("don-item") || tag.contains("spooky-item");
    }
    public static void take(ClientboundTakeItemEntityPacket packet) {
        var mc=Minecraft.getInstance();
        if(!mc.isSameThread() || !pickupEnabled() || mc.player==null || mc.level==null) return;
        if(!(mc.level.getEntity(packet.getItemId()) instanceof ItemEntity entity) || !donate(entity.getItem()))return;
        Component prefix;
        if(packet.getPlayerId()==mc.player.getId())prefix=Component.literal("Premium item picked up: ");
        else {
            if(!FuntimeHelper.OTHERS.enabled())return;
            var collector=mc.level.getEntity(packet.getPlayerId());if(collector==null)return;
            prefix=collector.getName().copy();
            if(!prefix.getString().endsWith(" "))prefix=prefix.copy().append(" ");
            prefix=prefix.copy().append("Picked up premium item: ");
        }
        notify(prefix.copy().append(entity.getItem().getHoverName()),5000);
    }
    public static void slot(ClientboundContainerSetSlotPacket packet) {
        var mc=Minecraft.getInstance();
        if(!mc.isSameThread() || !pickupEnabled() || mc.player==null || packet.getContainerId()!=0 || packet.getSlot()<0 || packet.getSlot()>=mc.player.inventoryMenu.slots.size()) return;
        var next=packet.getItem();var previous=mc.player.inventoryMenu.getSlot(packet.getSlot()).getItem();
        if(!shulker(next) || !shulker(previous))return;
        var oldItems=NonNullList.withSize(27,ItemStack.EMPTY);var newItems=NonNullList.withSize(27,ItemStack.EMPTY);
        previous.getOrDefault(DataComponents.CONTAINER,ItemContainerContents.EMPTY).copyInto(oldItems);
        next.getOrDefault(DataComponents.CONTAINER,ItemContainerContents.EMPTY).copyInto(newItems);
        for(int i=0;i<27;i++)if(!ItemStack.matches(oldItems.get(i),newItems.get(i)) && donate(newItems.get(i)))
            notify(Component.literal("Premium item picked up (Shulker): ").append(newItems.get(i).getHoverName()),5000);
    }
    private static boolean shulker(ItemStack stack){return stack.getItem() instanceof BlockItem block && block.getBlock() instanceof net.minecraft.world.level.block.ShulkerBoxBlock;}
    static void notify(Component message,long duration) {
        notify("FuntimeHelper",message,duration);
    }
    static void notify(String module,Component message,long duration) {
        NotificationHud.show(message,"I",0xffbdbdff,duration);
        var mc=Minecraft.getInstance();
        if(mc.player!=null)mc.gui.getChat().addMessage(Component.literal("["+module+"] ").append(message));
    }
    private FuntimeEvents() {}
}
