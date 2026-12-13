package ua.mardexx.retard.player;

import java.util.function.Predicate;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundPlayerInputPacket;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.ItemStack;
import ua.mardexx.retard.player.mixin.SlotSync;
import ua.mardexx.retard.player.mixin.HelperInputAccess;

/** Reference sg/sW item transaction, using inventory SWAP for the removed pick-slot packet. */
public final class InventoryUse {
    private static Transaction pending;
    private static int ticks;
    private record Transaction(LocalPlayer owner, int slot, int selected, int started,
                               boolean inventory, Predicate<ItemStack> matches, Runnable before, int restoreAfter) {}

    public static void init() {
        ClientTickEvents.START_CLIENT_TICK.register(InventoryUse::tick);
        ClientPlayConnectionEvents.DISCONNECT.register((handler,mc)->pending=null);
    }

    public static boolean use(Minecraft mc, Predicate<ItemStack> matches, boolean legit, Runnable before) {
        if (pending!=null || !ready(mc)) return false;
        var inv=mc.player.getInventory();
        int slot=-1;
        for (int i=0;i<36;i++) if (matches.test(inv.getItem(i))) { slot=i; break; }
        if (slot<0) return false;
        int selected=inv.getSelectedSlot();
        boolean inventory=slot>=9;
        if (inventory) swap(mc,slot,selected);
        else inv.setSelectedSlot(slot);
        if (legit) {
            pending=new Transaction(mc.player,slot,selected,ticks,inventory,matches,before,4);
        } else {
            try { perform(mc,matches,before); }
            finally {
                if (inventory) swap(mc,slot,selected);
                else inv.setSelectedSlot(selected);
                sync(mc);
            }
        }
        return true;
    }

    /** The original sit helper temporarily picks an empty inventory slot for one tick. */
    public static boolean emptyHand(Minecraft mc) {
        if (pending!=null || !ready(mc) || mc.player.getMainHandItem().isEmpty()) return false;
        var inv=mc.player.getInventory();
        for (int slot=0;slot<36;slot++) if (inv.getItem(slot).isEmpty()) {
            int selected=inv.getSelectedSlot();boolean inventory=slot>=9;
            if (inventory) swap(mc,slot,selected);else inv.setSelectedSlot(slot);
            sync(mc);
            pending=new Transaction(mc.player,slot,selected,ticks,inventory,null,null,1);
            return true;
        }
        return false;
    }

    private static void tick(Minecraft mc) {
        ticks++;
        if (pending==null) return;
        var transaction=pending;
        if (mc.player!=transaction.owner || mc.gameMode==null) { pending=null; return; }
        int elapsed=ticks-transaction.started;
        if (elapsed==1 && transaction.matches!=null && ready(mc)) perform(mc,transaction.matches,transaction.before);
        if (elapsed>=transaction.restoreAfter && ready(mc)) {
            if (transaction.inventory) swap(mc,transaction.slot,transaction.selected);
            mc.player.getInventory().setSelectedSlot(transaction.selected);
            sync(mc);
            pending=null;
        }
    }

    private static boolean ready(Minecraft mc) {
        return mc.player!=null && mc.gameMode!=null && mc.player.isAlive()
                && mc.player.containerMenu==mc.player.inventoryMenu && mc.player.inventoryMenu.getCarried().isEmpty();
    }
    private static void perform(Minecraft mc,Predicate<ItemStack> matches,Runnable before) {
        if (mc.player == null || mc.gameMode == null || matches == null) return;
        // A user slot change or server inventory correction must not use an unrelated item.
        if (!matches.test(mc.player.getMainHandItem())) return;
        sync(mc);
        if (before != null) before.run();
        if (mc.player.isShiftKeyDown() && mc.player.connection != null) {
            var input=mc.player.getLastSentInput();
            var released=new Input(input.forward(),input.backward(),input.left(),input.right(),input.jump(),false,input.sprint());
            mc.player.connection.send(new ServerboundPlayerInputPacket(released));
            ((HelperInputAccess)mc.player).mardexx$lastSentInput(released);
            mc.player.setShiftKeyDown(false);
        }
        mc.gameMode.useItem(mc.player,InteractionHand.MAIN_HAND);
        mc.player.swing(InteractionHand.MAIN_HAND);
    }
    private static void swap(Minecraft mc,int slot,int selected) {
        mc.gameMode.handleInventoryMouseClick(mc.player.inventoryMenu.containerId,slot,selected,ClickType.SWAP,mc.player);
    }
    private static void sync(Minecraft mc) { ((SlotSync)mc.gameMode).mardexx$syncHand(); }
    private InventoryUse() {}
}
