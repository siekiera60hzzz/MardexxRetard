package ua.mardexx.retard.combat;

import java.util.*;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.*;
import org.lwjgl.glfw.GLFW;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.friends.FriendFeatures;
import ua.mardexx.retard.player.mixin.SlotSync;

/** Source AutoExplosion, TriggerBot, and WebTrap modules. */
public final class CombatAutomation {
    // --- AutoExplosion ---
    private static final Modules.Entry AUTO_EXPLOSION = Modules.implement("AutoExplosion");
    private static final Modules.Option AE_KEEP_HAND = AUTO_EXPLOSION.bool(
        "keepCrystalInHand", "Keep crystal in hand", true);

    // --- TriggerBot ---
    private static final Modules.Entry TRIGGER_BOT = Modules.implement("TriggerBot");
    private static final Modules.Option TB_PLAYERS = TRIGGER_BOT.bool("targets.players", "Players", true);
    private static final Modules.Option TB_MOBS = TRIGGER_BOT.bool("targets.mobs", "Mobs", false);
    private static final Modules.Option TB_VILLAGERS = TRIGGER_BOT.bool("targets.villagers", "Villagers", false);
    private static final Modules.Option TB_INVISIBLES = TRIGGER_BOT.bool("targets.invisibles", "Invisible", true);
    private static final Modules.Option TB_NAKED = TRIGGER_BOT.bool("targets.naked", "Unarmored", true);
    private static final Modules.Option TB_ONLY_WEAPON = TRIGGER_BOT.bool("attackOnlyWithWeapon", "Weapon only", false);
    private static final Modules.Option TB_RESET_SPRINT = TRIGGER_BOT.bool("resetSprint", "Reset sprint", true);
    private static final Modules.Option TB_SPRINT = TRIGGER_BOT.choice(
        "sprint", "Sprint", "Legit", "Legit", "Fast", "Funtime")
        .visibleWhen(TB_RESET_SPRINT::enabled);
    private static final Modules.Option TB_CRITS_ONLY = TRIGGER_BOT.bool("attackCritsOnly", "Critical hits only", true);
    private static final Modules.Option TB_ONLY_SPACE = TRIGGER_BOT.bool(
        "onlyWhileSpaceHolding", "Only while holding Space", false)
        .visibleWhen(TB_CRITS_ONLY::enabled);
    private static final Modules.Option TB_DONT_WHILE_USING = TRIGGER_BOT.bool(
        "dontAttackWhileUsing", "Skip while using items", false);
    private static final Modules.Option TB_AUTO_SHIELD = TRIGGER_BOT.bool(
        "autoBreakEnemyShield", "Auto-break enemy shields", true);

    // --- WebTrap ---
    private static final Modules.Entry WEB_TRAP = Modules.implement("WebTrap");
    private static final Modules.Option WT_MODE = WEB_TRAP.choice("mode", "Mode", "Multi", "Single", "Multi");
    private static final Modules.Option WT_PLACE_KEY = WEB_TRAP.key("placeKey", "Place key", -1);

    private static BlockPos pendingObsidianPos;
    private static int pendingObsidianTicks;
    private static Vec3 expectedCrystalCenter;
    private static int expectedCrystalTicks;
    private static EndCrystal pendingCrystal;
    private static int crystalCooldownTicks;

    private static final ArrayDeque<BlockPos> WEB_QUEUE = new ArrayDeque<>();
    private static int webSwapBackSlot = -1;
    private static boolean initialized;

    static {
        TRIGGER_BOT.group("targets", "Attack targets",
            List.of(TB_PLAYERS, TB_MOBS, TB_VILLAGERS, TB_INVISIBLES, TB_NAKED));
    }

    private CombatAutomation() {}

    public static void init() {
        if (initialized) {
            return;
        }
        initialized = true;
        ClientPlayConnectionEvents.DISCONNECT.register((handler, mc) -> resetAll());
    }

    public static void onPlayerTick(LocalPlayer player) {
        Minecraft mc = Minecraft.getInstance();
        if (player != mc.player) {
            return;
        }
        onTick(mc);
    }

    private static void resetAll() {
        pendingObsidianPos = null;
        pendingObsidianTicks = 0;
        expectedCrystalCenter = null;
        expectedCrystalTicks = 0;
        pendingCrystal = null;
        crystalCooldownTicks = 0;
        WEB_QUEUE.clear();
        webSwapBackSlot = -1;
    }

    private static void onTick(Minecraft mc) {
        if (mc.player == null || mc.level == null) {
            resetAll();
            return;
        }
        if (crystalCooldownTicks > 0) {
            crystalCooldownTicks--;
        }
        if (AUTO_EXPLOSION.enabled()) {
            tickAutoExplosion(mc);
        } else {
            pendingObsidianPos = null;
            expectedCrystalCenter = null;
            pendingCrystal = null;
        }
        if (TRIGGER_BOT.enabled()) {
            tickTriggerBot(mc);
        }
        if (WEB_TRAP.enabled()) {
            tickWebTrap(mc);
        } else {
            WEB_QUEUE.clear();
        }
    }

    public static boolean onInput(Minecraft mc, int code, int action) {
        if (!WEB_TRAP.enabled() || mc == null || mc.player == null || mc.level == null || mc.screen != null) {
            return false;
        }
        if (action == GLFW.GLFW_PRESS && code >= 0 && code == (int) WT_PLACE_KEY.number()) {
            queueWebTrapTargets(mc);
            return true;
        }
        return false;
    }

    // --- AutoExplosion ---

    public static void beforeUseItemOn(LocalPlayer player, InteractionHand hand, BlockHitResult hit) {
        Minecraft mc = Minecraft.getInstance();
        if (!AUTO_EXPLOSION.enabled() || player == null || player != mc.player || mc.level == null || hit == null) {
            return;
        }
        ItemStack stack = player.getItemInHand(hand);
        if (stack.is(Items.OBSIDIAN)) {
            BlockPos pos = hit.getBlockPos();
            BlockState clicked = mc.level.getBlockState(pos);
            BlockPos targetPos = clicked.canBeReplaced() ? pos : pos.relative(hit.getDirection());
            if (!mc.level.getBlockState(targetPos).isAir() && !mc.level.getBlockState(targetPos).canBeReplaced()) {
                return;
            }
            if (findItemSlot(mc.player, Items.END_CRYSTAL, true) >= 0 || mc.player.getOffhandItem().is(Items.END_CRYSTAL)) {
                pendingObsidianPos = targetPos;
                pendingObsidianTicks = 10;
            }
        } else if (stack.is(Items.END_CRYSTAL)) {
            BlockState state = mc.level.getBlockState(hit.getBlockPos());
            if (state.is(Blocks.OBSIDIAN) || state.is(Blocks.BEDROCK)) {
                expectedCrystalCenter = hit.getBlockPos().getCenter().add(0.0, 1.0, 0.0);
                expectedCrystalTicks = 12;
            }
        }
    }

    public static void onEntityAdded(ClientboundAddEntityPacket packet) {
        if (!AUTO_EXPLOSION.enabled() || packet.getType() != EntityType.END_CRYSTAL || expectedCrystalCenter == null) {
            return;
        }
        Minecraft mc = Minecraft.getInstance();
        mc.execute(() -> {
            if (mc.level == null || expectedCrystalCenter == null) {
                return;
            }
            Entity entity = mc.level.getEntity(packet.getId());
            if (entity instanceof EndCrystal crystal
                && crystal.position().distanceTo(expectedCrystalCenter) <= 3.0) {
                pendingCrystal = crystal;
                expectedCrystalCenter = null;
            }
        });
    }

    private static void tickAutoExplosion(Minecraft mc) {
        if (pendingObsidianPos != null) {
            if (--pendingObsidianTicks <= 0) {
                pendingObsidianPos = null;
            } else {
                BlockState state = mc.level.getBlockState(pendingObsidianPos);
                if (state.is(Blocks.OBSIDIAN) || state.is(Blocks.BEDROCK)) {
                    placeCrystalOn(mc, pendingObsidianPos);
                    pendingObsidianPos = null;
                }
            }
        }

        if (expectedCrystalCenter != null) {
            if (--expectedCrystalTicks <= 0) {
                expectedCrystalCenter = null;
            } else if (pendingCrystal == null) {
                AABB area = AABB.ofSize(expectedCrystalCenter, 3.0, 3.0, 3.0);
                List<EndCrystal> found = mc.level.getEntitiesOfClass(EndCrystal.class, area);
                if (!found.isEmpty()) {
                    pendingCrystal = found.getFirst();
                    expectedCrystalCenter = null;
                }
            }
        }

        if (pendingCrystal == null) {
            return;
        }
        if (!pendingCrystal.isAlive() || pendingCrystal.isRemoved() || mc.gameMode == null || mc.getConnection() == null) {
            pendingCrystal = null;
            return;
        }
        if (isSelfDangerFromCrystal(mc.player, pendingCrystal)) {
            pendingCrystal = null;
            return;
        }
        Vec3 targetCenter = pendingCrystal.getBoundingBox().getCenter();
        double reach = mc.player.entityInteractionRange();
        if (mc.player.getEyePosition().distanceTo(targetCenter) > Math.max(3.0, reach)) {
            pendingCrystal = null;
            return;
        }
        if (crystalCooldownTicks > 0) {
            return;
        }
        float[] rot = aimAngles(mc.player.getEyePosition(), targetCenter);
        float prevYaw = mc.player.getYRot();
        float prevPitch = mc.player.getXRot();
        mc.getConnection().send(new ServerboundMovePlayerPacket.Rot(
            rot[0], rot[1], mc.player.onGround(), mc.player.horizontalCollision));
        mc.gameMode.attack(mc.player, pendingCrystal);
        mc.player.swing(InteractionHand.MAIN_HAND);
        mc.getConnection().send(new ServerboundMovePlayerPacket.Rot(
            prevYaw, prevPitch, mc.player.onGround(), mc.player.horizontalCollision));
        crystalCooldownTicks = 2;
        pendingCrystal = null;
    }

    private static void placeCrystalOn(Minecraft mc, BlockPos basePos) {
        if (mc.player == null || mc.gameMode == null || mc.getConnection() == null) {
            return;
        }
        boolean offhand = mc.player.getOffhandItem().is(Items.END_CRYSTAL);
        int hotbarSlot = offhand ? -1 : findItemSlot(mc.player, Items.END_CRYSTAL, true);
        if (!offhand && hotbarSlot < 0) {
            return;
        }
        var inv = mc.player.getInventory();
        int prevSlot = inv.getSelectedSlot();
        InteractionHand hand = offhand ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
        if (!offhand && hotbarSlot != prevSlot) {
            inv.setSelectedSlot(hotbarSlot);
            ((SlotSync) mc.gameMode).mardexx$syncHand();
        }
        Vec3 topCenter = new Vec3(basePos.getX() + 0.5, basePos.getY() + 1.0, basePos.getZ() + 0.5);
        BlockHitResult hit = new BlockHitResult(topCenter, Direction.UP, basePos, false);
        var res = mc.gameMode.useItemOn(mc.player, hand, hit);
        if (res.consumesAction()) {
            mc.player.swing(hand);
            expectedCrystalCenter = topCenter;
            expectedCrystalTicks = 12;
        }
        if (!offhand && !AE_KEEP_HAND.enabled() && hotbarSlot != prevSlot) {
            inv.setSelectedSlot(prevSlot);
            ((SlotSync) mc.gameMode).mardexx$syncHand();
        }
    }

    private static boolean isSelfDangerFromCrystal(LocalPlayer player, EndCrystal crystal) {
        boolean holdingTotem = player.getMainHandItem().is(Items.TOTEM_OF_UNDYING)
            || player.getOffhandItem().is(Items.TOTEM_OF_UNDYING);
        if (holdingTotem) {
            return false;
        }
        double dist = player.position().distanceTo(crystal.position());
        if (dist > 6.0) {
            return false;
        }
        float effectiveHp = player.getHealth() + player.getAbsorptionAmount();
        double rawEstimate = Math.max(0.0, (1.0 - dist / 12.0)) * 34.0;
        var res = player.getEffect(MobEffects.RESISTANCE);
        if (res != null) {
            rawEstimate -= (res.getAmplifier() + 1) * 4.0;
        }
        return rawEstimate >= effectiveHp;
    }

    // --- TriggerBot ---

    private static void tickTriggerBot(Minecraft mc) {
        if (AttackAura.active() || mc.player == null || mc.level == null || mc.gameMode == null || mc.screen != null) {
            return;
        }
        if (TB_DONT_WHILE_USING.enabled() && mc.player.isUsingItem()) {
            return;
        }
        if (TB_ONLY_WEAPON.enabled()) {
            ItemStack held = mc.player.getMainHandItem();
            if (!held.is(ItemTags.SWORDS) && !held.is(ItemTags.AXES)) {
                return;
            }
        }
        if (mc.player.getAttackStrengthScale(0.5f) <= 0.9f) {
            return;
        }
        if (!canTriggerCritNow(mc)) {
            return;
        }

        Entity target = raycastEntity(mc, mc.player.entityInteractionRange());
        if (!(target instanceof LivingEntity living) || !isValidTriggerTarget(mc, living)) {
            return;
        }

        boolean sprinting = mc.player.isSprinting();
        boolean resetSprint = TB_RESET_SPRINT.enabled() && sprinting && shouldWaitForCrit(mc);
        if (resetSprint) {
            switch (TB_SPRINT.value()) {
                case "Legit" -> CombatModules.requestForwardSuppress(1);
                case "Fast" -> {
                    mc.player.setSprinting(false);
                    if (mc.getConnection() != null) {
                        mc.getConnection().send(new ServerboundPlayerCommandPacket(
                            mc.player, ServerboundPlayerCommandPacket.Action.STOP_SPRINTING));
                    }
                }
                case "Funtime" -> {
                    mc.player.setSprinting(false);
                    CombatModules.requestForwardSuppress(1);
                }
                default -> {}
            }
        }

        if (mc.player.isBlocking()) {
            mc.gameMode.releaseUsingItem(mc.player);
        }

        mc.gameMode.attack(mc.player, living);
        mc.player.swing(InteractionHand.MAIN_HAND);

        if (TB_AUTO_SHIELD.enabled() && living.isBlocking()
            && !mc.player.getMainHandItem().is(ItemTags.AXES)) {
            tryBreakEnemyShield(mc, living);
        }
    }

    private static void tryBreakEnemyShield(Minecraft mc, LivingEntity target) {
        int axeSlot = -1;
        for (int i = 0; i < 9; i++) {
            if (mc.player.getInventory().getItem(i).is(ItemTags.AXES)) {
                axeSlot = i;
                break;
            }
        }
        if (axeSlot < 0 || mc.gameMode == null) {
            return;
        }
        var inv = mc.player.getInventory();
        int prev = inv.getSelectedSlot();
        inv.setSelectedSlot(axeSlot);
        ((SlotSync) mc.gameMode).mardexx$syncHand();
        mc.gameMode.attack(mc.player, target);
        mc.player.swing(InteractionHand.MAIN_HAND);
        inv.setSelectedSlot(prev);
        ((SlotSync) mc.gameMode).mardexx$syncHand();
    }

    private static boolean shouldWaitForCrit(Minecraft mc) {
        if (!TB_CRITS_ONLY.enabled()) {
            return false;
        }
        return !TB_ONLY_SPACE.enabled() || mc.options.keyJump.isDown();
    }

    private static boolean canTriggerCritNow(Minecraft mc) {
        if (!shouldWaitForCrit(mc)) {
            return true;
        }
        LocalPlayer p = mc.player;
        if (CombatModules.canPacketCrit(p)) {
            return true;
        }
        boolean fallCrit = p.fallDistance > 0.0f && !p.onGround() && !p.onClimbable()
            && !p.isInWater() && !p.isInLava() && !p.isPassenger();
        boolean inMedium = p.isEyeInFluid(FluidTags.WATER) || p.isInLava() || p.onClimbable()
            || p.getAbilities().flying;
        return fallCrit || inMedium;
    }

    private static Entity raycastEntity(Minecraft mc, double reach) {
        Entity camera = mc.getCameraEntity();
        if (camera == null || mc.level == null) {
            return null;
        }
        Vec3 start = camera.getEyePosition(1.0f);
        Vec3 view = camera.getViewVector(1.0f);
        HitResult blockHit = camera.pick(reach, 1.0f, false);
        double maxDistSqr = blockHit.getType() != HitResult.Type.MISS
            ? blockHit.getLocation().distanceToSqr(start)
            : reach * reach;
        Vec3 end = start.add(view.scale(reach));
        AABB box = camera.getBoundingBox().expandTowards(view.scale(reach)).inflate(1.0);
        EntityHitResult entityHit = ProjectileUtil.getEntityHitResult(
            camera, start, end, box, e -> !e.isSpectator() && e.isPickable(), maxDistSqr);
        return entityHit != null ? entityHit.getEntity() : null;
    }

    private static boolean isValidTriggerTarget(Minecraft mc, LivingEntity entity) {
        if (entity == mc.player || entity == mc.player.getVehicle() || !entity.isAlive() || entity.isRemoved()) {
            return false;
        }
        if (entity instanceof net.minecraft.world.entity.decoration.ArmorStand || CombatModules.isBot(entity)) {
            return false;
        }
        if (FriendFeatures.blocks(entity)) {
            return false;
        }
        if (entity instanceof Player player) {
            if (!TB_PLAYERS.enabled() || player.isCreative()) {
                return false;
            }
            if (!TB_INVISIBLES.enabled() && player.isInvisible()) {
                return false;
            }
            if (!TB_NAKED.enabled() && isNaked(player)) {
                return false;
            }
            return true;
        }
        if (entity instanceof Villager) {
            return TB_VILLAGERS.enabled();
        }
        if (entity instanceof Mob) {
            return TB_MOBS.enabled();
        }
        return false;
    }

    private static boolean isNaked(LivingEntity entity) {
        for (EquipmentSlot slot : List.of(EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET)) {
            if (!entity.getItemBySlot(slot).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    // --- WebTrap ---

    private static void queueWebTrapTargets(Minecraft mc) {
        LivingEntity target = AttackAura.target();
        if (!(target instanceof Player) || (target instanceof Player tp && FriendFeatures.isFriend(tp.getGameProfile().name()))) {
            target = mc.level.players().stream()
                .filter(p -> p != mc.player && p.isAlive() && !p.isSpectator()
                    && !FriendFeatures.isFriend(p.getGameProfile().name()) && !CombatModules.isBot(p)
                    && p.distanceTo(mc.player) <= mc.player.entityInteractionRange() + 1.5)
                .min(Comparator.comparingDouble(p -> p.distanceToSqr(mc.player)))
                .orElse(null);
        }
        if (target == null) {
            WEB_QUEUE.clear();
            return;
        }
        Vec3 vel = target.getDeltaMovement().scale(6.0);
        Vec3 predicted = target.position().add(vel.x, 0.0, vel.z);
        BlockPos base = BlockPos.containing(predicted);
        List<BlockPos> candidates = new ArrayList<>();
        candidates.add(base);
        if (WT_MODE.value().equals("Multi")) {
            candidates.add(base.above());
            candidates.add(base.east());
            candidates.add(base.west());
            candidates.add(base.south());
            candidates.add(base.north());
        }
        for (BlockPos pos : candidates) {
            if (!WEB_QUEUE.contains(pos)) {
                WEB_QUEUE.offer(pos);
            }
        }
    }

    private static void tickWebTrap(Minecraft mc) {
        if (WEB_QUEUE.isEmpty() || mc.player == null || mc.gameMode == null || mc.getConnection() == null) {
            return;
        }
        BlockPos pos = WEB_QUEUE.poll();
        if (pos == null) {
            return;
        }
        BlockState existing = mc.level.getBlockState(pos);
        if (!existing.isAir() && !existing.canBeReplaced()) {
            return;
        }
        BlockHitResult support = findSupportFace(mc, pos);
        if (support == null) {
            return;
        }
        boolean offhand = mc.player.getOffhandItem().is(Items.COBWEB);
        int slot = offhand ? -1 : findItemSlot(mc.player, Items.COBWEB, false);
        if (!offhand && slot < 0) {
            WEB_QUEUE.clear();
            return;
        }
        var inv = mc.player.getInventory();
        int prevHotbar = inv.getSelectedSlot();
        InteractionHand hand = offhand ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
        if (!offhand) {
            if (slot >= 9) {
                mc.gameMode.handleInventoryMouseClick(mc.player.inventoryMenu.containerId, slot, prevHotbar, ClickType.SWAP, mc.player);
                webSwapBackSlot = slot;
            } else if (slot != prevHotbar) {
                inv.setSelectedSlot(slot);
                ((SlotSync) mc.gameMode).mardexx$syncHand();
            }
        }

        float[] rot = aimAngles(mc.player.getEyePosition(), support.getLocation());
        float prevYaw = mc.player.getYRot();
        float prevPitch = mc.player.getXRot();
        mc.getConnection().send(new ServerboundMovePlayerPacket.Rot(
            rot[0], rot[1], mc.player.onGround(), mc.player.horizontalCollision));
        if (mc.gameMode.useItemOn(mc.player, hand, support).consumesAction()) {
            mc.player.swing(hand);
        }
        mc.getConnection().send(new ServerboundMovePlayerPacket.Rot(
            prevYaw, prevPitch, mc.player.onGround(), mc.player.horizontalCollision));

        if (!offhand) {
            if (webSwapBackSlot >= 0) {
                mc.gameMode.handleInventoryMouseClick(mc.player.inventoryMenu.containerId, webSwapBackSlot, prevHotbar, ClickType.SWAP, mc.player);
                webSwapBackSlot = -1;
            } else if (slot != prevHotbar) {
                inv.setSelectedSlot(prevHotbar);
                ((SlotSync) mc.gameMode).mardexx$syncHand();
            }
        }
    }

    private static BlockHitResult findSupportFace(Minecraft mc, BlockPos targetPos) {
        double maxReach = mc.player.blockInteractionRange();
        Vec3 eye = mc.player.getEyePosition();
        for (Direction dir : Direction.values()) {
            BlockPos neighbor = targetPos.relative(dir);
            BlockState ns = mc.level.getBlockState(neighbor);
            if (ns.isAir() || ns.canBeReplaced()) {
                continue;
            }
            Direction face = dir.getOpposite();
            Vec3 hitPos = Vec3.atCenterOf(neighbor).add(face.getStepX() * 0.5, face.getStepY() * 0.5, face.getStepZ() * 0.5);
            if (eye.distanceTo(hitPos) <= maxReach) {
                BlockHitResult ray = mc.level.clip(new ClipContext(
                    eye, hitPos, ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, mc.player));
                if (ray.getType() == HitResult.Type.BLOCK && ray.getBlockPos().equals(neighbor)) {
                    return new BlockHitResult(hitPos, face, neighbor, false);
                }
                return new BlockHitResult(hitPos, face, neighbor, false);
            }
        }
        return null;
    }

    private static int findItemSlot(LocalPlayer player, Item item, boolean hotbarOnly) {
        int limit = hotbarOnly ? 9 : 36;
        for (int i = 0; i < limit; i++) {
            if (player.getInventory().getItem(i).is(item)) {
                return i;
            }
        }
        return -1;
    }

    private static float[] aimAngles(Vec3 from, Vec3 to) {
        double dx = to.x - from.x;
        double dy = to.y - from.y;
        double dz = to.z - from.z;
        float yaw = (float) (Math.atan2(dz, dx) * (180.0 / Math.PI) - 90.0);
        float pitch = (float) (-Math.atan2(dy, Math.hypot(dx, dz)) * (180.0 / Math.PI));
        return new float[]{Mth.wrapDegrees(yaw), Mth.clamp(pitch, -90.0f, 90.0f)};
    }
}
