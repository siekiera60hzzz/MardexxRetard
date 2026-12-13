package ua.mardexx.retard.friends;

import java.nio.file.Path;
import java.util.function.Predicate;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.phys.AABB;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.ui.FriendNotice;

public final class FriendFeatures {
    private static final Modules.Entry CLICK = Modules.implement("ClickFriend");
    private static final Modules.Option KEY = CLICK.key("interactionKey", "Interact key", -1);
    private static final Modules.Option DISTANCE = CLICK.number("maxInteractionDistance",
            "Max interaction distance", 6, 4, 50, 1);
    private static final Modules.Entry PROTECT = Modules.implement("NoFriendDamage");
    private static FriendList friends;

    public static void init() {
        Path file = FabricLoader.getInstance().getConfigDir().resolve("mardexx-friends.json");
        friends = FriendList.load(file);
        FriendNotice.init();
        AttackEntityCallback.EVENT.register((player, level, hand, target, hit) ->
                level.isClientSide() && blocks(target) ? InteractionResult.FAIL : InteractionResult.PASS);
    }

    public static boolean isFriend(String name) {
        return friends != null && friends.contains(name);
    }

    public static java.util.Set<String> friendNames() {
        return friends != null ? friends.names() : java.util.Set.of();
    }

    public static String friendCreated(String name) {
        return friends != null ? friends.created(name) : "";
    }

    public static boolean addFriend(String name) {
        return friends != null && !friends.contains(name) && friends.change(name, true);
    }

    public static boolean removeFriend(String name) {
        return friends != null && friends.contains(name) && friends.change(name, false);
    }

    public static boolean clearFriends() {
        return friends != null && friends.clear();
    }

    public static boolean blocks(Entity entity) {
        return PROTECT.enabled() && entity instanceof Player player && isFriend(player.getGameProfile().name());
    }

    public static Predicate<Entity> filter(Predicate<Entity> vanilla) {
        return PROTECT.enabled() ? vanilla.and(entity -> !blocks(entity)) : vanilla;
    }

    public static void onPress(Minecraft mc, int key) {
        if (!CLICK.enabled() || key < 0 || key != (int)KEY.number() || mc.player == null || mc.level == null || mc.screen != null) return;
        double range = DISTANCE.number();
        var eye = mc.player.getEyePosition();
        var delta = mc.player.getViewVector(1).scale(range);
        // The original requests the entity-only ray. An intervening entity still wins.
        var hit = ProjectileUtil.getEntityHitResult(mc.player, eye, eye.add(delta),
                new AABB(eye, eye).expandTowards(delta).inflate(1), EntitySelector.CAN_BE_PICKED, range * range);
        if (hit == null || !(hit.getEntity() instanceof AbstractClientPlayer target)) return;
        String name = target.getGameProfile().name();
        boolean adding = !friends.contains(name);
        if (!friends.change(name, adding)) {
            mc.gui.getChat().addMessage(Component.translatable("mardexx.friends.save_failed").withStyle(ChatFormatting.RED));
            return;
        }
        target.setGlowingTag(adding);
        var styledName = Component.literal(name).withStyle(adding ? ChatFormatting.GREEN : ChatFormatting.RED, ChatFormatting.BOLD);
        var message = Component.translatable(adding ? "mardexx.friends.added" : "mardexx.friends.removed", styledName)
                .withStyle(ChatFormatting.GRAY);
        mc.gui.getChat().addMessage(Component.literal("[ClickFriend] ").withStyle(ChatFormatting.GRAY).append(message));
        FriendNotice.show(target.getSkin(), message);
    }

    private FriendFeatures() {}
}
