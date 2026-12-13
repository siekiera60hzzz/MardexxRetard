package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source7053 {
   private static byte[] f_while;
   private static boolean[] f_static;
   private static short[] f_try;
   private static long[] f_long;
   public Object[] f_super;
   private static double[] f_transient;
   private static float[] f_double;

   private void m_double() {
      Object[] var1 = this.f_super;
      if (var1 == null) {
         byte[] var2 = f_while;
         Object[] var3 = new Object[9];
         this.f_super = var3;
         Object[] var4 = this.f_super;
         boolean[] var5 = f_static;
         long[] var6 = f_long;
         Long var7 = 0L;
         var4[0] = var7;
         boolean[] var8 = f_static;
         long[] var9 = f_long;
         Long var10 = 0L;
         var4[1] = var10;
         byte[] var11 = f_while;
         long[] var12 = f_long;
         Long var13 = 0L;
         var4[2] = var13;
         byte[] var14 = f_while;
         long[] var15 = f_long;
         Long var16 = 0L;
         var4[3] = var16;
         byte[] var17 = f_while;
         float[] var18 = f_double;
         Float var19 = 0.0F;
         var4[4] = var19;
         byte[] var20 = f_while;
         float[] var21 = f_double;
         Float var22 = 0.0F;
         var4[5] = var22;
         byte[] var23 = f_while;
         float[] var24 = f_double;
         Float var25 = 0.0F;
         var4[6] = var25;
         byte[] var26 = f_while;
         float[] var27 = f_double;
         Float var28 = 0.0F;
         var4[7] = var28;
         byte[] var29 = f_while;
         boolean[] var30 = f_static;
         Boolean var31 = false;
         var4[8] = var31;
      }
   }

   public Source706e m_super(Source7061 var1, ORn var2, OOCI var3, OOjo var4, cg var5, cg var6, boolean var7, boolean var8, boolean var9) {
      long var11 = System.currentTimeMillis();
      if (this.m_super(var1, var8, var9)) {
         Long var28 = var11;
         this.f_super[2] = var28;
         Boolean var29 = false;
         this.f_super[8] = var29;
      }

      if (var11 >= (Long)((Long)this.f_super[2]) && var11 >= (Long)((Long)this.f_super[0]) && this.m_super(var1, var2, var5, var6, var7, var8, var9)) {
         this.m_super(var11, var3);
      }

      if ((Boolean)((Boolean)this.f_super[8]) && var11 < (Long)((Long)this.f_super[3])) {
         return new Source706e(var4, false, true);
      }

      if (var11 >= (Long)((Long)this.f_super[3])) {
         Boolean var30 = false;
         this.f_super[8] = var30;
      }

      if (var11 >= (Long)((Long)this.f_super[2])) {
         return new Source706e(var4, false);
      } else {
         float var13 = OOCJ.m_super((float)(var11 - (Long)((Long)this.f_super[1])) / (float)Math.max(1L, (Long)((Long)this.f_super[2]) - (Long)((Long)this.f_super[1])), 0.0F, 1.0F);
         float var14 = (float)Math.sin(var13 * Math.PI);
         if (var14 <= 0.08F) {
            return new Source706e(var4, false);
         } else {
            OOjo var15 = var3.m_transient();
            double var16 = Math.max(0.08, (var3.f_try - var3.f_super) * 0.5);
            double var18 = Math.max(0.08, (var3.f_transient - var3.f_static) * 0.5);
            OOjo var20 = new OOjo(
               var15.f_while + ((Float)((Float)this.f_super[4])).floatValue() * (var16 + ((Float)((Float)this.f_super[7])).floatValue()),
               OOCJ.m_super(
                  var4.f_static + ((Float)((Float)this.f_super[6])).floatValue(),
                  var3.f_while - (var3.f_long - var3.f_while) * 0.18,
                  var3.f_long + (var3.f_long - var3.f_while) * 0.16
               ),
               var15.f_try + ((Float)((Float)this.f_super[5])).floatValue() * (var18 + ((Float)((Float)this.f_super[7])).floatValue())
            );
            OOjo var21 = this.m_super(var4, var20, var14);
            cg var22 = Source576f.m_super(var21);
            float var23 = Math.abs(Source576f.m_super(var5.m_protected(), var22.m_protected()));
            if (this.m_super(var11, var13, var23, Math.abs(var22.m_super() - var5.m_super()), var8, var9)) {
               this.m_while(var11);
               return new Source706e(var4, false, true);
            } else {
               return new Source706e(var21, true);
            }
         }
      }
   }

   private OOjo m_super(OOjo var1, OOjo var2, double var3) {
      return new OOjo(OOCJ.m_try(var3, var1.f_while, var2.f_while), OOCJ.m_try(var3, var1.f_static, var2.f_static), OOCJ.m_try(var3, var1.f_try, var2.f_try));
   }

   private boolean m_super(Source7061 var1, boolean var2, boolean var3) {
      return var2 || var3 || var1.m_while().m_super() > 545L;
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
      Float var9 = 1.0F;
      this.f_super[4] = var9;
      Float var10 = 0.0F;
      this.f_super[5] = var10;
      Float var11 = 0.0F;
      this.f_super[6] = var11;
      Float var12 = 0.16F;
      this.f_super[7] = var12;
      Boolean var13 = false;
      this.f_super[8] = var13;
   }

   private boolean m_super(Source7061 var1, ORn var2, cg var3, cg var4, boolean var5, boolean var6, boolean var7) {
      long var8 = System.currentTimeMillis();
      if (var5 && !var6 && !var7 && var1.m_while().m_super() >= 120L) {
         float var10 = Math.abs(Source576f.m_super(var3.m_protected(), var4.m_protected()));
         float var11 = Math.abs(var4.m_super() - var3.m_super());
         if (!(var10 > 5.8F) && !(var11 > 2.65F)) {
            double var12 = ((yY)((uy)Source7061.f_super[0]).f_while[54]).m_this(1.0F).m_transient(Source7057.m_static(var2));
            float var14 = OOCJ.m_super((float)(3.6 - var12) / 3.6F, 0.0F, 1.0F);
            float var15 = OOCJ.m_super((5.8F - var10) / 5.8F, 0.0F, 1.0F);
            double var16 = 0.12 + var14 * 0.12 + var15 * 0.16;
            if (Math.random() > var16) {
               Long var24 = var8 + (long)Source5771.randomRange(140.0, 360.0);
               this.f_super[0] = var24;
               return false;
            } else {
               return true;
            }
         } else {
            Long var23 = var8 + (long)Source5771.randomRange(95.0, 210.0);
            this.f_super[0] = var23;
            return false;
         }
      } else {
         Long var22 = var8 + (long)Source5771.randomRange(110.0, 260.0);
         this.f_super[0] = var22;
         return false;
      }
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ -957163949;
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ 7652582259720292160L;
   }

   private boolean m_super(long var1, float var3, float var4, float var5, boolean var6, boolean var7) {
      if (!var6 && !var7 && !(var3 < 0.34F)) {
         int var8 = var4 <= 1.75F && var5 <= 0.95F ? 1 : 0;
         int var9 = var3 >= 0.72F && var4 <= 4.2F && var5 <= 2.0F ? 1 : 0;
         return var8 != 0 || var9 != 0 || var1 >= (Long)((Long)this.f_super[2]) - 45L;
      } else {
         return false;
      }
   }

   private void m_super(long var1, OOCI var3) {
      float var4 = Source5771.randomRange(0.0, Math.PI * 2);
      Float var12 = (float)Math.cos(var4);
      this.f_super[4] = var12;
      Float var13 = (float)Math.sin(var4);
      this.f_super[5] = var13;
      double var5 = var3.f_long - var3.f_while;
      int var7 = Math.random() < 0.36 ? 1 : 0;
      Float var14 = Source5771.randomRange(-var5 * (var7 != 0 ? 0.22 : 0.13), var5 * (var7 != 0 ? 0.24 : 0.16));
      this.f_super[6] = var14;
      Float var15 = Source5771.randomRange(var7 != 0 ? 0.2 : 0.12, var7 != 0 ? 0.42 : 0.26);
      this.f_super[7] = var15;
      Long var16 = var1;
      this.f_super[1] = var16;
      Long var17 = var1 + (long)Source5771.randomRange(var7 != 0 ? 230.0 : 190.0, var7 != 0 ? 420.0 : 340.0);
      this.f_super[2] = var17;
      Long var18 = var1 + (long)Source5771.randomRange(var7 != 0 ? 620.0 : 460.0, var7 != 0 ? 1250.0 : 980.0);
      this.f_super[0] = var18;
      Boolean var19 = false;
      this.f_super[8] = var19;
      Long var20 = 0L;
      this.f_super[3] = var20;
   }

   private void m_while(long var1) {
      Long var7 = var1;
      this.f_super[2] = var7;
      Boolean var8 = true;
      this.f_super[8] = var8;
      Long var9 = var1 + (long)Source5771.randomRange(95.0, 165.0);
      this.f_super[3] = var9;
   }

   public Source7053() {
      this.m_double();
      Float var5 = 1.0F;
      this.f_super[4] = var5;
   }

   static {
      ntfClinit();
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[45];
        short[] sArray2 = f_try = sArray;
        sArray2[0] = 4;
        sArray2[1] = 0;
        sArray2[2] = 1;
        sArray2[3] = 2;
        sArray2[4] = 3;
        sArray2[5] = 4;
        sArray2[6] = 5;
        sArray2[7] = 6;
        sArray2[8] = 7;
        sArray2[9] = 8;
        sArray2[10] = 2;
        sArray2[11] = 8;
        sArray2[12] = 2;
        sArray2[13] = 0;
        sArray2[14] = 8;
        sArray2[15] = 3;
        sArray2[16] = 3;
        sArray2[17] = 8;
        sArray2[18] = 2;
        sArray2[19] = 1;
        sArray2[20] = 2;
        sArray2[21] = 1;
        sArray2[22] = 4;
        sArray2[23] = 7;
        sArray2[24] = 6;
        sArray2[25] = 5;
        sArray2[26] = 7;
        sArray2[27] = 0;
        sArray2[28] = 0;
        sArray2[29] = 0;
        sArray2[30] = 54;
        sArray2[31] = 0;
        sArray2[32] = 4;
        sArray2[33] = 5;
        sArray2[34] = 6;
        sArray2[35] = 7;
        sArray2[36] = 1;
        sArray2[37] = 2;
        sArray2[38] = 0;
        sArray2[39] = 8;
        sArray2[40] = 3;
        sArray2[41] = 2;
        sArray2[42] = 2;
        sArray2[43] = 8;
        sArray2[44] = 3;
        byte[] byArray = new byte[8];
        byte[] byArray2 = f_while = byArray;
        byArray2[0] = 9;
        byArray2[1] = 2;
        byArray2[2] = 3;
        byArray2[3] = 4;
        byArray2[4] = 5;
        byArray2[5] = 6;
        byArray2[6] = 7;
        byArray2[7] = 8;
        double[] dArray = new double[38];
        double[] dArray2 = f_transient = dArray;
        dArray2[0] = Math.PI;
        dArray2[1] = 0.08;
        dArray2[2] = 0.5;
        dArray2[3] = 0.08;
        dArray2[4] = 0.5;
        dArray2[5] = 0.18;
        dArray2[6] = 0.16;
        dArray2[7] = 110.0;
        dArray2[8] = 260.0;
        dArray2[9] = 95.0;
        dArray2[10] = 210.0;
        dArray2[11] = 3.6;
        dArray2[12] = 0.12;
        dArray2[13] = 0.12;
        dArray2[14] = 0.16;
        dArray2[15] = 140.0;
        dArray2[16] = 360.0;
        dArray2[17] = 0.0;
        dArray2[18] = Math.PI * 2;
        dArray2[19] = 0.36;
        dArray2[20] = 0.22;
        dArray2[21] = 0.13;
        dArray2[22] = 0.24;
        dArray2[23] = 0.16;
        dArray2[24] = 0.2;
        dArray2[25] = 0.12;
        dArray2[26] = 0.42;
        dArray2[27] = 0.26;
        dArray2[28] = 230.0;
        dArray2[29] = 190.0;
        dArray2[30] = 420.0;
        dArray2[31] = 340.0;
        dArray2[32] = 620.0;
        dArray2[33] = 460.0;
        dArray2[34] = 1250.0;
        dArray2[35] = 980.0;
        dArray2[36] = 95.0;
        dArray2[37] = 165.0;
        float[] fArray = new float[28];
        float[] fArray2 = f_double = fArray;
        fArray2[0] = 1.0f;
        fArray2[1] = 1.0f;
        fArray2[2] = 0.0f;
        fArray2[3] = 0.0f;
        fArray2[4] = 0.16f;
        fArray2[5] = 0.0f;
        fArray2[6] = 1.0f;
        fArray2[7] = 0.08f;
        fArray2[8] = 5.8f;
        fArray2[9] = 2.65f;
        fArray2[10] = 1.0f;
        fArray2[11] = 3.6f;
        fArray2[12] = 0.0f;
        fArray2[13] = 1.0f;
        fArray2[14] = 5.8f;
        fArray2[15] = 5.8f;
        fArray2[16] = 0.0f;
        fArray2[17] = 1.0f;
        fArray2[18] = 0.34f;
        fArray2[19] = 1.75f;
        fArray2[20] = 0.95f;
        fArray2[21] = 0.72f;
        fArray2[22] = 4.2f;
        fArray2[23] = 2.0f;
        fArray2[24] = 0.0f;
        fArray2[25] = 0.0f;
        fArray2[26] = 0.0f;
        fArray2[27] = 0.0f;
        long[] lArray = new long[13];
        long[] lArray2 = f_long = lArray;
        lArray2[0] = 0L;
        lArray2[1] = 0L;
        lArray2[2] = 0L;
        lArray2[3] = 0L;
        lArray2[4] = 1L;
        lArray2[5] = 120L;
        lArray2[6] = 545L;
        lArray2[7] = 0L;
        lArray2[8] = 45L;
        lArray2[9] = 0L;
        lArray2[10] = 0L;
        lArray2[11] = 0L;
        lArray2[12] = 0L;
        boolean[] blArray = new boolean[30];
        boolean[] blArray2 = f_static = blArray;
        blArray2[0] = false;
        blArray2[1] = false;
        blArray2[2] = false;
        blArray2[3] = true;
        blArray2[4] = false;
        blArray2[5] = false;
        blArray2[6] = false;
        blArray2[7] = false;
        blArray2[8] = true;
        blArray2[9] = true;
        blArray2[10] = false;
        blArray2[11] = false;
        blArray2[12] = false;
        blArray2[13] = true;
        blArray2[14] = true;
        blArray2[15] = false;
        blArray2[16] = true;
        blArray2[17] = false;
        blArray2[18] = false;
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
    }
}
