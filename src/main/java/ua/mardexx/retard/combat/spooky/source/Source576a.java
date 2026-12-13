package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;

import java.util.SplittableRandom;
import java.util.concurrent.ThreadLocalRandom;

public class Source576a {
   private static long[] f_while;
   public Object[] f_super;
   private static boolean[] f_static;
   private static float[] f_try;
   private static byte[] f_long;
   private static double[] f_transient;
   private static short[] f_double;

   private SplittableRandom m_protected() {
      long var1 = System.nanoTime() ^ ThreadLocalRandom.current().nextLong() ^ (long)System.identityHashCode(this) << 32;
      return new SplittableRandom(this.m_super(var1));
   }

   private void m_transient() {
      Object[] var1 = this.f_super;
      if (var1 == null) {
         byte[] var2 = f_long;
         Object[] var3 = new Object[3];
         this.f_super = var3;
         Object[] var4 = this.f_super;
         boolean[] var5 = f_static;
         float[] var6 = f_try;
         Float var7 = 0.0F;
         var4[1] = var7;
         byte[] var8 = f_long;
         float[] var9 = f_try;
         Float var10 = 0.0F;
         var4[2] = var10;
      }
   }

   public int m_super(int var1, int var2) {
      return var2 <= var1 ? var1 : ((SplittableRandom)((SplittableRandom)this.f_super[0])).nextInt(var1, var2 + 1);
   }

   public void m_super() {
      SplittableRandom var5 = this.m_protected();
      this.f_super[0] = var5;
      Float var6 = 0.0F;
      this.f_super[1] = var6;
      Float var7 = 0.0F;
      this.f_super[2] = var7;
   }

   public boolean m_super(float var1) {
      return ((SplittableRandom)((SplittableRandom)this.f_super[0])).nextDouble() < Math.max(0.0F, Math.min(1.0F, var1));
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ 206117651;
   }

   public float m_super(float var1, float var2) {
      return var2 <= var1 ? var1 : var1 + (var2 - var1) * (float)((SplittableRandom)((SplittableRandom)this.f_super[0])).nextDouble();
   }

   public float m_super(boolean var1, float var2) {
      float var3 = var1 ? (Float)((Float)this.f_super[1]) : (Float)((Float)this.f_super[2]);
      float var4 = var3 * this.m_super(0.52F, 0.76F) + this.m_while(-var2, var2) * this.m_super(0.24F, 0.48F);
      var4 = Math.max(-var2, Math.min(var2, var4));
      if (var1) {
         Float var9 = var4;
         this.f_super[1] = var9;
      } else {
         Float var10 = var4;
         this.f_super[2] = var10;
      }

      return var4;
   }

   private long m_super(long var1) {
      var1 ^= var1 >>> 33;
      var1 *= -49064778989728563L;
      var1 ^= var1 >>> 33;
      var1 *= -4265267296055464877L;
      return var1 ^ var1 >>> 33;
   }

   public float m_while(float var1, float var2) {
      if (var2 <= var1) {
         return var1;
      }

      double var3 = (((SplittableRandom)((SplittableRandom)this.f_super[0])).nextDouble() + ((SplittableRandom)((SplittableRandom)this.f_super[0])).nextDouble()) * 0.5;
      return var1 + (var2 - var1) * (float)var3;
   }

   private static long m_while(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ -718298288625703730L;
   }

   public int m_while() {
      return ((SplittableRandom)((SplittableRandom)this.f_super[0])).nextBoolean() ? 1 : -1;
   }

   public Source576a() {
      this.m_transient();
      SplittableRandom var5 = this.m_protected();
      this.f_super[0] = var5;
   }

   static {
      ntfClinit();
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[14];
        short[] sArray2 = f_double = sArray;
        sArray2[0] = 0;
        sArray2[1] = 0;
        sArray2[2] = 1;
        sArray2[3] = 2;
        sArray2[4] = 0;
        sArray2[5] = 0;
        sArray2[6] = 0;
        sArray2[7] = 0;
        sArray2[8] = 0;
        sArray2[9] = 0;
        sArray2[10] = 1;
        sArray2[11] = 2;
        sArray2[12] = 1;
        sArray2[13] = 2;
        byte[] byArray = new byte[7];
        byte[] byArray2 = f_long = byArray;
        byArray2[0] = -1;
        byArray2[1] = 32;
        byArray2[2] = 33;
        byArray2[3] = 33;
        byArray2[4] = 33;
        byArray2[5] = 3;
        byArray2[6] = 2;
        double[] dArray = new double[1];
        double[] dArray2 = f_transient = dArray;
        dArray2[0] = 0.5;
        float[] fArray = new float[10];
        float[] fArray2 = f_try = fArray;
        fArray2[0] = 0.0f;
        fArray2[1] = 0.0f;
        fArray2[2] = 0.0f;
        fArray2[3] = 1.0f;
        fArray2[4] = 0.52f;
        fArray2[5] = 0.76f;
        fArray2[6] = 0.24f;
        fArray2[7] = 0.48f;
        fArray2[8] = 0.0f;
        fArray2[9] = 0.0f;
        long[] lArray = new long[2];
        long[] lArray2 = f_while = lArray;
        lArray2[0] = -49064778989728563L;
        lArray2[1] = -4265267296055464877L;
        boolean[] blArray = new boolean[5];
        boolean[] blArray2 = f_static = blArray;
        blArray2[0] = true;
        blArray2[1] = false;
        blArray2[2] = true;
        blArray2[3] = true;
        blArray2[4] = true;
    }
}
