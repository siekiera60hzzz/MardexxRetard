package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;

public class Source5759 {
   public Object[] f_super;
   private static short[] f_while;
   private static long[] f_static;
   private static double[] f_try;
   private static float[] f_long;
   private static byte[] f_transient;
   private static boolean[] f_double;

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ -1921216546;
   }

   public void m_super() {
      Long var5 = 0L;
      this.f_super[0] = var5;
      Long var6 = 0L;
      this.f_super[1] = var6;
      Float var7 = 1.0F;
      this.f_super[2] = var7;
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ -2527788298772048467L;
   }

   public Source5754 m_super(float var1, float var2, float var3, boolean var4, boolean var5, boolean var6) {
      long var7 = System.currentTimeMillis();
      this.m_super(var7, var2, var3, var4, var5, var6);
      return var7 >= ((Long)this.f_super[0]) ? new Source5754(var1, false) : new Source5754(var1 * (Float)((Float)this.f_super[2]), true);
   }

   private void m_super(long var1, float var3, float var4, boolean var5, boolean var6, boolean var7) {
      if (var1 >= (Long)((Long)this.f_super[0])) {
         if (var1 >= (Long)((Long)this.f_super[1]) && !(var3 <= var4 * 3.0F)) {
            float var8 = this.m_while(var5, var6, var7, var3);
            if (Math.random() > var8) {
               Long var13 = var1 + (long)Source5771.randomRange(45.0, var6 ? 135.0 : 95.0);
               this.f_super[1] = var13;
            } else {
               Float var14 = this.m_super(var5, var6, var7, var3);
               this.f_super[2] = var14;
               Long var15 = var1 + (long)Source5771.randomRange(var7 ? 42.0 : 58.0, var7 ? 92.0 : 148.0);
               this.f_super[0] = var15;
               Long var16 = var1 + (long)Source5771.randomRange(var5 ? 95.0 : 145.0, var6 ? 360.0 : 280.0);
               this.f_super[1] = var16;
            }
         }
      }
   }

   private float m_super(boolean var1, boolean var2, boolean var3, float var4) {
      float var5 = var3 ? 1.48F : (var2 ? 1.34F : 1.38F);
      float var6 = var3 ? 2.2F : (!var1 && !(var4 >= 9.0F) ? 2.04F : 2.2F);
      double var7 = Source5771.randomRange(var5, var6) + Math.random() * 9.7137E-4;
      return (float)var7;
   }

   private void m_while() {
      Object[] var1 = this.f_super;
      if (var1 == null) {
         byte[] var2 = f_transient;
         Object[] var3 = new Object[3];
         this.f_super = var3;
         Object[] var4 = this.f_super;
         boolean[] var5 = f_double;
         long[] var6 = f_static;
         Long var7 = 0L;
         var4[0] = var7;
         boolean[] var8 = f_double;
         long[] var9 = f_static;
         Long var10 = 0L;
         var4[1] = var10;
         byte[] var11 = f_transient;
         float[] var12 = f_long;
         Float var13 = 0.0F;
         var4[2] = var13;
      }
   }

   private float m_while(boolean var1, boolean var2, boolean var3, float var4) {
      float var5 = var3 ? 0.72F : (var1 ? 0.58F : 0.38F);
      if (var2) {
         var5 += 0.2F;
      }

      if (var4 >= 7.0F) {
         var5 += 0.1F;
      }

      return Math.min(var5, 0.86F);
   }

   public Source5759() {
      this.m_while();
      Float var5 = 1.0F;
      this.f_super[2] = var5;
   }

   static {
      ntfClinit();
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[12];
        short[] sArray2 = f_while = sArray;
        sArray2[0] = 2;
        sArray2[1] = 0;
        sArray2[2] = 1;
        sArray2[3] = 2;
        sArray2[4] = 0;
        sArray2[5] = 2;
        sArray2[6] = 0;
        sArray2[7] = 1;
        sArray2[8] = 1;
        sArray2[9] = 2;
        sArray2[10] = 0;
        sArray2[11] = 1;
        byte[] byArray = new byte[2];
        byte[] byArray2 = f_transient = byArray;
        byArray2[0] = 3;
        byArray2[1] = 2;
        double[] dArray = new double[12];
        double[] dArray2 = f_try = dArray;
        dArray2[0] = 45.0;
        dArray2[1] = 135.0;
        dArray2[2] = 95.0;
        dArray2[3] = 42.0;
        dArray2[4] = 58.0;
        dArray2[5] = 92.0;
        dArray2[6] = 148.0;
        dArray2[7] = 95.0;
        dArray2[8] = 145.0;
        dArray2[9] = 360.0;
        dArray2[10] = 280.0;
        dArray2[11] = 9.7137E-4;
        float[] fArray = new float[18];
        float[] fArray2 = f_long = fArray;
        fArray2[0] = 1.0f;
        fArray2[1] = 1.0f;
        fArray2[2] = 3.0f;
        fArray2[3] = 0.72f;
        fArray2[4] = 0.58f;
        fArray2[5] = 0.38f;
        fArray2[6] = 0.2f;
        fArray2[7] = 7.0f;
        fArray2[8] = 0.1f;
        fArray2[9] = 0.86f;
        fArray2[10] = 1.48f;
        fArray2[11] = 1.34f;
        fArray2[12] = 1.38f;
        fArray2[13] = 2.2f;
        fArray2[14] = 9.0f;
        fArray2[15] = 2.2f;
        fArray2[16] = 2.04f;
        fArray2[17] = 0.0f;
        long[] lArray = new long[4];
        long[] lArray2 = f_static = lArray;
        lArray2[0] = 0L;
        lArray2[1] = 0L;
        lArray2[2] = 0L;
        lArray2[3] = 0L;
        boolean[] blArray = new boolean[4];
        boolean[] blArray2 = f_double = blArray;
        blArray2[0] = false;
        blArray2[1] = true;
        blArray2[2] = false;
        blArray2[3] = true;
    }
}
