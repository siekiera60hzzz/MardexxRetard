package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source5764 {
   private static short[] f_static;
   private static boolean[] f_try;
   private static double[] f_long;
   private static float[] f_transient;
   public static Object[] f_super;
   private static int[] f_double;
   private static byte[] f_protected;
   public Object[] f_while;
   private static long[] f_interface;

   private void m_double() {
      if (this.f_while == null) {
         byte[] var1 = f_protected;
         Object[] var2 = new Object[18];
         this.f_while = var2;
         Object[] var3 = this.f_while;
         byte[] var4 = f_protected;
         boolean[] var5 = f_try;
         Integer var6 = 0;
         var3[9] = var6;
         byte[] var7 = f_protected;
         boolean[] var8 = f_try;
         Integer var9 = 0;
         var3[10] = var9;
         byte[] var10 = f_protected;
         boolean[] var11 = f_try;
         Integer var12 = 0;
         var3[11] = var12;
         byte[] var13 = f_protected;
         boolean[] var14 = f_try;
         Integer var15 = 0;
         var3[12] = var15;
         byte[] var16 = f_protected;
         boolean[] var17 = f_try;
         Integer var18 = 0;
         var3[13] = var18;
         byte[] var19 = f_protected;
         boolean[] var20 = f_try;
         Integer var21 = 0;
         var3[14] = var21;
         byte[] var22 = f_protected;
         boolean[] var23 = f_try;
         Integer var24 = 0;
         var3[15] = var24;
         byte[] var25 = f_protected;
         long[] var26 = f_interface;
         Long var27 = 0L;
         var3[16] = var27;
         byte[] var28 = f_protected;
         boolean[] var29 = f_try;
         Boolean var30 = false;
         var3[17] = var30;
      }
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ -1495879000;
   }

   private void m_super(cg var1, cg var2, cg var3, double var4, boolean var6, boolean var7, boolean var8, long var9) {
      float var11 = (float)Math.max(var4, 0.035F);
      float var12 = Source576f.m_super(var1.m_protected(), var3.m_protected());
      float var13 = var3.m_super() - var1.m_super();
      float var14 = Source576f.m_super(var1.m_protected(), var2.m_protected());
      float var15 = var2.m_super() - var1.m_super();
      float var16 = this.m_while(var12, var14);
      float var17 = this.m_while(var13, var15);
      Integer var29 = 0;
      this.f_while[10] = var29;
      Integer var30 = var8
         ? ((Source576a)((Source576a)this.f_while[0])).m_super(5, 7)
         : (var6 ? ((Source576a)((Source576a)this.f_while[0])).m_super(5, 8) : ((Source576a)((Source576a)this.f_while[0])).m_super(4, 7));
      this.f_while[11] = var30;
      Long var31 = var9 + (long)((Source576a)((Source576a)this.f_while[0])).m_while(var7 ? 118.0F : 145.0F, var8 ? 230.0F : (var6 ? 245.0F : 285.0F));
      this.f_while[16] = var31;
      Integer var32 = 0;
      this.f_while[12] = var32;
      Integer var33 = 0;
      this.f_while[13] = var33;
      Integer var34 = 0;
      this.f_while[14] = var34;
      Integer var35 = 0;
      this.f_while[15] = var35;

      for (int var18 = 0; var18 < ((Integer)this.f_while[11]); var18++) {
         float var19 = (float)var18 / Math.max(1, (Integer)((Integer)this.f_while[11]) - 1);
         float var20 = (float)Math.sin(var19 * Math.PI);
         float var21 = var18 == 0 ? ((Source576a)((Source576a)this.f_while[0])).m_while(0.12F, var8 ? 0.18F : (var6 ? 0.32F : 0.24F)) : 0.0F;
         float var22 = var18 >= ((Integer)this.f_while[11]) - 2 ? ((Source576a)((Source576a)this.f_while[0])).m_while(0.08F, 0.22F) : 0.0F;
         if (var8) {
            float var23 = this.m_super(var18, var19);
            float var24 = this.m_while(var18, var19);
            ((float[])((float[])this.f_while[1]))[var18] = OOCJ.m_super(
               var23 + var20 * ((Source576a)((Source576a)this.f_while[0])).m_while(-0.08F, 0.16F) + var21 - var22 * 0.72F, 0.58F, 1.22F
            );
            ((float[])((float[])this.f_while[2]))[var18] = OOCJ.m_super(
               var24 + var20 * ((Source576a)((Source576a)this.f_while[0])).m_while(-0.06F, 0.14F) - (var18 == 0 ? ((Source576a)((Source576a)this.f_while[0])).m_while(0.04F, 0.12F) : 0.0F),
               0.28F,
               1.16F
            );
         } else {
            ((float[])((float[])this.f_while[1]))[var18] = OOCJ.m_super(
               ((Source576a)((Source576a)this.f_while[0])).m_while(0.72F, 1.08F) + var20 * ((Source576a)((Source576a)this.f_while[0])).m_while(-0.18F, 0.28F) + var21 - var22, 0.48F, 1.34F
            );
            ((float[])((float[])this.f_while[2]))[var18] = OOCJ.m_super(
               ((Source576a)((Source576a)this.f_while[0])).m_while(0.54F, 0.98F)
                  + var20 * ((Source576a)((Source576a)this.f_while[0])).m_while(-0.12F, 0.24F)
                  - (var18 == 0 ? ((Source576a)((Source576a)this.f_while[0])).m_while(0.1F, 0.24F) : 0.0F),
               0.34F,
               1.22F
            );
         }

         if (var18 > 0 && Math.abs(((float[])((float[])this.f_while[1]))[var18] - ((float[])((float[])this.f_while[1]))[var18 - 1]) < 0.045F) {
            ((float[])((float[])this.f_while[1]))[var18] = ((float[])((float[])this.f_while[1]))[var18]
               + ((Source576a)((Source576a)this.f_while[0])).m_while() * ((Source576a)((Source576a)this.f_while[0])).m_while(0.05F, 0.16F);
         }

         if (var18 > 0 && Math.abs(((float[])((float[])this.f_while[2]))[var18] - ((float[])((float[])this.f_while[2]))[var18 - 1]) < 0.035F) {
            ((float[])((float[])this.f_while[2]))[var18] = ((float[])((float[])this.f_while[2]))[var18]
               + ((Source576a)((Source576a)this.f_while[0])).m_while() * ((Source576a)((Source576a)this.f_while[0])).m_while(0.04F, 0.12F);
         }

         ((float[])((float[])this.f_while[3]))[var18] = var16
            * var11
            * ((Source576a)((Source576a)this.f_while[0])).m_while(var8 ? 0.16F : (var6 ? 0.42F : 0.25F), var8 ? 1.45F : (var6 ? 2.85F : 1.95F));
         ((float[])((float[])this.f_while[4]))[var18] = var17 * var11 * ((Source576a)((Source576a)this.f_while[0])).m_while(var8 ? 0.14F : 0.12F, var8 ? 0.95F : (var6 ? 1.08F : 0.72F));
         if (var18 > 0 && ((Source576a)((Source576a)this.f_while[0])).m_super(0.34F)) {
            ((float[])((float[])this.f_while[3]))[var18] = -((float[])((float[])this.f_while[3]))[var18] * ((Source576a)((Source576a)this.f_while[0])).m_while(0.35F, 0.86F);
         }

         if (var18 > 1 && ((Source576a)((Source576a)this.f_while[0])).m_super(0.28F)) {
            ((float[])((float[])this.f_while[4]))[var18] = -((float[])((float[])this.f_while[4]))[var18] * ((Source576a)((Source576a)this.f_while[0])).m_while(0.25F, 0.72F);
         }

         if (var8) {
            this.m_super(var18, var19, var16, var17, var11);
         }

         if (var8) {
            ((float[])((float[])this.f_while[5]))[var18] = ((Source576a)((Source576a)this.f_while[0])).m_while(var18 == 0 ? 0.92F : 0.78F, var18 == 0 ? 1.22F : 1.12F);
            ((float[])((float[])this.f_while[6]))[var18] = ((Source576a)((Source576a)this.f_while[0])).m_while(var18 <= 1 ? 0.62F : 0.78F, var18 <= 1 ? 0.92F : 1.16F);
         } else {
            ((float[])((float[])this.f_while[5]))[var18] = ((Source576a)((Source576a)this.f_while[0])).m_while(0.82F, var6 ? 1.44F : 1.26F);
            ((float[])((float[])this.f_while[6]))[var18] = ((Source576a)((Source576a)this.f_while[0])).m_while(0.68F, var6 ? 1.22F : 1.08F);
         }
      }

      Boolean var36 = true;
      this.f_while[17] = var36;
   }

   private boolean m_super(long var1) {
      if (!(Boolean)((Boolean)this.f_while[17])) {
         return false;
      }

      if (var1 <= (Long)((Long)this.f_while[16]) && (Integer)((Integer)this.f_while[10]) < (Integer)((Integer)this.f_while[11])) {
         return true;
      }

      Boolean var7 = false;
      this.f_while[17] = var7;
      return false;
   }

   public void m_super() {
      Integer var6 = Integer.MIN_VALUE;
      this.f_while[9] = var6;
      Integer var7 = 0;
      this.f_while[10] = var7;
      Integer var8 = 0;
      this.f_while[11] = var8;
      Integer var9 = 0;
      this.f_while[12] = var9;
      Integer var10 = 0;
      this.f_while[13] = var10;
      Integer var11 = 0;
      this.f_while[14] = var11;
      Integer var12 = 0;
      this.f_while[15] = var12;
      Long var13 = 0L;
      this.f_while[16] = var13;
      Boolean var14 = false;
      this.f_while[17] = var14;
      ((Source576a)((Source576a)this.f_while[0])).m_super();

      for (int var1 = 0; var1 < 8; var1++) {
         ((float[])((float[])this.f_while[1]))[var1] = 1.0F;
         ((float[])((float[])this.f_while[2]))[var1] = 1.0F;
         ((float[])((float[])this.f_while[3]))[var1] = 0.0F;
         ((float[])((float[])this.f_while[4]))[var1] = 0.0F;
         ((float[])((float[])this.f_while[5]))[var1] = 1.0F;
         ((float[])((float[])this.f_while[6]))[var1] = 1.0F;
         ((float[])((float[])this.f_while[7]))[var1] = 0.0F;
         ((float[])((float[])this.f_while[8]))[var1] = 0.0F;
      }
   }

   private void m_super(Source7061 var1, cg var2, cg var3, cg var4, double var5, boolean var7, boolean var8, boolean var9, long var10) {
      int var12 = var1.m_long();
      if ((Integer)((Integer)this.f_while[9]) == Integer.MIN_VALUE) {
         Integer var17 = var12;
         this.f_while[9] = var17;
         if (var12 <= 0 || var1.m_while().m_super() > 95L) {
            return;
         }
      } else {
         if (var12 == (Integer)((Integer)this.f_while[9])) {
            return;
         }

         Integer var18 = var12;
         this.f_while[9] = var18;
      }

      if (var1.m_while().m_super() <= 95L) {
         this.m_super(var2, var3, var4, var5, var7, var8, var9, var10);
      }
   }

   private float m_super(float var1, float var2, float var3, float var4, boolean var5) {
      int var6 = this.m_super(var1, var4);
      int var7 = this.m_super(var2, var4);
      int var8 = var5 ? (Integer)((Integer)this.f_while[12]) : (Integer)((Integer)this.f_while[13]);
      int var9 = var5 ? (Integer)((Integer)this.f_while[14]) : (Integer)((Integer)this.f_while[15]);
      int var10 = var6 - var8;
      if (var6 == var7 || var6 == var8 || var10 == var9) {
         float var11 = this.m_while(var3, var1);
         float var12 = var4 * ((Source576a)((Source576a)this.f_while[0])).m_while(var5 ? 0.55F : 0.28F, var5 ? 1.85F : 1.08F);
         var1 += var11 * var12;
      }

      return var1;
   }

   private cg m_super(Source7061 var1, ORn var2, cg var3, cg var4, cg var5, double var6, boolean var8, boolean var9) {
      if (var8 && !var9 && !var1.m_super(var2, var4)) {
         float var10 = Source576f.m_super(var3.m_protected(), var4.m_protected());
         float var11 = var4.m_super() - var3.m_super();
         float[] var12 = new float[]{0.74F, 0.52F, 0.31F, 0.16F};

         for (float var16 : var12) {
            cg var17 = new cg(
               var3.m_protected() + this.m_super(var10 * var16, var6), OOCJ.m_super(var3.m_super() + this.m_super(var11 * var16, var6), -90.0F, 90.0F)
            );
            if (var1.m_super(var2, var17)) {
               return var17;
            }
         }

         return var1.m_super(var2, var3) ? var3 : var5;
      } else {
         return var4;
      }
   }

   private float m_super(float var1, float var2, float var3) {
      float var4 = Math.abs(var3) > 1.0E-4F ? var3 : var2;
      return Math.abs(var4) <= 1.0E-4F ? var1 : Math.signum(var4) * Math.abs(var1);
   }

   private int m_super(float var1, float var2) {
      return Math.abs(var1) <= 1.0E-4F ? 0 : Math.round(var1 / var2);
   }

   private float m_super(float var1, double var2, boolean var4) {
      if (!(Math.abs(var1) <= 1.0E-4F) && !(var2 <= 1.0E-5)) {
         float var5 = (float)var2;
         int var6 = Math.round(var1 / var5);
         if (var6 == 0) {
            var6 = var1 > 0.0F ? 1 : -1;
         }

         int var7 = var4 ? (Integer)((Integer)this.f_while[12]) : (Integer)((Integer)this.f_while[13]);
         int var8 = var4 ? (Integer)((Integer)this.f_while[14]) : (Integer)((Integer)this.f_while[15]);
         int var9 = var6 - var7;
         if (var6 == var7 || var9 == var8 && Math.abs(var6) > 1) {
            var6 += (var6 > 0 ? 1 : -1) * ((Source576a)((Source576a)this.f_while[0])).m_super(1, var4 ? 3 : 2);
            if (var6 == 0) {
               var6 = var7 >= 0 ? 1 : -1;
            }

            var9 = var6 - var7;
         }

         if (var4) {
            Integer var14 = var6;
            this.f_while[12] = var14;
            Integer var15 = var9;
            this.f_while[14] = var15;
         } else {
            Integer var16 = var6;
            this.f_while[13] = var16;
            Integer var17 = var9;
            this.f_while[15] = var17;
         }

         return var6 * var5;
      } else {
         return var1;
      }
   }

   private float m_super(int var1, float var2) {
      if (var1 == 0) {
         return ((Source576a)((Source576a)this.f_while[0])).m_while(0.82F, 1.08F);
      } else if (var1 == 1) {
         return ((Source576a)((Source576a)this.f_while[0])).m_while(0.54F, 0.82F);
      } else {
         return var1 >= ((Integer)this.f_while[11]) - 2
            ? ((Source576a)((Source576a)this.f_while[0])).m_while(0.74F, 1.04F)
            : ((Source576a)((Source576a)this.f_while[0])).m_while(0.68F, 1.12F)
               + (float)Math.sin(var2 * Math.PI * 1.7) * ((Source576a)((Source576a)this.f_while[0])).m_while(-0.12F, 0.18F);
      }
   }

   public Source5749 m_super(
      Source7061 var1,
      ORn var2,
      cg var3,
      cg var4,
      cg var5,
      double var6,
      boolean var8,
      boolean var9,
      boolean var10,
      float var11,
      float var12,
      boolean var13,
      boolean var14,
      boolean var15
   ) {
      if (var1 != null && var2 != null && var3 != null && var4 != null && var5 != null) {
         long var16 = System.currentTimeMillis();
         this.m_super(var1, var3, var4, var5, var6, var13, var14, var15, var16);
         if (!this.m_super(var16)) {
            return Source5749.m_super(var5, var11, var12);
         }

         int var10002 = (Integer)((Integer)this.f_while[10]);
         Integer var35 = var10002 + 1;
         this.f_while[10] = var35;
         int var18 = var10002;
         float var19 = (float)Math.max(var6, 0.035F);
         float var20 = Source576f.m_super(var3.m_protected(), var5.m_protected());
         float var21 = var8 ? 0.0F : var5.m_super() - var3.m_super();
         if (Math.abs(var20) <= var19 * 0.35F && Math.abs(var21) <= var19 * 0.25F) {
            if (!var15 || var8) {
               return Source5749.m_super(var5, var11, var12);
            }

            float var22 = Source576f.m_super(var3.m_protected(), var4.m_protected());
            float var23 = var4.m_super() - var3.m_super();
            var20 += this.m_while(var22, var20) * var19 * ((Source576a)((Source576a)this.f_while[0])).m_while(0.32F, 0.86F);
            var21 += this.m_while(var23, var21) * var19 * ((Source576a)((Source576a)this.f_while[0])).m_while(0.24F, 0.62F);
         }

         float var36 = Source576f.m_super(var3.m_protected(), var4.m_protected());
         float var37 = var8 ? 0.0F : var4.m_super() - var3.m_super();
         float var24 = var20 * ((float[])((float[])this.f_while[1]))[var18] + this.m_super(((float[])((float[])this.f_while[3]))[var18], var20, var36);
         float var25 = var8 ? 0.0F : var21 * ((float[])((float[])this.f_while[2]))[var18] + this.m_super(((float[])((float[])this.f_while[4]))[var18], var21, var37);
         if (var15) {
            var24 += ((float[])((float[])this.f_while[7]))[var18] + this.m_super(var37, var19, true, var18);
            var25 += var8 ? 0.0F : ((float[])((float[])this.f_while[8]))[var18] + this.m_super(var36, var19, false, var18);
            var24 = this.m_super(var24, var20, var36, var19, true);
            var25 = var8 ? 0.0F : this.m_super(var25, var21, var37, var19, false);
         }

         var24 = this.m_while(var24, var20, var36, var19, true);
         var25 = var8 ? 0.0F : this.m_while(var25, var21, var37, var19, false);
         var24 = this.m_super(var24, var6, true);
         var25 = var8 ? 0.0F : this.m_super(var25, var6, false);
         cg var26 = new cg(var3.m_protected() + var24, OOCJ.m_super(var3.m_super() + var25, -90.0F, 90.0F));
         var26 = this.m_super(var1, var2, var5, var26, var3, var6, var9, var10);
         float var27 = Math.abs(Source576f.m_super(var3.m_protected(), var26.m_protected()));
         float var28 = Math.abs(var26.m_super() - var3.m_super());
         float var29 = this.m_while(Math.max(var27, var11 * ((float[])((float[])this.f_while[5]))[var18]), var6, true);
         float var30 = this.m_while(Math.max(var28, var12 * ((float[])((float[])this.f_while[6]))[var18]), var6, false);
         return new Source5749(var26, var29, var30, true);
      } else {
         return Source5749.m_super(var5, var11, var12);
      }
   }

   private float m_super(float var1, float var2, boolean var3, int var4) {
      if (Math.abs(var1) <= var2 * 0.7F) {
         return 0.0F;
      }

      float var5 = Math.signum(var1);
      float var6 = var3 ? (var4 <= 1 ? 0.46F : 0.18F) : (var4 <= 1 ? -0.32F : 0.28F);
      float var7 = var3 ? 0.52F : 0.34F;
      return var5 * var2 * var7 * var6;
   }

   private float m_super(float var1, double var2) {
      if (!(Math.abs(var1) <= 1.0E-4F) && !(var2 <= 1.0E-5)) {
         int var4 = Math.round(var1 / (float)var2);
         if (var4 == 0) {
            var4 = var1 > 0.0F ? 1 : -1;
         }

         return var4 * (float)var2;
      } else {
         return var1;
      }
   }

   private void m_super(int var1, float var2, float var3, float var4, float var5) {
      float var6 = (float)Math.sin(var2 * Math.PI);
      float var7 = var1 >= ((Integer)this.f_while[11]) - 2 ? -1.0F : 1.0F;
      float var8 = var1 != 1 && var1 != ((Integer)this.f_while[11]) - 1 ? var3 : -var3;
      float var9 = var1 <= 1 ? -var4 : var4;
      ((float[])((float[])this.f_while[7]))[var1] = var8 * var5 * ((Source576a)((Source576a)this.f_while[0])).m_while(0.18F, 1.65F) * (0.42F + var6 * 0.78F) * var7;
      ((float[])((float[])this.f_while[8]))[var1] = var9 * var5 * ((Source576a)((Source576a)this.f_while[0])).m_while(0.12F, 0.95F) * (0.28F + var6 * 0.9F);
      if (var1 > 0 && Math.abs(((float[])((float[])this.f_while[7]))[var1] - ((float[])((float[])this.f_while[7]))[var1 - 1]) < var5 * 0.28F) {
         ((float[])((float[])this.f_while[7]))[var1] = ((float[])((float[])this.f_while[7]))[var1] + var8 * var5 * ((Source576a)((Source576a)this.f_while[0])).m_while(0.32F, 0.9F);
      }

      if (var1 > 0 && Math.abs(((float[])((float[])this.f_while[8]))[var1] - ((float[])((float[])this.f_while[8]))[var1 - 1]) < var5 * 0.18F) {
         ((float[])((float[])this.f_while[8]))[var1] = ((float[])((float[])this.f_while[8]))[var1] + var9 * var5 * ((Source576a)((Source576a)this.f_while[0])).m_while(0.2F, 0.62F);
      }
   }

   private float m_while(float var1, double var2, boolean var4) {
      if (var2 <= 1.0E-5) {
         return Math.max(var4 ? 0.35F : 0.25F, var1);
      }

      float var5 = var4 ? 0.35F : 0.25F;
      int var6 = Math.max(1, Math.round(Math.max(var5, var1) / (float)var2));
      return var6 * (float)var2;
   }

   private static long m_while(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ -1069561826099644975L;
   }

   private float m_while(float var1, float var2) {
      if (Math.abs(var1) > 1.0E-4F) {
         return var1 > 0.0F ? 1.0F : -1.0F;
      } else if (Math.abs(var2) > 1.0E-4F) {
         return var2 > 0.0F ? 1.0F : -1.0F;
      } else {
         return ((Source576a)((Source576a)this.f_while[0])).m_while();
      }
   }

   private float m_while(int var1, float var2) {
      if (var1 == 0) {
         return ((Source576a)((Source576a)this.f_while[0])).m_while(0.18F, 0.42F);
      } else if (var1 == 1) {
         return ((Source576a)((Source576a)this.f_while[0])).m_while(0.38F, 0.68F);
      } else {
         return var1 >= ((Integer)this.f_while[11]) - 2
            ? ((Source576a)((Source576a)this.f_while[0])).m_while(0.86F, 1.18F)
            : ((Source576a)((Source576a)this.f_while[0])).m_while(0.58F, 1.02F)
               + (float)Math.sin(var2 * Math.PI * 1.25) * ((Source576a)((Source576a)this.f_while[0])).m_while(-0.1F, 0.16F);
      }
   }

   private float m_while(float var1, float var2, float var3, float var4, boolean var5) {
      float var6 = Math.abs(var3) > var4 ? var3 : var2;
      if (Math.abs(var6) <= 1.0E-4F) {
         float var9 = var4 * (var5 ? 2.4F : 0.9F);
         return OOCJ.m_super(var1, -var9, var9);
      }

      if (Math.signum(var1) != Math.signum(var6) && Math.abs(var6) > var4 * 1.6F) {
         var1 = Math.signum(var6) * Math.abs(var1);
      }

      float var7 = var4 * ((Source576a)((Source576a)this.f_while[0])).m_while(var5 ? 1.8F : 0.75F, var5 ? 5.6F : 2.1F);
      float var8 = Math.abs(var6) + var7;
      return OOCJ.m_super(var1, -var8, var8);
   }

   public Source5764() {
      this.m_double();
      Source576a var5 = new Source576a();
      this.f_while[0] = var5;
      float[] var6 = new float[8];
      this.f_while[1] = var6;
      float[] var7 = new float[8];
      this.f_while[2] = var7;
      float[] var8 = new float[8];
      this.f_while[3] = var8;
      float[] var9 = new float[8];
      this.f_while[4] = var9;
      float[] var10 = new float[8];
      this.f_while[5] = var10;
      float[] var11 = new float[8];
      this.f_while[6] = var11;
      float[] var12 = new float[8];
      this.f_while[7] = var12;
      float[] var13 = new float[8];
      this.f_while[8] = var13;
      Integer var14 = Integer.MIN_VALUE;
      this.f_while[9] = var14;
   }

   static {
      ntfClinit();
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[150];
        short[] sArray2 = f_static = sArray;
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
        sArray2[10] = 9;
        sArray2[11] = 10;
        sArray2[12] = 11;
        sArray2[13] = 12;
        sArray2[14] = 13;
        sArray2[15] = 14;
        sArray2[16] = 15;
        sArray2[17] = 16;
        sArray2[18] = 17;
        sArray2[19] = 0;
        sArray2[20] = 1;
        sArray2[21] = 2;
        sArray2[22] = 3;
        sArray2[23] = 4;
        sArray2[24] = 5;
        sArray2[25] = 6;
        sArray2[26] = 7;
        sArray2[27] = 8;
        sArray2[28] = 10;
        sArray2[29] = 10;
        sArray2[30] = 0;
        sArray2[31] = 0;
        sArray2[32] = 1;
        sArray2[33] = 3;
        sArray2[34] = 2;
        sArray2[35] = 4;
        sArray2[36] = 7;
        sArray2[37] = 8;
        sArray2[38] = 5;
        sArray2[39] = 6;
        sArray2[40] = 9;
        sArray2[41] = 9;
        sArray2[42] = 9;
        sArray2[43] = 9;
        sArray2[44] = 10;
        sArray2[45] = 0;
        sArray2[46] = 0;
        sArray2[47] = 0;
        sArray2[48] = 11;
        sArray2[49] = 0;
        sArray2[50] = 16;
        sArray2[51] = 12;
        sArray2[52] = 13;
        sArray2[53] = 14;
        sArray2[54] = 15;
        sArray2[55] = 11;
        sArray2[56] = 11;
        sArray2[57] = 0;
        sArray2[58] = 11;
        sArray2[59] = 0;
        sArray2[60] = 1;
        sArray2[61] = 0;
        sArray2[62] = 2;
        sArray2[63] = 0;
        sArray2[64] = 0;
        sArray2[65] = 1;
        sArray2[66] = 0;
        sArray2[67] = 0;
        sArray2[68] = 2;
        sArray2[69] = 0;
        sArray2[70] = 0;
        sArray2[71] = 0;
        sArray2[72] = 1;
        sArray2[73] = 1;
        sArray2[74] = 1;
        sArray2[75] = 0;
        sArray2[76] = 0;
        sArray2[77] = 2;
        sArray2[78] = 2;
        sArray2[79] = 2;
        sArray2[80] = 0;
        sArray2[81] = 0;
        sArray2[82] = 3;
        sArray2[83] = 0;
        sArray2[84] = 4;
        sArray2[85] = 0;
        sArray2[86] = 0;
        sArray2[87] = 3;
        sArray2[88] = 3;
        sArray2[89] = 0;
        sArray2[90] = 0;
        sArray2[91] = 4;
        sArray2[92] = 4;
        sArray2[93] = 0;
        sArray2[94] = 5;
        sArray2[95] = 0;
        sArray2[96] = 6;
        sArray2[97] = 0;
        sArray2[98] = 5;
        sArray2[99] = 0;
        sArray2[100] = 6;
        sArray2[101] = 0;
        sArray2[102] = 17;
        sArray2[103] = 0;
        sArray2[104] = 0;
        sArray2[105] = 11;
        sArray2[106] = 0;
        sArray2[107] = 0;
        sArray2[108] = 0;
        sArray2[109] = 0;
        sArray2[110] = 0;
        sArray2[111] = 11;
        sArray2[112] = 0;
        sArray2[113] = 0;
        sArray2[114] = 0;
        sArray2[115] = 11;
        sArray2[116] = 11;
        sArray2[117] = 7;
        sArray2[118] = 0;
        sArray2[119] = 8;
        sArray2[120] = 0;
        sArray2[121] = 7;
        sArray2[122] = 7;
        sArray2[123] = 7;
        sArray2[124] = 0;
        sArray2[125] = 8;
        sArray2[126] = 8;
        sArray2[127] = 8;
        sArray2[128] = 0;
        sArray2[129] = 12;
        sArray2[130] = 13;
        sArray2[131] = 14;
        sArray2[132] = 15;
        sArray2[133] = 0;
        sArray2[134] = 17;
        sArray2[135] = 16;
        sArray2[136] = 10;
        sArray2[137] = 11;
        sArray2[138] = 17;
        sArray2[139] = 0;
        sArray2[140] = 12;
        sArray2[141] = 13;
        sArray2[142] = 14;
        sArray2[143] = 15;
        sArray2[144] = 0;
        sArray2[145] = 12;
        sArray2[146] = 14;
        sArray2[147] = 13;
        sArray2[148] = 15;
        sArray2[149] = 0;
        byte[] byArray = new byte[39];
        byte[] byArray2 = f_protected = byArray;
        byArray2[0] = 8;
        byArray2[1] = 8;
        byArray2[2] = 8;
        byArray2[3] = 8;
        byArray2[4] = 8;
        byArray2[5] = 8;
        byArray2[6] = 8;
        byArray2[7] = 8;
        byArray2[8] = 8;
        byArray2[9] = 5;
        byArray2[10] = 7;
        byArray2[11] = 5;
        byArray2[12] = 8;
        byArray2[13] = 4;
        byArray2[14] = 7;
        byArray2[15] = 2;
        byArray2[16] = 2;
        byArray2[17] = 2;
        byArray2[18] = 2;
        byArray2[19] = 4;
        byArray2[20] = 2;
        byArray2[21] = 3;
        byArray2[22] = -1;
        byArray2[23] = -1;
        byArray2[24] = 3;
        byArray2[25] = 2;
        byArray2[26] = -1;
        byArray2[27] = -1;
        byArray2[28] = 18;
        byArray2[29] = 9;
        byArray2[30] = 10;
        byArray2[31] = 11;
        byArray2[32] = 12;
        byArray2[33] = 13;
        byArray2[34] = 14;
        byArray2[35] = 15;
        byArray2[36] = 16;
        byArray2[37] = 17;
        byArray2[38] = 8;
        int[] nArray = new int[3];
        int[] nArray2 = f_double = nArray;
        nArray2[0] = Integer.MIN_VALUE;
        nArray2[1] = Integer.MIN_VALUE;
        nArray2[2] = Integer.MIN_VALUE;
        double[] dArray = new double[11];
        double[] dArray2 = f_long = dArray;
        dArray2[0] = 0.035f;
        dArray2[1] = 0.035f;
        dArray2[2] = Math.PI;
        dArray2[3] = Math.PI;
        dArray2[4] = 1.7;
        dArray2[5] = Math.PI;
        dArray2[6] = 1.25;
        dArray2[7] = Math.PI;
        dArray2[8] = 1.0E-5;
        dArray2[9] = 1.0E-5;
        dArray2[10] = 1.0E-5;
        long[] lArray = new long[4];
        long[] lArray2 = f_interface = lArray;
        lArray2[0] = 0L;
        lArray2[1] = 95L;
        lArray2[2] = 95L;
        lArray2[3] = 0L;
        float[] fArray = new float[181];
        float[] fArray2 = f_transient = fArray;
        fArray2[0] = 1.0f;
        fArray2[1] = 1.0f;
        fArray2[2] = 0.0f;
        fArray2[3] = 0.0f;
        fArray2[4] = 1.0f;
        fArray2[5] = 1.0f;
        fArray2[6] = 0.0f;
        fArray2[7] = 0.0f;
        fArray2[8] = 0.0f;
        fArray2[9] = 0.35f;
        fArray2[10] = 0.25f;
        fArray2[11] = 0.32f;
        fArray2[12] = 0.86f;
        fArray2[13] = 0.24f;
        fArray2[14] = 0.62f;
        fArray2[15] = 0.0f;
        fArray2[16] = 0.0f;
        fArray2[17] = 0.0f;
        fArray2[18] = 0.0f;
        fArray2[19] = 0.0f;
        fArray2[20] = 0.0f;
        fArray2[21] = -90.0f;
        fArray2[22] = 90.0f;
        fArray2[23] = 118.0f;
        fArray2[24] = 145.0f;
        fArray2[25] = 230.0f;
        fArray2[26] = 245.0f;
        fArray2[27] = 285.0f;
        fArray2[28] = 0.12f;
        fArray2[29] = 0.18f;
        fArray2[30] = 0.32f;
        fArray2[31] = 0.24f;
        fArray2[32] = 0.0f;
        fArray2[33] = 0.08f;
        fArray2[34] = 0.22f;
        fArray2[35] = 0.0f;
        fArray2[36] = -0.08f;
        fArray2[37] = 0.16f;
        fArray2[38] = 0.72f;
        fArray2[39] = 0.58f;
        fArray2[40] = 1.22f;
        fArray2[41] = -0.06f;
        fArray2[42] = 0.14f;
        fArray2[43] = 0.04f;
        fArray2[44] = 0.12f;
        fArray2[45] = 0.0f;
        fArray2[46] = 0.28f;
        fArray2[47] = 1.16f;
        fArray2[48] = 0.72f;
        fArray2[49] = 1.08f;
        fArray2[50] = -0.18f;
        fArray2[51] = 0.28f;
        fArray2[52] = 0.48f;
        fArray2[53] = 1.34f;
        fArray2[54] = 0.54f;
        fArray2[55] = 0.98f;
        fArray2[56] = -0.12f;
        fArray2[57] = 0.24f;
        fArray2[58] = 0.1f;
        fArray2[59] = 0.24f;
        fArray2[60] = 0.0f;
        fArray2[61] = 0.34f;
        fArray2[62] = 1.22f;
        fArray2[63] = 0.045f;
        fArray2[64] = 0.05f;
        fArray2[65] = 0.16f;
        fArray2[66] = 0.035f;
        fArray2[67] = 0.04f;
        fArray2[68] = 0.12f;
        fArray2[69] = 0.16f;
        fArray2[70] = 0.42f;
        fArray2[71] = 0.25f;
        fArray2[72] = 1.45f;
        fArray2[73] = 2.85f;
        fArray2[74] = 1.95f;
        fArray2[75] = 0.14f;
        fArray2[76] = 0.12f;
        fArray2[77] = 0.95f;
        fArray2[78] = 1.08f;
        fArray2[79] = 0.72f;
        fArray2[80] = 0.34f;
        fArray2[81] = 0.35f;
        fArray2[82] = 0.86f;
        fArray2[83] = 0.28f;
        fArray2[84] = 0.25f;
        fArray2[85] = 0.72f;
        fArray2[86] = 0.92f;
        fArray2[87] = 0.78f;
        fArray2[88] = 1.22f;
        fArray2[89] = 1.12f;
        fArray2[90] = 0.62f;
        fArray2[91] = 0.78f;
        fArray2[92] = 0.92f;
        fArray2[93] = 1.16f;
        fArray2[94] = 0.82f;
        fArray2[95] = 1.44f;
        fArray2[96] = 1.26f;
        fArray2[97] = 0.68f;
        fArray2[98] = 1.22f;
        fArray2[99] = 1.08f;
        fArray2[100] = 0.82f;
        fArray2[101] = 1.08f;
        fArray2[102] = 0.54f;
        fArray2[103] = 0.82f;
        fArray2[104] = 0.74f;
        fArray2[105] = 1.04f;
        fArray2[106] = 0.68f;
        fArray2[107] = 1.12f;
        fArray2[108] = -0.12f;
        fArray2[109] = 0.18f;
        fArray2[110] = 0.18f;
        fArray2[111] = 0.42f;
        fArray2[112] = 0.38f;
        fArray2[113] = 0.68f;
        fArray2[114] = 0.86f;
        fArray2[115] = 1.18f;
        fArray2[116] = 0.58f;
        fArray2[117] = 1.02f;
        fArray2[118] = -0.1f;
        fArray2[119] = 0.16f;
        fArray2[120] = -1.0f;
        fArray2[121] = 1.0f;
        fArray2[122] = 0.18f;
        fArray2[123] = 1.65f;
        fArray2[124] = 0.42f;
        fArray2[125] = 0.78f;
        fArray2[126] = 0.12f;
        fArray2[127] = 0.95f;
        fArray2[128] = 0.28f;
        fArray2[129] = 0.9f;
        fArray2[130] = 0.28f;
        fArray2[131] = 0.32f;
        fArray2[132] = 0.9f;
        fArray2[133] = 0.18f;
        fArray2[134] = 0.2f;
        fArray2[135] = 0.62f;
        fArray2[136] = 0.7f;
        fArray2[137] = 0.0f;
        fArray2[138] = 0.46f;
        fArray2[139] = 0.18f;
        fArray2[140] = -0.32f;
        fArray2[141] = 0.28f;
        fArray2[142] = 0.52f;
        fArray2[143] = 0.34f;
        fArray2[144] = 0.55f;
        fArray2[145] = 0.28f;
        fArray2[146] = 1.85f;
        fArray2[147] = 1.08f;
        fArray2[148] = 1.0E-4f;
        fArray2[149] = 1.0E-4f;
        fArray2[150] = 1.0E-4f;
        fArray2[151] = 2.4f;
        fArray2[152] = 0.9f;
        fArray2[153] = 1.6f;
        fArray2[154] = 1.8f;
        fArray2[155] = 0.75f;
        fArray2[156] = 5.6f;
        fArray2[157] = 2.1f;
        fArray2[158] = 0.74f;
        fArray2[159] = 0.52f;
        fArray2[160] = 0.31f;
        fArray2[161] = 0.16f;
        fArray2[162] = -90.0f;
        fArray2[163] = 90.0f;
        fArray2[164] = 1.0E-4f;
        fArray2[165] = 0.0f;
        fArray2[166] = 1.0E-4f;
        fArray2[167] = 1.0E-4f;
        fArray2[168] = 0.0f;
        fArray2[169] = 0.35f;
        fArray2[170] = 0.25f;
        fArray2[171] = 0.35f;
        fArray2[172] = 0.25f;
        fArray2[173] = 1.0E-4f;
        fArray2[174] = 0.0f;
        fArray2[175] = 1.0f;
        fArray2[176] = -1.0f;
        fArray2[177] = 1.0E-4f;
        fArray2[178] = 0.0f;
        fArray2[179] = 1.0f;
        fArray2[180] = -1.0f;
        boolean[] blArray = new boolean[68];
        boolean[] blArray2 = f_try = blArray;
        blArray2[0] = false;
        blArray2[1] = false;
        blArray2[2] = false;
        blArray2[3] = false;
        blArray2[4] = false;
        blArray2[5] = false;
        blArray2[6] = false;
        blArray2[7] = false;
        blArray2[8] = true;
        blArray2[9] = true;
        blArray2[10] = false;
        blArray2[11] = true;
        blArray2[12] = false;
        blArray2[13] = true;
        blArray2[14] = false;
        blArray2[15] = true;
        blArray2[16] = false;
        blArray2[17] = true;
        blArray2[18] = false;
        blArray2[19] = true;
        blArray2[20] = false;
        blArray2[21] = false;
        blArray2[22] = false;
        blArray2[23] = false;
        blArray2[24] = false;
        blArray2[25] = false;
        blArray2[26] = true;
        blArray2[27] = true;
        blArray2[28] = true;
        blArray2[29] = true;
        blArray2[30] = true;
        blArray2[31] = true;
        blArray2[32] = true;
        blArray2[33] = true;
        blArray2[34] = true;
        blArray2[35] = true;
        blArray2[36] = true;
        blArray2[37] = true;
        blArray2[38] = true;
        blArray2[39] = true;
        blArray2[40] = true;
        blArray2[41] = true;
        blArray2[42] = true;
        blArray2[43] = false;
        blArray2[44] = false;
        blArray2[45] = false;
        blArray2[46] = true;
        blArray2[47] = false;
        blArray2[48] = true;
        blArray2[49] = false;
        blArray2[50] = true;
        blArray2[51] = true;
        blArray2[52] = true;
        blArray2[53] = true;
        blArray2[54] = true;
        blArray2[55] = false;
        blArray2[56] = true;
        blArray2[57] = true;
        blArray2[58] = false;
        blArray2[59] = false;
        blArray2[60] = false;
        blArray2[61] = false;
        blArray2[62] = false;
        blArray2[63] = false;
        blArray2[64] = false;
        blArray2[65] = false;
        blArray2[66] = true;
        blArray2[67] = false;
        boolean[] blArray3 = f_try;
        Object[] objectArray = new Object[1];
        Object[] objectArray2 = f_super = objectArray;
        boolean[] blArray4 = f_try;
        byte[] byArray3 = f_protected;
        Integer n = 8;
        objectArray2[0] = n;
    }
}
