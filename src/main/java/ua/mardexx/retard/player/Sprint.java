package ua.mardexx.retard.player;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import ua.mardexx.retard.Modules;

/** Original Sprint settings; activation follows vanilla forward-movement checks. */
public final class Sprint {
    private static final Modules.Entry MODULE=Modules.implement("Sprint");
    private static final Modules.Option KEEP=MODULE.bool("keepSprint","Keep on hit",false);
    private static final Modules.Option HUNGER=MODULE.bool("ignoreHunger","Ignore hunger",false);
    private static final Modules.Option ITEM=MODULE.bool("ignoreItemSlowness","Ignore item slowdown",false);
    public static void init() {}
    public static boolean enabled(){return MODULE.enabled();}
    public static boolean ignoreHunger(){return enabled() && HUNGER.enabled();}
    public static boolean ignoreItem(){return enabled() && ITEM.enabled();}
    // Aura attacks retain vanilla slowdown so movement agrees with server-side physics.
    public static boolean keep(Player player){return player==Minecraft.getInstance().player && enabled() && KEEP.enabled()
            && !ua.mardexx.retard.combat.AttackAura.automatedAttack();}
    private Sprint() {}
}
