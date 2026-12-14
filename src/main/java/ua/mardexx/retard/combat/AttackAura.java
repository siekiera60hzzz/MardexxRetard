package ua.mardexx.retard.combat;

import java.util.Comparator;
import java.util.List;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.phys.Vec3;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.friends.FriendFeatures;
import ua.mardexx.retard.player.mixin.SlotSync;
import ua.mardexx.retard.ui.MardexxHud;
import static ua.mardexx.retard.combat.AuraGeometry.*;

/** AttackAura's targeting and attack gates; packet delivery belongs to the LocalPlayer hooks. */
public final class AttackAura {
    public static final class Options {
        final Modules.Entry module=Modules.implement("AttackAura");
        final Modules.Option players=module.bool("targets.players","Players",true);
        final Modules.Option mobs=module.bool("targets.mobs","Mobs",false);
        final Modules.Option villagers=module.bool("targets.villagers","Villagers",false);
        final Modules.Option invisibles=module.bool("targets.invisibles","Invisible",true);
        final Modules.Option naked=module.bool("targets.naked","Unarmored",true);
        final Modules.Option targets=module.group("targets","Targets",List.of(players,mobs,villagers,invisibles,naked));
        final Modules.Option priority=module.choice("priorityBy","Prioritize by","All","Distance","Health","Field of view","Armor","All");
        final Modules.Option aim=module.choice("aimType","Aim type","Grim/Vulcan","Grim/Vulcan","HVH","Polar","Matrix/Vulcan");
        final Modules.Option correction=module.choice("movementCorrection","Movement correction","Free","Free","Follow","Focused");
        final Modules.Option raytrace=module.bool("raytrace","Raytrace",true);
        final Modules.Option aimPoint=module.choice("aimPoint","Aim point","Default","Default","Closest hitbox");
        final Modules.Option visual=module.choice("showTarget","Target indicator","Ghosts","Ring","Ghosts","Diamond","None");
        final Modules.Option sprint=module.choice("sprint","Sprint","Legit","Legit","FunTime","Fast");
        final Modules.Option container=module.bool("dontAttackIf.openContainer","Container open",true);
        final Modules.Option gliding=module.bool("dontAttackIf.elytraFlying","Flying with elytra",true);
        final Modules.Option food=module.bool("dontAttackIf.usingFood","Eating",true);
        final Modules.Option dontAttack=module.group("dontAttackIf","Do not attack when",List.of(container,gliding,food));
        final Modules.Option range=module.number("attackRadius","Attack range",3,2.5,6,.1);
        final Modules.Option detection=module.number("detectionRadius","Pre-distance",1,0,6,.1);
        final Modules.Option yawSpeed=legit(module.number("yawSpeed","Yaw speed",.9,.1,.9,.05));
        final Modules.Option yawClamp=legit(module.number("yawSpeedClamp","Yaw speed limit",20,10,40,5));
        final Modules.Option random=legit(module.number("randomStrength","Randomness",1,0,3,.1));
        final Modules.Option pitch=legit(module.bool("rotatePitch","Rotate pitch",false));
        final Modules.Option pitchSpeed=module.number("pitchSpeed","Pitch speed",.05,.01,.2,.01).visibleWhen(()->legit() && pitch.enabled());
        final Modules.Option pitchClamp=module.number("pitchSpeedClamp","Pitch speed limit",2,1,10,1).visibleWhen(()->legit() && pitch.enabled());
        final Modules.Option normalize=legit(module.bool("normalizeInput","Normalize input",true));
        final Modules.Option snap=legit(module.bool("snapOnHit","Adjust aim on hit",false));
        final Modules.Option showFov=module.bool("showFov","Show FOV",true).visibleWhen(()->aim.value().equals("Legit Snap"));
        final Modules.Option renderColor=module.color("renderColor","Color",0xffffffff).visibleWhen(()->aim.value().equals("Legit Snap") && showFov.enabled());
        final Modules.Option weapon=module.bool("attackOnlyWithWeapon","Weapon only",false);
        final Modules.Option crits=module.bool("attackCritsOnly","Critical hits only",true);
        final Modules.Option space=module.bool("onlyWhileSpaceHolding","Only while holding Space",false).visibleWhen(crits::enabled);
        final Modules.Option accuracy=module.bool("increaseCritAccuracy","Improve critical hit accuracy",false).visibleWhen(crits::enabled);
        final Modules.Option walls=module.bool("attackThroughWalls","Attack through walls",false).visibleWhen(()->!aim.value().equals("HolyWorld"));
        final Modules.Option wallBypass=module.choice("bypassThroughWalls","Wall attack bypass","None","None","FunTime","ReallyWorld")
                .visibleWhen(()->walls.enabled() && !aim.value().equals("HolyWorld"));
        final Modules.Option shield=module.bool("autoBreakEnemyShield","Auto-break shields",true).visibleWhen(players::enabled);
        private boolean legit() {return aim.value().equals("Legit");}
        private Modules.Option legit(Modules.Option option) {return option.visibleWhen(this::legit);}
    }
    private static final Options options=new Options();
    private static final AuraRotations rotations=new AuraRotations();
    private static LocalPlayer owner;
    private static LivingEntity target;
    private static Rotation camera,rotation;
    private static Rotation previousVisual;
    private static Rotation inputAim;
    private static boolean returning;
    private static boolean externalAim,slowReturn,flightAim;
    private static int returnTicks;
    private static float bodyYaw,previousBodyYaw;
    private static boolean applied,attack,stopSprint,performingAttack;
    private static int sinceHit=1000;
    private static int minimumAttackTicks=10,totalAttacks,sprintPause;

    public static void init() {
        ElytraTarget.init();
        // Group members are serialized separately, and are presented together like ModeSetting.
        for(var member:List.of(options.players,options.mobs,options.villagers,options.invisibles,options.naked,
                options.container,options.gliding,options.food))member.visibleWhen(()->false);
        ua.mardexx.retard.ui.AuraVisuals.init();
        ClientPlayConnectionEvents.DISCONNECT.register((connection,mc)->{ItemUseRotation.reset();reset();});
    }
    public static LivingEntity target() {return target;}
    public static boolean active() {return options.module.enabled();}
    public static boolean automatedAttack() {return performingAttack;}
    public static String visualMode() {return options.visual.value();}
    public static boolean showFov() {return options.module.enabled() && options.aim.value().equals("Legit Snap") && options.showFov.enabled();}
    public static int renderColor() {return options.renderColor.argb();}
    public static void tick(LocalPlayer player) {
        if(owner!=player){reset();owner=player;}
        sinceHit=Math.min(1000,sinceHit+1);
        if(!player.isAlive() || player.isSpectator()){reset();owner=player;return;}
        var itemRotation=ItemUseRotation.tick(player);
        var external=itemRotation!=null?itemRotation:AimBot.tick(player);
        if(external!=null){
            var mc=Minecraft.getInstance();restore();clearTarget();camera=camera(mc);
            previousVisual=rotation==null?camera:rotation;previousBodyYaw=rotation==null?camera.yaw():bodyYaw;
            rotation=new Rotation(previousVisual.yaw()+Mth.wrapDegrees(external.yaw()-previousVisual.yaw()),external.pitch());
            externalAim=true;slowReturn=itemRotation==null;returning=false;returnTicks=0;
            bodyYaw=previousBodyYaw+Mth.wrapDegrees(rotation.yaw()-previousBodyYaw)*.3f;
            bodyYaw=rotation.yaw()-Mth.clamp(Mth.wrapDegrees(rotation.yaw()-bodyYaw),-75,75);
            owner.setYRot(rotation.yaw());owner.setXRot(rotation.pitch());applied=true;
            if(itemRotation!=null)ItemUseRotation.applied();
            return;
        }
        if(externalAim){externalAim=false;returning=true;returnTicks=0;}
        if(!options.module.enabled()){restore();clearTarget();stepReturn();return;}
        // Reference Kd runs before player movement. Attacks precede this tick's movement packet.
        prepare();
        performAttack();
        ElytraTarget.afterAuraTick(Minecraft.getInstance(),rotation);
    }
    private static void reset() {
        restore();owner=null;target=null;rotation=null;previousVisual=null;inputAim=null;returning=false;returnTicks=0;attack=false;stopSprint=false;sinceHit=1000;
        minimumAttackTicks=10;sprintPause=0;externalAim=false;slowReturn=false;flightAim=false;
        rotations.reset();MardexxHud.setCombatTarget(null);
    }
    private static boolean usable(Minecraft mc) {
        return options.module.enabled() && mc.player!=null && mc.level!=null && mc.gameMode!=null && mc.player.isAlive()
                && !mc.player.isSpectator() && !mc.isPaused();
    }
    private static void prepare() {
        var mc=Minecraft.getInstance();attack=false;
        if(!usable(mc)){reset();return;}
        owner=mc.player;
        AuraWalls.configure(throughWalls()?options.wallBypass.value():"None");
        rotations.configure(mc,options,sinceHit,minimumAttackTicks,rotation);
        var held=owner.getMainHandItem();
        if(options.weapon.enabled() && !held.is(ItemTags.SWORDS) && !held.is(ItemTags.AXES)) {clearTarget();stepReturn();return;}
        if(!valid(mc,target)) {
            target=mc.level.getEntitiesOfClass(LivingEntity.class,owner.getBoundingBox().inflate(detection()+2),entity->valid(mc,entity))
                .stream().min(Comparator.<LivingEntity>comparingInt(entity->owner.getEyePosition().distanceTo(nearest(mc,entity))>options.range.number()?1:0)
                    .thenComparingInt(entity->entity instanceof Player?0:1).thenComparingDouble(entity->priority(mc,entity))).orElse(null);
        }
        MardexxHud.setCombatTarget(target);
        if(target==null){clearTarget();stepReturn();return;}
        returning=false;returnTicks=0;slowReturn=false;
        camera=camera(mc);
        int requiredTicks = ua.mardexx.retard.misc.MiscModules.scaledAttackTicks(minimumAttackTicks);
        boolean jumpResetMode=CombatModules.jumpResetActive();
        float chargeThreshold=jumpResetMode?AuraCooldown.threshold(owner.getMainHandItem().isEmpty(),
            owner.getMainHandItem().is(ItemTags.AXES) || owner.getMainHandItem().is(ItemTags.SHOVELS)):.9f;
        int attackInterval=jumpResetMode?0:requiredTicks;
        boolean ready=AuraCooldown.ready(sinceHit,attackInterval,owner.getAttackStrengthScale(jumpResetMode?1.5f:.5f),chargeThreshold) && !paused(mc);
        boolean crit=requiresCrit(mc) && canCrit(mc);
        // Reference a(): predict the next movement tick and stop at minimumTicks - 1,
        // rather than losing an extra tick after the attack is already available.
        boolean fallingSoon=!owner.onGround() && (owner.fallDistance>0 || (owner.getDeltaMovement().y-.08)*.98<0);
        boolean resetDue=crit && !paused(mc) && fallingSoon
                && sinceHit>=Math.max(0,attackInterval-1) && owner.getAttackStrengthScale(1.5f)>=chargeThreshold
                && AuraCriticalWindow.withinNextTick(owner.getEyePosition(),owner.getDeltaMovement(),
                    target.getBoundingBox(),target.getDeltaMovement(),options.range.number());
        if(resetDue && owner.isSprinting()){owner.setSprinting(false);stopSprint=true;}
        if(stopSprint){owner.setSprinting(false);if(!crit || !fallingSoon)stopSprint=false;}
        // In 1.21.11 the normal movement phase reports sprint. A critical attack must
        // wait until the preceding movement phase has reported the reset; inserting
        // another sprint action immediately before attack creates a contradictory input tick.
        boolean reportedSprint=((ua.mardexx.retard.combat.mixin.AuraPlayerAccess)owner).mardexx$reportedSprinting();
        // Accuracy checks the actual falling state instead of delaying the connection's packet stream.
        boolean criticalReady=!crit || owner.fallDistance>0 && !owner.onGround() && !reportedSprint
                && (!options.accuracy.enabled() || owner.getDeltaMovement().y<0);
        attack=ready && criticalReady && ElytraTarget.withinLeadLimit(mc,target);
        // Publish the attack direction during the preceding movement phase, including
        // while waiting for a real critical. Do not tie preparation to permission to hit.
        boolean prepareAim=sinceHit>=Math.max(0,attackInterval-1) && owner.getAttackStrengthScale(jumpResetMode?2.5f:1.5f)>=chargeThreshold && !paused(mc);
        boolean inReach=owner.getEyePosition().distanceTo(nearest(owner.getEyePosition(),target.getBoundingBox()))<=options.range.number();
        boolean aimForHit=prepareAim && inReach;
        flightAim=ElytraTarget.active(mc);
        var next=flightAim?ElytraTarget.rotate(mc,target,aimForHit,rotation):rotations.rotate(mc,target,
            aimForHit?options.range.number():detection(),aimForHit,options,sinceHit,rotation);
        previousVisual=rotation==null?camera:rotation;
        previousBodyYaw=rotation==null?camera.yaw():bodyYaw;
        rotation=next;
        bodyYaw=previousBodyYaw+Mth.wrapDegrees(next.yaw()-previousBodyYaw)*.3f;
        bodyYaw=next.yaw()-Mth.clamp(Mth.wrapDegrees(next.yaw()-bodyYaw),-75,75);
        owner.setYRot(next.yaw());owner.setXRot(next.pitch());
        if(!flightAim && options.aim.value().equals("Legit"))camera=next;
        applied=true;
    }
    private static void performAttack() {
        var mc=Minecraft.getInstance();
        try {
            if(!applied || !usable(mc) || !attack || !valid(mc,target) || !CombatPacketPhase.canAttack())return;
            // Reach and visibility remain mandatory even when the directional ray is disabled.
            if(owner.getEyePosition().distanceTo(nearest(owner.getEyePosition(),target.getBoundingBox()))>options.range.number())return;
            if(CombatModules.blocksInteraction(target))return;
            // Reach always uses the reported origin. Direction checking obeys Raytrace.
            var reported=(ua.mardexx.retard.combat.mixin.AuraPlayerAccess)owner;
            var serverEye=new Vec3(reported.mardexx$reportedX(),reported.mardexx$reportedY()+owner.getEyeHeight(),reported.mardexx$reportedZ());
            double serverRange=Math.min(options.range.number(),owner.getAttributeValue(Attributes.ENTITY_INTERACTION_RANGE));
            var serverAim=new Rotation(reported.mardexx$reportedYaw(),reported.mardexx$reportedPitch());
            if(serverEye.distanceTo(nearest(serverEye,target.getBoundingBox()))>serverRange)return;
            if(options.raytrace.enabled()) {
                // One authoritative ray; requiring both old and newly computed aim can
                // indefinitely postpone a hit against a moving target.
                if(!AuraRaytrace.hits(serverEye,Vec3.directionFromRotation(serverAim.pitch(),serverAim.yaw()),serverRange,target.getBoundingBox(),
                    throughWalls()?null:entry->AuraWalls.clip(mc,serverEye,entry,net.minecraft.world.level.ClipContext.Block.COLLIDER)))return;
            } else if(!throughWalls()) {
                var point=rotations.point(mc,target,serverRange,options.aim.value(),false);
                if(point==null || blocked(mc,point,target))return;
            }
            ua.mardexx.retard.player.FakeLag.beforeAuraAttack();
            performingAttack=true;
            if(owner.isUsingItem())mc.gameMode.releaseUsingItem(owner);
            AuraWalls.beforeAttack(mc,target);
            mc.gameMode.attack(owner,target);owner.swing(InteractionHand.MAIN_HAND);
            sinceHit=0;
            stopSprint=false;
            if(options.shield.enabled())breakShield(mc,target);
            rotations.onHit(target,options.range.number(),options.aim.value(),totalAttacks);
            minimumAttackTicks=options.aim.value().equals("Spooky") && totalAttacks%4==0?13:10;
            if(options.aim.value().equals("Spooky"))sprintPause=java.util.concurrent.ThreadLocalRandom.current().nextInt(3);
        } finally {attack=false;performingAttack=false;}
    }
    public static void beforePosition() {
        var mc=Minecraft.getInstance();
        if(applied || owner!=mc.player || rotation==null || !(returning || usable(mc) && target!=null))return;
        camera=camera(mc);
        owner.setYRot(rotation.yaw());owner.setXRot(rotation.pitch());
        if(stopSprint)owner.setSprinting(false);
        applied=true;
    }
    public static void afterPosition() {restore();}
    private static void restore() {
        if(applied && owner!=null && camera!=null){
            owner.setYRot(camera.yaw());owner.setXRot(camera.pitch());
            if(flightAim || externalAim || slowReturn || !options.aim.value().equals("Legit")) {owner.yRotO=camera.yaw();owner.xRotO=camera.pitch();}
        }
        applied=false;
    }
    private static void clearTarget() {
        target=null;attack=false;stopSprint=false;rotations.reset();minimumAttackTicks=10;sprintPause=0;
        if(rotation!=null && !returning && (flightAim || externalAim || slowReturn || !options.aim.value().equals("Legit"))){returning=true;returnTicks=0;}
        else if(!returning)rotation=null;
        MardexxHud.setCombatTarget(null);
    }
    private static void stepReturn() {
        if(!returning || owner==null || rotation==null)return;
        var mc=Minecraft.getInstance();camera=camera(mc);
        var delta=camera.delta(rotation);
        previousVisual=rotation;previousBodyYaw=bodyYaw;
        if(returnTicks++>=20 || Math.abs(delta.yaw())<2 && Math.abs(delta.pitch())<2) {
            rotation=null;returning=false;return;
        }
        if(slowReturn) {
            float speed=returnTicks<10?java.util.concurrent.ThreadLocalRandom.current().nextFloat(1,5):java.util.concurrent.ThreadLocalRandom.current().nextFloat(10,35);
            rotation=rotation.add(Mth.clamp(delta.yaw(),-speed,speed),Mth.clamp(delta.pitch(),-speed,speed)).normalized(mc,rotation);
        } else rotation=rotation.add(delta.yaw()*.5f,delta.pitch()*.5f).normalized(mc,rotation);
        bodyYaw=previousBodyYaw+Mth.wrapDegrees(rotation.yaw()-previousBodyYaw)*.3f;
        bodyYaw=rotation.yaw()-Mth.clamp(Mth.wrapDegrees(rotation.yaw()-bodyYaw),-75,75);
        owner.setYRot(rotation.yaw());owner.setXRot(rotation.pitch());applied=true;
    }
    public static void beforeCameraInput(LocalPlayer player) {
        if(player!=owner || !applied || camera==null || !flightAim && !externalAim && !slowReturn && options.aim.value().equals("Legit"))return;
        inputAim=new Rotation(player.getYRot(),player.getXRot());player.setYRot(camera.yaw());player.setXRot(camera.pitch());
    }
    public static void afterCameraInput(LocalPlayer player) {
        if(player==owner && inputAim!=null){player.setYRot(inputAim.yaw());player.setXRot(inputAim.pitch());inputAim=null;}
    }
    public static void renderRotation(LivingEntity entity,net.minecraft.client.renderer.entity.state.LivingEntityRenderState state,float partialTick) {
        if(entity!=owner || !(externalAim || returning || options.module.enabled() && target!=null) || rotation==null || previousVisual==null)return;
        state.bodyRot=Mth.rotLerp(partialTick,previousBodyYaw,bodyYaw);
        state.yRot=Mth.wrapDegrees(Mth.rotLerp(partialTick,previousVisual.yaw(),rotation.yaw())-state.bodyRot);
        state.xRot=Mth.lerp(partialTick,previousVisual.pitch(),rotation.pitch());
    }
    public static void attacked() {sinceHit=0;totalAttacks++;}
    public static boolean sprintBlocked(Entity entity) {
        return entity==owner && options.module.enabled() && target!=null && (stopSprint || sprintPause>0);
    }
    private static double detection() {return ElytraTarget.detection(Minecraft.getInstance(),options.range.number(),options.range.number()+options.detection.number());}
    private static boolean throughWalls() {return options.walls.enabled() && !options.aim.value().equals("HolyWorld");}
    private static boolean valid(Minecraft mc,LivingEntity entity) {
        if(entity==null || entity==mc.player || entity==mc.player.getVehicle() || entity.level()!=mc.level || !entity.isAlive()
                || entity.isRemoved() || entity.isSpectator() || entity instanceof net.minecraft.world.entity.decoration.ArmorStand
                || CombatModules.isBot(entity))return false;
        if(entity instanceof Player player) {
            if(!options.players.enabled() || player.isCreative() || FriendFeatures.isFriend(player.getGameProfile().name()))return false;
            boolean naked=true;
            for(var slot:List.of(EquipmentSlot.HEAD,EquipmentSlot.CHEST,EquipmentSlot.LEGS,EquipmentSlot.FEET))if(!entity.getItemBySlot(slot).isEmpty()){naked=false;break;}
            if(naked && (!options.naked.enabled() || entity.isInvisible() && !options.invisibles.enabled()))return false;
        } else if(entity instanceof Villager) {if(!options.villagers.enabled())return false;}
        else if(entity instanceof Mob && !options.mobs.enabled())return false;
        var point=rotations.point(mc,entity,detection(),options.aim.value(),throughWalls());
        return point!=null && mc.player.getEyePosition().distanceTo(point)<=detection() && (throughWalls() || !blocked(mc,point,entity));
    }
    private static double priority(Minecraft mc,LivingEntity entity) {
        return switch(options.priority.value()) {
            case "Distance" -> mc.player.distanceToSqr(entity);
            case "Health" -> entity.getHealth();
            case "Field of view" -> {var d=rotation(mc.player.getEyePosition(),entity.position()).delta(camera(mc));yield Math.hypot(d.yaw(),d.pitch());}
            case "Armor" -> -armorDefense(entity);
            default -> mc.player.distanceTo(entity)/3f+entity.getHealth()/20f;
        };
    }
    private static double armorDefense(LivingEntity entity) {
        // su sums the armor pieces themselves; temporary entity attribute modifiers do not participate.
        double defense=0;
        for(var slot:List.of(EquipmentSlot.HEAD,EquipmentSlot.CHEST,EquipmentSlot.LEGS,EquipmentSlot.FEET)) {
            var item=entity.getItemBySlot(slot);
            defense+=item.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS,ItemAttributeModifiers.EMPTY).compute(Attributes.ARMOR,0,slot);
        }
        return defense;
    }
    private static boolean paused(Minecraft mc) {
        return options.container.enabled() && mc.screen instanceof AbstractContainerScreen<?>
                || options.gliding.enabled() && mc.player.isFallFlying()
                || options.food.enabled() && mc.player.isUsingItem() && (mc.player.getUseItem().getUseAnimation()==ItemUseAnimation.EAT || mc.player.getUseItem().getUseAnimation()==ItemUseAnimation.DRINK || mc.player.getUseItem().getUseAnimation()==ItemUseAnimation.BOW);
    }
    private static boolean requiresCrit(Minecraft mc) {
        if(options.aim.value().equals("Spooky") && minimumAttackTicks==13
                && !mc.level.noCollision(mc.player.getBoundingBox().move(0,.10000000149011612,0))
                && !mc.level.noCollision(mc.player.getBoundingBox().move(0,-.5,0)))return false;
        return options.crits.enabled() && !(options.space.enabled() && !mc.options.keyJump.isDown() && mc.player.onGround());
    }
    private static boolean canCrit(Minecraft mc) {
        var p=mc.player;
        var fluidPos=BlockPos.containing(p.getX(),p.getEyeY()-.1111111119389534,p.getZ());
        var fluid=mc.level.getFluidState(fluidPos);
        boolean eyeWater=fluid.is(FluidTags.WATER) && fluidPos.getY()+fluid.getHeight(mc.level,fluidPos)>p.getEyeY()-.1111111119389534;
        if(eyeWater || p.isInWater() && p.onGround() || p.isInLava() || p.hasEffect(MobEffects.SLOW_FALLING) && !options.accuracy.enabled()
                || p.hasEffect(MobEffects.LEVITATION) || p.hasEffect(MobEffects.BLINDNESS) || p.isPassenger() || p.isFallFlying()
                || p.onClimbable() || p.getAbilities().flying)return false;
        if(p.onGround() && (!mc.level.noCollision(p,p.getBoundingBox().inflate(0,.09,0).move(0,.1,0)) || p.getPose()==Pose.SWIMMING))return false;
        // Vanilla exposes the web multiplier as a protected entity field.
        return ((ua.mardexx.retard.combat.mixin.EntityCombatAccess)p).mardexx$stuckSpeed().equals(Vec3.ZERO);
    }
    public static void correctInput(LocalPlayer player) {
        var mc=Minecraft.getInstance();
        if(player!=owner || !applied || !(externalAim || returning || usable(mc) && target!=null) || rotation==null || camera==null)return;
        if(sprintPause>0) {
            sprintPause--;player.setSprinting(false);
            var input=player.input.keyPresses;
            player.input.keyPresses=new net.minecraft.world.entity.player.Input(input.forward(),input.backward(),input.left(),input.right(),input.jump(),input.shift(),false);
        }
        var position=target==null?player.position():target.hurtTime>0?new Vec3(target.xo,target.yo,target.zo):target.position();
        float followYaw=rotation(player.getEyePosition(),position).yaw()
                +java.util.concurrent.ThreadLocalRandom.current().nextFloat(-10,10);
        var corrected=AuraMovement.correct(player.input.keyPresses,camera.yaw(),rotation.yaw(),followYaw,
                externalAim || slowReturn || returning && options.correction.value().equals("Follow")?"Free":options.correction.value(),!flightAim && !externalAim && !slowReturn && options.aim.value().equals("Legit"),player.isFallFlying());
        // The vector used by physics and the input sent by 1.21's player-input packet must be identical.
        player.input.keyPresses=corrected;
        ((ua.mardexx.retard.combat.mixin.AuraInputAccess)player.input).mardexx$moveVector(AuraMovement.vector(corrected));
    }
    private static void breakShield(Minecraft mc,LivingEntity entity) {
        if(!(entity instanceof Player player) || !player.isBlocking() || !player.getUseItem().is(Items.SHIELD))return;
        var inventory=mc.player.getInventory();int axe=-1;
        for(int i=0;i<36;i++)if(inventory.getItem(i).is(ItemTags.AXES)){axe=i;break;}
        if(axe<0 || mc.player.containerMenu!=mc.player.inventoryMenu)return;
        int previous=inventory.getSelectedSlot();boolean swapped=axe>=9;
        if(swapped)mc.gameMode.handleInventoryMouseClick(mc.player.inventoryMenu.containerId,axe,previous,ClickType.SWAP,mc.player);
        else inventory.setSelectedSlot(axe);
        try {
            ((SlotSync)mc.gameMode).mardexx$syncHand();mc.gameMode.attack(mc.player,entity);mc.player.swing(InteractionHand.MAIN_HAND);
        } finally {
            if(swapped)mc.gameMode.handleInventoryMouseClick(mc.player.inventoryMenu.containerId,axe,previous,ClickType.SWAP,mc.player);
            else inventory.setSelectedSlot(previous);
            ((SlotSync)mc.gameMode).mardexx$syncHand();
        }
    }
    private AttackAura() {}
}
