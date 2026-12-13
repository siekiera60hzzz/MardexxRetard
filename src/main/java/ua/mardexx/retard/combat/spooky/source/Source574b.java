package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source574b {
   private static float[] f_while;
   private static byte[] f_static;
   private static double[] f_try;
   private static short[] f_long;
   private static boolean[] f_transient;
   public Object[] f_super;

   private void m_double() {
      if (this.f_super == null) {
         byte[] var1 = f_static;
         Object[] var2 = new Object[3];
         this.f_super = var2;
         Object[] var3 = this.f_super;
         boolean[] var4 = f_transient;
         boolean[] var5 = f_transient;
         Integer var6 = 0;
         var3[0] = var6;
         boolean[] var7 = f_transient;
         boolean[] var8 = f_transient;
         Integer var9 = 0;
         var3[1] = var9;
         byte[] var10 = f_static;
         boolean[] var11 = f_transient;
         Boolean var12 = false;
         var3[2] = var12;
      }
   }

   public void m_super() {
      Integer var5 = 0;
      this.f_super[0] = var5;
      Integer var6 = 0;
      this.f_super[1] = var6;
      Boolean var7 = false;
      this.f_super[2] = var7;
   }

   private float m_super(float var1, double var2) {
      if (!(Math.abs(var1) <= 1.0E-4F) && !(var2 <= 1.0E-5)) {
         int var4 = Math.round(var1 / (float)var2);
         if (var4 == 0) {
            var4 = var1 > 0.0F ? 1 : -1;
         }

         return var4 * (float)var2;
      } else {
         return var1;
      }
   }

   private boolean m_super(cg var1, cg var2, float var3) {
      int var4 = this.m_super(Source576f.m_super(var2.m_protected(), var1.m_protected()), var3);
      int var5 = this.m_super(var1.m_super() - var2.m_super(), var3);
      return var4 != (Integer)((Integer)this.f_super[0]) && var5 != (Integer)((Integer)this.f_super[1]);
   }

   private void m_super(int var1, int var2) {
      Integer var7 = var1;
      this.f_super[0] = var7;
      Integer var8 = var2;
      this.f_super[1] = var8;
      Boolean var9 = true;
      this.f_super[2] = var9;
   }

   public cg m_super(Source7061 var1, ORn var2, cg var3, cg var4, cg var5, double var6, boolean var8, boolean var9) {
      if (var3 != null && var4 != null && var5 != null) {
         float var10 = (float)Math.max(var6, 0.035F);
         int var11 = this.m_super(Source576f.m_super(var3.m_protected(), var5.m_protected()), var10);
         int var12 = this.m_super(var5.m_super() - var3.m_super(), var10);
         if ((Boolean)((Boolean)this.f_super[2]) && this.m_while(var11, var12)) {
            cg var13 = this.m_super(var1, var2, var3, var4, var6, var10, var8, var9, var11, var12);
            if (var13 != null) {
               var11 = this.m_super(Source576f.m_super(var3.m_protected(), var13.m_protected()), var10);
               var12 = this.m_super(var13.m_super() - var3.m_super(), var10);
               this.m_super(var11, var12);
               return var13;
            } else {
               this.m_super(var11, var12);
               return var5;
            }
         } else {
            this.m_super(var11, var12);
            return var5;
         }
      } else {
         return var5;
      }
   }

   private boolean m_super(Source7061 var1, ORn var2, cg var3, boolean var4, boolean var5) {
      return var3 != null && (!var4 || var5 || var1.m_super(var2, var3));
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ 997421680;
   }

   private int[] m_super(boolean var1, int var2) {
      return !var1 ? new int[]{0} : new int[]{var2, -var2, var2 * 2, -var2 * 2, var2 * 3, -var2 * 3, var2 * 4, -var2 * 4};
   }

   private float m_super(float var1, float var2, float var3, boolean var4) {
      float var5 = Math.abs(var2);
      float var6 = var4 ? 0.85F : 0.45F;
      if (var5 <= var3 * var6) {
         return OOCJ.m_super(var1, -var3 * (var4 ? 4.0F : 2.0F), var3 * (var4 ? 4.0F : 2.0F));
      }

      float var7 = Math.max(var3, Math.abs(var2) + var3 * (var4 ? 1.6F : 0.85F));
      return OOCJ.m_super(var1, -var7, var7);
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ 6055609870215425756L;
   }

   private cg m_super(cg var1, cg var2, double var3, float var5, int var6, int var7) {
      float var8 = Source576f.m_super(var1.m_protected(), var2.m_protected());
      float var9 = var2.m_super() - var1.m_super();
      float var10 = this.m_super(var6 * var5, var8, var5, true);
      float var11 = this.m_super(var7 * var5, var9, var5, false);
      return new cg(var1.m_protected() + this.m_super(var10, var3), OOCJ.m_super(var1.m_super() + this.m_super(var11, var3), -90.0F, 90.0F));
   }

   private cg m_super(Source7061 var1, ORn var2, cg var3, cg var4, double var5, float var7, boolean var8, boolean var9, int var10, int var11) {
      int var13 = this.m_super(var10, Source576f.m_super(var3.m_protected(), var4.m_protected()));
      int var14 = this.m_super(var11, var4.m_super() - var3.m_super());
      int[] var15 = this.m_super(var10 == (Integer)((Integer)this.f_super[0]), var13);

      for (int var19 : this.m_super(var11 == (Integer)((Integer)this.f_super[1]), var14)) {
         for (int var23 : var15) {
            int var24;
            int var25;
            cg var26;
            if ((var23 != 0 || var19 != 0)
               && this.m_super(var1, var2, var26 = this.m_super(var3, var4, var5, var7, var25 = var10 + var23, var24 = var11 + var19), var8, var9)
               && this.m_super(var26, var3, var7)) {
               return var26;
            }
         }
      }

      return null;
   }

   private int m_super(int var1, float var2) {
      if (var1 != 0) {
         return var1 > 0 ? 1 : -1;
      } else if (Math.abs(var2) > 1.0E-4F) {
         return var2 > 0.0F ? 1 : -1;
      } else {
         return Math.random() > 0.5 ? 1 : -1;
      }
   }

   private int m_super(float var1, float var2) {
      return Math.abs(var1) <= 1.0E-4F ? 0 : Math.round(var1 / var2);
   }

   private boolean m_while(int var1, int var2) {
      return var1 == (Integer)((Integer)this.f_super[0]) || var2 == (Integer)((Integer)this.f_super[1]);
   }

   public Source574b() {
      this.m_double();
   }

   static {
      ntfClinit();
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[13];
        short[] sArray2 = f_long = sArray;
        sArray2[0] = 0;
        sArray2[1] = 1;
        sArray2[2] = 2;
        sArray2[3] = 2;
        sArray2[4] = 0;
        sArray2[5] = 1;
        sArray2[6] = 0;
        sArray2[7] = 1;
        sArray2[8] = 0;
        sArray2[9] = 1;
        sArray2[10] = 0;
        sArray2[11] = 1;
        sArray2[12] = 2;
        byte[] byArray = new byte[19];
        byte[] byArray2 = f_static = byArray;
        byArray2[0] = 8;
        byArray2[1] = 2;
        byArray2[2] = 2;
        byArray2[3] = 3;
        byArray2[4] = 2;
        byArray2[5] = 4;
        byArray2[6] = 3;
        byArray2[7] = 5;
        byArray2[8] = 3;
        byArray2[9] = 6;
        byArray2[10] = 4;
        byArray2[11] = 7;
        byArray2[12] = 4;
        byArray2[13] = -1;
        byArray2[14] = -1;
        byArray2[15] = -1;
        byArray2[16] = -1;
        byArray2[17] = 3;
        byArray2[18] = 2;
        double[] dArray = new double[3];
        double[] dArray2 = f_try = dArray;
        dArray2[0] = 0.035f;
        dArray2[1] = 1.0E-5;
        dArray2[2] = 0.5;
        float[] fArray = new float[15];
        float[] fArray2 = f_while = fArray;
        fArray2[0] = -90.0f;
        fArray2[1] = 90.0f;
        fArray2[2] = 0.85f;
        fArray2[3] = 0.45f;
        fArray2[4] = 4.0f;
        fArray2[5] = 2.0f;
        fArray2[6] = 4.0f;
        fArray2[7] = 2.0f;
        fArray2[8] = 1.6f;
        fArray2[9] = 0.85f;
        fArray2[10] = 1.0E-4f;
        fArray2[11] = 0.0f;
        fArray2[12] = 1.0E-4f;
        fArray2[13] = 1.0E-4f;
        fArray2[14] = 0.0f;
        boolean[] blArray = new boolean[33];
        boolean[] blArray2 = f_transient = blArray;
        blArray2[0] = false;
        blArray2[1] = false;
        blArray2[2] = false;
        blArray2[3] = true;
        blArray2[4] = false;
        blArray2[5] = true;
        blArray2[6] = false;
        blArray2[7] = true;
        blArray2[8] = false;
        blArray2[9] = false;
        blArray2[10] = false;
        blArray2[11] = true;
        blArray2[12] = false;
        blArray2[13] = false;
        blArray2[14] = false;
        blArray2[15] = true;
        blArray2[16] = true;
        blArray2[17] = false;
        blArray2[18] = true;
        blArray2[19] = false;
        blArray2[20] = true;
        blArray2[21] = false;
        blArray2[22] = true;
        blArray2[23] = false;
        blArray2[24] = true;
        blArray2[25] = true;
        blArray2[26] = true;
        blArray2[27] = true;
        blArray2[28] = false;
        blArray2[29] = false;
        blArray2[30] = true;
        blArray2[31] = false;
        blArray2[32] = false;
    }
}
