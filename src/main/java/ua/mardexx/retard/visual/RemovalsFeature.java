package ua.mardexx.retard.visual;

import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.TerrainParticle;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.KelpBlock;
import net.minecraft.world.level.block.KelpPlantBlock;
import net.minecraft.world.level.block.SeagrassBlock;
import net.minecraft.world.level.block.ShortDryGrassBlock;
import net.minecraft.world.level.block.TallDryGrassBlock;
import net.minecraft.world.level.block.TallGrassBlock;
import net.minecraft.world.level.block.TallSeagrassBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import ua.mardexx.retard.Modules;

/**
 * Removals: selectively disables visual clutter overlays, world elements, and reduces configured sound effects.
 */
public final class RemovalsFeature {
    private static Modules.Entry module;

    private static Modules.Option cameraShake;
    private static Modules.Option rodOnScreen;
    private static Modules.Option breakParticles;
    private static Modules.Option scoreboard;
    private static Modules.Option cameraClip;
    private static Modules.Option bossBar;
    private static Modules.Option totemBreak;
    private static Modules.Option rain;
    private static Modules.Option shadows;
    private static Modules.Option smoke;
    private static Modules.Option arrowsInPlayer;
    private static Modules.Option healthEffect;
    private static Modules.Option badEffects;
    private static Modules.Option holograms;
    private static Modules.Option underwaterBlur;
    private static Modules.Option tabDamage;
    private static Modules.Option vignette;
    private static Modules.Option containerBackground;
    private static Modules.Option grass;
    private static Modules.Option players;
    private static Modules.Option lavaVisibility;
    private static Modules.Option fire;

    private static Modules.Option tridentFuntime;
    private static Modules.Option witherSpawn;
    private static Modules.Option endPortalOpen;
    private static Modules.Option musicDisc;
    private static Modules.Option funtimeEvents;
    private static Modules.Option expBottle;

    private static Modules.Option volume;
    private static Modules.Option lavaTransparency;

    private static double lastLavaAlpha = 1.0;
    private static boolean lastGrassRemoved;

    private static final ThreadLocal<Float> CURRENT_LAVA_ALPHA = ThreadLocal.withInitial(() -> 1.0f);

    private RemovalsFeature() {
    }

    public static void init() {
        module = Modules.implement("Removals");

        cameraShake = VisualRender.groupBool(module, "applyTo", "cameraShake", "Camera shake", true);
        rodOnScreen = VisualRender.groupBool(module, "applyTo", "rodOnScreen", "Fishing rod overlay", false);
        breakParticles = VisualRender.groupBool(module, "applyTo", "breakParticles", "Block breaking particles", false);
        scoreboard = VisualRender.groupBool(module, "applyTo", "scoreboard", "Scoreboard", false);
        cameraClip = VisualRender.groupBool(module, "applyTo", "cameraClip", "Camera collision", false);
        bossBar = VisualRender.groupBool(module, "applyTo", "bossBar", "Boss bar", false);
        totemBreak = VisualRender.groupBool(module, "applyTo", "totemBreak", "Totem pop", false);
        rain = VisualRender.groupBool(module, "applyTo", "rain", "Rain", false);
        shadows = VisualRender.groupBool(module, "applyTo", "shadows", "Shadows", false);
        smoke = VisualRender.groupBool(module, "applyTo", "smoke", "Smoke", false);
        arrowsInPlayer = VisualRender.groupBool(module, "applyTo", "arrowsInPlayer", "Arrows in players", false);
        healthEffect = VisualRender.groupBool(module, "applyTo", "healthEffect", "Health effect", false);
        badEffects = VisualRender.groupBool(module, "applyTo", "badEffects", "Negative effects", false);
        holograms = VisualRender.groupBool(module, "applyTo", "holograms", "Holograms", false);
        underwaterBlur = VisualRender.groupBool(module, "applyTo", "underwaterBlur", "Underwater blur", false);
        tabDamage = VisualRender.groupBool(module, "applyTo", "tabDamage", "Damage in tab list", false);
        vignette = VisualRender.groupBool(module, "applyTo", "vignette", "Vignette", false);
        containerBackground = VisualRender.groupBool(module, "applyTo", "containerBackground", "Container backgrounds", false);
        grass = VisualRender.groupBool(module, "applyTo", "grass", "Grass", false);
        players = VisualRender.groupBool(module, "applyTo", "players", "Players", false);
        lavaVisibility = VisualRender.groupBool(module, "applyTo", "lavaVisibility", "Lava fog", false);
        fire = VisualRender.groupBool(module, "applyTo", "fire", "Fire", true);

        VisualRender.group(module, "applyTo", "Remove",
            cameraShake, rodOnScreen, breakParticles, scoreboard, cameraClip, bossBar,
            totemBreak, rain, shadows, smoke, arrowsInPlayer, healthEffect,
            badEffects, holograms, underwaterBlur, tabDamage, vignette, containerBackground,
            grass, players, lavaVisibility, fire);

        tridentFuntime = VisualRender.groupBool(module, "reduceSound", "tridentFuntime", "FunTime trident", true);
        witherSpawn = VisualRender.groupBool(module, "reduceSound", "witherSpawn", "Wither spawn", false);
        endPortalOpen = VisualRender.groupBool(module, "reduceSound", "endPortalOpen", "End portal", false);
        musicDisc = VisualRender.groupBool(module, "reduceSound", "musicDisc", "Music discs", false);
        funtimeEvents = VisualRender.groupBool(module, "reduceSound", "funtimeEvents", "FunTime events", false);
        expBottle = VisualRender.groupBool(module, "reduceSound", "expBottle", "Bottle o' Enchanting", true);

        VisualRender.group(module, "reduceSound", "Reduce volume",
            tridentFuntime, witherSpawn, endPortalOpen, musicDisc, funtimeEvents, expBottle);

        volume = module.number("volume", "Volume", 0.5, 0.0, 1.0, 0.05);
        lavaTransparency = module.number("lavaTransparency", "Lava opacity", 1.0, 0.0, 1.0, 0.1);
    }

    public static boolean enabled() {
        return module != null && module.enabled();
    }

    private static boolean on(Modules.Option opt) {
        return enabled() && opt != null && opt.enabled();
    }

    public static void onTick(Minecraft mc) {
        double alpha = enabled() && lavaTransparency != null ? lavaTransparency.number() : 1.0;
        boolean skipGrass = grass();
        if (mc.level != null && mc.levelRenderer != null && (Math.abs(alpha - lastLavaAlpha) > 0.01 || skipGrass != lastGrassRemoved)) {
            lastLavaAlpha = alpha;
            lastGrassRemoved = skipGrass;
            mc.levelRenderer.allChanged();
        }
    }

    public static boolean cameraShake() { return on(cameraShake); }
    public static boolean rodOnScreen() { return on(rodOnScreen); }
    public static boolean breakParticles() { return on(breakParticles); }
    public static boolean scoreboard() { return on(scoreboard); }
    public static boolean cameraClip() { return on(cameraClip); }
    public static boolean bossBar() { return on(bossBar); }
    public static boolean totemBreak() { return on(totemBreak); }
    public static boolean rain() { return on(rain); }
    public static boolean shadows() { return on(shadows); }
    public static boolean smoke() { return on(smoke); }
    public static boolean arrowsInPlayer() { return on(arrowsInPlayer); }
    public static boolean healthEffect() { return on(healthEffect); }
    public static boolean badEffects() { return on(badEffects); }
    public static boolean holograms() { return on(holograms); }
    public static boolean underwaterBlur() { return on(underwaterBlur); }
    public static boolean tabDamage() { return on(tabDamage); }
    public static boolean vignette() { return on(vignette); }
    public static boolean containerBackground() { return on(containerBackground); }
    public static boolean grass() { return on(grass); }
    public static boolean players() { return on(players); }
    public static boolean lavaVisibility() { return on(lavaVisibility); }
    public static boolean fire() { return on(fire); }

    public static float lavaAlpha() {
        if (!enabled() || lavaTransparency == null) {
            return 1.0f;
        }
        return (float) Math.max(0.05, Math.min(1.0, lavaTransparency.number()));
    }

    public static boolean isTransparentLavaActive() {
        return enabled() && lavaTransparency != null && lavaTransparency.number() < 0.99;
    }

    public static void pushLiquidRender(FluidState fluidState) {
        CURRENT_LAVA_ALPHA.set(isTransparentLavaActive() && fluidState.is(FluidTags.LAVA) ? lavaAlpha() : 1.0f);
    }

    public static void popLiquidRender() {
        CURRENT_LAVA_ALPHA.set(1.0f);
    }

    public static float currentLiquidAlpha() {
        return CURRENT_LAVA_ALPHA.get();
    }

    public static boolean shouldSkipParticle(Particle particle) {
        if (!enabled()) {
            return false;
        }
        if (breakParticles() && particle instanceof TerrainParticle) {
            return true;
        }
        if (smoke()) {
            String simple = particle.getClass().getSimpleName();
            if (simple.contains("Smoke") || simple.contains("smoke")) {
                return true;
            }
        }
        return false;
    }

    public static boolean shouldSkipGrass(BlockState state) {
        if (!grass() || state == null) {
            return false;
        }
        Block block = state.getBlock();
        return block instanceof TallGrassBlock
            || block instanceof SeagrassBlock
            || block instanceof TallSeagrassBlock
            || block instanceof KelpBlock
            || block instanceof KelpPlantBlock
            || block instanceof ShortDryGrassBlock
            || block instanceof TallDryGrassBlock
            || block instanceof DoublePlantBlock
            || state.is(net.minecraft.world.level.block.Blocks.SHORT_GRASS)
            || state.is(net.minecraft.world.level.block.Blocks.FERN);
    }

    public static boolean shouldHideEntity(Entity entity) {
        if (!enabled() || entity == null) {
            return false;
        }
        Minecraft mc = Minecraft.getInstance();
        if (players() && entity instanceof Player && entity != mc.player) {
            return true;
        }
        return holograms() && entity instanceof ArmorStand stand && stand.isInvisible();
    }

    public static boolean shouldReduceSound(SoundInstance sound) {
        if (!enabled() || sound == null || sound.getIdentifier() == null) {
            return false;
        }
        String path = sound.getIdentifier().getPath();
        if (on(tridentFuntime) && (path.equals("block.beacon.deactivate")
            || path.equals("item.trident.return")
            || path.startsWith("item.trident.riptide")
            || path.equals("item.trident.throw"))) {
            return true;
        }
        if (on(witherSpawn) && path.equals("entity.wither.spawn")) {
            return true;
        }
        if (on(endPortalOpen) && path.equals("block.end_portal.spawn")) {
            return true;
        }
        if (on(musicDisc) && path.startsWith("music_disc.")) {
            return true;
        }
        if (on(funtimeEvents) && (path.equals("ui.toast.challenge_complete")
            || path.equals("entity.ender_dragon.death")
            || path.equals("block.respawn_anchor.charge"))) {
            return true;
        }
        if (on(expBottle) && (path.equals("entity.splash_potion.break")
            || path.equals("entity.experience_orb.pickup")
            || path.equals("entity.experience_bottle.throw"))) {
            return true;
        }
        return false;
    }

    public static float adjustedVolume(SoundInstance sound, float originalVolume) {
        if (!shouldReduceSound(sound)) {
            return originalVolume;
        }
        return originalVolume * (float) (volume != null ? volume.number() : 0.5);
    }
}
