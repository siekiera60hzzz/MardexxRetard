package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source5776 {
   private static boolean[] f_while;
   private static byte[] f_static;
   private static float[] f_try;
   private static long[] f_long;
   private static short[] f_transient;
   private static double[] f_double;
   public Object[] f_super;

   private void m_double() {
      Object[] var1 = this.f_super;
      if (var1 == null) {
         byte[] var2 = f_static;
         Object[] var3 = new Object[19];
         this.f_super = var3;
         Object[] var4 = this.f_super;
         byte[] var5 = f_static;
         long[] var6 = f_long;
         Long var7 = 0L;
         var4[12] = var7;
         byte[] var8 = f_static;
         float[] var9 = f_try;
         Float var10 = 0.0F;
         var4[13] = var10;
         byte[] var11 = f_static;
         float[] var12 = f_try;
         Float var13 = 0.0F;
         var4[14] = var13;
         byte[] var14 = f_static;
         float[] var15 = f_try;
         Float var16 = 0.0F;
         var4[15] = var16;
         byte[] var17 = f_static;
         boolean[] var18 = f_while;
         Integer var19 = 0;
         var4[16] = var19;
         byte[] var20 = f_static;
         boolean[] var21 = f_while;
         Integer var22 = 0;
         var4[17] = var22;
         byte[] var23 = f_static;
         boolean[] var24 = f_while;
         Integer var25 = 0;
         var4[18] = var25;
      }
   }

   private float m_super(float var1, float var2, float var3, boolean var4) {
      float var5 = Math.abs(var2) > 1.0E-4F ? Math.signum(var2) : (Math.random() > 0.5 ? 1.0F : -1.0F);
      float var6 = var1 + var5 * var3 * Source5771.randomRange(0.22F, var4 ? 0.92F : 0.58F);
      if (Math.abs(var2) > var3 * 3.0F) {
         float var7 = Math.max(var3, Math.abs(var2) - var3 * Source5771.randomRange(1.6F, 3.4F));
         var6 = OOCJ.m_super(var6, -var7, var7);
      }

      return var6;
   }

   private cg m_super(Source7061 var1, ORn var2, cg var3, cg var4, cg var5, boolean var6, boolean var7, double var8, float var10, float var11, boolean var12) {
      if (var5 != null && !var1.m_super(var2, var5) && var6 && !var7) {
         float var14 = Source576f.m_super(var3.m_protected(), var5.m_protected());
         float var15 = var5.m_super() - var3.m_super();

         for (float var19 : new float[]{0.86F, 0.68F, 0.5F, 0.34F, 0.18F}) {
            cg var20 = new cg(
               var3.m_protected() + this.m_super(var14 * var19, var8, true, true),
               OOCJ.m_super(var3.m_super() + this.m_super(var15 * var19, var8, false, true), -90.0F, 90.0F)
            );
            if (var1.m_super(var2, var20)) {
               return var20;
            }
         }

         cg var21 = this.m_super(var3, var4, var8, var10, var11);
         if (var1.m_super(var2, var21)) {
            return var21;
         } else {
            return var12 ? var3 : var5;
         }
      } else {
         return var5;
      }
   }

   public boolean m_super() {
      return ((Source7046)((Source7046)this.f_super[7])).m_while();
   }

   private float m_super(float var1, double var2, float var4) {
      if (Math.abs(var1) <= var4) {
         return 0.0F;
      }

      if (var2 <= 1.0E-5) {
         return var1;
      }

      int var5 = Math.round(var1 / (float)var2);
      if (var5 == 0) {
         var5 = var1 > 0.0F ? 1 : -1;
      }

      return var5 * (float)var2;
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ 985941705;
   }

   private int m_super(float var1, float var2) {
      return Math.abs(var1) <= 1.0E-4F ? 0 : Math.round(var1 / var2);
   }

   public void m_super(cg var1) {
      Long var6 = 0L;
      this.f_super[12] = var6;
      Float var7 = 0.0F;
      this.f_super[13] = var7;
      Float var8 = 0.0F;
      this.f_super[14] = var8;
      Float var9 = 1.0F;
      this.f_super[15] = var9;
      Integer var10 = 0;
      this.f_super[16] = var10;
      Integer var11 = 0;
      this.f_super[17] = var11;
      Integer var12 = 0;
      this.f_super[18] = var12;
      ((Source5770)((Source5770)this.f_super[0])).m_super();
      ((Source5756)((Source5756)this.f_super[1])).m_super();
      ((Source574b)((Source574b)this.f_super[2])).m_super();
      ((Source5747)((Source5747)this.f_super[3])).m_super();
      ((Source5767)((Source5767)this.f_super[4])).m_super();
      ((Source5773)((Source5773)this.f_super[5])).m_super();
      ((Source5742)((Source5742)this.f_super[6])).m_super();
      ((Source7046)((Source7046)this.f_super[7])).m_super();
      ((Source5753)((Source5753)this.f_super[8])).m_super();
      ((Source5764)((Source5764)this.f_super[9])).m_super();
      ((Source706c)((Source706c)this.f_super[10])).m_super();
      ((Source5752)((Source5752)this.f_super[11])).m_super();
   }

   private Source5745 m_super(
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
      float var13,
      boolean var14
   ) {
      float var15 = (float)Math.max(var7, 0.035F);
      float var16 = Source576f.m_super(var3.m_protected(), var4.m_protected());
      float var17 = var4.m_super() - var3.m_super();
      float var18 = this.m_super(OOCJ.m_super(var16, -var5, var5), var7, true, true);
      float var19 = this.m_super(OOCJ.m_super(var17, -var6, var6), var7, false, true);
      if (Math.abs(var18) <= var15 && Math.abs(var16) > var15 * 2.0F) {
         var18 = Math.signum(var16) * var15 * Source5771.randomRange(2.27362837, 4.83737733);
         var18 = this.m_super(var18, var7, true, true);
      }

      cg var20 = new cg(var3.m_protected() + var18, OOCJ.m_super(var3.m_super() + var19, -90.0F, 90.0F));
      var20 = this.m_super(var1, var2, var3, var4, var20, var9, var10, var7, Math.abs(var18), Math.abs(var19), false);
      var20 = ((Source5756)((Source5756)this.f_super[1])).m_super(var1, var2, var3, var4, var20, var7, false, var9, var10);
      var20 = ((Source574b)((Source574b)this.f_super[2])).m_super(var1, var2, var3, var4, var20, var7, var9, var10);
      var20 = ((Source5747)((Source5747)this.f_super[3])).m_super(var1, var2, var3, var4, var20, var7, false, var9, var10, true, var12);
      Source576b var21 = ((Source5753)((Source5753)this.f_super[8])).m_super(var1, var2, var3, var4, var20, var7, false, var9, var10, var5, var6, true, var13, var14);
      var20 = var21.m_static();
      Source5749 var22 = ((Source5764)((Source5764)this.f_super[9]))
         .m_super(var1, var2, var3, var4, var20, var7, false, var9, var10, var21.m_try(), var21.m_super(), true, var12, false);
      var20 = var22.m_while();
      Source7041 var23 = ((Source706c)((Source706c)this.f_super[10]))
         .m_super(var1, var2, var3, var4, var20, var7, var9, var10, true, var14, var11, var12, var22.m_super(), var22.m_static());
      var20 = var23.m_super();
      float var24 = Math.abs(Source576f.m_super(var3.m_protected(), var20.m_protected()));
      float var25 = Math.abs(var20.m_super() - var3.m_super());
      int var26 = this.m_super(Source576f.m_super(var3.m_protected(), var20.m_protected()), var15);
      int var27 = this.m_super(var20.m_super() - var3.m_super(), var15);
      Integer var35 = 0;
      this.f_super[18] = var35;
      Integer var36 = var26;
      this.f_super[16] = var36;
      Integer var37 = var27;
      this.f_super[17] = var37;
      float var28 = this.m_super(Math.max(var24, var23.m_static()), var7, true);
      float var29 = this.m_super(Math.max(var25, var23.m_while()), var7, false);
      Source5761 var30 = ((Source5767)((Source5767)this.f_super[4])).m_super(var1, var2, var3, var20, var7, false, var9, var10, var11, var12, var28, var29);
      return this.m_super(var1, var2, var3, var4, var30.m_static(), var7, false, var9, var10, var11, var12, var30.m_while(), var30.m_super());
   }

   private Source5745 m_super(
      Source7061 var1,
      ORn var2,
      cg var3,
      cg var4,
      cg var5,
      double var6,
      boolean var8,
      boolean var9,
      boolean var10,
      boolean var11,
      boolean var12,
      float var13,
      float var14
   ) {
      Source576e var15 = ((Source5752)((Source5752)this.f_super[11])).m_super(var1, var2, var3, var4, var5, var6, var8, var9, var10, var11, var12, var13, var14);
      return new Source5745(var15.m_super(), var15.m_static(), var15.m_while());
   }

   private float m_super(float var1, double var2, boolean var4) {
      if (var2 <= 1.0E-5) {
         return Math.max(var4 ? 0.35F : 0.25F, var1);
      }

      float var5 = var4 ? 0.35F : 0.25F;
      int var6 = Math.max(1, Math.round(Math.max(var5, var1) / (float)var2));
      return var6 * (float)var2;
   }

   private cg m_super(cg var1, cg var2, double var3, float var5, float var6) {
      float var7 = OOCJ.m_super(Source576f.m_super(var1.m_protected(), var2.m_protected()), -var5, var5);
      float var8 = OOCJ.m_super(var2.m_super() - var1.m_super(), -var6, var6);
      var7 = this.m_super(var7, var3, true, true);
      var8 = this.m_super(var8, var3, false, true);
      return new cg(var1.m_protected() + var7, OOCJ.m_super(var1.m_super() + var8, -90.0F, 90.0F));
   }

   private void m_super(long var1, float var3, boolean var4, boolean var5, boolean var6) {
      if (var1 >= (Long)((Long)this.f_super[12])) {
         float var7 = (var4 ? 0.35F : 0.0F) + (var5 ? 0.45F : 0.0F) + (var6 ? 0.55F : 0.0F);
         Float var12 = Source5771.randomRange(-var3 * (0.46F + var7 * 0.42F), var3 * (0.58F + var7 * 0.68F));
         this.f_super[13] = var12;
         Float var13 = Source5771.randomRange(-var3 * (0.18F + var7 * 0.16F), var3 * (0.18F + var7 * 0.16F));
         this.f_super[14] = var13;
         Float var14 = Source5771.randomRange(0.97F - var7 * 0.02F, 1.03F + var7 * 0.035F);
         this.f_super[15] = var14;
         Long var15 = var1 + (long)Source5771.randomRange(var6 ? 88.0 : 130.0, var5 ? 220.0 : 380.0);
         this.f_super[12] = var15;
      }
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ -3390890487787082740L;
   }

   public Source5745 m_super(
      Source7061 var1,
      ORn var2,
      cg var3,
      cg var4,
      float var5,
      float var6,
      boolean var7,
      boolean var8,
      boolean var9,
      boolean var10,
      boolean var11,
      boolean var12
   ) {
      double var15 = Source576f.m_super();
      float var17 = (float)Math.max(var15, 0.035F);
      long var18 = System.currentTimeMillis();
      Source7051 var20 = ((Source7046)((Source7046)this.f_super[7])).m_super(var1, var2, var3, var4, var5, var6, var15, var10, var11, var12, var9, var8, var7);
      var4 = var20.m_protected();
      var5 = var20.m_double();
      var6 = var20.m_static();
      var10 = var20.m_while();
      var12 = var20.m_const();
      var9 = var20.m_try();
      if (var20.m_transient()) {
         return this.m_super(var1, var2, var3, var4, var5, var6, var15, var11, var12, var9, var8, var20.m_long(), var20.m_this());
      }

      float var21 = Source576f.m_super(var3.m_protected(), var4.m_protected());
      float var22 = var4.m_super() - var3.m_super();
      float var23 = var10 ? 0.0F : var22;
      float var24 = OOCJ.m_super(var21, -var5, var5);
      float var25 = var10 ? 0.0F : OOCJ.m_super(var23, -var6, var6);
      int var14 = var11
            && !var12
            && !var9
            && !var8
            && !var7
            && Math.abs(var21) <= Math.max(var17 * 18.0F, 2.2F)
            && Math.abs(var23) <= Math.max(var17 * 12.0F, 1.1F)
         ? 1
         : 0;
      if (var14 != 0) {
         Source5757 var27 = ((Source5770)((Source5770)this.f_super[0])).m_super(var21, var23, var24, var25, var15, var10, false, true);
         float var68 = var27.m_while();
         float var75 = var10 ? 0.0F : var27.m_super();
         Source5766 var81 = ((Source5773)((Source5773)this.f_super[5])).m_super(var21, var23, var68, var75, var17, var10, false, var8, var11, var12);
         var68 = var81.m_while();
         var75 = var10 ? 0.0F : var81.m_super();
         Source574c var82 = ((Source5742)((Source5742)this.f_super[6]))
            .m_super(var1, var2, var3, var21, var22, var68, var75, var5, var6, var15, var10, false, var8, var11, var12);
         var68 = var82.m_long();
         var75 = var82.m_while();
         var10 = var82.m_super();
         float var83 = var82.m_static() / Math.max(var17, var5);
         float var84 = var82.m_try() / Math.max(var17, var6);
         cg var85 = new cg(var3.m_protected() + var68, OOCJ.m_super(var3.m_super() + var75, -90.0F, 90.0F));
         var85 = ((Source5756)((Source5756)this.f_super[1])).m_super(var1, var2, var3, var4, var85, var15, var10, var11, var12);
         var85 = ((Source574b)((Source574b)this.f_super[2])).m_super(var1, var2, var3, var4, var85, var15, var11, var12);
         if (var10 && var85.m_super() != var3.m_super()) {
            var85 = new cg(var85.m_protected(), var3.m_super());
         }

         var85 = ((Source5747)((Source5747)this.f_super[3])).m_super(var1, var2, var3, var4, var85, var15, var10, var11, var12, false, var8);
         int var94 = !var20.m_interface() && !var20.m_super() ? 0 : 1;
         Source576b var97 = ((Source5753)((Source5753)this.f_super[8]))
            .m_super(var1, var2, var3, var4, var85, var15, var10, var11, var12, var5, var6, (var94 != 0), var20.m_long(), var20.m_this());
         var85 = var97.m_static();
         Source5749 var105 = ((Source5764)((Source5764)this.f_super[9]))
            .m_super(var1, var2, var3, var4, var85, var15, var10, var11, var12, var97.m_try(), var97.m_super(), (var94 != 0), var8, var20.m_super());
         var85 = var105.m_while();
         Source7041 var106 = ((Source706c)((Source706c)this.f_super[10]))
            .m_super(var1, var2, var3, var4, var85, var15, var11, var12, (var94 != 0), var20.m_this(), false, var8, var105.m_super(), var105.m_static());
         var85 = var106.m_super();
         var10 = var10 && var94 == 0 && !var20.m_this();
         var68 = Source576f.m_super(var3.m_protected(), var85.m_protected());
         var75 = var85.m_super() - var3.m_super();
         int var107 = this.m_super(var68, var17);
         int var108 = this.m_super(var75, var17);
         Integer var51 = var107;
         this.f_super[16] = var51;
         Integer var52 = var108;
         this.f_super[17] = var52;
         Integer var53 = 0;
         this.f_super[18] = var53;
         float var109 = this.m_super(Math.max(Math.abs(var68), var106.m_static()), var15, true);
         float var110 = this.m_super(Math.max(Math.abs(var75), var106.m_while()), var15, false);
         Source5761 var111 = ((Source5767)((Source5767)this.f_super[4])).m_super(var1, var2, var3, var85, var15, var10, var11, var12, false, var8, var109, var110);
         return this.m_super(var1, var2, var3, var4, var111.m_static(), var15, var10, var11, var12, false, var8, var111.m_while(), var111.m_super());
      } else {
         this.m_super(var18, var17, var7, var8, var9);
         int var13 = var11 && Math.abs(var21) <= var17 * 3.5F && Math.abs(var23) <= var17 * 2.0F ? 1 : 0;
         if (var13 == 0) {
            var24 += ((Float)this.f_super[13]);
            if (!var10) {
               var25 += ((Float)this.f_super[14]);
            }
         } else if (var8) {
            var24 += ((Float)this.f_super[13]) * 0.34F;
            if (!var10) {
               var25 += ((Float)this.f_super[14]) * 0.18F;
            }
         }

         Source5757 var28 = ((Source5770)((Source5770)this.f_super[0])).m_super(var21, var23, var24, var25, var15, var10, var9, false);
         float var29 = var28.m_while();
         float var30 = var10 ? 0.0F : var28.m_super();
         Source5766 var31 = ((Source5773)((Source5773)this.f_super[5])).m_super(var21, var23, var29, var30, var17, var10, var9, var8, var11, var12);
         var29 = var31.m_while();
         var30 = var10 ? 0.0F : var31.m_super();
         Source574c var32 = ((Source5742)((Source5742)this.f_super[6]))
            .m_super(var1, var2, var3, var21, var22, var29, var30, var5, var6, var15, var10, var9, var8, var11, var12);
         var29 = var32.m_long();
         var30 = var32.m_while();
         boolean var63 = var32.m_super();
         float var33 = var32.m_static() / Math.max(var17, var5);
         float var34 = var32.m_try() / Math.max(var17, var6);
         int var35 = this.m_super(var29, var17);
         int var36 = this.m_super(var30, var17);
         int var10001;
         if (var35 != (Integer)((Integer)this.f_super[16]) || var36 != (Integer)((Integer)this.f_super[17]) || var35 == 0 && var36 == 0) {
            var10001 = 0;
         } else {
            int var10003 = (Integer)((Integer)this.f_super[18]) + 1;
            var10001 = var10003;
            Integer var54 = var10003;
            this.f_super[18] = var54;
         }

         Integer var55 = var10001;
         this.f_super[18] = var55;
         if ((Integer)((Integer)this.f_super[18]) >= 6 && !var11) {
            var29 = this.m_super(var29, var21, var17, var9);
            if (!var63) {
               var30 = this.m_super(var30, var23, var17 * 0.55F, false);
            }

            var29 = this.m_super(var29, var15, true, true);
            var30 = var63 ? 0.0F : this.m_super(var30, var15, false, true);
            var35 = this.m_super(var29, var17);
            var36 = this.m_super(var30, var17);
         }

         cg var37 = new cg(var3.m_protected() + var29, OOCJ.m_super(var3.m_super() + var30, -90.0F, 90.0F));
         var37 = this.m_super(var1, var2, var3, var4, var37, var11, var12, var15, Math.abs(var29), Math.abs(var30), (var13 != 0));
         var37 = ((Source5756)((Source5756)this.f_super[1])).m_super(var1, var2, var3, var4, var37, var15, var63, var11, var12);
         var37 = ((Source574b)((Source574b)this.f_super[2])).m_super(var1, var2, var3, var4, var37, var15, var11, var12);
         if (var63 && var37.m_super() != var3.m_super()) {
            var37 = new cg(var37.m_protected(), var3.m_super());
         }

         var37 = ((Source5747)((Source5747)this.f_super[3])).m_super(var1, var2, var3, var4, var37, var15, var63, var11, var12, var9, var8);
         int var38 = !var20.m_interface() && !var20.m_super() ? 0 : 1;
         Source576b var39 = ((Source5753)((Source5753)this.f_super[8]))
            .m_super(var1, var2, var3, var4, var37, var15, var63, var11, var12, var5, var6, (var38 != 0), var20.m_long(), var20.m_this());
         var37 = var39.m_static();
         Source5749 var40 = ((Source5764)((Source5764)this.f_super[9]))
            .m_super(var1, var2, var3, var4, var37, var15, var63, var11, var12, var39.m_try(), var39.m_super(), (var38 != 0), var8, var20.m_super());
         var37 = var40.m_while();
         Source7041 var41 = ((Source706c)((Source706c)this.f_super[10]))
            .m_super(var1, var2, var3, var4, var37, var15, var11, var12, (var38 != 0), var20.m_this(), var9, var8, var40.m_super(), var40.m_static());
         var37 = var41.m_super();
         var63 = var63 && var38 == 0 && !var20.m_this();
         float var42 = Math.abs(Source576f.m_super(var3.m_protected(), var37.m_protected()));
         float var43 = Math.abs(var37.m_super() - var3.m_super());
         var35 = this.m_super(Source576f.m_super(var3.m_protected(), var37.m_protected()), var17);
         var36 = this.m_super(var37.m_super() - var3.m_super(), var17);
         float var44 = this.m_super(Math.max(var42, var41.m_static()), var15, true);
         float var45 = this.m_super(Math.max(var43, var41.m_while()), var15, false);
         Integer var56 = var35;
         this.f_super[16] = var56;
         Integer var57 = var36;
         this.f_super[17] = var57;
         Source5761 var46 = ((Source5767)((Source5767)this.f_super[4])).m_super(var1, var2, var3, var37, var15, var63, var11, var12, var9, var8, var44, var45);
         return this.m_super(var1, var2, var3, var4, var46.m_static(), var15, var63, var11, var12, var9, var8, var46.m_while(), var46.m_super());
      }
   }

   private float m_super(float var1, double var2, boolean var4, boolean var5) {
      if (!(Math.abs(var1) <= 1.0E-4F) && !(var2 <= 1.0E-5)) {
         float var7 = Math.signum(var1);
         float var8 = Math.abs(var1) / (float)var2;
         int var9 = Math.max(1, (int)Math.floor(var8));
         int var10 = Math.max(var9, (int)Math.ceil(var8));
         int var6 = Math.random() < OOCJ.m_super(var8 - var9, 0.0F, 1.0F) ? var10 : var9;
         if (var5) {
            int var12 = var4 ? (Integer)((Integer)this.f_super[16]) : (Integer)((Integer)this.f_super[17]);
            if (var6 == Math.abs(var12) && var6 > 1) {
               var6 += Math.random() > 0.5 ? 1 : -1;
            }
         }

         return var7 * var6 * (float)var2;
      } else {
         return var1;
      }
   }

   public Source5776() {
      this.m_double();
      Source5770 var5 = new Source5770();
      this.f_super[0] = var5;
      Source5756 var6 = new Source5756();
      this.f_super[1] = var6;
      Source574b var7 = new Source574b();
      this.f_super[2] = var7;
      Source5747 var8 = new Source5747();
      this.f_super[3] = var8;
      Source5767 var9 = new Source5767();
      this.f_super[4] = var9;
      Source5773 var10 = new Source5773();
      this.f_super[5] = var10;
      Source5742 var11 = new Source5742();
      this.f_super[6] = var11;
      Source7046 var12 = new Source7046();
      this.f_super[7] = var12;
      Source5753 var13 = new Source5753();
      this.f_super[8] = var13;
      Source5764 var14 = new Source5764();
      this.f_super[9] = var14;
      Source706c var15 = new Source706c();
      this.f_super[10] = var15;
      Source5752 var16 = new Source5752();
      this.f_super[11] = var16;
      Float var17 = 1.0F;
      this.f_super[15] = var17;
   }

   static {
      ntfClinit();
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[87];
        short[] sArray2 = f_transient = sArray;
        sArray2[0] = 0;
        sArray2[1] = 1;
        sArray2[2] = 2;
        sArray2[3] = 3;
        sArray2[4] = 4;
        sArray2[5] = 5;
        sArray2[6] = 6;
        sArray2[7] = 7;
        sArray2[8] = 8;
        sArray2[9] = 9;
        sArray2[10] = 10;
        sArray2[11] = 11;
        sArray2[12] = 15;
        sArray2[13] = 12;
        sArray2[14] = 13;
        sArray2[15] = 14;
        sArray2[16] = 15;
        sArray2[17] = 16;
        sArray2[18] = 17;
        sArray2[19] = 18;
        sArray2[20] = 0;
        sArray2[21] = 1;
        sArray2[22] = 2;
        sArray2[23] = 3;
        sArray2[24] = 4;
        sArray2[25] = 5;
        sArray2[26] = 6;
        sArray2[27] = 7;
        sArray2[28] = 8;
        sArray2[29] = 9;
        sArray2[30] = 10;
        sArray2[31] = 11;
        sArray2[32] = 7;
        sArray2[33] = 7;
        sArray2[34] = 0;
        sArray2[35] = 5;
        sArray2[36] = 6;
        sArray2[37] = 1;
        sArray2[38] = 2;
        sArray2[39] = 3;
        sArray2[40] = 8;
        sArray2[41] = 9;
        sArray2[42] = 10;
        sArray2[43] = 16;
        sArray2[44] = 17;
        sArray2[45] = 18;
        sArray2[46] = 4;
        sArray2[47] = 13;
        sArray2[48] = 14;
        sArray2[49] = 13;
        sArray2[50] = 14;
        sArray2[51] = 0;
        sArray2[52] = 5;
        sArray2[53] = 6;
        sArray2[54] = 16;
        sArray2[55] = 17;
        sArray2[56] = 18;
        sArray2[57] = 18;
        sArray2[58] = 18;
        sArray2[59] = 18;
        sArray2[60] = 1;
        sArray2[61] = 2;
        sArray2[62] = 3;
        sArray2[63] = 8;
        sArray2[64] = 9;
        sArray2[65] = 10;
        sArray2[66] = 16;
        sArray2[67] = 17;
        sArray2[68] = 4;
        sArray2[69] = 1;
        sArray2[70] = 2;
        sArray2[71] = 3;
        sArray2[72] = 8;
        sArray2[73] = 9;
        sArray2[74] = 10;
        sArray2[75] = 18;
        sArray2[76] = 16;
        sArray2[77] = 17;
        sArray2[78] = 4;
        sArray2[79] = 11;
        sArray2[80] = 12;
        sArray2[81] = 13;
        sArray2[82] = 14;
        sArray2[83] = 15;
        sArray2[84] = 12;
        sArray2[85] = 16;
        sArray2[86] = 17;
        byte[] byArray = new byte[15];
        byte[] byArray2 = f_static = byArray;
        byArray2[0] = 6;
        byArray2[1] = 5;
        byArray2[2] = 2;
        byArray2[3] = 3;
        byArray2[4] = 4;
        byArray2[5] = -1;
        byArray2[6] = -1;
        byArray2[7] = 19;
        byArray2[8] = 12;
        byArray2[9] = 13;
        byArray2[10] = 14;
        byArray2[11] = 15;
        byArray2[12] = 16;
        byArray2[13] = 17;
        byArray2[14] = 18;
        double[] dArray = new double[18];
        double[] dArray2 = f_double = dArray;
        dArray2[0] = 0.035f;
        dArray2[1] = 0.035f;
        dArray2[2] = 2.27362837;
        dArray2[3] = 4.83737733;
        dArray2[4] = 88.0;
        dArray2[5] = 130.0;
        dArray2[6] = 220.0;
        dArray2[7] = 380.0;
        dArray2[8] = 0.5;
        dArray2[9] = 0.22f;
        dArray2[10] = 0.92f;
        dArray2[11] = 0.58f;
        dArray2[12] = 1.6f;
        dArray2[13] = 3.4f;
        dArray2[14] = 1.0E-5;
        dArray2[15] = 1.0E-5;
        dArray2[16] = 0.5;
        dArray2[17] = 1.0E-5;
        float[] fArray = new float[71];
        float[] fArray2 = f_try = fArray;
        fArray2[0] = 1.0f;
        fArray2[1] = 0.0f;
        fArray2[2] = 0.0f;
        fArray2[3] = 1.0f;
        fArray2[4] = 0.0f;
        fArray2[5] = 0.0f;
        fArray2[6] = 18.0f;
        fArray2[7] = 2.2f;
        fArray2[8] = 12.0f;
        fArray2[9] = 1.1f;
        fArray2[10] = 0.0f;
        fArray2[11] = 0.0f;
        fArray2[12] = -90.0f;
        fArray2[13] = 90.0f;
        fArray2[14] = 3.5f;
        fArray2[15] = 2.0f;
        fArray2[16] = 0.34f;
        fArray2[17] = 0.18f;
        fArray2[18] = 0.0f;
        fArray2[19] = 0.0f;
        fArray2[20] = 0.55f;
        fArray2[21] = 0.0f;
        fArray2[22] = -90.0f;
        fArray2[23] = 90.0f;
        fArray2[24] = 2.0f;
        fArray2[25] = -90.0f;
        fArray2[26] = 90.0f;
        fArray2[27] = 0.35f;
        fArray2[28] = 0.0f;
        fArray2[29] = 0.45f;
        fArray2[30] = 0.0f;
        fArray2[31] = 0.55f;
        fArray2[32] = 0.0f;
        fArray2[33] = 0.46f;
        fArray2[34] = 0.42f;
        fArray2[35] = 0.58f;
        fArray2[36] = 0.68f;
        fArray2[37] = 0.18f;
        fArray2[38] = 0.16f;
        fArray2[39] = 0.18f;
        fArray2[40] = 0.16f;
        fArray2[41] = 0.97f;
        fArray2[42] = 0.02f;
        fArray2[43] = 1.03f;
        fArray2[44] = 0.035f;
        fArray2[45] = 0.86f;
        fArray2[46] = 0.68f;
        fArray2[47] = 0.5f;
        fArray2[48] = 0.34f;
        fArray2[49] = 0.18f;
        fArray2[50] = -90.0f;
        fArray2[51] = 90.0f;
        fArray2[52] = -90.0f;
        fArray2[53] = 90.0f;
        fArray2[54] = 1.0E-4f;
        fArray2[55] = 1.0f;
        fArray2[56] = -1.0f;
        fArray2[57] = 3.0f;
        fArray2[58] = 0.0f;
        fArray2[59] = 0.0f;
        fArray2[60] = 1.0E-4f;
        fArray2[61] = 0.0f;
        fArray2[62] = 1.0f;
        fArray2[63] = 0.35f;
        fArray2[64] = 0.25f;
        fArray2[65] = 0.35f;
        fArray2[66] = 0.25f;
        fArray2[67] = 1.0E-4f;
        fArray2[68] = 0.0f;
        fArray2[69] = 0.0f;
        fArray2[70] = 0.0f;
        long[] lArray = new long[2];
        long[] lArray2 = f_long = lArray;
        lArray2[0] = 0L;
        lArray2[1] = 0L;
        boolean[] blArray = new boolean[77];
        boolean[] blArray2 = f_while = blArray;
        blArray2[0] = false;
        blArray2[1] = false;
        blArray2[2] = false;
        blArray2[3] = true;
        blArray2[4] = false;
        blArray2[5] = false;
        blArray2[6] = true;
        blArray2[7] = false;
        blArray2[8] = false;
        blArray2[9] = false;
        blArray2[10] = true;
        blArray2[11] = false;
        blArray2[12] = false;
        blArray2[13] = true;
        blArray2[14] = false;
        blArray2[15] = false;
        blArray2[16] = true;
        blArray2[17] = false;
        blArray2[18] = false;
        blArray2[19] = false;
        blArray2[20] = true;
        blArray2[21] = false;
        blArray2[22] = false;
        blArray2[23] = true;
        blArray2[24] = false;
        blArray2[25] = false;
        blArray2[26] = true;
        blArray2[27] = true;
        blArray2[28] = false;
        blArray2[29] = true;
        blArray2[30] = true;
        blArray2[31] = false;
        blArray2[32] = true;
        blArray2[33] = false;
        blArray2[34] = true;
        blArray2[35] = false;
        blArray2[36] = true;
        blArray2[37] = true;
        blArray2[38] = false;
        blArray2[39] = true;
        blArray2[40] = true;
        blArray2[41] = true;
        blArray2[42] = false;
        blArray2[43] = false;
        blArray2[44] = false;
        blArray2[45] = true;
        blArray2[46] = false;
        blArray2[47] = true;
        blArray2[48] = false;
        blArray2[49] = true;
        blArray2[50] = false;
        blArray2[51] = true;
        blArray2[52] = false;
        blArray2[53] = true;
        blArray2[54] = false;
        blArray2[55] = false;
        blArray2[56] = false;
        blArray2[57] = false;
        blArray2[58] = true;
        blArray2[59] = false;
        blArray2[60] = true;
        blArray2[61] = true;
        blArray2[62] = false;
        blArray2[63] = true;
        blArray2[64] = true;
        blArray2[65] = true;
        blArray2[66] = false;
        blArray2[67] = true;
        blArray2[68] = true;
        blArray2[69] = true;
        blArray2[70] = true;
        blArray2[71] = true;
        blArray2[72] = true;
        blArray2[73] = false;
        blArray2[74] = false;
        blArray2[75] = false;
        blArray2[76] = false;
    }
}
