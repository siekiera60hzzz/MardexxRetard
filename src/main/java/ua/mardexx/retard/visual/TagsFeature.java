package ua.mardexx.retard.visual;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.friends.FriendFeatures;
import ua.mardexx.retard.ui.VisualUi;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/**
 * Tags: 1.16.5-faithful projected entity nametags matching Tags.java layout, colors, 0.5x armor row,
 * Pr/Sh/Un/Th/Kn enchant labels, held-item text rows below box, potion timers, and dormant tags.
 */
public final class TagsFeature {
    private record LastPos(String name, AABB box, float hp, List<ItemStack> gear, long seenMs) {
    }

    private static Modules.Entry module;

    private static Modules.Option players;
    private static Modules.Option monsters;
    private static Modules.Option animals;
    private static Modules.Option friends;
    private static Modules.Option self;
    private static Modules.Option villagers;
    private static Modules.Option naked;
    private static Modules.Option items;

    private static Modules.Option showLastPosition;
    private static Modules.Option displayTime;
    private static Modules.Option markSphereTalismanOrb;
    private static Modules.Option showArmor;
    private static Modules.Option showEnchantments;
    private static Modules.Option displayName;
    private static Modules.Option showHeldItems;
    private static Modules.Option showPotions;
    private static Modules.Option biggerTextForDonatItems;

    private static final Map<UUID, LastPos> LAST_POSITIONS = new HashMap<>();

    private TagsFeature() {
    }

    public static void init() {
        module = Modules.implement("Tags");

        players = VisualRender.groupBool(module, "show", "players", "Players", true);
        monsters = VisualRender.groupBool(module, "show", "monsters", "Monsters", false);
        animals = VisualRender.groupBool(module, "show", "animals", "Animals", false);
        friends = VisualRender.groupBool(module, "show", "friends", "Friends", true);
        self = VisualRender.groupBool(module, "show", "self", "Self", true);
        villagers = VisualRender.groupBool(module, "show", "villagers", "Villagers", false);
        naked = VisualRender.groupBool(module, "show", "naked", "Unarmored", true);
        items = VisualRender.groupBool(module, "show", "items", "Items", false);
        VisualRender.group(module, "show", "Show",
            players, monsters, animals, friends, self, villagers, naked, items);

        showLastPosition = module.bool("showLastPosition", "Show last position", false);
        displayTime = module.number("displayTime", "Display duration", 3.0, 2.0, 10.0, 1.0)
            .visibleWhen(() -> showLastPosition.enabled());
        markSphereTalismanOrb = module.bool("markSphereTalismanOrb", "Mark Sphere/Talisman/Orb", true);
        showArmor = module.bool("showArmor", "Show armor", true);
        showEnchantments = module.bool("showEnchantments", "Show enchantments", false)
            .visibleWhen(() -> showArmor.enabled());
        displayName = module.bool("displayName", "Show item display name", true);
        showHeldItems = module.bool("showHeldItems", "Show held items", false);
        showPotions = module.bool("showPotions", "Show potions", false);
        biggerTextForDonatItems = module.bool("biggerTextForDonatItems", "Larger text for premium items", true);
    }

    public static boolean enabled() {
        return module != null && module.enabled();
    }

    public static boolean hidesVanillaNameTag(Entity entity) {
        return enabled() && entity != null && matchesEntity(Minecraft.getInstance(), entity);
    }

    public static boolean matchesEntity(Minecraft mc, Entity entity) {
        if (!enabled() || mc.player == null || entity == null || !entity.isAlive()) {
            return false;
        }
        boolean firstPerson = mc.options.getCameraType().isFirstPerson() && !ThirdPersonFeature.enabled();
        if (entity instanceof Player p) {
            if (p == mc.player) {
                return self.enabled() && !firstPerson;
            }
            if (FriendFeatures.isFriend(p.getScoreboardName())) {
                return friends.enabled();
            }
            if (!players.enabled()) {
                return false;
            }
            return naked.enabled() || !VisualRender.isNaked(p);
        }
        if (entity instanceof Monster) {
            return monsters.enabled();
        }
        if (entity instanceof Villager) {
            return villagers.enabled();
        }
        if (entity instanceof Animal) {
            return animals.enabled();
        }
        if (entity instanceof ItemEntity) {
            return items.enabled();
        }
        return false;
    }

    public static void onTick(Minecraft mc) {
        if (!enabled() || mc.level == null || mc.player == null || !showLastPosition.enabled()) {
            LAST_POSITIONS.clear();
            return;
        }
        long now = Util.getMillis();
        long maxAgeMs = (long) (displayTime.number() * 1000.0);
        for (Player p : mc.level.players()) {
            if (p == mc.player || !matchesEntity(mc, p)) {
                continue;
            }
            List<ItemStack> gear = collectGear(p);
            LAST_POSITIONS.put(p.getUUID(), new LastPos(p.getScoreboardName(), p.getBoundingBox(), p.getHealth() + p.getAbsorptionAmount(), gear, now));
        }
        Iterator<Map.Entry<UUID, LastPos>> it = LAST_POSITIONS.entrySet().iterator();
        while (it.hasNext()) {
            if (now - it.next().getValue().seenMs() > maxAgeMs) {
                it.remove();
            }
        }
    }

    public static void renderHud(GuiGraphics g, float partialTick) {
        Minecraft mc = Minecraft.getInstance();
        if (!enabled() || mc.level == null || mc.player == null || mc.options.hideGui) {
            return;
        }
        float scale = 2.0f / Math.max(1, mc.getWindow().getGuiScale());
        int sw = Math.max(1, Math.round(g.guiWidth() / scale));
        int sh = Math.max(1, Math.round(g.guiHeight() / scale));
        Vec3 cam = VisualRender.cameraPos(mc);
        Matrix4f projView = VisualRender.createProjViewMatrix(mc, partialTick);
        if (projView == null) {
            return;
        }

        g.pose().pushMatrix();
        g.pose().scale(scale, scale);
        try {
            for (Entity entity : mc.level.entitiesForRendering()) {
                if (!matchesEntity(mc, entity)) {
                    continue;
                }
                AABB box = VisualRender.interpolatedBox(entity, partialTick).inflate(0.05);
                VisualRender.Box2D rect = VisualRender.projectBox(box, cam, projView, sw, sh);
                if (rect == null) {
                    continue;
                }
                if (entity instanceof ItemEntity itemEntity) {
                    renderItemTag(g, itemEntity, rect.centerX(), rect.minY());
                } else if (entity instanceof LivingEntity living) {
                    renderLivingTag(g, living, rect.minX(), rect.minY(), rect.maxX(), rect.maxY(), 1.0f, false);
                }
            }

            if (showLastPosition.enabled() && !LAST_POSITIONS.isEmpty()) {
                long now = Util.getMillis();
                long maxAgeMs = Math.max(1000L, (long) (displayTime.number() * 1000.0));
                for (Map.Entry<UUID, LastPos> entry : LAST_POSITIONS.entrySet()) {
                    if (mc.level.getPlayerByUUID(entry.getKey()) != null) {
                        continue;
                    }
                    LastPos lp = entry.getValue();
                    VisualRender.Box2D rect = VisualRender.projectBox(lp.box(), cam, projView, sw, sh);
                    if (rect == null) {
                        continue;
                    }
                    float fade = Mth.clamp(1.0f - (now - lp.seenMs()) / (float) maxAgeMs, 0.0f, 1.0f);
                    if (fade <= 0.05f) {
                        continue;
                    }
                    renderDormantTag(g, lp, rect.centerX(), rect.minY(), fade);
                }
            }
        } finally {
            g.pose().popMatrix();
        }
    }

    private static void renderItemTag(GuiGraphics g, ItemEntity item, float centerX, float topY) {
        ItemStack stack = item.getItem();
        if (stack.isEmpty()) {
            return;
        }
        boolean showCustom = displayName.enabled();
        boolean donat = isDonatItem(stack) && showCustom && biggerTextForDonatItems.enabled();
        String name = (showCustom || !stack.has(DataComponents.CUSTOM_NAME))
            ? stack.getHoverName().getString()
            : BuiltInRegistries.ITEM.getKey(stack.getItem()).getPath();
        if (showCustom && stack.getCount() > 1) {
            name += " x" + stack.getCount();
        }
        int fontPx = donat ? 30 : 14;
        float barH = donat ? 20.0f : 10.0f;
        float textW = VisualUi.textWidth(VisualUi.Font.MEDIUM, fontPx, name);
        float left = centerX - textW * 0.5f;
        float y = topY - 15.0f;
        VisualUi.fillRect(g, left - 1.5f, y, textW + 3.0f, barH, 0x64000000);
        int txtCol = donat ? 0xC8FFCC44 : 0xC8FFFFFF;
        VisualUi.drawText(g, VisualUi.Font.MEDIUM, fontPx, name, left, y + (donat ? 2.0f : 1.0f), txtCol);
    }

    private static void renderDormantTag(GuiGraphics g, LastPos lp, float centerX, float topY, float fade) {
        int bgCol = VisualUi.withAlpha(0xFF000000, (int) (fade * 100.0f));
        String full = lp.name() + " [" + (int) lp.hp() + "] [DORMANT]";
        int fontPx = 14;
        float w = VisualUi.textWidth(VisualUi.Font.MEDIUM, fontPx, full);
        float left = centerX - w * 0.5f;
        float y = topY - 15.0f;
        VisualUi.fillRect(g, left - 1.5f, y, w + 3.0f, 10.0f, bgCol);
        int textAlpha = (int) (fade * 200.0f);
        float cx = left;
        VisualUi.drawText(g, VisualUi.Font.MEDIUM, fontPx, lp.name(), cx, y + 1.0f, VisualUi.withAlpha(0xFFFFFFFF, textAlpha));
        cx += VisualUi.textWidth(VisualUi.Font.MEDIUM, fontPx, lp.name());
        VisualUi.drawText(g, VisualUi.Font.MEDIUM, fontPx, " [" + (int) lp.hp() + "]", cx, y + 1.0f, VisualUi.withAlpha(0xFFFF5555, textAlpha));
        cx += VisualUi.textWidth(VisualUi.Font.MEDIUM, fontPx, " [" + (int) lp.hp() + "]");
        VisualUi.drawText(g, VisualUi.Font.MEDIUM, fontPx, " [DORMANT]", cx, y + 1.0f, VisualUi.withAlpha(0xFFFF5555, textAlpha));
    }

    private static void renderLivingTag(GuiGraphics g, LivingEntity living, float left, float top, float right, float bottom, float fade, boolean dormant) {
        boolean isFriend = living instanceof Player p && FriendFeatures.isFriend(p.getScoreboardName());
        boolean masked = living instanceof Player p && ua.mardexx.retard.misc.MiscHelpers.isProtectedName(p.getScoreboardName());
        Component baseComp = masked
            ? Component.literal("Protected")
            : (living instanceof Player p ? p.getDisplayName() : living.getName());
        if (baseComp == null || baseComp.getString().isBlank()) {
            baseComp = living.getName();
        }
        int hp = (int) (ua.mardexx.retard.misc.MiscModules.resolveHealth(living) + living.getAbsorptionAmount());
        String hpPart = " [" + hp + "]";
        String friendPart = isFriend ? " [F]" : "";
        String orbPart = markSphereTalismanOrb.enabled() ? detectSphereOrTalisman(living) : "";
        String dormantPart = dormant ? " [DORMANT]" : "";

        int fontPx = 14;
        float baseW = VisualUi.textWidth(VisualUi.Font.MEDIUM, fontPx, baseComp);
        float suffixW = VisualUi.textWidth(VisualUi.Font.MEDIUM, fontPx, hpPart + friendPart + orbPart + dormantPart);
        float textW = baseW + suffixW;
        float centerX = left + (right - left) * 0.5f;
        float startX = centerX - textW * 0.5f;
        float tagY = top - 15.0f;
        float barH = 10.0f;

        int bgColor = VisualUi.withAlpha(isFriend ? 0xFF008000 : 0xFF000000, (int) (fade * 100.0f));
        VisualUi.fillRect(g, startX - 1.5f, tagY, textW + 3.0f, barH, bgColor);

        int txtAlpha = (int) (fade * 200.0f);
        float cx = startX;
        VisualUi.drawText(g, VisualUi.Font.MEDIUM, fontPx, baseComp, cx, tagY + 1.0f, VisualUi.withAlpha(0xFFFFFFFF, txtAlpha));
        cx += baseW;
        VisualUi.drawText(g, VisualUi.Font.MEDIUM, fontPx, hpPart, cx, tagY + 1.0f, VisualUi.withAlpha(0xFFFF5555, txtAlpha));
        cx += VisualUi.textWidth(VisualUi.Font.MEDIUM, fontPx, hpPart);
        if (!friendPart.isEmpty()) {
            VisualUi.drawText(g, VisualUi.Font.MEDIUM, fontPx, friendPart, cx, tagY + 1.0f, VisualUi.withAlpha(0xFF55FF55, txtAlpha));
            cx += VisualUi.textWidth(VisualUi.Font.MEDIUM, fontPx, friendPart);
        }
        if (!orbPart.isEmpty()) {
            VisualUi.drawText(g, VisualUi.Font.MEDIUM, fontPx, orbPart, cx, tagY + 1.0f, VisualUi.withAlpha(0xFFFF5555, txtAlpha));
            cx += VisualUi.textWidth(VisualUi.Font.MEDIUM, fontPx, orbPart);
        }
        if (!dormantPart.isEmpty()) {
            VisualUi.drawText(g, VisualUi.Font.MEDIUM, fontPx, dormantPart, cx, tagY + 1.0f, VisualUi.withAlpha(0xFFFF5555, txtAlpha));
        }

        // Armor + hand slots row (0.5x scale, 10px stride at top - 25.0f) matches Tags.java L457-511
        if (living instanceof Player && showArmor.enabled()) {
            List<ItemStack> gear = collectGear(living);
            if (!gear.isEmpty()) {
                float totalGearHalfW = gear.size() * 9.0f * 0.5f;
                float gx = centerX - totalGearHalfW;
                for (ItemStack st : gear) {
                    if (showEnchantments.enabled()) {
                        drawCompactEnchants(g, st, gx + 4.0f, top - 32.0f, (int) (fade * 255.0f));
                    }
                    g.pose().pushMatrix();
                    g.pose().translate(gx, top - 25.0f);
                    g.pose().scale(0.5f, 0.5f);
                    g.renderFakeItem(st, 0, 0);
                    g.renderItemDecorations(Minecraft.getInstance().font, st, 0, 0);
                    g.pose().popMatrix();
                    gx += 10.0f;
                }
            }
        }

        // Held item name pills below entity box (Tags.java L390-411)
        float extraY = bottom + 3.0f;
        if (living instanceof Player && showHeldItems.enabled()) {
            for (ItemStack handStack : new ItemStack[]{living.getMainHandItem(), living.getOffhandItem()}) {
                if (handStack.isEmpty()) continue;
                String itemName = (displayName.enabled() || !handStack.has(DataComponents.CUSTOM_NAME))
                    ? handStack.getHoverName().getString()
                    : BuiltInRegistries.ITEM.getKey(handStack.getItem()).getPath();
                if (displayName.enabled() && handStack.getCount() > 1) {
                    itemName += " x" + handStack.getCount();
                }
                float iw = VisualUi.textWidth(VisualUi.Font.MEDIUM, fontPx, itemName);
                float ix = centerX - iw * 0.5f;
                VisualUi.fillRect(g, ix - 1.0f, extraY, iw + 3.0f, 10.0f, bgColor);
                VisualUi.drawText(g, VisualUi.Font.MEDIUM, fontPx, itemName, ix - 0.5f, extraY + 1.0f, VisualUi.withAlpha(0xFFFFFFFF, txtAlpha));
                extraY += 11.0f;
            }
        }

        // Potion effects below held items (Tags.java L413-453)
        if (living instanceof Player && showPotions.enabled()) {
            for (MobEffectInstance eff : living.getActiveEffects()) {
                if (eff.getDuration() < 20) continue;
                String eName = eff.getEffect().value().getDisplayName().getString();
                int amp = eff.getAmplifier() + 1;
                int secs = Math.max(0, eff.getDuration() / 20);
                String timeStr = String.format("%d:%02d", secs / 60, secs % 60);
                String line = eName + (amp > 1 ? " " + amp : "") + " " + timeStr;
                int potColor = 0xFFFFFFFF;
                if (eff.getEffect().equals(MobEffects.STRENGTH)) {
                    potColor = 0xFFAA0000;
                } else if (eff.getEffect().equals(MobEffects.SPEED)) {
                    potColor = 0xFF00FFFF;
                } else if (eff.getEffect().equals(MobEffects.FIRE_RESISTANCE)) {
                    potColor = 0xFFFFA500;
                }
                VisualUi.drawCenteredText(g, VisualUi.Font.MEDIUM, 10, line, centerX, extraY + 1.0f, VisualUi.withAlpha(potColor, (int) (fade * 255.0f)));
                extraY += 6.0f;
            }
        }
    }

    private static List<ItemStack> collectGear(LivingEntity living) {
        List<ItemStack> gear = new ArrayList<>(6);
        for (EquipmentSlot slot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET, EquipmentSlot.MAINHAND, EquipmentSlot.OFFHAND}) {
            ItemStack st = living.getItemBySlot(slot);
            if (!st.isEmpty()) {
                gear.add(st);
            }
        }
        return gear;
    }

    private static void drawCompactEnchants(GuiGraphics g, ItemStack stack, float cx, float baseY, int alpha) {
        ItemEnchantments itemEnchants = stack.get(DataComponents.ENCHANTMENTS);
        if (itemEnchants == null || itemEnchants.isEmpty()) {
            return;
        }
        int row = 0;
        for (var entry : itemEnchants.entrySet()) {
            if (row >= 4) break;
            Identifier id = entry.getKey().unwrapKey().map(k -> k.identifier()).orElse(null);
            if (id == null) continue;
            String txt = shortEnchant(id.getPath()) + entry.getIntValue();
            VisualUi.drawCenteredText(g, VisualUi.Font.MEDIUM, 10, txt, cx, baseY - row * 7.0f, VisualUi.withAlpha(0xFFFFFFFF, alpha));
            row++;
        }
    }

    private static String shortEnchant(String path) {
        return switch (path) {
            case "protection" -> "Pr";
            case "thorns" -> "Th";
            case "unbreaking" -> "Un";
            case "sharpness" -> "Sh";
            case "knockback" -> "Kn";
            case "fire_aspect" -> "Fi";
            case "efficiency" -> "Ef";
            case "power" -> "Po";
            case "mending" -> "Me";
            case "feather_falling" -> "Ff";
            case "depth_strider" -> "Ds";
            default -> path.substring(0, Math.min(2, path.length())).toUpperCase(Locale.ROOT);
        };
    }

    private static boolean isDonatItem(ItemStack stack) {
        return !stack.isEmpty() && (stack.has(DataComponents.CUSTOM_NAME) || stack.is(Items.PLAYER_HEAD) || stack.is(Items.TOTEM_OF_UNDYING));
    }

    private static String detectSphereOrTalisman(LivingEntity entity) {
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            ItemStack st = entity.getItemBySlot(slot);
            if (st.isEmpty()) continue;
            String custom = st.has(DataComponents.CUSTOM_NAME) ? st.getHoverName().getString().toLowerCase(Locale.ROOT) : "";
            if (custom.contains("сфер") || custom.contains("sphere")) {
                return " [SPHERE]";
            }
            if (custom.contains("талис") || custom.contains("talisman")) {
                return " [TALISMAN]";
            }
            if (custom.contains("шар") || custom.contains("orb")) {
                return " [ORB]";
            }
            if (slot == EquipmentSlot.OFFHAND && st.is(Items.PLAYER_HEAD)) {
                return " [SPHERE]";
            }
        }
        return "";
    }
}
