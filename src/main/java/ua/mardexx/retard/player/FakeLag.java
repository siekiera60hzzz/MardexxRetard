package ua.mardexx.retard.player;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.*;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import ua.mardexx.retard.Modules;
import ua.mardexx.retard.player.ghost.GhostRenderEvent;

/** FakeLag ported from the user-supplied Motive source, including its ghost material. */
public final class FakeLag {
   private static final Minecraft mc=Minecraft.getInstance();
   private static final Modules.Entry module=Modules.implement("FakeLag");
   private static final FakeLag INSTANCE=new FakeLag();
   private final Modules.Option mode=module.choice("mode","Mode","Delay","Delay","Pulse","Random","Grim");
   private final Modules.Option delay=module.number("delay","Delay Ms",200,50,1000,10);
   private final Modules.Option minDelay=module.number("minDelay","Min Delay",100,50,500,10);
   private final Modules.Option maxDelay=module.number("maxDelay","Max Delay",400,100,1000,10);
   private final Modules.Option pulseTime=module.number("pulseTime","Pulse Time",500,100,2000,50);
   private final Modules.Option maxPackets=module.number("maxPackets","Max Packets",50,10,200,5);
   private final Modules.Option onlyMovement=module.bool("onlyMovement","Only Movement",false);
   private final Modules.Option filterChat=module.bool("filterChat","Filter Chat",true);
   private final Modules.Option attackFlush=module.bool("attackFlush","Attack Flush",true);
   private final Modules.Option disableOnHit=module.bool("disableOnHit","Disable On Hit",false);
   private final Modules.Option disableTime=module.number("disableTime","Disable Time",1000,100,3000,100);
   private final Modules.Option visualize=module.bool("visualize","Visualize",true);
   private final Modules.Option ghostMode=module.choice("ghostMode","Ghost Type","Box","Box","Player");
   private final Modules.Option color=module.color("color","Color",-1258291201);
   private final Modules.Option fill=module.bool("fill","Fill",true);
   private final Modules.Option chromeBlur=module.number("chromeBlur","Chrome Blur",.65,0,1,.05).visibleWhen(()->visualize.enabled() && fill.enabled());
   private final Modules.Option boxGlow=module.number("boxGlow","Box Glow",1.3,0,2.5,.01).visibleWhen(visualize::enabled);
   private final Modules.Option boxRounding=module.number("boxRounding","Box Rounding",.035,.015,.09,.005).visibleWhen(visualize::enabled);
   private final ua.mardexx.retard.player.ghost.ChromeGhostRenderer chromeGhost = new ua.mardexx.retard.player.ghost.ChromeGhostRenderer();
   private final List<TimedPacket> packets = new ArrayList();
   private volatile boolean flushing;
   private volatile Vec3 serverPos;
   private volatile Vec3 renderPos;
   private long currentRandomDelay = 200L;
   private int attackTimeout;
   private volatile long disabledUntil;
   private long lastPulse;
   private long lastRenderNanos;
   private final LagGhostVisibility ghostVisibility = new LagGhostVisibility();
   private boolean active;
   private net.minecraft.client.multiplayer.ClientLevel world;

   public static void init() {
      net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.DISCONNECT.register((handler,client)->INSTANCE.worldChanged());
      net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.END_MAIN.register(context->{
         if(module.enabled() && mc.player!=null && mc.level!=null)INSTANCE.onWorldRender(GhostRenderEvent.from(context));
      });
      net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.CLIENT_STOPPING.register(client->INSTANCE.chromeGhost.close());
   }
   public static void onToggle(boolean enabled) {
      if(INSTANCE.active==enabled)return;
      INSTANCE.active=enabled;
      if(enabled)INSTANCE.activate();else INSTANCE.deactivate();
   }
   public static void tick() {
      if(INSTANCE.world!=null && INSTANCE.world!=mc.level)INSTANCE.worldChanged();
      INSTANCE.world=mc.level;
      onToggle(module.enabled());
      if(module.enabled() && mc.player!=null && mc.level!=null)INSTANCE.onTick();
   }
   private void worldChanged() {
      // Old-world packets must never be replayed into the next world or connection.
      synchronized(packets){packets.clear();}
      setState(false);world=null;serverPos=null;renderPos=null;attackTimeout=0;
   }
   private boolean isState(){return module.enabled();}
   private void setState(boolean value){if(module.enabled()!=value)module.toggle();}
   public static boolean replaying(){return INSTANCE.flushing;}
   public static boolean enabled(){return module.enabled();}
   public static boolean intercept(Packet<?> packet) {
      onToggle(module.enabled());
      if(!module.enabled())return false;
      var event=new FakeLagPacketEvent(packet,true);
      INSTANCE.onPacket(event);
      if(!event.cancelled())INSTANCE.observeSent(packet);
      return event.cancelled();
   }
   public static void receive(Packet<?> packet) {
      if(module.enabled())INSTANCE.onPacket(new FakeLagPacketEvent(packet,false));
   }
   public static void beforeAuraAttack(){INSTANCE.prepareAuraAttack();}

   public void activate() {
      if(this.ghostMode.value().equals("Skeletal"))this.ghostMode.select("Player");
      synchronized(this.packets) {
         this.packets.clear();
      }

      this.lastPulse = System.currentTimeMillis();
      this.flushing = false;
      this.disabledUntil = 0L;
      this.attackTimeout=0;
      this.world=mc.level;
      this.serverPos = mc.player != null ? new Vec3(mc.player.getX(), mc.player.getY(), mc.player.getZ()) : null;
      this.renderPos = this.serverPos;
      this.ghostVisibility.reset();this.lastRenderNanos=0L;
      this.randomizeDelay();
   }

   public void deactivate() {
      this.ghostVisibility.reset();this.renderPos=null;this.lastRenderNanos=0L;
      mc.execute(this.chromeGhost::close);
      if (mc.player != null) {
         this.flush();
      }

      synchronized(this.packets) {
         this.packets.clear();
      }
   }

      public void onPacket(FakeLagPacketEvent event) {
      if (mc.player != null && mc.level != null) {
         Packet<?> packet = event.getPacket();
         if (event.isSend()) {
            this.onSend(event, packet);
         } else {
            this.onReceive(packet);
         }

      }
   }

   private void onSend(FakeLagPacketEvent event, Packet<?> packet) {
      if (!this.flushing) {
         if (this.attackFlush.enabled() && packet instanceof ServerboundInteractPacket) {
            this.flush();
            this.attackTimeout = 3;
         } else if (this.attackTimeout <= 0) {
            if (System.currentTimeMillis() >= this.disabledUntil) {
               if (!this.filterChat.enabled() || !(packet instanceof ServerboundChatPacket) && !(packet instanceof ServerboundChatCommandPacket)) {
                  if (this.mode.value().equals("Grim")) {
                     // The tick-end packet closes the movement tick, so it must
                     // travel with the buffered movement packets; sending it
                     // immediately desyncs the server's tick windows and the
                     // attacks get validated against stale state (empty hits).
                     if (!isMovementStatePacket(packet)) {
                        return;
                     }

                     if (this.queuePacket(event, packet, 5)) {
                        this.flush();
                     }

                     return;
                  } else {
                     if (this.onlyMovement.enabled() && !isMovementStatePacket(packet)) {
                        return;
                     }

                     if (this.queuePacket(event, packet, (int)this.maxPackets.number())) {
                        this.flush();
                     }
                  }
               }
            }
         }
      }
   }

   private static boolean isMovementStatePacket(Packet<?> packet) {
      return packet instanceof ServerboundMovePlayerPacket || packet instanceof ServerboundClientTickEndPacket;
   }

   /**
    * Flushes every buffered packet now. Modules call this right before they
    * validate and send an important action (attack, dig), so the server sees
    * the freshest position and rotation instead of the delayed ghost state -
    * otherwise reach and rotation checks run against stale data and the action
    * silently does nothing.
    */
   public void flushForAction() {
      if (!this.isState() || mc.player == null || mc.getConnection() == null) {
         return;
      }

      this.flush();
   }

   /** Keep the explicitly prepared Aura attack and its swing out of the lag queue. */
   public void prepareAuraAttack() {
      if (!this.isState() || mc.player == null || mc.getConnection() == null) return;
      this.flush();
      // ClientPlayerTickEvent decrements this later in the same client tick.
      this.attackTimeout = Math.max(this.attackTimeout, 2);
   }

   private void onReceive(Packet<?> packet) {
      if(packet instanceof ClientboundPlayerPositionPacket) {
         synchronized(packets){packets.clear();}
         attackTimeout=3;serverPos=null;renderPos=null;ghostVisibility.reset();
         return;
      }
      if (this.disableOnHit.enabled() && mc.player != null && mc.level != null) {
         if (packet instanceof ClientboundEntityEventPacket) {
            ClientboundEntityEventPacket statusPacket = (ClientboundEntityEventPacket)packet;
            Entity entity = statusPacket.getEntity(mc.level);
            if (statusPacket.getEventId() == 2 && entity != null && entity.getId() == mc.player.getId()) {
               this.pauseAfterHit();
            }
         } else if (packet instanceof ClientboundDamageEventPacket) {
            ClientboundDamageEventPacket damagePacket = (ClientboundDamageEventPacket)packet;
            if (damagePacket.entityId() == mc.player.getId()) {
               this.pauseAfterHit();
            }
         } else if (packet instanceof ClientboundExplodePacket) {
            this.pauseAfterHit();
         }

      }
   }

      public void onTick() {
      if (mc.player != null && mc.level != null) {
         if (this.attackTimeout > 0) {
            --this.attackTimeout;
         }

         if (this.mode.value().equals("Delay")) {
            this.tickDelay();
         } else if (!this.mode.value().equals("Pulse") && !this.mode.value().equals("Grim")) {
            if (this.mode.value().equals("Random")) {
               this.tickRandom();
            }
         } else {
            this.tickPulse();
         }

      }
   }

      public void onWorldChange() {
      this.setState(false);
   }

      public void onWorldRender(GhostRenderEvent event) {
      if (this.visualize.enabled() && mc.player != null && mc.level!=null && this.serverPos != null) {
         long frame=System.nanoTime();
         float visibility=this.ghostVisibility.sample(this.hasPackets(),this.flushing || this.attackTimeout>0,frame);
         float delta=this.lastRenderNanos==0L ? 1F/60F : (float)Math.min(.1D,Math.max(0D,(frame-this.lastRenderNanos)*1e-9D));
         this.lastRenderNanos=frame;
         if(visibility<=0F){this.renderPos=null;return;}
         long now=System.currentTimeMillis();
         if (this.renderPos == null) {
            this.renderPos = this.serverPos;
         }

         float factor = 1.0F - (float)Math.exp((double)(-6.0F * delta));
         this.renderPos = this.renderPos.lerp(this.serverPos, (double)factor);
         int baseColor = this.color.argb();
         float pulse = (float)Math.sin((double)now / (double)300.0F) * 0.15F + 0.85F;
         int alpha = Math.max(0, Math.min(255, Math.round((float)(baseColor >>> 24) * pulse)));
         int renderColor = ((baseColor & 0x00ffffff) | (alpha << 24));
         float renderAlpha = (float)(baseColor >>> 24) * pulse / 255.0F;
         this.chromeGhost.setOpacity(visibility);
         if (this.ghostMode.value().equals("Box")) {
            this.chromeGhost.render(event,mc.player.getBoundingBox(),this.renderPos,renderColor,renderAlpha,
               this.fill.enabled(),(float)this.chromeBlur.number(),(float)this.boxGlow.number(),(float)this.boxRounding.number());
         } else {
            // Migrate the removed Skeletal value from existing profiles.
            if(!this.ghostMode.value().equals("Player"))this.ghostMode.select("Player");
            this.chromeGhost.renderPlayer(event,mc.player,this.renderPos,renderColor,renderAlpha,
               this.fill.enabled(),(float)this.chromeBlur.number(),(float)this.boxGlow.number(),(float)this.boxRounding.number());
         }
      } else {
         this.renderPos = null;
         this.ghostVisibility.reset();this.lastRenderNanos=0L;
      }
   }

   private void tickDelay() {
      long now = System.currentTimeMillis();
      long delayMs = (long)(int)this.delay.number();
      List<TimedPacket> toSend = new ArrayList();
      synchronized(this.packets) {
         this.packets.removeIf((packet) -> {
            if (now - packet.timestamp >= delayMs) {
               toSend.add(packet);
               return true;
            } else {
               return false;
            }
         });
      }

      this.sendPackets(toSend);
   }

   private void tickPulse() {
      long now = System.currentTimeMillis();
      if (now - this.lastPulse >= (long)(int)this.pulseTime.number()) {
         this.flush();
         this.lastPulse = now;
      }

   }

   private void tickRandom() {
      long now = System.currentTimeMillis();
      if (now - this.lastPulse >= this.currentRandomDelay) {
         this.flush();
         this.randomizeDelay();
         this.lastPulse = now;
      }

   }

   private void randomizeDelay() {
      long min = (long)(int)this.minDelay.number();
      long max = (long)(int)this.maxDelay.number();
      if (min >= max) {
         max = min + 50L;
      }

      this.currentRandomDelay = ThreadLocalRandom.current().nextLong(min, max);
   }

   private void pauseAfterHit() {
      this.flush();
      this.disabledUntil = System.currentTimeMillis() + (long)(int)this.disableTime.number();
   }

   private void flush() {
      List<TimedPacket> toSend;
      synchronized(this.packets) {
         if (this.packets.isEmpty()) {
            return;
         }

         this.flushing = true;
         toSend = new ArrayList(this.packets);
         this.packets.clear();
      }

      this.sendPackets(toSend);
   }

   private boolean queuePacket(FakeLagPacketEvent event, Packet<?> packet, int limit) {
      synchronized(this.packets) {
         if (this.packets.size() >= limit) {
            return true;
         }

         event.setCancelled(true);
         this.packets.add(new TimedPacket(packet, System.currentTimeMillis()));
         return false;
      }
   }

   private boolean hasPackets() {
      synchronized(this.packets) {
         return !this.packets.isEmpty();
      }
   }

   private void sendPackets(List<TimedPacket> toSend) {
      if (!toSend.isEmpty()) {
         this.flushing = true;

         try {
            if (mc.getConnection() == null) {
               return;
            }

            for(TimedPacket timedPacket : toSend) {
               this.sendPacket(timedPacket.packet);
            }
         } finally {
            this.flushing = false;
         }
      }
   }

   private void sendPacket(Packet<?> packet) {
      observeSent(packet);
      // Replay at the same connection layer that captured the packet. Higher-level
      // send hooks (Blink/GuiMove) must not capture it a second time.
      mc.getConnection().getConnection().send(packet);
   }

   private void observeSent(Packet<?> packet) {
      if (packet instanceof ServerboundMovePlayerPacket move) {
         if (mc.player != null) {
            double x = move.getX(this.serverPos != null ? this.serverPos.x : mc.player.getX());
            double y = move.getY(this.serverPos != null ? this.serverPos.y : mc.player.getY());
            double z = move.getZ(this.serverPos != null ? this.serverPos.z : mc.player.getZ());
            this.serverPos = new Vec3(x, y, z);
         }
      }
   }




   private static record TimedPacket(Packet<?> packet, long timestamp) {
   }
}
