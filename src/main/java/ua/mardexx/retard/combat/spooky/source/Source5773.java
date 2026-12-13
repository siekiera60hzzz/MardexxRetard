package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source5773 {
   private static boolean[] f_while;
   private static double[] f_static;
   private static long[] f_try;
   private static float[] f_long;
   private static byte[] f_transient;
   private static short[] f_double;
   public Object[] f_super;

   private float m_try() {
      return ((Long)this.f_super[2]) <= 0L
         ? 1.0F
         : OOCJ.m_super((float)(System.currentTimeMillis() - (Long)((Long)this.f_super[1])) / (float)((Long)((Long)this.f_super[2])).longValue(), 0.0F, 1.0F);
   }

   public void m_super() {
      Long var5 = 0L;
      this.f_super[0] = var5;
      Long var6 = 0L;
      this.f_super[1] = var6;
      Long var7 = 0L;
      this.f_super[2] = var7;
      Float var8 = 0.0F;
      this.f_super[3] = var8;
      Float var9 = 0.0F;
      this.f_super[4] = var9;
      Float var10 = 0.0F;
      this.f_super[5] = var10;
      Float var11 = 0.0F;
      this.f_super[6] = var11;
      Float var12 = 0.0F;
      this.f_super[7] = var12;
      Integer var13 = 0;
      this.f_super[8] = var13;
      Boolean var14 = false;
      this.f_super[9] = var14;
   }

   private void m_super(long var1, float var3, float var4, boolean var5, boolean var6, boolean var7) {
      float var8 = OOCJ.m_super((Math.abs(var3) + var4 * 0.45F) / 120.0F, 0.0F, 1.0F);
      float var9 = !var5 && !var6 ? 16.0F : 12.0F;
      float var10 = var7 ? 34.0F : 52.0F;
      Long var15 = var1;
      this.f_super[1] = var15;
      Long var16 = (long)Source5771.randomRange(var9 + var8 * 6.0F, var10 + var8 * 14.0F);
      this.f_super[2] = var16;
      Integer var17 = this.m_while(var3);
      this.f_super[8] = var17;
      Float var18 = (Float)((Float)this.f_super[6]) * 0.96F;
      this.f_super[6] = var18;
      Float var19 = (Float)((Float)this.f_super[7]) * 0.88F;
      this.f_super[7] = var19;
   }

   public Source5766 m_super(float var1, float var2, float var3, float var4, float var5, boolean var6, boolean var7, boolean var8, boolean var9, boolean var10) {
      long var12 = System.currentTimeMillis();
      float var14 = this.m_super(var12);
      int var15 = this.m_while(var1);
      float var16 = ((Boolean)this.f_super[9]) ? Math.abs(var1 - (Float)((Float)this.f_super[3])) : 0.0F;
      int var17 = ((Boolean)this.f_super[9]) && var15 != 0 && ((Integer)this.f_super[8]) != 0 && var15 != ((Integer)this.f_super[8]) && Math.abs(var1) > Math.max(4.2F, var5 * 12.0F) ? 1 : 0;
      int var11 = !(Math.abs(var1) > Math.max(7.2F, var5 * 17.0F))
            || !(var16 > Math.max(3.6F, var5 * 8.5F)) && var17 == 0 && !(Math.abs(var3) > Math.max(4.0F, var5 * 9.0F))
         ? 0
         : 1;
      if (var11 != 0 && !var10) {
         this.m_super(var12, var1, var16, var7, var8, var9);
      }

      float var19 = this.m_while(var1, var3, var5, var14, var7, var8, var10);
      float var20 = var6 ? 0.0F : this.m_super(var2, var4, var5, var14, var7, var8, var10);
      Float var25 = var1;
      this.f_super[3] = var25;
      Float var26 = var19;
      this.f_super[4] = var26;
      Float var27 = var20;
      this.f_super[5] = var27;
      if (var15 != 0) {
         Integer var28 = var15;
         this.f_super[8] = var28;
      }

      Boolean var29 = true;
      this.f_super[9] = var29;
      return new Source5766(var19, var20);
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ 831731854;
   }

   private float m_super(float var1, float var2, float var3, float var4, boolean var5, boolean var6, boolean var7) {
      float var8 = Math.abs(var1);
      if (!(var8 <= 1.0E-4F) && !(Math.abs(var2) <= 1.0E-4F)) {
         float var9 = this.m_try();
         float var10 = this.m_super(var9);
         float var11 = (var5 ? 0.66F : 0.52F) + (float)Math.pow(OOCJ.m_super(var8 / 28.0F, 0.0F, 1.0F), 0.34) * 0.24F;
         if (var6 || var7) {
            var11 += 0.14F;
         }

         float var12 = this.m_static() && !var7 ? OOCJ.m_const(var10, Math.min(var11, 0.62F), var11) : var11;
         float var13 = Math.max(var3 * 0.45F, var8 * var12 + var3 * Source5771.randomRange(1.2F, 5.0));
         float var14 = OOCJ.m_super(var2, -var13, var13);
         float var15 = (
               var3 * (this.m_static() ? OOCJ.m_const(var10, var5 ? 8.0F : 5.6F, var5 ? 17.0F : 11.5F) : (var5 ? 13.5F : 8.8F))
                  + (float)Math.pow(Math.abs(var14 - (Float)((Float)this.f_super[5])) + var3 * 0.5F, 0.92) * 1.35F
            )
            * OOCJ.m_super(var4, 0.45F, 1.65F);
         float var16 = (Float)((Float)this.f_super[5]) + OOCJ.m_super(var14 - (Float)((Float)this.f_super[5]), -var15, var15);
         Float var22 = (Float)((Float)this.f_super[7]) * 0.18F + var16 * 0.82F;
         this.f_super[7] = var22;
         var16 = OOCJ.m_const(this.m_static() ? 0.035F : 0.02F, var16, (Float)((Float)this.f_super[7]));
         if (Math.signum(var16) != Math.signum(var1) && var8 > var3) {
            var16 = Math.signum(var1) * Math.min(Math.abs(var16), var13);
         }

         return OOCJ.m_super(var16, -var8, var8);
      } else {
         Float var21 = (Float)((Float)this.f_super[7]) * 0.45F;
         this.f_super[7] = var21;
         return 0.0F;
      }
   }

   private float m_super(float var1) {
      float var2 = OOCJ.m_super(var1, 0.0F, 1.0F);
      float var3 = 1.0F - (float)Math.pow(1.0F - var2, 8.0);
      float var4 = (float)Math.sin(var2 * Math.PI) * 0.06F;
      return OOCJ.m_super(var3 + var4, 0.0F, 1.0F);
   }

   private float m_super(long var1) {
      if ((Long)((Long)this.f_super[0]) <= 0L) {
         Long var8 = var1;
         this.f_super[0] = var8;
         return 1.0F;
      } else {
         float var3 = OOCJ.m_super((float)(var1 - (Long)((Long)this.f_super[0])) / 50.0F, 0.35F, 1.8F);
         Long var9 = var1;
         this.f_super[0] = var9;
         return var3;
      }
   }

   private static long m_while(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ -109772882140339374L;
   }

   private void m_while() {
      Object[] var1 = this.f_super;
      if (var1 == null) {
         byte[] var2 = f_transient;
         Object[] var3 = new Object[10];
         this.f_super = var3;
         Object[] var4 = this.f_super;
         boolean[] var5 = f_while;
         long[] var6 = f_try;
         Long var7 = 0L;
         var4[0] = var7;
         boolean[] var8 = f_while;
         long[] var9 = f_try;
         Long var10 = 0L;
         var4[1] = var10;
         byte[] var11 = f_transient;
         long[] var12 = f_try;
         Long var13 = 0L;
         var4[2] = var13;
         byte[] var14 = f_transient;
         float[] var15 = f_long;
         Float var16 = 0.0F;
         var4[3] = var16;
         byte[] var17 = f_transient;
         float[] var18 = f_long;
         Float var19 = 0.0F;
         var4[4] = var19;
         byte[] var20 = f_transient;
         float[] var21 = f_long;
         Float var22 = 0.0F;
         var4[5] = var22;
         byte[] var23 = f_transient;
         float[] var24 = f_long;
         Float var25 = 0.0F;
         var4[6] = var25;
         byte[] var26 = f_transient;
         float[] var27 = f_long;
         Float var28 = 0.0F;
         var4[7] = var28;
         byte[] var29 = f_transient;
         boolean[] var30 = f_while;
         Integer var31 = 0;
         var4[8] = var31;
         byte[] var32 = f_transient;
         boolean[] var33 = f_while;
         Boolean var34 = false;
         var4[9] = var34;
      }
   }

   private int m_while(float var1) {
      if (Math.abs(var1) <= 1.0E-4F) {
         return 0;
      } else {
         return var1 > 0.0F ? 1 : -1;
      }
   }

   private float m_while(float var1, float var2, float var3, float var4, boolean var5, boolean var6, boolean var7) {
      float var8 = Math.abs(var1);
      if (!(var8 <= 1.0E-4F) && !(Math.abs(var2) <= 1.0E-4F)) {
         float var9 = this.m_try();
         float var10 = this.m_super(var9);
         float var11 = OOCJ.m_super(var8 / 96.0F, 0.0F, 1.0F);
         float var12 = (var5 ? 0.82F : 0.7F) + (float)Math.pow(var11, 0.28) * (var5 ? 0.22F : 0.24F);
         if (var6) {
            var12 += 0.14F;
         }

         if (var7) {
            var12 += 0.2F;
         }

         float var13 = this.m_static() && !var7 ? OOCJ.m_const(var10, Math.min(var12, var5 ? 0.78F : 0.7F), var12) : var12;
         float var14 = Math.max(var3, var8 * var13 + var3 * Source5771.randomRange(4.0, var5 ? 18.0 : 13.0));
         float var15 = OOCJ.m_super(var2, -var14, var14);
         float var16 = var3 * (this.m_static() ? OOCJ.m_const(var10, var5 ? 22.0F : 16.0F, var5 ? 46.0F : 34.0F) : (var5 ? 36.0F : 26.0F));
         float var17 = (float)Math.pow(Math.abs(var15 - (Float)((Float)this.f_super[4])) + var3, 0.94) * (var5 ? 2.35F : 1.85F);
         float var18 = (var16 + var17) * OOCJ.m_super(var4, 0.45F, 1.65F);
         float var19 = (Float)((Float)this.f_super[4]) + OOCJ.m_super(var15 - (Float)((Float)this.f_super[4]), -var18, var18);
         float var20 = this.m_static() ? OOCJ.m_const(var10, 0.88F, 0.96F) : (var5 ? 0.92F : 0.84F);
         Float var27 = (Float)((Float)this.f_super[6]) * (1.0F - var20) + var19 * var20;
         this.f_super[6] = var27;
         float var21 = this.m_static() ? 0.04F : 0.03F;
         var19 = OOCJ.m_const(var21, var19, (Float)((Float)this.f_super[6]));
         if (Math.signum(var19) != Math.signum(var1) && var8 > var3 * 2.0F) {
            var19 = Math.signum(var1) * Math.min(Math.abs(var19), var14);
         }

         return OOCJ.m_super(var19, -var8, var8);
      } else {
         Float var26 = (Float)((Float)this.f_super[6]) * 0.35F;
         this.f_super[6] = var26;
         return 0.0F;
      }
   }

   public Source5773() {
      this.m_while();
   }

   static {
      ntfClinit();
   }

   private boolean m_static() {
      return (Long)((Long)this.f_super[2]) > 0L && System.currentTimeMillis() - (Long)((Long)this.f_super[1]) < (Long)((Long)this.f_super[2]);
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[53];
        short[] sArray2 = f_double = sArray;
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
        sArray2[11] = 3;
        sArray2[12] = 9;
        sArray2[13] = 8;
        sArray2[14] = 8;
        sArray2[15] = 3;
        sArray2[16] = 4;
        sArray2[17] = 5;
        sArray2[18] = 8;
        sArray2[19] = 9;
        sArray2[20] = 6;
        sArray2[21] = 6;
        sArray2[22] = 4;
        sArray2[23] = 4;
        sArray2[24] = 4;
        sArray2[25] = 6;
        sArray2[26] = 6;
        sArray2[27] = 6;
        sArray2[28] = 7;
        sArray2[29] = 7;
        sArray2[30] = 5;
        sArray2[31] = 5;
        sArray2[32] = 5;
        sArray2[33] = 7;
        sArray2[34] = 7;
        sArray2[35] = 7;
        sArray2[36] = 1;
        sArray2[37] = 2;
        sArray2[38] = 8;
        sArray2[39] = 6;
        sArray2[40] = 6;
        sArray2[41] = 7;
        sArray2[42] = 7;
        sArray2[43] = 0;
        sArray2[44] = 0;
        sArray2[45] = 0;
        sArray2[46] = 0;
        sArray2[47] = 2;
        sArray2[48] = 1;
        sArray2[49] = 2;
        sArray2[50] = 2;
        sArray2[51] = 1;
        sArray2[52] = 2;
        byte[] byArray = new byte[10];
        byte[] byArray2 = f_transient = byArray;
        byArray2[0] = -1;
        byArray2[1] = 10;
        byArray2[2] = 2;
        byArray2[3] = 3;
        byArray2[4] = 4;
        byArray2[5] = 5;
        byArray2[6] = 6;
        byArray2[7] = 7;
        byArray2[8] = 8;
        byArray2[9] = 9;
        double[] dArray = new double[11];
        double[] dArray2 = f_static = dArray;
        dArray2[0] = 0.28;
        dArray2[1] = 4.0;
        dArray2[2] = 18.0;
        dArray2[3] = 13.0;
        dArray2[4] = 0.94;
        dArray2[5] = 0.34;
        dArray2[6] = 1.2f;
        dArray2[7] = 5.0;
        dArray2[8] = 0.92;
        dArray2[9] = 8.0;
        dArray2[10] = Math.PI;
        long[] lArray = new long[9];
        long[] lArray2 = f_try = lArray;
        lArray2[0] = 0L;
        lArray2[1] = 0L;
        lArray2[2] = 0L;
        lArray2[3] = 0L;
        lArray2[4] = 0L;
        lArray2[5] = 0L;
        lArray2[6] = 0L;
        lArray2[7] = 0L;
        lArray2[8] = 0L;
        float[] fArray = new float[108];
        float[] fArray2 = f_long = fArray;
        fArray2[0] = 0.0f;
        fArray2[1] = 0.0f;
        fArray2[2] = 0.0f;
        fArray2[3] = 0.0f;
        fArray2[4] = 0.0f;
        fArray2[5] = 0.0f;
        fArray2[6] = 4.2f;
        fArray2[7] = 12.0f;
        fArray2[8] = 7.2f;
        fArray2[9] = 17.0f;
        fArray2[10] = 3.6f;
        fArray2[11] = 8.5f;
        fArray2[12] = 4.0f;
        fArray2[13] = 9.0f;
        fArray2[14] = 0.0f;
        fArray2[15] = 1.0E-4f;
        fArray2[16] = 1.0E-4f;
        fArray2[17] = 0.35f;
        fArray2[18] = 0.0f;
        fArray2[19] = 96.0f;
        fArray2[20] = 0.0f;
        fArray2[21] = 1.0f;
        fArray2[22] = 0.82f;
        fArray2[23] = 0.7f;
        fArray2[24] = 0.22f;
        fArray2[25] = 0.24f;
        fArray2[26] = 0.14f;
        fArray2[27] = 0.2f;
        fArray2[28] = 0.78f;
        fArray2[29] = 0.7f;
        fArray2[30] = 22.0f;
        fArray2[31] = 16.0f;
        fArray2[32] = 46.0f;
        fArray2[33] = 34.0f;
        fArray2[34] = 36.0f;
        fArray2[35] = 26.0f;
        fArray2[36] = 2.35f;
        fArray2[37] = 1.85f;
        fArray2[38] = 0.45f;
        fArray2[39] = 1.65f;
        fArray2[40] = 0.88f;
        fArray2[41] = 0.96f;
        fArray2[42] = 0.92f;
        fArray2[43] = 0.84f;
        fArray2[44] = 1.0f;
        fArray2[45] = 0.04f;
        fArray2[46] = 0.03f;
        fArray2[47] = 2.0f;
        fArray2[48] = 1.0E-4f;
        fArray2[49] = 1.0E-4f;
        fArray2[50] = 0.45f;
        fArray2[51] = 0.0f;
        fArray2[52] = 0.66f;
        fArray2[53] = 0.52f;
        fArray2[54] = 28.0f;
        fArray2[55] = 0.0f;
        fArray2[56] = 1.0f;
        fArray2[57] = 0.24f;
        fArray2[58] = 0.14f;
        fArray2[59] = 0.62f;
        fArray2[60] = 0.45f;
        fArray2[61] = 8.0f;
        fArray2[62] = 5.6f;
        fArray2[63] = 17.0f;
        fArray2[64] = 11.5f;
        fArray2[65] = 13.5f;
        fArray2[66] = 8.8f;
        fArray2[67] = 0.5f;
        fArray2[68] = 1.35f;
        fArray2[69] = 0.45f;
        fArray2[70] = 1.65f;
        fArray2[71] = 0.18f;
        fArray2[72] = 0.82f;
        fArray2[73] = 0.035f;
        fArray2[74] = 0.02f;
        fArray2[75] = 0.45f;
        fArray2[76] = 120.0f;
        fArray2[77] = 0.0f;
        fArray2[78] = 1.0f;
        fArray2[79] = 12.0f;
        fArray2[80] = 16.0f;
        fArray2[81] = 34.0f;
        fArray2[82] = 52.0f;
        fArray2[83] = 6.0f;
        fArray2[84] = 14.0f;
        fArray2[85] = 0.96f;
        fArray2[86] = 0.88f;
        fArray2[87] = 1.0f;
        fArray2[88] = 50.0f;
        fArray2[89] = 0.35f;
        fArray2[90] = 1.8f;
        fArray2[91] = 1.0f;
        fArray2[92] = 0.0f;
        fArray2[93] = 1.0f;
        fArray2[94] = 0.0f;
        fArray2[95] = 1.0f;
        fArray2[96] = 1.0f;
        fArray2[97] = 1.0f;
        fArray2[98] = 0.06f;
        fArray2[99] = 0.0f;
        fArray2[100] = 1.0f;
        fArray2[101] = 1.0E-4f;
        fArray2[102] = 0.0f;
        fArray2[103] = 0.0f;
        fArray2[104] = 0.0f;
        fArray2[105] = 0.0f;
        fArray2[106] = 0.0f;
        fArray2[107] = 0.0f;
        boolean[] blArray = new boolean[15];
        boolean[] blArray2 = f_while = blArray;
        blArray2[0] = false;
        blArray2[1] = false;
        blArray2[2] = true;
        blArray2[3] = false;
        blArray2[4] = true;
        blArray2[5] = false;
        blArray2[6] = true;
        blArray2[7] = true;
        blArray2[8] = false;
        blArray2[9] = false;
        blArray2[10] = true;
        blArray2[11] = false;
        blArray2[12] = true;
        blArray2[13] = false;
        blArray2[14] = false;
    }
}
