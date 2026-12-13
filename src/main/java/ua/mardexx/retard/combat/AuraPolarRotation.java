package ua.mardexx.retard.combat;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.level.ClipContext;
import static ua.mardexx.retard.combat.AuraGeometry.*;

/** Polar rotation and aim-point sampling ported from the supplied recovered Aura. */
final class AuraPolarRotation {
   private Minecraft client;
   private Rotation camera,base,result;
   private float snapTicks,basePolarPitch,rotationYaw,rotationPitch;
   private long lastPitchChangeMs,pitchChangeStartMs;
   private long pitchChangeIntervalMs=ThreadLocalRandom.current().nextLong(90000L,180000L);
   private boolean pitchChangeActive,cooldownReady;
   private int pitchChangeDurationMs;
   private double range;
   private Vec3 closestPoint;
   private LivingEntity cachedTarget;
   private int cachedTick=-1;
   private Vec3 cachedPoint;
   private Minecraft mc(){return client;}
   void reset(){pitchChangeActive=false;snapTicks=0;cachedTarget=null;cachedPoint=null;cachedTick=-1;}
   Rotation rotate(Minecraft mc,LivingEntity target,Rotation base,Rotation camera,double range,boolean attackReady,boolean cooldownReady,Vec3 closestPoint) {
      this.closestPoint=closestPoint;
      this.client=mc;this.base=base;this.camera=camera;this.range=range;this.cooldownReady=cooldownReady;this.result=base;
      rotatePolar(target,attackReady,false);
      return result.normalized(mc,base);
   }
   Vec3 point(Minecraft mc,LivingEntity target){this.client=mc;this.closestPoint=null;return getAimPoint(target);}
   private Vec3 getAimPoint(LivingEntity target){
      if(closestPoint!=null)return closestPoint;
      if(cachedTarget!=target || cachedTick!=client.player.tickCount || cachedPoint==null){
         cachedTarget=target;cachedTick=client.player.tickCount;cachedPoint=chooseAimPoint(target.getBoundingBox());
      }
      return cachedPoint;
   }
   private double distanceToHitbox(LivingEntity target){return nearest(client,target).distanceTo(client.player.getEyePosition());}
   private void apply(Rotation target,float yawSpeed,float pitchSpeed,float returnYaw,float returnPitch,int timeout,int priority,boolean visible,Object owner) {
      var delta=target.delta(base);
      result=base.add(Mth.clamp(delta.yaw(),-yawSpeed,yawSpeed),Mth.clamp(delta.pitch(),-pitchSpeed,pitchSpeed));
   }
   private void rotatePolar(LivingEntity target, boolean isAttack, boolean check) {
      if (target != null && this.mc().player != null && this.mc().level != null) {
         long currentTime = System.currentTimeMillis();
         if (!this.pitchChangeActive && currentTime - this.lastPitchChangeMs >= this.pitchChangeIntervalMs) {
            this.pitchChangeActive = true;
            this.pitchChangeStartMs = currentTime;
            this.pitchChangeDurationMs = ThreadLocalRandom.current().nextInt(270, 390);
            this.lastPitchChangeMs = currentTime;
            this.pitchChangeIntervalMs = ThreadLocalRandom.current().nextLong(10500L, 13200L);
         }

         boolean fastSpeed = false;
         if (this.pitchChangeActive && currentTime - this.pitchChangeStartMs >= this.pitchChangeDurationMs) {
            this.pitchChangeActive = false;
         }

         if (currentTime - this.pitchChangeStartMs >= this.pitchChangeDurationMs + 60L) {
            fastSpeed = true;
         }

         boolean attackSnap = isAttack && this.distanceToHitbox(target) < this.range && !check;
         boolean exactHitSnap = attackSnap && this.cooldownReady;
         Vec3 aimPoint = this.getAimPoint(target);
         Vec3 directionVector = aimPoint.subtract(this.mc().player.getEyePosition());
         boolean playerGliding = this.mc().player.isFallFlying();
         float targetYaw = (float)Math.toDegrees(Math.atan2(-directionVector.x, directionVector.z));
         float baseYaw = playerGliding ? targetYaw : camera.yaw();
         if (attackSnap) {
            this.snapTicks = this.randomInRange(6.0F, 7.0F);
         }

         float fov = (float)Math.hypot(Mth.wrapDegrees(targetYaw-camera.yaw()),base.pitch()-camera.pitch());
         float baseFov = 360.0F;
         float yawChangeSpeed = this.randomInRange(22.0F, 29.0F);
         float randomAttackShift = 0.0F;
         float waveA = (float)Math.cos(System.currentTimeMillis() / 40.0);
         float waveB = (float)Math.sin(System.currentTimeMillis() / 70.0);
         if (this.snapTicks > 0.0F && Math.abs(fov) < baseFov) {
            yawChangeSpeed = this.randomInRange(90.0F, 120.0F);
            baseYaw = targetYaw;
            randomAttackShift = (waveA + waveB) * this.randomFloat(1.0F, 2.0F);
            this.snapTicks--;
         }

         float basePitch = (float)Mth.clamp(
            -Math.toDegrees(Math.atan2(directionVector.y, Math.hypot(directionVector.x, directionVector.z))), -90.0, 90.0
         );
         float yawJitter = exactHitSnap ? 0.0F : waveA * this.randomFloat(11.0F, 14.0F) + randomAttackShift;
         float pitchJitter = exactHitSnap ? 0.0F : waveB * this.randomFloat(4.0F, 7.0F) + randomAttackShift;
         if (attackSnap) {
            this.basePolarPitch = basePitch;
         }

         float finalPitch = !playerGliding && this.pitchChangeActive ? -this.randomInRange(85.0F, 90.0F) : basePitch;
         Rotation newRotation = new Rotation(baseYaw + yawJitter, finalPitch + pitchJitter);
         this.apply(
            newRotation,
            playerGliding ? 360.0F : (attackSnap ? 120.0F : yawChangeSpeed),
            playerGliding
               ? 360.0F
               : (
                  attackSnap
                     ? 90.0F
                     : (
                        this.pitchChangeActive
                           ? this.randomFloat(120.0F, 170.0F)
                           : (fastSpeed ? this.randomFloat(120.0F, 170.0F) : this.randomFloat(6.0F, 8.0F))
                     )
               ),
            25.0F,
            25.0F,
            0,
            15,
            false,
            this
         );
         this.rotationYaw = newRotation.yaw();
         this.rotationPitch = newRotation.pitch();
      }
   }

   private Vec3 chooseAimPoint(AABB box) {
      if (box == null) {
         return this.mc().player.getEyePosition();
      } else {
         double[] whh = new double[]{box.maxX - box.minX, box.maxY - box.minY, (box.maxY - box.minY) / 1.1F};
         double[] xyz = new double[]{box.minX + whh[0] / 2.0, box.minY, box.minZ + whh[0] / 2.0};
         double[] diffs = new double[]{this.mc().player.getY() - xyz[1], this.horizontalDistance(xyz[0], xyz[2])};
         double ddtn = this.clamp(this.easeOutQuart((diffs[1] - whh[0] / 2.0) / (5.0 + whh[0] / 2.0)), 0.1, 0.95);
         double pca = this.clamp(ddtn * ddtn, 0.0, 1.0);
         double pitchPointHeight = this.clamp(whh[2] / 2.0 * pca + whh[2] / 2.0 * this.clamp(diffs[0] + pca, 0.0, 1.0), 0.0, whh[2]);
         Vec3 defaultVector = new Vec3(xyz[0], xyz[1] + pitchPointHeight, xyz[2]);
         if (whh[1] <= 1.0) {
            return defaultVector;
         } else {
            float factorDown = 1.0F - (float)Math.max(Math.min((diffs[1] - 2.0) / 3.0, 1.0), 0.0);
            Vec3 sortVector = new Vec3(
               this.mc().player.getX(),
               this.mc().player.getY() + 0.6F + this.interpolateDouble(pitchPointHeight, pitchPointHeight / 2.5, factorDown),
               this.mc().player.getZ()
            );
            Vec3 closestVisibleVector = this.sampleVisiblePoint(box, sortVector);
            return closestVisibleVector != null ? closestVisibleVector : defaultVector;
         }
      }
   }

   private Vec3 sampleVisiblePoint(AABB box, Vec3 sortVector) {
      double offsetXYZ = 0.01F;
      int maxPointsCountXZ = 17;
      int minPointsCountXZ = 5;
      int maxPointsCountY = 24;
      int minPointsCountY = 6;
      box = box.move(-offsetXYZ, -offsetXYZ, -offsetXYZ);
      double[] whh = new double[]{box.maxX - box.minX, box.maxY - box.minY, (box.maxY - box.minY) / 1.05};
      double[] xyz = new double[]{box.minX + whh[0] / 2.0, box.minY, box.minZ + whh[0] / 2.0};
      double[] xyz1 = new double[]{box.minX, box.minY, box.minZ};
      double[] xyz2 = new double[]{box.maxX, box.maxY, box.maxZ};
      float sqrtWhhCubeD2 = (float)Math.sqrt(whh[0] * whh[0] + whh[0] * whh[0] + whh[0] * whh[0]) / 2.0F;
      float factorCount = (float)(
         (1.0 - Math.min(this.mc().player.position().distanceTo(new Vec3(xyz[0], xyz[1], xyz[2])) / 5.0, 1.0))
            * Math.min(this.mc().player.position().distanceTo(new Vec3(xyz[0], this.mc().player.getY(), xyz[2])) / 0.6F, 1.0)
      );
      int pointsCountXZ = this.interpolateInt(minPointsCountXZ, maxPointsCountXZ, factorCount);
      int pointsCountY = this.interpolateInt(minPointsCountY, maxPointsCountY, factorCount);
      float scaleSeenCheck = 0.0F;
      Vec3 closestVisibleVector = null;
      double closestDistance = Double.MAX_VALUE;

      for (int xIndex = 0; xIndex < pointsCountXZ; xIndex++) {
         boolean edgeX = xIndex == 0 || xIndex == pointsCountXZ - 1;
         double x = this.interpolateDouble(xyz1[0], xyz2[0], (double)xIndex / (pointsCountXZ - 1));

         for (int zIndex = 0; zIndex < pointsCountXZ; zIndex++) {
            boolean edgeZ = zIndex == 0 || zIndex == pointsCountXZ - 1;
            double z = this.interpolateDouble(xyz1[2], xyz2[2], (double)zIndex / (pointsCountXZ - 1));

            for (int yIndex = 0; yIndex < pointsCountY; yIndex++) {
               boolean edgeY = yIndex == 0 || yIndex == pointsCountY - 1;
               double y = this.interpolateDouble(xyz1[1], xyz2[1], (double)yIndex / (pointsCountY - 1));
               Vec3 vector = new Vec3(x, y, z);
               if ((edgeX || edgeZ || edgeY)
                  && !(this.mc().player.position().distanceTo(vector.add(0.0, -this.mc().player.getEyeHeight(), 0.0)) < sqrtWhhCubeD2)
                  && this.isPointVisible(vector, scaleSeenCheck)) {
                  double currentDistance = vector.distanceTo(sortVector);
                  if (currentDistance < closestDistance) {
                     closestDistance = currentDistance;
                     closestVisibleVector = vector;
                  }
               }
            }
         }
      }

      return closestVisibleVector;
   }

   private boolean isPointVisible(Vec3 vector, float scale) {
      return scale == 0.0F
         ? this.hasLineOfSight(vector.x, vector.y, vector.z)
         : this.hasLineOfSight(vector.x, vector.y, vector.z)
            && this.hasLineOfSight(vector.x, vector.y + scale, vector.z)
            && this.hasLineOfSight(vector.x, vector.y - scale, vector.z)
            && this.hasLineOfSight(vector.x + scale, vector.y, vector.z)
            && this.hasLineOfSight(vector.x - scale, vector.y, vector.z)
            && this.hasLineOfSight(vector.x, vector.y, vector.z + scale)
            && this.hasLineOfSight(vector.x, vector.y, vector.z - scale);
   }

   private boolean hasLineOfSight(double x, double y, double z) {
      return this.mc().level != null
         && this.mc()
               .level
               .clip(new ClipContext(this.mc().player.getEyePosition(), new Vec3(x, y, z), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, this.mc().player))
               .getType()
            != Type.BLOCK;
   }

   private double horizontalDistance(double x, double z) {
      double dx = this.mc().player.getX() - x;
      double dz = this.mc().player.getZ() - z;
      return Mth.sqrt((float)(dx * dx + dz * dz));
   }

   private double easeOutQuart(double value) {
      value = this.clamp(value, 0.0, 1.0);
      return 1.0 - Math.pow(1.0 - value, 4.0);
   }

   private float randomInRange(float min, float max) {
      return min + ThreadLocalRandom.current().nextFloat() * (max - min);
   }

   private float randomFloat(float min, float max) {
      return min + ThreadLocalRandom.current().nextFloat() * (max - min);
   }

   private double clamp(double value, double min, double max) {
      return Math.min(max, Math.max(value, min));
   }

   private double interpolateDouble(double a, double b, double f) {
      return a + (b - a) * f;
   }

   private int interpolateInt(int a, int b, float f) {
      // The supplied recovered source routes this helper through a native bridge.
      return (int)(a+(b-a)*f);
   }
}
