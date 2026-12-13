package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source7046 {
   public Object[] f_super;
   private static double[] f_while;
   private static float[] f_static;
   private static boolean[] f_try;
   private static int[] f_long;
   private static byte[] f_transient;
   private static short[] f_double;
   private static long[] f_protected;

   private cg m_super(Source7061 var1, ORn var2, cg var3, cg var4, float var5, float var6, float var7) {
      for (float var12 : new float[]{0.82F, 0.66F, 0.48F, 0.3F}) {
         cg var13 = new cg(
            var3.m_protected() + OOCJ.m_const(var12, Source576f.m_super(var3.m_protected(), var4.m_protected()), var5),
            OOCJ.m_super(var3.m_super() + OOCJ.m_const(var12, var4.m_super() - var3.m_super(), var6), -90.0F, 90.0F)
         );
         if (var1.m_super(var2, var13)) {
            return var13;
         }
      }

      cg var14 = new cg(
         var3.m_protected() + ((Source576a)((Source576a)this.f_super[0])).m_super(true, var7 * 0.22F),
         OOCJ.m_super(var3.m_super() + ((Source576a)((Source576a)this.f_super[0])).m_super(false, var7 * 0.12F), -90.0F, 90.0F)
      );
      return var1.m_super(var2, var14) ? var14 : var4;
   }

   private OOjo m_super(OOCI var1, float var2, float var3, float var4) {
      return new OOjo(
         OOCJ.m_try(var2, var1.f_super, var1.f_try), OOCJ.m_try(var3, var1.f_while, var1.f_long), OOCJ.m_try(var4, var1.f_static, var1.f_transient)
      );
   }

   private float m_super(float var1, float var2, boolean var3) {
      float var4 = 9.0F - var2 * 1.6F + (var3 ? 2.2F : 0.0F);
      return Math.max(var1 * 3.0F, OOCJ.m_super(var4, 5.0F, 12.0F));
   }

   public void m_super() {
      Integer var5 = Integer.MIN_VALUE;
      this.f_super[5] = var5;
      Long var6 = 0L;
      this.f_super[6] = var6;
      Float var7 = 0.0F;
      this.f_super[7] = var7;
      Float var8 = 0.0F;
      this.f_super[8] = var8;
      Float var9 = 0.0F;
      this.f_super[9] = var9;
      Float var10 = 0.0F;
      this.f_super[10] = var10;
      Float var11 = 0.0F;
      this.f_super[11] = var11;
      Float var12 = 0.0F;
      this.f_super[12] = var12;
      Long var13 = 0L;
      this.f_super[13] = var13;
      Float var14 = 0.5F;
      this.f_super[14] = var14;
      Float var15 = 0.68F;
      this.f_super[15] = var15;
      Float var16 = 0.5F;
      this.f_super[16] = var16;
      Boolean var17 = false;
      this.f_super[17] = var17;
      Boolean var18 = false;
      this.f_super[18] = var18;
      Boolean var19 = false;
      this.f_super[19] = var19;
      ((Source576a)((Source576a)this.f_super[0])).m_super();
      ((Source704a)((Source704a)this.f_super[1])).m_super();
      ((Source704d)((Source704d)this.f_super[2])).m_while();
      ((Source7044)((Source7044)this.f_super[3])).m_super();
      ((Source7072)((Source7072)this.f_super[4])).m_super();
   }

   private cg m_super(Source7061 var1, ORn var2, cg var3, cg var4, float var5, float var6, boolean var7, boolean var8) {
      float var9 = this.m_super(var5, var6, true, var8);
      float var10 = this.m_super(var5, var6, true);
      cg var11 = Source576f.m_super(this.m_super(Source7057.m_try(var2), true));
      float var12 = var11.m_super() - var3.m_super();
      float[] var13 = new float[]{
         0.0F,
         ((Source576a)((Source576a)this.f_super[0])).m_while() * var5 * ((Source576a)((Source576a)this.f_super[0])).m_while(1.0F, 3.0F),
         -((Source576a)((Source576a)this.f_super[0])).m_while() * var5 * ((Source576a)((Source576a)this.f_super[0])).m_while(1.0F, 3.0F),
         7.5F,
         -7.5F,
         15.0F,
         -15.0F,
         26.0F,
         -26.0F,
         OOCJ.m_super(Source576f.m_super(var3.m_protected(), var4.m_protected()), -var9, var9)
      };
      float[] var14 = new float[]{
         OOCJ.m_super(var12, -var10, var10),
         0.0F,
         OOCJ.m_super(var4.m_super() - var3.m_super(), -var10, var10),
         OOCJ.m_super(var12 * 0.58F, -var10, var10),
         OOCJ.m_super(var12 - 2.8F, -var10, var10),
         OOCJ.m_super(var12 - 5.0F, -var10, var10)
      };
      cg var15 = null;
      double var16 = Double.MAX_VALUE;

      for (float var21 : var13) {
         for (float var25 : var14) {
            cg var28 = new cg(var3.m_protected() + var21, OOCJ.m_super(var3.m_super() + var25, -90.0F, 90.0F));
            double var26;
            if (var1.m_super(var2, var28) && (var26 = Math.abs(var21) * 1.35 + Math.abs(var25) * 0.72) < var16) {
               var15 = var28;
               var16 = var26;
            }
         }
      }

      return var15 != null ? var15 : this.m_super(var3, var11, var9, var10);
   }

   private boolean m_super(OOCI var1, OOjo var2, double var3) {
      boolean var5 = var1.m_super(0.025).m_try(var2);
      int var6 = var2.f_while >= var1.f_super - 0.34
            && var2.f_while <= var1.f_try + 0.34
            && var2.f_try >= var1.f_static - 0.34
            && var2.f_try <= var1.f_transient + 0.34
            && var2.f_static >= var1.f_while - 0.45
            && var2.f_static <= var1.f_long + 0.95
         ? 1
         : 0;
      return var5 || var6 != 0 || var3 <= 0.82;
   }

   private cg m_super(Source7061 var1, ORn var2, cg var3, cg var4, float var5, float var6, boolean var7, boolean var8, boolean var9) {
      float var11 = this.m_super(var5, var6, var7, var8);
      float var10;
      cg var12 = this.m_super(var3, var4, var11, var10 = this.m_super(var5, var6, var7));
      if (var1.m_super(var2, var12)) {
         return var12;
      } else {
         cg var13 = this.m_super(var3, Source576f.m_super(this.m_super(Source7057.m_try(var2), true)), var11, var10);
         if (var1.m_super(var2, var13)) {
            return var13;
         } else {
            cg var14 = this.m_super(var3, Source576f.m_super(Source7057.m_static(var2)), var11 * 1.18F, var10);
            if (var1.m_super(var2, var14)) {
               return var14;
            } else {
               return var9 && var1.m_super(var2, var3) ? this.m_super(var1, var2, var3, var5, var8) : var12;
            }
         }
      }
   }

   private float m_super(OOjo var1, boolean var2) {
      if (!var2) {
         Float var9 = (Float)((Float)this.f_super[8]) * 0.72F;
         this.f_super[8] = var9;
         Boolean var10 = false;
         this.f_super[17] = var10;
         return 0.0F;
      } else {
         float var3 = (float)Math.toDegrees(
            Math.atan2(((yY)((uy)Source7061.f_super[0]).f_while[54]).Pq() - var1.f_try, ((yY)((uy)Source7061.f_super[0]).f_while[54]).UC() - var1.f_while)
         );
         float var4 = ((Boolean)this.f_super[17]) ? Source576f.m_super((Float)((Float)this.f_super[7]), var3) : 0.0F;
         Float var11 = var3;
         this.f_super[7] = var11;
         Boolean var12 = true;
         this.f_super[17] = var12;
         Float var13 = (Float)((Float)this.f_super[8]) * 0.68F + OOCJ.m_super(Math.abs(var4) / 18.0F, 0.0F, 1.0F) * 0.32F;
         this.f_super[8] = var13;
         return var4;
      }
   }

   public Source7051 m_super(
      Source7061 var1,
      ORn var2,
      cg var3,
      cg var4,
      float var5,
      float var6,
      double var7,
      boolean var9,
      boolean var10,
      boolean var11,
      boolean var12,
      boolean var13,
      boolean var14
   ) {
      if ((yY)((uy)Source7061.f_super[0]).f_while[54] != null && var1 != null && var2 != null && var3 != null && var4 != null) {
         if ((Integer)((Integer)this.f_super[5]) != var2.PS()) {
            this.m_super(var2.PS());
         }

         float var16 = (float)Math.max(var7, 0.035F);
         OOjo var17 = Source7057.m_static(var2);
         OOjo var18 = ((yY)((uy)Source7061.f_super[0]).f_while[54]).m_this(1.0F);
         OOCI var19 = Source7057.m_try(var2);
         double var20 = Math.hypot(
            ((yY)((uy)Source7061.f_super[0]).f_while[54]).UC() - var17.f_while, ((yY)((uy)Source7061.f_super[0]).f_while[54]).Pq() - var17.f_try
         );
         double var22 = var18.m_transient(var17);
         float var24 = var1.m_super(var2);
         int var25 = var20 <= Math.min(2.85, var24 + 0.45F) && var22 <= var24 + 1.35F ? 1 : 0;
         float var26 = this.m_super(var17, (var25 != 0));
         Boolean var39 = false;
         this.f_super[19] = var39;
         boolean var27 = this.m_super(var19, var18, var20);
         boolean var28 = ((Source7072)((Source7072)this.f_super[4])).m_super(var2, var19, var18, var20, var24);
         float var29 = OOCJ.m_super((float)((2.85 - var20) / 1.65) + (var28 ? 0.22F : 0.0F), 0.0F, 1.0F);
         if (!((Source704d)((Source704d)this.f_super[2])).m_super(var1, var2, var3, var4, var19, var18, var17, var20, var22, var24, (var25 != 0), var27, var28, var10)) {
            return new Source7051(var4, var5, var6, var9, var11, var12, false, false, var29, var27, var28);
         }

         float var30 = Source576f.m_super(var3.m_protected(), var4.m_protected());
         float var31 = var4.m_super() - var3.m_super();
         int var15 = Math.abs(var30) > OOCJ.m_super(96.0F - var29 * 18.0F, 72.0F, 96.0F) ? 1 : 0;
         Source7075 var33 = ((Source7044)((Source7044)this.f_super[3])).m_super(var3, var4, var16, var29, var26, var27, var10, var12, var13, var5, var6);
         if (var33.m_while() && !var10) {
            this.m_super(var3, var33.m_super());
            return new Source7051(var33.m_super(), var33.m_try(), var33.m_static(), false, false, true, true, true, var29, var27, var28);
         }

         if (var10) {
            if (var15 != 0 && var27) {
               cg var41 = this.m_super(var1, var2, var3, var16, var13);
               this.m_super(var3, var41);
               return new Source7051(var41, var5, var6, var9 && !var28, false, false, false, true, var29, var27, var28);
            } else {
               cg var40 = this.m_super(var1, var2, var3, var4, var16, var29, var26, true, var27, var12 || var28, var13, var14);
               return new Source7051(var40, var5, var6, var9 && !var28, false, var12 || (Boolean)((Boolean)this.f_super[19]) || var28, false, true, var29, var27, var28);
            }
         } else if (var27 && var15 != 0) {
            cg var34 = this.m_super(var1, var2, var3, var4, var16, var29, var12, var13);
            return new Source7051(var34, var5, var6, false, false, true, false, true, var29, var27, var28);
         } else {
            return new Source7051(
               this.m_super(var1, var2, var3, var4, var16, var29, var26, false, var27, var12 || var28, var13, var14),
               var5,
               var6,
               var9 && !var28,
               var11,
               var12 || (Boolean)((Boolean)this.f_super[19]) || var28,
               false,
               true,
               var29,
               var27,
               var28
            );
         }
      } else {
         return new Source7051(var4, var5, var6, var9, var11, var12);
      }
   }

   private OOjo m_super(OOCI var1, boolean var2) {
      long var3 = System.currentTimeMillis();
      if (var2 || var3 >= (Long)((Long)this.f_super[13])) {
         float var5 = ((Source576a)((Source576a)this.f_super[0])).m_while();
         Float var10 = OOCJ.m_super(0.5F + var5 * ((Source576a)((Source576a)this.f_super[0])).m_while(0.08F, 0.28F), 0.2F, 0.8F);
         this.f_super[14] = var10;
         Float var11 = ((Source576a)((Source576a)this.f_super[0])).m_while(0.58F, 0.86F);
         this.f_super[15] = var11;
         Float var12 = OOCJ.m_super(0.5F + ((Source576a)((Source576a)this.f_super[0])).m_while(-0.24F, 0.24F), 0.2F, 0.8F);
         this.f_super[16] = var12;
         Long var13 = var3 + (long)((Source576a)((Source576a)this.f_super[0])).m_while(58.0F, 155.0F);
         this.f_super[13] = var13;
      }

      return this.m_super(var1, (Float)((Float)this.f_super[14]), (Float)((Float)this.f_super[15]), (Float)((Float)this.f_super[16]));
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ -8024810306097119995L;
   }

   private float m_super(float var1, float var2, boolean var3, boolean var4, boolean var5) {
      float var6 = var1 * (!var4 && !var5 ? 9.0F : 14.0F);
      float var7 = var2 * (var3 ? 0.66F : 0.84F);
      return Math.max(var6, var7);
   }

   private cg m_super(Source7061 var1, ORn var2, cg var3, float var4, boolean var5) {
      long var7 = System.currentTimeMillis();
      if (var7 >= (Long)((Long)this.f_super[6])) {
         float var9 = var5 ? 1.0F : 0.0F;
         Float var14 = ((Source576a)((Source576a)this.f_super[0])).m_super(true, var4 * (0.55F + var9 * 0.25F));
         this.f_super[9] = var14;
         Float var15 = ((Source576a)((Source576a)this.f_super[0])).m_super(false, var4 * (0.22F + var9 * 0.12F));
         this.f_super[10] = var15;
         Long var16 = var7 + (long)((Source576a)((Source576a)this.f_super[0])).m_while(var5 ? 90.0F : 145.0F, var5 ? 210.0F : 360.0F);
         this.f_super[6] = var16;
      }

      cg var6;
      return var1.m_super(
            var2, var6 = new cg(var3.m_protected() + (Float)((Float)this.f_super[9]), OOCJ.m_super(var3.m_super() + (Float)((Float)this.f_super[10]), -90.0F, 90.0F))
         )
         ? var6
         : var3;
   }

   private void m_super(int var1) {
      Integer var6 = var1;
      this.f_super[5] = var6;
      Long var7 = 0L;
      this.f_super[6] = var7;
      Float var8 = 0.0F;
      this.f_super[7] = var8;
      Float var9 = 0.0F;
      this.f_super[8] = var9;
      Float var10 = 0.0F;
      this.f_super[9] = var10;
      Float var11 = 0.0F;
      this.f_super[10] = var11;
      Float var12 = 0.0F;
      this.f_super[11] = var12;
      Float var13 = 0.0F;
      this.f_super[12] = var13;
      Long var14 = 0L;
      this.f_super[13] = var14;
      Float var15 = 0.5F;
      this.f_super[14] = var15;
      Float var16 = 0.68F;
      this.f_super[15] = var16;
      Float var17 = 0.5F;
      this.f_super[16] = var17;
      Boolean var18 = false;
      this.f_super[17] = var18;
      Boolean var19 = false;
      this.f_super[18] = var19;
      Boolean var20 = false;
      this.f_super[19] = var20;
      ((Source576a)((Source576a)this.f_super[0])).m_super();
      ((Source704a)((Source704a)this.f_super[1])).m_super();
      ((Source704d)((Source704d)this.f_super[2])).m_while();
      ((Source7044)((Source7044)this.f_super[3])).m_super();
      ((Source7072)((Source7072)this.f_super[4])).m_super();
   }

   private float m_super(float var1, float var2, boolean var3, boolean var4) {
      float var5 = 42.0F - var2 * 7.5F - (Float)((Float)this.f_super[8]) * 4.5F;
      if (var3) {
         var5 += 10.0F;
      }

      if (var4) {
         var5 += 4.0F;
      }

      return Math.max(var1 * 10.0F, OOCJ.m_super(var5, 26.0F, var3 ? 56.0F : 46.0F));
   }

   private void m_super(cg var1, cg var2) {
      Float var7 = Source576f.m_super(var1.m_protected(), var2.m_protected());
      this.f_super[11] = var7;
      Float var8 = var2.m_super() - var1.m_super();
      this.f_super[12] = var8;
      Boolean var9 = true;
      this.f_super[18] = var9;
   }

   private cg m_super(
      Source7061 var1, ORn var2, cg var3, cg var4, float var5, float var6, float var7, boolean var8, boolean var9, boolean var10, boolean var11, boolean var12
   ) {
      float var13 = Source576f.m_super(var3.m_protected(), var4.m_protected());
      float var14 = var4.m_super() - var3.m_super();
      float var15 = Math.abs(var13);
      float var16 = Math.abs(var14);
      if (var15 <= var5 * 0.8F && var16 <= var5 * 0.55F) {
         cg var31 = this.m_super(var1, var2, var3, var4, var5, var8, var11);
         this.m_super(var3, var31);
         return var31;
      }

      Source7058 var17 = ((Source704a)((Source704a)this.f_super[1])).m_super(var13, var14, var5, var6, (Float)((Float)this.f_super[8]), var7, var8, var9, var10, var11, var12);
      float var18 = var17.m_super();
      float var19 = var17.m_interface();
      float var20 = var17.m_try();
      float var21 = var17.m_long();
      float var22 = var17.m_double();
      float var23 = var17.m_static();
      Boolean var30 = var17.m_protected();
      this.f_super[19] = var30;
      var22 = this.m_super(var22, var13, var18, var20);
      var23 = this.m_super(var23, var14, var19, var21);
      if ((Boolean)((Boolean)this.f_super[18]) && !var17.m_while()) {
         float var24 = this.m_while(var5, var15, var8, var10, var11) * var17.m_const();
         float var25 = this.m_super(var5, var16, var8, var10, var11) * var17.m_transient();
         var22 = (Float)((Float)this.f_super[11]) + OOCJ.m_super(var22 - (Float)((Float)this.f_super[11]), -var24, var24);
         var23 = (Float)((Float)this.f_super[12]) + OOCJ.m_super(var23 - (Float)((Float)this.f_super[12]), -var25, var25);
         var22 = this.m_super(var22, var13, var18, var20);
         var23 = this.m_super(var23, var14, var19, var21);
      }

      cg var36 = new cg(var3.m_protected() + var22, OOCJ.m_super(var3.m_super() + var23, -90.0F, 90.0F));
      if (var8 && !var1.m_super(var2, var36)) {
         var36 = this.m_super(var1, var2, var3, var4, var22, var23, var5);
      }

      this.m_super(var3, var36);
      return var36;
   }

   private cg m_super(Source7061 var1, ORn var2, cg var3, cg var4, float var5, boolean var6, boolean var7) {
      long var8 = System.currentTimeMillis();
      if (var8 >= (Long)((Long)this.f_super[6])) {
         float var10 = var7 ? 1.0F : 0.0F;
         Float var15 = ((Source576a)((Source576a)this.f_super[0])).m_super(true, var5 * (0.28F + var10 * 0.18F));
         this.f_super[9] = var15;
         Float var16 = ((Source576a)((Source576a)this.f_super[0])).m_super(false, var5 * (0.16F + var10 * 0.08F));
         this.f_super[10] = var16;
         Long var17 = var8 + (long)((Source576a)((Source576a)this.f_super[0])).m_while(var7 ? 65.0F : 105.0F, var7 ? 150.0F : 260.0F);
         this.f_super[6] = var17;
      }

      cg var18 = new cg(var4.m_protected() + (Float)((Float)this.f_super[9]), OOCJ.m_super(var4.m_super() + (Float)((Float)this.f_super[10]), -90.0F, 90.0F));
      return var6 && !var1.m_super(var2, var18) ? var4 : var18;
   }

   private cg m_super(cg var1, cg var2, float var3, float var4) {
      float var5 = Source576f.m_super(var1.m_protected(), var2.m_protected());
      float var6 = var2.m_super() - var1.m_super();
      return new cg(var1.m_protected() + OOCJ.m_super(var5, -var3, var3), OOCJ.m_super(var1.m_super() + OOCJ.m_super(var6, -var4, var4), -90.0F, 90.0F));
   }

   private float m_super(float var1, float var2, float var3, float var4) {
      float var5 = Math.abs(var2);
      if (var5 <= 1.0E-4F) {
         return var1;
      }

      float var6 = Math.signum(var2);
      if (Math.signum(var1) != var6) {
         return var2 * var3;
      }

      float var7 = var5 * var3;
      return Math.abs(var1) < var7 ? var6 * var7 : OOCJ.m_super(var1, -var5 * var4, var5 * var4);
   }

   private float m_while(float var1, float var2, boolean var3, boolean var4, boolean var5) {
      float var6 = var1 * (!var4 && !var5 ? 24.0F : 34.0F);
      float var7 = var2 * (var3 ? 0.72F : 0.92F);
      return Math.max(var6, var7);
   }

   public boolean m_while() {
      return ((Source704d)((Source704d)this.f_super[2])).m_super();
   }

   private static int m_while(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ 1986102592;
   }

   public Source7046() {
      this.m_interface();
      Source576a var5 = new Source576a();
      this.f_super[0] = var5;
      Source704a var6 = new Source704a();
      this.f_super[1] = var6;
      Source704d var7 = new Source704d();
      this.f_super[2] = var7;
      Source7044 var8 = new Source7044();
      this.f_super[3] = var8;
      Source7072 var9 = new Source7072();
      this.f_super[4] = var9;
      Integer var10 = Integer.MIN_VALUE;
      this.f_super[5] = var10;
      Float var11 = 0.5F;
      this.f_super[14] = var11;
      Float var12 = 0.68F;
      this.f_super[15] = var12;
      Float var13 = 0.5F;
      this.f_super[16] = var13;
   }

   static {
      ntfClinit();
   }

   private void m_interface() {
      Object[] var1 = this.f_super;
      if (var1 == null) {
         byte[] var2 = f_transient;
         Object[] var3 = new Object[20];
         this.f_super = var3;
         Object[] var4 = this.f_super;
         byte[] var5 = f_transient;
         boolean[] var6 = f_try;
         Integer var7 = 0;
         var4[5] = var7;
         byte[] var8 = f_transient;
         long[] var9 = f_protected;
         Long var10 = 0L;
         var4[6] = var10;
         byte[] var11 = f_transient;
         float[] var12 = f_static;
         Float var13 = 0.0F;
         var4[7] = var13;
         byte[] var14 = f_transient;
         float[] var15 = f_static;
         Float var16 = 0.0F;
         var4[8] = var16;
         byte[] var17 = f_transient;
         float[] var18 = f_static;
         Float var19 = 0.0F;
         var4[9] = var19;
         byte[] var20 = f_transient;
         float[] var21 = f_static;
         Float var22 = 0.0F;
         var4[10] = var22;
         byte[] var23 = f_transient;
         float[] var24 = f_static;
         Float var25 = 0.0F;
         var4[11] = var25;
         byte[] var26 = f_transient;
         float[] var27 = f_static;
         Float var28 = 0.0F;
         var4[12] = var28;
         byte[] var29 = f_transient;
         long[] var30 = f_protected;
         Long var31 = 0L;
         var4[13] = var31;
         byte[] var32 = f_transient;
         float[] var33 = f_static;
         Float var34 = 0.0F;
         var4[14] = var34;
         byte[] var35 = f_transient;
         float[] var36 = f_static;
         Float var37 = 0.0F;
         var4[15] = var37;
         byte[] var38 = f_transient;
         float[] var39 = f_static;
         Float var40 = 0.0F;
         var4[16] = var40;
         byte[] var41 = f_transient;
         boolean[] var42 = f_try;
         Boolean var43 = false;
         var4[17] = var43;
         byte[] var44 = f_transient;
         boolean[] var45 = f_try;
         Boolean var46 = false;
         var4[18] = var46;
         byte[] var47 = f_transient;
         boolean[] var48 = f_try;
         Boolean var49 = false;
         var4[19] = var49;
      }
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[127];
        short[] sArray2 = f_double = sArray;
        sArray2[0] = 0;
        sArray2[1] = 1;
        sArray2[2] = 2;
        sArray2[3] = 3;
        sArray2[4] = 4;
        sArray2[5] = 5;
        sArray2[6] = 14;
        sArray2[7] = 15;
        sArray2[8] = 16;
        sArray2[9] = 5;
        sArray2[10] = 6;
        sArray2[11] = 7;
        sArray2[12] = 8;
        sArray2[13] = 9;
        sArray2[14] = 10;
        sArray2[15] = 11;
        sArray2[16] = 12;
        sArray2[17] = 13;
        sArray2[18] = 14;
        sArray2[19] = 15;
        sArray2[20] = 16;
        sArray2[21] = 17;
        sArray2[22] = 18;
        sArray2[23] = 19;
        sArray2[24] = 0;
        sArray2[25] = 1;
        sArray2[26] = 2;
        sArray2[27] = 3;
        sArray2[28] = 4;
        sArray2[29] = 2;
        sArray2[30] = 0;
        sArray2[31] = 54;
        sArray2[32] = 5;
        sArray2[33] = 0;
        sArray2[34] = 54;
        sArray2[35] = 0;
        sArray2[36] = 54;
        sArray2[37] = 0;
        sArray2[38] = 54;
        sArray2[39] = 19;
        sArray2[40] = 4;
        sArray2[41] = 2;
        sArray2[42] = 3;
        sArray2[43] = 19;
        sArray2[44] = 19;
        sArray2[45] = 5;
        sArray2[46] = 6;
        sArray2[47] = 7;
        sArray2[48] = 8;
        sArray2[49] = 9;
        sArray2[50] = 10;
        sArray2[51] = 11;
        sArray2[52] = 12;
        sArray2[53] = 13;
        sArray2[54] = 14;
        sArray2[55] = 15;
        sArray2[56] = 16;
        sArray2[57] = 17;
        sArray2[58] = 18;
        sArray2[59] = 19;
        sArray2[60] = 0;
        sArray2[61] = 1;
        sArray2[62] = 2;
        sArray2[63] = 3;
        sArray2[64] = 4;
        sArray2[65] = 6;
        sArray2[66] = 0;
        sArray2[67] = 9;
        sArray2[68] = 0;
        sArray2[69] = 10;
        sArray2[70] = 0;
        sArray2[71] = 6;
        sArray2[72] = 9;
        sArray2[73] = 10;
        sArray2[74] = 1;
        sArray2[75] = 8;
        sArray2[76] = 19;
        sArray2[77] = 18;
        sArray2[78] = 11;
        sArray2[79] = 11;
        sArray2[80] = 12;
        sArray2[81] = 12;
        sArray2[82] = 6;
        sArray2[83] = 0;
        sArray2[84] = 9;
        sArray2[85] = 0;
        sArray2[86] = 10;
        sArray2[87] = 0;
        sArray2[88] = 6;
        sArray2[89] = 9;
        sArray2[90] = 10;
        sArray2[91] = 0;
        sArray2[92] = 0;
        sArray2[93] = 11;
        sArray2[94] = 12;
        sArray2[95] = 18;
        sArray2[96] = 0;
        sArray2[97] = 0;
        sArray2[98] = 0;
        sArray2[99] = 0;
        sArray2[100] = 13;
        sArray2[101] = 0;
        sArray2[102] = 0;
        sArray2[103] = 14;
        sArray2[104] = 0;
        sArray2[105] = 15;
        sArray2[106] = 0;
        sArray2[107] = 16;
        sArray2[108] = 0;
        sArray2[109] = 13;
        sArray2[110] = 14;
        sArray2[111] = 15;
        sArray2[112] = 16;
        sArray2[113] = 8;
        sArray2[114] = 8;
        sArray2[115] = 8;
        sArray2[116] = 17;
        sArray2[117] = 0;
        sArray2[118] = 54;
        sArray2[119] = 0;
        sArray2[120] = 54;
        sArray2[121] = 17;
        sArray2[122] = 7;
        sArray2[123] = 7;
        sArray2[124] = 17;
        sArray2[125] = 8;
        sArray2[126] = 8;
        byte[] byArray = new byte[33];
        byte[] byArray2 = f_transient = byArray;
        byArray2[0] = 4;
        byArray2[1] = 2;
        byArray2[2] = 3;
        byArray2[3] = 10;
        byArray2[4] = 2;
        byArray2[5] = 3;
        byArray2[6] = 4;
        byArray2[7] = 5;
        byArray2[8] = 6;
        byArray2[9] = 7;
        byArray2[10] = 8;
        byArray2[11] = 9;
        byArray2[12] = 6;
        byArray2[13] = 2;
        byArray2[14] = 3;
        byArray2[15] = 4;
        byArray2[16] = 5;
        byArray2[17] = 20;
        byArray2[18] = 5;
        byArray2[19] = 6;
        byArray2[20] = 7;
        byArray2[21] = 8;
        byArray2[22] = 9;
        byArray2[23] = 10;
        byArray2[24] = 11;
        byArray2[25] = 12;
        byArray2[26] = 13;
        byArray2[27] = 14;
        byArray2[28] = 15;
        byArray2[29] = 16;
        byArray2[30] = 17;
        byArray2[31] = 18;
        byArray2[32] = 19;
        int[] nArray = new int[2];
        int[] nArray2 = f_long = nArray;
        nArray2[0] = Integer.MIN_VALUE;
        nArray2[1] = Integer.MIN_VALUE;
        double[] dArray = new double[15];
        double[] dArray2 = f_while = dArray;
        dArray2[0] = 0.035f;
        dArray2[1] = 2.85;
        dArray2[2] = 2.85;
        dArray2[3] = 1.65;
        dArray2[4] = 0.025;
        dArray2[5] = 0.34;
        dArray2[6] = 0.34;
        dArray2[7] = 0.34;
        dArray2[8] = 0.34;
        dArray2[9] = 0.45;
        dArray2[10] = 0.95;
        dArray2[11] = 0.82;
        dArray2[12] = Double.MAX_VALUE;
        dArray2[13] = 1.35;
        dArray2[14] = 0.72;
        float[] fArray = new float[146];
        float[] fArray2 = f_static = fArray;
        fArray2[0] = 0.5f;
        fArray2[1] = 0.68f;
        fArray2[2] = 0.5f;
        fArray2[3] = 0.0f;
        fArray2[4] = 0.0f;
        fArray2[5] = 0.0f;
        fArray2[6] = 0.0f;
        fArray2[7] = 0.0f;
        fArray2[8] = 0.0f;
        fArray2[9] = 0.5f;
        fArray2[10] = 0.68f;
        fArray2[11] = 0.5f;
        fArray2[12] = 1.0f;
        fArray2[13] = 0.45f;
        fArray2[14] = 1.35f;
        fArray2[15] = 0.22f;
        fArray2[16] = 0.0f;
        fArray2[17] = 0.0f;
        fArray2[18] = 1.0f;
        fArray2[19] = 96.0f;
        fArray2[20] = 18.0f;
        fArray2[21] = 72.0f;
        fArray2[22] = 96.0f;
        fArray2[23] = 0.0f;
        fArray2[24] = 0.0f;
        fArray2[25] = 0.0f;
        fArray2[26] = 0.0f;
        fArray2[27] = 0.0f;
        fArray2[28] = 0.0f;
        fArray2[29] = 0.5f;
        fArray2[30] = 0.68f;
        fArray2[31] = 0.5f;
        fArray2[32] = 1.0f;
        fArray2[33] = 0.0f;
        fArray2[34] = 0.55f;
        fArray2[35] = 0.25f;
        fArray2[36] = 0.22f;
        fArray2[37] = 0.12f;
        fArray2[38] = 90.0f;
        fArray2[39] = 145.0f;
        fArray2[40] = 210.0f;
        fArray2[41] = 360.0f;
        fArray2[42] = -90.0f;
        fArray2[43] = 90.0f;
        fArray2[44] = 0.8f;
        fArray2[45] = 0.55f;
        fArray2[46] = -90.0f;
        fArray2[47] = 90.0f;
        fArray2[48] = 1.0f;
        fArray2[49] = 0.0f;
        fArray2[50] = 0.28f;
        fArray2[51] = 0.18f;
        fArray2[52] = 0.16f;
        fArray2[53] = 0.08f;
        fArray2[54] = 65.0f;
        fArray2[55] = 105.0f;
        fArray2[56] = 150.0f;
        fArray2[57] = 260.0f;
        fArray2[58] = -90.0f;
        fArray2[59] = 90.0f;
        fArray2[60] = 0.82f;
        fArray2[61] = 0.66f;
        fArray2[62] = 0.48f;
        fArray2[63] = 0.3f;
        fArray2[64] = -90.0f;
        fArray2[65] = 90.0f;
        fArray2[66] = 0.22f;
        fArray2[67] = 0.12f;
        fArray2[68] = -90.0f;
        fArray2[69] = 90.0f;
        fArray2[70] = 34.0f;
        fArray2[71] = 24.0f;
        fArray2[72] = 0.72f;
        fArray2[73] = 0.92f;
        fArray2[74] = 14.0f;
        fArray2[75] = 9.0f;
        fArray2[76] = 0.66f;
        fArray2[77] = 0.84f;
        fArray2[78] = 1.0E-4f;
        fArray2[79] = 1.18f;
        fArray2[80] = 0.0f;
        fArray2[81] = 1.0f;
        fArray2[82] = 3.0f;
        fArray2[83] = 1.0f;
        fArray2[84] = 3.0f;
        fArray2[85] = 7.5f;
        fArray2[86] = -7.5f;
        fArray2[87] = 15.0f;
        fArray2[88] = -15.0f;
        fArray2[89] = 26.0f;
        fArray2[90] = -26.0f;
        fArray2[91] = 0.0f;
        fArray2[92] = 0.58f;
        fArray2[93] = 2.8f;
        fArray2[94] = 5.0f;
        fArray2[95] = -90.0f;
        fArray2[96] = 90.0f;
        fArray2[97] = 0.5f;
        fArray2[98] = 0.08f;
        fArray2[99] = 0.28f;
        fArray2[100] = 0.2f;
        fArray2[101] = 0.8f;
        fArray2[102] = 0.58f;
        fArray2[103] = 0.86f;
        fArray2[104] = 0.5f;
        fArray2[105] = -0.24f;
        fArray2[106] = 0.24f;
        fArray2[107] = 0.2f;
        fArray2[108] = 0.8f;
        fArray2[109] = 58.0f;
        fArray2[110] = 155.0f;
        fArray2[111] = -90.0f;
        fArray2[112] = 90.0f;
        fArray2[113] = 42.0f;
        fArray2[114] = 7.5f;
        fArray2[115] = 4.5f;
        fArray2[116] = 10.0f;
        fArray2[117] = 4.0f;
        fArray2[118] = 10.0f;
        fArray2[119] = 26.0f;
        fArray2[120] = 56.0f;
        fArray2[121] = 46.0f;
        fArray2[122] = 9.0f;
        fArray2[123] = 1.6f;
        fArray2[124] = 2.2f;
        fArray2[125] = 0.0f;
        fArray2[126] = 3.0f;
        fArray2[127] = 5.0f;
        fArray2[128] = 12.0f;
        fArray2[129] = 0.72f;
        fArray2[130] = 0.0f;
        fArray2[131] = 0.0f;
        fArray2[132] = 0.68f;
        fArray2[133] = 18.0f;
        fArray2[134] = 0.0f;
        fArray2[135] = 1.0f;
        fArray2[136] = 0.32f;
        fArray2[137] = 0.0f;
        fArray2[138] = 0.0f;
        fArray2[139] = 0.0f;
        fArray2[140] = 0.0f;
        fArray2[141] = 0.0f;
        fArray2[142] = 0.0f;
        fArray2[143] = 0.0f;
        fArray2[144] = 0.0f;
        fArray2[145] = 0.0f;
        long[] lArray = new long[6];
        long[] lArray2 = f_protected = lArray;
        lArray2[0] = 0L;
        lArray2[1] = 0L;
        lArray2[2] = 0L;
        lArray2[3] = 0L;
        lArray2[4] = 0L;
        lArray2[5] = 0L;
        boolean[] blArray = new boolean[78];
        boolean[] blArray2 = f_try = blArray;
        blArray2[0] = false;
        blArray2[1] = false;
        blArray2[2] = false;
        blArray2[3] = true;
        blArray2[4] = false;
        blArray2[5] = false;
        blArray2[6] = false;
        blArray2[7] = false;
        blArray2[8] = true;
        blArray2[9] = false;
        blArray2[10] = false;
        blArray2[11] = false;
        blArray2[12] = true;
        blArray2[13] = true;
        blArray2[14] = true;
        blArray2[15] = true;
        blArray2[16] = false;
        blArray2[17] = false;
        blArray2[18] = false;
        blArray2[19] = false;
        blArray2[20] = true;
        blArray2[21] = true;
        blArray2[22] = true;
        blArray2[23] = false;
        blArray2[24] = true;
        blArray2[25] = false;
        blArray2[26] = false;
        blArray2[27] = true;
        blArray2[28] = false;
        blArray2[29] = false;
        blArray2[30] = true;
        blArray2[31] = false;
        blArray2[32] = false;
        blArray2[33] = true;
        blArray2[34] = false;
        blArray2[35] = true;
        blArray2[36] = false;
        blArray2[37] = true;
        blArray2[38] = false;
        blArray2[39] = true;
        blArray2[40] = false;
        blArray2[41] = true;
        blArray2[42] = false;
        blArray2[43] = false;
        blArray2[44] = true;
        blArray2[45] = true;
        blArray2[46] = false;
        blArray2[47] = true;
        blArray2[48] = false;
        blArray2[49] = false;
        blArray2[50] = false;
        blArray2[51] = false;
        blArray2[52] = true;
        blArray2[53] = false;
        blArray2[54] = true;
        blArray2[55] = false;
        blArray2[56] = false;
        blArray2[57] = true;
        blArray2[58] = false;
        blArray2[59] = true;
        blArray2[60] = false;
        blArray2[61] = true;
        blArray2[62] = true;
        blArray2[63] = true;
        blArray2[64] = true;
        blArray2[65] = true;
        blArray2[66] = false;
        blArray2[67] = true;
        blArray2[68] = false;
        blArray2[69] = true;
        blArray2[70] = false;
        blArray2[71] = false;
        blArray2[72] = false;
        blArray2[73] = true;
        blArray2[74] = false;
        blArray2[75] = false;
        blArray2[76] = false;
        blArray2[77] = false;
    }
}
