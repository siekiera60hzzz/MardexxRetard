package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source5767 {
   private static float[] f_while;
   private static boolean[] f_static;
   private static double[] f_try;
   private static byte[] f_long;
   public Object[] f_super;
   private static short[] f_transient;
   private static long[] f_double;

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ 51570175176262940L;
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ -815240676;
   }

   private cg m_super(Source7061 var1, ORn var2, cg var3, boolean var4) {
      for (float var9 : new float[]{0.72F, 0.48F, 0.26F, -0.38F, -0.18F}) {
         cg var10 = new cg(
            var3.m_protected() + (Float)((Float)this.f_super[2]) * var9,
            var4 ? var3.m_super() : OOCJ.m_super(var3.m_super() + (Float)((Float)this.f_super[3]) * var9, -90.0F, 90.0F)
         );
         if (var1.m_super(var2, var10)) {
            return var10;
         }
      }

      return var3;
   }

   private void m_super(long var1, float var3, boolean var4, boolean var5) {
      if (var1 >= (Long)((Long)this.f_super[1])) {
         float var6 = (var4 ? 1.0F : 0.0F) + (var5 ? 0.55F : 0.0F);
         float var7 = var3 * (0.18F + var6 * 0.08F);
         float var8 = var3 * (0.075F + var6 * 0.035F);
         Float var13 = this.m_super(var7);
         this.f_super[2] = var13;
         Float var14 = this.m_super(var8);
         this.f_super[3] = var14;
         Float var15 = this.m_super(var3 * (0.2F + var6 * 0.11F));
         this.f_super[4] = var15;
         Float var16 = this.m_super(var3 * (0.1F + var6 * 0.05F));
         this.f_super[5] = var16;
         Long var17 = var1 + (long)((Source576a)((Source576a)this.f_super[0])).m_while(var4 ? 34.0F : 48.0F, var5 ? 96.0F : 145.0F);
         this.f_super[1] = var17;
      }
   }

   public Source5761 m_super(
      Source7061 var1,
      ORn var2,
      cg var3,
      cg var4,
      double var5,
      boolean var7,
      boolean var8,
      boolean var9,
      boolean var10,
      boolean var11,
      float var12,
      float var13
   ) {
      if (var3 != null && var4 != null && !(var5 <= 1.0E-5)) {
         float var14 = (float)Math.max(var5, 0.035F);
         this.m_super(System.currentTimeMillis(), var14, var10, var11);
         cg var15 = new cg(
            var4.m_protected() + (Float)((Float)this.f_super[2]), var7 ? var4.m_super() : OOCJ.m_super(var4.m_super() + (Float)((Float)this.f_super[3]), -90.0F, 90.0F)
         );
         if (var8 && !var9 && !var1.m_super(var2, var15)) {
            var15 = this.m_super(var1, var2, var4, var7);
         }

         float var16 = Math.max(0.01F, var12 + (Float)((Float)this.f_super[4]));
         float var17 = Math.max(0.01F, var13 + (var7 ? 0.0F : (Float)((Float)this.f_super[5])));
         return new Source5761(var15, var16, var17);
      } else {
         return new Source5761(var4, var12, var13);
      }
   }

   private float m_super(float var1) {
      float var2 = ((Source576a)((Source576a)this.f_super[0])).m_while();
      float var3 = ((Source576a)((Source576a)this.f_super[0])).m_while(0.19F, 0.83F);
      if (var3 > 0.46F && var3 < 0.56F) {
         var3 += ((Source576a)((Source576a)this.f_super[0])).m_while() * ((Source576a)((Source576a)this.f_super[0])).m_super(0.08F, 0.18F);
      }

      return var2 * var1 * OOCJ.m_super(var3, 0.12F, 0.92F);
   }

   public void m_super() {
      Long var5 = 0L;
      this.f_super[1] = var5;
      Float var6 = 0.0F;
      this.f_super[2] = var6;
      Float var7 = 0.0F;
      this.f_super[3] = var7;
      Float var8 = 0.0F;
      this.f_super[4] = var8;
      Float var9 = 0.0F;
      this.f_super[5] = var9;
      ((Source576a)((Source576a)this.f_super[0])).m_super();
   }

   public Source5767() {
      this.m_static();
      Source576a var5 = new Source576a();
      this.f_super[0] = var5;
   }

   static {
      ntfClinit();
   }

   private void m_static() {
      Object[] var1 = this.f_super;
      if (var1 == null) {
         byte[] var2 = f_long;
         Object[] var3 = new Object[6];
         this.f_super = var3;
         Object[] var4 = this.f_super;
         boolean[] var5 = f_static;
         long[] var6 = f_double;
         Long var7 = 0L;
         var4[1] = var7;
         byte[] var8 = f_long;
         float[] var9 = f_while;
         Float var10 = 0.0F;
         var4[2] = var10;
         byte[] var11 = f_long;
         float[] var12 = f_while;
         Float var13 = 0.0F;
         var4[3] = var13;
         byte[] var14 = f_long;
         float[] var15 = f_while;
         Float var16 = 0.0F;
         var4[4] = var16;
         byte[] var17 = f_long;
         float[] var18 = f_while;
         Float var19 = 0.0F;
         var4[5] = var19;
      }
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[24];
        short[] sArray2 = f_transient = sArray;
        sArray2[0] = 0;
        sArray2[1] = 1;
        sArray2[2] = 2;
        sArray2[3] = 3;
        sArray2[4] = 4;
        sArray2[5] = 5;
        sArray2[6] = 0;
        sArray2[7] = 2;
        sArray2[8] = 3;
        sArray2[9] = 4;
        sArray2[10] = 5;
        sArray2[11] = 2;
        sArray2[12] = 3;
        sArray2[13] = 1;
        sArray2[14] = 2;
        sArray2[15] = 3;
        sArray2[16] = 4;
        sArray2[17] = 5;
        sArray2[18] = 0;
        sArray2[19] = 1;
        sArray2[20] = 0;
        sArray2[21] = 0;
        sArray2[22] = 0;
        sArray2[23] = 0;
        byte[] byArray = new byte[9];
        byte[] byArray2 = f_long = byArray;
        byArray2[0] = 5;
        byArray2[1] = 2;
        byArray2[2] = 3;
        byArray2[3] = 4;
        byArray2[4] = 6;
        byArray2[5] = 2;
        byArray2[6] = 3;
        byArray2[7] = 4;
        byArray2[8] = 5;
        double[] dArray = new double[2];
        double[] dArray2 = f_try = dArray;
        dArray2[0] = 1.0E-5;
        dArray2[1] = 0.035f;
        long[] lArray = new long[2];
        long[] lArray2 = f_double = lArray;
        lArray2[0] = 0L;
        lArray2[1] = 0L;
        float[] fArray = new float[44];
        float[] fArray2 = f_while = fArray;
        fArray2[0] = 0.0f;
        fArray2[1] = 0.0f;
        fArray2[2] = 0.0f;
        fArray2[3] = 0.0f;
        fArray2[4] = -90.0f;
        fArray2[5] = 90.0f;
        fArray2[6] = 0.01f;
        fArray2[7] = 0.01f;
        fArray2[8] = 0.0f;
        fArray2[9] = 0.72f;
        fArray2[10] = 0.48f;
        fArray2[11] = 0.26f;
        fArray2[12] = -0.38f;
        fArray2[13] = -0.18f;
        fArray2[14] = -90.0f;
        fArray2[15] = 90.0f;
        fArray2[16] = 1.0f;
        fArray2[17] = 0.0f;
        fArray2[18] = 0.55f;
        fArray2[19] = 0.0f;
        fArray2[20] = 0.18f;
        fArray2[21] = 0.08f;
        fArray2[22] = 0.075f;
        fArray2[23] = 0.035f;
        fArray2[24] = 0.2f;
        fArray2[25] = 0.11f;
        fArray2[26] = 0.1f;
        fArray2[27] = 0.05f;
        fArray2[28] = 34.0f;
        fArray2[29] = 48.0f;
        fArray2[30] = 96.0f;
        fArray2[31] = 145.0f;
        fArray2[32] = 0.19f;
        fArray2[33] = 0.83f;
        fArray2[34] = 0.46f;
        fArray2[35] = 0.56f;
        fArray2[36] = 0.08f;
        fArray2[37] = 0.18f;
        fArray2[38] = 0.12f;
        fArray2[39] = 0.92f;
        fArray2[40] = 0.0f;
        fArray2[41] = 0.0f;
        fArray2[42] = 0.0f;
        fArray2[43] = 0.0f;
        boolean[] blArray = new boolean[4];
        boolean[] blArray2 = f_static = blArray;
        blArray2[0] = false;
        blArray2[1] = true;
        blArray2[2] = false;
        blArray2[3] = true;
    }
}
