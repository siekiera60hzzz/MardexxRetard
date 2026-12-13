package ua.mardexx.retard.visual;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3fc;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.ui.VisualUi;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Combines BlockESP (+ `.blockesp` chat command & JSON config) and SpawnerScanner (async Fortress / Bastion scanner).
 */
public final class BlockScanFeature {
    private record FoundBlock(BlockPos pos, int color) {
    }

    private record FoundStructure(BlockPos pos, String name, boolean fortress) {
    }

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Type CONFIG_TYPE = new TypeToken<Map<String, Integer>>() {
    }.getType();
    private static final List<String> ALL_SHULKER_IDS = List.of(
        "minecraft:shulker_box", "minecraft:white_shulker_box", "minecraft:orange_shulker_box",
        "minecraft:magenta_shulker_box", "minecraft:light_blue_shulker_box", "minecraft:yellow_shulker_box",
        "minecraft:lime_shulker_box", "minecraft:pink_shulker_box", "minecraft:gray_shulker_box",
        "minecraft:light_gray_shulker_box", "minecraft:cyan_shulker_box", "minecraft:purple_shulker_box",
        "minecraft:blue_shulker_box", "minecraft:brown_shulker_box", "minecraft:green_shulker_box",
        "minecraft:red_shulker_box", "minecraft:black_shulker_box"
    );

    private static Modules.Entry blockEspModule;
    private static Modules.Option bTracers;
    private static Modules.Option bFill;
    private static Modules.Option bOutline;
    private static Modules.Option bNeedExplode;
    private static Modules.Option bRadius;
    private static Modules.Option bLineWidth;

    private static Modules.Entry spawnerModule;
    private static Modules.Option scanFortress;
    private static Modules.Option scanBastion;
    private static Modules.Option fortressColor;
    private static Modules.Option bastionColor;
    private static Modules.Option cleanupDistance;
    private static Modules.Option notifyInChat;
    private static Modules.Option scanShowBox;
    private static Modules.Option scanTracers;
    private static Modules.Option scanLineWidth;

    private static final Map<Block, Integer> TRACKED_BLOCKS = new ConcurrentHashMap<>();
    private static final List<FoundBlock> FOUND_BLOCKS = new CopyOnWriteArrayList<>();
    private static final Set<BlockPos> EXPLODED_POSITIONS = ConcurrentHashMap.newKeySet();
    private static long lastBlockScanMs;
    private static boolean blockScanPending;

    private static final ExecutorService SCAN_EXECUTOR = Executors.newSingleThreadExecutor(r -> {
        Thread t = new Thread(r, "mardexx-block-scanner");
        t.setDaemon(true);
        return t;
    });

    private static final Set<Long> SCANNED_CHUNKS = ConcurrentHashMap.newKeySet();
    private static final List<FoundStructure> FOUND_STRUCTURES = new CopyOnWriteArrayList<>();
    private static final Set<Long> REPORTED_STRUCTURES = ConcurrentHashMap.newKeySet();
    private static long lastSpawnerScanMs;

    private BlockScanFeature() {
    }

    public static void init() {
        blockEspModule = Modules.implement("BlockESP");
        bTracers = blockEspModule.bool("tracers", "Tracers", false);
        bFill = blockEspModule.bool("fill", "Fill", true);
        bOutline = blockEspModule.bool("outline", "Outline", true);
        bNeedExplode = blockEspModule.bool("needExplode", "Require explosion", false);
        bRadius = blockEspModule.number("radius", "Radius", 64.0, 16.0, 128.0, 8.0);
        bLineWidth = blockEspModule.number("lineWidth", "Thickness", 1.0, 0.1, 2.0, 0.1);
        loadConfig();

        spawnerModule = Modules.implement("SpawnerScanner");
        scanFortress = VisualRender.groupBool(spawnerModule, "searchFor", "fortress", "Fortress (blazes)", true);
        scanBastion = VisualRender.groupBool(spawnerModule, "searchFor", "bastion", "Bastion", true);
        VisualRender.group(spawnerModule, "searchFor", "Search for", scanFortress, scanBastion);
        fortressColor = spawnerModule.color("fortressColor", "Fortress color", 0xFFFF6622);
        bastionColor = spawnerModule.color("bastionColor", "Bastion color", 0xFFFFCC33);
        cleanupDistance = spawnerModule.number("cleanupDistance", "Clear distance", 1536.0, 128.0, 4096.0, 128.0);
        notifyInChat = spawnerModule.bool("notifyInChat", "Notify in chat", true);
        scanShowBox = spawnerModule.bool("showBox", "Highlight block", true);
        scanTracers = spawnerModule.bool("tracers", "Tracers", true);
        scanLineWidth = spawnerModule.number("lineWidth", "Thickness", 1.0, 0.1, 2.0, 0.1)
            .visibleWhen(() -> scanTracers != null && scanTracers.enabled());
    }

    public static void onSectionBlockUpdate(BlockPos pos, BlockState state) {
        BlockPos immutable = pos.immutable();
        Integer col = TRACKED_BLOCKS.get(state.getBlock());
        if (col == null) {
            EXPLODED_POSITIONS.remove(immutable);
            FOUND_BLOCKS.removeIf(b -> b.pos.equals(immutable));
            return;
        }
        if (bNeedExplode != null && bNeedExplode.enabled()) {
            EXPLODED_POSITIONS.add(immutable);
            FOUND_BLOCKS.removeIf(b -> b.pos.equals(immutable));
            FOUND_BLOCKS.add(new FoundBlock(immutable, col));
        }
    }

    public static void onSingleBlockUpdate(BlockPos pos, BlockState state) {
        Integer col = TRACKED_BLOCKS.get(state.getBlock());
        if (col == null) {
            EXPLODED_POSITIONS.remove(pos);
            FOUND_BLOCKS.removeIf(b -> b.pos.equals(pos));
            return;
        }
        if (bNeedExplode == null || !bNeedExplode.enabled()) {
            BlockPos immutable = pos.immutable();
            FOUND_BLOCKS.removeIf(b -> b.pos.equals(immutable));
            FOUND_BLOCKS.add(new FoundBlock(immutable, col));
        }
    }

    public static void onExplosion(double x, double y, double z) {
        FOUND_BLOCKS.removeIf(b -> b.pos.distToCenterSqr(x, y, z) < 64.0);
        EXPLODED_POSITIONS.removeIf(p -> p.distToCenterSqr(x, y, z) < 64.0);
        Minecraft mc = Minecraft.getInstance();
        if (mc.level != null && blockEspModule != null && blockEspModule.enabled()
            && bNeedExplode != null && bNeedExplode.enabled() && !TRACKED_BLOCKS.isEmpty()) {
            BlockPos center = BlockPos.containing(x, y, z);
            BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
            for (int dx = -6; dx <= 6; dx++) {
                for (int dy = -6; dy <= 6; dy++) {
                    for (int dz = -6; dz <= 6; dz++) {
                        cursor.set(center.getX() + dx, center.getY() + dy, center.getZ() + dz);
                        BlockState state = mc.level.getBlockState(cursor);
                        Integer col = TRACKED_BLOCKS.get(state.getBlock());
                        if (col != null) {
                            BlockPos immutable = cursor.immutable();
                            EXPLODED_POSITIONS.add(immutable);
                            FOUND_BLOCKS.removeIf(b -> b.pos.equals(immutable));
                            FOUND_BLOCKS.add(new FoundBlock(immutable, col));
                        }
                    }
                }
            }
        }
        lastBlockScanMs = 0L;
    }

    public static void onTick(Minecraft mc) {
        if (mc.level == null || mc.player == null) {
            FOUND_BLOCKS.clear();
            EXPLODED_POSITIONS.clear();
            SCANNED_CHUNKS.clear();
            FOUND_STRUCTURES.clear();
            REPORTED_STRUCTURES.clear();
            return;
        }
        long now = Util.getMillis();
        if (blockEspModule != null && blockEspModule.enabled() && !TRACKED_BLOCKS.isEmpty()) {
            if (bNeedExplode != null && bNeedExplode.enabled()) {
                FOUND_BLOCKS.removeIf(b -> {
                    Block block = mc.level.getBlockState(b.pos).getBlock();
                    return !TRACKED_BLOCKS.containsKey(block);
                });
            } else if (now - lastBlockScanMs > 700L && !blockScanPending) {
                lastBlockScanMs = now;
                scheduleBlockEspScan(mc);
            }
        } else {
            FOUND_BLOCKS.clear();
        }

        if (spawnerModule != null && spawnerModule.enabled()) {
            double maxDist = cleanupDistance != null ? cleanupDistance.number() : 1536.0;
            double maxDistSq = maxDist * maxDist;
            double px = mc.player.getX();
            double pz = mc.player.getZ();
            FOUND_STRUCTURES.removeIf(s -> {
                double dx = s.pos.getX() - px;
                double dz = s.pos.getZ() - pz;
                return dx * dx + dz * dz > maxDistSq;
            });
            if (now - lastSpawnerScanMs > 1200L) {
                lastSpawnerScanMs = now;
                scanSpawnerChunks(mc);
            }
        } else {
            SCANNED_CHUNKS.clear();
            FOUND_STRUCTURES.clear();
        }
    }

    private static void scheduleBlockEspScan(Minecraft mc) {
        blockScanPending = true;
        final BlockPos center = mc.player.blockPosition();
        final int r = (int) Math.min(128, Math.round(bRadius.number()));
        final Map<Block, Integer> targets = new HashMap<>(TRACKED_BLOCKS);
        SCAN_EXECUTOR.submit(() -> {
            try {
                if (mc.level == null) return;
                List<FoundBlock> found = new ArrayList<>();
                int minChunkX = (center.getX() - r) >> 4;
                int maxChunkX = (center.getX() + r) >> 4;
                int minChunkZ = (center.getZ() - r) >> 4;
                int maxChunkZ = (center.getZ() + r) >> 4;
                int minY = Math.max(mc.level.getMinY(), center.getY() - r);
                int maxY = Math.min(mc.level.getMaxY() - 1, center.getY() + r);

                BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
                for (int cx = minChunkX; cx <= maxChunkX; cx++) {
                    for (int cz = minChunkZ; cz <= maxChunkZ; cz++) {
                        LevelChunk chunk = mc.level.getChunkSource().getChunkNow(cx, cz);
                        if (chunk == null) continue;
                        int bx = cx << 4;
                        int bz = cz << 4;
                        for (int y = minY; y <= maxY; y++) {
                            for (int lx = 0; lx < 16; lx++) {
                                for (int lz = 0; lz < 16; lz++) {
                                    cursor.set(bx + lx, y, bz + lz);
                                    BlockState state = chunk.getBlockState(cursor);
                                    Integer col = targets.get(state.getBlock());
                                    if (col != null) {
                                        found.add(new FoundBlock(cursor.immutable(), col));
                                    }
                                }
                            }
                        }
                    }
                }
                FOUND_BLOCKS.clear();
                FOUND_BLOCKS.addAll(found);
            } finally {
                blockScanPending = false;
            }
        });
    }

    private static void scanSpawnerChunks(Minecraft mc) {
        final ChunkPos playerChunk = mc.player.chunkPosition();
        final int chunkRadius = Math.max(2, Math.min(8, mc.options.getEffectiveRenderDistance()));
        final boolean findFortress = scanFortress.enabled();
        final boolean findBastion = scanBastion.enabled();
        SCAN_EXECUTOR.submit(() -> {
            if (mc.level == null) return;
            BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
            for (int dx = -chunkRadius; dx <= chunkRadius; dx++) {
                for (int dz = -chunkRadius; dz <= chunkRadius; dz++) {
                    int cx = playerChunk.x + dx;
                    int cz = playerChunk.z + dz;
                    long key = ChunkPos.asLong(cx, cz);
                    if (!SCANNED_CHUNKS.add(key)) continue;

                    LevelChunk chunk = mc.level.getChunkSource().getChunkNow(cx, cz);
                    if (chunk == null) {
                        SCANNED_CHUNKS.remove(key);
                        continue;
                    }
                    int minY = Math.max(mc.level.getMinY(), 16);
                    int maxY = Math.min(mc.level.getMaxY() - 2, 120);
                    int bx = cx << 4;
                    int bz = cz << 4;

                    for (int y = minY; y <= maxY; y++) {
                        for (int lx = 0; lx < 16; lx++) {
                            for (int lz = 0; lz < 16; lz++) {
                                pos.set(bx + lx, y, bz + lz);
                                Block block = chunk.getBlockState(pos).getBlock();
                                if (findFortress && block == Blocks.SPAWNER && hasNearbyBlock(mc, pos, Blocks.NETHER_BRICKS, 3)) {
                                    registerStructure(mc, pos.immutable(), "Fortress (Blaze)", true);
                                } else if (findBastion && block == Blocks.GILDED_BLACKSTONE
                                    && hasNearbyBlock(mc, pos, Blocks.POLISHED_BLACKSTONE_BRICKS, 4)) {
                                    registerStructure(mc, pos.immutable(), "Bastion", false);
                                }
                            }
                        }
                    }
                }
            }
        });
    }

    private static boolean hasNearbyBlock(Minecraft mc, BlockPos center, Block target, int radius) {
        BlockPos.MutableBlockPos p = new BlockPos.MutableBlockPos();
        for (int dx = -radius; dx <= radius; dx += 2) {
            for (int dy = -2; dy <= 2; dy++) {
                for (int dz = -radius; dz <= radius; dz += 2) {
                    p.set(center.getX() + dx, center.getY() + dy, center.getZ() + dz);
                    if (mc.level.getBlockState(p).is(target)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private static void registerStructure(Minecraft mc, BlockPos pos, String label, boolean fortress) {
        long clusterKey = ChunkPos.asLong(pos.getX() >> 6, pos.getZ() >> 6) ^ label.hashCode();
        if (!REPORTED_STRUCTURES.add(clusterKey)) {
            return;
        }
        FOUND_STRUCTURES.add(new FoundStructure(pos, label, fortress));
        if (notifyInChat != null && notifyInChat.enabled()) {
            mc.execute(() -> {
                if (mc.player != null) {
                    mc.player.displayClientMessage(
                        Component.literal("§6[SpawnerScanner]§r Found: §e" + label + " §7(" + pos.getX() + ", " + pos.getY() + ", " + pos.getZ() + ")"),
                        false
                    );
                }
            });
        }
    }

    private static int structureColor(FoundStructure s) {
        if (s.fortress) {
            return fortressColor != null ? fortressColor.argb() : 0xFFFF6622;
        }
        return bastionColor != null ? bastionColor.argb() : 0xFFFFCC33;
    }

    public static void renderWorld(Minecraft mc, PoseStack poseStack, MultiBufferSource consumers) {
        Camera camera = mc.gameRenderer.getMainCamera();
        if (mc.level == null || mc.player == null || camera == null || !camera.isInitialized()) {
            return;
        }
        Vec3 cam = camera.position();
        Vector3fc fwd = camera.forwardVector();
        float sx = fwd.x() * 0.45f;
        float sy = fwd.y() * 0.45f;
        float sz = fwd.z() * 0.45f;

        PoseStack.Pose pose = poseStack.last();
        boolean blockOn = blockEspModule != null && blockEspModule.enabled() && !FOUND_BLOCKS.isEmpty();
        boolean scanOn = spawnerModule != null && spawnerModule.enabled() && !FOUND_STRUCTURES.isEmpty();
        if (!blockOn && !scanOn) {
            return;
        }
        double maxDist = cleanupDistance != null ? cleanupDistance.number() : 1536.0;
        double maxDistSq = maxDist * maxDist;
        double px = mc.player.getX();
        double pz = mc.player.getZ();

        boolean needFill = (blockOn && bFill.enabled()) || (scanOn && scanShowBox.enabled());
        if (needFill) {
            // Pass 1: filled boxes
            RenderType fillType = VisualRender.fill(false);
            VertexConsumer quads = consumers.getBuffer(fillType);
            try {
                if (blockOn && bFill.enabled()) {
                    for (FoundBlock b : FOUND_BLOCKS) {
                        VisualRender.fillBox(quads, pose, new AABB(b.pos), cam, VisualUi.withAlpha(b.color, 55));
                    }
                }
                if (scanOn && scanShowBox.enabled()) {
                    for (FoundStructure s : FOUND_STRUCTURES) {
                        double dx = s.pos.getX() - px;
                        double dz = s.pos.getZ() - pz;
                        if (dx * dx + dz * dz > maxDistSq) continue;
                        VisualRender.fillBox(quads, pose, new AABB(s.pos), cam, VisualUi.withAlpha(structureColor(s), 75));
                    }
                }
            } finally {
                VisualRender.endBatch(consumers, fillType);
            }
        }

        boolean needLines = (blockOn && (bOutline.enabled() || bTracers.enabled()))
            || (scanOn && (scanShowBox.enabled() || scanTracers.enabled()));
        if (needLines) {
            // Pass 2: outlines & tracers
            RenderType lineType = VisualRender.lines(false);
            VertexConsumer lines = consumers.getBuffer(lineType);
            try {
                if (blockOn) {
                    boolean doOutline = bOutline.enabled();
                    boolean doTracer = bTracers.enabled();
                    float width = bLineWidth != null ? (float) bLineWidth.number() : 1.0f;
                    for (FoundBlock b : FOUND_BLOCKS) {
                        AABB aabb = new AABB(b.pos);
                        if (doOutline) {
                            VisualRender.outlineBox(lines, pose, aabb, cam, VisualUi.withAlpha(b.color, 230), width);
                        }
                        if (doTracer) {
                            Vec3 c = aabb.getCenter();
                            VisualRender.line(lines, pose, sx, sy, sz,
                                (float) (c.x - cam.x), (float) (c.y - cam.y), (float) (c.z - cam.z), VisualUi.withAlpha(b.color, 200), width);
                        }
                    }
                }
                if (scanOn) {
                    boolean box = scanShowBox.enabled();
                    boolean tracer = scanTracers.enabled();
                    float width = scanLineWidth != null ? (float) scanLineWidth.number() : 1.0f;
                    for (FoundStructure s : FOUND_STRUCTURES) {
                        double dx = s.pos.getX() - px;
                        double dz = s.pos.getZ() - pz;
                        if (dx * dx + dz * dz > maxDistSq) continue;
                        int col = structureColor(s);
                        AABB aabb = new AABB(s.pos);
                        if (box) {
                            VisualRender.outlineBox(lines, pose, aabb, cam, VisualUi.withAlpha(col, 240), width);
                        }
                        if (tracer) {
                            Vec3 c = aabb.getCenter();
                            VisualRender.line(lines, pose, sx, sy, sz,
                                (float) (c.x - cam.x), (float) (c.y - cam.y), (float) (c.z - cam.z), VisualUi.withAlpha(col, 220), width);
                        }
                    }
                }
            } finally {
                VisualRender.endBatch(consumers, lineType);
            }
        }
    }

    public static boolean handleChatCommand(String message) {
        if (message == null || !message.toLowerCase(Locale.ROOT).startsWith(".blockesp")) {
            return false;
        }
        String[] parts = message.trim().split("\\s+");
        if (parts.length < 2) {
            chat("§7Usage: §e.blockesp add <block> [color] | remove <block> | list | clear | shulkers [color]");
            return true;
        }
        String sub = parts[1].toLowerCase(Locale.ROOT);
        switch (sub) {
            case "add" -> {
                if (parts.length < 3) {
                    chat("§cEnter a block ID, e.g. .blockesp add minecraft:diamond_ore 00FFFF");
                    return true;
                }
                Block block = resolveBlock(parts[2]);
                if (block == null || block == Blocks.AIR) {
                    chat("§cUnknown block: " + parts[2]);
                    return true;
                }
                int col = parts.length >= 4 ? parseColor(parts[3], 0xFF00FFAA) : 0xFF00FFAA;
                TRACKED_BLOCKS.put(block, col);
                saveConfig();
                lastBlockScanMs = 0L;
                chat("§aAdded block §f" + BuiltInRegistries.BLOCK.getKey(block));
            }
            case "remove" -> {
                if (parts.length < 3) {
                    chat("§cEnter a block ID.");
                    return true;
                }
                Block block = resolveBlock(parts[2]);
                if (block != null && TRACKED_BLOCKS.remove(block) != null) {
                    saveConfig();
                    lastBlockScanMs = 0L;
                    chat("§eRemoved block §f" + BuiltInRegistries.BLOCK.getKey(block));
                } else {
                    chat("§cBlock not in list.");
                }
            }
            case "list" -> {
                if (TRACKED_BLOCKS.isEmpty()) {
                    chat("§7BlockESP list is empty.");
                } else {
                    StringBuilder sb = new StringBuilder("§aBlockESP (" + TRACKED_BLOCKS.size() + "): §f");
                    TRACKED_BLOCKS.forEach((b, c) -> sb.append(BuiltInRegistries.BLOCK.getKey(b)).append(" "));
                    chat(sb.toString().trim());
                }
            }
            case "clear" -> {
                TRACKED_BLOCKS.clear();
                FOUND_BLOCKS.clear();
                saveConfig();
                chat("§eBlockESP list cleared.");
            }
            case "shulkers" -> {
                int col = parts.length >= 3 ? parseColor(parts[2], 0xFFEE55FF) : 0xFFEE55FF;
                for (String id : ALL_SHULKER_IDS) {
                    Block b = resolveBlock(id);
                    if (b != null && b != Blocks.AIR) {
                        TRACKED_BLOCKS.put(b, col);
                    }
                }
                saveConfig();
                lastBlockScanMs = 0L;
                chat("§aAdded all 17 shulker box variants to BlockESP.");
            }
            default -> chat("§7Commands: .blockesp add | remove | list | clear | shulkers");
        }
        return true;
    }

    public static int trackedCount() {
        return TRACKED_BLOCKS.size();
    }

    private static Block resolveBlock(String raw) {
        String s = raw.toLowerCase(Locale.ROOT);
        if (!s.contains(":")) {
            s = "minecraft:" + s;
        }
        Identifier id = Identifier.tryParse(s);
        if (id == null || !BuiltInRegistries.BLOCK.containsKey(id)) {
            return null;
        }
        return BuiltInRegistries.BLOCK.getValue(id);
    }

    private static int parseColor(String hex, int fallback) {
        try {
            String clean = hex.replace("#", "").replace("0x", "");
            if (clean.length() == 6) {
                return 0xFF000000 | Integer.parseInt(clean, 16);
            }
            if (clean.length() == 8) {
                return (int) Long.parseLong(clean, 16);
            }
        } catch (NumberFormatException ignored) {
        }
        return fallback;
    }

    private static void chat(String msg) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null) {
            mc.player.displayClientMessage(Component.literal("§b[MardexxRetard]§r " + msg), false);
        }
    }

    private static Path configFile() {
        Minecraft mc = Minecraft.getInstance();
        Path root = mc != null && mc.gameDirectory != null ? mc.gameDirectory.toPath() : Path.of(".");
        return root.resolve("config").resolve("mardexx").resolve("blockesp.json");
    }

    private static void loadConfig() {
        Path file = configFile();
        if (!Files.exists(file)) {
            return;
        }
        try (Reader reader = Files.newBufferedReader(file)) {
            Map<String, Integer> raw = GSON.fromJson(reader, CONFIG_TYPE);
            if (raw != null) {
                for (Map.Entry<String, Integer> entry : raw.entrySet()) {
                    Block b = resolveBlock(entry.getKey());
                    if (b != null && b != Blocks.AIR && entry.getValue() != null) {
                        TRACKED_BLOCKS.put(b, entry.getValue());
                    }
                }
            }
        } catch (IOException | RuntimeException ignored) {
        }
    }

    private static void saveConfig() {
        Path file = configFile();
        try {
            Files.createDirectories(file.getParent());
            Map<String, Integer> raw = new HashMap<>();
            TRACKED_BLOCKS.forEach((b, c) -> raw.put(BuiltInRegistries.BLOCK.getKey(b).toString(), c));
            try (Writer writer = Files.newBufferedWriter(file)) {
                GSON.toJson(raw, CONFIG_TYPE, writer);
            }
        } catch (IOException ignored) {
        }
    }
}
