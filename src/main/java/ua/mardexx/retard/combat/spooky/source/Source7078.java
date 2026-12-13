package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source7078 {
   private static double[] f_while;
   private static boolean[] f_static;
   private static byte[] f_try;
   public Object[] f_super;
   private static float[] f_long;
   private static long[] f_transient;
   private static short[] f_double;

   private void m_try() {
      Object[] var1 = this.f_super;
      if (var1 == null) {
         byte[] var2 = f_try;
         Object[] var3 = new Object[6];
         this.f_super = var3;
         Object[] var4 = this.f_super;
         boolean[] var5 = f_static;
         long[] var6 = f_transient;
         Long var7 = 0L;
         var4[0] = var7;
         boolean[] var8 = f_static;
         long[] var9 = f_transient;
         Long var10 = 0L;
         var4[1] = var10;
         byte[] var11 = f_try;
         long[] var12 = f_transient;
         Long var13 = 0L;
         var4[2] = var13;
         byte[] var14 = f_try;
         float[] var15 = f_long;
         Float var16 = 0.0F;
         var4[3] = var16;
         byte[] var17 = f_try;
         float[] var18 = f_long;
         Float var19 = 0.0F;
         var4[4] = var19;
      }
   }

   private float m_super(float var1) {
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   private void m_super(long var1) {
      Source7066 var7 = (Source7066)Source7066.staticFields6aaa49d09f033c5a85e9a1acc14e24cc[0];
      this.f_super[5] = var7;
      Long var8 = 0L;
      this.f_super[1] = var8;
      Long var9 = 0L;
      this.f_super[2] = var9;
      Float var10 = 0.0F;
      this.f_super[3] = var10;
      Float var11 = 0.0F;
      this.f_super[4] = var11;
      if (var1 >= (Long)((Long)this.f_super[0])) {
         Long var12 = var1 + (long)Source5771.randomRange(220.0, 520.0);
         this.f_super[0] = var12;
      }
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ 35256450;
   }

   private boolean m_super(cg var1, cg var2) {
      float var3 = Math.abs(Source576f.m_super(var1.m_protected(), var2.m_protected()));
      float var4 = Math.abs(var2.m_super() - var1.m_super());
      return !(var3 > 2.6F) && !(var4 > 1.3F) ? Math.random() < 0.42 : false;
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
      Source7066 var10 = (Source7066)Source7066.staticFields6aaa49d09f033c5a85e9a1acc14e24cc[0];
      this.f_super[5] = var10;
   }

   private void m_super(long var1, cg var3, cg var4) {
      float var5 = Source576f.m_super(var3.m_protected(), var4.m_protected());
      float var6 = Math.abs(var5) > 0.12F ? Math.signum(var5) : (Math.random() > 0.5 ? 1.0F : -1.0F);
      Float var11 = var6 * Source5771.randomRange(1.35, 4.65) + (float)(Math.random() * 8.1371E-4);
      this.f_super[3] = var11;
      Float var12 = Source5771.randomRange(-0.52, 0.52) + (float)(Math.random() * 2.7193E-4);
      this.f_super[4] = var12;
      Source7066 var13 = (Source7066)Source7066.staticFields6aaa49d09f033c5a85e9a1acc14e24cc[1];
      this.f_super[5] = var13;
      Long var14 = var1;
      this.f_super[1] = var14;
      Long var15 = (long)Source5771.randomRange(70.0, 135.0);
      this.f_super[2] = var15;
      Long var16 = var1 + (long)Source5771.randomRange(430.0, 980.0);
      this.f_super[0] = var16;
   }

   public Source7073 m_super(Source7061 var1, ORn var2, cg var3, cg var4, boolean var5, boolean var6, boolean var7, boolean var8) {
      long var9 = System.currentTimeMillis();
      if (var5 && !var7 && (!var6 || !var8)) {
         if ((Source7066)((Source7066)this.f_super[5]) == (Source7066)Source7066.staticFields6aaa49d09f033c5a85e9a1acc14e24cc[0]
            && var9 >= (Long)((Long)this.f_super[0])
            && this.m_super(var3, var4)) {
            this.m_super(var9, var3, var4);
         }

         if ((Source7066)((Source7066)this.f_super[5]) == (Source7066)Source7066.staticFields6aaa49d09f033c5a85e9a1acc14e24cc[0]) {
            return new Source7073(var4, false);
         }

         float var11 = OOCJ.m_super((float)(var9 - (Long)((Long)this.f_super[1])) / (float)Math.max(1L, (Long)((Long)this.f_super[2])), 0.0F, 1.0F);
         if (var11 >= 1.0F) {
            if ((Source7066)((Source7066)this.f_super[5]) != (Source7066)Source7066.staticFields6aaa49d09f033c5a85e9a1acc14e24cc[1]) {
               this.m_super(var9);
               return new Source7073(var4, false);
            }

            Source7066 var18 = (Source7066)Source7066.staticFields6aaa49d09f033c5a85e9a1acc14e24cc[2];
            this.f_super[5] = var18;
            Long var19 = var9;
            this.f_super[1] = var19;
            Long var20 = (long)Source5771.randomRange(95.0, 185.0);
            this.f_super[2] = var20;
            var11 = 0.0F;
         }

         float var12 = (Source7066)((Source7066)this.f_super[5]) == (Source7066)Source7066.staticFields6aaa49d09f033c5a85e9a1acc14e24cc[1]
            ? this.m_while(var11)
            : 1.0F - this.m_super(var11);
         cg var13 = new cg(var4.m_protected() + (Float)((Float)this.f_super[3]) * var12, OOCJ.m_super(var4.m_super() + (Float)((Float)this.f_super[4]) * var12, -90.0F, 90.0F));
         return new Source7073(var13, true);
      } else {
         this.m_super(var9);
         return new Source7073(var4, false);
      }
   }

   private float m_while(float var1) {
      return 1.0F - (float)Math.pow(1.0F - var1, 2.25);
   }

   private static long m_while(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ -7552681322150936879L;
   }

   public Source7078() {
      this.m_try();
      Source7066 var5 = (Source7066)Source7066.staticFields6aaa49d09f033c5a85e9a1acc14e24cc[0];
      this.f_super[5] = var5;
   }

   static {
      ntfClinit();
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[41];
        short[] sArray2 = f_double = sArray;
        sArray2[0] = 0;
        sArray2[1] = 5;
        sArray2[2] = 0;
        sArray2[3] = 1;
        sArray2[4] = 2;
        sArray2[5] = 3;
        sArray2[6] = 4;
        sArray2[7] = 0;
        sArray2[8] = 5;
        sArray2[9] = 5;
        sArray2[10] = 0;
        sArray2[11] = 0;
        sArray2[12] = 5;
        sArray2[13] = 0;
        sArray2[14] = 1;
        sArray2[15] = 2;
        sArray2[16] = 5;
        sArray2[17] = 1;
        sArray2[18] = 2;
        sArray2[19] = 5;
        sArray2[20] = 1;
        sArray2[21] = 2;
        sArray2[22] = 5;
        sArray2[23] = 1;
        sArray2[24] = 3;
        sArray2[25] = 4;
        sArray2[26] = 3;
        sArray2[27] = 4;
        sArray2[28] = 1;
        sArray2[29] = 5;
        sArray2[30] = 1;
        sArray2[31] = 2;
        sArray2[32] = 0;
        sArray2[33] = 0;
        sArray2[34] = 5;
        sArray2[35] = 1;
        sArray2[36] = 2;
        sArray2[37] = 3;
        sArray2[38] = 4;
        sArray2[39] = 0;
        sArray2[40] = 0;
        byte[] byArray = new byte[4];
        byte[] byArray2 = f_try = byArray;
        byArray2[0] = 6;
        byArray2[1] = 2;
        byArray2[2] = 3;
        byArray2[3] = 4;
        double[] dArray = new double[17];
        double[] dArray2 = f_while = dArray;
        dArray2[0] = 95.0;
        dArray2[1] = 185.0;
        dArray2[2] = 0.42;
        dArray2[3] = 0.5;
        dArray2[4] = 1.35;
        dArray2[5] = 4.65;
        dArray2[6] = 8.1371E-4;
        dArray2[7] = -0.52;
        dArray2[8] = 0.52;
        dArray2[9] = 2.7193E-4;
        dArray2[10] = 70.0;
        dArray2[11] = 135.0;
        dArray2[12] = 430.0;
        dArray2[13] = 980.0;
        dArray2[14] = 220.0;
        dArray2[15] = 520.0;
        dArray2[16] = 2.25;
        long[] lArray = new long[9];
        long[] lArray2 = f_transient = lArray;
        lArray2[0] = 0L;
        lArray2[1] = 0L;
        lArray2[2] = 0L;
        lArray2[3] = 1L;
        lArray2[4] = 0L;
        lArray2[5] = 0L;
        lArray2[6] = 0L;
        lArray2[7] = 0L;
        lArray2[8] = 0L;
        float[] fArray = new float[22];
        float[] fArray2 = f_long = fArray;
        fArray2[0] = 0.0f;
        fArray2[1] = 0.0f;
        fArray2[2] = 0.0f;
        fArray2[3] = 1.0f;
        fArray2[4] = 1.0f;
        fArray2[5] = 0.0f;
        fArray2[6] = 1.0f;
        fArray2[7] = -90.0f;
        fArray2[8] = 90.0f;
        fArray2[9] = 2.6f;
        fArray2[10] = 1.3f;
        fArray2[11] = 0.12f;
        fArray2[12] = 1.0f;
        fArray2[13] = -1.0f;
        fArray2[14] = 0.0f;
        fArray2[15] = 0.0f;
        fArray2[16] = 1.0f;
        fArray2[17] = 1.0f;
        fArray2[18] = 3.0f;
        fArray2[19] = 2.0f;
        fArray2[20] = 0.0f;
        fArray2[21] = 0.0f;
        boolean[] blArray = new boolean[9];
        boolean[] blArray2 = f_static = blArray;
        blArray2[0] = false;
        blArray2[1] = false;
        blArray2[2] = false;
        blArray2[3] = true;
        blArray2[4] = false;
        blArray2[5] = true;
        blArray2[6] = false;
        blArray2[7] = false;
        blArray2[8] = true;
    }
}
