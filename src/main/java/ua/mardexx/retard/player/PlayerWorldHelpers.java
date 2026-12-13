package ua.mardexx.retard.player;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.AbstractChestBlock;
import net.minecraft.world.level.block.AbstractFurnaceBlock;
import net.minecraft.world.level.block.AnvilBlock;
import net.minecraft.world.level.block.BarrelBlock;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BrewingStandBlock;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.CraftingTableBlock;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.DropperBlock;
import net.minecraft.world.level.block.EnchantingTableBlock;
import net.minecraft.world.level.block.HopperBlock;
import net.minecraft.world.level.block.LeverBlock;
import net.minecraft.world.level.block.NoteBlock;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.level.block.SignBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.player.mixin.PlayerMinecraftAccess;

/**
 * World/mining/interaction Player modules: FastExp, FastBreak, NoEntityTrace,
 * NoInteract, ItemRelease, Nuker.
 */
public final class PlayerWorldHelpers {
    private static final Modules.Entry FAST_EXP = Modules.implement("FastExp");
    private static final Modules.Option FE_NO_PVP = FAST_EXP.bool("onlyWithoutPvp", "Only outside PvP", true);
    private static final Modules.Option FE_DELAY = FAST_EXP.number("delay", "Delay", 1.0, 0.0, 3.0, 1.0);

    private static final Modules.Entry FAST_BREAK = Modules.implement("FastBreak");
    private static final Modules.Option FB_ACCEL = FAST_BREAK.number("acceleration", "Boost", 0.7, 0.1, 1.0, 0.1);

    private static final Modules.Entry NO_ENTITY_TRACE = Modules.implement("NoEntityTrace");

    private static final Modules.Entry NO_INTERACT = Modules.implement("NoInteract");
    private static final Modules.Option NI_ALL_BLOCKS = NO_INTERACT.bool("allBlocks", "All blocks", false);
    private static final Modules.Option NI_AURA = NO_INTERACT.bool("onlyWithAttackAura", "Only when AttackAura is active", false);
    private static final Modules.Option NI_PVP = NO_INTERACT.bool("onlyInPvp", "Only during PvP", false);
    private static final Modules.Option NI_ARMOR_STANDS = NO_INTERACT.bool("armorStands", "Armor stands", true);
    private static final Modules.Option NI_BOATS = NO_INTERACT.bool("boats", "Boats", true);
    private static final Modules.Option NI_NO_ORBS = NO_INTERACT.bool("dontPlaceOrbs", "Prevent placing spheres on the ground", true);
    private static final Modules.Option NI_SIGNS = blockBool("signs", "Signs");
    private static final Modules.Option NI_HOPPERS = blockBool("hoppers", "Hoppers");
    private static final Modules.Option NI_FURNACES = blockBool("furnaces", "Furnaces");
    private static final Modules.Option NI_DISPENSERS = blockBool("dispensers", "Dispensers");
    private static final Modules.Option NI_DROPPERS = blockBool("droppers", "Droppers");
    private static final Modules.Option NI_SHULKERS = blockBool("shulkers", "Shulker boxes");
    private static final Modules.Option NI_BARRELS = blockBool("barrels", "Barrels");
    private static final Modules.Option NI_DOORS = blockBool("doors", "Doors");
    private static final Modules.Option NI_CHESTS = blockBool("chests", "Chests");
    private static final Modules.Option NI_ANVILS = blockBool("anvils", "Anvils");
    private static final Modules.Option NI_LEVERS = blockBool("levers", "Levers");
    private static final Modules.Option NI_BEDS = blockBool("beds", "Beds");
    private static final Modules.Option NI_NOTEBLOCKS = blockBool("noteblocks", "Note blocks");
    private static final Modules.Option NI_ENCHANTS = blockBool("enchantTables", "Enchanting tables");
    private static final Modules.Option NI_BREWING = blockBool("brewingStands", "Brewing stands");
    private static final Modules.Option NI_BUTTONS = blockBool("buttons", "Buttons");
    private static final Modules.Option NI_TRAPDOORS = blockBool("trapdoors", "Trapdoors");
    private static final Modules.Option NI_CRAFTERS = blockBool("craftingTables", "Crafting tables");
    @SuppressWarnings("unused")
    private static final Modules.Option NI_BLOCKS_GROUP = NO_INTERACT.group("blocks", "Blocks", java.util.List.of(
        NI_SIGNS, NI_HOPPERS, NI_FURNACES, NI_DISPENSERS, NI_DROPPERS, NI_SHULKERS,
        NI_BARRELS, NI_DOORS, NI_CHESTS, NI_ANVILS, NI_LEVERS, NI_BEDS,
        NI_NOTEBLOCKS, NI_ENCHANTS, NI_BREWING, NI_BUTTONS, NI_TRAPDOORS, NI_CRAFTERS
    )).visibleWhen(() -> !NI_ALL_BLOCKS.enabled());

    private static final Modules.Entry ITEM_RELEASE = Modules.implement("ItemRelease");
    private static final Modules.Option IR_TRIDENT = ITEM_RELEASE.bool("items.trident", "Trident", false).visibleWhen(() -> false);
    private static final Modules.Option IR_BOW = ITEM_RELEASE.bool("items.bow", "Bow", true).visibleWhen(() -> false);
    private static final Modules.Option IR_CROSSBOW = ITEM_RELEASE.bool("items.crossbow", "Crossbow", false).visibleWhen(() -> false);
    @SuppressWarnings("unused")
    private static final Modules.Option IR_ITEMS_GROUP = ITEM_RELEASE.group("items", "Items", java.util.List.of(IR_TRIDENT, IR_BOW, IR_CROSSBOW));
    private static final Modules.Option IR_BOW_DELAY = ITEM_RELEASE.number("bowDelay", "Bow delay", 10.0, 2.0, 10.0, 1.0)
        .visibleWhen(IR_BOW::enabled);

    private static final Modules.Entry NUKER = Modules.implement("Nuker");
    private static final Modules.Option NK_WHITELIST = NUKER.bool("mineBlocksWhitelistOnly", "Mine only allowlisted blocks", false);
    private static final Modules.Option NK_SELECTION = NUKER.bool("breakOnlyInSelection", "Break only Baritone selections", false);
    private static final Modules.Option NK_DOWN = NUKER.bool("mineDownwards", "Break blocks underneath", false);
    private static final Modules.Option NK_HEIGHT = NUKER.number("maxHeight", "Max height", 2.0, 0.0, 4.0, 1.0);

    private static final Set<Block> NUKER_WHITELIST = new HashSet<>();
    private static BlockPos selPos1;
    private static BlockPos selPos2;
    private static BlockPos nukerTarget;
    private static boolean nukerBreaking;
    private static boolean forwardingAbort;

    private static Modules.Option blockBool(String key, String label) {
        return NO_INTERACT.bool("blocks." + key, label, true).visibleWhen(() -> false);
    }

    private PlayerWorldHelpers() {}

    public static void init() {
        ClientSendMessageEvents.ALLOW_CHAT.register(msg -> onNukerCommand(msg));
    }

    public static void reset() {
        nukerTarget = null;
        nukerBreaking = false;
    }

    public static boolean onNukerCommand(String msg) {
        if (msg == null || !msg.toLowerCase(Locale.ROOT).startsWith(".nuker")) return true;
        Minecraft mc = Minecraft.getInstance();
        String[] parts = msg.trim().split("\\s+");
        if (parts.length < 2) {
            chat(".nuker add/del <block> | clear | pos1 | pos2");
            return false;
        }
        String sub = parts[1].toLowerCase(Locale.ROOT);
        switch (sub) {
            case "add", "del" -> {
                if (parts.length < 3) {
                    chat("Enter a block ID.");
                    return false;
                }
                Identifier id = Identifier.tryParse(parts[2].contains(":") ? parts[2] : "minecraft:" + parts[2]);
                if (id == null || !BuiltInRegistries.BLOCK.containsKey(id)) {
                    chat("Unknown block: " + parts[2]);
                    return false;
                }
                Block b = BuiltInRegistries.BLOCK.getValue(id);
                if (sub.equals("add")) {
                    NUKER_WHITELIST.add(b);
                    chat("Block added to Nuker: " + id);
                } else {
                    NUKER_WHITELIST.remove(b);
                    chat("Block removed from Nuker: " + id);
                }
            }
            case "clear" -> {
                NUKER_WHITELIST.clear();
                selPos1 = null;
                selPos2 = null;
                chat("Nuker list cleared.");
            }
            case "pos1" -> {
                if (mc.player != null) {
                    selPos1 = mc.player.blockPosition();
                    chat("Pos1 set: " + selPos1.toShortString());
                }
            }
            case "pos2" -> {
                if (mc.player != null) {
                    selPos2 = mc.player.blockPosition();
                    chat("Pos2 set: " + selPos2.toShortString());
                }
            }
            default -> chat(".nuker add/del <block> | clear | pos1 | pos2");
        }
        return false;
    }

    public static void tick(Minecraft mc) {
        if (mc.player == null || mc.level == null) return;

        // FastExp
        if (FAST_EXP.enabled() && (!FE_NO_PVP.enabled() || !FuntimeHelper.inPvp())) {
            ItemStack main = mc.player.getMainHandItem();
            ItemStack off = mc.player.getOffhandItem();
            if (main.is(Items.EXPERIENCE_BOTTLE) || off.is(Items.EXPERIENCE_BOTTLE)) {
                PlayerMinecraftAccess acc = (PlayerMinecraftAccess) mc;
                int targetDelay = (int) FE_DELAY.number();
                if (acc.mardexx$getRightClickDelay() > targetDelay) {
                    acc.mardexx$rightClickDelay(targetDelay);
                }
            }
        }

        // ItemRelease
        if (ITEM_RELEASE.enabled() && mc.gameMode != null && mc.player.isUsingItem()) {
            ItemStack active = mc.player.getUseItem();
            int usedTicks = mc.player.getTicksUsingItem();
            boolean release = (IR_BOW.enabled() && active.is(Items.BOW) && usedTicks >= (int) IR_BOW_DELAY.number())
                || (IR_TRIDENT.enabled() && active.is(Items.TRIDENT) && usedTicks >= 10)
                || (IR_CROSSBOW.enabled() && active.is(Items.CROSSBOW) && usedTicks >= CrossbowItem.getChargeDuration(active, mc.player));
            if (release) {
                mc.gameMode.releaseUsingItem(mc.player);
            }
        }

        tickNuker(mc);
    }

    public static int modifyDestroyDelay(int currentDelay) {
        return FAST_BREAK.enabled() ? 0 : currentDelay;
    }

    public static float modifyDestroyProgress(float currentProgress) {
        if (!FAST_BREAK.enabled()) return currentProgress;
        float threshold = Math.max(0.05f, 1.1f - (float) FB_ACCEL.number());
        return currentProgress > threshold ? 1.0f : currentProgress;
    }

    public static void onOutboundPacket(Minecraft mc, Packet<?> packet) {
        if (!FAST_BREAK.enabled() || forwardingAbort || mc.getConnection() == null) return;
        if (packet instanceof ServerboundPlayerActionPacket act && act.getAction() == ServerboundPlayerActionPacket.Action.STOP_DESTROY_BLOCK) {
            forwardingAbort = true;
            try {
                mc.getConnection().send(new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.ABORT_DESTROY_BLOCK, act.getPos(), act.getDirection()));
            } finally {
                forwardingAbort = false;
            }
        }
    }

    public static boolean shouldIgnoreEntityHit(Entity target) {
        if (NO_ENTITY_TRACE.enabled()) return true;
        return PlayerNetworkHelpers.autoMystEnabled() && target instanceof Player;
    }

    private static boolean noInteractReady() {
        if (!NO_INTERACT.enabled()) return false;
        if (NI_AURA.enabled() && !Modules.get("AttackAura").enabled()) return false;
        return !NI_PVP.enabled() || FuntimeHelper.inPvp();
    }

    public static boolean blocksBlockInteract(Minecraft mc, net.minecraft.client.player.LocalPlayer player, InteractionHand hand, BlockHitResult hit) {
        if (!noInteractReady() || mc.level == null || hit == null) return false;
        if (NI_ALL_BLOCKS.enabled()) return true;
        if (NI_NO_ORBS.enabled() && player != null) {
            ItemStack held = player.getItemInHand(hand);
            if (held.is(Items.PLAYER_HEAD) && (held.has(DataComponents.CUSTOM_DATA) || held.has(DataComponents.PROFILE))) {
                return true;
            }
        }
        Block block = mc.level.getBlockState(hit.getBlockPos()).getBlock();
        return matchesConfiguredBlock(block);
    }

    public static boolean blocksEntityInteract(Entity target) {
        return noInteractReady() && NI_ARMOR_STANDS.enabled() && target instanceof ArmorStand;
    }

    public static boolean blocksEntityAttack(Entity target) {
        return noInteractReady() && NI_BOATS.enabled() && target instanceof AbstractBoat;
    }

    private static boolean matchesConfiguredBlock(Block b) {
        if (NI_SIGNS.enabled() && b instanceof SignBlock) return true;
        if (NI_HOPPERS.enabled() && b instanceof HopperBlock) return true;
        if (NI_FURNACES.enabled() && b instanceof AbstractFurnaceBlock) return true;
        if (NI_DROPPERS.enabled() && b instanceof DropperBlock) return true;
        if (NI_DISPENSERS.enabled() && b instanceof DispenserBlock && !(b instanceof DropperBlock)) return true;
        if (NI_SHULKERS.enabled() && b instanceof ShulkerBoxBlock) return true;
        if (NI_BARRELS.enabled() && b instanceof BarrelBlock) return true;
        if (NI_DOORS.enabled() && b instanceof DoorBlock) return true;
        if (NI_CHESTS.enabled() && b instanceof AbstractChestBlock<?>) return true;
        if (NI_ANVILS.enabled() && b instanceof AnvilBlock) return true;
        if (NI_LEVERS.enabled() && b instanceof LeverBlock) return true;
        if (NI_BEDS.enabled() && b instanceof BedBlock) return true;
        if (NI_NOTEBLOCKS.enabled() && b instanceof NoteBlock) return true;
        if (NI_ENCHANTS.enabled() && b instanceof EnchantingTableBlock) return true;
        if (NI_BREWING.enabled() && b instanceof BrewingStandBlock) return true;
        if (NI_BUTTONS.enabled() && b instanceof ButtonBlock) return true;
        if (NI_TRAPDOORS.enabled() && b instanceof TrapDoorBlock) return true;
        return NI_CRAFTERS.enabled() && b instanceof CraftingTableBlock;
    }

    private static void tickNuker(Minecraft mc) {
        if (!NUKER.enabled() || mc.gameMode == null || mc.player.isUsingItem()) {
            nukerTarget = null;
            nukerBreaking = false;
            return;
        }
        if (nukerTarget != null && !isValidNukerBlock(mc, nukerTarget)) {
            nukerTarget = null;
        }
        if (nukerTarget == null) {
            nukerTarget = findNukerTarget(mc);
            nukerBreaking = false;
        }
        if (nukerTarget == null) return;

        Vec3 eye = mc.player.getEyePosition();
        Vec3 delta = Vec3.atCenterOf(nukerTarget).subtract(eye);
        Direction dir = Direction.getApproximateNearest(-delta.x, -delta.y, -delta.z);
        if (!nukerBreaking) {
            mc.gameMode.startDestroyBlock(nukerTarget, dir);
            nukerBreaking = true;
        } else {
            mc.gameMode.continueDestroyBlock(nukerTarget, dir);
        }
        mc.player.swing(InteractionHand.MAIN_HAND);
    }

    private static BlockPos findNukerTarget(Minecraft mc) {
        if (mc.hitResult instanceof BlockHitResult bhr && bhr.getType() == HitResult.Type.BLOCK
            && isValidNukerBlock(mc, bhr.getBlockPos())) {
            return bhr.getBlockPos();
        }
        Vec3 eye = mc.player.getEyePosition();
        BlockPos feet = mc.player.blockPosition();
        int r = 4;
        int minY = feet.getY() - (NK_DOWN.enabled() ? 1 : 0);
        int maxY = feet.getY() + (int) NK_HEIGHT.number();

        List<BlockPos> candidates = new java.util.ArrayList<>();
        for (BlockPos pos : BlockPos.betweenClosed(feet.getX() - r, minY, feet.getZ() - r, feet.getX() + r, maxY, feet.getZ() + r)) {
            if (isValidNukerBlock(mc, pos)) {
                candidates.add(pos.immutable());
            }
        }
        return candidates.stream()
            .min(Comparator.<BlockPos>comparingDouble(p -> p.getY() >= feet.getY() ? 0.0 : 1.0)
                .thenComparingDouble(p -> eye.distanceToSqr(Vec3.atCenterOf(p))))
            .orElse(null);
    }

    private static boolean isValidNukerBlock(Minecraft mc, BlockPos pos) {
        if (mc.level == null || mc.player == null) return false;
        if (NK_SELECTION.enabled() && selPos1 != null && selPos2 != null) {
            int minX = Math.min(selPos1.getX(), selPos2.getX()), maxX = Math.max(selPos1.getX(), selPos2.getX());
            int minY = Math.min(selPos1.getY(), selPos2.getY()), maxY = Math.max(selPos1.getY(), selPos2.getY());
            int minZ = Math.min(selPos1.getZ(), selPos2.getZ()), maxZ = Math.max(selPos1.getZ(), selPos2.getZ());
            if (pos.getX() < minX || pos.getX() > maxX || pos.getY() < minY || pos.getY() > maxY || pos.getZ() < minZ || pos.getZ() > maxZ) {
                return false;
            }
        }
        BlockState state = mc.level.getBlockState(pos);
        if (state.isAir() || state.getDestroySpeed(mc.level, pos) < 0.0f) return false;
        if (NK_WHITELIST.enabled() && !NUKER_WHITELIST.contains(state.getBlock())) return false;
        double reach = mc.player.blockInteractionRange();
        return mc.player.getEyePosition().distanceToSqr(Vec3.atCenterOf(pos)) <= reach * reach;
    }

    private static void chat(String msg) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.gui != null) {
            mc.gui.getChat().addMessage(Component.literal("[Nuker] ").withStyle(ChatFormatting.AQUA).append(Component.literal(msg).withStyle(ChatFormatting.GRAY)));
        }
    }
}
