package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source5752 {
   private static long[] f_static;
   private static byte[] f_try;
   private static float[] f_long;
   private static double[] f_transient;
   private static boolean[] f_double;
   private static int[] f_protected;
   private static short[] f_interface;
   public static Object[] f_super;
   public Object[] f_while;

   private void m_transient() {
      Object[] var1 = this.f_while;
      if (var1 == null) {
         byte[] var2 = f_try;
         Object[] var3 = new Object[23];
         this.f_while = var3;
         Object[] var4 = this.f_while;
         byte[] var5 = f_try;
         long[] var6 = f_static;
         Long var7 = 0L;
         var4[11] = var7;
         byte[] var8 = f_try;
         float[] var9 = f_long;
         Float var10 = 0.0F;
         var4[12] = var10;
         byte[] var11 = f_try;
         float[] var12 = f_long;
         Float var13 = 0.0F;
         var4[13] = var13;
         byte[] var14 = f_try;
         float[] var15 = f_long;
         Float var16 = 0.0F;
         var4[14] = var16;
         byte[] var17 = f_try;
         float[] var18 = f_long;
         Float var19 = 0.0F;
         var4[15] = var19;
         byte[] var20 = f_try;
         boolean[] var21 = f_double;
         Integer var22 = 0;
         var4[16] = var22;
         byte[] var23 = f_try;
         boolean[] var24 = f_double;
         Integer var25 = 0;
         var4[17] = var25;
         byte[] var26 = f_try;
         boolean[] var27 = f_double;
         Integer var28 = 0;
         var4[18] = var28;
         byte[] var29 = f_try;
         boolean[] var30 = f_double;
         Integer var31 = 0;
         var4[19] = var31;
         byte[] var32 = f_try;
         boolean[] var33 = f_double;
         Integer var34 = 0;
         var4[20] = var34;
         byte[] var35 = f_try;
         boolean[] var36 = f_double;
         Integer var37 = 0;
         var4[21] = var37;
         byte[] var38 = f_try;
         boolean[] var39 = f_double;
         Boolean var40 = false;
         var4[22] = var40;
      }
   }

   private int m_try() {
      return ((Boolean)this.f_while[22]) && ((Integer)this.f_while[17]) != 0 ? ((int[])((int[])this.f_while[6]))[(((Integer)this.f_while[16]) - 1 + 18) % 18] : 0;
   }

   private void m_super(long var1, float var3, boolean var4, boolean var5) {
      if (var1 >= (Long)((Long)this.f_while[11])) {
         float var6 = (var4 ? 0.58F : 0.0F) + (var5 ? 0.42F : 0.0F);
         Float var11 = ((Source576a)((Source576a)this.f_while[0])).m_while(-var3 * (0.28F + var6 * 0.22F), var3 * (0.36F + var6 * 0.36F));
         this.f_while[12] = var11;
         Float var12 = ((Source576a)((Source576a)this.f_while[0])).m_while(-var3 * (0.14F + var6 * 0.12F), var3 * (0.18F + var6 * 0.18F));
         this.f_while[13] = var12;
         Float var13 = ((Source576a)((Source576a)this.f_while[0])).m_while(-0.083728F - var6 * 0.027362F, 0.117263F + var6 * 0.043728F);
         this.f_while[14] = var13;
         Float var14 = ((Source576a)((Source576a)this.f_while[0])).m_while(-0.063728F - var6 * 0.018273F, 0.092736F + var6 * 0.027362F);
         this.f_while[15] = var14;
         Long var15 = var1 + (long)((Source576a)((Source576a)this.f_while[0])).m_while(var4 ? 28.372639F : 42.736282F, var5 ? 88.82736F : 136.37263F);
         this.f_while[11] = var15;
      }
   }

   private int m_super(int var1, boolean var2) {
      int var3 = 0;

      for (int var4 = 0; var4 < ((Integer)this.f_while[17]); var4++) {
         int var5 = var2 ? ((int[])((int[])this.f_while[3]))[var4] : ((int[])((int[])this.f_while[4]))[var4];
         if (var5 == var1 || Math.abs(var5) == Math.abs(var1)) {
            var3++;
         }
      }

      return var3;
   }

   private float m_super(float var1, float var2, boolean var3, boolean var4) {
      int var5 = Math.max(1, Math.round(var1 / var2));
      int var6 = var3 ? (Integer)((Integer)this.f_while[20]) : (Integer)((Integer)this.f_while[21]);

      for (int var7 = 0; var7 < 7 && this.m_while(var5, var3); var7++) {
         int var8 = this.m_super(var5, var6, var3);
         int var9 = var3 ? (var4 ? 9 : 6) : (var4 ? 6 : 4);
         var5 += var8 * ((Source576a)((Source576a)this.f_while[0])).m_super(1 + var7 / 2, var9);
         var5 = Math.max(1, var5);
      }

      return var5 * var2;
   }

   public void m_super() {
      Long var6 = 0L;
      this.f_while[11] = var6;
      Float var7 = 0.0F;
      this.f_while[12] = var7;
      Float var8 = 0.0F;
      this.f_while[13] = var8;
      Float var9 = 0.0F;
      this.f_while[14] = var9;
      Float var10 = 0.0F;
      this.f_while[15] = var10;
      Integer var11 = 0;
      this.f_while[16] = var11;
      Integer var12 = 0;
      this.f_while[17] = var12;
      Integer var13 = 0;
      this.f_while[18] = var13;
      Integer var14 = 0;
      this.f_while[19] = var14;
      Integer var15 = 0;
      this.f_while[20] = var15;
      Integer var16 = 0;
      this.f_while[21] = var16;
      Boolean var17 = false;
      this.f_while[22] = var17;

      for (int var1 = 0; var1 < 18; var1++) {
         ((int[])((int[])this.f_while[1]))[var1] = 0;
         ((int[])((int[])this.f_while[2]))[var1] = 0;
         ((int[])((int[])this.f_while[3]))[var1] = 0;
         ((int[])((int[])this.f_while[4]))[var1] = 0;
         ((int[])((int[])this.f_while[5]))[var1] = 0;
         ((int[])((int[])this.f_while[6]))[var1] = 0;
         ((int[])((int[])this.f_while[7]))[var1] = 0;
         ((int[])((int[])this.f_while[8]))[var1] = 0;
         ((int[])((int[])this.f_while[9]))[var1] = 0;
         ((int[])((int[])this.f_while[10]))[var1] = 0;
      }

      ((Source576a)((Source576a)this.f_while[0])).m_super();
   }

   public Source576e m_super(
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
      if (var3 != null && var4 != null && var5 != null) {
         float var15 = (float)Math.max(var6, 0.035F);
         this.m_super(System.currentTimeMillis(), var15, var11, var12);
         float var16 = Source576f.m_super(var3.m_protected(), var5.m_protected());
         float var17 = var8 ? 0.0F : var5.m_super() - var3.m_super();
         float var18 = Source576f.m_super(var3.m_protected(), var4.m_protected());
         float var19 = var4.m_super() - var3.m_super();
         float var20 = (Float)((Float)this.f_while[12]) + ((Source576a)((Source576a)this.f_while[0])).m_super(true, var15 * (0.263728F + (var11 ? 0.327362F : 0.0F)));
         float var21 = var8 ? 0.0F : (Float)((Float)this.f_while[13]) + ((Source576a)((Source576a)this.f_while[0])).m_super(false, var15 * (0.127362F + (var12 ? 0.172638F : 0.0F)));
         var16 = this.m_super(var16 + var20, var18, var15, true, var11 || var12);
         var17 = var8 ? 0.0F : this.m_super(var17 + var21, var19, var15, false, var11 || var12);
         var16 = this.m_super(var16, var6, true);
         var17 = var8 ? 0.0F : this.m_super(var17, var6, false);
         Source5769 var22 = this.m_super(var16, var17, var18, var19, var6, var8, var11 || var12);
         var16 = var22.m_while();
         var17 = var22.m_super();
         cg var23 = new cg(var3.m_protected() + var16, OOCJ.m_super(var3.m_super() + var17, -90.0F, 90.0F));
         if (var9 && !var10 && var1 != null && !var1.m_super(var2, var23)) {
            var23 = this.m_super(var1, var2, var3, var5, var16, var17, var6, var8);
            var16 = Source576f.m_super(var3.m_protected(), var23.m_protected());
            var17 = var8 ? 0.0F : var23.m_super() - var3.m_super();
         }

         float var24 = Math.max(0.004F, var15 * 0.183728F);
         float var25 = this.m_super(Math.max(Math.abs(var16) + var24, var13 * (1.0F + (Float)((Float)this.f_while[14]))), var24, true, var11 || var12);
         float var26 = this.m_super(Math.max(Math.abs(var17) + var24, var14 * (1.0F + (Float)((Float)this.f_while[15]))), var24, false, var11 || var12);
         this.m_super(var16, var17, var25, var26, var6, var24);
         return new Source576e(var23, var25, var26);
      } else {
         return new Source576e(var5, var13, var14);
      }
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ -2212017726807180928L;
   }

   private float m_super(float var1, double var2, boolean var4) {
      if (!(Math.abs(var1) <= 1.0E-4F) && !(var2 <= 1.0E-5)) {
         int var5 = Math.round(var1 / (float)var2);
         if (var5 == 0) {
            var5 = var1 > 0.0F ? 1 : -1;
         }

         int var6 = var4 ? (Integer)((Integer)this.f_while[18]) : (Integer)((Integer)this.f_while[19]);
         if (var5 == var6 && Math.abs(var5) > 1 || this.m_super(var5, var4) > 2) {
            int var7 = var5 == 0 ? ((Source576a)((Source576a)this.f_while[0])).m_while() : (var5 > 0 ? 1 : -1);
            var5 += var7 * ((Source576a)((Source576a)this.f_while[0])).m_super(1, var4 ? 4 : 3);
            if (var5 == 0) {
               var5 = var7;
            }
         }

         return var5 * (float)var2;
      } else {
         return var1;
      }
   }

   private boolean m_super(float var1, float var2, double var3, boolean var5) {
      int var6 = this.m_while(var1, var3);
      int var7 = var5 ? 0 : this.m_while(var2, var3);
      if (var6 == 0 && var7 == 0) {
         return false;
      }

      int var8 = ((Boolean)this.f_while[22]) ? var6 - (Integer)((Integer)this.f_while[18]) : 0;
      int var9 = ((Boolean)this.f_while[22]) ? var7 - (Integer)((Integer)this.f_while[19]) : 0;
      if ((Boolean)((Boolean)this.f_while[22]) && var6 == (Integer)((Integer)this.f_while[18]) && var7 == (Integer)((Integer)this.f_while[19])) {
         return true;
      }

      if ((Boolean)((Boolean)this.f_while[22]) && var8 == this.m_this() && var9 == this.m_try() && Math.abs(var6) + Math.abs(var7) > 1) {
         return true;
      }

      int var10 = 0;
      int var11 = 0;
      int var12 = 0;

      for (int var13 = 0; var13 < ((Integer)this.f_while[17]); var13++) {
         if (((int[])((int[])this.f_while[3]))[var13] == var6 && ((int[])((int[])this.f_while[4]))[var13] == var7) {
            var10++;
         }

         if (((int[])((int[])this.f_while[5]))[var13] == var8 && ((int[])((int[])this.f_while[6]))[var13] == var9 && (var8 != 0 || var9 != 0)) {
            var11++;
         }

         if (Math.abs(((int[])((int[])this.f_while[3]))[var13]) == Math.abs(var6) && Math.abs(((int[])((int[])this.f_while[4]))[var13]) == Math.abs(var7)) {
            var12++;
         }
      }

      if (var10 <= 0 && var11 <= 0 && var12 <= 1) {
         if ((Integer)((Integer)this.f_while[17]) < 4) {
            return false;
         }

         int var19 = ((Integer)((Integer)this.f_while[16]) - 1 + 18) % 18;
         int var14 = ((Integer)((Integer)this.f_while[16]) - 2 + 18) % 18;
         int var15 = var6 - ((int[])((int[])this.f_while[3]))[var19];
         int var16 = var7 - ((int[])((int[])this.f_while[4]))[var19];
         int var17 = ((int[])((int[])this.f_while[3]))[var19] - ((int[])((int[])this.f_while[3]))[var14];
         int var18 = ((int[])((int[])this.f_while[4]))[var19] - ((int[])((int[])this.f_while[4]))[var14];
         return var15 == var17 && var16 == var18 && (var15 != 0 || var16 != 0);
      } else {
         return true;
      }
   }

   private float m_super(float var1, float var2, float var3, boolean var4, boolean var5) {
      if (Math.abs(var2) <= 1.0E-4F) {
         float var7 = var3 * (var4 ? 4.372638F : 2.172638F);
         return OOCJ.m_super(var1, -var7, var7);
      } else {
         float var6 = var3 * (var4 ? 2.827362F : 1.372638F) * (var5 ? 1.427362F : 1.0F);
         return OOCJ.m_super(var1, -Math.abs(var2) - var6, Math.abs(var2) + var6);
      }
   }

   private cg m_super(Source7061 var1, ORn var2, cg var3, cg var4, float var5, float var6, double var7, boolean var9) {
      float[] var10 = new float[]{0.82F, 0.64F, 0.46F, 0.28F, -0.22F};

      for (float var14 : var10) {
         cg var15 = new cg(
            var3.m_protected() + this.m_super(var5 * var14, var7),
            OOCJ.m_super(var3.m_super() + (var9 ? 0.0F : this.m_super(var6 * var14, var7)), -90.0F, 90.0F)
         );
         if (var1.m_super(var2, var15)) {
            return var15;
         }
      }

      return var4;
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

   private float m_super(float var1, float var2) {
      if (Math.abs(var1) > 1.0E-4F) {
         return var1 > 0.0F ? 1.0F : -1.0F;
      } else if (Math.abs(var2) > 1.0E-4F) {
         return var2 > 0.0F ? 1.0F : -1.0F;
      } else {
         return ((Source576a)((Source576a)this.f_while[0])).m_while();
      }
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ -1029188828;
   }

   private void m_super(float var1, float var2, float var3, float var4, double var5, float var7) {
      int var8 = this.m_while(var1, var5);
      int var9 = this.m_while(var2, var5);
      int var10 = ((Boolean)this.f_while[22]) ? var8 - (Integer)((Integer)this.f_while[18]) : 0;
      int var11 = ((Boolean)this.f_while[22]) ? var9 - (Integer)((Integer)this.f_while[19]) : 0;
      int var12 = Math.round(var3 / var7);
      int var13 = Math.round(var4 / var7);
      int var14 = ((Boolean)this.f_while[22]) ? var12 - (Integer)((Integer)this.f_while[20]) : 0;
      int var15 = ((Boolean)this.f_while[22]) ? var13 - (Integer)((Integer)this.f_while[21]) : 0;
      ((int[])((int[])this.f_while[1]))[((Integer)this.f_while[16])] = (var8 + 32768) * 65537 ^ var9 + 32768;
      ((int[])((int[])this.f_while[2]))[((Integer)this.f_while[16])] = (var12 + 32768) * 65537 ^ var13 + 32768;
      ((int[])((int[])this.f_while[3]))[((Integer)this.f_while[16])] = var8;
      ((int[])((int[])this.f_while[4]))[((Integer)this.f_while[16])] = var9;
      ((int[])((int[])this.f_while[5]))[((Integer)this.f_while[16])] = var10;
      ((int[])((int[])this.f_while[6]))[((Integer)this.f_while[16])] = var11;
      ((int[])((int[])this.f_while[7]))[((Integer)this.f_while[16])] = var12;
      ((int[])((int[])this.f_while[8]))[((Integer)this.f_while[16])] = var13;
      ((int[])((int[])this.f_while[9]))[((Integer)this.f_while[16])] = var14;
      ((int[])((int[])this.f_while[10]))[((Integer)this.f_while[16])] = var15;
      Integer var20 = ((Integer)((Integer)this.f_while[16]) + 1) % 18;
      this.f_while[16] = var20;
      Integer var21 = Math.min(18, (Integer)((Integer)this.f_while[17]) + 1);
      this.f_while[17] = var21;
      Integer var22 = var8;
      this.f_while[18] = var22;
      Integer var23 = var9;
      this.f_while[19] = var23;
      Integer var24 = var12;
      this.f_while[20] = var24;
      Integer var25 = var13;
      this.f_while[21] = var25;
      Boolean var26 = true;
      this.f_while[22] = var26;
   }

   private int m_super(boolean var1) {
      if ((Boolean)((Boolean)this.f_while[22]) && (Integer)((Integer)this.f_while[17]) != 0) {
         int var2 = ((Integer)((Integer)this.f_while[16]) - 1 + 18) % 18;
         return var1 ? ((int[])((int[])this.f_while[9]))[var2] : ((int[])((int[])this.f_while[10]))[var2];
      } else {
         return 0;
      }
   }

   private Source5769 m_super(float var1, float var2, float var3, float var4, double var5, boolean var7, boolean var8) {
      if (var5 <= 1.0E-5) {
         return new Source5769(var1, var2);
      }

      float var9 = var1;
      float var10 = var7 ? 0.0F : var2;

      for (int var11 = 0; var11 < 8 && this.m_super(var9, var10, var5, var7); var11++) {
         float var12 = this.m_super(var3, var9);
         float var13 = var7 ? 0.0F : this.m_super(var4, var10);
         float var14 = var12 * (float)var5 * ((Source576a)((Source576a)this.f_while[0])).m_while(0.75F + var11 * 0.24F, var8 ? 4.8F : 3.2F);
         float var15 = var7 ? 0.0F : var13 * (float)var5 * ((Source576a)((Source576a)this.f_while[0])).m_while(0.38F + var11 * 0.12F, var8 ? 2.8F : 1.75F);
         if ((var11 & 1) == 1 && !var7) {
            var15 = -var15 * ((Source576a)((Source576a)this.f_while[0])).m_while(0.55F, 1.15F);
         }

         if (var11 >= 3 && ((Source576a)((Source576a)this.f_while[0])).m_super(0.42F)) {
            var14 = -var14 * ((Source576a)((Source576a)this.f_while[0])).m_while(0.35F, 0.8F);
         }

         var9 = this.m_super(var9 + var14, var3, (float)Math.max(var5, 0.035F), true, var8);
         var10 = var7 ? 0.0F : this.m_super(var10 + var15, var4, (float)Math.max(var5, 0.035F), false, var8);
         var9 = this.m_super(var9, var5);
         var10 = var7 ? 0.0F : this.m_super(var10, var5);
      }

      return new Source5769(var9, var10);
   }

   private int m_super(int var1, int var2, boolean var3) {
      if (var1 > var2) {
         return ((Source576a)((Source576a)this.f_while[0])).m_super(0.68F) ? 1 : -1;
      }

      if (var1 < var2) {
         return ((Source576a)((Source576a)this.f_while[0])).m_super(0.68F) ? -1 : 1;
      }

      int var4 = this.m_super(var3);
      return var4 != 0 ? -Integer.signum(var4) : ((Source576a)((Source576a)this.f_while[0])).m_while();
   }

   private boolean m_while(int var1, boolean var2) {
      if (!(Boolean)((Boolean)this.f_while[22])) {
         return false;
      }

      int var3 = var2 ? (Integer)((Integer)this.f_while[20]) : (Integer)((Integer)this.f_while[21]);
      int var4 = var1 - var3;
      int var5 = this.m_super(var2);
      if (var1 != var3 && (var4 != var5 || Math.abs(var4) > 2)) {
         int var6 = 0;
         int var7 = 0;
         int var8 = 0;

         for (int var9 = 0; var9 < ((Integer)this.f_while[17]); var9++) {
            int var10 = var2 ? ((int[])((int[])this.f_while[7]))[var9] : ((int[])((int[])this.f_while[8]))[var9];
            int var11 = var2 ? ((int[])((int[])this.f_while[9]))[var9] : ((int[])((int[])this.f_while[10]))[var9];
            if (var10 == var1) {
               var6++;
            }

            if (Math.abs(var10) == Math.abs(var1)) {
               var7++;
            }

            if (var11 == var4 && var4 != 0) {
               var8++;
            }
         }

         if (var6 <= 0 && var7 <= 1 && var8 <= 0) {
            if ((Integer)((Integer)this.f_while[17]) >= 4) {
               int var15 = ((Integer)((Integer)this.f_while[16]) - 1 + 18) % 18;
               int var16 = ((Integer)((Integer)this.f_while[16]) - 2 + 18) % 18;
               int var17 = var2 ? ((int[])((int[])this.f_while[7]))[var15] : ((int[])((int[])this.f_while[8]))[var15];
               int var12 = var2 ? ((int[])((int[])this.f_while[7]))[var16] : ((int[])((int[])this.f_while[8]))[var16];
               int var13 = var1 - var17;
               int var14 = var17 - var12;
               if (var13 == var14) {
                  return true;
               }
            }

            return false;
         } else {
            return true;
         }
      } else {
         return true;
      }
   }

   private int m_while(float var1, double var2) {
      if (!(Math.abs(var1) <= 1.0E-4F) && !(var2 <= 1.0E-5)) {
         int var4 = Math.round(var1 / (float)var2);
         return var4 == 0 ? (var1 > 0.0F ? 1 : -1) : var4;
      } else {
         return 0;
      }
   }

   public Source5752() {
      this.m_transient();
      Source576a var5 = new Source576a();
      this.f_while[0] = var5;
      int[] var6 = new int[18];
      this.f_while[1] = var6;
      int[] var7 = new int[18];
      this.f_while[2] = var7;
      int[] var8 = new int[18];
      this.f_while[3] = var8;
      int[] var9 = new int[18];
      this.f_while[4] = var9;
      int[] var10 = new int[18];
      this.f_while[5] = var10;
      int[] var11 = new int[18];
      this.f_while[6] = var11;
      int[] var12 = new int[18];
      this.f_while[7] = var12;
      int[] var13 = new int[18];
      this.f_while[8] = var13;
      int[] var14 = new int[18];
      this.f_while[9] = var14;
      int[] var15 = new int[18];
      this.f_while[10] = var15;
   }

   static {
      ntfClinit();
   }

   private int m_this() {
      return ((Boolean)this.f_while[22]) && ((Integer)this.f_while[17]) != 0 ? ((int[])((int[])this.f_while[5]))[(((Integer)this.f_while[16]) - 1 + 18) % 18] : 0;
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[159];
        short[] sArray2 = f_interface = sArray;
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
        sArray2[12] = 12;
        sArray2[13] = 13;
        sArray2[14] = 14;
        sArray2[15] = 15;
        sArray2[16] = 16;
        sArray2[17] = 17;
        sArray2[18] = 18;
        sArray2[19] = 19;
        sArray2[20] = 20;
        sArray2[21] = 21;
        sArray2[22] = 22;
        sArray2[23] = 1;
        sArray2[24] = 2;
        sArray2[25] = 3;
        sArray2[26] = 4;
        sArray2[27] = 5;
        sArray2[28] = 6;
        sArray2[29] = 7;
        sArray2[30] = 8;
        sArray2[31] = 9;
        sArray2[32] = 10;
        sArray2[33] = 0;
        sArray2[34] = 12;
        sArray2[35] = 0;
        sArray2[36] = 13;
        sArray2[37] = 0;
        sArray2[38] = 14;
        sArray2[39] = 15;
        sArray2[40] = 11;
        sArray2[41] = 0;
        sArray2[42] = 12;
        sArray2[43] = 0;
        sArray2[44] = 13;
        sArray2[45] = 0;
        sArray2[46] = 14;
        sArray2[47] = 0;
        sArray2[48] = 15;
        sArray2[49] = 0;
        sArray2[50] = 11;
        sArray2[51] = 18;
        sArray2[52] = 19;
        sArray2[53] = 0;
        sArray2[54] = 0;
        sArray2[55] = 0;
        sArray2[56] = 0;
        sArray2[57] = 0;
        sArray2[58] = 0;
        sArray2[59] = 0;
        sArray2[60] = 22;
        sArray2[61] = 18;
        sArray2[62] = 22;
        sArray2[63] = 19;
        sArray2[64] = 22;
        sArray2[65] = 18;
        sArray2[66] = 19;
        sArray2[67] = 22;
        sArray2[68] = 17;
        sArray2[69] = 3;
        sArray2[70] = 4;
        sArray2[71] = 5;
        sArray2[72] = 6;
        sArray2[73] = 3;
        sArray2[74] = 4;
        sArray2[75] = 17;
        sArray2[76] = 16;
        sArray2[77] = 16;
        sArray2[78] = 3;
        sArray2[79] = 4;
        sArray2[80] = 3;
        sArray2[81] = 3;
        sArray2[82] = 4;
        sArray2[83] = 4;
        sArray2[84] = 20;
        sArray2[85] = 21;
        sArray2[86] = 0;
        sArray2[87] = 22;
        sArray2[88] = 20;
        sArray2[89] = 21;
        sArray2[90] = 17;
        sArray2[91] = 7;
        sArray2[92] = 8;
        sArray2[93] = 9;
        sArray2[94] = 10;
        sArray2[95] = 17;
        sArray2[96] = 16;
        sArray2[97] = 16;
        sArray2[98] = 7;
        sArray2[99] = 8;
        sArray2[100] = 7;
        sArray2[101] = 8;
        sArray2[102] = 0;
        sArray2[103] = 0;
        sArray2[104] = 0;
        sArray2[105] = 22;
        sArray2[106] = 18;
        sArray2[107] = 22;
        sArray2[108] = 19;
        sArray2[109] = 22;
        sArray2[110] = 20;
        sArray2[111] = 22;
        sArray2[112] = 21;
        sArray2[113] = 1;
        sArray2[114] = 16;
        sArray2[115] = 2;
        sArray2[116] = 16;
        sArray2[117] = 3;
        sArray2[118] = 16;
        sArray2[119] = 4;
        sArray2[120] = 16;
        sArray2[121] = 5;
        sArray2[122] = 16;
        sArray2[123] = 6;
        sArray2[124] = 16;
        sArray2[125] = 7;
        sArray2[126] = 16;
        sArray2[127] = 8;
        sArray2[128] = 16;
        sArray2[129] = 9;
        sArray2[130] = 16;
        sArray2[131] = 10;
        sArray2[132] = 16;
        sArray2[133] = 16;
        sArray2[134] = 16;
        sArray2[135] = 17;
        sArray2[136] = 17;
        sArray2[137] = 18;
        sArray2[138] = 19;
        sArray2[139] = 20;
        sArray2[140] = 21;
        sArray2[141] = 22;
        sArray2[142] = 17;
        sArray2[143] = 3;
        sArray2[144] = 4;
        sArray2[145] = 22;
        sArray2[146] = 17;
        sArray2[147] = 5;
        sArray2[148] = 16;
        sArray2[149] = 22;
        sArray2[150] = 17;
        sArray2[151] = 6;
        sArray2[152] = 16;
        sArray2[153] = 22;
        sArray2[154] = 17;
        sArray2[155] = 16;
        sArray2[156] = 9;
        sArray2[157] = 10;
        sArray2[158] = 0;
        byte[] byArray = new byte[67];
        byte[] byArray2 = f_try = byArray;
        byArray2[0] = 18;
        byArray2[1] = 18;
        byArray2[2] = 18;
        byArray2[3] = 18;
        byArray2[4] = 18;
        byArray2[5] = 18;
        byArray2[6] = 18;
        byArray2[7] = 18;
        byArray2[8] = 18;
        byArray2[9] = 18;
        byArray2[10] = 18;
        byArray2[11] = -1;
        byArray2[12] = 2;
        byArray2[13] = -1;
        byArray2[14] = 4;
        byArray2[15] = 3;
        byArray2[16] = 8;
        byArray2[17] = 3;
        byArray2[18] = 4;
        byArray2[19] = 18;
        byArray2[20] = 18;
        byArray2[21] = 2;
        byArray2[22] = 18;
        byArray2[23] = 18;
        byArray2[24] = 5;
        byArray2[25] = 2;
        byArray2[26] = 3;
        byArray2[27] = 4;
        byArray2[28] = -1;
        byArray2[29] = 7;
        byArray2[30] = 9;
        byArray2[31] = 6;
        byArray2[32] = 6;
        byArray2[33] = 4;
        byArray2[34] = 2;
        byArray2[35] = 2;
        byArray2[36] = 4;
        byArray2[37] = 18;
        byArray2[38] = 18;
        byArray2[39] = 2;
        byArray2[40] = 18;
        byArray2[41] = 18;
        byArray2[42] = -1;
        byArray2[43] = -1;
        byArray2[44] = 18;
        byArray2[45] = 18;
        byArray2[46] = -1;
        byArray2[47] = 18;
        byArray2[48] = 18;
        byArray2[49] = 18;
        byArray2[50] = 18;
        byArray2[51] = 18;
        byArray2[52] = 18;
        byArray2[53] = 23;
        byArray2[54] = 11;
        byArray2[55] = 12;
        byArray2[56] = 13;
        byArray2[57] = 14;
        byArray2[58] = 15;
        byArray2[59] = 16;
        byArray2[60] = 17;
        byArray2[61] = 18;
        byArray2[62] = 19;
        byArray2[63] = 20;
        byArray2[64] = 21;
        byArray2[65] = 22;
        byArray2[66] = 18;
        double[] dArray = new double[7];
        double[] dArray2 = f_transient = dArray;
        dArray2[0] = 0.035f;
        dArray2[1] = 1.0E-5;
        dArray2[2] = 1.0E-5;
        dArray2[3] = 0.035f;
        dArray2[4] = 0.035f;
        dArray2[5] = 1.0E-5;
        dArray2[6] = 1.0E-5;
        int[] nArray = new int[6];
        int[] nArray2 = f_protected = nArray;
        nArray2[0] = 32768;
        nArray2[1] = 65537;
        nArray2[2] = 32768;
        nArray2[3] = 32768;
        nArray2[4] = 65537;
        nArray2[5] = 32768;
        long[] lArray = new long[2];
        long[] lArray2 = f_static = lArray;
        lArray2[0] = 0L;
        lArray2[1] = 0L;
        float[] fArray = new float[98];
        float[] fArray2 = f_long = fArray;
        fArray2[0] = 0.0f;
        fArray2[1] = 0.0f;
        fArray2[2] = 0.0f;
        fArray2[3] = 0.0f;
        fArray2[4] = 0.0f;
        fArray2[5] = 0.263728f;
        fArray2[6] = 0.327362f;
        fArray2[7] = 0.0f;
        fArray2[8] = 0.0f;
        fArray2[9] = 0.127362f;
        fArray2[10] = 0.172638f;
        fArray2[11] = 0.0f;
        fArray2[12] = 0.0f;
        fArray2[13] = 0.0f;
        fArray2[14] = -90.0f;
        fArray2[15] = 90.0f;
        fArray2[16] = 0.0f;
        fArray2[17] = 0.004f;
        fArray2[18] = 0.183728f;
        fArray2[19] = 1.0f;
        fArray2[20] = 1.0f;
        fArray2[21] = 0.58f;
        fArray2[22] = 0.0f;
        fArray2[23] = 0.42f;
        fArray2[24] = 0.0f;
        fArray2[25] = 0.28f;
        fArray2[26] = 0.22f;
        fArray2[27] = 0.36f;
        fArray2[28] = 0.36f;
        fArray2[29] = 0.14f;
        fArray2[30] = 0.12f;
        fArray2[31] = 0.18f;
        fArray2[32] = 0.18f;
        fArray2[33] = -0.083728f;
        fArray2[34] = 0.027362f;
        fArray2[35] = 0.117263f;
        fArray2[36] = 0.043728f;
        fArray2[37] = -0.063728f;
        fArray2[38] = 0.018273f;
        fArray2[39] = 0.092736f;
        fArray2[40] = 0.027362f;
        fArray2[41] = 28.372639f;
        fArray2[42] = 42.736282f;
        fArray2[43] = 88.82736f;
        fArray2[44] = 136.37263f;
        fArray2[45] = 1.0E-4f;
        fArray2[46] = 4.372638f;
        fArray2[47] = 2.172638f;
        fArray2[48] = 2.827362f;
        fArray2[49] = 1.372638f;
        fArray2[50] = 1.427362f;
        fArray2[51] = 1.0f;
        fArray2[52] = 1.0E-4f;
        fArray2[53] = 0.0f;
        fArray2[54] = 0.0f;
        fArray2[55] = 0.0f;
        fArray2[56] = 0.75f;
        fArray2[57] = 0.24f;
        fArray2[58] = 4.8f;
        fArray2[59] = 3.2f;
        fArray2[60] = 0.0f;
        fArray2[61] = 0.38f;
        fArray2[62] = 0.12f;
        fArray2[63] = 2.8f;
        fArray2[64] = 1.75f;
        fArray2[65] = 0.55f;
        fArray2[66] = 1.15f;
        fArray2[67] = 0.42f;
        fArray2[68] = 0.35f;
        fArray2[69] = 0.8f;
        fArray2[70] = 0.0f;
        fArray2[71] = 0.0f;
        fArray2[72] = 0.82f;
        fArray2[73] = 0.64f;
        fArray2[74] = 0.46f;
        fArray2[75] = 0.28f;
        fArray2[76] = -0.22f;
        fArray2[77] = 0.0f;
        fArray2[78] = -90.0f;
        fArray2[79] = 90.0f;
        fArray2[80] = 1.0E-4f;
        fArray2[81] = 0.0f;
        fArray2[82] = 0.68f;
        fArray2[83] = 0.68f;
        fArray2[84] = 1.0E-4f;
        fArray2[85] = 0.0f;
        fArray2[86] = 1.0E-4f;
        fArray2[87] = 0.0f;
        fArray2[88] = 1.0f;
        fArray2[89] = -1.0f;
        fArray2[90] = 1.0E-4f;
        fArray2[91] = 0.0f;
        fArray2[92] = 1.0f;
        fArray2[93] = -1.0f;
        fArray2[94] = 0.0f;
        fArray2[95] = 0.0f;
        fArray2[96] = 0.0f;
        fArray2[97] = 0.0f;
        boolean[] blArray = new boolean[109];
        boolean[] blArray2 = f_double = blArray;
        blArray2[0] = false;
        blArray2[1] = false;
        blArray2[2] = false;
        blArray2[3] = false;
        blArray2[4] = false;
        blArray2[5] = false;
        blArray2[6] = false;
        blArray2[7] = false;
        blArray2[8] = false;
        blArray2[9] = false;
        blArray2[10] = false;
        blArray2[11] = false;
        blArray2[12] = false;
        blArray2[13] = false;
        blArray2[14] = false;
        blArray2[15] = false;
        blArray2[16] = false;
        blArray2[17] = false;
        blArray2[18] = true;
        blArray2[19] = false;
        blArray2[20] = true;
        blArray2[21] = true;
        blArray2[22] = false;
        blArray2[23] = false;
        blArray2[24] = true;
        blArray2[25] = false;
        blArray2[26] = true;
        blArray2[27] = false;
        blArray2[28] = true;
        blArray2[29] = false;
        blArray2[30] = true;
        blArray2[31] = true;
        blArray2[32] = false;
        blArray2[33] = false;
        blArray2[34] = true;
        blArray2[35] = false;
        blArray2[36] = true;
        blArray2[37] = true;
        blArray2[38] = true;
        blArray2[39] = true;
        blArray2[40] = false;
        blArray2[41] = true;
        blArray2[42] = true;
        blArray2[43] = true;
        blArray2[44] = false;
        blArray2[45] = false;
        blArray2[46] = false;
        blArray2[47] = false;
        blArray2[48] = false;
        blArray2[49] = true;
        blArray2[50] = true;
        blArray2[51] = true;
        blArray2[52] = false;
        blArray2[53] = false;
        blArray2[54] = false;
        blArray2[55] = false;
        blArray2[56] = true;
        blArray2[57] = true;
        blArray2[58] = true;
        blArray2[59] = true;
        blArray2[60] = false;
        blArray2[61] = false;
        blArray2[62] = false;
        blArray2[63] = true;
        blArray2[64] = false;
        blArray2[65] = true;
        blArray2[66] = true;
        blArray2[67] = false;
        blArray2[68] = true;
        blArray2[69] = true;
        blArray2[70] = false;
        blArray2[71] = true;
        blArray2[72] = false;
        blArray2[73] = false;
        blArray2[74] = false;
        blArray2[75] = false;
        blArray2[76] = true;
        blArray2[77] = true;
        blArray2[78] = true;
        blArray2[79] = true;
        blArray2[80] = false;
        blArray2[81] = true;
        blArray2[82] = true;
        blArray2[83] = false;
        blArray2[84] = false;
        blArray2[85] = false;
        blArray2[86] = false;
        blArray2[87] = true;
        blArray2[88] = true;
        blArray2[89] = true;
        blArray2[90] = false;
        blArray2[91] = true;
        blArray2[92] = false;
        blArray2[93] = false;
        blArray2[94] = false;
        blArray2[95] = true;
        blArray2[96] = false;
        blArray2[97] = true;
        blArray2[98] = false;
        blArray2[99] = true;
        blArray2[100] = false;
        blArray2[101] = false;
        blArray2[102] = false;
        blArray2[103] = false;
        blArray2[104] = false;
        blArray2[105] = false;
        blArray2[106] = false;
        blArray2[107] = true;
        blArray2[108] = false;
        boolean[] blArray3 = f_double;
        Object[] objectArray = new Object[1];
        Object[] objectArray2 = f_super = objectArray;
        boolean[] blArray4 = f_double;
        byte[] byArray3 = f_try;
        Integer n = 18;
        objectArray2[0] = n;
    }
}
