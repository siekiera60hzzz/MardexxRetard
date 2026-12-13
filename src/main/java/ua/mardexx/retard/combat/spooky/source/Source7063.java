package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source7063 {
   private static byte[] f_while;
   private static long[] f_static;
   private static float[] f_try;
   private static short[] f_long;
   public Object[] f_super;
   private static double[] f_transient;
   private static boolean[] f_double;

   public void m_super() {
      Long var5 = 0L;
      this.f_super[0] = var5;
      Float var6 = 0.0F;
      this.f_super[1] = var6;
      Float var7 = 0.0F;
      this.f_super[2] = var7;
      Integer var8 = 1;
      this.f_super[3] = var8;
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ 1377354495;
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ 5092885192221805553L;
   }

   public cg m_super(Source7061 var1, ORn var2, cg var3, cg var4, boolean var5, boolean var6, boolean var7, boolean var8) {
      if (var3 != null && var4 != null && var5 && !var6 && !var8) {
         long var10 = System.currentTimeMillis();
         this.m_super(var10, var7);
         float var12 = var4.m_protected();
         float var13 = var4.m_super();
         float var14 = var7 ? 1.45F : 1.0F;

         for (float[] var18 : new float[][]{
            {(Float)((Float)this.f_super[1]) * var14, (Float)((Float)this.f_super[2]) * var14},
            {(Float)((Float)this.f_super[1]) * 0.74F * var14, -(Float)((Float)this.f_super[2]) * 0.92F},
            {-(Float)((Float)this.f_super[1]) * 0.62F, (Float)((Float)this.f_super[2]) * 0.72F * var14},
            {((Integer)((Integer)this.f_super[3])).intValue() * 0.38F, -(Integer)((Integer)this.f_super[3]) * 0.16F},
            {-(Integer)((Integer)this.f_super[3]) * 0.31F, ((Integer)((Integer)this.f_super[3])).intValue() * 0.18F},
            {(Float)((Float)this.f_super[1]) * 1.38F, (Float)((Float)this.f_super[2]) * 0.44F},
            {-(Float)((Float)this.f_super[1]) * 0.92F, -(Float)((Float)this.f_super[2]) * 1.16F}
         }) {
            cg var19 = new cg(var12 + var18[0], OOCJ.m_super(var13 + var18[1], -90.0F, 90.0F));
            if (var1.m_super(var2, var19)) {
               return var19;
            }
         }

         return var4;
      } else {
         return var4;
      }
   }

   private void m_super(long var1, boolean var3) {
      if (var1 >= (Long)((Long)this.f_super[0])) {
         Integer var9 = -(Integer)((Integer)this.f_super[3]);
         this.f_super[3] = var9;
         float var4 = var3 ? 1.0F : 0.0F;
         Float var10 = ((Integer)((Integer)this.f_super[3])).intValue() * Source5771.randomRange(0.36F + var4 * 0.14F, 1.18F + var4 * 0.36F);
         this.f_super[1] = var10;
         Float var11 = (Math.random() > 0.5 ? 1.0F : -1.0F) * Source5771.randomRange(0.12F, 0.44F + var4 * 0.18F);
         this.f_super[2] = var11;
         Long var12 = var1 + (long)Source5771.randomRange(38.0, var3 ? 92.0 : 132.0);
         this.f_super[0] = var12;
      }
   }

   private void m_while() {
      Object[] var1 = this.f_super;
      if (var1 == null) {
         byte[] var2 = f_while;
         Object[] var3 = new Object[4];
         this.f_super = var3;
         Object[] var4 = this.f_super;
         boolean[] var5 = f_double;
         long[] var6 = f_static;
         Long var7 = 0L;
         var4[0] = var7;
         boolean[] var8 = f_double;
         float[] var9 = f_try;
         Float var10 = 0.0F;
         var4[1] = var10;
         byte[] var11 = f_while;
         float[] var12 = f_try;
         Float var13 = 0.0F;
         var4[2] = var13;
         byte[] var14 = f_while;
         boolean[] var15 = f_double;
         Integer var16 = 0;
         var4[3] = var16;
      }
   }

   public Source7063() {
      this.m_while();
      Integer var5 = 1;
      this.f_super[3] = var5;
   }

   static {
      ntfClinit();
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[26];
        short[] sArray2 = f_long = sArray;
        sArray2[0] = 3;
        sArray2[1] = 0;
        sArray2[2] = 1;
        sArray2[3] = 2;
        sArray2[4] = 3;
        sArray2[5] = 1;
        sArray2[6] = 2;
        sArray2[7] = 1;
        sArray2[8] = 2;
        sArray2[9] = 1;
        sArray2[10] = 2;
        sArray2[11] = 3;
        sArray2[12] = 3;
        sArray2[13] = 3;
        sArray2[14] = 3;
        sArray2[15] = 1;
        sArray2[16] = 2;
        sArray2[17] = 1;
        sArray2[18] = 2;
        sArray2[19] = 0;
        sArray2[20] = 3;
        sArray2[21] = 3;
        sArray2[22] = 3;
        sArray2[23] = 1;
        sArray2[24] = 2;
        sArray2[25] = 0;
        byte[] byArray = new byte[16];
        byte[] byArray2 = f_while = byArray;
        byArray2[0] = 7;
        byArray2[1] = 2;
        byArray2[2] = 2;
        byArray2[3] = 2;
        byArray2[4] = 2;
        byArray2[5] = 3;
        byArray2[6] = 2;
        byArray2[7] = 4;
        byArray2[8] = 2;
        byArray2[9] = 5;
        byArray2[10] = 2;
        byArray2[11] = 6;
        byArray2[12] = 2;
        byArray2[13] = 4;
        byArray2[14] = 2;
        byArray2[15] = 3;
        double[] dArray = new double[5];
        double[] dArray2 = f_transient = dArray;
        dArray2[0] = 0.5;
        dArray2[1] = 0.12f;
        dArray2[2] = 38.0;
        dArray2[3] = 92.0;
        dArray2[4] = 132.0;
        long[] lArray = new long[2];
        long[] lArray2 = f_static = lArray;
        lArray2[0] = 0L;
        lArray2[1] = 0L;
        float[] fArray = new float[30];
        float[] fArray2 = f_try = fArray;
        fArray2[0] = 0.0f;
        fArray2[1] = 0.0f;
        fArray2[2] = 1.45f;
        fArray2[3] = 1.0f;
        fArray2[4] = 0.74f;
        fArray2[5] = 0.92f;
        fArray2[6] = 0.62f;
        fArray2[7] = 0.72f;
        fArray2[8] = 0.38f;
        fArray2[9] = 0.16f;
        fArray2[10] = 0.31f;
        fArray2[11] = 0.18f;
        fArray2[12] = 1.38f;
        fArray2[13] = 0.44f;
        fArray2[14] = 0.92f;
        fArray2[15] = 1.16f;
        fArray2[16] = -90.0f;
        fArray2[17] = 90.0f;
        fArray2[18] = 1.0f;
        fArray2[19] = 0.0f;
        fArray2[20] = 0.36f;
        fArray2[21] = 0.14f;
        fArray2[22] = 1.18f;
        fArray2[23] = 0.36f;
        fArray2[24] = 1.0f;
        fArray2[25] = -1.0f;
        fArray2[26] = 0.44f;
        fArray2[27] = 0.18f;
        fArray2[28] = 0.0f;
        fArray2[29] = 0.0f;
        boolean[] blArray = new boolean[24];
        boolean[] blArray2 = f_double = blArray;
        blArray2[0] = true;
        blArray2[1] = true;
        blArray2[2] = false;
        blArray2[3] = false;
        blArray2[4] = true;
        blArray2[5] = true;
        blArray2[6] = false;
        blArray2[7] = true;
        blArray2[8] = false;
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
        blArray2[19] = false;
        blArray2[20] = true;
        blArray2[21] = false;
        blArray2[22] = true;
        blArray2[23] = false;
    }
}
