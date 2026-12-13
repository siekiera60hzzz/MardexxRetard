package ua.mardexx.retard.combat;

import java.util.List;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientEntityEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.projectile.arrow.ThrownTrident;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.*;
import net.minecraft.world.phys.Vec3;
import ua.mardexx.retard.Modules;

/** Reference AutoTotem and Ri: danger gates, ordinary-totem preference and delayed return. */
public final class AutoTotem {
    private static final Modules.Entry MODULE=Modules.implement("AutoTotem");
    private static final Modules.Option HEALTH=MODULE.number("health","Health",4,1,20,.5);
    private static final Modules.Option ELYTRA_HEALTH=MODULE.number("healthWhenElytra","Health with elytra",10,1,20,.5);
    private static final Modules.Option ORB=MODULE.bool("dontTakeTotemIfOrbInOffhand","Skip when holding a sphere",true);
    private static final Modules.Option EATING=MODULE.bool("dontTakeTotemWhenEating","Skip while eating",false);
    private static final Modules.Option CART=MODULE.bool("takeIf.tntMinecart","TNT minecart",true);
    private static final Modules.Option CREEPER=MODULE.bool("takeIf.creeper","Creeper",false);
    private static final Modules.Option TNT=MODULE.bool("takeIf.tnt","TNT",false);
    private static final Modules.Option TRIDENT=MODULE.bool("takeIf.trident","Trident",false);
    private static final Modules.Option FALL=MODULE.bool("takeIf.falling","Falling",false);
    private static final Modules.Option CRYSTAL=MODULE.bool("takeIf.crystal","Crystal",true);
    private static final Modules.Option TAKE=MODULE.group("takeIf","Equip when",List.of(CART,CREEPER,TNT,TRIDENT,FALL,CRYSTAL));
    private static final Modules.Option RADIUS=MODULE.number("checkRadius","Check radius",4,3,60,.5)
            .visibleWhen(()->CART.enabled() || CREEPER.enabled() || TNT.enabled() || CRYSTAL.enabled());
    private static final Modules.Option DISTANCE=MODULE.number("fallDistance","Fall distance",10,10,60,5).visibleWhen(FALL::enabled);
    private static LocalPlayer owner;
    private static int savedSlot=-1,cooldown;
    private static boolean popped;
    public static void init() {
        for(var option:List.of(CART,CREEPER,TNT,TRIDENT,FALL,CRYSTAL))option.visibleWhen(()->false);
        ClientTickEvents.START_CLIENT_TICK.register(AutoTotem::tick);
        ClientEntityEvents.ENTITY_LOAD.register((entity,level)->{
            var mc=Minecraft.getInstance();
            if(usable(mc) && (!ORB.enabled() || !blockInOffhand(mc)) && danger(entity)
                    && mc.player.distanceTo(entity)<RADIUS.number())take(mc);
        });
        ClientPlayConnectionEvents.DISCONNECT.register((connection,mc)->reset(null));
    }
    private static void reset(LocalPlayer player){owner=player;savedSlot=-1;cooldown=0;popped=false;}
    private static boolean usable(Minecraft mc){return MODULE.enabled() && mc.player!=null && mc.level!=null && mc.gameMode!=null && mc.player.isAlive() && !mc.player.isSpectator();}
    private static boolean blockInOffhand(Minecraft mc){return mc.player.getOffhandItem().getItem() instanceof BlockItem;}
    private static boolean danger(Entity entity) {
        return CART.enabled() && entity.getType()==EntityType.TNT_MINECART
                || CREEPER.enabled() && entity.getType()==EntityType.CREEPER
                || TNT.enabled() && entity.getType()==EntityType.TNT
                || CRYSTAL.enabled() && entity.getType()==EntityType.END_CRYSTAL;
    }
    private static boolean nearby(Minecraft mc) {
        if(ORB.enabled() && blockInOffhand(mc))return false;
        return !mc.level.getEntities(mc.player,mc.player.getBoundingBox().inflate(RADIUS.number()),AutoTotem::danger).isEmpty();
    }
    private static boolean lowHealth(Minecraft mc) {
        float effective=mc.player.getHealth()+(mc.player.hasEffect(MobEffects.ABSORPTION)?mc.player.getAbsorptionAmount():0);
        return effective<(mc.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)?ELYTRA_HEALTH.number():HEALTH.number());
    }
    private static boolean trident(Minecraft mc) {
        return mc.level.getEntitiesOfClass(ThrownTrident.class,mc.player.getBoundingBox().inflate(5)).stream().anyMatch(entity->{
            var speed=entity.getDeltaMovement();var towards=mc.player.position().subtract(entity.position()).normalize();
            return speed.lengthSqr()>0 && speed.normalize().dot(towards)>.5
                    && !((ua.mardexx.retard.combat.mixin.TridentAccess)entity).mardexx$dealtDamage() && entity.clientSideReturnTridentTickCount==0;
        });
    }
    private static void tick(Minecraft mc) {
        if(mc.player!=owner)reset(mc.player);
        if(!usable(mc))return;
        cooldown--;
        var p=mc.player;
        if(p.getMainHandItem().is(Items.TOTEM_OF_UNDYING))return;
        boolean hazard=nearby(mc);
        if(EATING.enabled() && p.isUsingItem() && p.getUseItem().has(net.minecraft.core.component.DataComponents.FOOD) && !hazard)return;
        if(cooldown>0)return;
        if(p.getCooldowns().isOnCooldown(new ItemStack(Items.TOTEM_OF_UNDYING))){restore(mc);return;}
        if(lowHealth(mc) || hazard || FALL.enabled() && p.fallDistance>=DISTANCE.number() && !p.isFallFlying() || TRIDENT.enabled() && trident(mc)) {
            take(mc);if(hazard)cooldown=120;
        } else restore(mc);
    }
    private static boolean swap(Minecraft mc,int slot) {
        var p=mc.player;
        if(slot<0 || slot>=36 || p.containerMenu!=p.inventoryMenu || !p.inventoryMenu.getCarried().isEmpty())return false;
        mc.gameMode.handleInventoryMouseClick(p.inventoryMenu.containerId,slot<9?slot+36:slot,40,ClickType.SWAP,p);return true;
    }
    private static void take(Minecraft mc) {
        if(mc.player!=owner)reset(mc.player);
        var off=mc.player.getOffhandItem();
        if(savedSlot>=0 && !popped || off.is(Items.TOTEM_OF_UNDYING) && !off.isEnchanted())return;
        int best=-1;
        for(int i=0;i<36;i++) {
            var stack=mc.player.getInventory().getItem(i);if(!stack.is(Items.TOTEM_OF_UNDYING))continue;
            if(best<0 || mc.player.getInventory().getItem(best).isEnchanted() && !stack.isEnchanted())best=i;
        }
        if(best<0 || off.is(Items.TOTEM_OF_UNDYING) && off.isEnchanted() && mc.player.getInventory().getItem(best).isEnchanted())return;
        boolean remember=savedSlot<0 && !off.isEmpty();
        if(swap(mc,best)){if(remember)savedSlot=best;cooldown=20;}
    }
    private static void restore(Minecraft mc) {if(savedSlot>=0 && swap(mc,savedSlot)){savedSlot=-1;cooldown=5;}}
    public static void popped(Entity entity) {
        if(MODULE.enabled() && entity==Minecraft.getInstance().player){popped=true;cooldown=0;}
    }
    private AutoTotem() {}
}
