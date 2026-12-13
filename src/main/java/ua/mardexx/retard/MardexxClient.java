package ua.mardexx.retard;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.DeathScreen;
import ua.mardexx.retard.player.PlayerFeatures;
import ua.mardexx.retard.friends.FriendFeatures;
import ua.mardexx.retard.ui.MardexxHud;
import ua.mardexx.retard.ui.MardexxScreen;

public final class MardexxClient implements ClientModInitializer {
    private static final Modules.Entry RESPAWN = Modules.implement("AutoRespawn");
    private static final Modules.Option DISABLE_AURA = RESPAWN.bool("disableAttackAura","Disable AttackAura",true);
    private static final Modules.Entry FAST_PLACE = Modules.implement("FastPlace");
    private static final Modules.Option DELAY = FAST_PLACE.number("delay","Delay",1,0,4,1);
    private static final Modules.Entry FULL_BRIGHT = Modules.implement("FullBright");
    private static final Modules.Option BRIGHTNESS = FULL_BRIGHT.number("brightness","Brightness",5,1,15,0.1);
    private static final Modules.Entry JUMP = Modules.implement("NoJumpDelay");
    private static final Modules.Entry ASPECT = Modules.implement("AspectRatio");
    private static final Modules.Option RATIO = ASPECT.choice("ratio","Aspect ratio","Custom","16:9","16:10","21:9","4:3","Custom");
    private static final Modules.Option WIDTH = ASPECT.number("value","Value",1,0.5,2,0.01)
            .visibleWhen(() -> RATIO.value().equals("Custom"));

    @Override public void onInitializeClient() {
        ua.mardexx.retard.misc.HitSound.init();
        Modules.implement("ClickGui");
        Modules.implement("Interface");
        PlayerFeatures.init();
        FriendFeatures.init();
        ua.mardexx.retard.combat.AttackAura.init();
        ua.mardexx.retard.combat.AutoSwap.init();
        ua.mardexx.retard.combat.AutoTotem.init();
        ua.mardexx.retard.combat.AimBot.init();
        ua.mardexx.retard.combat.CombatModules.init();
        ua.mardexx.retard.combat.CombatAutomation.init();
        ua.mardexx.retard.player.FuntimeHelper.init();
        ua.mardexx.retard.player.HolyWorldHelper.init();
        MardexxHud.init();
        ua.mardexx.retard.visual.Visuals.init();
        ua.mardexx.retard.misc.MiscModules.init();
        ua.mardexx.retard.misc.MiscAutomation.init();
        ua.mardexx.retard.misc.MiscHelpers.init();
        ua.mardexx.retard.movement.MovementModules.init();
        ua.mardexx.retard.commands.ClientCommands.init();
        ua.mardexx.retard.commands.ClientCommandsHud.init();
        Modules.load();
        ua.mardexx.retard.misc.DiscordActivity.init();
        ua.mardexx.retard.ui.StartupNotice.register();
        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            if (RESPAWN.enabled() && mc.screen instanceof DeathScreen && mc.player != null &&
                    mc.player.isDeadOrDying() && !mc.level.getLevelData().isHardcore()) {
                if (DISABLE_AURA.enabled() && Modules.get("AttackAura").enabled()) Modules.get("AttackAura").toggle();
                mc.player.respawn();
                mc.setScreen(null);
            }
        });
    }
    public static boolean press(int code) {
        var mc = Minecraft.getInstance();
        if (code < 0 || mc.screen != null || mc.player == null || !mc.isWindowActive()) return false;
        FriendFeatures.onPress(mc,code);
        ua.mardexx.retard.combat.ElytraTarget.onPress(mc,code);
        boolean menu = Modules.get("ClickGui").bind() == code;
        for (var entry : Modules.all()) {
            if (!entry.implemented()) continue;
            if (entry.bind() == code) entry.toggle();
            for (var opt : entry.allOptions()) {
                if (opt.isBoolean() && opt.bind() == code) opt.next(1);
            }
        }
        return menu;
    }
    public static boolean input(int code,int action) {
        var mc=Minecraft.getInstance();
        if(mc.screen instanceof ua.mardexx.retard.ui.AutoSwapScreen radial && code==ua.mardexx.retard.combat.AutoSwap.key()) {
            if(action==org.lwjgl.glfw.GLFW.GLFW_RELEASE)radial.released();return true;
        }
        if(mc.isWindowActive() && ua.mardexx.retard.combat.AutoSwap.input(mc,code,action))return true;
        if(mc.isWindowActive() && ua.mardexx.retard.combat.CombatAutomation.onInput(mc,code,action))return true;
        if(mc.isWindowActive() && ua.mardexx.retard.player.FuntimeHelper.input(mc,code,action))return true;
        if(mc.isWindowActive() && ua.mardexx.retard.player.HolyWorldHelper.input(mc,code,action))return true;
        if(mc.isWindowActive() && ua.mardexx.retard.player.PlayerCombatHelpers.onInput(mc,code,action))return true;
        if(mc.isWindowActive() && ua.mardexx.retard.misc.MiscModules.onInput(mc,code,action))return true;
        if(mc.isWindowActive() && ua.mardexx.retard.misc.MiscHelpers.onInput(mc,code,action))return true;
        if(mc.isWindowActive() && ua.mardexx.retard.commands.ClientCommands.onInput(mc,code,action))return true;
        return action==org.lwjgl.glfw.GLFW.GLFW_PRESS && press(code);
    }
    public static void openMenu() {
        var mc = Minecraft.getInstance();
        if (mc.player != null && !(mc.screen instanceof MardexxScreen)) mc.setScreen(new MardexxScreen());
    }
    public static int useDelay(int vanilla) { return FAST_PLACE.enabled() ? (int)DELAY.number() : vanilla; }
    public static boolean noJumpDelay() { return JUMP.enabled(); }
    public static float vision(float vanilla) {
        if (ua.mardexx.retard.movement.FreeCameraFeature.increaseBrightness()) return 1.0f;
        return FULL_BRIGHT.enabled() ? (float)(BRIGHTNESS.number()/10) : vanilla;
    }
    public static float aspect(float original) {
        if (!ASPECT.enabled()) return original;
        return switch (RATIO.value()) {
            case "16:9" -> 16f/9;
            case "16:10" -> 16f/10;
            case "21:9" -> 43f/18;
            case "4:3" -> 4f/3;
            default -> (float)(original/WIDTH.number());
        };
    }
}
