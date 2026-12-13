package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source5750 {
   private static boolean[] f_while;
   private static short[] f_static;
   public Object[] f_super;
   private static double[] f_try;
   private static long[] f_long;
   private static byte[] f_transient;
   private static float[] f_double;

   private void m_double() {
      Object[] var1 = this.f_super;
      if (var1 == null) {
         byte[] var2 = f_transient;
         Object[] var3 = new Object[8];
         this.f_super = var3;
         Object[] var4 = this.f_super;
         boolean[] var5 = f_while;
         long[] var6 = f_long;
         Long var7 = 0L;
         var4[0] = var7;
         boolean[] var8 = f_while;
         long[] var9 = f_long;
         Long var10 = 0L;
         var4[1] = var10;
         byte[] var11 = f_transient;
         long[] var12 = f_long;
         Long var13 = 0L;
         var4[2] = var13;
         byte[] var14 = f_transient;
         float[] var15 = f_double;
         Float var16 = 0.0F;
         var4[3] = var16;
         byte[] var17 = f_transient;
         float[] var18 = f_double;
         Float var19 = 0.0F;
         var4[4] = var19;
         byte[] var20 = f_transient;
         float[] var21 = f_double;
         Float var22 = 0.0F;
         var4[5] = var22;
         byte[] var23 = f_transient;
         boolean[] var24 = f_while;
         Integer var25 = 0;
         var4[6] = var25;
         byte[] var26 = f_transient;
         boolean[] var27 = f_while;
         Integer var28 = 0;
         var4[7] = var28;
      }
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
      Float var9 = 0.0F;
      this.f_super[4] = var9;
      Float var10 = 0.0F;
      this.f_super[5] = var10;
      Integer var11 = 0;
      this.f_super[6] = var11;
      Integer var12 = 0;
      this.f_super[7] = var12;
   }

   public Source576d m_super(Source7061 var1, cg var2, Source7069 var3, float var4, float var5, boolean var6, boolean var7, boolean var8) {
      long var11 = System.currentTimeMillis();
      float var13 = var3.m_interface();
      int var14 = Math.max(1, Math.round(var4 / var5));
      int var10001;
      if (var14 == (Integer)((Integer)this.f_super[6])) {
         int var10003 = (Integer)((Integer)this.f_super[7]) + 1;
         var10001 = var10003;
         Integer var26 = var10003;
         this.f_super[7] = var26;
      } else {
         var10001 = 0;
      }

      Integer var27 = var10001;
      this.f_super[7] = var27;
      int var10 = var11 < ((Long)this.f_super[2]) ? 1 : 0;
      if (var10 == 0 && var11 >= (Long)((Long)this.f_super[0]) && this.m_super(var1, var3, var13, var6, var7, var8)) {
         this.m_super(var11, var3, var13, var8);
         var10 = 1;
      }

      float var16 = var4;
      byte var17 = 0;
      if (var10 != 0) {
         float var18 = OOCJ.m_super((float)(var11 - (Long)((Long)this.f_super[1])) / (float)Math.max(1L, (Long)((Long)this.f_super[2]) - (Long)((Long)this.f_super[1])), 0.0F, 1.0F);
         float var19 = (float)Math.pow(1.0F - var18, 0.42F);
         float var20 = 0.34F + var19 * (Float)((Float)this.f_super[3]);
         float var21 = var13 * (Float)((Float)this.f_super[4]) * var20;
         var16 = Math.max(var16, var21);
         var16 *= Source5771.randomRange(1.08F, 1.0F + (Float)((Float)this.f_super[3]) * 0.18F);
         var17 = 1;
      }

      if ((Integer)((Integer)this.f_super[7]) >= 1 && var13 > var5 * 4.0F) {
         float var32 = Math.signum(Source576f.m_super(var2.m_protected(), var3.m_transient().m_protected()));
         float var33 = var32 == 0.0F ? Source5771.randomRange(-2.0, 2.0) : var32 * Source5771.randomRange(1.0, var6 ? 6.0 : 3.0);
         var16 = Math.max(var5, var16 + var33 * var5);
         var17 |= !var6 && ((Integer)this.f_super[7]) < 2 ? 0 : 1;
      }

      int var9;
      if ((var9 = Math.max(1, Math.round(var16 / var5))) == (Integer)((Integer)this.f_super[6]) && var9 > 1) {
         var9 += Math.random() > 0.5 ? 1 : -1;
      }

      var16 = Math.max(var5, var9 * var5);
      Integer var28 = var9;
      this.f_super[6] = var28;
      Float var29 = var16;
      this.f_super[5] = var29;
      return new Source576d(var16, (var17 != 0));
   }

   private boolean m_super(Source7061 var1, Source7069 var2, float var3, boolean var4, boolean var5, boolean var6) {
      if (var5 || var3 <= 1.65F || var1.m_while().m_super() < 42L) {
         return false;
      } else if (var2.m_protected() || var2.m_const()) {
         return true;
      } else if (!var2.m_static() && var3 > 3.4F) {
         return true;
      } else if (var6 && var3 > 2.4F) {
         return true;
      } else {
         return var4 && var3 > 5.0F ? Math.random() < 0.64F : (Integer)((Integer)this.f_super[7]) >= 2 && var3 > 4.2F || var3 > 10.0F && Math.random() < 0.34F;
      }
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ -930964161;
   }

   private void m_super(long var1, Source7069 var3, float var4, boolean var5) {
      int var6 = !var3.m_const() && !var3.m_protected() && var3.m_static() && !(var4 > 12.0F) ? 0 : 1;
      Float var11 = Source5771.randomRange(var6 != 0 ? 1.34F : 1.08F, var6 != 0 ? 2.18F : 1.62F);
      this.f_super[3] = var11;
      Float var12 = Source5771.randomRange(var6 != 0 ? 0.46F : 0.3F, var5 ? 0.82F : (var6 != 0 ? 0.74F : 0.58F));
      this.f_super[4] = var12;
      Long var13 = var1;
      this.f_super[1] = var13;
      Long var14 = var1 + (long)Source5771.randomRange(var6 != 0 ? 58.0 : 46.0, var6 != 0 ? 128.0 : 96.0);
      this.f_super[2] = var14;
      Long var15 = var1 + (long)Source5771.randomRange(var6 != 0 ? 120.0 : 185.0, var6 != 0 ? 420.0 : 680.0);
      this.f_super[0] = var15;
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ 5261775793573699317L;
   }

   public Source5750() {
      this.m_double();
      Float var5 = 1.0F;
      this.f_super[3] = var5;
      Float var6 = 0.0F;
      this.f_super[4] = var6;
   }

   static {
      ntfClinit();
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[33];
        short[] sArray2 = f_static = sArray;
        sArray2[0] = 3;
        sArray2[1] = 4;
        sArray2[2] = 0;
        sArray2[3] = 1;
        sArray2[4] = 2;
        sArray2[5] = 3;
        sArray2[6] = 4;
        sArray2[7] = 5;
        sArray2[8] = 6;
        sArray2[9] = 7;
        sArray2[10] = 6;
        sArray2[11] = 7;
        sArray2[12] = 7;
        sArray2[13] = 7;
        sArray2[14] = 2;
        sArray2[15] = 0;
        sArray2[16] = 1;
        sArray2[17] = 2;
        sArray2[18] = 1;
        sArray2[19] = 3;
        sArray2[20] = 4;
        sArray2[21] = 3;
        sArray2[22] = 7;
        sArray2[23] = 7;
        sArray2[24] = 6;
        sArray2[25] = 6;
        sArray2[26] = 5;
        sArray2[27] = 7;
        sArray2[28] = 3;
        sArray2[29] = 4;
        sArray2[30] = 1;
        sArray2[31] = 2;
        sArray2[32] = 0;
        byte[] byArray = new byte[10];
        byte[] byArray2 = f_transient = byArray;
        byArray2[0] = 2;
        byArray2[1] = -1;
        byArray2[2] = 2;
        byArray2[3] = 8;
        byArray2[4] = 2;
        byArray2[5] = 3;
        byArray2[6] = 4;
        byArray2[7] = 5;
        byArray2[8] = 6;
        byArray2[9] = 7;
        double[] dArray = new double[25];
        double[] dArray2 = f_try = dArray;
        dArray2[0] = 0.42f;
        dArray2[1] = 1.08f;
        dArray2[2] = -2.0;
        dArray2[3] = 2.0;
        dArray2[4] = 1.0;
        dArray2[5] = 6.0;
        dArray2[6] = 3.0;
        dArray2[7] = 0.5;
        dArray2[8] = 0.64f;
        dArray2[9] = 0.34f;
        dArray2[10] = 1.34f;
        dArray2[11] = 1.08f;
        dArray2[12] = 2.18f;
        dArray2[13] = 1.62f;
        dArray2[14] = 0.46f;
        dArray2[15] = 0.3f;
        dArray2[16] = 0.82f;
        dArray2[17] = 58.0;
        dArray2[18] = 46.0;
        dArray2[19] = 128.0;
        dArray2[20] = 96.0;
        dArray2[21] = 120.0;
        dArray2[22] = 185.0;
        dArray2[23] = 420.0;
        dArray2[24] = 680.0;
        float[] fArray = new float[25];
        float[] fArray2 = f_double = fArray;
        fArray2[0] = 1.0f;
        fArray2[1] = 0.0f;
        fArray2[2] = 1.0f;
        fArray2[3] = 0.0f;
        fArray2[4] = 0.0f;
        fArray2[5] = 0.0f;
        fArray2[6] = 1.0f;
        fArray2[7] = 1.0f;
        fArray2[8] = 0.34f;
        fArray2[9] = 1.0f;
        fArray2[10] = 0.18f;
        fArray2[11] = 4.0f;
        fArray2[12] = 0.0f;
        fArray2[13] = 1.65f;
        fArray2[14] = 3.4f;
        fArray2[15] = 2.4f;
        fArray2[16] = 5.0f;
        fArray2[17] = 4.2f;
        fArray2[18] = 10.0f;
        fArray2[19] = 12.0f;
        fArray2[20] = 0.74f;
        fArray2[21] = 0.58f;
        fArray2[22] = 0.0f;
        fArray2[23] = 0.0f;
        fArray2[24] = 0.0f;
        long[] lArray = new long[8];
        long[] lArray2 = f_long = lArray;
        lArray2[0] = 0L;
        lArray2[1] = 0L;
        lArray2[2] = 0L;
        lArray2[3] = 1L;
        lArray2[4] = 42L;
        lArray2[5] = 0L;
        lArray2[6] = 0L;
        lArray2[7] = 0L;
        boolean[] blArray = new boolean[30];
        boolean[] blArray2 = f_while = blArray;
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
        blArray2[10] = true;
        blArray2[11] = true;
        blArray2[12] = false;
        blArray2[13] = true;
        blArray2[14] = true;
        blArray2[15] = true;
        blArray2[16] = false;
        blArray2[17] = true;
        blArray2[18] = true;
        blArray2[19] = true;
        blArray2[20] = true;
        blArray2[21] = false;
        blArray2[22] = true;
        blArray2[23] = false;
        blArray2[24] = true;
        blArray2[25] = false;
        blArray2[26] = false;
        blArray2[27] = true;
        blArray2[28] = false;
        blArray2[29] = false;
    }
}
