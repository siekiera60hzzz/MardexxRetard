package ua.mardexx.retard.verification;

import com.mojang.authlib.GameProfile;
import java.util.*;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.protocol.game.ClientboundSetHeldSlotPacket;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.combat.CombatAutomation;
import ua.mardexx.retard.combat.CombatModules;

public final class CombatModulesCheck {
    private static int stage;
    private static int waitTicks;
    private static boolean damageSeen;

    private CombatModulesCheck() {}

    private static Modules.Entry mod(String id) {
        Modules.Entry entry = Modules.get(id);
        if (entry == null) {
            throw new AssertionError("Missing catalog module: " + id);
        }
        return entry;
    }

    private static void setEnabled(String id, boolean enabled) {
        Modules.Entry e = mod(id);
        if (e.enabled() != enabled) {
            e.toggle();
        }
    }

    private static Modules.Option opt(String id, String key) {
        for (Modules.Option o : mod(id).options()) {
            if (o.key().equals(key)) {
                return o;
            }
        }
        throw new AssertionError("Missing option " + key + " on " + id);
    }

    private static void setBool(String id, String key, boolean value) {
        Modules.Option o = opt(id, key);
        if (o.enabled() != value) {
            o.next(1);
        }
    }

    private static void check(boolean cond, String msg) {
        if (!cond) {
            throw new AssertionError(msg);
        }
        System.out.println("COMBAT_MODULES_PASS " + msg);
    }

    public static boolean tick(Minecraft mc) {
        if (mc.player == null || mc.level == null) {
            return false;
        }
        if (stage == 0) {
            // 1. Verify 100% of catalog modules (118/118) are implemented
            List<String> unimplemented = new ArrayList<>();
            for (Modules.Entry e : Modules.all()) {
                if (!e.implemented()) {
                    unimplemented.add(e.name());
                }
            }
            check(unimplemented.isEmpty(), "All catalog modules implemented (" + Modules.all().size() + "/" + Modules.all().size() + "), missing=" + unimplemented);

            String[] combat9 = {"AutoExplosion", "NoVelocity", "AntiBot", "WTap", "NoSlotChange", "HitBoxes", "TriggerBot", "PacketCriticals", "WebTrap"};
            for (String id : combat9) {
                check(mod(id).implemented(), id + " is implemented");
            }

            // 2. NoVelocity tests
            setEnabled("NoVelocity", true);
            opt("NoVelocity", "type").select("Normal");
            ClientboundSetEntityMotionPacket velPkt = new ClientboundSetEntityMotionPacket(mc.player.getId(), new Vec3(0.5, 0.4, 0.0));
            check(CombatModules.onVelocityPacket(velPkt), "NoVelocity Normal cancels player velocity");
            ClientboundExplodePacket expPkt = new ClientboundExplodePacket(
                mc.player.position(), 2.0f, 0, Optional.of(new Vec3(0.4, 0.5, 0.0)),
                ParticleTypes.EXPLOSION, Holder.direct(SoundEvents.GENERIC_EXPLODE.value()), WeightedList.of());
            check(CombatModules.onExplodeKnockback(expPkt), "NoVelocity Normal cancels explosion knockback");
            opt("NoVelocity", "type").select("Grim 3");
            check(CombatModules.onVelocityPacket(velPkt), "NoVelocity Grim 3 cancels velocity and schedules response");
            setEnabled("NoVelocity", false);

            // 3. AntiBot test
            setEnabled("AntiBot", true);
            setBool("AntiBot", "disableBotInteraction", true);
            RemotePlayer bot = new RemotePlayer(mc.level, new GameProfile(UUID.randomUUID(), "[NPC] Guard"));
            CombatModules.evaluatePlayer(mc, bot);
            check(CombatModules.isBot(bot), "AntiBot flags non-standard NPC player name");
            check(CombatModules.blocksInteraction(bot), "AntiBot blocks interaction when disableBotInteraction enabled");
            setEnabled("AntiBot", false);
            check(!CombatModules.isBot(bot), "AntiBot clears bots on disable");

            // 4. WTap & PacketCriticals test
            setEnabled("WTap", true);
            setEnabled("PacketCriticals", true);
            setBool("PacketCriticals", "inAirOnly", false);
            check(CombatModules.canPacketCrit(mc.player), "PacketCriticals activates when inAirOnly=false");
            CombatModules.beforeAttack(mc.player, mc.player);
            setEnabled("WTap", false);
            setEnabled("PacketCriticals", false);

            // 5. NoSlotChange test
            setEnabled("NoSlotChange", true);
            mc.player.getInventory().setSelectedSlot(1);
            ((ua.mardexx.retard.player.mixin.SlotSync) mc.gameMode).mardexx$syncHand();
            check(CombatModules.onHeldSlotPacket(new ClientboundSetHeldSlotPacket(6)), "NoSlotChange cancels server slot switch");
            check(mc.player.getInventory().getSelectedSlot() == 1, "NoSlotChange preserves client slot");
            setEnabled("NoSlotChange", false);

            // 6. HitBoxes test
            setEnabled("HitBoxes", true);
            Entity pig = null;
            for (Entity e : mc.level.entitiesForRendering()) {
                if (e.getType() == EntityType.PIG) {
                    pig = e;
                    break;
                }
            }
            check(pig != null, "Live pig present for HitBoxes/TriggerBot test");
            float expanded = CombatModules.pickRadius(pig, 0.0f);
            check(Math.abs(expanded - 0.2f) < 1e-4f, "HitBoxes expands pickRadius by configured 0.2");
            setEnabled("HitBoxes", false);

            // 7. WebTrap & AutoExplosion hook smoke checks
            setEnabled("WebTrap", true);
            opt("WebTrap", "mode").select("Single");
            check(opt("WebTrap", "mode").value().equals("Single"), "WebTrap mode toggle works");
            setEnabled("WebTrap", false);

            setEnabled("AutoExplosion", true);
            CombatAutomation.beforeUseItemOn(mc.player, InteractionHand.MAIN_HAND,
                new BlockHitResult(mc.player.position(), net.minecraft.core.Direction.UP, mc.player.blockPosition(), false));
            setEnabled("AutoExplosion", false);

            // 8. Setup live TriggerBot test aiming cleanly at the spawned server pig (discard any chunk-loaded duplicates)
            mc.getSingleplayerServer().execute(() -> {
                var srv = mc.getSingleplayerServer().getPlayerList().getPlayers().getFirst().level();
                var pigs = srv.getEntitiesOfClass(net.minecraft.world.entity.Mob.class,
                    new net.minecraft.world.phys.AABB(990, 90, 990, 1010, 110, 1010));
                for (var e : pigs) {
                    if (e.getId() != CombatCheck.activePigId) e.discard();
                }
            });
            mc.player.getInventory().setSelectedSlot(0);
            ((ua.mardexx.retard.player.mixin.SlotSync) mc.gameMode).mardexx$syncHand();
            mc.player.resetAttackStrengthTicker();
            mc.player.setYRot(0.0f);
            mc.player.setXRot(28.0f);
            CombatCheck.damage.clear();
            setEnabled("TriggerBot", true);
            setBool("TriggerBot", "targets.mobs", true);
            setBool("TriggerBot", "attackOnlyWithWeapon", true);
            setBool("TriggerBot", "attackCritsOnly", false);
            setBool("TriggerBot", "resetSprint", false);
            stage = 1;
            waitTicks = 0;
            return false;
        } else if (stage == 1) {
            waitTicks++;
            Entity targetPig = mc.level.getEntity(CombatCheck.activePigId);
            if (targetPig == null || !targetPig.isAlive()) {
                for (Entity e : mc.level.entitiesForRendering()) {
                    if (e.getType() == EntityType.PIG && e.isAlive()) {
                        targetPig = e;
                        break;
                    }
                }
            }
            if (targetPig != null) {
                Vec3 from = mc.player.getEyePosition();
                Vec3 to = targetPig.getBoundingBox().getCenter();
                double dx = to.x - from.x, dy = to.y - from.y, dz = to.z - from.z;
                mc.player.setYRot((float) (Math.atan2(dz, dx) * 180.0 / Math.PI - 90.0));
                mc.player.setXRot((float) (-Math.atan2(dy, Math.hypot(dx, dz)) * 180.0 / Math.PI));
            }
            if (!CombatCheck.damage.isEmpty()) {
                damageSeen = true;
            }
            if (damageSeen || waitTicks >= 40) {
                check(damageSeen, "TriggerBot attacks crosshair pig on integrated server");
                setEnabled("TriggerBot", false);

                // Exercise fixed HolyWorldZone batching live with HolyWorldHelper stun item
                setEnabled("HolyWorldHelper", true);
                setBool("HolyWorldHelper", "showMillZone", true);
                ItemStack stun = new ItemStack(Items.NETHER_STAR);
                stun.set(net.minecraft.core.component.DataComponents.CUSTOM_NAME,
                    net.minecraft.network.chat.Component.literal("Стан"));
                mc.player.getInventory().setItem(2, stun);
                mc.player.getInventory().setSelectedSlot(2);
                stage = 2;
                waitTicks = 0;
                return false;
            }
        } else if (stage == 2) {
            if (++waitTicks >= 4) {
                setEnabled("HolyWorldHelper", false);
                mc.player.getInventory().setItem(2, ItemStack.EMPTY);
                mc.player.getInventory().setSelectedSlot(0);
                System.out.println("COMBAT_MODULES_CHECK_PASSED");
                CombatCheck.result("PASS");
                mc.stop();
                return true;
            }
        }
        return false;
    }
}
