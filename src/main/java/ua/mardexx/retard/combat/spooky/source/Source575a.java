package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source575a {
   private static float[] f_while;
   private static byte[] f_static;
   private static long[] f_try;
   private static boolean[] f_long;
   private static double[] f_transient;
   private static short[] f_double;
   public Object[] f_super;

   private void m_double() {
      Object[] var1 = this.f_super;
      if (var1 == null) {
         byte[] var2 = f_static;
         Object[] var3 = new Object[8];
         this.f_super = var3;
         Object[] var4 = this.f_super;
         boolean[] var5 = f_long;
         long[] var6 = f_try;
         Long var7 = 0L;
         var4[0] = var7;
         boolean[] var8 = f_long;
         float[] var9 = f_while;
         Float var10 = 0.0F;
         var4[1] = var10;
         byte[] var11 = f_static;
         float[] var12 = f_while;
         Float var13 = 0.0F;
         var4[2] = var13;
         byte[] var14 = f_static;
         boolean[] var15 = f_long;
         Integer var16 = 0;
         var4[3] = var16;
         byte[] var17 = f_static;
         boolean[] var18 = f_long;
         Integer var19 = 0;
         var4[4] = var19;
         byte[] var20 = f_static;
         boolean[] var21 = f_long;
         Integer var22 = 0;
         var4[5] = var22;
         byte[] var23 = f_static;
         boolean[] var24 = f_long;
         Integer var25 = 0;
         var4[6] = var25;
         byte[] var26 = f_static;
         boolean[] var27 = f_long;
         Integer var28 = 0;
         var4[7] = var28;
      }
   }

   private float m_super(float var1, float var2, float var3) {
      if (Math.abs(var2) <= var3 * 2.0F) {
         return var1;
      }

      float var4 = Math.max(var3, Math.abs(var2) - var3 * Source5771.randomRange(0.9, 2.6));
      return OOCJ.m_super(var1, -var4, var4);
   }

   private cg m_super(Source7061 var1, ORn var2, cg var3, cg var4, float var5, float var6, float var7, boolean var8, boolean var9, boolean var10) {
      if (var9 && Math.abs(var5) + Math.abs(var6) < var7 * 0.8F) {
         return var4;
      } else {
         float var11 = Math.abs(var5) > 1.0E-4F ? Math.signum(var5) : (Math.random() > 0.5 ? 1.0F : -1.0F);
         float var12 = Math.abs(var6) > 1.0E-4F ? Math.signum(var6) : (Math.random() > 0.5 ? 1.0F : -1.0F);
         float var13 = var11 * var7 * Source5771.randomRange(0.54, var10 ? 3.25 : 1.72) + (Float)((Float)this.f_super[1]);
         float var14 = var8 ? 0.0F : var12 * var7 * Source5771.randomRange(0.22, var10 ? 1.08 : 0.58) + (Float)((Float)this.f_super[2]);
         cg var15 = new cg(
            var3.m_protected() + this.m_super(var5 + var13, var5, var7), OOCJ.m_super(var3.m_super() + this.m_super(var6 + var14, var6, var7), -90.0F, 90.0F)
         );
         if (var1.m_super(var2, var15)) {
            return var15;
         } else {
            return var9 && var1.m_super(var2, var3) ? var3 : var4;
         }
      }
   }

   private int m_super(float var1, float var2) {
      return Math.abs(var1) <= 1.0E-4F ? 0 : Math.round(var1 / var2);
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ 1437059387335858876L;
   }

   public Source5765 m_super(Source7061 var1, ORn var2, cg var3, cg var4, float var5, float var6, boolean var7, boolean var8, boolean var9) {
      double var10 = Source576f.m_super();
      float var12 = (float)Math.max(var10, 0.035F);
      long var13 = System.currentTimeMillis();
      this.m_super(var13, var12, var7);
      float var15 = Source576f.m_super(var3.m_protected(), var4.m_protected());
      float var16 = var8 ? 0.0F : var4.m_super() - var3.m_super();
      int var17 = this.m_super(var15, var12);
      int var18 = this.m_super(var16, var12);
      int var10001;
      if (var17 != (Integer)((Integer)this.f_super[3]) || var18 != (Integer)((Integer)this.f_super[4]) || var17 == 0 && var18 == 0) {
         var10001 = 0;
      } else {
         int var10003 = (Integer)((Integer)this.f_super[7]) + 1;
         var10001 = var10003;
         Integer var26 = var10003;
         this.f_super[7] = var26;
      }

      Integer var27 = var10001;
      this.f_super[7] = var27;
      cg var19 = var4;
      if ((Integer)((Integer)this.f_super[7]) >= 4 || var7 && (Integer)((Integer)this.f_super[7]) >= 2 || var7 && Math.random() < 0.16) {
         var19 = this.m_super(var1, var2, var3, var4, var15, var16, var12, var8, var9, var7);
         var15 = Source576f.m_super(var3.m_protected(), var19.m_protected());
         var16 = var8 ? 0.0F : var19.m_super() - var3.m_super();
         var17 = this.m_super(var15, var12);
         var18 = this.m_super(var16, var12);
      }

      float var20 = this.m_super(var5, var12, true, var7);
      float var21 = var8 ? var12 : this.m_super(var6, var12, false, var7);
      Integer var28 = var17;
      this.f_super[3] = var28;
      Integer var29 = var18;
      this.f_super[4] = var29;
      return new Source5765(var19, var20, var21);
   }

   public void m_super(cg var1) {
      Long var6 = 0L;
      this.f_super[0] = var6;
      Float var7 = 0.0F;
      this.f_super[1] = var7;
      Float var8 = 0.0F;
      this.f_super[2] = var8;
      Integer var9 = 0;
      this.f_super[3] = var9;
      Integer var10 = 0;
      this.f_super[4] = var10;
      Integer var11 = 0;
      this.f_super[5] = var11;
      Integer var12 = 0;
      this.f_super[6] = var12;
      Integer var13 = 0;
      this.f_super[7] = var13;
   }

   private void m_super(long var1, float var3, boolean var4) {
      if (var1 >= (Long)((Long)this.f_super[0])) {
         Float var9 = Source5771.randomRange(-var3 * (var4 ? 1.55F : 0.9F), var3 * (var4 ? 1.85F : 0.92F));
         this.f_super[1] = var9;
         Float var10 = Source5771.randomRange(-var3 * (var4 ? 0.48F : 0.32F), var3 * (var4 ? 0.48F : 0.32F));
         this.f_super[2] = var10;
         Long var11 = var1 + (long)Source5771.randomRange(var4 ? 70.0 : 180.0, var4 ? 190.0 : 420.0);
         this.f_super[0] = var11;
      }
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ -344911995;
   }

   private float m_super(float var1, float var2, boolean var3, boolean var4) {
      int var6 = Math.max(1, Math.round(var1 / var2));
      int var5 = var3 ? (Integer)((Integer)this.f_super[5]) : (Integer)((Integer)this.f_super[6]);
      if (var6 == var5 && var4 && Math.random() < 0.46F) {
         int var8 = Math.random() > 0.5 ? 1 : -1;
         int var9 = var4 ? 3 : 1;
         var6 = Math.max(1, var6 + var8 * Math.max(1, Math.round(Source5771.randomRange(1.0, var9))));
      }

      if (var3) {
         Integer var14 = var6;
         this.f_super[5] = var14;
      } else {
         Integer var15 = var6;
         this.f_super[6] = var15;
      }

      return var6 * var2;
   }

   public Source575a() {
      this.m_double();
   }

   static {
      ntfClinit();
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[27];
        short[] sArray2 = f_double = sArray;
        sArray2[0] = 0;
        sArray2[1] = 1;
        sArray2[2] = 2;
        sArray2[3] = 3;
        sArray2[4] = 4;
        sArray2[5] = 5;
        sArray2[6] = 6;
        sArray2[7] = 7;
        sArray2[8] = 3;
        sArray2[9] = 4;
        sArray2[10] = 7;
        sArray2[11] = 7;
        sArray2[12] = 7;
        sArray2[13] = 7;
        sArray2[14] = 7;
        sArray2[15] = 3;
        sArray2[16] = 4;
        sArray2[17] = 1;
        sArray2[18] = 2;
        sArray2[19] = 0;
        sArray2[20] = 1;
        sArray2[21] = 2;
        sArray2[22] = 0;
        sArray2[23] = 5;
        sArray2[24] = 6;
        sArray2[25] = 5;
        sArray2[26] = 6;
        byte[] byArray = new byte[11];
        byte[] byArray2 = f_static = byArray;
        byArray2[0] = 4;
        byArray2[1] = 2;
        byArray2[2] = -1;
        byArray2[3] = 3;
        byArray2[4] = 8;
        byArray2[5] = 2;
        byArray2[6] = 3;
        byArray2[7] = 4;
        byArray2[8] = 5;
        byArray2[9] = 6;
        byArray2[10] = 7;
        double[] dArray = new double[19];
        double[] dArray2 = f_transient = dArray;
        dArray2[0] = 0.035f;
        dArray2[1] = 0.16;
        dArray2[2] = 0.5;
        dArray2[3] = 0.5;
        dArray2[4] = 0.54;
        dArray2[5] = 3.25;
        dArray2[6] = 1.72;
        dArray2[7] = 0.22;
        dArray2[8] = 1.08;
        dArray2[9] = 0.58;
        dArray2[10] = 70.0;
        dArray2[11] = 180.0;
        dArray2[12] = 190.0;
        dArray2[13] = 420.0;
        dArray2[14] = 0.46f;
        dArray2[15] = 0.5;
        dArray2[16] = 1.0;
        dArray2[17] = 0.9;
        dArray2[18] = 2.6;
        long[] lArray = new long[2];
        long[] lArray2 = f_try = lArray;
        lArray2[0] = 0L;
        lArray2[1] = 0L;
        float[] fArray = new float[26];
        float[] fArray2 = f_while = fArray;
        fArray2[0] = 0.0f;
        fArray2[1] = 0.0f;
        fArray2[2] = 0.0f;
        fArray2[3] = 0.0f;
        fArray2[4] = 0.8f;
        fArray2[5] = 1.0E-4f;
        fArray2[6] = 1.0f;
        fArray2[7] = -1.0f;
        fArray2[8] = 1.0E-4f;
        fArray2[9] = 1.0f;
        fArray2[10] = -1.0f;
        fArray2[11] = 0.0f;
        fArray2[12] = -90.0f;
        fArray2[13] = 90.0f;
        fArray2[14] = 1.55f;
        fArray2[15] = 0.9f;
        fArray2[16] = 1.85f;
        fArray2[17] = 0.92f;
        fArray2[18] = 0.48f;
        fArray2[19] = 0.32f;
        fArray2[20] = 0.48f;
        fArray2[21] = 0.32f;
        fArray2[22] = 2.0f;
        fArray2[23] = 1.0E-4f;
        fArray2[24] = 0.0f;
        fArray2[25] = 0.0f;
        boolean[] blArray = new boolean[22];
        boolean[] blArray2 = f_long = blArray;
        blArray2[0] = false;
        blArray2[1] = false;
        blArray2[2] = false;
        blArray2[3] = false;
        blArray2[4] = false;
        blArray2[5] = true;
        blArray2[6] = false;
        blArray2[7] = true;
        blArray2[8] = false;
        blArray2[9] = true;
        blArray2[10] = true;
        blArray2[11] = true;
        blArray2[12] = true;
        blArray2[13] = true;
        blArray2[14] = false;
        blArray2[15] = false;
        blArray2[16] = true;
        blArray2[17] = false;
        blArray2[18] = false;
        blArray2[19] = false;
        blArray2[20] = false;
        blArray2[21] = false;
    }
}
