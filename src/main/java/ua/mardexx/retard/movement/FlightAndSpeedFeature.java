package ua.mardexx.retard.movement;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import ua.mardexx.retard.Modules;

import java.util.List;

/**
 * Flight, Speed, Strafe, and WallClimb ported 1:1 from Mardexx 1.16.5.
 */
public final class FlightAndSpeedFeature {
    // Flight
    private static final Modules.Entry FLIGHT = Modules.implement("Flight");
    private static final Modules.Option FLIGHT_TYPE = FLIGHT.choice("type", "Type", "Normal",
        "Normal", "Glide", "Grim glide", "Jump", "HolyWorld blocks",
        "Shulker", "ReallyWorld Dragon", "ReallyWorld elytra", "Movement", "Polar");
    private static final Modules.Option FLIGHT_SPEED = FLIGHT.number("speed", "Speed", 3.0, 0.1, 12.0, 0.1)
        .visibleWhen(() -> {
            String t = FLIGHT_TYPE.value();
            return t.equals("Normal") || t.equals("Glide") || t.equals("Movement");
        });
    private static int shulkerCooldown;
    private static boolean dragonJump;
    private static int glideBoostTicks;

    // Speed
    private static final Modules.Entry SPEED = Modules.implement("Speed");
    private static final Modules.Option SPEED_MODE = SPEED.choice("mode", "Mode", "Collision", "Collision", "Grim", "HVHv1", "HVHv2");
    private static final Modules.Option SPEED_PAUSE_LIQUIDS = SPEED.bool("pauseInLiquids", "Pause in liquids", false).visibleWhen(FlightAndSpeedFeature::hvhMode);
    private static final Modules.Option SPEED_PAUSE_SNEAK = SPEED.bool("pauseWhileSneaking", "Pause while sneaking", false).visibleWhen(FlightAndSpeedFeature::hvhMode);
    private static final HvhSpeed hvhSpeed=new HvhSpeed();
    private static LocalPlayer hvhOwner;
    private static String hvhMode="";
    private static int grimSpeedTicks;
    private static int grimGroundTicks;

    // Strafe
    private static final Modules.Entry STRAFE = Modules.implement("Strafe");
    private static final Modules.Option STRAFE_BOOST = STRAFE.bool("damageBoost", "Damage boost", false);
    private static final Modules.Option STRAFE_SPEED = STRAFE.number("damageSpeed", "Damage speed", 0.4, 0.3, 1.0, 0.1)
        .visibleWhen(STRAFE_BOOST::enabled);
    private static long lastDamageBoostMs;
    private static double lastStrafeSpeed;
    private static float prevFriction = 0.91f;

    // WallClimb
    private static final Modules.Entry WALL_CLIMB = Modules.implement("WallClimb");
    private static final Modules.Option WC_TYPE = WALL_CLIMB.choice("type", "Type", "FunTime custom blocks",
        "FunTime custom blocks", "FunTime jumps", "Place block underneath", "Water bucket");
    private static Item customClimbItem;
    private static int wcCooldown;

    private FlightAndSpeedFeature() {
    }

    public static void init() {
    }

    public static void onEndTick(Minecraft mc) {
        var player = mc.player;
        if (player == null || mc.level == null) {
            resetHvhSpeed();
            return;
        }
        if (FLIGHT.enabled()) {
            tickFlight(mc, player);
        } else {
            shulkerCooldown = 0;
        }
        if (SPEED.enabled()) {
            tickSpeed(mc, player);
        } else {
            grimSpeedTicks = 0;
            grimGroundTicks = 0;
            resetHvhSpeed();
        }
        if (WALL_CLIMB.enabled()) {
            tickWallClimb(mc, player);
        } else {
            wcCooldown = 0;
        }
    }

    public static void onAfterInput(LocalPlayer player) {
        var mc = Minecraft.getInstance();
        if (player != mc.player || mc.level == null) {
            return;
        }
        if (FLIGHT.enabled()) {
            applyFlightMotion(mc, player);
        }
        if (STRAFE.enabled() && canStrafe(player)) {
            applyStrafe(player);
        } else {
            lastStrafeSpeed = 0.0;
        }
        if(canUseHvh(player)) {
            var input=player.input.keyPresses;
            if(input.forward() && !input.shift() && !player.isUsingItem() && player.input.hasForwardImpulse())
                player.input.keyPresses=new net.minecraft.world.entity.player.Input(input.forward(),input.backward(),input.left(),input.right(),input.jump(),input.shift(),true);
        }
    }

    private static boolean hvhMode() {return SPEED_MODE.value().equals("HVHv1") || SPEED_MODE.value().equals("HVHv2");}
    private static boolean canUseHvh(LocalPlayer player) {
        return SPEED.enabled() && hvhMode() && player==Minecraft.getInstance().player && player.isAlive()
                && !player.getAbilities().flying && !player.isFallFlying() && player.getFoodData().getFoodLevel()>6
                && (!SPEED_PAUSE_LIQUIDS.enabled() || !player.isInWater() && !player.isInLava())
                && (!SPEED_PAUSE_SNEAK.enabled() || !player.isShiftKeyDown());
    }
    public static void resetHvhSpeed() {hvhSpeed.reset();hvhOwner=null;hvhMode="";}
    public static Vec3 modifyMovement(LocalPlayer player,Vec3 movement) {
        if(!canUseHvh(player)){resetHvhSpeed();return movement;}
        if(hvhOwner!=player || !hvhMode.equals(SPEED_MODE.value())) {
            hvhSpeed.reset();hvhOwner=player;hvhMode=SPEED_MODE.value();
        }
        return hvhSpeed.move(player,movement,SPEED_MODE.value().equals("HVHv2"));
    }

    // --- Flight ---
    private static void tickFlight(Minecraft mc, LocalPlayer player) {
        String mode = FLIGHT_TYPE.value();
        dragonJump = mc.options.keyJump.isDown();
        if (mode.equals("Jump") && dragonJump) {
            player.jumpFromGround();
        } else if (mode.equals("Shulker")) {
            if (shulkerCooldown > 0) {
                shulkerCooldown--;
                return;
            }
            BlockPos base = player.blockPosition();
            for (int dy = 0; dy < 2; dy++) {
                BlockPos layer = base.below(dy);
                for (Direction dir : new Direction[]{Direction.DOWN, Direction.NORTH, Direction.WEST, Direction.SOUTH, Direction.EAST}) {
                    BlockPos p = layer.relative(dir);
                    if (mc.level.getBlockState(p).getBlock() instanceof ShulkerBoxBlock) {
                        shulkerCooldown = 8;
                        return;
                    }
                }
            }
        }
    }

    private static void applyFlightMotion(Minecraft mc, LocalPlayer player) {
        String mode = FLIGHT_TYPE.value();
        float speed = (float) FLIGHT_SPEED.number();
        Vec3 cur = player.getDeltaMovement();
        switch (mode) {
            case "Normal", "Movement" -> {
                double[] xz = horizontalSpeed(player, speed);
                double y = mc.options.keyJump.isDown() ? speed * 0.5 : (mc.options.keyShift.isDown() ? -speed * 0.5 : 0.0);
                player.setDeltaMovement(xz[0], y, xz[1]);
            }
            case "Glide" -> {
                double[] xz = horizontalSpeed(player, speed);
                double y = -0.003;
                if (player.horizontalCollision) {
                    y += 0.42;
                }
                player.setDeltaMovement(xz[0], y, xz[1]);
            }
            case "ReallyWorld elytra" -> {
                if (!player.isFallFlying()) {
                    return;
                }
                float yaw = player.getYRot() * Mth.DEG_TO_RAD;
                double forwardSpd = 0.087;
                double hSpeed = Math.hypot(cur.x, cur.z) * 20.0;
                if (hSpeed >= 40.0) {
                    forwardSpd = 0.0;
                }
                double dx = -Math.sin(yaw) * forwardSpd;
                double dz = Math.cos(yaw) * forwardSpd;
                player.setPos(player.getX() + dx, player.getY(), player.getZ() + dz);
                double boost = 1.15;
                player.setDeltaMovement(dx * boost, cur.y + 0.016, dz * boost);
            }
            case "Grim glide", "Polar" -> {
                if (player.isFallFlying()) {
                    double sy = mc.options.keyJump.isDown() ? 0.35 : (mc.options.keyShift.isDown() ? -0.35 : 0.0);
                    double[] xz = horizontalSpeed(player, 0.52f);
                    player.setDeltaMovement(xz[0], sy, xz[1]);
                }
            }
            case "Shulker" -> {
                if (shulkerCooldown > 3) {
                    double[] xz = horizontalSpeed(player, 0.8f);
                    player.setDeltaMovement(xz[0], 0.8, xz[1]);
                }
            }
            case "ReallyWorld Dragon" -> {
                if (mc.options.keyJump.isDown()) {
                    player.setDeltaMovement(cur.x, Math.min(0.7, 0.25 + (++glideBoostTicks) * 0.02), cur.z);
                } else {
                    glideBoostTicks = 0;
                }
            }
            case "HolyWorld blocks" -> {
                if (player.fallDistance > 0.4f && placeBlockUnder(mc, player)) {
                    player.setDeltaMovement(cur.x, 0.42, cur.z);
                    player.fallDistance = 0.0f;
                }
            }
            default -> {
            }
        }
    }

    public static boolean suppressInput(LocalPlayer player) {
        return FLIGHT.enabled() && FLIGHT_TYPE.value().equals("ReallyWorld Dragon");
    }

    public static boolean shouldForceJump() {
        return WALL_CLIMB.enabled() && WC_TYPE.value().equals("FunTime jumps")
            && Minecraft.getInstance().options.keyJump.isDown()
            && Minecraft.getInstance().player != null && Minecraft.getInstance().player.horizontalCollision;
    }

    // --- Speed ---
    private static void tickSpeed(Minecraft mc, LocalPlayer player) {
        if (SPEED_MODE.value().equals("Collision")) {
            List<Entity> nearby = mc.level.getEntities(player, player.getBoundingBox().inflate(0.25),
                e -> e instanceof LivingEntity && e.isAlive());
            if (!nearby.isEmpty()) {
                Vec3 v = player.getDeltaMovement();
                player.setDeltaMovement(v.x * 1.15, v.y, v.z * 1.15);
            }
        } else if (SPEED_MODE.value().equals("Grim")) {
            grimSpeedTicks++;
            if (MovementModules.isPlayerMoving(player)) {
                if (grimSpeedTicks > 2) {
                    double spd = grimSpeedTicks % 4 == 0 ? 0.085 : 0.03;
                    double[] xz = horizontalSpeed(player, (float) spd);
                    Vec3 v = player.getDeltaMovement();
                    player.setDeltaMovement(v.x + xz[0], v.y + (grimSpeedTicks % 4 == 0 ? 0.03 : 0.0), v.z + xz[1]);
                }
                if (player.onGround()) {
                    grimGroundTicks++;
                } else {
                    grimGroundTicks = 0;
                }
            } else {
                grimGroundTicks = 0;
            }
        }
    }

    public static float speedTimerOverride() {
        if (SPEED.enabled() && SPEED_MODE.value().equals("Grim")) {
            return grimSpeedTicks % 4 == 0 ? 0.3f : 1.7f;
        }
        return 1.0f;
    }

    // --- Strafe ---
    private static boolean canStrafe(LocalPlayer p) {
        return p != null && !p.isShiftKeyDown() && !p.isInWater() && !p.isInLava()
            && !p.isFallFlying() && !p.getAbilities().flying && MovementModules.isPlayerMoving(p);
    }

    private static void applyStrafe(LocalPlayer player) {
        boolean onGround = player.onGround();
        boolean boosting = STRAFE_BOOST.enabled() && (System.currentTimeMillis() - lastDamageBoostMs) < 500L;
        float speedFactor;
        if (onGround) {
            float friction = player.level().getBlockState(player.blockPosition().below()).getBlock().getFriction() * 0.91f;
            float attr = player.getSpeed() * 1.3f;
            float drag = 0.16277136f / (friction * friction * friction);
            speedFactor = attr * drag + (player.getDeltaMovement().y > 0.0 ? 0.2f : 0.0f);
            prevFriction = friction;
        } else {
            speedFactor = boosting ? (float) (STRAFE_SPEED.number() / 10.0) : 0.0265f;
        }
        double candidate = Math.max(0.25, lastStrafeSpeed * prevFriction + speedFactor);
        lastStrafeSpeed = candidate;
        double[] xz = horizontalSpeed(player, (float) candidate);
        Vec3 v = player.getDeltaMovement();
        player.setDeltaMovement(xz[0], v.y, xz[1]);
    }

    public static void onPacketReceive(Object packet) {
        var mc = Minecraft.getInstance();
        if (packet instanceof ClientboundSetEntityMotionPacket motion && mc.player != null && motion.getId() == mc.player.getId()) {
            lastDamageBoostMs = System.currentTimeMillis();
        }
    }

    // --- WallClimb ---
    private static void tickWallClimb(Minecraft mc, LocalPlayer player) {
        if (wcCooldown > 0) {
            wcCooldown--;
        }
        String mode = WC_TYPE.value();
        if (mode.equals("FunTime jumps") && mc.options.keyJump.isDown() && player.horizontalCollision) {
            Vec3 v = player.getDeltaMovement();
            player.setDeltaMovement(v.x, 0.42, v.z);
        } else if (mode.equals("Water bucket")) {
            if (wcCooldown > 0 || player.tickCount % 6 != 0) {
                return;
            }
            int slot = findHotbarItem(player, Items.WATER_BUCKET);
            if (slot >= 0 && player.horizontalCollision && mc.getConnection() != null) {
                int old = player.getInventory().getSelectedSlot();
                player.getInventory().setSelectedSlot(slot);
                mc.getConnection().send(new ServerboundUseItemPacket(InteractionHand.MAIN_HAND, 0, player.getYRot(), 78.0f));
                player.getInventory().setSelectedSlot(old);
                wcCooldown = 6;
            }
        } else if ((mode.equals("Place block underneath") || mode.equals("FunTime custom blocks"))
            && player.horizontalCollision && player.getDeltaMovement().y < -0.1 && wcCooldown <= 0) {
            if (placeBlockUnder(mc, player)) {
                Vec3 v = player.getDeltaMovement();
                player.setDeltaMovement(v.x, 0.42, v.z);
                wcCooldown = 4;
            }
        }
    }

    public static boolean handleChatCommand(String message) {
        String trimmed = message == null ? "" : message.trim();
        if (!trimmed.toLowerCase().startsWith(".wallclimb")) {
            return false;
        }
        var mc = Minecraft.getInstance();
        String[] parts = trimmed.split("\\s+");
        if (parts.length >= 3 && parts[1].equalsIgnoreCase("set")) {
            String raw = parts[2].contains(":") ? parts[2] : "minecraft:" + parts[2].toLowerCase();
            Identifier id = Identifier.tryParse(raw);
            if (id != null && BuiltInRegistries.ITEM.containsKey(id)) {
                customClimbItem = BuiltInRegistries.ITEM.getValue(id);
                if (mc.player != null) {
                    mc.player.displayClientMessage(Component.literal("§b[WallClimb]§f Selected item: §a" + id), false);
                }
                return true;
            }
        }
        if (mc.player != null) {
            mc.player.displayClientMessage(Component.literal("§e[WallClimb] Usage: .wallclimb set <item>"), false);
        }
        return true;
    }

    // --- Shared Math/Placement Helpers ---
    private static double[] horizontalSpeed(LocalPlayer player, float speed) {
        if (!MovementModules.isPlayerMoving(player)) {
            return new double[]{0.0, 0.0};
        }
        Vec2 mv = player.input.getMoveVector();
        float yaw = player.getYRot() + (float) Math.toDegrees(Math.atan2(-mv.x, mv.y));
        double rad = Math.toRadians(yaw);
        return new double[]{-Math.sin(rad) * speed, Math.cos(rad) * speed};
    }

    private static boolean placeBlockUnder(Minecraft mc, LocalPlayer player) {
        if (mc.gameMode == null || mc.level == null) {
            return false;
        }
        int slot = customClimbItem != null ? findHotbarItem(player, customClimbItem) : findAnyHotbarBlock(player);
        if (slot < 0) {
            slot = findAnyHotbarBlock(player);
        }
        if (slot < 0) {
            return false;
        }
        BlockPos target = player.blockPosition().below();
        if (!mc.level.getBlockState(target).canBeReplaced()) {
            return false;
        }
        BlockPos anchor = target.below();
        if (mc.level.getBlockState(anchor).isAir()) {
            return false;
        }
        int prev = player.getInventory().getSelectedSlot();
        player.getInventory().setSelectedSlot(slot);
        BlockHitResult hit = new BlockHitResult(Vec3.atCenterOf(anchor).add(0, 0.5, 0), Direction.UP, anchor, false);
        mc.gameMode.useItemOn(player, InteractionHand.MAIN_HAND, hit);
        player.getInventory().setSelectedSlot(prev);
        return true;
    }

    private static int findHotbarItem(LocalPlayer player, Item item) {
        for (int i = 0; i < 9; i++) {
            if (player.getInventory().getItem(i).is(item)) {
                return i;
            }
        }
        return -1;
    }

    private static int findAnyHotbarBlock(LocalPlayer player) {
        for (int i = 0; i < 9; i++) {
            if (player.getInventory().getItem(i).getItem() instanceof BlockItem) {
                return i;
            }
        }
        return -1;
    }
}
