package ua.mardexx.retard.combat;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.player.mixin.SlotSync;
import static ua.mardexx.retard.combat.AuraGeometry.*;

/** Reference ElytraTarget and at: chase radius, directional lead and four rocket modes. */
public final class ElytraTarget {
    private static final Modules.Entry MODULE=Modules.implement("ElytraTarget");
    private static final Modules.Option DISTANCE=MODULE.number("chaseDistance","Chase distance",50,10,100,5);
    private static final Modules.Option ROCKET=MODULE.choice("useFirework","Use fireworks","Disabled","Disabled","On key press","Timed","Automatic");
    private static final Modules.Option OUTRUN=MODULE.bool("outrun","Overtake",true);
    private static final Modules.Option LEAD=MODULE.number("overshoot","Overshoot",5,0,6,1).visibleWhen(OUTRUN::enabled);
    private static final Modules.Option DELAY=MODULE.number("delayTicks","Delay (ticks)",20,2,60,1).visibleWhen(()->ROCKET.value().equals("Timed"));
    private static final Modules.Option KEY=MODULE.key("key","Button",-1).visibleWhen(()->ROCKET.value().equals("On key press"));
    private static net.minecraft.client.player.LocalPlayer swapOwner;
    private static int pendingSlot=-1,pendingButton,restoreAt;

    static void init() {
        ClientTickEvents.START_CLIENT_TICK.register(mc->{
            if(mc.player!=swapOwner){pendingSlot=-1;swapOwner=mc.player;}
            if(pendingSlot>=0 && mc.player!=null && mc.gameMode!=null && mc.player.tickCount>=restoreAt
                    && mc.player.containerMenu==mc.player.inventoryMenu)restoreSwap(mc);
        });
        ClientPlayConnectionEvents.DISCONNECT.register((connection,mc)->{pendingSlot=-1;swapOwner=null;});
    }
    static boolean active(Minecraft mc){return MODULE.enabled() && mc.player!=null && mc.player.isFallFlying();}
    static double detection(Minecraft mc,double attackRange,double normal) {return active(mc)?DISTANCE.number()+attackRange:normal;}
    static Vec3 leadOffset(Minecraft mc,LivingEntity target) {
        // at uses the target's look direction, not its velocity.
        return active(mc) && OUTRUN.enabled() && target.isFallFlying()?target.getLookAngle().normalize().scale(LEAD.number()):Vec3.ZERO;
    }
    static Rotation rotate(Minecraft mc,LivingEntity target,boolean attacking,Rotation previous) {
        var base=previous==null?camera(mc):previous;
        var eye=mc.player.getEyePosition();var offset=attacking?Vec3.ZERO:leadOffset(mc,target);
        var point=nearest(eye,target.getBoundingBox().move(offset).deflate(.01));
        var delta=rotation(eye,point).delta(base);var random=java.util.concurrent.ThreadLocalRandom.current();
        return base.add(delta.yaw()+random.nextFloat(-1,1),delta.pitch()+random.nextFloat(-1,1)).normalized(mc,base);
    }
    static boolean withinLeadLimit(Minecraft mc,LivingEntity target) {
        if(!active(mc) || !OUTRUN.enabled() || !target.isFallFlying())return true;
        return target.position().add(leadOffset(mc,target)).distanceTo(mc.player.getEyePosition())<=12;
    }
    static void afterAuraTick(Minecraft mc,Rotation aim) {
        if(!MODULE.enabled() || AttackAura.target()==null || mc.player==null || !mc.player.isFallFlying())return;
        boolean use=switch(ROCKET.value()) {
            case "Timed" -> mc.player.tickCount%(int)DELAY.number()==0;
            case "Automatic" -> {
                // The legacy helper compares the current aim with cW(velocity-as-point).
                var delta=rotation(mc.player.getEyePosition(),mc.player.getDeltaMovement()).delta(aim==null?camera(mc):aim);
                yield mc.player.tickCount%5==0 && (mc.player.getDeltaMovement().length()<1.5 || Math.hypot(delta.yaw(),delta.pitch())>150);
            }
            default -> false;
        };
        if(use)useRocket(mc);
    }
    public static void onPress(Minecraft mc,int key) {
        if(MODULE.enabled() && ROCKET.value().equals("On key press") && KEY.number()==key)useRocket(mc);
    }
    private static void restoreSwap(Minecraft mc) {
        mc.gameMode.handleInventoryMouseClick(mc.player.inventoryMenu.containerId,pendingSlot,pendingButton,ClickType.SWAP,mc.player);
        pendingSlot=-1;
    }
    private static void useRocket(Minecraft mc) {
        if(!active(mc) || mc.gameMode==null || !mc.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA))return;
        var p=mc.player;
        for(var hand:InteractionHand.values())if(p.getItemInHand(hand).is(Items.FIREWORK_ROCKET)) {mc.gameMode.useItem(p,hand);return;}
        if(p.containerMenu!=p.inventoryMenu || !p.inventoryMenu.getCarried().isEmpty())return;
        // Finish the previous owned transaction before starting another one.
        if(pendingSlot>=0)restoreSwap(mc);
        var inv=p.getInventory();int rocket=-1;
        for(int i=0;i<36;i++)if(inv.getItem(i).is(Items.FIREWORK_ROCKET)){rocket=i;break;}
        if(rocket<0)return;
        int previous=inv.getSelectedSlot();boolean usingMain=p.isUsingItem() && p.getUsedItemHand()==InteractionHand.MAIN_HAND;
        int button=usingMain?40:rocket<9?rocket:previous%8+1;
        boolean swap=usingMain || rocket>=9;
        if(swap){
            pendingSlot=rocket<9?rocket+36:rocket;pendingButton=button;swapOwner=p;restoreAt=p.tickCount+10;
            mc.gameMode.handleInventoryMouseClick(p.inventoryMenu.containerId,pendingSlot,button,ClickType.SWAP,p);
        }
        if(!usingMain)inv.setSelectedSlot(button);
        try {((SlotSync)mc.gameMode).mardexx$syncHand();mc.gameMode.useItem(p,usingMain?InteractionHand.OFF_HAND:InteractionHand.MAIN_HAND);}
        finally {inv.setSelectedSlot(previous);((SlotSync)mc.gameMode).mardexx$syncHand();}
    }
    private ElytraTarget() {}
}
