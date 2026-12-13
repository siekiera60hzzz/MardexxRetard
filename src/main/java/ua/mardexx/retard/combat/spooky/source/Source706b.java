package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source706b {
   private static short[] f_while;
   public Object[] f_super;
   private static byte[] f_static;
   private static float[] f_try;
   private static boolean[] f_long;
   private static long[] f_transient;
   private static double[] f_double;

   private void m_long() {
      Object[] var1 = this.f_super;
      if (var1 == null) {
         byte[] var2 = f_static;
         Object[] var3 = new Object[3];
         this.f_super = var3;
         Object[] var4 = this.f_super;
         boolean[] var5 = f_long;
         long[] var6 = f_transient;
         Long var7 = 0L;
         var4[0] = var7;
         boolean[] var8 = f_long;
         float[] var9 = f_try;
         Float var10 = 0.0F;
         var4[1] = var10;
         byte[] var11 = f_static;
         float[] var12 = f_try;
         Float var13 = 0.0F;
         var4[2] = var13;
      }
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ -4378600000927504948L;
   }

   private cg m_super(Source7061 var1, ORn var2, cg var3, boolean var4) {
      float var6 = var4 ? 1.0F : 0.0F;

      for (float[] var10 : new float[][]{
         {Source5771.randomRange(-0.72F - var6 * 0.22F, 0.82F + var6 * 0.28F), Source5771.randomRange(-0.22F, 0.26F)},
         {Source5771.randomRange(-0.46F, 0.52F), Source5771.randomRange(-0.34F - var6 * 0.08F, 0.34F + var6 * 0.1F)},
         {Source5771.randomRange(-1.05F, 1.12F), Source5771.randomRange(-0.08F, 0.08F)},
         {Source5771.randomRange(-0.22F, 0.22F), Source5771.randomRange(-0.42F, 0.46F)},
         {Source5771.randomRange(-1.38F, 1.46F), Source5771.randomRange(-0.28F, 0.32F)}
      }) {
         cg var11 = new cg(var3.m_protected() + var10[0], OOCJ.m_super(var3.m_super() + var10[1], -90.0F, 90.0F));
         if (var1.m_super(var2, var11)) {
            return var11;
         }
      }

      return null;
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ -138162424;
   }

   public cg m_super(Source7061 var1, ORn var2, cg var3, cg var4, boolean var5, boolean var6, boolean var7) {
      if (var1.m_super(var2, var3) && !var5 && !var7) {
         float var9 = Source576f.m_super(var3.m_protected(), var4.m_protected());
         float var10 = var4.m_super() - var3.m_super();
         float var11 = Math.abs(var9);
         float var12 = Math.abs(var10);
         if (var11 <= 0.55F && var12 <= 0.28F) {
            cg var24 = this.m_super(var1, var2, var3, var6);
            return var24 == null ? var4 : var24;
         }

         if (!(var11 > 6.4F) && !(var12 > 3.1F)) {
            long var13 = System.currentTimeMillis();
            if (var13 >= (Long)((Long)this.f_super[0])) {
               float var15 = var6 ? 1.0F : 0.0F;
               Float var21 = Source5771.randomRange(-0.42F - var15 * 0.22F, 0.52F + var15 * 0.28F);
               this.f_super[1] = var21;
               Float var22 = Source5771.randomRange(-0.18F - var15 * 0.08F, 0.22F + var15 * 0.1F);
               this.f_super[2] = var22;
               Long var23 = var13 + (long)Source5771.randomRange(95.0, var6 ? 210.0 : 310.0);
               this.f_super[0] = var23;
            }

            cg var8;
            if (var1.m_super(
               var2,
               var8 = new cg(
                  var3.m_protected() + OOCJ.m_super(var9 * 0.22F + (Float)((Float)this.f_super[1]), -0.88F, 0.94F),
                  OOCJ.m_super(var3.m_super() + OOCJ.m_super(var10 * 0.16F + (Float)((Float)this.f_super[2]), -0.38F, 0.42F), -90.0F, 90.0F)
               )
            )) {
               return var8;
            }

            cg var25 = new cg(var3.m_protected() + OOCJ.m_super(var9 * 0.16F, -0.54F, 0.56F), var3.m_super());
            if (var1.m_super(var2, var25)) {
               return var25;
            }

            cg var16 = this.m_super(var1, var2, var3, var6);
            return var16 == null ? var4 : var16;
         } else {
            return var4;
         }
      } else {
         return var4;
      }
   }

   public void m_super() {
      Long var5 = 0L;
      this.f_super[0] = var5;
      Float var6 = 0.0F;
      this.f_super[1] = var6;
      Float var7 = 0.0F;
      this.f_super[2] = var7;
   }

   public Source706b() {
      this.m_long();
   }

   static {
      ntfClinit();
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[9];
        short[] sArray2 = f_while = sArray;
        sArray2[0] = 0;
        sArray2[1] = 1;
        sArray2[2] = 2;
        sArray2[3] = 0;
        sArray2[4] = 1;
        sArray2[5] = 2;
        sArray2[6] = 0;
        sArray2[7] = 1;
        sArray2[8] = 2;
        byte[] byArray = new byte[11];
        byte[] byArray2 = f_static = byArray;
        byArray2[0] = 5;
        byArray2[1] = 2;
        byArray2[2] = 2;
        byArray2[3] = 2;
        byArray2[4] = 2;
        byArray2[5] = 3;
        byArray2[6] = 2;
        byArray2[7] = 4;
        byArray2[8] = 2;
        byArray2[9] = 3;
        byArray2[10] = 2;
        double[] dArray = new double[19];
        double[] dArray2 = f_double = dArray;
        dArray2[0] = 95.0;
        dArray2[1] = 210.0;
        dArray2[2] = 310.0;
        dArray2[3] = -0.22f;
        dArray2[4] = 0.26f;
        dArray2[5] = -0.46f;
        dArray2[6] = 0.52f;
        dArray2[7] = -1.05f;
        dArray2[8] = 1.12f;
        dArray2[9] = -0.08f;
        dArray2[10] = 0.08f;
        dArray2[11] = -0.22f;
        dArray2[12] = 0.22f;
        dArray2[13] = -0.42f;
        dArray2[14] = 0.46f;
        dArray2[15] = -1.38f;
        dArray2[16] = 1.46f;
        dArray2[17] = -0.28f;
        dArray2[18] = 0.32f;
        long[] lArray = new long[2];
        long[] lArray2 = f_transient = lArray;
        lArray2[0] = 0L;
        lArray2[1] = 0L;
        float[] fArray = new float[41];
        float[] fArray2 = f_try = fArray;
        fArray2[0] = 0.0f;
        fArray2[1] = 0.0f;
        fArray2[2] = 0.55f;
        fArray2[3] = 0.28f;
        fArray2[4] = 6.4f;
        fArray2[5] = 3.1f;
        fArray2[6] = 1.0f;
        fArray2[7] = 0.0f;
        fArray2[8] = -0.42f;
        fArray2[9] = 0.22f;
        fArray2[10] = 0.52f;
        fArray2[11] = 0.28f;
        fArray2[12] = -0.18f;
        fArray2[13] = 0.08f;
        fArray2[14] = 0.22f;
        fArray2[15] = 0.1f;
        fArray2[16] = 0.22f;
        fArray2[17] = -0.88f;
        fArray2[18] = 0.94f;
        fArray2[19] = 0.16f;
        fArray2[20] = -0.38f;
        fArray2[21] = 0.42f;
        fArray2[22] = -90.0f;
        fArray2[23] = 90.0f;
        fArray2[24] = 0.16f;
        fArray2[25] = -0.54f;
        fArray2[26] = 0.56f;
        fArray2[27] = 1.0f;
        fArray2[28] = 0.0f;
        fArray2[29] = -0.72f;
        fArray2[30] = 0.22f;
        fArray2[31] = 0.82f;
        fArray2[32] = 0.28f;
        fArray2[33] = -0.34f;
        fArray2[34] = 0.08f;
        fArray2[35] = 0.34f;
        fArray2[36] = 0.1f;
        fArray2[37] = -90.0f;
        fArray2[38] = 90.0f;
        fArray2[39] = 0.0f;
        fArray2[40] = 0.0f;
        boolean[] blArray = new boolean[17];
        boolean[] blArray2 = f_long = blArray;
        blArray2[0] = false;
        blArray2[1] = false;
        blArray2[2] = true;
        blArray2[3] = true;
        blArray2[4] = false;
        blArray2[5] = true;
        blArray2[6] = false;
        blArray2[7] = true;
        blArray2[8] = false;
        blArray2[9] = true;
        blArray2[10] = false;
        blArray2[11] = true;
        blArray2[12] = false;
        blArray2[13] = false;
        blArray2[14] = true;
        blArray2[15] = false;
        blArray2[16] = true;
    }
}
