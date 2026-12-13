package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source5753 {
   private static float[] f_while;
   private static byte[] f_static;
   private static short[] f_try;
   private static boolean[] f_long;
   private static double[] f_transient;
   private static int[] f_double;
   public Object[] f_super;
   private static long[] f_protected;

   private void m_long() {
      if (this.f_super == null) {
         byte[] var1 = f_static;
         Object[] var2 = new Object[2];
         this.f_super = var2;
         Object[] var3 = this.f_super;
         boolean[] var4 = f_long;
         boolean[] var5 = f_long;
         Integer var6 = 0;
         var3[1] = var6;
      }
   }

   private cg m_super(Source7061 var1, ORn var2, cg var3, cg var4, float var5, float var6, double var7, boolean var9, boolean var10) {
      if (var9 && !var10 && !var1.m_super(var2, var4)) {
         float[] var11 = new float[]{0.78372836F, 0.5273628F, 0.2927363F, 0.13726372F};

         for (float var15 : var11) {
            cg var16 = new cg(
               var3.m_protected() + this.m_super(var5 * var15, var7), OOCJ.m_super(var3.m_super() + this.m_super(var6 * var15, var7), -90.0F, 90.0F)
            );
            if (var1.m_super(var2, var16)) {
               return var16;
            }
         }

         return var3;
      } else {
         return var4;
      }
   }

   public void m_super() {
      Integer var5 = Integer.MIN_VALUE;
      this.f_super[1] = var5;
      ((Source5763)((Source5763)this.f_super[0])).m_super();
   }

   public Source576b m_super(
      Source7061 var1,
      ORn var2,
      cg var3,
      cg var4,
      cg var5,
      double var6,
      boolean var8,
      boolean var9,
      boolean var10,
      float var11,
      float var12,
      boolean var13,
      float var14,
      boolean var15
   ) {
      if (var1 != null && var2 != null && var3 != null && var4 != null && var5 != null) {
         long var16 = System.currentTimeMillis();
         this.m_super(var1, var3, var4, var5, var6, var11, var12, var13, var14, var15, var16);
         if (!((Source5763)((Source5763)this.f_super[0])).m_super(var16)) {
            return Source576b.m_super(var5, var11, var12);
         }

         Source5778 var18 = ((Source5763)((Source5763)this.f_super[0])).m_super(var3, var4, var5, var6, var8, var11, var12, var16);
         if (!var18.m_static()) {
            return Source576b.m_super(var5, var11, var12);
         }

         cg var19 = this.m_super(var1, var2, var5, var18.m_transient(), var18.m_super(), var18.m_try(), var6, var9, var10);
         return new Source576b(var19, var18.m_long(), var18.m_while(), true);
      } else {
         return Source576b.m_super(var5, var11, var12);
      }
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ 7909592338590862916L;
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ -842473950;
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

   private void m_super(Source7061 var1, cg var2, cg var3, cg var4, double var5, float var7, float var8, boolean var9, float var10, boolean var11, long var12) {
      int var14 = var1.m_long();
      if ((Integer)((Integer)this.f_super[1]) == Integer.MIN_VALUE) {
         Integer var20 = var14;
         this.f_super[1] = var20;
         if (var14 <= 0 || var1.m_while().m_super() > 90L) {
            return;
         }
      } else {
         if (var14 == (Integer)((Integer)this.f_super[1])) {
            return;
         }

         Integer var21 = var14;
         this.f_super[1] = var21;
      }

      if (var1.m_while().m_super() <= 90L) {
         float var15 = var9 ? OOCJ.m_super(0.38273627F + var10 * 0.7637284F + (var11 ? 0.32736284F : 0.0F), 0.0F, 1.0F) : 0.0F;
         ((Source5763)((Source5763)this.f_super[0])).m_super(var12, var2, var3, var4, var5, var7, var8, var9, var15, var11);
      }
   }

   public Source5753() {
      this.m_long();
      Source5763 var5 = new Source5763();
      this.f_super[0] = var5;
      Integer var6 = Integer.MIN_VALUE;
      this.f_super[1] = var6;
   }

   static {
      ntfClinit();
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[11];
        short[] sArray2 = f_try = sArray;
        sArray2[0] = 0;
        sArray2[1] = 1;
        sArray2[2] = 1;
        sArray2[3] = 0;
        sArray2[4] = 0;
        sArray2[5] = 0;
        sArray2[6] = 1;
        sArray2[7] = 1;
        sArray2[8] = 1;
        sArray2[9] = 1;
        sArray2[10] = 0;
        byte[] byArray = new byte[5];
        byte[] byArray2 = f_static = byArray;
        byArray2[0] = 4;
        byArray2[1] = 2;
        byArray2[2] = 3;
        byArray2[3] = -1;
        byArray2[4] = 2;
        int[] nArray = new int[3];
        int[] nArray2 = f_double = nArray;
        nArray2[0] = Integer.MIN_VALUE;
        nArray2[1] = Integer.MIN_VALUE;
        nArray2[2] = Integer.MIN_VALUE;
        double[] dArray = new double[1];
        double[] dArray2 = f_transient = dArray;
        dArray2[0] = 1.0E-5;
        long[] lArray = new long[2];
        long[] lArray2 = f_protected = lArray;
        lArray2[0] = 90L;
        lArray2[1] = 90L;
        float[] fArray = new float[15];
        float[] fArray2 = f_while = fArray;
        fArray2[0] = 0.38273627f;
        fArray2[1] = 0.7637284f;
        fArray2[2] = 0.32736284f;
        fArray2[3] = 0.0f;
        fArray2[4] = 0.0f;
        fArray2[5] = 1.0f;
        fArray2[6] = 0.0f;
        fArray2[7] = 0.78372836f;
        fArray2[8] = 0.5273628f;
        fArray2[9] = 0.2927363f;
        fArray2[10] = 0.13726372f;
        fArray2[11] = -90.0f;
        fArray2[12] = 90.0f;
        fArray2[13] = 1.0E-4f;
        fArray2[14] = 0.0f;
        boolean[] blArray = new boolean[7];
        boolean[] blArray2 = f_long = blArray;
        blArray2[0] = true;
        blArray2[1] = false;
        blArray2[2] = true;
        blArray2[3] = false;
        blArray2[4] = true;
        blArray2[5] = true;
        blArray2[6] = false;
    }
}
