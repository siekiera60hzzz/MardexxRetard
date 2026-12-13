package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source707a {
   private static short[] f_while;
   private static long[] f_static;
   public Object[] f_super;
   private static byte[] f_try;
   private static boolean[] f_long;
   private static double[] f_transient;
   private static float[] f_double;

   private void m_double() {
      Object[] var1 = this.f_super;
      if (var1 == null) {
         byte[] var2 = f_try;
         Object[] var3 = new Object[4];
         this.f_super = var3;
         Object[] var4 = this.f_super;
         boolean[] var5 = f_long;
         long[] var6 = f_static;
         Long var7 = 0L;
         var4[0] = var7;
         boolean[] var8 = f_long;
         long[] var9 = f_static;
         Long var10 = 0L;
         var4[1] = var10;
         byte[] var11 = f_try;
         long[] var12 = f_static;
         Long var13 = 0L;
         var4[2] = var13;
         byte[] var14 = f_try;
         float[] var15 = f_double;
         Float var16 = 0.0F;
         var4[3] = var16;
      }
   }

   private void m_super(long var1, Source7069 var3, boolean var4) {
      if (var1 >= (Long)((Long)this.f_super[0])) {
         Float var13 = Source5771.randomRange(0.74, var4 ? 1.28 : 1.08);
         this.f_super[3] = var13;
         if (!var3.m_protected() && var3.m_super() < 3.0F) {
            double var5 = Math.random();
            double var7 = var3.m_static() ? 0.46 : 0.24;
            if (var5 < var7) {
               Long var14 = var1 + (long)Source5771.randomRange(45.0, 115.0);
               this.f_super[1] = var14;
            }
         }

         if (var3.m_const() || var3.m_super() > 2.4F) {
            double var17 = Math.random();
            double var18 = var4 ? 0.42 : 0.2;
            if (var17 < var18) {
               Long var15 = var1 + (long)Source5771.randomRange(55.0, 125.0);
               this.f_super[2] = var15;
            }
         }

         Long var16 = var1 + (long)Source5771.randomRange(var4 ? 70.0 : 115.0, var4 ? 180.0 : 310.0);
         this.f_super[0] = var16;
      }
   }

   public Source574f m_super(Source7069 var1, float var2, float var3, float var4, boolean var5) {
      if (var1.m_long()) {
         return new Source574f(var4, 0.0F);
      }

      long var6 = System.currentTimeMillis();
      this.m_super(var6, var1, var5);
      float var8 = var2;
      float var9 = var3;
      if (var1.m_static() && !var1.m_const() && !var1.m_protected()) {
         float var10 = OOCJ.m_super(var1.m_super() / 2.8F, 0.16F, 0.72F);
         var8 = Math.min(var8, Math.max(var4, var1.m_super() * var10 + var4 * 0.65F));
         var9 *= OOCJ.m_super(var10, 0.18F, 0.58F);
      }

      if (var6 < (Long)((Long)this.f_super[1]) && !var1.m_protected()) {
         var8 = Math.min(var8, var4 * Source5771.randomRange(0.7, 1.35));
         var9 *= 0.18F;
      }

      if (var6 < (Long)((Long)this.f_super[2]) || var1.m_protected()) {
         float var11 = var1.m_protected() ? Source5771.randomRange(0.72, 0.92) : Source5771.randomRange(0.42, 0.66);
         var8 = Math.max(var8, var1.m_super() * var11);
         var9 = Math.max(var9, var1.m_protected() ? Source5771.randomRange(0.72, 0.94) : Source5771.randomRange(0.48, 0.72));
      }

      return new Source574f(Math.max(var4, var8 * (Float)((Float)this.f_super[3])), OOCJ.m_super(var9, 0.0F, 1.0F));
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ -1545812421;
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ -6176795750184447511L;
   }

   public void m_super() {
      Long var5 = 0L;
      this.f_super[0] = var5;
      Long var6 = 0L;
      this.f_super[1] = var6;
      Long var7 = 0L;
      this.f_super[2] = var7;
      Float var8 = 1.0F;
      this.f_super[3] = var8;
   }

   public Source707a() {
      this.m_double();
      Float var5 = 1.0F;
      this.f_super[3] = var5;
   }

   static {
      ntfClinit();
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[13];
        short[] sArray2 = f_while = sArray;
        sArray2[0] = 3;
        sArray2[1] = 0;
        sArray2[2] = 1;
        sArray2[3] = 2;
        sArray2[4] = 3;
        sArray2[5] = 1;
        sArray2[6] = 2;
        sArray2[7] = 3;
        sArray2[8] = 0;
        sArray2[9] = 3;
        sArray2[10] = 1;
        sArray2[11] = 2;
        sArray2[12] = 0;
        byte[] byArray = new byte[3];
        byte[] byArray2 = f_try = byArray;
        byArray2[0] = 4;
        byArray2[1] = 2;
        byArray2[2] = 3;
        double[] dArray = new double[25];
        double[] dArray2 = f_transient = dArray;
        dArray2[0] = 0.7;
        dArray2[1] = 1.35;
        dArray2[2] = 0.72;
        dArray2[3] = 0.92;
        dArray2[4] = 0.42;
        dArray2[5] = 0.66;
        dArray2[6] = 0.72;
        dArray2[7] = 0.94;
        dArray2[8] = 0.48;
        dArray2[9] = 0.72;
        dArray2[10] = 0.74;
        dArray2[11] = 1.28;
        dArray2[12] = 1.08;
        dArray2[13] = 0.46;
        dArray2[14] = 0.24;
        dArray2[15] = 45.0;
        dArray2[16] = 115.0;
        dArray2[17] = 0.42;
        dArray2[18] = 0.2;
        dArray2[19] = 55.0;
        dArray2[20] = 125.0;
        dArray2[21] = 70.0;
        dArray2[22] = 115.0;
        dArray2[23] = 180.0;
        dArray2[24] = 310.0;
        float[] fArray = new float[15];
        float[] fArray2 = f_double = fArray;
        fArray2[0] = 1.0f;
        fArray2[1] = 1.0f;
        fArray2[2] = 0.0f;
        fArray2[3] = 2.8f;
        fArray2[4] = 0.16f;
        fArray2[5] = 0.72f;
        fArray2[6] = 0.65f;
        fArray2[7] = 0.18f;
        fArray2[8] = 0.58f;
        fArray2[9] = 0.18f;
        fArray2[10] = 0.0f;
        fArray2[11] = 1.0f;
        fArray2[12] = 3.0f;
        fArray2[13] = 2.4f;
        fArray2[14] = 0.0f;
        long[] lArray = new long[6];
        long[] lArray2 = f_static = lArray;
        lArray2[0] = 0L;
        lArray2[1] = 0L;
        lArray2[2] = 0L;
        lArray2[3] = 0L;
        lArray2[4] = 0L;
        lArray2[5] = 0L;
        boolean[] blArray = new boolean[2];
        boolean[] blArray2 = f_long = blArray;
        blArray2[0] = false;
        blArray2[1] = true;
    }
}
