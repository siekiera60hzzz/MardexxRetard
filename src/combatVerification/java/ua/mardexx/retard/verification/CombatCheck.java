package ua.mardexx.retard.verification;
import java.util.*;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.animal.pig.Pig;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.GameType;
import net.minecraft.world.phys.Vec3;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.combat.AttackAura;
public class CombatCheck implements ClientModInitializer {
 record Damage(int tick,float amount,boolean falling,boolean sprinting){}
 static boolean positionSent,packetOrderFailure;
 static boolean sprintActionSeen,sprintOrderFailure;
 public static void outbound(net.minecraft.network.protocol.Packet<?> packet) {
  AimBotCheck.packet(packet);
  FuntimeHelperCheck.packet(packet);
  FuntimeEventsCheck.packet(packet);
  HolyWorldCheck.packet(packet);
  if(packet instanceof net.minecraft.network.protocol.game.ServerboundMovePlayerPacket || packet instanceof net.minecraft.network.protocol.game.ServerboundClientTickEndPacket)sprintActionSeen=false;
  if(packet instanceof net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket command &&
    (command.getAction()==net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action.START_SPRINTING || command.getAction()==net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action.STOP_SPRINTING)) {
   if(sprintActionSeen)sprintOrderFailure=true;sprintActionSeen=true;
  }
  if(packet instanceof net.minecraft.network.protocol.game.ServerboundInteractPacket && sprintActionSeen)sprintOrderFailure=true;
  if(packet instanceof net.minecraft.network.protocol.game.ServerboundMovePlayerPacket)positionSent=true;
  if(packet instanceof net.minecraft.network.protocol.game.ServerboundInteractPacket && positionSent)packetOrderFailure=true;
 }
 static final Queue<Damage> damage=new ConcurrentLinkedQueue<>();
 volatile int pigId; static volatile int activePigId; volatile boolean prepared; boolean opened,setup,done;int tick,stage,at,modeIndex;double cameraYaw;Pig serverPig;
 int sprintBaseline;
 float previousReturnError;
 static Object get(Object o,String key)throws Exception{Class<?> c=o instanceof Class<?> t?t:o.getClass();var f=c.getDeclaredField(key);f.setAccessible(true);return f.get(o instanceof Class<?>?null:o);}
 static Modules.Option option(String key)throws Exception{return (Modules.Option)((Map<?,?>)get(Modules.get("AttackAura"),"settings")).get(key);}
 static void on(String key,boolean value)throws Exception{var o=option(key);if(o.enabled()!=value)o.next(1);}
 static void check(boolean ok,String text){if(!ok)throw new AssertionError(text);System.out.println("COMBAT_PASS "+text);}
 static void result(String value) {var path=System.getProperty("mardexx.verification.result");if(path!=null)try{java.nio.file.Files.writeString(java.nio.file.Path.of(path),value);}catch(java.io.IOException e){throw new java.io.UncheckedIOException(e);}}
 static void enabled(boolean value){var m=Modules.get("AttackAura");if(m.enabled()!=value)m.toggle();}
 void advance(){stage++;at=tick;}
 public void onInitializeClient(){
  if(System.getProperty("mardexx.verification.focus","").equals("hud_scale")){ua.mardexx.retard.ui.HudScaleSmokeCheck.init();return;}
  if(System.getProperty("mardexx.verification.focus","").equals("tags_smoke")){TagsSmokeCheck.init();return;}
  if(System.getProperty("mardexx.verification.focus","").equals("fakelag_smoke")){FakeLagSmokeCheck.init();return;}
  System.out.println("COMBAT_FIXTURE_LOADED");enabled(false);
  ClientTickEvents.START_CLIENT_TICK.register(mc->positionSent=false);
  ServerLivingEntityEvents.AFTER_DAMAGE.register((entity,source,base,taken,blocked)->{if(entity.getId()==pigId && source.getEntity() instanceof net.minecraft.server.level.ServerPlayer p)damage.add(new Damage(entity.tickCount,base,p.fallDistance>0 && !p.onGround(),p.isSprinting()));});
  ClientTickEvents.END_CLIENT_TICK.register(mc->{try{
   if(!opened && mc.screen instanceof TitleScreen && mc.getOverlay()==null){opened=true;mc.options.pauseOnLostFocus=false;mc.createWorldOpenFlows().openWorld("NurQA",()->{});return;}
   if(mc.player==null || mc.getOverlay()!=null || done)return;if(tick==0 && mc.screen!=null)return;tick++;if(packetOrderFailure)throw new AssertionError("Attack packet followed movement packet in the same client tick");
   if(sprintOrderFailure)throw new AssertionError("Sprint input actions are duplicated or precede attack before the next movement boundary");
   if(!setup){setup=true;mc.getSingleplayerServer().execute(()->{
    var server=mc.getSingleplayerServer();var p=server.getPlayerList().getPlayers().getFirst();var level=p.level();
    for(var entity:level.getEntitiesOfClass(net.minecraft.world.entity.Mob.class,new net.minecraft.world.phys.AABB(990,90,990,1010,110,1010)))entity.discard();
    for(int x=995;x<=1005;x++)for(int z=995;z<=1005;z++){level.setBlockAndUpdate(new BlockPos(x,99,z),Blocks.STONE.defaultBlockState());for(int y=100;y<105;y++)level.setBlockAndUpdate(new BlockPos(x,y,z),Blocks.AIR.defaultBlockState());}
    p.removeAllEffects();p.setGameMode(GameType.SURVIVAL);p.teleportTo(1000,100,1000);p.setYRot(0);p.setXRot(0);p.getInventory().setItem(0,new ItemStack(Items.DIAMOND_SWORD));p.getInventory().setSelectedSlot(0);p.getAbilities().flying=false;p.onUpdateAbilities();
    for(var entity:level.getEntitiesOfClass(net.minecraft.world.entity.Mob.class,new net.minecraft.world.phys.AABB(990,90,990,1010,110,1010)))entity.discard();
    serverPig=EntityType.PIG.create(level,EntitySpawnReason.COMMAND);serverPig.setNoAi(true);serverPig.getAttribute(Attributes.MAX_HEALTH).setBaseValue(1000);serverPig.getAttribute(Attributes.KNOCKBACK_RESISTANCE).setBaseValue(1);serverPig.setHealth(1000);serverPig.setPos(1000,100,1002.2);pigId=serverPig.getId();activePigId=pigId;level.addFreshEntity(serverPig);prepared=true;
   });return;}
   if(tick>1800)throw new AssertionError("Combat test timeout at stage "+stage);
   if(!prepared || stage==0 && (mc.player.distanceToSqr(new Vec3(1000,100,1000))>1 || mc.level.getEntity(pigId)==null))return;
   if(System.getProperty("mardexx.verification.focus","").equals("autoswap")){done=AutoSwapCheck.tick(mc);return;}
   if(System.getProperty("mardexx.verification.focus","").equals("autototem")){done=AutoTotemCheck.tick(mc);return;}
   if(System.getProperty("mardexx.verification.focus","").equals("aimbot")){stage=-1;done=AimBotCheck.tick(mc);return;}
   if(System.getProperty("mardexx.verification.focus","").equals("funtime")){done=FuntimeHelperCheck.tick(mc);return;}
   if(System.getProperty("mardexx.verification.focus","").equals("funtime_events")){done=FuntimeEventsCheck.tick(mc);return;}
   if(System.getProperty("mardexx.verification.focus","").equals("auto_sprint")){stage=-1;done=SprintCheck.tick(mc);return;}
   if(System.getProperty("mardexx.verification.focus","").equals("holyworld")){done=HolyWorldCheck.tick(mc);return;}
   if(System.getProperty("mardexx.verification.focus","").equals("themes")){done=ThemeCheck.tick(mc);return;}
   if(System.getProperty("mardexx.verification.focus","").equals("visuals")){done=VisualCheck.tick(mc);return;}
   if(System.getProperty("mardexx.verification.focus","").equals("guiinput")){done=GuiInputCheck.tick(mc);return;}
   if(System.getProperty("mardexx.verification.focus","").equals("misc")){done=MiscCheck.tick(mc);return;}
   if(System.getProperty("mardexx.verification.focus","").equals("player")){done=PlayerCheck.tick(mc);return;}
   if(System.getProperty("mardexx.verification.focus","").equals("mainmenu")){done=MainMenuCheck.tick(mc);return;}
   if(System.getProperty("mardexx.verification.focus","").equals("movement")){done=MovementCheck.tick(mc);return;}
   if(System.getProperty("mardexx.verification.focus","").equals("combat_modules")){done=CombatModulesCheck.tick(mc);return;}
   if(System.getProperty("mardexx.verification.focus","").equals("commands")){done=CommandsCheck.tick(mc);return;}
   if(System.getProperty("mardexx.verification.focus","").equals("elytra")){stage=-1;done=ElytraTargetCheck.tick(mc);return;}
   if(stage==0){
    mc.getSingleplayerServer().execute(()->{var srv=mc.getSingleplayerServer().getPlayerList().getPlayers().getFirst().level();for(var e:srv.getEntitiesOfClass(Mob.class,new net.minecraft.world.phys.AABB(990,90,990,1010,110,1010)))if(e.getId()!=pigId)e.discard();});
    mc.player.removeAllEffects();mc.player.setYRot(0);mc.player.setXRot(0);mc.player.getInventory().setSelectedSlot(0);
    check(Modules.get("AttackAura").implemented(),"Attack Aura registered as a working module");
    on("targets.mobs",true);on("attackCritsOnly",true);on("attackOnlyWithWeapon",false);on("dontAttackIf.elytraFlying",true);on("attackThroughWalls",false);option("aimType").select("Grim/Vulcan");enabled(true);damage.clear();advance();if(System.getProperty("mardexx.verification.focus","").equals("targets")){stage=18;at=tick;}
    if(System.getProperty("mardexx.verification.focus","").equals("criticals")){stage=22;at=tick;modeIndex=0;on("increaseCritAccuracy",true);option("aimType").select(option("aimType").choices().getFirst());}
    if(System.getProperty("mardexx.verification.focus","").equals("sprint")){
     stage=25;at=tick;modeIndex=0;enabled(false);on("increaseCritAccuracy",false);option("aimType").select("Spooky");option("sprint").select("Legit");
     // Isolate the aura's 10/13-tick sprint cadence from integrated-server catch-up timing:
     // the sword is fully charged before the minimum interval on both sides.
     mc.player.getAttribute(Attributes.ATTACK_SPEED).setBaseValue(8);
     mc.getSingleplayerServer().execute(()->mc.getSingleplayerServer().getPlayerList().getPlayers().getFirst().getAttribute(Attributes.ATTACK_SPEED).setBaseValue(8));
    }
    if(System.getProperty("mardexx.verification.focus","").equals("return")){
     stage=26;at=tick;option("aimType").select("Matrix/Vulcan");mc.player.setYRot(90);mc.player.setXRot(10);on("attackCritsOnly",true);
    }
   } else if(stage==1 && tick-at>=30){
    check(AttackAura.target()!=null && AttackAura.target().getId()==pigId,"Aura selects live server entity");var crit=AttackAura.class.getDeclaredMethod("canCrit",Minecraft.class);crit.setAccessible(true);System.out.println("CRIT_STATE ground="+mc.player.onGround()+" fall="+mc.player.fallDistance+" eligible="+crit.invoke(null,mc)+" pose="+mc.player.getPose()+" flying="+mc.player.getAbilities().flying+" effects="+mc.player.getActiveEffects()+" damage="+damage);check(damage.isEmpty(),"Crit-only blocks attacks while standing on ground");check(mc.player.getYRot()==0 && mc.player.getXRot()==0,"Silent rotation leaves camera unchanged");on("attackCritsOnly",false);advance();
   } else if(stage==2 && tick-at>=55){
    check(damage.size()>=3,"Real attacks damage the integrated-server target");int last=-1000;for(var d:damage){check(d.tick-last>=10,"Attack interval respects source ten-tick minimum");check(d.amount<=7.01,"Ground attack remains ordinary damage");last=d.tick;}
    damage.clear();on("attackCritsOnly",true);mc.player.jumpFromGround();advance();
   } else if(stage==3 && tick-at>=30){
    check(damage.stream().anyMatch(d->d.amount>7.1),"Falling attack delivers real critical damage on server");enabled(false);damage.clear();advance();
   } else if(stage==4 && tick-at>=20){
    check(damage.isEmpty() && AttackAura.target()==null,"Disabling aura clears target and stops attacks");
    mc.getSingleplayerServer().execute(()->serverPig.setPos(1000,100,1004));on("attackCritsOnly",false);advance();
   } else if(stage==5 && tick-at==15){
    check(mc.level.getEntity(pigId).getZ()>1003.8,"Out-of-range position synchronized before enabling");damage.clear();enabled(true);
   } else if(stage==5 && tick-at>=45){
    check(AttackAura.target()!=null && AttackAura.target().getId()==pigId,"Detection radius keeps target beyond attack radius; target="+AttackAura.target()+" pig="+mc.level.getEntity(pigId)+" player="+mc.player.position());check(damage.isEmpty(),"Detection radius does not extend attack reach: "+damage);
    mc.getSingleplayerServer().execute(()->{serverPig.setPos(1000,100,1002.2);for(int x=999;x<=1001;x++)for(int y=100;y<=103;y++)serverPig.level().setBlockAndUpdate(new BlockPos(x,y,1001),Blocks.STONE.defaultBlockState());});advance();
   } else if(stage==6 && tick-at>=30){
    check(AttackAura.target()==null && damage.isEmpty(),"Wall occlusion rejects target without through-walls option");on("attackThroughWalls",true);advance();
   } else if(stage==7 && tick-at>=30){
    check(AttackAura.target()!=null && !damage.isEmpty(),"Explicit through-walls setting reaches real attack path");
    enabled(false);damage.clear();on("attackCritsOnly",true);on("attackThroughWalls",false);
    mc.getSingleplayerServer().execute(()->{for(int x=999;x<=1001;x++)for(int y=100;y<=103;y++)serverPig.level().setBlockAndUpdate(new BlockPos(x,y,1001),Blocks.AIR.defaultBlockState());});advance();
   } else if(stage==8 && tick-at>=15){
    on("onlyWhileSpaceHolding",true);mc.options.keyJump.setDown(false);enabled(true);advance();
   } else if(stage==9 && tick-at>=30){
    check(!damage.isEmpty(),"Space-only option allows ordinary grounded attacks when jump is released");enabled(false);on("onlyWhileSpaceHolding",false);on("attackCritsOnly",true);damage.clear();
    var friend=new RemotePlayer(mc.level,new com.mojang.authlib.GameProfile(UUID.randomUUID(),"AuraFriend"));friend.setId(999991);friend.setPos(1000,100,1001.5);mc.level.addEntity(friend);
    Object list=get(Class.forName("ua.mardexx.retard.friends.FriendFeatures"),"friends");var change=list.getClass().getDeclaredMethod("change",String.class,boolean.class);change.setAccessible(true);change.invoke(list,"AuraFriend",true);
    enabled(true);advance();
   } else if(stage==10 && tick-at>=20){
    check(AttackAura.target()!=null && AttackAura.target().getId()==pigId,"Friend is excluded even when player priority would win");
    enabled(false);on("attackOnlyWithWeapon",true);mc.player.getInventory().setSelectedSlot(1);enabled(true);advance();
   } else if(stage==11 && tick-at>=15){
    check(AttackAura.target()==null,"Weapon-only gate clears targeting with an empty hand");mc.player.getInventory().setSelectedSlot(0);on("attackOnlyWithWeapon",false);advance();
   } else if(stage==12 && tick-at>=15){
    check(AttackAura.target()!=null,"Target is reacquired after returning to weapon");
    enabled(false);on("attackCritsOnly",false);mc.level.getEntity(999991).discard();
    on("snapOnHit",true);mc.player.setYRot(0);mc.player.setXRot(25);option("aimType").select(option("aimType").choices().get(0));damage.clear();enabled(true);advance();
   } else if(stage==13 && tick-at>=80){
    String mode=option("aimType").value();
    var renderer=(net.minecraft.client.renderer.entity.LivingEntityRenderer)mc.getEntityRenderDispatcher().getRenderer(mc.player);
    var renderState=(net.minecraft.client.renderer.entity.state.LivingEntityRenderState)renderer.createRenderState();renderer.extractRenderState(mc.player,renderState,1f);
    Object aim=get(AttackAura.class,"rotation");var yaw=aim.getClass().getDeclaredMethod("yaw");yaw.setAccessible(true);var pitch=aim.getClass().getDeclaredMethod("pitch");pitch.setAccessible(true);
    check(Math.abs(net.minecraft.util.Mth.wrapDegrees(renderState.bodyRot+renderState.yRot-(float)yaw.invoke(aim)))<.001,"Rendered head and body use aura yaw: "+mode);
    check(Math.abs(renderState.xRot-(float)pitch.invoke(aim))<.001,"Rendered head uses aura pitch: "+mode);
    check(damage.size()>=2,"Real server attacks using "+mode+" (hits="+damage.size()+")");
    enabled(false);modeIndex++;
    if(modeIndex>=option("aimType").choices().size()) {
     option("aimType").select("Grim/Vulcan");on("attackCritsOnly",true);mc.player.setYRot(0);mc.player.setXRot(25);damage.clear();
     mc.player.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.BLINDNESS,200,0));
     mc.getSingleplayerServer().execute(()->mc.getSingleplayerServer().getPlayerList().getPlayers().getFirst().addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.BLINDNESS,200,0)));
     enabled(true);advance();
    } else {option("aimType").select(option("aimType").choices().get(modeIndex));mc.player.setYRot(0);mc.player.setXRot(25);damage.clear();enabled(true);at=tick;}
   } else if(stage==14 && tick-at>=30) {
    check(!damage.isEmpty() && damage.stream().allMatch(d->d.amount<=7.01),"Original crit-impossible exception permits ordinary hits under blindness");enabled(false);damage.clear();mc.player.removeAllEffects();
    mc.getSingleplayerServer().execute(()->mc.getSingleplayerServer().getPlayerList().getPlayers().getFirst().removeAllEffects());advance();
   } else if(stage==15 && tick-at>=15) {
    for(String sprint:option("sprint").choices()){option("sprint").select(sprint);}
    option("sprint").select("FunTime");enabled(true);mc.player.setSprinting(true);mc.player.jumpFromGround();advance();
   } else if(stage==16 && tick-at>=30) {
    check(!damage.isEmpty() && damage.stream().allMatch(d->d.amount>7.1),"FunTime sprint reset produces critical server hits");enabled(false);damage.clear();
    option("sprint").select("Legit");enabled(true);mc.player.setSprinting(true);mc.player.jumpFromGround();advance();
   } else if(stage==17 && tick-at>=30) {
    check(!damage.isEmpty() && damage.stream().allMatch(d->d.amount>7.1),"Legit sprint reset produces critical server hits");check(!packetOrderFailure,"Attack packets precede movement as in original Kd tick");check(mc.options.getSoundSourceVolume(net.minecraft.sounds.SoundSource.MASTER)==0,"Background verification runs with master sound muted");enabled(false);damage.clear();mc.player.setDeltaMovement(Vec3.ZERO);mc.player.setYRot(0);mc.player.setXRot(25);enabled(true);advance();

   } else if(stage==18 && tick-at>=15) {
    check(AttackAura.target()!=null && AttackAura.target().getId()==pigId,"Original target remains valid before retention check");
    var rival=new RemotePlayer(mc.level,new com.mojang.authlib.GameProfile(UUID.randomUUID(),"AuraPriority"));rival.setId(999992);rival.setPos(mc.player.getX(),100,mc.player.getZ()+1.7);mc.level.addEntity(rival);advance();
   } else if(stage==19 && tick-at>=15) {
    check(AttackAura.target()!=null && AttackAura.target().getId()==pigId,"Valid target is retained when a closer higher-priority player appears");
    mc.getSingleplayerServer().execute(()->serverPig.discard());mc.level.getEntity(pigId).discard();advance();
   } else if(stage==20 && tick-at>=15) {
    check(AttackAura.target()!=null && AttackAura.target().getId()==999992,"Lost target is replaced with the eligible player");
    enabled(false);mc.level.getEntity(999992).discard();
    for(int i=0;i<2;i++){var candidate=EntityType.PIG.create(mc.level,EntitySpawnReason.COMMAND);candidate.setId(999993+i);candidate.setPos(mc.player.getX()+(i==0?-.7:.7),100,mc.player.getZ()+2);candidate.setHealth(i==0?5:15);mc.level.addEntity(candidate);}
    option("priorityBy").select("Health");enabled(true);advance();
   } else if(stage==21 && tick-at>=15) {
    check(AttackAura.target()!=null && AttackAura.target().getId()==999993,"Health priority chooses the weaker eligible target");
    enabled(false);check(damage.isEmpty(),"Target selection checks preserve critical-only gating");System.out.println("COMBAT_TEST_COMPLETE");result("PASS");done=true;mc.stop();

   } else if(stage==26 && tick-at>=35) {
    check(AttackAura.target()!=null,"Return test has a live aura target");
    check(mc.player.getYRot()==90 && mc.player.getXRot()==10,"Silent aim preserves visible camera");
    check(Math.abs(mc.player.yBob-90)<.001 && Math.abs(mc.player.xBob-10)<.001,"First-person hand smoothing follows camera rather than silent aim");
    check(mc.player.yRotO==90 && mc.player.xRotO==10,"Previous camera angles are not contaminated by silent aim");
    previousReturnError=aimError(mc);check(previousReturnError>20,"Head is visibly separated from camera before disabling");
    enabled(false);advance();
   } else if(stage==27) {
    check(AttackAura.target()==null && damage.isEmpty(),"Return animation never retains attacks or target");
    if((boolean)get(AttackAura.class,"returning")) {
     float error=aimError(mc);
     check(error<=previousReturnError*.5f+.3f && error>=previousReturnError*.5f-.3f,"Head returns by reference half-step: "+previousReturnError+" -> "+error);
     previousReturnError=error;
     check(mc.player.getYRot()==90 && mc.player.getXRot()==10,"Head return does not move visible camera");
    } else {
     check(tick-at>=3 && tick-at<=20,"Head return is smooth and finishes within the original twenty-tick window");
     System.out.println("COMBAT_CAMERA_RETURN_COMPLETE");result("PASS");done=true;mc.stop();
    }
   } else if(stage==25 && tick-at>=40){damage.clear();enabled(true);stage=23;at=tick;
   } else if(stage==23 || stage==24) {
    // An always-requested sprint reproduces held sprint / an auto-sprint module re-enabling it.
    mc.options.keySprint.setDown(stage==24);
    mc.player.setSprinting(stage==24);
    if(mc.player.onGround())mc.player.jumpFromGround();
    // Keep both runs at the same reach: sprint-jump's horizontal boost must not carry us past the dummy.
    mc.player.setDeltaMovement(0,mc.player.getDeltaMovement().y,0);
    if(tick-at>=140) {
     String sprint=option("sprint").value();
     check(damage.size()>=7,"Sustained critical hit rate with "+(stage==24?"held":"released")+" sprint / "+sprint+": "+damage);
     check(damage.stream().allMatch(d->d.amount>7.1),"Sprint resets retain real critical damage / "+sprint+": "+damage);
     if(stage==23){sprintBaseline=damage.size();stage=24;}
     else {
      check(damage.size()>=sprintBaseline-1,"Held sprint does not reduce Spooky hit rate / "+sprint+": baseline="+sprintBaseline+", held="+damage.size());
      modeIndex++;
      if(modeIndex>=option("sprint").choices().size()){enabled(false);mc.options.keySprint.setDown(false);System.out.println("COMBAT_SPRINT_COMPLETE");result("PASS");done=true;mc.stop();return;}
      option("sprint").select(option("sprint").choices().get(modeIndex));stage=23;
     }
     enabled(false);damage.clear();enabled(true);at=tick;
    }
   } else if(stage==22) {
    if(mc.player.onGround())mc.player.jumpFromGround();
    if(tick-at>=100) {
     String mode=option("aimType").value();
     check(damage.size()>=2,"Critical-accuracy mode lands real hits using "+mode+": "+damage);
     check(damage.stream().allMatch(d->d.amount>7.1),"Every eligible hit is a server critical using "+mode+": "+damage);
     int last=-1000;for(var d:damage){check(d.tick-last>=10,"Critical hits respect minimum cooldown: "+mode);last=d.tick;}
     enabled(false);modeIndex++;damage.clear();
     if(modeIndex<option("aimType").choices().size()){option("aimType").select(option("aimType").choices().get(modeIndex));mc.player.setYRot(0);mc.player.setXRot(25);enabled(true);at=tick;}
     else {check(!packetOrderFailure,"Critical accuracy preserves attack-before-current-movement order");System.out.println("COMBAT_CRITICALS_COMPLETE");result("PASS");done=true;mc.stop();}
    }
   }
   if(tick>1800)throw new AssertionError("Combat test timeout at stage "+stage);
  }catch(Throwable e){done=true;e.printStackTrace();System.out.println("COMBAT_TEST_FAILED "+e);result("FAIL");enabled(false);mc.stop();}});
 }
 static float aimError(Minecraft mc)throws Exception {
  var aim=get(AttackAura.class,"rotation");if(aim==null)return 0;
  var yaw=aim.getClass().getDeclaredMethod("yaw");yaw.setAccessible(true);
  var pitch=aim.getClass().getDeclaredMethod("pitch");pitch.setAccessible(true);
  return Math.max(Math.abs(net.minecraft.util.Mth.wrapDegrees((float)yaw.invoke(aim)-mc.player.getYRot())),Math.abs((float)pitch.invoke(aim)-mc.player.getXRot()));
 }
}
