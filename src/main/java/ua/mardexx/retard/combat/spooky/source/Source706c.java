package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source706c {
   private static short[] f_while;
   private static double[] f_static;
   private static boolean[] f_try;
   private static byte[] f_long;
   private static long[] f_transient;
   public Object[] f_super;
   private static float[] f_double;

   private float m_super(float var1, float var2, float var3, float var4, boolean var5, float var6) {
      float var7 = Math.abs(var2) > 1.0E-4F ? var2 : var3;
      if (Math.abs(var7) <= 1.0E-4F) {
         float var11 = var4 * (var5 ? 6.0F : 2.8F) * (0.7F + var6);
         return OOCJ.m_super(var1, -var11, var11);
      }

      if (Math.signum(var1) != Math.signum(var7) && Math.abs(var7) > var4 * 3.2F) {
         float var8 = var4 * (var5 ? 4.2F : 1.6F) * (0.65F + var6 * 0.35F);
         var1 = OOCJ.m_super(var1, -var8, var8);
      }

      float var10 = var5 ? 1.18F : 1.08F;
      float var9 = var4 * (var5 ? 4.2F : 1.9F) * (0.5F + var6);
      return OOCJ.m_super(var1, -Math.abs(var7) * var10 - var9, Math.abs(var7) * var10 + var9);
   }

   private void m_super(long var1, float var3, boolean var4, boolean var5, boolean var6, boolean var7) {
      if (var1 >= (Long)((Long)this.f_super[1])) {
         float var8 = (var4 ? 0.18F : 0.0F) + (var5 ? 0.32F : 0.0F) + (var6 ? 0.18F : 0.0F) + (var7 ? 0.16F : 0.0F);
         Integer var13 = ((Source576a)((Source576a)this.f_super[0])).m_super(0, 4);
         this.f_super[12] = var13;
         Float var14 = ((Source576a)((Source576a)this.f_super[0])).m_while(0.54F, 0.86F + var8 * 0.12F);
         this.f_super[2] = var14;
         Float var15 = ((Source576a)((Source576a)this.f_super[0])).m_while(0.38F, 0.68F + var8 * 0.08F);
         this.f_super[3] = var15;
         Float var16 = ((Source576a)((Source576a)this.f_super[0])).m_while(0.9F, 4.4F + var8 * 2.0F);
         this.f_super[4] = var16;
         Float var17 = ((Source576a)((Source576a)this.f_super[0])).m_while(0.32F, 1.9F + var8 * 0.85F);
         this.f_super[5] = var17;
         Float var18 = ((Source576a)((Source576a)this.f_super[0])).m_while(0.35F, 2.25F + var8 * 0.9F);
         this.f_super[6] = var18;
         Float var19 = ((Source576a)((Source576a)this.f_super[0])).m_while(0.12F, 1.05F + var8 * 0.45F);
         this.f_super[7] = var19;
         Float var20 = ((Source576a)((Source576a)this.f_super[0])).m_while(0.25F, 1.8F);
         this.f_super[8] = var20;
         Float var21 = ((Source576a)((Source576a)this.f_super[0])).m_while(0.14F, 1.05F + var8 * 0.45F);
         this.f_super[9] = var21;
         Float var22 = ((Source576a)((Source576a)this.f_super[0])).m_super(0.58F) ? -(Float)((Float)this.f_super[10]) : ((Source576a)((Source576a)this.f_super[0])).m_while();
         this.f_super[10] = var22;
         Float var23 = ((Source576a)((Source576a)this.f_super[0])).m_super(0.0F, (float) (Math.PI * 2));
         this.f_super[11] = var23;
         Long var24 = var1 + (long)((Source576a)((Source576a)this.f_super[0])).m_while(!var6 && !var7 ? 68.0F : 45.0F, var5 ? 150.0F : 230.0F);
         this.f_super[1] = var24;
      }
   }

   private cg m_super(Source7061 var1, ORn var2, cg var3, cg var4, cg var5, double var6, boolean var8, boolean var9) {
      if (var8 && !var9 && !var1.m_super(var2, var5)) {
         float var10 = Source576f.m_super(var4.m_protected(), var5.m_protected());
         float var11 = var5.m_super() - var4.m_super();
         float[] var12 = new float[]{0.86F, 0.64F, 0.42F, 0.24F};

         for (float var16 : var12) {
            cg var17 = new cg(
               var4.m_protected() + this.m_super(var10 * var16, var6), OOCJ.m_super(var4.m_super() + this.m_super(var11 * var16, var6), -90.0F, 90.0F)
            );
            if (var1.m_super(var2, var17)) {
               return var17;
            }
         }

         return var1.m_super(var2, var4) ? var4 : var3;
      } else {
         return var5;
      }
   }

   private float m_super(float var1, float var2, float var3, boolean var4, float var5) {
      float var6 = Math.abs(var2) > 1.0E-4F ? var2 : var1;
      float var7 = var4 ? (Float)((Float)this.f_super[2]) : (Float)((Float)this.f_super[3]);
      float var8 = var1 * ((Source576a)((Source576a)this.f_super[0])).m_while(0.72F, 1.08F) + var6 * var7 * ((Source576a)((Source576a)this.f_super[0])).m_while(0.14F, 0.36F);
      if (Math.abs(var8) < var3 && Math.abs(var6) > var3 * 2.0F) {
         var8 = Math.signum(var6) * var3 * ((Source576a)((Source576a)this.f_super[0])).m_while(var4 ? 1.4F : 0.7F, var4 ? 4.2F : 1.9F);
      }

      return var8;
   }

   public Source7041 m_super(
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
      boolean var13,
      float var14,
      float var15
   ) {
      if (var1 != null && var2 != null && var3 != null && var4 != null && var5 != null && (var10 || var11 || var12 || var13)) {
         float var16 = (float)Math.max(var6, 0.035F);
         long var17 = System.currentTimeMillis();
         this.m_super(var17, var16, var10, var11, var12, var13);
         float var19 = Source576f.m_super(var3.m_protected(), var4.m_protected());
         float var20 = var4.m_super() - var3.m_super();
         float var21 = Source576f.m_super(var3.m_protected(), var5.m_protected());
         float var22 = var5.m_super() - var3.m_super();
         float var23 = Math.abs(var19) > Math.abs(var21) ? var19 : var21;
         float var24 = Math.abs(var20) > Math.abs(var22) ? var20 : var22;
         float var25 = OOCJ.m_super(
            (Math.abs(var23) + Math.abs(var24) * 1.45F) / 76.0F + (var10 ? 0.18F : 0.0F) + (var11 ? 0.24F : 0.0F) + (var13 ? 0.16F : 0.0F), 0.0F, 1.18F
         );
         float var26 = this.m_super(var21, var19, var16, true, var25);
         float var27 = this.m_super(var22, var20, var16, false, var25);
         float var28 = (float)Math.sqrt(var23 * var23 + var24 * var24);
         float var29 = var28 > 1.0E-4F ? -var24 / var28 * (Float)((Float)this.f_super[10]) : (Float)((Float)this.f_super[10]);
         float var30 = var28 > 1.0E-4F ? var23 / var28 * (Float)((Float)this.f_super[10]) : -(Float)((Float)this.f_super[10]);
         float var31 = (float)Math.sin(var17 * 0.027 + ((Float)((Float)this.f_super[11])).floatValue());
         float var32 = (float)Math.sin(var17 * 0.061 + (Float)((Float)this.f_super[11]) * 1.73F);
         float var33 = var31 * 0.62F + var32 * 0.38F;
         float var34 = var16 * (Float)((Float)this.f_super[4]) * var25;
         float var35 = var16 * (Float)((Float)this.f_super[5]) * var25;
         var26 += var29 * var34 + var33 * var16 * ((Float)this.f_super[6]);
         var27 += var30 * var35 + var32 * var16 * ((Float)this.f_super[7]);
         if ((Integer)((Integer)this.f_super[12]) == 1) {
            var26 -= Math.signum(var26) * var16 * ((Float)this.f_super[8]) * OOCJ.m_super(var25, 0.25F, 1.0F);
            var27 += Math.signum(var24 == 0.0F ? var27 : var24) * var16 * ((Float)this.f_super[9]);
         } else if ((Integer)((Integer)this.f_super[12]) == 2) {
            var26 += Math.signum(var23 == 0.0F ? var26 : var23) * var16 * ((Source576a)((Source576a)this.f_super[0])).m_while(0.65F, 2.6F) * var25;
            var27 -= var16 * ((Source576a)((Source576a)this.f_super[0])).m_while(0.35F, 1.45F) * (var11 ? 1.0F : 0.55F);
         } else if ((Integer)((Integer)this.f_super[12]) == 3) {
            var27 *= ((Source576a)((Source576a)this.f_super[0])).m_while(0.62F, 1.28F);
            var26 *= ((Source576a)((Source576a)this.f_super[0])).m_while(0.82F, 1.18F);
         }

         var26 = this.m_super(var26, var23, var21, var16, true, var25);
         var27 = this.m_super(var27, var24, var22, var16, false, var25);
         if (Math.abs(var27) <= var16 * 0.45F && Math.abs(var24) > var16 * 1.1F) {
            var27 = Math.signum(var24) * var16 * ((Source576a)((Source576a)this.f_super[0])).m_while(0.85F, var11 ? 3.4F : 2.1F);
         }

         var26 = this.m_while(var26, var6, true);
         var27 = this.m_while(var27, var6, false);
         cg var36 = new cg(var3.m_protected() + var26, OOCJ.m_super(var3.m_super() + var27, -90.0F, 90.0F));
         var36 = this.m_super(var1, var2, var3, var5, var36, var6, var8, var9);
         float var37 = Math.abs(Source576f.m_super(var3.m_protected(), var36.m_protected()));
         float var38 = Math.abs(var36.m_super() - var3.m_super());
         return new Source7041(
            var36,
            this.m_super(Math.max(var37, var14 * ((Source576a)((Source576a)this.f_super[0])).m_while(0.74F, 1.42F)), var6, true),
            this.m_super(Math.max(var38, var15 * ((Source576a)((Source576a)this.f_super[0])).m_while(0.62F, 1.28F)), var6, false)
         );
      } else {
         return new Source7041(var5, var14, var15);
      }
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

   public void m_super() {
      Long var5 = 0L;
      this.f_super[1] = var5;
      Float var6 = 0.72F;
      this.f_super[2] = var6;
      Float var7 = 0.54F;
      this.f_super[3] = var7;
      Float var8 = 0.0F;
      this.f_super[4] = var8;
      Float var9 = 0.0F;
      this.f_super[5] = var9;
      Float var10 = 0.0F;
      this.f_super[6] = var10;
      Float var11 = 0.0F;
      this.f_super[7] = var11;
      Float var12 = 0.0F;
      this.f_super[8] = var12;
      Float var13 = 0.0F;
      this.f_super[9] = var13;
      Float var14 = 1.0F;
      this.f_super[10] = var14;
      Float var15 = 0.0F;
      this.f_super[11] = var15;
      Integer var16 = 0;
      this.f_super[12] = var16;
      Integer var17 = 0;
      this.f_super[13] = var17;
      Integer var18 = 0;
      this.f_super[14] = var18;
      Integer var19 = 0;
      this.f_super[15] = var19;
      Integer var20 = 0;
      this.f_super[16] = var20;
      Boolean var21 = false;
      this.f_super[17] = var21;
      ((Source576a)((Source576a)this.f_super[0])).m_super();
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ -608498006;
   }

   private float m_super(float var1, double var2, boolean var4) {
      if (var2 <= 1.0E-5) {
         return Math.max(var4 ? 0.35F : 0.25F, var1);
      }

      float var5 = var4 ? 0.35F : 0.25F;
      int var6 = Math.max(1, Math.round(Math.max(var5, var1) / (float)var2));
      return var6 * (float)var2;
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ 2392808935547137035L;
   }

   private void m_while() {
      Object[] var1 = this.f_super;
      if (var1 == null) {
         byte[] var2 = f_long;
         Object[] var3 = new Object[18];
         this.f_super = var3;
         Object[] var4 = this.f_super;
         boolean[] var5 = f_try;
         long[] var6 = f_transient;
         Long var7 = 0L;
         var4[1] = var7;
         byte[] var8 = f_long;
         float[] var9 = f_double;
         Float var10 = 0.0F;
         var4[2] = var10;
         byte[] var11 = f_long;
         float[] var12 = f_double;
         Float var13 = 0.0F;
         var4[3] = var13;
         byte[] var14 = f_long;
         float[] var15 = f_double;
         Float var16 = 0.0F;
         var4[4] = var16;
         byte[] var17 = f_long;
         float[] var18 = f_double;
         Float var19 = 0.0F;
         var4[5] = var19;
         byte[] var20 = f_long;
         float[] var21 = f_double;
         Float var22 = 0.0F;
         var4[6] = var22;
         byte[] var23 = f_long;
         float[] var24 = f_double;
         Float var25 = 0.0F;
         var4[7] = var25;
         byte[] var26 = f_long;
         float[] var27 = f_double;
         Float var28 = 0.0F;
         var4[8] = var28;
         byte[] var29 = f_long;
         float[] var30 = f_double;
         Float var31 = 0.0F;
         var4[9] = var31;
         byte[] var32 = f_long;
         float[] var33 = f_double;
         Float var34 = 0.0F;
         var4[10] = var34;
         byte[] var35 = f_long;
         float[] var36 = f_double;
         Float var37 = 0.0F;
         var4[11] = var37;
         byte[] var38 = f_long;
         boolean[] var39 = f_try;
         Integer var40 = 0;
         var4[12] = var40;
         byte[] var41 = f_long;
         boolean[] var42 = f_try;
         Integer var43 = 0;
         var4[13] = var43;
         byte[] var44 = f_long;
         boolean[] var45 = f_try;
         Integer var46 = 0;
         var4[14] = var46;
         byte[] var47 = f_long;
         boolean[] var48 = f_try;
         Integer var49 = 0;
         var4[15] = var49;
         byte[] var50 = f_long;
         boolean[] var51 = f_try;
         Integer var52 = 0;
         var4[16] = var52;
         byte[] var53 = f_long;
         boolean[] var54 = f_try;
         Boolean var55 = false;
         var4[17] = var55;
      }
   }

   private float m_while(float var1, double var2, boolean var4) {
      if (!(Math.abs(var1) <= 1.0E-4F) && !(var2 <= 1.0E-5)) {
         float var5 = (float)var2;
         int var6 = Math.round(var1 / var5);
         if (var6 == 0) {
            var6 = var1 > 0.0F ? 1 : -1;
         }

         int var7 = var4 ? (Integer)((Integer)this.f_super[13]) : (Integer)((Integer)this.f_super[14]);
         int var8 = var4 ? (Integer)((Integer)this.f_super[15]) : (Integer)((Integer)this.f_super[16]);
         int var9 = var6 - var7;
         if (var6 == var7 || var9 == var8 || Math.abs(var6) == Math.abs(var7)) {
            int var10 = var6 == 0 ? ((Source576a)((Source576a)this.f_super[0])).m_while() : (var6 > 0 ? 1 : -1);
            var6 += var10 * ((Source576a)((Source576a)this.f_super[0])).m_super(1, var4 ? 3 : 2);
            if (var6 == 0) {
               var6 = var10;
            }

            var9 = var6 - var7;
         }

         if (var4) {
            Integer var15 = var6;
            this.f_super[13] = var15;
            Integer var16 = var9;
            this.f_super[15] = var16;
         } else {
            Integer var17 = var6;
            this.f_super[14] = var17;
            Integer var18 = var9;
            this.f_super[16] = var18;
         }

         Boolean var19 = true;
         this.f_super[17] = var19;
         return var6 * var5;
      } else {
         return var1;
      }
   }

   public Source706c() {
      this.m_while();
      Source576a var5 = new Source576a();
      this.f_super[0] = var5;
      Float var6 = 0.72F;
      this.f_super[2] = var6;
      Float var7 = 0.54F;
      this.f_super[3] = var7;
      Float var8 = 1.0F;
      this.f_super[10] = var8;
   }

   static {
      ntfClinit();
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[87];
        short[] sArray2 = f_while = sArray;
        sArray2[0] = 0;
        sArray2[1] = 2;
        sArray2[2] = 3;
        sArray2[3] = 10;
        sArray2[4] = 1;
        sArray2[5] = 2;
        sArray2[6] = 3;
        sArray2[7] = 4;
        sArray2[8] = 5;
        sArray2[9] = 6;
        sArray2[10] = 7;
        sArray2[11] = 8;
        sArray2[12] = 9;
        sArray2[13] = 10;
        sArray2[14] = 11;
        sArray2[15] = 12;
        sArray2[16] = 13;
        sArray2[17] = 14;
        sArray2[18] = 15;
        sArray2[19] = 16;
        sArray2[20] = 17;
        sArray2[21] = 0;
        sArray2[22] = 10;
        sArray2[23] = 10;
        sArray2[24] = 10;
        sArray2[25] = 10;
        sArray2[26] = 11;
        sArray2[27] = 11;
        sArray2[28] = 4;
        sArray2[29] = 5;
        sArray2[30] = 6;
        sArray2[31] = 7;
        sArray2[32] = 12;
        sArray2[33] = 8;
        sArray2[34] = 9;
        sArray2[35] = 12;
        sArray2[36] = 0;
        sArray2[37] = 0;
        sArray2[38] = 12;
        sArray2[39] = 0;
        sArray2[40] = 0;
        sArray2[41] = 0;
        sArray2[42] = 0;
        sArray2[43] = 0;
        sArray2[44] = 1;
        sArray2[45] = 0;
        sArray2[46] = 12;
        sArray2[47] = 0;
        sArray2[48] = 2;
        sArray2[49] = 0;
        sArray2[50] = 3;
        sArray2[51] = 0;
        sArray2[52] = 4;
        sArray2[53] = 0;
        sArray2[54] = 5;
        sArray2[55] = 0;
        sArray2[56] = 6;
        sArray2[57] = 0;
        sArray2[58] = 7;
        sArray2[59] = 0;
        sArray2[60] = 8;
        sArray2[61] = 0;
        sArray2[62] = 9;
        sArray2[63] = 0;
        sArray2[64] = 10;
        sArray2[65] = 0;
        sArray2[66] = 10;
        sArray2[67] = 0;
        sArray2[68] = 11;
        sArray2[69] = 0;
        sArray2[70] = 1;
        sArray2[71] = 2;
        sArray2[72] = 3;
        sArray2[73] = 0;
        sArray2[74] = 0;
        sArray2[75] = 0;
        sArray2[76] = 13;
        sArray2[77] = 14;
        sArray2[78] = 15;
        sArray2[79] = 16;
        sArray2[80] = 0;
        sArray2[81] = 0;
        sArray2[82] = 13;
        sArray2[83] = 15;
        sArray2[84] = 14;
        sArray2[85] = 16;
        sArray2[86] = 17;
        byte[] byArray = new byte[28];
        byte[] byArray2 = f_long = byArray;
        byArray2[0] = 2;
        byArray2[1] = 3;
        byArray2[2] = 4;
        byArray2[3] = 4;
        byArray2[4] = 2;
        byArray2[5] = 3;
        byArray2[6] = -1;
        byArray2[7] = -1;
        byArray2[8] = 3;
        byArray2[9] = 2;
        byArray2[10] = -1;
        byArray2[11] = 18;
        byArray2[12] = 2;
        byArray2[13] = 3;
        byArray2[14] = 4;
        byArray2[15] = 5;
        byArray2[16] = 6;
        byArray2[17] = 7;
        byArray2[18] = 8;
        byArray2[19] = 9;
        byArray2[20] = 10;
        byArray2[21] = 11;
        byArray2[22] = 12;
        byArray2[23] = 13;
        byArray2[24] = 14;
        byArray2[25] = 15;
        byArray2[26] = 16;
        byArray2[27] = 17;
        double[] dArray = new double[6];
        double[] dArray2 = f_static = dArray;
        dArray2[0] = 0.035f;
        dArray2[1] = 0.027;
        dArray2[2] = 0.061;
        dArray2[3] = 1.0E-5;
        dArray2[4] = 1.0E-5;
        dArray2[5] = 1.0E-5;
        float[] fArray = new float[140];
        float[] fArray2 = f_double = fArray;
        fArray2[0] = 0.72f;
        fArray2[1] = 0.54f;
        fArray2[2] = 1.0f;
        fArray2[3] = 0.72f;
        fArray2[4] = 0.54f;
        fArray2[5] = 0.0f;
        fArray2[6] = 0.0f;
        fArray2[7] = 0.0f;
        fArray2[8] = 0.0f;
        fArray2[9] = 0.0f;
        fArray2[10] = 0.0f;
        fArray2[11] = 1.0f;
        fArray2[12] = 0.0f;
        fArray2[13] = 1.45f;
        fArray2[14] = 76.0f;
        fArray2[15] = 0.18f;
        fArray2[16] = 0.0f;
        fArray2[17] = 0.24f;
        fArray2[18] = 0.0f;
        fArray2[19] = 0.16f;
        fArray2[20] = 0.0f;
        fArray2[21] = 0.0f;
        fArray2[22] = 1.18f;
        fArray2[23] = 1.0E-4f;
        fArray2[24] = 1.0E-4f;
        fArray2[25] = 1.73f;
        fArray2[26] = 0.62f;
        fArray2[27] = 0.38f;
        fArray2[28] = 0.25f;
        fArray2[29] = 1.0f;
        fArray2[30] = 0.0f;
        fArray2[31] = 0.0f;
        fArray2[32] = 0.65f;
        fArray2[33] = 2.6f;
        fArray2[34] = 0.35f;
        fArray2[35] = 1.45f;
        fArray2[36] = 1.0f;
        fArray2[37] = 0.55f;
        fArray2[38] = 0.62f;
        fArray2[39] = 1.28f;
        fArray2[40] = 0.82f;
        fArray2[41] = 1.18f;
        fArray2[42] = 0.45f;
        fArray2[43] = 1.1f;
        fArray2[44] = 0.85f;
        fArray2[45] = 3.4f;
        fArray2[46] = 2.1f;
        fArray2[47] = -90.0f;
        fArray2[48] = 90.0f;
        fArray2[49] = 0.74f;
        fArray2[50] = 1.42f;
        fArray2[51] = 0.62f;
        fArray2[52] = 1.28f;
        fArray2[53] = 0.18f;
        fArray2[54] = 0.0f;
        fArray2[55] = 0.32f;
        fArray2[56] = 0.0f;
        fArray2[57] = 0.18f;
        fArray2[58] = 0.0f;
        fArray2[59] = 0.16f;
        fArray2[60] = 0.0f;
        fArray2[61] = 0.54f;
        fArray2[62] = 0.86f;
        fArray2[63] = 0.12f;
        fArray2[64] = 0.38f;
        fArray2[65] = 0.68f;
        fArray2[66] = 0.08f;
        fArray2[67] = 0.9f;
        fArray2[68] = 4.4f;
        fArray2[69] = 2.0f;
        fArray2[70] = 0.32f;
        fArray2[71] = 1.9f;
        fArray2[72] = 0.85f;
        fArray2[73] = 0.35f;
        fArray2[74] = 2.25f;
        fArray2[75] = 0.9f;
        fArray2[76] = 0.12f;
        fArray2[77] = 1.05f;
        fArray2[78] = 0.45f;
        fArray2[79] = 0.25f;
        fArray2[80] = 1.8f;
        fArray2[81] = 0.14f;
        fArray2[82] = 1.05f;
        fArray2[83] = 0.45f;
        fArray2[84] = 0.58f;
        fArray2[85] = 0.0f;
        fArray2[86] = (float)Math.PI * 2;
        fArray2[87] = 45.0f;
        fArray2[88] = 68.0f;
        fArray2[89] = 150.0f;
        fArray2[90] = 230.0f;
        fArray2[91] = 1.0E-4f;
        fArray2[92] = 0.72f;
        fArray2[93] = 1.08f;
        fArray2[94] = 0.14f;
        fArray2[95] = 0.36f;
        fArray2[96] = 2.0f;
        fArray2[97] = 1.4f;
        fArray2[98] = 0.7f;
        fArray2[99] = 4.2f;
        fArray2[100] = 1.9f;
        fArray2[101] = 1.0E-4f;
        fArray2[102] = 1.0E-4f;
        fArray2[103] = 6.0f;
        fArray2[104] = 2.8f;
        fArray2[105] = 0.7f;
        fArray2[106] = 3.2f;
        fArray2[107] = 4.2f;
        fArray2[108] = 1.6f;
        fArray2[109] = 0.65f;
        fArray2[110] = 0.35f;
        fArray2[111] = 1.18f;
        fArray2[112] = 1.08f;
        fArray2[113] = 4.2f;
        fArray2[114] = 1.9f;
        fArray2[115] = 0.5f;
        fArray2[116] = 0.86f;
        fArray2[117] = 0.64f;
        fArray2[118] = 0.42f;
        fArray2[119] = 0.24f;
        fArray2[120] = -90.0f;
        fArray2[121] = 90.0f;
        fArray2[122] = 1.0E-4f;
        fArray2[123] = 0.0f;
        fArray2[124] = 1.0E-4f;
        fArray2[125] = 0.0f;
        fArray2[126] = 0.35f;
        fArray2[127] = 0.25f;
        fArray2[128] = 0.35f;
        fArray2[129] = 0.25f;
        fArray2[130] = 0.0f;
        fArray2[131] = 0.0f;
        fArray2[132] = 0.0f;
        fArray2[133] = 0.0f;
        fArray2[134] = 0.0f;
        fArray2[135] = 0.0f;
        fArray2[136] = 0.0f;
        fArray2[137] = 0.0f;
        fArray2[138] = 0.0f;
        fArray2[139] = 0.0f;
        long[] lArray = new long[2];
        long[] lArray2 = f_transient = lArray;
        lArray2[0] = 0L;
        lArray2[1] = 0L;
        boolean[] blArray = new boolean[32];
        boolean[] blArray2 = f_try = blArray;
        blArray2[0] = false;
        blArray2[1] = false;
        blArray2[2] = false;
        blArray2[3] = false;
        blArray2[4] = false;
        blArray2[5] = false;
        blArray2[6] = true;
        blArray2[7] = false;
        blArray2[8] = true;
        blArray2[9] = true;
        blArray2[10] = false;
        blArray2[11] = true;
        blArray2[12] = false;
        blArray2[13] = true;
        blArray2[14] = false;
        blArray2[15] = false;
        blArray2[16] = false;
        blArray2[17] = true;
        blArray2[18] = false;
        blArray2[19] = true;
        blArray2[20] = true;
        blArray2[21] = true;
        blArray2[22] = true;
        blArray2[23] = true;
        blArray2[24] = true;
        blArray2[25] = true;
        blArray2[26] = false;
        blArray2[27] = false;
        blArray2[28] = false;
        blArray2[29] = false;
        blArray2[30] = false;
        blArray2[31] = false;
    }
}
