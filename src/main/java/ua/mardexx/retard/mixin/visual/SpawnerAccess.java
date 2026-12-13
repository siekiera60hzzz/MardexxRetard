package ua.mardexx.retard.mixin.visual;

import net.minecraft.world.level.BaseSpawner;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(BaseSpawner.class)
public interface SpawnerAccess {
    @Accessor("spawnDelay") int mardexx$spawnDelay();
}
