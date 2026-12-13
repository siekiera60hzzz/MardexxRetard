package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source5770 {
   private static double[] f_while;
   private static byte[] f_static;
   private static float[] f_try;
   private static boolean[] f_long;
   public Object[] f_super;
   private static short[] f_transient;

   private float m_super(float var1, float var2, double var3, float var5, boolean var6, boolean var7) {
      if (var3 <= 1.0E-5) {
         return var1;
      }

      float var8 = var1 + this.m_super(var6);
      if (Math.abs(var8) <= 1.0E-4F) {
         return 0.0F;
      }

      float var9 = Math.signum(var8);
      int var10 = Math.round(Math.abs(var8) / (float)var3);
      int var11 = Math.signum(var2) == var9 && Math.abs(var2) > var5 * (var7 ? 0.62F : 1.08F) && Math.abs(var1) > var5 * 0.48F ? 1 : 0;
      if (var10 == 0 && var11 != 0) {
         var10 = 1;
      }

      if (var10 == 0) {
         this.m_while(var6, OOCJ.m_super(var8, -var5 * 1.35F, var5 * 1.35F));
         return 0.0F;
      }

      float var12 = var9 * var10 * (float)var3;
      if (Math.signum(var2) == var9 && Math.abs(var12) > Math.abs(var2) && Math.abs(var2) > var5 * 0.65F) {
         var12 = var2;
      }

      this.m_while(var6, OOCJ.m_super(var8 - var12, -var5 * 1.65F, var5 * 1.65F));
      return var12;
   }

   public void m_super() {
      Float var5 = 0.0F;
      this.f_super[0] = var5;
      Float var6 = 0.0F;
      this.f_super[1] = var6;
      Float var7 = 0.0F;
      this.f_super[2] = var7;
      Float var8 = 0.0F;
      this.f_super[3] = var8;
   }

   private void m_super(boolean var1, float var2) {
      if (var1) {
         Float var7 = var2;
         this.f_super[2] = var7;
      } else {
         Float var8 = var2;
         this.f_super[3] = var8;
      }
   }

   private float m_super(float var1, float var2, boolean var3, boolean var4, boolean var5) {
      float var6 = var3 ? 1.0F : 0.62F;
      float var7 = var4 ? 7.4F : (var5 ? 1.85F : 3.25F);
      float var8 = var4 ? 0.58F : (var5 ? 0.24F : 0.36F);
      return var1 * var6 * var7 + Math.abs(var2) * var8;
   }

   public Source5757 m_super(float var1, float var2, float var3, float var4, double var5, boolean var7, boolean var8, boolean var9) {
      float var10 = (float)Math.max(var5, 0.035F);
      float var11 = this.m_super(var1, var3, var5, var10, true, var8, var9);
      float var12 = var7 ? 0.0F : this.m_super(var2, var4, var5, var10, false, var8, var9);
      return new Source5757(var11, var12);
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ -7084341476342811281L;
   }

   private float m_super(boolean var1) {
      return var1 ? (Float)((Float)this.f_super[0]) : (Float)((Float)this.f_super[1]);
   }

   private float m_super(float var1, float var2, double var3, float var5, boolean var6, boolean var7, boolean var8) {
      if (!(Math.abs(var1) <= 1.0E-4F) && !(Math.abs(var2) <= 1.0E-4F)) {
         float var12 = Math.signum(var1);
         float var13 = this.m_while(var6);
         if (Math.signum(var13) != var12) {
            var13 = 0.0F;
            this.m_while(var6, 0.0F);
         }

         float var9;
         float var10;
         float var11;
         if (Math.abs(
               var11 = var13
                  + OOCJ.m_super(
                     (var10 = var12 * Math.min(Math.abs(var2), Math.abs(var1))) - var13, -(var9 = this.m_super(var5, var10, var6, var7, var8)), var9
                  )
            )
            > Math.abs(var1)) {
            var11 = var1;
         }

         float var14 = this.m_super(var11, var1, var3, var5, var6, var7);
         this.m_super(var6, var14);
         return var14;
      } else {
         this.m_super(var6, this.m_while(var6) * 0.35F);
         this.m_while(var6, this.m_super(var6) * 0.45F);
         return 0.0F;
      }
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ -123830252;
   }

   private void m_while() {
      Object[] var1 = this.f_super;
      if (var1 == null) {
         byte[] var2 = f_static;
         Object[] var3 = new Object[4];
         this.f_super = var3;
         Object[] var4 = this.f_super;
         boolean[] var5 = f_long;
         float[] var6 = f_try;
         Float var7 = 0.0F;
         var4[0] = var7;
         boolean[] var8 = f_long;
         float[] var9 = f_try;
         Float var10 = 0.0F;
         var4[1] = var10;
         byte[] var11 = f_static;
         float[] var12 = f_try;
         Float var13 = 0.0F;
         var4[2] = var13;
         byte[] var14 = f_static;
         float[] var15 = f_try;
         Float var16 = 0.0F;
         var4[3] = var16;
      }
   }

   private void m_while(boolean var1, float var2) {
      if (var1) {
         Float var7 = var2;
         this.f_super[0] = var7;
      } else {
         Float var8 = var2;
         this.f_super[1] = var8;
      }
   }

   private float m_while(boolean var1) {
      return var1 ? (Float)((Float)this.f_super[2]) : (Float)((Float)this.f_super[3]);
   }

   public Source5770() {
      this.m_while();
   }

   static {
      ntfClinit();
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[12];
        short[] sArray2 = f_transient = sArray;
        sArray2[0] = 0;
        sArray2[1] = 1;
        sArray2[2] = 2;
        sArray2[3] = 3;
        sArray2[4] = 2;
        sArray2[5] = 3;
        sArray2[6] = 2;
        sArray2[7] = 3;
        sArray2[8] = 0;
        sArray2[9] = 1;
        sArray2[10] = 0;
        sArray2[11] = 1;
        byte[] byArray = new byte[3];
        byte[] byArray2 = f_static = byArray;
        byArray2[0] = 4;
        byArray2[1] = 2;
        byArray2[2] = 3;
        double[] dArray = new double[2];
        double[] dArray2 = f_while = dArray;
        dArray2[0] = 0.035f;
        dArray2[1] = 1.0E-5;
        float[] fArray = new float[35];
        float[] fArray2 = f_try = fArray;
        fArray2[0] = 0.0f;
        fArray2[1] = 0.0f;
        fArray2[2] = 0.0f;
        fArray2[3] = 0.0f;
        fArray2[4] = 0.0f;
        fArray2[5] = 1.0E-4f;
        fArray2[6] = 1.0E-4f;
        fArray2[7] = 0.35f;
        fArray2[8] = 0.45f;
        fArray2[9] = 0.0f;
        fArray2[10] = 0.0f;
        fArray2[11] = 0.0f;
        fArray2[12] = 1.0f;
        fArray2[13] = 0.62f;
        fArray2[14] = 7.4f;
        fArray2[15] = 1.85f;
        fArray2[16] = 3.25f;
        fArray2[17] = 0.58f;
        fArray2[18] = 0.24f;
        fArray2[19] = 0.36f;
        fArray2[20] = 1.0E-4f;
        fArray2[21] = 0.0f;
        fArray2[22] = 0.62f;
        fArray2[23] = 1.08f;
        fArray2[24] = 0.48f;
        fArray2[25] = 1.35f;
        fArray2[26] = 1.35f;
        fArray2[27] = 0.0f;
        fArray2[28] = 0.65f;
        fArray2[29] = 1.65f;
        fArray2[30] = 1.65f;
        fArray2[31] = 0.0f;
        fArray2[32] = 0.0f;
        fArray2[33] = 0.0f;
        fArray2[34] = 0.0f;
        boolean[] blArray = new boolean[7];
        boolean[] blArray2 = f_long = blArray;
        blArray2[0] = true;
        blArray2[1] = false;
        blArray2[2] = true;
        blArray2[3] = false;
        blArray2[4] = true;
        blArray2[5] = false;
        blArray2[6] = true;
    }
}
