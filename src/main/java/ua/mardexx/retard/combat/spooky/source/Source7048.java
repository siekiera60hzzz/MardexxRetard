package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source7048 {
   public Object[] f_super;
   private static float[] f_while;
   private static byte[] f_static;
   private static short[] f_try;
   private static double[] f_long;
   private static boolean[] f_transient;
   private static long[] f_double;

   public Source7077 m_super(Source7069 var1, boolean var2, boolean var3, boolean var4, long var5) {
      long var8 = System.currentTimeMillis();
      int var7 = var5 >= 500L && var4 ? 1 : 0;
      if (var7 != 0 || var1.m_protected()) {
         Boolean var19 = false;
         this.f_super[11] = var19;
         Boolean var20 = false;
         this.f_super[10] = var20;
      }

      if (var8 >= (Long)((Long)this.f_super[2])) {
         Boolean var21 = false;
         this.f_super[11] = var21;
         Boolean var22 = false;
         this.f_super[10] = var22;
      }

      if (!(Boolean)((Boolean)this.f_super[11]) && var8 >= (Long)((Long)this.f_super[0]) && this.m_while(var1, var2, var3, var4, var5)) {
         this.m_super(var8, var1, var2, var4);
      }

      if (!(Boolean)((Boolean)this.f_super[11])) {
         return Source7077.m_while();
      }

      float var11 = OOCJ.m_super((float)(var8 - (Long)((Long)this.f_super[1])) / (float)Math.max(1L, (Long)((Long)this.f_super[2]) - (Long)((Long)this.f_super[1])), 0.0F, 1.0F);
      float var12 = (float)Math.pow(Math.max(0.0F, 1.0F - var11), 0.54F);
      float var13 = 0.16F + var12 * 0.96F;
      float var14 = ((Boolean)this.f_super[10]) ? Math.max(0.74F, (float)Math.sin(var11 * Math.PI)) : 0.0F;
      return new Source7077(
         true,
         OOCJ.m_const(var13, 1.0F, (Float)((Float)this.f_super[4])),
         OOCJ.m_const(var13, 1.0F, (Float)((Float)this.f_super[5])),
         OOCJ.m_const(var13, 0.72F, 1.22F),
         (Float)((Float)this.f_super[6]),
         (Float)((Float)this.f_super[7]),
         (Float)((Float)this.f_super[8]) * var14,
         (Float)((Float)this.f_super[9]) * var14,
         (Boolean)((Boolean)this.f_super[10]) && var14 > 0.08F
      );
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ -1979990272;
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ -1930735274467471221L;
   }

   private void m_super(long var1, Source7069 var3, boolean var4, boolean var5) {
      float var6 = var3.m_interface();
      int var7 = !var3.m_const() && !(var6 >= 14.0F) && (var3.m_static() || !(var6 >= 8.0F)) ? 0 : 1;
      Float var14 = Source5771.randomRange(var7 != 0 ? 1.48 : 1.24, var7 != 0 ? 2.36 : 1.82);
      this.f_super[4] = var14;
      Float var15 = Source5771.randomRange(var5 && var4 ? 1.12 : 1.02, var7 != 0 ? 1.46 : 1.28);
      this.f_super[5] = var15;
      Float var16 = Source5771.randomRange(var7 != 0 ? 0.52 : 0.38, var7 != 0 ? 0.86 : 0.68);
      this.f_super[6] = var16;
      Float var17 = Source5771.randomRange(0.24, var7 != 0 ? 0.52 : 0.42);
      this.f_super[7] = var17;
      Boolean var18 = var3.m_const() && var6 <= 12.0F || var3.m_static() && var6 <= 5.6F || Math.random() < 0.18;
      this.f_super[10] = var18;
      if ((Boolean)((Boolean)this.f_super[10])) {
         float var9 = Math.random() > 0.5 ? 1.0F : -1.0F;
         Float var19 = var9 * Source5771.randomRange(var7 != 0 ? 2.2 : 1.25, var7 != 0 ? 5.4 : 3.6);
         this.f_super[8] = var19;
         Float var20 = Source5771.randomRange(var7 != 0 ? -1.75 : -0.95, var7 != 0 ? 1.75 : 0.95);
         this.f_super[9] = var20;
         Float var21 = Math.max((Float)((Float)this.f_super[4]), Source5771.randomRange(1.74, 2.42));
         this.f_super[4] = var21;
         Float var22 = Math.max((Float)((Float)this.f_super[5]), Source5771.randomRange(1.18, 1.52));
         this.f_super[5] = var22;
         Float var23 = Math.max((Float)((Float)this.f_super[6]), Source5771.randomRange(0.62, 0.9));
         this.f_super[6] = var23;
         Float var24 = Math.max((Float)((Float)this.f_super[7]), Source5771.randomRange(0.34, 0.58));
         this.f_super[7] = var24;
      } else {
         Float var25 = 0.0F;
         this.f_super[8] = var25;
         Float var26 = 0.0F;
         this.f_super[9] = var26;
      }

      Long var27 = var1;
      this.f_super[1] = var27;
      Long var28 = var1 + (long)Source5771.randomRange(((Boolean)this.f_super[10]) ? 120.0 : 72.0, ((Boolean)this.f_super[10]) ? 230.0 : (var7 != 0 ? 150.0 : 126.0));
      this.f_super[2] = var28;
      Long var29 = var1 + (long)Source5771.randomRange(((Boolean)this.f_super[10]) ? 260.0 : 340.0, ((Boolean)this.f_super[10]) ? 760.0 : (var7 != 0 ? 880.0 : 1120.0));
      this.f_super[0] = var29;
      Float var30 = Source5771.randomRange(4.8, var7 != 0 ? 12.5 : 9.8);
      this.f_super[3] = var30;
      Boolean var31 = true;
      this.f_super[11] = var31;
   }

   public void m_super() {
      Long var5 = 0L;
      this.f_super[0] = var5;
      Long var6 = 0L;
      this.f_super[1] = var6;
      Long var7 = 0L;
      this.f_super[2] = var7;
      Float var8 = Source5771.randomRange(8.5, 14.5);
      this.f_super[3] = var8;
      Float var9 = 1.0F;
      this.f_super[4] = var9;
      Float var10 = 1.0F;
      this.f_super[5] = var10;
      Float var11 = 0.55F;
      this.f_super[6] = var11;
      Float var12 = 0.42F;
      this.f_super[7] = var12;
      Float var13 = 0.0F;
      this.f_super[8] = var13;
      Float var14 = 0.0F;
      this.f_super[9] = var14;
      Boolean var15 = false;
      this.f_super[10] = var15;
      Boolean var16 = false;
      this.f_super[11] = var16;
   }

   private boolean m_while(Source7069 var1, boolean var2, boolean var3, boolean var4, long var5) {
      if (!var1.m_protected() && (!var4 || var5 < 500L)) {
         if (var3) {
            int var11 = var5 >= 18L && var5 <= 98L ? 1 : 0;
            return var11 != 0 && (var1.m_interface() >= 2.2F || var1.m_super() >= 1.1F || !var1.m_static()) && Math.random() < 0.38;
         }

         if (var1.m_const() && var5 >= 32L) {
            return Math.random() < 0.24;
         }

         if (var1.m_static() && var1.m_interface() < (Float)((Float)this.f_super[3]) && var1.m_super() < 3.2F) {
            return var1.m_interface() <= 4.8F && var5 >= 70L && Math.random() < 0.18;
         }

         float var7 = var1.m_static() ? (Float)((Float)this.f_super[3]) * 0.86F : Math.max(4.4F, (Float)((Float)this.f_super[3]) * 0.58F);
         int var8 = var1.m_interface() >= var7 ? 1 : 0;
         int var9 = !var1.m_static() && var1.m_interface() >= 4.8F ? 1 : 0;
         int var10 = !var4 || !var2 || !(var1.m_interface() >= 3.4F) && !(var1.m_super() >= 1.8F) ? 0 : 1;
         return var8 != 0 || var9 != 0 || var10 != 0;
      } else {
         return false;
      }
   }

   private void m_while() {
      Object[] var1 = this.f_super;
      if (var1 == null) {
         byte[] var2 = f_static;
         Object[] var3 = new Object[12];
         this.f_super = var3;
         Object[] var4 = this.f_super;
         boolean[] var5 = f_transient;
         long[] var6 = f_double;
         Long var7 = 0L;
         var4[0] = var7;
         boolean[] var8 = f_transient;
         long[] var9 = f_double;
         Long var10 = 0L;
         var4[1] = var10;
         byte[] var11 = f_static;
         long[] var12 = f_double;
         Long var13 = 0L;
         var4[2] = var13;
         byte[] var14 = f_static;
         float[] var15 = f_while;
         Float var16 = 0.0F;
         var4[3] = var16;
         byte[] var17 = f_static;
         float[] var18 = f_while;
         Float var19 = 0.0F;
         var4[4] = var19;
         byte[] var20 = f_static;
         float[] var21 = f_while;
         Float var22 = 0.0F;
         var4[5] = var22;
         byte[] var23 = f_static;
         float[] var24 = f_while;
         Float var25 = 0.0F;
         var4[6] = var25;
         byte[] var26 = f_static;
         float[] var27 = f_while;
         Float var28 = 0.0F;
         var4[7] = var28;
         byte[] var29 = f_static;
         float[] var30 = f_while;
         Float var31 = 0.0F;
         var4[8] = var31;
         byte[] var32 = f_static;
         float[] var33 = f_while;
         Float var34 = 0.0F;
         var4[9] = var34;
         byte[] var35 = f_static;
         boolean[] var36 = f_transient;
         Boolean var37 = false;
         var4[10] = var37;
         byte[] var38 = f_static;
         boolean[] var39 = f_transient;
         Boolean var40 = false;
         var4[11] = var40;
      }
   }

   public Source7048() {
      this.m_while();
      Float var5 = 11.0F;
      this.f_super[3] = var5;
      Float var6 = 1.0F;
      this.f_super[4] = var6;
      Float var7 = 1.0F;
      this.f_super[5] = var7;
      Float var8 = 0.55F;
      this.f_super[6] = var8;
      Float var9 = 0.42F;
      this.f_super[7] = var9;
   }

   static {
      ntfClinit();
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[66];
        short[] sArray2 = f_try = sArray;
        sArray2[0] = 3;
        sArray2[1] = 4;
        sArray2[2] = 5;
        sArray2[3] = 6;
        sArray2[4] = 7;
        sArray2[5] = 0;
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
        sArray2[17] = 11;
        sArray2[18] = 10;
        sArray2[19] = 2;
        sArray2[20] = 11;
        sArray2[21] = 10;
        sArray2[22] = 11;
        sArray2[23] = 0;
        sArray2[24] = 11;
        sArray2[25] = 1;
        sArray2[26] = 2;
        sArray2[27] = 1;
        sArray2[28] = 10;
        sArray2[29] = 4;
        sArray2[30] = 5;
        sArray2[31] = 6;
        sArray2[32] = 7;
        sArray2[33] = 8;
        sArray2[34] = 9;
        sArray2[35] = 10;
        sArray2[36] = 3;
        sArray2[37] = 3;
        sArray2[38] = 3;
        sArray2[39] = 4;
        sArray2[40] = 5;
        sArray2[41] = 6;
        sArray2[42] = 7;
        sArray2[43] = 10;
        sArray2[44] = 10;
        sArray2[45] = 8;
        sArray2[46] = 9;
        sArray2[47] = 4;
        sArray2[48] = 4;
        sArray2[49] = 5;
        sArray2[50] = 5;
        sArray2[51] = 6;
        sArray2[52] = 6;
        sArray2[53] = 7;
        sArray2[54] = 7;
        sArray2[55] = 8;
        sArray2[56] = 9;
        sArray2[57] = 1;
        sArray2[58] = 10;
        sArray2[59] = 10;
        sArray2[60] = 2;
        sArray2[61] = 10;
        sArray2[62] = 10;
        sArray2[63] = 0;
        sArray2[64] = 3;
        sArray2[65] = 11;
        byte[] byArray = new byte[11];
        byte[] byArray2 = f_static = byArray;
        byArray2[0] = 12;
        byArray2[1] = 2;
        byArray2[2] = 3;
        byArray2[3] = 4;
        byArray2[4] = 5;
        byArray2[5] = 6;
        byArray2[6] = 7;
        byArray2[7] = 8;
        byArray2[8] = 9;
        byArray2[9] = 10;
        byArray2[10] = 11;
        double[] dArray = new double[53];
        double[] dArray2 = f_long = dArray;
        dArray2[0] = 8.5;
        dArray2[1] = 14.5;
        dArray2[2] = 0.54f;
        dArray2[3] = Math.PI;
        dArray2[4] = 0.38;
        dArray2[5] = 0.24;
        dArray2[6] = 0.18;
        dArray2[7] = 1.48;
        dArray2[8] = 1.24;
        dArray2[9] = 2.36;
        dArray2[10] = 1.82;
        dArray2[11] = 1.12;
        dArray2[12] = 1.02;
        dArray2[13] = 1.46;
        dArray2[14] = 1.28;
        dArray2[15] = 0.52;
        dArray2[16] = 0.38;
        dArray2[17] = 0.86;
        dArray2[18] = 0.68;
        dArray2[19] = 0.24;
        dArray2[20] = 0.52;
        dArray2[21] = 0.42;
        dArray2[22] = 0.18;
        dArray2[23] = 0.5;
        dArray2[24] = 2.2;
        dArray2[25] = 1.25;
        dArray2[26] = 5.4;
        dArray2[27] = 3.6;
        dArray2[28] = -1.75;
        dArray2[29] = -0.95;
        dArray2[30] = 1.75;
        dArray2[31] = 0.95;
        dArray2[32] = 1.74;
        dArray2[33] = 2.42;
        dArray2[34] = 1.18;
        dArray2[35] = 1.52;
        dArray2[36] = 0.62;
        dArray2[37] = 0.9;
        dArray2[38] = 0.34;
        dArray2[39] = 0.58;
        dArray2[40] = 120.0;
        dArray2[41] = 72.0;
        dArray2[42] = 230.0;
        dArray2[43] = 150.0;
        dArray2[44] = 126.0;
        dArray2[45] = 260.0;
        dArray2[46] = 340.0;
        dArray2[47] = 760.0;
        dArray2[48] = 880.0;
        dArray2[49] = 1120.0;
        dArray2[50] = 4.8;
        dArray2[51] = 12.5;
        dArray2[52] = 9.8;
        float[] fArray = new float[49];
        float[] fArray2 = f_while = fArray;
        fArray2[0] = 11.0f;
        fArray2[1] = 1.0f;
        fArray2[2] = 1.0f;
        fArray2[3] = 0.55f;
        fArray2[4] = 0.42f;
        fArray2[5] = 1.0f;
        fArray2[6] = 1.0f;
        fArray2[7] = 0.55f;
        fArray2[8] = 0.42f;
        fArray2[9] = 0.0f;
        fArray2[10] = 0.0f;
        fArray2[11] = 0.0f;
        fArray2[12] = 1.0f;
        fArray2[13] = 0.0f;
        fArray2[14] = 1.0f;
        fArray2[15] = 0.16f;
        fArray2[16] = 0.96f;
        fArray2[17] = 0.74f;
        fArray2[18] = 0.0f;
        fArray2[19] = 1.0f;
        fArray2[20] = 1.0f;
        fArray2[21] = 0.72f;
        fArray2[22] = 1.22f;
        fArray2[23] = 0.08f;
        fArray2[24] = 2.2f;
        fArray2[25] = 1.1f;
        fArray2[26] = 3.2f;
        fArray2[27] = 4.8f;
        fArray2[28] = 0.86f;
        fArray2[29] = 4.4f;
        fArray2[30] = 0.58f;
        fArray2[31] = 4.8f;
        fArray2[32] = 3.4f;
        fArray2[33] = 1.8f;
        fArray2[34] = 14.0f;
        fArray2[35] = 8.0f;
        fArray2[36] = 12.0f;
        fArray2[37] = 5.6f;
        fArray2[38] = 1.0f;
        fArray2[39] = -1.0f;
        fArray2[40] = 0.0f;
        fArray2[41] = 0.0f;
        fArray2[42] = 0.0f;
        fArray2[43] = 0.0f;
        fArray2[44] = 0.0f;
        fArray2[45] = 0.0f;
        fArray2[46] = 0.0f;
        fArray2[47] = 0.0f;
        fArray2[48] = 0.0f;
        long[] lArray = new long[13];
        long[] lArray2 = f_double = lArray;
        lArray2[0] = 0L;
        lArray2[1] = 0L;
        lArray2[2] = 0L;
        lArray2[3] = 500L;
        lArray2[4] = 1L;
        lArray2[5] = 500L;
        lArray2[6] = 18L;
        lArray2[7] = 98L;
        lArray2[8] = 32L;
        lArray2[9] = 70L;
        lArray2[10] = 0L;
        lArray2[11] = 0L;
        lArray2[12] = 0L;
        boolean[] blArray = new boolean[37];
        boolean[] blArray2 = f_transient = blArray;
        blArray2[0] = false;
        blArray2[1] = false;
        blArray2[2] = true;
        blArray2[3] = false;
        blArray2[4] = false;
        blArray2[5] = false;
        blArray2[6] = false;
        blArray2[7] = false;
        blArray2[8] = true;
        blArray2[9] = true;
        blArray2[10] = false;
        blArray2[11] = false;
        blArray2[12] = true;
        blArray2[13] = false;
        blArray2[14] = true;
        blArray2[15] = false;
        blArray2[16] = true;
        blArray2[17] = false;
        blArray2[18] = true;
        blArray2[19] = false;
        blArray2[20] = true;
        blArray2[21] = false;
        blArray2[22] = true;
        blArray2[23] = false;
        blArray2[24] = true;
        blArray2[25] = false;
        blArray2[26] = true;
        blArray2[27] = false;
        blArray2[28] = true;
        blArray2[29] = false;
        blArray2[30] = true;
        blArray2[31] = false;
        blArray2[32] = true;
        blArray2[33] = false;
        blArray2[34] = true;
        blArray2[35] = false;
        blArray2[36] = false;
    }
}
