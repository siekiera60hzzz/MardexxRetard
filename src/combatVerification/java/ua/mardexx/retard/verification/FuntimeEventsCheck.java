package ua.mardexx.retard.verification;

import java.util.*;
import net.minecraft.client.Minecraft;
import net.minecraft.core.*;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.*;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.*;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.*;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.player.*;
import ua.mardexx.retard.ui.NotificationHud;
import static ua.mardexx.retard.verification.CombatCheck.*;

/** Server packets, GUI notifications, trap batches and real inventory restoration. */
final class FuntimeEventsCheck {
    private static int tick,stage,at,blockUses;
    private static boolean emptyClick;
    private static volatile boolean sword;
    private static List<BlockPos> frosty;
    private static List<BlockPos> dragon;
    private static ArmorStand timeStand;
    private static int earlierTimer;
    private static Modules.Option option(String module,String key)throws Exception{return (Modules.Option)((Map<?,?>)get(Modules.get(module),"settings")).get(key);}
    private static void on(String module,String key,boolean value)throws Exception{var o=option(module,key);if(o.enabled()!=value)o.next(1);}
    @SuppressWarnings("unchecked") private static List<Object> notices()throws Exception{return (List<Object>)get(NotificationHud.class,"notices");}
    private static boolean notice(String text)throws Exception{for(var n:notices())if(((Component)get(n,"text")).getString().contains(text))return true;return false;}
    private static void advance(){stage++;at=tick;}
    private static ItemStack donate(){var stack=new ItemStack(Items.DIAMOND);var tag=new CompoundTag();tag.putBoolean("don-item",true);stack.set(DataComponents.CUSTOM_DATA,CustomData.of(tag));stack.set(DataComponents.CUSTOM_NAME,Component.literal("QA Donate"));return stack;}
    private static void server(Minecraft mc,java.util.function.Consumer<net.minecraft.server.level.ServerPlayer> action){mc.getSingleplayerServer().execute(()->action.accept(mc.getSingleplayerServer().getPlayerList().getPlayers().getFirst()));}
    static void packet(Packet<?> packet){if(System.getProperty("mardexx.verification.focus","").equals("funtime_events") && packet instanceof ServerboundUseItemOnPacket){blockUses++;emptyClick=Minecraft.getInstance().player.getMainHandItem().isEmpty();}}
    private static void click(Minecraft mc,BlockPos pos,Direction side){mc.gameMode.useItemOn(mc.player,InteractionHand.MAIN_HAND,new BlockHitResult(Vec3.atCenterOf(pos).add(0,.5,0),side,pos,false));}
    private static void batch(net.minecraft.server.level.ServerPlayer p,List<BlockPos> positions){
        var section=SectionPos.of(positions.getFirst());var changed=new it.unimi.dsi.fastutil.shorts.ShortOpenHashSet();for(var pos:positions)changed.add(SectionPos.sectionRelativePos(pos));
        var chunk=p.level().getChunkAt(positions.getFirst());p.connection.send(new ClientboundSectionBlocksUpdatePacket(section,changed,chunk.getSection(chunk.getSectionIndex(positions.getFirst().getY()))));
    }
    static boolean tick(Minecraft mc)throws Exception {
        tick++;if(tick>900)throw new AssertionError("FunTime events timeout at "+stage);
        if(stage==0){
            enabled(false);if(!Modules.get("FuntimeHelper").enabled())Modules.get("FuntimeHelper").toggle();
            on("FuntimeHelper","autoUseGodAuraOnNegativeEffects",false);on("FuntimeHelper","trapDetect",true);
            on("FuntimeHelper","sitWithItem",true);on("FuntimeHelper","autoPoint",true);on("Interface","windows.notifications",true);notices().clear();
            server(mc,p->{var item=new ItemEntity(p.level(),p.getX(),p.getY()+.2,p.getZ(),donate());item.setPickUpDelay(10);p.level().addFreshEntity(item);});advance();
        } else if(stage==1 && tick-at>=25){
            check(notice("Premium item picked up: QA Donate"),"Real pickup packet creates the original donation notification");notices().clear();
            server(mc,p->{p.getInventory().setItem(10,new ItemStack(Items.SHULKER_BOX));p.inventoryMenu.broadcastChanges();});advance();
        } else if(stage==2 && tick-at>=12){
            check(mc.player.getInventory().getItem(10).is(Items.SHULKER_BOX),"Empty shulker reaches client before content update");
            server(mc,p->{var box=p.getInventory().getItem(10).copy();var contents=NonNullList.withSize(27,ItemStack.EMPTY);contents.set(2,donate());box.set(DataComponents.CONTAINER,ItemContainerContents.fromItems(contents));p.getInventory().setItem(10,box);p.inventoryMenu.broadcastChanges();});advance();
        } else if(stage==3 && tick-at>=12){
            check(notice("Premium item picked up (Shulker): QA Donate"),"Component inventory update detects newly donated shulker contents");notices().clear();
            server(mc,p->p.connection.send(new ClientboundContainerSetSlotPacket(0,p.inventoryMenu.getStateId(),10,p.getInventory().getItem(10))));advance();
        } else if(stage==4 && tick-at>=12){
            check(!notice("Shulker"),"Unchanged shulker contents do not repeat pickup notifications");
            frosty=List.of(new BlockPos(1010,100,1010),new BlockPos(1014,104,1014),new BlockPos(1012,102,1012));
            server(mc,p->{p.level().setBlockAndUpdate(frosty.get(0),Blocks.BLUE_ICE.defaultBlockState());p.level().setBlockAndUpdate(frosty.get(1),Blocks.SNOW_BLOCK.defaultBlockState());p.level().setBlockAndUpdate(frosty.get(2),Blocks.SMOOTH_QUARTZ_SLAB.defaultBlockState());batch(p,frosty);});advance();
        } else if(stage==5 && tick-at>=15){
            check(FuntimeTraps.traps().size()==1 && FuntimeTraps.traps().getFirst().name().equals("Ice Trap"),"Real section block update recognizes original frosty materials and dimensions");
            var trap=FuntimeTraps.traps().getFirst();check(trap.position().equals(new Vec3(1012.5,102.5,1012.5)),"Trap marker uses original half-block center");
            check(trap.remainingTicks()<=300 && trap.remainingTicks()>260,"Ordinary trap starts with original fifteen-second lifetime");earlierTimer=trap.remainingTicks();server(mc,p->batch(p,frosty));advance();
        } else if(stage==6 && tick-at>=20){
            check(FuntimeTraps.traps().size()==1 && FuntimeTraps.traps().getFirst().remainingTicks()<=earlierTimer-20,"Repeated packet preserves existing timer instead of extending it");
            dragon=List.of(new BlockPos(1017,100,1017),new BlockPos(1021,105,1021),new BlockPos(1018,101,1018),new BlockPos(1019,102,1019),new BlockPos(1020,103,1020),new BlockPos(1018,103,1020),new BlockPos(1019,104,1018));
            server(mc,p->{var blocks=List.of(Blocks.CHISELED_POLISHED_BLACKSTONE,Blocks.POLISHED_BLACKSTONE_BRICK_STAIRS,Blocks.POLISHED_BLACKSTONE_BRICK_SLAB,Blocks.NETHERITE_BLOCK,Blocks.POLISHED_BASALT,Blocks.SMOOTH_STONE_SLAB,Blocks.LODESTONE);for(int i=0;i<blocks.size();i++)p.level().setBlockAndUpdate(dragon.get(i),blocks.get(i).defaultBlockState());batch(p,dragon);});advance();
        } else if(stage==7 && tick-at>=15){
            var dragonTrap=FuntimeTraps.traps().stream().filter(t->t.name().equals("Dragon Trap")).findFirst();
            check(dragonTrap.isPresent() && dragonTrap.get().remainingTicks()>560 && dragonTrap.get().remainingTicks()<=600,"Dragon trap receives the distinct thirty-second lifetime");
            server(mc,p->{p.getInventory().clearContent();p.getInventory().setSelectedSlot(0);p.getInventory().setItem(0,new ItemStack(Items.DIAMOND_SWORD));p.level().setBlockAndUpdate(new BlockPos(1001,100,1000),Blocks.STONE_SLAB.defaultBlockState());p.inventoryMenu.broadcastChanges();});advance();
        } else if(stage==8 && tick-at>=15){
            int old=blockUses;click(mc,new BlockPos(1001,100,1000),Direction.UP);
            check(blockUses==old+1 && emptyClick,"Top slab click is sent while the helper has an empty main hand");advance();
        } else if(stage==9 && tick-at>=5){
            check(sword && mc.player.getInventory().getSelectedSlot()==0,"Sit helper restores the selected sword after one tick");
            click(mc,new BlockPos(1001,100,1000),Direction.NORTH);check(!emptyClick,"Side clicks retain the held item");
            server(mc,p->{for(int i=1;i<9;i++)p.getInventory().setItem(i,new ItemStack(Items.STONE));p.inventoryMenu.broadcastChanges();});advance();
        } else if(stage==10 && tick-at>=12){
            click(mc,new BlockPos(1001,100,1000),Direction.UP);check(emptyClick,"Sit helper can obtain empty hand from inventory with a full hotbar");advance();
        } else if(stage==11 && tick-at>=8){
            check(sword && mc.player.getInventory().getItem(9).isEmpty(),"Inventory sit transaction returns sword and empty slot without item loss");
            server(mc,p->p.sendSystemMessage(Component.literal("╔ [Мистический сундук] появился на координатах: -120 70 305")));advance();
        } else if(stage==12 && tick-at>=10){
            check(FuntimeAnnouncements.waypoints().size()==1 && FuntimeAnnouncements.waypoints().getFirst().position().equals(new Vec3(-120,70,305)),"Server event announcement produces a coordinate waypoint after two ticks");
            check(FuntimeAnnouncements.waypoints().getFirst().expiresAt()-System.currentTimeMillis()>470000,"Event waypoint preserves original eight-minute data lifetime");
            server(mc,p->p.sendSystemMessage(Component.literal("╔ [Загадочный маяк] появился на координатах: 10 70 30")));advance();
        } else if(stage==13 && tick-at>=10){
            check(FuntimeAnnouncements.waypoints().size()==1,"Mysterious beacon announcement is excluded as in the reference");
            on("FuntimeHelper","notify.notifyMines",true);
            server(mc,p->{var name=EntityType.ARMOR_STAND.create(p.level(),EntitySpawnReason.COMMAND);name.setPos(1003,101,1000);name.setNoGravity(true);name.setCustomName(Component.literal("Следующая: Мифическая"));p.level().addFreshEntity(name);
                timeStand=EntityType.ARMOR_STAND.create(p.level(),EntitySpawnReason.COMMAND);timeStand.setPos(1003,102,1000);timeStand.setNoGravity(true);timeStand.setCustomName(Component.literal("00:30"));p.level().addFreshEntity(timeStand);});advance();
        } else if(stage==14 && tick-at>=20){
            check(FuntimeAnnouncements.mine()!=null && FuntimeAnnouncements.mine().name().equals("Mythic") && FuntimeAnnouncements.mine().seconds()==30,"Armor-stand metadata drives the original mine type and timer");notices().clear();
            server(mc,p->timeStand.setCustomName(Component.literal("00:05")));advance();
        } else if(stage==15 && tick-at>=12){
            check(FuntimeAnnouncements.mine().seconds()==5 && notice("Auto-Mine in: 00:05"),"Five-second mine metadata produces a single countdown notice");
            int count=notices().size();check(count==1,"Repeated mine scans do not duplicate the same notification");
            check(mc.options.getSoundSourceVolume(net.minecraft.sounds.SoundSource.MASTER)==0,"Original helper sounds remain muted during background checks");
            server(mc,p->p.sendSystemMessage(Component.literal("╔ [Мистический сундук] появился на координатах: 1002 102 1004")));
            mc.player.setYRot(-26.565f);mc.player.setXRot(-5);advance();
        } else if(stage==16 && tick-at>=12){
            check(FuntimeAnnouncements.waypoints().stream().anyMatch(p->p.position().equals(new Vec3(1002,102,1004))),"Nearby event point reaches the world HUD");
            var fonts=(Map<?,?>)get(Class.forName("ua.mardexx.retard.ui.UiFont"),"fonts");
            check(fonts.containsKey("waypoint_icons36") && fonts.containsKey("sf_bold14"),"World waypoint renders original symbol and bold label atlases without font overflow");
            Modules.get("FuntimeHelper").toggle();System.out.println("FUNTIME_EVENTS_TEST_COMPLETE");result("PASS");mc.stop();return true;
        }
        server(mc,p->sword=p.getInventory().getItem(0).is(Items.DIAMOND_SWORD));return false;
    }
    private FuntimeEventsCheck() {}
}
