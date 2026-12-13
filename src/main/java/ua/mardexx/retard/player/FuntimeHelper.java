package ua.mardexx.retard.player;

import java.util.Locale;
import java.util.UUID;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientEntityEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundBossEventPacket;
import net.minecraft.world.BossEvent;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.ChargedProjectiles;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.friends.FriendFeatures;

/** FunTime item binds and automatic use, recovered from FuntimeHelper and iF/iJ. */
public final class FuntimeHelper {
    private static final Modules.Entry MODULE=Modules.implement("FuntimeHelper");
    private static final Modules.Option AUTO_POINT=MODULE.bool("autoPoint","Auto waypoint",false);
    private static final Modules.Option SIT=MODULE.bool("sitWithItem","Sit with item",false);
    static final Modules.Option EVENT_TIMER=MODULE.bool("notify.timerBeforeEventOnLogout","Event timer",false).visibleWhen(()->false);
    static final Modules.Option MINES=MODULE.bool("notify.notifyMines","Mine",false).visibleWhen(()->false);
    static final Modules.Option PICKUP=MODULE.bool("notify.notifyPickupDonatItem","Premium item pickup",true).visibleWhen(()->false);
    static final Modules.Option BANS=MODULE.bool("notify.notifyBanMute","Player ban",false).visibleWhen(()->false);
    static final Modules.Option SELF_BAN=MODULE.bool("notify.notifyIfYouAreBanned","Your ban",true).visibleWhen(()->false);
    private static final Modules.Option NOTIFY=MODULE.group("notify","Notifications",java.util.List.of(EVENT_TIMER,MINES,PICKUP,BANS,SELF_BAN));
    static final Modules.Option NORMAL_MINE=MODULE.bool("mineType.normal","Common",false).visibleWhen(()->false);
    static final Modules.Option MYTHICAL_MINE=MODULE.bool("mineType.mythical","Mythic",true).visibleWhen(()->false);
    static final Modules.Option LEGENDARY_MINE=MODULE.bool("mineType.legendary","Legendary",true).visibleWhen(()->false);
    private static final Modules.Option MINE_TYPE=MODULE.group("mineType","Mine type",java.util.List.of(NORMAL_MINE,MYTHICAL_MINE,LEGENDARY_MINE)).visibleWhen(MINES::enabled);
    static final Modules.Option OTHERS=MODULE.bool("considerOthers","Other players' pickups",true).visibleWhen(PICKUP::enabled);
    static final Modules.Option IGNORE_AC=MODULE.bool("ignoreAntiCheatBans","Ignore anti-cheat bans",true).visibleWhen(BANS::enabled);
    private static final Modules.Option TRAPS=MODULE.bool("trapDetect","Trap time remaining",false);
    private static final Modules.Option GOD=MODULE.bool("autoUseGodAuraOnNegativeEffects","Auto-use Divine Aura with negative effects",true);
    private static final Modules.Option DISORIENT=MODULE.bool("autoUseDisorientation","Auto-use Disorientation",false);
    private static final Modules.Option SPAWN=MODULE.bool("onPlayerSpawnNearby","When a player spawns nearby",false).visibleWhen(DISORIENT::enabled);
    private static final Modules.Option PVP=MODULE.bool("onlyInPvpMode","Only during PvP",true).visibleWhen(DISORIENT::enabled);
    private static final Modules.Option HEALTH=MODULE.number("healthForUse","Health threshold",14,3,19,.5).visibleWhen(DISORIENT::enabled);
    private static final Modules.Option LEGIT=MODULE.bool("useLegit","Legit use",false);
    private static final Modules.Option CROSSBOW=MODULE.key("crossbowShot","Fire crossbow",-1);
    private static Modules.Option stratumTrap;
    public record BoundHotkey(String name, Modules.Option bind, ItemStack icon, java.util.function.Predicate<ItemStack> matcher) {}
    public enum SpecialItem {
        DESORIENTATION("disorientKey","Disorientation","Дезориентация",Items.ENDER_EYE,"desorientation"),
        TRAP("trapKey","Trap","Трапка",Items.NETHERITE_SCRAP,"trap"),
        FIERYTORNADO("fieryToradaneKey","Fire Tornado","Огненный смерч",Items.FIRE_CHARGE,"fierytornado"),
        FREEZEBALL("freezeball","Freezing Snowball","Снежок заморозка",Items.SNOWBALL,"freezeball"),
        SHEER_DUST("visibleDustKey","Revealing Dust","Явная пыль",Items.SUGAR,"sheerdust"),
        STRATUM("plastKey","Layer","Пласт",Items.DRIED_KELP,"stratum"),
        GODS_AURA("godAuraKey","Divine Aura","Божья аура",Items.PHANTOM_MEMBRANE,"godsaura"),
        HOLY_WATER("holyWaterKey","Holy Water","Святая вода",Items.SPLASH_POTION,"potion-holy-water"),
        RAGE("rageKey","Potion of Wrath","Зелье Гнева",Items.SPLASH_POTION,"potion-rage"),
        PALADIN("paladinKey","Paladin Potion","Зелье Палладина",Items.SPLASH_POTION,"potion-paladin"),
        ASSASSIN("assassinKey","Assassin Potion","Зелье Ассасина",Items.SPLASH_POTION,"potion-assassin"),
        DROWSINESS("drowsinessKey","Sleeping Potion","Снотворное",Items.SPLASH_POTION,"potion-drowsiness"),
        RADIATION("radiationKey","Radiation Potion","Зелье Радиации",Items.SPLASH_POTION,"potion-radiation");
        private final Item item;
        private final String name,serverName,id,key;
        private Modules.Option binding;
        SpecialItem(String key,String name,String serverName,Item item,String id) { this.key=key;this.name=name;this.serverName=serverName;this.item=item;this.id=id; }
        public boolean matches(ItemStack stack) {
            if (!stack.is(item)) return false;
            var data=stack.get(DataComponents.CUSTOM_DATA);
            boolean tagged=data!=null && (data.copyTag().getStringOr("don-item","").contains(id)
                    || data.copyTag().contains("spooky-item"));
            String display = stack.getHoverName().getString().toLowerCase(Locale.ROOT);
            return tagged || display.contains(serverName.toLowerCase(Locale.ROOT)) || display.contains(name.toLowerCase(Locale.ROOT));
        }
    }
    public static java.util.List<BoundHotkey> boundHotkeys() {
        var list=new java.util.ArrayList<BoundHotkey>(SpecialItem.values().length+2);
        for (var item:SpecialItem.values()) list.add(new BoundHotkey(item.name,item.binding,new ItemStack(item.item),item::matches));
        list.add(new BoundHotkey("Layer and Trap",stratumTrap,new ItemStack(Items.NETHERITE_SCRAP),SpecialItem.TRAP::matches));
        list.add(new BoundHotkey("Crossbow shot",CROSSBOW,new ItemStack(Items.CROSSBOW),s->s.is(Items.CROSSBOW)));
        return list;
    }
    private static UUID pvpBar;
    private static int ticks,lastAuto;

    public static void init() {
        var order=java.util.List.of(SpecialItem.TRAP,SpecialItem.FIERYTORNADO,SpecialItem.FREEZEBALL,SpecialItem.DESORIENTATION,
                SpecialItem.SHEER_DUST,SpecialItem.STRATUM,SpecialItem.RAGE,SpecialItem.HOLY_WATER,SpecialItem.PALADIN,
                SpecialItem.DROWSINESS,SpecialItem.ASSASSIN,SpecialItem.RADIATION,SpecialItem.GODS_AURA);
        String[] labels={"Trap key","Fire Tornado key","Freezing Snowball key","Disorientation key","Revealing Dust key",
                "Layer key","Wrath key","Holy Water key","Paladin key","Sleeping Potion key","Assassin key","Radiation key","Divine Aura key"};
        for(int i=0;i<order.size();i++){var item=order.get(i);item.binding=MODULE.key(item.key,labels[i],-1);}
        stratumTrap=MODULE.key("stratumTrapKey","Layer and Trap key",-1);
        InventoryUse.init();
        FuntimeTraps.init();
        FuntimeEvents.init();
        ClientTickEvents.START_CLIENT_TICK.register(FuntimeHelper::tick);
        ClientPlayConnectionEvents.DISCONNECT.register((handler,mc)->{pvpBar=null;ticks=lastAuto=0;});
        ClientEntityEvents.ENTITY_LOAD.register((entity,level)->{
            var mc=Minecraft.getInstance();
            if (MODULE.enabled() && DISORIENT.enabled() && SPAWN.enabled() && mc.player!=null
                    && entity instanceof LivingEntity living && living!=mc.player && living.isAlive()
                    && !living.isSpectator() && !FriendFeatures.isFriend(living.getName().getString())
                    && living.position().distanceTo(mc.player.getEyePosition())<=8) use(mc,SpecialItem.DESORIENTATION);
        });
    }
    public static boolean input(Minecraft mc,int code,int action) {
        if (!MODULE.enabled() || mc.player==null || mc.screen!=null || action!=org.lwjgl.glfw.GLFW.GLFW_PRESS) return false;
        boolean handled=false;
        if (code==(int)stratumTrap.number()) {
            ua.mardexx.retard.combat.ItemUseRotation.sequence(mc,mc.player.getYRot(),90,MODULE::enabled,
                    ()->use(mc,SpecialItem.STRATUM,false),()->use(mc,SpecialItem.TRAP));
            handled=true;
        }
        if (code==(int)CROSSBOW.number()) {
            InventoryUse.use(mc,s->s.is(Items.CROSSBOW) && !s.getOrDefault(DataComponents.CHARGED_PROJECTILES,ChargedProjectiles.EMPTY).isEmpty(),false,()->{});
            handled=true;
        }
        for (var item:SpecialItem.values()) if (code==(int)item.binding.number()) { use(mc,item);handled=true; }
        return handled;
    }
    private static boolean use(Minecraft mc,SpecialItem item) {
        return use(mc,item,LEGIT.enabled());
    }
    private static boolean use(Minecraft mc,SpecialItem item,boolean legit) {
        if (mc.player.getCooldowns().isOnCooldown(new ItemStack(item.item))) return false;
        return InventoryUse.use(mc,s->item.matches(s) && !mc.player.getCooldowns().isOnCooldown(s),legit,()->{});
    }
    private static void tick(Minecraft mc) {
        ticks++;
        if (!MODULE.enabled() || mc.player==null || !mc.player.isAlive() || ticks-lastAuto<10) return;
        if (DISORIENT.enabled() && (!PVP.enabled() || pvpBar!=null) && mc.player.getHealth()<=HEALTH.number()
                && !mc.player.getCooldowns().isOnCooldown(new ItemStack(SpecialItem.DESORIENTATION.item))) {
            use(mc,SpecialItem.DESORIENTATION);lastAuto=ticks;
        }
        var slow=mc.player.getEffect(MobEffects.SLOWNESS);
        var wither=mc.player.getEffect(MobEffects.WITHER);
        if (GOD.enabled() && slow!=null && wither!=null && slow.getDuration()>100 && wither.getDuration()>100
                && ticks-lastAuto>=10 && !mc.player.getCooldowns().isOnCooldown(new ItemStack(SpecialItem.GODS_AURA.item))) {
            use(mc,SpecialItem.GODS_AURA);lastAuto=ticks;
        }
    }
    public static void boss(ClientboundBossEventPacket packet) {
        packet.dispatch(new ClientboundBossEventPacket.Handler() {
            @Override public void add(UUID id,Component title,float progress,BossEvent.BossBarColor color,BossEvent.BossBarOverlay overlay,boolean dark,boolean music,boolean fog) {
                if (title.getString().toLowerCase(Locale.ROOT).contains("pvp")) pvpBar=id;
            }
            @Override public void remove(UUID id) { if (id.equals(pvpBar)) pvpBar=null; }
        });
    }
    public static boolean enabled() {return MODULE.enabled();}
    public static boolean inPvp() {return pvpBar!=null;}
    static boolean autoPoint() {return MODULE.enabled() && AUTO_POINT.enabled();}
    public static boolean trapDetect() {return MODULE.enabled() && TRAPS.enabled();}
    public static void beforeBlockUse(Minecraft mc,InteractionHand hand,BlockHitResult hit) {
        if (!MODULE.enabled() || !SIT.enabled() || mc.player==null || hand!=InteractionHand.MAIN_HAND || hit.getDirection()!=Direction.UP) return;
        var block=mc.level.getBlockState(hit.getBlockPos()).getBlock();
        if ((block instanceof StairBlock || block instanceof SlabBlock) && mc.level.isEmptyBlock(hit.getBlockPos().above())) InventoryUse.emptyHand(mc);
    }
    private FuntimeHelper() {}
}
