package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source7068 {
   private static long[] f_while;
   private static short[] f_static;
   public Object[] f_super;
   private static float[] f_try;
   private static double[] f_long;
   private static boolean[] f_transient;
   private static byte[] f_double;

   private void m_long() {
      Long var5 = 0L;
      this.f_super[0] = var5;
      Float var6 = 0.0F;
      this.f_super[4] = var6;
      Boolean var7 = false;
      this.f_super[6] = var7;
      Boolean var8 = false;
      this.f_super[7] = var8;
   }

   private void m_super(long var1, float var3) {
      Long var8 = var1;
      this.f_super[0] = var8;
      Float var9 = Math.max(0.001F, var3);
      this.f_super[4] = var9;
      Boolean var10 = true;
      this.f_super[6] = var10;
      Boolean var11 = false;
      this.f_super[7] = var11;
   }

   private void m_super(long var1) {
      Float var7 = this.m_super(Source5771.randomRange(1.7234382842983, 2.320309329));
      this.f_super[5] = var7;
      Long var8 = var1;
      this.f_super[1] = var8;
      Long var9 = var1 + (long)Source5771.randomRange(42.0, 86.0);
      this.f_super[2] = var9;
      Long var10 = var1 + (long)Source5771.randomRange(260.0, 620.0);
      this.f_super[3] = var10;
      Boolean var11 = true;
      this.f_super[7] = var11;
   }

   public void m_super() {
      Long var5 = 0L;
      this.f_super[0] = var5;
      Long var6 = 0L;
      this.f_super[1] = var6;
      Long var7 = 0L;
      this.f_super[2] = var7;
      Long var8 = 0L;
      this.f_super[3] = var8;
      Float var9 = 0.0F;
      this.f_super[4] = var9;
      Float var10 = 1.0F;
      this.f_super[5] = var10;
      Boolean var11 = false;
      this.f_super[6] = var11;
      Boolean var12 = false;
      this.f_super[7] = var12;
   }

   private float m_super(Source7069 var1) {
      return OOCJ.m_static(var1.m_interface() * var1.m_interface() + var1.m_super() * var1.m_super() * 2.15F);
   }

   private float m_super(double var1) {
      return (float)(Math.round(var1 * 1000000.0) / 1000000.0);
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ 1059311841;
   }

   public Source7074 m_super(Source7069 var1, float var2, boolean var3) {
      long var5 = System.currentTimeMillis();
      float var7 = this.m_super(var1);
      int var4 = !var3 && (var1.m_const() || var1.m_protected() || !var1.m_static()) && var7 > var2 * 4.0F ? 1 : 0;
      if (var4 == 0) {
         this.m_long();
         return Source7074.m_try();
      }

      if (!(Boolean)((Boolean)this.f_super[6]) || var7 > (Float)((Float)this.f_super[4]) * 1.24F) {
         this.m_super(var5, var7);
      }

      float var9 = 1.0F - OOCJ.m_super(var7 / Math.max(var2, (Float)((Float)this.f_super[4])), 0.0F, 1.0F);
      if (!(Boolean)((Boolean)this.f_super[7]) && var5 >= (Long)((Long)this.f_super[3]) && var9 > Source5771.randomRange(0.52F, 0.64F)) {
         this.m_super(var5);
      }

      if (var5 >= (Long)((Long)this.f_super[2])) {
         return Source7074.m_try();
      }

      float var10 = OOCJ.m_super((float)(var5 - (Long)((Long)this.f_super[1])) / (float)Math.max(1L, (Long)((Long)this.f_super[2]) - (Long)((Long)this.f_super[1])), 0.0F, 1.0F);
      float var11 = 0.32F + (float)Math.pow(1.0F - var10, 0.36F) * 0.68F;
      return new Source7074(true, (Float)((Float)this.f_super[5]), var11);
   }

   private void m_while() {
      Object[] var1 = this.f_super;
      if (var1 == null) {
         byte[] var2 = f_double;
         Object[] var3 = new Object[8];
         this.f_super = var3;
         Object[] var4 = this.f_super;
         boolean[] var5 = f_transient;
         long[] var6 = f_while;
         Long var7 = 0L;
         var4[0] = var7;
         boolean[] var8 = f_transient;
         long[] var9 = f_while;
         Long var10 = 0L;
         var4[1] = var10;
         byte[] var11 = f_double;
         long[] var12 = f_while;
         Long var13 = 0L;
         var4[2] = var13;
         byte[] var14 = f_double;
         long[] var15 = f_while;
         Long var16 = 0L;
         var4[3] = var16;
         byte[] var17 = f_double;
         float[] var18 = f_try;
         Float var19 = 0.0F;
         var4[4] = var19;
         byte[] var20 = f_double;
         float[] var21 = f_try;
         Float var22 = 0.0F;
         var4[5] = var22;
         byte[] var23 = f_double;
         boolean[] var24 = f_transient;
         Boolean var25 = false;
         var4[6] = var25;
         byte[] var26 = f_double;
         boolean[] var27 = f_transient;
         Boolean var28 = false;
         var4[7] = var28;
      }
   }

   private static long m_while(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ 5984745878761043111L;
   }

   public Source7068() {
      this.m_while();
      Float var5 = 1.0F;
      this.f_super[5] = var5;
   }

   static {
      ntfClinit();
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[32];
        short[] sArray2 = f_static = sArray;
        sArray2[0] = 5;
        sArray2[1] = 0;
        sArray2[2] = 1;
        sArray2[3] = 2;
        sArray2[4] = 3;
        sArray2[5] = 4;
        sArray2[6] = 5;
        sArray2[7] = 6;
        sArray2[8] = 7;
        sArray2[9] = 6;
        sArray2[10] = 4;
        sArray2[11] = 4;
        sArray2[12] = 7;
        sArray2[13] = 3;
        sArray2[14] = 2;
        sArray2[15] = 1;
        sArray2[16] = 2;
        sArray2[17] = 1;
        sArray2[18] = 5;
        sArray2[19] = 0;
        sArray2[20] = 4;
        sArray2[21] = 6;
        sArray2[22] = 7;
        sArray2[23] = 5;
        sArray2[24] = 1;
        sArray2[25] = 2;
        sArray2[26] = 3;
        sArray2[27] = 7;
        sArray2[28] = 0;
        sArray2[29] = 4;
        sArray2[30] = 6;
        sArray2[31] = 7;
        byte[] byArray = new byte[7];
        byte[] byArray2 = f_double = byArray;
        byArray2[0] = 8;
        byArray2[1] = 2;
        byArray2[2] = 3;
        byArray2[3] = 4;
        byArray2[4] = 5;
        byArray2[5] = 6;
        byArray2[6] = 7;
        double[] dArray = new double[11];
        double[] dArray2 = f_long = dArray;
        dArray2[0] = 0.52f;
        dArray2[1] = 0.64f;
        dArray2[2] = 0.36f;
        dArray2[3] = 1.7234382842983;
        dArray2[4] = 2.320309329;
        dArray2[5] = 42.0;
        dArray2[6] = 86.0;
        dArray2[7] = 260.0;
        dArray2[8] = 620.0;
        dArray2[9] = 1000000.0;
        dArray2[10] = 1000000.0;
        float[] fArray = new float[18];
        float[] fArray2 = f_try = fArray;
        fArray2[0] = 1.0f;
        fArray2[1] = 0.0f;
        fArray2[2] = 1.0f;
        fArray2[3] = 4.0f;
        fArray2[4] = 1.24f;
        fArray2[5] = 1.0f;
        fArray2[6] = 0.0f;
        fArray2[7] = 1.0f;
        fArray2[8] = 0.0f;
        fArray2[9] = 1.0f;
        fArray2[10] = 0.32f;
        fArray2[11] = 1.0f;
        fArray2[12] = 0.68f;
        fArray2[13] = 0.001f;
        fArray2[14] = 0.0f;
        fArray2[15] = 2.15f;
        fArray2[16] = 0.0f;
        fArray2[17] = 0.0f;
        long[] lArray = new long[10];
        long[] lArray2 = f_while = lArray;
        lArray2[0] = 0L;
        lArray2[1] = 0L;
        lArray2[2] = 0L;
        lArray2[3] = 0L;
        lArray2[4] = 1L;
        lArray2[5] = 0L;
        lArray2[6] = 0L;
        lArray2[7] = 0L;
        lArray2[8] = 0L;
        lArray2[9] = 0L;
        boolean[] blArray = new boolean[14];
        boolean[] blArray2 = f_transient = blArray;
        blArray2[0] = false;
        blArray2[1] = false;
        blArray2[2] = true;
        blArray2[3] = false;
        blArray2[4] = true;
        blArray2[5] = true;
        blArray2[6] = false;
        blArray2[7] = true;
        blArray2[8] = false;
        blArray2[9] = false;
        blArray2[10] = false;
        blArray2[11] = true;
        blArray2[12] = false;
        blArray2[13] = false;
    }
}
