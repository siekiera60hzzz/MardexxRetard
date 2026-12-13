package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source5755 {
   private static boolean[] f_while;
   private static short[] f_static;
   private static float[] f_try;
   private static double[] f_long;
   public Object[] f_super;
   private static long[] f_transient;
   private static byte[] f_double;

   private void m_transient() {
      Object[] var1 = this.f_super;
      if (var1 == null) {
         byte[] var2 = f_double;
         Object[] var3 = new Object[6];
         this.f_super = var3;
         Object[] var4 = this.f_super;
         boolean[] var5 = f_while;
         long[] var6 = f_transient;
         Long var7 = 0L;
         var4[0] = var7;
         boolean[] var8 = f_while;
         long[] var9 = f_transient;
         Long var10 = 0L;
         var4[1] = var10;
         byte[] var11 = f_double;
         long[] var12 = f_transient;
         Long var13 = 0L;
         var4[2] = var13;
         byte[] var14 = f_double;
         float[] var15 = f_try;
         Float var16 = 0.0F;
         var4[3] = var16;
         byte[] var17 = f_double;
         float[] var18 = f_try;
         Float var19 = 0.0F;
         var4[4] = var19;
         byte[] var20 = f_double;
         float[] var21 = f_try;
         Float var22 = 0.0F;
         var4[5] = var22;
      }
   }

   private float m_super(long var1, boolean var3) {
      if (var1 >= (Long)((Long)this.f_super[1]) && var1 < (Long)((Long)this.f_super[2])) {
         float var4 = OOCJ.m_super((float)(var1 - (Long)((Long)this.f_super[1])) / (float)Math.max(1L, (Long)((Long)this.f_super[2]) - (Long)((Long)this.f_super[1])), 0.0F, 1.0F);
         float var5 = (float)Math.sin(var4 * Math.PI);
         float var6 = var3 ? (Float)((Float)this.f_super[3]) : (Float)((Float)this.f_super[4]);
         return 1.0F + var5 * var6;
      } else {
         return 1.0F;
      }
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ -78925547;
   }

   private void m_super(long var1, float var3, float var4, boolean var5, boolean var6) {
      if (var1 >= (Long)((Long)this.f_super[0]) && var1 >= (Long)((Long)this.f_super[2])) {
         int var8 = var3 > var4 * (var6 ? 2.4F : 4.0F) ? 1 : 0;
         if (var8 != 0 || var5) {
            float var7 = var6 ? 0.62F : (var5 ? 0.48F : 0.24F);
            if (Math.random() > var7) {
               Long var14 = var1 + (long)Source5771.randomRange(85.0, 210.0);
               this.f_super[0] = var14;
            } else {
               Float var15 = Source5771.randomRange(var6 ? 0.26 : 0.16, var5 ? 0.72 : 0.48);
               this.f_super[3] = var15;
               Float var16 = Source5771.randomRange(0.08, var5 ? 0.32 : 0.22);
               this.f_super[4] = var16;
               Float var17 = Source5771.randomRange(0.0, Math.PI * 2);
               this.f_super[5] = var17;
               Long var18 = var1;
               this.f_super[1] = var18;
               Long var19 = var1 + (long)Source5771.randomRange(45.0, 125.0);
               this.f_super[2] = var19;
               Long var20 = var1 + (long)Source5771.randomRange(135.0, 360.0);
               this.f_super[0] = var20;
            }
         }
      }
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
      Float var10 = Source5771.randomRange(0.0, Math.PI * 2);
      this.f_super[5] = var10;
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ -7714123714660288282L;
   }

   public float m_super(float var1, float var2, float var3, boolean var4, boolean var5, boolean var6) {
      long var8 = System.currentTimeMillis();
      this.m_super(var8, var2, var3, var4, var5);
      float var10 = var6 ? 34.0F : 9.0F;
      float var11 = OOCJ.m_super(var2 / var10, 0.0F, 1.0F);
      float var12 = 0.82F + (float)Math.sqrt(var11) * (var6 ? 0.44F : 0.32F);
      float var13 = (float)Math.sin(var8 * (var6 ? 0.028 : 0.021) + ((Float)((Float)this.f_super[5])).floatValue()) * (var6 ? 0.085F : 0.055F);
      float var14 = this.m_super(var8, var6);
      float var7 = var5 ? (var6 ? 1.16F : 1.08F) : 1.0F;
      float var15 = var4 ? (var6 ? 1.08F : 1.04F) : 1.0F;
      return Math.max(var3, var1 * Math.max(0.72F, var12 + var13) * var14 * var7 * var15);
   }

   public Source5755() {
      this.m_transient();
      Float var5 = Source5771.randomRange(0.0, Math.PI * 2);
      this.f_super[5] = var5;
   }

   static {
      ntfClinit();
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[24];
        short[] sArray2 = f_static = sArray;
        sArray2[0] = 5;
        sArray2[1] = 0;
        sArray2[2] = 1;
        sArray2[3] = 2;
        sArray2[4] = 3;
        sArray2[5] = 4;
        sArray2[6] = 5;
        sArray2[7] = 5;
        sArray2[8] = 0;
        sArray2[9] = 2;
        sArray2[10] = 0;
        sArray2[11] = 3;
        sArray2[12] = 4;
        sArray2[13] = 5;
        sArray2[14] = 1;
        sArray2[15] = 2;
        sArray2[16] = 0;
        sArray2[17] = 1;
        sArray2[18] = 2;
        sArray2[19] = 1;
        sArray2[20] = 2;
        sArray2[21] = 1;
        sArray2[22] = 3;
        sArray2[23] = 4;
        byte[] byArray = new byte[5];
        byte[] byArray2 = f_double = byArray;
        byArray2[0] = 6;
        byArray2[1] = 2;
        byArray2[2] = 3;
        byArray2[3] = 4;
        byArray2[4] = 5;
        double[] dArray = new double[22];
        double[] dArray2 = f_long = dArray;
        dArray2[0] = 0.0;
        dArray2[1] = Math.PI * 2;
        dArray2[2] = 0.0;
        dArray2[3] = Math.PI * 2;
        dArray2[4] = 0.028;
        dArray2[5] = 0.021;
        dArray2[6] = 85.0;
        dArray2[7] = 210.0;
        dArray2[8] = 0.26;
        dArray2[9] = 0.16;
        dArray2[10] = 0.72;
        dArray2[11] = 0.48;
        dArray2[12] = 0.08;
        dArray2[13] = 0.32;
        dArray2[14] = 0.22;
        dArray2[15] = 0.0;
        dArray2[16] = Math.PI * 2;
        dArray2[17] = 45.0;
        dArray2[18] = 125.0;
        dArray2[19] = 135.0;
        dArray2[20] = 360.0;
        dArray2[21] = Math.PI;
        long[] lArray = new long[7];
        long[] lArray2 = f_transient = lArray;
        lArray2[0] = 0L;
        lArray2[1] = 0L;
        lArray2[2] = 0L;
        lArray2[3] = 1L;
        lArray2[4] = 0L;
        lArray2[5] = 0L;
        lArray2[6] = 0L;
        float[] fArray = new float[30];
        float[] fArray2 = f_try = fArray;
        fArray2[0] = 0.0f;
        fArray2[1] = 0.0f;
        fArray2[2] = 34.0f;
        fArray2[3] = 9.0f;
        fArray2[4] = 0.0f;
        fArray2[5] = 1.0f;
        fArray2[6] = 0.82f;
        fArray2[7] = 0.44f;
        fArray2[8] = 0.32f;
        fArray2[9] = 0.085f;
        fArray2[10] = 0.055f;
        fArray2[11] = 1.16f;
        fArray2[12] = 1.08f;
        fArray2[13] = 1.0f;
        fArray2[14] = 1.08f;
        fArray2[15] = 1.04f;
        fArray2[16] = 1.0f;
        fArray2[17] = 0.72f;
        fArray2[18] = 2.4f;
        fArray2[19] = 4.0f;
        fArray2[20] = 0.62f;
        fArray2[21] = 0.48f;
        fArray2[22] = 0.24f;
        fArray2[23] = 1.0f;
        fArray2[24] = 0.0f;
        fArray2[25] = 1.0f;
        fArray2[26] = 1.0f;
        fArray2[27] = 0.0f;
        fArray2[28] = 0.0f;
        fArray2[29] = 0.0f;
        boolean[] blArray = new boolean[4];
        boolean[] blArray2 = f_while = blArray;
        blArray2[0] = true;
        blArray2[1] = false;
        blArray2[2] = false;
        blArray2[3] = true;
    }
}
