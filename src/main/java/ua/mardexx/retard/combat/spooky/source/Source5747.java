package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;

import java.util.Arrays;

public class Source5747 {
   public Object[] f_super;
   private static short[] f_static;
   private static int[] f_try;
   private static double[] f_long;
   private static boolean[] f_transient;
   private static float[] f_double;
   private static byte[] f_protected;
   public static Object[] f_while;

   private float m_long() {
      if ((Integer)((Integer)this.f_super[7]) < 12) {
         return 0.0F;
      }

      int var1 = 0;
      int var2 = 0;
      int var3 = 0;
      int var4 = 0;
      int var5 = 0;
      int var6 = 0;

      for (int var7 = 0; var7 < ((Integer)this.f_super[7]); var7++) {
         byte var9 = 1;
         byte var10 = 1;
         byte var11 = 1;
         int var12 = ((int[])((int[])this.f_super[5]))[var7] != Integer.MIN_VALUE ? 1 : 0;
         int var13 = 0;

         for (int var8 = 0; var8 < var7; var8++) {
            if (((int[])((int[])this.f_super[1]))[var7] == ((int[])((int[])this.f_super[1]))[var8] && ((int[])((int[])this.f_super[2]))[var7] == ((int[])((int[])this.f_super[2]))[var8]) {
               var9 = 0;
            }

            if (Math.abs(((int[])((int[])this.f_super[1]))[var7]) == Math.abs(((int[])((int[])this.f_super[1]))[var8])
               && Math.abs(((int[])((int[])this.f_super[2]))[var7]) == Math.abs(((int[])((int[])this.f_super[2]))[var8])) {
               var10 = 0;
            }

            if (((int[])((int[])this.f_super[3]))[var7] == ((int[])((int[])this.f_super[3]))[var8] && ((int[])((int[])this.f_super[4]))[var7] == ((int[])((int[])this.f_super[4]))[var8]) {
               var11 = 0;
            }

            if (((int[])((int[])this.f_super[5]))[var7] == ((int[])((int[])this.f_super[5]))[var8]) {
               var12 = 0;
            }
         }

         for (int var15 = 0; var15 < ((Integer)this.f_super[7]); var15++) {
            if (((int[])((int[])this.f_super[1]))[var7] == ((int[])((int[])this.f_super[1]))[var15] && ((int[])((int[])this.f_super[2]))[var7] == ((int[])((int[])this.f_super[2]))[var15]) {
               var13++;
            }
         }

         if (((int[])((int[])this.f_super[3]))[var7] == 0
            && ((int[])((int[])this.f_super[4]))[var7] == 0
            && (((int[])((int[])this.f_super[1]))[var7] != 0 || ((int[])((int[])this.f_super[2]))[var7] != 0)) {
            var6++;
         }

         if (var9 != 0) {
            var1++;
         }

         if (var10 != 0) {
            var2++;
         }

         if (var11 != 0) {
            var3++;
         }

         if (var12 != 0) {
            var4++;
         }

         var5 = Math.max(var5, var13);
      }

      float var14 = 0.0F;
      if (var1 < Math.max(5, (Integer)((Integer)this.f_super[7]) / 4)) {
         var14 += 0.25F;
      }

      if (var2 < Math.max(4, (Integer)((Integer)this.f_super[7]) / 5)) {
         var14 += 0.18F;
      }

      if (var3 < Math.max(4, (Integer)((Integer)this.f_super[7]) / 5)) {
         var14 += 0.25F;
      }

      if (var4 < 3 && (Integer)((Integer)this.f_super[7]) >= 16) {
         var14 += 0.22F;
      }

      if ((float)var5 / ((Integer)((Integer)this.f_super[7])).intValue() > 0.24F) {
         var14 += 0.28F;
      }

      if ((float)var6 / ((Integer)((Integer)this.f_super[7])).intValue() > 0.34F) {
         var14 += 0.24F;
      }

      return var14;
   }

   private int m_try(int var1, int var2) {
      return var1 == 0 && var2 == 0 ? Integer.MIN_VALUE : (int)Math.round(Math.toDegrees(Math.atan2(Math.abs(var2), Math.abs(var1))) * 8.0);
   }

   private cg m_super(cg var1, float var2, float var3, double var4, float var6, int var7, int var8, boolean var9, float var10) {
      float var11 = this.m_super(var7 * var6, var2, var6, true, var10);
      float var12 = var9 ? 0.0F : this.m_super(var8 * var6, var3, var6, false, var10);
      return new cg(var1.m_protected() + this.m_super(var11, var4), OOCJ.m_super(var1.m_super() + this.m_super(var12, var4), -90.0F, 90.0F));
   }

   private boolean m_super(cg var1, cg var2, float var3) {
      int var4 = this.m_super(Source576f.m_super(var1.m_protected(), var2.m_protected()), var3);
      int var5 = this.m_super(var2.m_super() - var1.m_super(), var3);
      if (var4 == 0 && var5 == 0) {
         return false;
      }

      int var6 = ((Boolean)this.f_super[14]) ? var4 - (Integer)((Integer)this.f_super[8]) : 0;
      int var7 = ((Boolean)this.f_super[14]) ? var5 - (Integer)((Integer)this.f_super[9]) : 0;
      int var8 = this.m_try(var4, var5);
      return (!(Boolean)((Boolean)this.f_super[14]) || var4 != (Integer)((Integer)this.f_super[8]) || var5 != (Integer)((Integer)this.f_super[9]))
         && (!(Boolean)((Boolean)this.f_super[14]) || Math.abs(var4) != Math.abs((Integer)((Integer)this.f_super[8])) || Math.abs(var5) != Math.abs((Integer)((Integer)this.f_super[9])))
         && (!(Boolean)((Boolean)this.f_super[14]) || var6 != (Integer)((Integer)this.f_super[10]) || var7 != (Integer)((Integer)this.f_super[11]))
         && this.m_super(var4, var5, false) == 0
         && this.m_super(var4, var5, true) <= 1
         && this.m_static(var6, var7) == 0
         && this.m_super(var8) <= 1;
   }

   private int m_super(int var1, int var2, boolean var3) {
      int var4 = 0;

      for (int var5 = 0; var5 < ((Integer)this.f_super[7]); var5++) {
         int var6 = var3
            ? (Math.abs(((int[])((int[])this.f_super[1]))[var5]) == Math.abs(var1) && Math.abs(((int[])((int[])this.f_super[2]))[var5]) == Math.abs(var2) ? 1 : 0)
            : (((int[])((int[])this.f_super[1]))[var5] == var1 && ((int[])((int[])this.f_super[2]))[var5] == var2 ? 1 : 0);
         if (var6 != 0) {
            var4++;
         }
      }

      return var4;
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ 1820609742738946605L;
   }

   private int m_super(float var1, float var2) {
      return Math.abs(var1) <= 1.0E-4F ? 0 : Math.round(var1 / var2);
   }

   public void m_super() {
      Arrays.fill((int[])((int[])this.f_super[1]), 0);
      Arrays.fill((int[])((int[])this.f_super[2]), 0);
      Arrays.fill((int[])((int[])this.f_super[3]), 0);
      Arrays.fill((int[])((int[])this.f_super[4]), 0);
      Arrays.fill((int[])((int[])this.f_super[5]), Integer.MIN_VALUE);
      Integer var5 = 0;
      this.f_super[6] = var5;
      Integer var6 = 0;
      this.f_super[7] = var6;
      Integer var7 = 0;
      this.f_super[8] = var7;
      Integer var8 = 0;
      this.f_super[9] = var8;
      Integer var9 = 0;
      this.f_super[10] = var9;
      Integer var10 = 0;
      this.f_super[11] = var10;
      Integer var11 = 0;
      this.f_super[12] = var11;
      Integer var12 = 0;
      this.f_super[13] = var12;
      Boolean var13 = false;
      this.f_super[14] = var13;
      ((Source576a)((Source576a)this.f_super[0])).m_super();
   }

   private static float m_super(cg var0, cg var1) {
      return Source576f.m_super(var1.m_protected(), var0.m_protected());
   }

   private cg m_super(
      Source7061 var1,
      ORn var2,
      cg var3,
      cg var4,
      cg var5,
      double var6,
      float var8,
      boolean var9,
      boolean var10,
      boolean var11,
      boolean var12,
      boolean var13,
      int var14,
      int var15,
      float var16
   ) {
      float var17 = Source576f.m_super(var3.m_protected(), var4.m_protected());
      float var18 = var9 ? 0.0F : var4.m_super() - var3.m_super();
      int var19 = this.m_super(var14, var17);
      int var20 = var9 ? 0 : this.m_super(var15, var18);
      int var21 = Math.min(9, Math.max(2, Math.round(2.0F + var16 * 5.5F + (var12 ? 2.0F : 0.0F))));
      int var22 = var9 ? 0 : Math.min(5, Math.max(1, Math.round(1.0F + var16 * 3.0F + (var13 ? 1.0F : 0.0F))));

      for (int var23 = 0; var23 < 28; var23++) {
         int var26 = this.m_super(var23, var21, var19);
         int var25 = var9 ? 0 : this.m_super(var23 + 7, var22, var20);
         cg var24;
         if ((var26 != 0 || var25 != 0)
            && this.m_super(
               var1, var2, var24 = this.m_super(var3, var17, var18, var6, var8, var14 + var26, var9 ? 0 : var15 + var25, var9, var16), var10, var11
            )
            && this.m_super(var3, var24, var8)) {
            return var24;
         }
      }

      float var28 = ((Source576a)((Source576a)this.f_super[0])).m_super(true, var8 * OOCJ.m_super(var16 * 2.2F, 0.4F, 2.8F));
      float var29 = var9 ? 0.0F : ((Source576a)((Source576a)this.f_super[0])).m_super(false, var8 * OOCJ.m_super(var16, 0.18F, 1.2F));
      cg var30 = new cg(
         var3.m_protected() + this.m_super(m_super(var5, var3) + var28, var6),
         OOCJ.m_super(var3.m_super() + this.m_super((var9 ? 0.0F : var5.m_super() - var3.m_super()) + var29, var6), -90.0F, 90.0F)
      );
      return this.m_super(var1, var2, var30, var10, var11) && this.m_super(var3, var30, var8) ? var30 : null;
   }

   private int m_super(int var1, int var2, int var3) {
      if (var2 <= 0) {
         return 0;
      }

      int var5 = var1 < 6 ? var1 % 3 + 1 : ((Source576a)((Source576a)this.f_super[0])).m_super(1, var2);
      int var4 = var1 % 2 == 0 ? var3 : -var3;
      if (var1 >= 10 && ((Source576a)((Source576a)this.f_super[0])).m_super(0.38F)) {
         var4 *= -1;
      }

      return var5 * var4;
   }

   private float m_super(float var1, float var2, float var3, boolean var4, float var5) {
      if (Math.abs(var2) <= 1.0E-4F) {
         float var9 = var3 * (var4 ? 2.6F : 1.2F) * (0.55F + var5);
         return OOCJ.m_super(var1, -var9, var9);
      }

      float var6 = Math.signum(var2);
      if (Math.signum(var1) != var6 && Math.abs(var2) > var3 * 1.15F) {
         var1 = var6 * Math.abs(var1);
      }

      float var7 = var3 * ((Source576a)((Source576a)this.f_super[0])).m_while(var4 ? 0.35F : 0.22F, var4 ? 2.9F : 1.25F);
      float var8 = Math.max(var3, Math.abs(var2) + var7 * (Math.abs(var2) <= var3 * 3.0F ? 1.0F : -0.45F));
      return OOCJ.m_super(var1, -var8, var8);
   }

   private float m_super(float var1, double var2) {
      if (!(Math.abs(var1) <= 1.0E-4F) && !(var2 <= 1.0E-5)) {
         float var4 = Math.signum(var1);
         float var5 = Math.abs(var1) / (float)var2;
         int var6 = Math.max(1, (int)Math.floor(var5));
         int var7 = Math.max(var6, (int)Math.ceil(var5));
         int var8 = ((Source576a)((Source576a)this.f_super[0])).m_super(var5 - var6) ? var7 : var6;
         return var4 * var8 * (float)var2;
      } else {
         return var1;
      }
   }

   public cg m_super(Source7061 var1, ORn var2, cg var3, cg var4, cg var5, double var6, boolean var8, boolean var9, boolean var10, boolean var11, boolean var12) {
      if (var3 != null && var4 != null && var5 != null) {
         float var14 = (float)Math.max(var6, 0.035F);
         float var15 = Source576f.m_super(var3.m_protected(), var5.m_protected());
         float var16 = var8 ? 0.0F : var5.m_super() - var3.m_super();
         int var17 = this.m_super(var15, var14);
         int var18 = this.m_super(var16, var14);
         if (var17 == 0 && var18 == 0) {
            this.m_super(var17, var18);
            return var8 && var5.m_super() != var3.m_super() ? new cg(var5.m_protected(), var3.m_super()) : var5;
         }

         float var19 = this.m_while(var17, var18);
         float var20 = !var11 && !var12 ? 0.48F : 0.34F;
         cg var21 = var5;
         cg var13;
         if ((var19 >= var20 || ((Source576a)((Source576a)this.f_super[0])).m_super(var19 * (var11 ? 0.32F : 0.18F)))
            && (var13 = this.m_super(var1, var2, var3, var4, var5, var6, var14, var8, var9, var10, var11, var12, var17, var18, var19)) != null) {
            var21 = var13;
         }

         if (var8 && var21.m_super() != var3.m_super()) {
            var21 = new cg(var21.m_protected(), var3.m_super());
         }

         this.m_super(this.m_super(Source576f.m_super(var3.m_protected(), var21.m_protected()), var14), this.m_super(var21.m_super() - var3.m_super(), var14));
         return var21;
      } else {
         return var5;
      }
   }

   private int m_super(int var1, float var2) {
      if (var1 != 0) {
         return var1 > 0 ? 1 : -1;
      } else if (Math.abs(var2) > 1.0E-4F) {
         return var2 > 0.0F ? 1 : -1;
      } else {
         return ((Source576a)((Source576a)this.f_super[0])).m_while();
      }
   }

   private void m_super(int var1, int var2) {
      int var3 = ((Boolean)this.f_super[14]) ? var1 - (Integer)((Integer)this.f_super[8]) : 0;
      int var4 = ((Boolean)this.f_super[14]) ? var2 - (Integer)((Integer)this.f_super[9]) : 0;
      int var5 = ((Boolean)this.f_super[14]) ? var3 - (Integer)((Integer)this.f_super[10]) : 0;
      int var6 = ((Boolean)this.f_super[14]) ? var4 - (Integer)((Integer)this.f_super[11]) : 0;
      ((int[])((int[])this.f_super[1]))[((Integer)this.f_super[6])] = var1;
      ((int[])((int[])this.f_super[2]))[((Integer)this.f_super[6])] = var2;
      ((int[])((int[])this.f_super[3]))[((Integer)this.f_super[6])] = var3;
      ((int[])((int[])this.f_super[4]))[((Integer)this.f_super[6])] = var4;
      ((int[])((int[])this.f_super[5]))[((Integer)this.f_super[6])] = this.m_try(var1, var2);
      Integer var11 = ((Integer)((Integer)this.f_super[6]) + 1) % 34;
      this.f_super[6] = var11;
      Integer var12 = Math.min(34, (Integer)((Integer)this.f_super[7]) + 1);
      this.f_super[7] = var12;
      Integer var13 = var1;
      this.f_super[8] = var13;
      Integer var14 = var2;
      this.f_super[9] = var14;
      Integer var15 = var3;
      this.f_super[10] = var15;
      Integer var16 = var4;
      this.f_super[11] = var16;
      Integer var17 = var5;
      this.f_super[12] = var17;
      Integer var18 = var6;
      this.f_super[13] = var18;
      Boolean var19 = true;
      this.f_super[14] = var19;
   }

   private boolean m_super(Source7061 var1, ORn var2, cg var3, boolean var4, boolean var5) {
      return var3 != null && (!var4 || var5 || var1.m_super(var2, var3));
   }

   private int m_super(int var1) {
      if (var1 == Integer.MIN_VALUE) {
         return 0;
      }

      int var2 = 0;

      for (int var3 = 0; var3 < ((Integer)this.f_super[7]); var3++) {
         if (((int[])((int[])this.f_super[5]))[var3] == var1) {
            var2++;
         }
      }

      return var2;
   }

   private static int m_while(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ 1174838832;
   }

   private float m_while(int var1, int var2) {
      if (!(Boolean)((Boolean)this.f_super[14])) {
         return 0.0F;
      }

      int var3 = var1 - (Integer)((Integer)this.f_super[8]);
      int var4 = var2 - (Integer)((Integer)this.f_super[9]);
      int var5 = var3 - (Integer)((Integer)this.f_super[10]);
      int var6 = var4 - (Integer)((Integer)this.f_super[11]);
      float var7 = 0.0F;
      if (var1 == (Integer)((Integer)this.f_super[8]) && var2 == (Integer)((Integer)this.f_super[9])) {
         var7 += 0.55F;
      }

      if (Math.abs(var1) == Math.abs((Integer)((Integer)this.f_super[8])) && Math.abs(var2) == Math.abs((Integer)((Integer)this.f_super[9]))) {
         var7 += 0.26F;
      }

      if (var3 == (Integer)((Integer)this.f_super[10]) && var4 == (Integer)((Integer)this.f_super[11])) {
         var7 += var3 == 0 && var4 == 0 ? 0.45F : 0.36F;
      }

      if (var5 == (Integer)((Integer)this.f_super[12]) && var6 == (Integer)((Integer)this.f_super[13])) {
         var7 += 0.22F;
      }

      var7 += Math.min(0.38F, this.m_super(var1, var2, false) * 0.11F);
      var7 += Math.min(0.28F, this.m_super(var1, var2, true) * 0.07F);
      var7 += Math.min(0.34F, this.m_static(var3, var4) * 0.12F);
      return Math.min(1.6F, var7 + this.m_long());
   }

   public Source5747() {
      this.m_const();
      Source576a var5 = new Source576a();
      this.f_super[0] = var5;
      int[] var6 = new int[34];
      this.f_super[1] = var6;
      int[] var7 = new int[34];
      this.f_super[2] = var7;
      int[] var8 = new int[34];
      this.f_super[3] = var8;
      int[] var9 = new int[34];
      this.f_super[4] = var9;
      int[] var10 = new int[34];
      this.f_super[5] = var10;
   }

   static {
      ntfClinit();
   }

   private int m_static(int var1, int var2) {
      int var3 = 0;

      for (int var4 = 0; var4 < ((Integer)this.f_super[7]); var4++) {
         if (((int[])((int[])this.f_super[3]))[var4] == var1 && ((int[])((int[])this.f_super[4]))[var4] == var2) {
            var3++;
         }
      }

      return var3;
   }

   private void m_const() {
      if (this.f_super == null) {
         byte[] var1 = f_protected;
         Object[] var2 = new Object[15];
         this.f_super = var2;
         Object[] var3 = this.f_super;
         byte[] var4 = f_protected;
         boolean[] var5 = f_transient;
         Integer var6 = 0;
         var3[6] = var6;
         byte[] var7 = f_protected;
         boolean[] var8 = f_transient;
         Integer var9 = 0;
         var3[7] = var9;
         byte[] var10 = f_protected;
         boolean[] var11 = f_transient;
         Integer var12 = 0;
         var3[8] = var12;
         byte[] var13 = f_protected;
         boolean[] var14 = f_transient;
         Integer var15 = 0;
         var3[9] = var15;
         byte[] var16 = f_protected;
         boolean[] var17 = f_transient;
         Integer var18 = 0;
         var3[10] = var18;
         byte[] var19 = f_protected;
         boolean[] var20 = f_transient;
         Integer var21 = 0;
         var3[11] = var21;
         byte[] var22 = f_protected;
         boolean[] var23 = f_transient;
         Integer var24 = 0;
         var3[12] = var24;
         byte[] var25 = f_protected;
         boolean[] var26 = f_transient;
         Integer var27 = 0;
         var3[13] = var27;
         byte[] var28 = f_protected;
         boolean[] var29 = f_transient;
         Boolean var30 = false;
         var3[14] = var30;
      }
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[126];
        short[] sArray2 = f_static = sArray;
        sArray2[0] = 0;
        sArray2[1] = 1;
        sArray2[2] = 2;
        sArray2[3] = 3;
        sArray2[4] = 4;
        sArray2[5] = 5;
        sArray2[6] = 1;
        sArray2[7] = 2;
        sArray2[8] = 3;
        sArray2[9] = 4;
        sArray2[10] = 5;
        sArray2[11] = 6;
        sArray2[12] = 7;
        sArray2[13] = 8;
        sArray2[14] = 9;
        sArray2[15] = 10;
        sArray2[16] = 11;
        sArray2[17] = 12;
        sArray2[18] = 13;
        sArray2[19] = 14;
        sArray2[20] = 0;
        sArray2[21] = 0;
        sArray2[22] = 0;
        sArray2[23] = 0;
        sArray2[24] = 0;
        sArray2[25] = 14;
        sArray2[26] = 8;
        sArray2[27] = 14;
        sArray2[28] = 9;
        sArray2[29] = 14;
        sArray2[30] = 8;
        sArray2[31] = 9;
        sArray2[32] = 14;
        sArray2[33] = 8;
        sArray2[34] = 9;
        sArray2[35] = 14;
        sArray2[36] = 10;
        sArray2[37] = 11;
        sArray2[38] = 14;
        sArray2[39] = 8;
        sArray2[40] = 9;
        sArray2[41] = 10;
        sArray2[42] = 11;
        sArray2[43] = 8;
        sArray2[44] = 9;
        sArray2[45] = 8;
        sArray2[46] = 9;
        sArray2[47] = 10;
        sArray2[48] = 11;
        sArray2[49] = 12;
        sArray2[50] = 13;
        sArray2[51] = 7;
        sArray2[52] = 7;
        sArray2[53] = 5;
        sArray2[54] = 1;
        sArray2[55] = 1;
        sArray2[56] = 2;
        sArray2[57] = 2;
        sArray2[58] = 1;
        sArray2[59] = 1;
        sArray2[60] = 2;
        sArray2[61] = 2;
        sArray2[62] = 3;
        sArray2[63] = 3;
        sArray2[64] = 4;
        sArray2[65] = 4;
        sArray2[66] = 5;
        sArray2[67] = 5;
        sArray2[68] = 7;
        sArray2[69] = 1;
        sArray2[70] = 1;
        sArray2[71] = 2;
        sArray2[72] = 2;
        sArray2[73] = 3;
        sArray2[74] = 4;
        sArray2[75] = 1;
        sArray2[76] = 2;
        sArray2[77] = 7;
        sArray2[78] = 7;
        sArray2[79] = 7;
        sArray2[80] = 7;
        sArray2[81] = 7;
        sArray2[82] = 7;
        sArray2[83] = 14;
        sArray2[84] = 8;
        sArray2[85] = 14;
        sArray2[86] = 9;
        sArray2[87] = 14;
        sArray2[88] = 10;
        sArray2[89] = 14;
        sArray2[90] = 11;
        sArray2[91] = 1;
        sArray2[92] = 6;
        sArray2[93] = 2;
        sArray2[94] = 6;
        sArray2[95] = 3;
        sArray2[96] = 6;
        sArray2[97] = 4;
        sArray2[98] = 6;
        sArray2[99] = 5;
        sArray2[100] = 6;
        sArray2[101] = 6;
        sArray2[102] = 6;
        sArray2[103] = 7;
        sArray2[104] = 7;
        sArray2[105] = 8;
        sArray2[106] = 9;
        sArray2[107] = 10;
        sArray2[108] = 11;
        sArray2[109] = 12;
        sArray2[110] = 13;
        sArray2[111] = 14;
        sArray2[112] = 7;
        sArray2[113] = 1;
        sArray2[114] = 2;
        sArray2[115] = 1;
        sArray2[116] = 2;
        sArray2[117] = 7;
        sArray2[118] = 3;
        sArray2[119] = 4;
        sArray2[120] = 7;
        sArray2[121] = 5;
        sArray2[122] = 0;
        sArray2[123] = 0;
        sArray2[124] = 0;
        sArray2[125] = 0;
        byte[] byArray = new byte[39];
        byte[] byArray2 = f_protected = byArray;
        byArray2[0] = 34;
        byArray2[1] = 34;
        byArray2[2] = 34;
        byArray2[3] = 34;
        byArray2[4] = 34;
        byArray2[5] = 9;
        byArray2[6] = 2;
        byArray2[7] = 5;
        byArray2[8] = 28;
        byArray2[9] = 7;
        byArray2[10] = 12;
        byArray2[11] = 5;
        byArray2[12] = 4;
        byArray2[13] = 4;
        byArray2[14] = 5;
        byArray2[15] = 4;
        byArray2[16] = 5;
        byArray2[17] = 3;
        byArray2[18] = 16;
        byArray2[19] = 34;
        byArray2[20] = 34;
        byArray2[21] = 6;
        byArray2[22] = 3;
        byArray2[23] = 2;
        byArray2[24] = 10;
        byArray2[25] = -1;
        byArray2[26] = -1;
        byArray2[27] = -1;
        byArray2[28] = 15;
        byArray2[29] = 6;
        byArray2[30] = 7;
        byArray2[31] = 8;
        byArray2[32] = 9;
        byArray2[33] = 10;
        byArray2[34] = 11;
        byArray2[35] = 12;
        byArray2[36] = 13;
        byArray2[37] = 14;
        byArray2[38] = 34;
        int[] nArray = new int[4];
        int[] nArray2 = f_try = nArray;
        nArray2[0] = Integer.MIN_VALUE;
        nArray2[1] = Integer.MIN_VALUE;
        nArray2[2] = Integer.MIN_VALUE;
        nArray2[3] = Integer.MIN_VALUE;
        double[] dArray = new double[3];
        double[] dArray2 = f_long = dArray;
        dArray2[0] = 0.035f;
        dArray2[1] = 1.0E-5;
        dArray2[2] = 8.0;
        float[] fArray = new float[67];
        float[] fArray2 = f_double = fArray;
        fArray2[0] = 0.0f;
        fArray2[1] = 0.34f;
        fArray2[2] = 0.48f;
        fArray2[3] = 0.32f;
        fArray2[4] = 0.18f;
        fArray2[5] = 0.0f;
        fArray2[6] = 2.0f;
        fArray2[7] = 5.5f;
        fArray2[8] = 2.0f;
        fArray2[9] = 0.0f;
        fArray2[10] = 1.0f;
        fArray2[11] = 3.0f;
        fArray2[12] = 1.0f;
        fArray2[13] = 0.0f;
        fArray2[14] = 2.2f;
        fArray2[15] = 0.4f;
        fArray2[16] = 2.8f;
        fArray2[17] = 0.0f;
        fArray2[18] = 0.18f;
        fArray2[19] = 1.2f;
        fArray2[20] = 0.0f;
        fArray2[21] = -90.0f;
        fArray2[22] = 90.0f;
        fArray2[23] = 0.0f;
        fArray2[24] = -90.0f;
        fArray2[25] = 90.0f;
        fArray2[26] = 1.0E-4f;
        fArray2[27] = 2.6f;
        fArray2[28] = 1.2f;
        fArray2[29] = 0.55f;
        fArray2[30] = 1.15f;
        fArray2[31] = 0.35f;
        fArray2[32] = 0.22f;
        fArray2[33] = 2.9f;
        fArray2[34] = 1.25f;
        fArray2[35] = 3.0f;
        fArray2[36] = 1.0f;
        fArray2[37] = -0.45f;
        fArray2[38] = 0.0f;
        fArray2[39] = 0.0f;
        fArray2[40] = 0.55f;
        fArray2[41] = 0.26f;
        fArray2[42] = 0.45f;
        fArray2[43] = 0.36f;
        fArray2[44] = 0.22f;
        fArray2[45] = 0.38f;
        fArray2[46] = 0.11f;
        fArray2[47] = 0.28f;
        fArray2[48] = 0.07f;
        fArray2[49] = 0.34f;
        fArray2[50] = 0.12f;
        fArray2[51] = 1.6f;
        fArray2[52] = 0.0f;
        fArray2[53] = 0.0f;
        fArray2[54] = 0.25f;
        fArray2[55] = 0.18f;
        fArray2[56] = 0.25f;
        fArray2[57] = 0.22f;
        fArray2[58] = 0.24f;
        fArray2[59] = 0.28f;
        fArray2[60] = 0.34f;
        fArray2[61] = 0.24f;
        fArray2[62] = 0.38f;
        fArray2[63] = 1.0E-4f;
        fArray2[64] = 1.0E-4f;
        fArray2[65] = 1.0E-4f;
        fArray2[66] = 0.0f;
        boolean[] blArray = new boolean[91];
        boolean[] blArray2 = f_transient = blArray;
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
        blArray2[15] = true;
        blArray2[16] = false;
        blArray2[17] = false;
        blArray2[18] = false;
        blArray2[19] = true;
        blArray2[20] = false;
        blArray2[21] = true;
        blArray2[22] = false;
        blArray2[23] = true;
        blArray2[24] = false;
        blArray2[25] = false;
        blArray2[26] = false;
        blArray2[27] = false;
        blArray2[28] = false;
        blArray2[29] = true;
        blArray2[30] = true;
        blArray2[31] = true;
        blArray2[32] = true;
        blArray2[33] = false;
        blArray2[34] = false;
        blArray2[35] = true;
        blArray2[36] = false;
        blArray2[37] = false;
        blArray2[38] = false;
        blArray2[39] = false;
        blArray2[40] = false;
        blArray2[41] = false;
        blArray2[42] = false;
        blArray2[43] = true;
        blArray2[44] = true;
        blArray2[45] = true;
        blArray2[46] = true;
        blArray2[47] = false;
        blArray2[48] = false;
        blArray2[49] = false;
        blArray2[50] = false;
        blArray2[51] = false;
        blArray2[52] = false;
        blArray2[53] = false;
        blArray2[54] = false;
        blArray2[55] = false;
        blArray2[56] = false;
        blArray2[57] = false;
        blArray2[58] = false;
        blArray2[59] = true;
        blArray2[60] = true;
        blArray2[61] = true;
        blArray2[62] = false;
        blArray2[63] = false;
        blArray2[64] = true;
        blArray2[65] = false;
        blArray2[66] = true;
        blArray2[67] = false;
        blArray2[68] = false;
        blArray2[69] = false;
        blArray2[70] = false;
        blArray2[71] = false;
        blArray2[72] = false;
        blArray2[73] = false;
        blArray2[74] = true;
        blArray2[75] = true;
        blArray2[76] = true;
        blArray2[77] = false;
        blArray2[78] = true;
        blArray2[79] = true;
        blArray2[80] = false;
        blArray2[81] = false;
        blArray2[82] = false;
        blArray2[83] = false;
        blArray2[84] = false;
        blArray2[85] = false;
        blArray2[86] = false;
        blArray2[87] = false;
        blArray2[88] = false;
        blArray2[89] = true;
        blArray2[90] = false;
        boolean[] blArray3 = f_transient;
        Object[] objectArray = new Object[1];
        Object[] objectArray2 = f_while = objectArray;
        boolean[] blArray4 = f_transient;
        byte[] byArray3 = f_protected;
        Integer n = 34;
        objectArray2[0] = n;
    }
}
