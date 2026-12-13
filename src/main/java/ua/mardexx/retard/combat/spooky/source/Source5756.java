package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source5756 {
   public static Object[] f_super;
   public Object[] f_while;
   private static boolean[] f_static;
   private static double[] f_try;
   private static byte[] f_long;
   private static int[] f_transient;
   private static float[] f_double;
   private static short[] f_protected;

   private void m_protected() {
      if (this.f_while == null) {
         byte[] var1 = f_long;
         Object[] var2 = new Object[12];
         this.f_while = var2;
         Object[] var3 = this.f_while;
         byte[] var4 = f_long;
         boolean[] var5 = f_static;
         Integer var6 = 0;
         var3[3] = var6;
         byte[] var7 = f_long;
         boolean[] var8 = f_static;
         Integer var9 = 0;
         var3[4] = var9;
         byte[] var10 = f_long;
         boolean[] var11 = f_static;
         Integer var12 = 0;
         var3[5] = var12;
         byte[] var13 = f_long;
         boolean[] var14 = f_static;
         Integer var15 = 0;
         var3[6] = var15;
         byte[] var16 = f_long;
         boolean[] var17 = f_static;
         Integer var18 = 0;
         var3[7] = var18;
         byte[] var19 = f_long;
         boolean[] var20 = f_static;
         Integer var21 = 0;
         var3[8] = var21;
         byte[] var22 = f_long;
         boolean[] var23 = f_static;
         Integer var24 = 0;
         var3[9] = var24;
         byte[] var25 = f_long;
         boolean[] var26 = f_static;
         Integer var27 = 0;
         var3[10] = var27;
         byte[] var28 = f_long;
         boolean[] var29 = f_static;
         Boolean var30 = false;
         var3[11] = var30;
      }
   }

   private boolean m_super(Source7061 var1, ORn var2, cg var3, boolean var4, boolean var5) {
      return !var4 || var5 || var1.m_super(var2, var3);
   }

   private boolean m_super(cg var1, cg var2, float var3) {
      int var4 = this.m_while(Source576f.m_super(var1.m_protected(), var2.m_protected()), var3);
      int var5 = this.m_while(var2.m_super() - var1.m_super(), var3);
      int var6 = this.m_super(Source576f.m_super(var1.m_protected(), var2.m_protected()), var2.m_super() - var1.m_super());
      return (var4 != (Integer)((Integer)this.f_while[3]) || var5 != (Integer)((Integer)this.f_while[4]))
         && var6 != (Integer)((Integer)this.f_while[5])
         && !this.m_super(var4, var5)
         && !this.m_while(var6)
         && (var5 == 0 || Math.abs(var4) != Math.abs(var5));
   }

   private cg m_super(cg var1, cg var2, double var3, float var5, int var6, int var7, boolean var8) {
      float var9 = Source576f.m_super(var1.m_protected(), var2.m_protected());
      float var10 = var2.m_super() - var1.m_super();
      float var11 = this.m_super(var6 * var5, var9, var5);
      float var12 = var8 ? 0.0F : this.m_super(var7 * var5, var10, var5);
      return new cg(var1.m_protected() + this.m_super(var11, var3), OOCJ.m_super(var1.m_super() + this.m_super(var12, var3), -90.0F, 90.0F));
   }

   public void m_super() {
      Integer var5 = 0;
      this.f_while[3] = var5;
      Integer var6 = 0;
      this.f_while[4] = var6;
      Integer var7 = Integer.MIN_VALUE;
      this.f_while[5] = var7;
      Integer var8 = 0;
      this.f_while[6] = var8;
      Integer var9 = 0;
      this.f_while[7] = var9;
      Integer var10 = 0;
      this.f_while[8] = var10;
      Integer var11 = 0;
      this.f_while[9] = var11;
      Integer var12 = 0;
      this.f_while[10] = var12;
      Boolean var13 = false;
      this.f_while[11] = var13;
   }

   private float m_super(float var1, float var2, float var3) {
      if (Math.abs(var2) <= var3 * 1.15F) {
         return var1;
      }

      float var4 = Math.max(var3, Math.abs(var2) - var3 * 0.35F);
      return OOCJ.m_super(var1, -var4, var4);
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

   private cg m_super(
      Source7061 var1, ORn var2, cg var3, cg var4, cg var5, double var6, float var8, boolean var9, boolean var10, boolean var11, int var12, int var13
   ) {
      int var15 = this.m_super(var12, Source576f.m_super(var3.m_protected(), var4.m_protected()));
      int var16 = this.m_super(var13, var4.m_super() - var3.m_super());
      int[] var17 = new int[]{1, -1, 2, -2, 3, -3};
      int[] var18 = new int[]{1, -1, 2, -2};
      if (!var9) {
         for (int var22 : var17) {
            cg var14 = this.m_super(var3, var4, var6, var8, var12, var13 + var16 * var22, false);
            if (this.m_super(var1, var2, var14, var10, var11) && this.m_super(var3, var14, var8)) {
               return var14;
            }
         }
      }

      for (int var31 : var18) {
         cg var23 = this.m_super(var3, var4, var6, var8, var12 + var15 * var31, var9 ? 0 : var13, var9);
         if (this.m_super(var1, var2, var23, var10, var11) && this.m_super(var3, var23, var8)) {
            return var23;
         }
      }

      float var26 = Source576f.m_super(var3.m_protected(), var5.m_protected());
      float var28 = var9 ? 0.0F : var5.m_super() - var3.m_super();
      float var30 = var15 * var8 * Source5771.randomRange(0.35F, 0.85F);
      float var32 = var9 ? 0.0F : var16 * var8 * Source5771.randomRange(0.2F, 0.65F);
      cg var24 = new cg(var3.m_protected() + this.m_super(var26 + var30, var6), OOCJ.m_super(var3.m_super() + this.m_super(var28 + var32, var6), -90.0F, 90.0F));
      return this.m_super(var1, var2, var24, var10, var11) ? var24 : var5;
   }

   private int m_super(int var1, float var2) {
      if (var1 != 0) {
         return var1 > 0 ? 1 : -1;
      } else if (Math.abs(var2) > 1.0E-4F) {
         return var2 > 0.0F ? 1 : -1;
      } else {
         return Math.random() > 0.5 ? 1 : -1;
      }
   }

   private boolean m_super(int var1, int var2) {
      if (var1 == 0 && var2 == 0) {
         return false;
      }

      for (int var3 = 0; var3 < ((Integer)this.f_while[7]); var3++) {
         if (((int[])((int[])this.f_while[1]))[var3] == var1 && ((int[])((int[])this.f_while[2]))[var3] == var2) {
            return true;
         }
      }

      return false;
   }

   private int m_super(float var1, float var2) {
      if (Math.abs(var1) <= 1.0E-4F && Math.abs(var2) <= 1.0E-4F) {
         return Integer.MIN_VALUE;
      }

      double var3 = Math.toDegrees(Math.atan2(Math.abs(var2), Math.abs(var1))) % 90.0;
      return (int)Math.round(var3 * 10.0);
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ -831940948;
   }

   public cg m_super(Source7061 var1, ORn var2, cg var3, cg var4, cg var5, double var6, boolean var8, boolean var9, boolean var10) {
      float var12 = (float)Math.max(var6, 0.035F);
      float var13 = Source576f.m_super(var3.m_protected(), var5.m_protected());
      float var14 = var8 ? 0.0F : var5.m_super() - var3.m_super();
      int var15 = this.m_while(var13, var12);
      int var16 = this.m_while(var14, var12);
      int var17 = this.m_super(var13, var14);
      int var18 = this.m_static(var17);
      if (var15 == 0 && var16 == 0) {
         Integer var29 = 0;
         this.f_while[3] = var29;
         Integer var30 = 0;
         this.f_while[4] = var30;
         Integer var31 = var17;
         this.f_while[5] = var31;
         Boolean var32 = true;
         this.f_while[11] = var32;
         return var5;
      }

      int var19 = ((Boolean)this.f_while[11]) && var15 == ((Integer)this.f_while[3]) && var16 == ((Integer)this.f_while[4]) ? 1 : 0;
      int var20 = !((Boolean)this.f_while[11]) || var17 != ((Integer)this.f_while[5]) || var17 == Integer.MIN_VALUE || var15 == 0 && var16 == 0 ? 0 : 1;
      boolean var21 = this.m_super(var15, var16);
      boolean var22 = this.m_while(var17);
      int var11 = !var8 && var15 != 0 && Math.abs(var15) == Math.abs(var16) ? 1 : 0;
      int var10001;
      if (var19 != 0) {
         int var10003 = (Integer)((Integer)this.f_while[8]) + 1;
         var10001 = var10003;
         Integer var33 = var10003;
         this.f_while[8] = var33;
      } else {
         var10001 = 0;
      }

      Integer var34 = var10001;
      this.f_while[8] = var34;
      if (var20 != 0) {
         int var51 = (Integer)((Integer)this.f_while[9]) + 1;
         var10001 = var51;
         Integer var35 = var51;
         this.f_while[9] = var35;
      } else {
         var10001 = 0;
      }

      Integer var36 = var10001;
      this.f_while[9] = var36;
      if (var18 == 0 && var17 != Integer.MIN_VALUE && (Integer)((Integer)this.f_while[7]) > 0) {
         int var52 = (Integer)((Integer)this.f_while[10]) + 1;
         var10001 = var52;
         Integer var37 = var52;
         this.f_while[10] = var37;
      } else {
         var10001 = 0;
      }

      Integer var38 = var10001;
      this.f_while[10] = var38;
      cg var24 = var5;
      if (var19 != 0 || var21 || (Integer)((Integer)this.f_while[9]) >= 1 || (Integer)((Integer)this.f_while[10]) >= 1 || var22 || var11 != 0) {
         var24 = this.m_super(var1, var2, var3, var4, var5, var6, var12, var8, var9, var10, var15, var16);
         var13 = Source576f.m_super(var3.m_protected(), var24.m_protected());
         var14 = var8 ? 0.0F : var24.m_super() - var3.m_super();
         var15 = this.m_while(var13, var12);
         var16 = this.m_while(var14, var12);
         var17 = this.m_super(var13, var14);
         var18 = this.m_static(var17);
         Integer var39 = var15 == ((Integer)this.f_while[3]) && var16 == ((Integer)this.f_while[4]) ? (Integer)((Integer)this.f_while[8]) : 0;
         this.f_while[8] = var39;
         Integer var40 = var17 == ((Integer)this.f_while[5]) ? (Integer)((Integer)this.f_while[9]) : 0;
         this.f_while[9] = var40;
         Integer var41 = var18 == 0 && var17 != Integer.MIN_VALUE && ((Integer)this.f_while[7]) > 0 ? (Integer)((Integer)this.f_while[10]) : 0;
         this.f_while[10] = var41;
      }

      Integer var42 = var15;
      this.f_while[3] = var42;
      Integer var43 = var16;
      this.f_while[4] = var43;
      Integer var44 = var17;
      this.f_while[5] = var44;
      this.m_super(var15, var16, var17);
      Boolean var45 = true;
      this.f_while[11] = var45;
      return var24;
   }

   private void m_super(int var1, int var2, int var3) {
      if (var3 != Integer.MIN_VALUE) {
         ((int[])((int[])this.f_while[1]))[((Integer)this.f_while[6])] = var1;
         ((int[])((int[])this.f_while[2]))[((Integer)this.f_while[6])] = var2;
         ((int[])((int[])this.f_while[0]))[((Integer)this.f_while[6])] = var3;
         Integer var8 = ((Integer)((Integer)this.f_while[6]) + 1) % 20;
         this.f_while[6] = var8;
         Integer var9 = Math.min(20, (Integer)((Integer)this.f_while[7]) + 1);
         this.f_while[7] = var9;
      }
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ 6870561216304168192L;
   }

   private boolean m_while(int var1) {
      if (var1 == Integer.MIN_VALUE) {
         return false;
      }

      int var2 = 0;

      for (int var3 = 0; var3 < ((Integer)this.f_while[7]); var3++) {
         if (((int[])((int[])this.f_while[0]))[var3] == var1) {
            var2++;
         }
      }

      return var2 >= 2;
   }

   private int m_while(float var1, float var2) {
      return Math.abs(var1) <= 1.0E-4F ? 0 : Math.round(var1 / var2);
   }

   public Source5756() {
      this.m_protected();
      int[] var5 = new int[20];
      this.f_while[0] = var5;
      int[] var6 = new int[20];
      this.f_while[1] = var6;
      int[] var7 = new int[20];
      this.f_while[2] = var7;
   }

   static {
      ntfClinit();
   }

   private int m_static(int var1) {
      if (var1 != Integer.MIN_VALUE && (Integer)((Integer)this.f_while[7]) != 0) {
         int var2 = ((int[])((int[])this.f_while[0]))[(((Integer)this.f_while[6]) - 1 + 20) % 20];
         return Math.abs(var1 - var2);
      } else {
         return Integer.MIN_VALUE;
      }
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[68];
        short[] sArray2 = f_protected = sArray;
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
        sArray2[12] = 3;
        sArray2[13] = 4;
        sArray2[14] = 5;
        sArray2[15] = 11;
        sArray2[16] = 11;
        sArray2[17] = 3;
        sArray2[18] = 4;
        sArray2[19] = 11;
        sArray2[20] = 5;
        sArray2[21] = 8;
        sArray2[22] = 8;
        sArray2[23] = 8;
        sArray2[24] = 9;
        sArray2[25] = 9;
        sArray2[26] = 9;
        sArray2[27] = 7;
        sArray2[28] = 10;
        sArray2[29] = 10;
        sArray2[30] = 10;
        sArray2[31] = 9;
        sArray2[32] = 10;
        sArray2[33] = 3;
        sArray2[34] = 4;
        sArray2[35] = 8;
        sArray2[36] = 8;
        sArray2[37] = 5;
        sArray2[38] = 9;
        sArray2[39] = 9;
        sArray2[40] = 7;
        sArray2[41] = 10;
        sArray2[42] = 10;
        sArray2[43] = 3;
        sArray2[44] = 4;
        sArray2[45] = 5;
        sArray2[46] = 11;
        sArray2[47] = 3;
        sArray2[48] = 4;
        sArray2[49] = 5;
        sArray2[50] = 7;
        sArray2[51] = 0;
        sArray2[52] = 6;
        sArray2[53] = 1;
        sArray2[54] = 6;
        sArray2[55] = 2;
        sArray2[56] = 6;
        sArray2[57] = 0;
        sArray2[58] = 6;
        sArray2[59] = 6;
        sArray2[60] = 6;
        sArray2[61] = 7;
        sArray2[62] = 7;
        sArray2[63] = 7;
        sArray2[64] = 1;
        sArray2[65] = 2;
        sArray2[66] = 7;
        sArray2[67] = 0;
        byte[] byArray = new byte[39];
        byte[] byArray2 = f_long = byArray;
        byArray2[0] = 20;
        byArray2[1] = 20;
        byArray2[2] = 20;
        byArray2[3] = 6;
        byArray2[4] = -1;
        byArray2[5] = 2;
        byArray2[6] = 2;
        byArray2[7] = 3;
        byArray2[8] = -2;
        byArray2[9] = 4;
        byArray2[10] = 3;
        byArray2[11] = 5;
        byArray2[12] = -3;
        byArray2[13] = 4;
        byArray2[14] = -1;
        byArray2[15] = 2;
        byArray2[16] = 2;
        byArray2[17] = 3;
        byArray2[18] = -2;
        byArray2[19] = -1;
        byArray2[20] = 20;
        byArray2[21] = 20;
        byArray2[22] = 20;
        byArray2[23] = 20;
        byArray2[24] = 2;
        byArray2[25] = -1;
        byArray2[26] = -1;
        byArray2[27] = -1;
        byArray2[28] = 12;
        byArray2[29] = 3;
        byArray2[30] = 4;
        byArray2[31] = 5;
        byArray2[32] = 6;
        byArray2[33] = 7;
        byArray2[34] = 8;
        byArray2[35] = 9;
        byArray2[36] = 10;
        byArray2[37] = 11;
        byArray2[38] = 20;
        int[] nArray = new int[9];
        int[] nArray2 = f_transient = nArray;
        nArray2[0] = Integer.MIN_VALUE;
        nArray2[1] = Integer.MIN_VALUE;
        nArray2[2] = Integer.MIN_VALUE;
        nArray2[3] = Integer.MIN_VALUE;
        nArray2[4] = Integer.MIN_VALUE;
        nArray2[5] = Integer.MIN_VALUE;
        nArray2[6] = Integer.MIN_VALUE;
        nArray2[7] = Integer.MIN_VALUE;
        nArray2[8] = Integer.MIN_VALUE;
        double[] dArray = new double[9];
        double[] dArray2 = f_try = dArray;
        dArray2[0] = 0.035f;
        dArray2[1] = 0.35f;
        dArray2[2] = 0.85f;
        dArray2[3] = 0.2f;
        dArray2[4] = 0.65f;
        dArray2[5] = 1.0E-5;
        dArray2[6] = 90.0;
        dArray2[7] = 10.0;
        dArray2[8] = 0.5;
        float[] fArray = new float[18];
        float[] fArray2 = f_double = fArray;
        fArray2[0] = 0.0f;
        fArray2[1] = 0.0f;
        fArray2[2] = 0.0f;
        fArray2[3] = 0.0f;
        fArray2[4] = -90.0f;
        fArray2[5] = 90.0f;
        fArray2[6] = 0.0f;
        fArray2[7] = -90.0f;
        fArray2[8] = 90.0f;
        fArray2[9] = 1.15f;
        fArray2[10] = 0.35f;
        fArray2[11] = 1.0E-4f;
        fArray2[12] = 0.0f;
        fArray2[13] = 1.0E-4f;
        fArray2[14] = 1.0E-4f;
        fArray2[15] = 1.0E-4f;
        fArray2[16] = 1.0E-4f;
        fArray2[17] = 0.0f;
        boolean[] blArray = new boolean[71];
        boolean[] blArray2 = f_static = blArray;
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
        blArray2[10] = true;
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
        blArray2[21] = true;
        blArray2[22] = false;
        blArray2[23] = true;
        blArray2[24] = true;
        blArray2[25] = false;
        blArray2[26] = false;
        blArray2[27] = false;
        blArray2[28] = true;
        blArray2[29] = false;
        blArray2[30] = true;
        blArray2[31] = true;
        blArray2[32] = false;
        blArray2[33] = true;
        blArray2[34] = true;
        blArray2[35] = false;
        blArray2[36] = false;
        blArray2[37] = false;
        blArray2[38] = false;
        blArray2[39] = true;
        blArray2[40] = false;
        blArray2[41] = true;
        blArray2[42] = false;
        blArray2[43] = true;
        blArray2[44] = false;
        blArray2[45] = true;
        blArray2[46] = true;
        blArray2[47] = true;
        blArray2[48] = false;
        blArray2[49] = false;
        blArray2[50] = true;
        blArray2[51] = false;
        blArray2[52] = false;
        blArray2[53] = false;
        blArray2[54] = false;
        blArray2[55] = true;
        blArray2[56] = false;
        blArray2[57] = true;
        blArray2[58] = true;
        blArray2[59] = true;
        blArray2[60] = false;
        blArray2[61] = false;
        blArray2[62] = false;
        blArray2[63] = false;
        blArray2[64] = false;
        blArray2[65] = false;
        blArray2[66] = false;
        blArray2[67] = false;
        blArray2[68] = false;
        blArray2[69] = true;
        blArray2[70] = false;
        boolean[] blArray3 = f_static;
        Object[] objectArray = new Object[1];
        Object[] objectArray2 = f_super = objectArray;
        boolean[] blArray4 = f_static;
        byte[] byArray3 = f_long;
        Integer n = 20;
        objectArray2[0] = n;
    }
}
