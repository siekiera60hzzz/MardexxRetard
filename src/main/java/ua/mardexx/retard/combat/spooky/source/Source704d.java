package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source704d {
   private static boolean[] f_static;
   private static double[] f_try;
   private static byte[] f_long;
   private static long[] f_transient;
   public static Object[] f_super;
   public Object[] f_while;
   private static short[] f_double;
   private static float[] f_protected;

   private void m_long() {
      if (this.f_while == null) {
         byte[] var1 = f_long;
         Object[] var2 = new Object[8];
         this.f_while = var2;
         Object[] var3 = this.f_while;
         boolean[] var4 = f_static;
         boolean[] var5 = f_static;
         Boolean var6 = false;
         var3[0] = var6;
         boolean[] var7 = f_static;
         boolean[] var8 = f_static;
         Boolean var9 = false;
         var3[1] = var9;
         byte[] var10 = f_long;
         boolean[] var11 = f_static;
         Boolean var12 = false;
         var3[2] = var12;
         byte[] var13 = f_long;
         double[] var14 = f_try;
         Double var15 = 0.0;
         var3[3] = var15;
         byte[] var16 = f_long;
         double[] var17 = f_try;
         Double var18 = 0.0;
         var3[4] = var18;
         byte[] var19 = f_long;
         double[] var20 = f_try;
         Double var21 = 0.0;
         var3[5] = var21;
         byte[] var22 = f_long;
         double[] var23 = f_try;
         Double var24 = 0.0;
         var3[6] = var24;
         byte[] var25 = f_long;
         long[] var26 = f_transient;
         Long var27 = 0L;
         var3[7] = var27;
      }
   }

   private OOjo m_super(OOjo var1, OOjo var2, OOjo var3) {
      OOjo var4 = var2.m_try(var1);
      double var5 = var4.m_double();
      if (var5 <= 1.0E-6) {
         return var1;
      }

      double var7 = var3.m_try(var1).m_while(var4) / var5;
      return var1.m_long(var4.m_super(OOCJ.m_super(var7, 0.0, 1.0)));
   }

   public boolean m_super() {
      return (Boolean)((Boolean)this.f_while[0]);
   }

   private boolean m_super(cg var1, OOCI var2, OOjo var3, float var4, boolean var5) {
      if (var5) {
         return false;
      }

      OOjo var6 = Source5771.direction(var1.m_super(), var1.m_protected());
      OOjo var7 = var3.m_long(var6.m_super(var4 + 1.35));
      OOjo var8 = this.m_super(var3, var7, var2.m_transient());
      OOjo var9 = new OOjo(
         OOCJ.m_super(var8.f_while, var2.f_super, var2.f_try),
         OOCJ.m_super(var8.f_static, var2.f_while, var2.f_long),
         OOCJ.m_super(var8.f_try, var2.f_static, var2.f_transient)
      );
      return var8.m_transient(var9) >= 1.0;
   }

   private double m_super(double var1, double var3, double var5, double var7, double var9) {
      double var11 = -((Double)((Double)this.f_while[5]) * var5 + (Double)((Double)this.f_while[6]) * var7) / var9;
      var11 = OOCJ.m_super(var11, 0.0, 1.0);
      double var13 = (Double)((Double)this.f_while[5]) + var5 * var11;
      double var15 = (Double)((Double)this.f_while[6]) + var7 * var11;
      return Math.hypot(var13, var15);
   }

   private void m_super(OOjo var1, double var2) {
      if ((Boolean)((Boolean)this.f_while[1])) {
         Double var8 = var2 - (Double)((Double)this.f_while[3]);
         this.f_while[4] = var8;
         Boolean var9 = true;
         this.f_while[2] = var9;
      }

      Boolean var10 = true;
      this.f_while[1] = var10;
      Double var11 = var2;
      this.f_while[3] = var11;
      Double var12 = ((yY)((uy)Source7061.f_super[0]).f_while[54]).UC() - var1.f_while;
      this.f_while[5] = var12;
      Double var13 = ((yY)((uy)Source7061.f_super[0]).f_while[54]).Pq() - var1.f_try;
      this.f_while[6] = var13;
   }

   public boolean m_super(
      Source7061 var1,
      ORn var2,
      cg var3,
      cg var4,
      OOCI var5,
      OOjo var6,
      OOjo var7,
      double var8,
      double var10,
      float var12,
      boolean var13,
      boolean var14,
      boolean var15,
      boolean var16
   ) {
      if (var1 != null && var2 != null && var3 != null && var4 != null && var5 != null && var6 != null && var7 != null) {
         boolean var17 = var1.m_super(var2, var4);
         int var18 = !var16 && !var17 ? 0 : 1;
         int var19 = var13 && this.m_super(var7, var8, var14) ? 1 : 0;
         long var20 = System.currentTimeMillis();
         if (var19 != 0 && var18 != 0 && var10 <= var12 + 1.35F) {
            Boolean var26 = true;
            this.f_while[0] = var26;
            Long var27 = var20 + 420L;
            this.f_while[7] = var27;
         } else if (var15 && var13 && var18 != 0 && var10 <= var12 + 1.25F) {
            Boolean var28 = true;
            this.f_while[0] = var28;
            Long var29 = var20 + 320L;
            this.f_while[7] = var29;
         }

         if (!(Boolean)((Boolean)this.f_while[0])) {
            this.m_super(var7, var8);
            return false;
         } else if (this.m_super(var3, var5, var6, var12, var16)) {
            this.m_while();
            this.m_super(var7, var8);
            return false;
         } else if (var20 > (Long)((Long)this.f_while[7])) {
            Boolean var30 = false;
            this.f_while[0] = var30;
            this.m_super(var7, var8);
            return false;
         } else {
            this.m_super(var7, var8);
            return var13 && var18 != 0;
         }
      } else {
         this.m_while();
         return false;
      }
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ 1124118475;
   }

   private boolean m_super(OOjo var1, double var2, boolean var4) {
      if (!(Boolean)((Boolean)this.f_while[1])) {
         return false;
      }

      double var5 = ((yY)((uy)Source7061.f_super[0]).f_while[54]).UC() - var1.f_while;
      double var7 = ((yY)((uy)Source7061.f_super[0]).f_while[54]).Pq() - var1.f_try;
      double var9 = var5 - (Double)((Double)this.f_while[5]);
      double var11 = var7 - (Double)((Double)this.f_while[6]);
      double var13 = var9 * var9 + var11 * var11;
      if (var13 < 0.0064) {
         return false;
      }

      int var15 = ((Double)this.f_while[5]) * var5 + ((Double)this.f_while[6]) * var7 <= 0.0 ? 1 : 0;
      double var16 = this.m_super(var5, var7, var9, var11, var13);
      double var18 = var4 ? 1.18 : 1.05;
      if (var16 > var18) {
         return false;
      }

      double var20 = var2 - (Double)((Double)this.f_while[3]);
      int var22 = ((Boolean)this.f_while[2]) && ((Double)this.f_while[4]) < -0.025 && var20 > 0.025 ? 1 : 0;
      int var23 = var15 != 0 && Math.min((Double)((Double)this.f_while[3]), var2) <= 1.65 ? 1 : 0;
      int var24 = Math.min((Double)((Double)this.f_while[3]), var2) <= 0.92 && var20 > 0.025 ? 1 : 0;
      return var22 != 0 || var23 != 0 || var24 != 0;
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ 6659728994137815074L;
   }

   public void m_while() {
      Boolean var5 = false;
      this.f_while[0] = var5;
      Boolean var6 = false;
      this.f_while[1] = var6;
      Boolean var7 = false;
      this.f_while[2] = var7;
      Double var8 = 0.0;
      this.f_while[3] = var8;
      Double var9 = 0.0;
      this.f_while[4] = var9;
      Double var10 = 0.0;
      this.f_while[5] = var10;
      Double var11 = 0.0;
      this.f_while[6] = var11;
      Long var12 = 0L;
      this.f_while[7] = var12;
   }

   public Source704d() {
      this.m_long();
   }

   static {
      ntfClinit();
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[46];
        short[] sArray2 = f_double = sArray;
        sArray2[0] = 0;
        sArray2[1] = 1;
        sArray2[2] = 2;
        sArray2[3] = 3;
        sArray2[4] = 4;
        sArray2[5] = 5;
        sArray2[6] = 6;
        sArray2[7] = 7;
        sArray2[8] = 0;
        sArray2[9] = 0;
        sArray2[10] = 7;
        sArray2[11] = 0;
        sArray2[12] = 7;
        sArray2[13] = 0;
        sArray2[14] = 7;
        sArray2[15] = 0;
        sArray2[16] = 1;
        sArray2[17] = 0;
        sArray2[18] = 54;
        sArray2[19] = 0;
        sArray2[20] = 54;
        sArray2[21] = 5;
        sArray2[22] = 6;
        sArray2[23] = 5;
        sArray2[24] = 6;
        sArray2[25] = 3;
        sArray2[26] = 2;
        sArray2[27] = 4;
        sArray2[28] = 3;
        sArray2[29] = 3;
        sArray2[30] = 5;
        sArray2[31] = 6;
        sArray2[32] = 5;
        sArray2[33] = 6;
        sArray2[34] = 1;
        sArray2[35] = 3;
        sArray2[36] = 4;
        sArray2[37] = 2;
        sArray2[38] = 1;
        sArray2[39] = 3;
        sArray2[40] = 0;
        sArray2[41] = 54;
        sArray2[42] = 5;
        sArray2[43] = 0;
        sArray2[44] = 54;
        sArray2[45] = 6;
        byte[] byArray = new byte[11];
        byte[] byArray2 = f_long = byArray;
        byArray2[0] = 8;
        byArray2[1] = 2;
        byArray2[2] = 3;
        byArray2[3] = 4;
        byArray2[4] = 5;
        byArray2[5] = 6;
        byArray2[6] = 7;
        byArray2[7] = 5;
        byArray2[8] = 2;
        byArray2[9] = 3;
        byArray2[10] = 4;
        double[] dArray = new double[28];
        double[] dArray2 = f_try = dArray;
        dArray2[0] = 0.0;
        dArray2[1] = 0.0;
        dArray2[2] = 0.0;
        dArray2[3] = 0.0;
        dArray2[4] = 0.0064;
        dArray2[5] = 0.0;
        dArray2[6] = 1.18;
        dArray2[7] = 1.05;
        dArray2[8] = -0.025;
        dArray2[9] = 0.025;
        dArray2[10] = 1.65;
        dArray2[11] = 0.92;
        dArray2[12] = 0.025;
        dArray2[13] = 0.0;
        dArray2[14] = 1.0;
        dArray2[15] = 1.35;
        dArray2[16] = 1.0;
        dArray2[17] = 1.0E-6;
        dArray2[18] = 0.0;
        dArray2[19] = 1.0;
        dArray2[20] = 0.0;
        dArray2[21] = 0.0;
        dArray2[22] = 0.0;
        dArray2[23] = 0.0;
        dArray2[24] = 1.05;
        dArray2[25] = 0.08;
        dArray2[26] = 0.025;
        dArray2[27] = 1.0;
        long[] lArray = new long[5];
        long[] lArray2 = f_transient = lArray;
        lArray2[0] = 0L;
        lArray2[1] = 420L;
        lArray2[2] = 320L;
        lArray2[3] = 0L;
        lArray2[4] = 420L;
        float[] fArray = new float[2];
        float[] fArray2 = f_protected = fArray;
        fArray2[0] = 1.35f;
        fArray2[1] = 1.25f;
        boolean[] blArray = new boolean[41];
        boolean[] blArray2 = f_static = blArray;
        blArray2[0] = false;
        blArray2[1] = false;
        blArray2[2] = false;
        blArray2[3] = false;
        blArray2[4] = true;
        blArray2[5] = false;
        blArray2[6] = true;
        blArray2[7] = false;
        blArray2[8] = true;
        blArray2[9] = true;
        blArray2[10] = false;
        blArray2[11] = false;
        blArray2[12] = false;
        blArray2[13] = true;
        blArray2[14] = false;
        blArray2[15] = false;
        blArray2[16] = false;
        blArray2[17] = false;
        blArray2[18] = true;
        blArray2[19] = false;
        blArray2[20] = false;
        blArray2[21] = true;
        blArray2[22] = false;
        blArray2[23] = true;
        blArray2[24] = false;
        blArray2[25] = true;
        blArray2[26] = false;
        blArray2[27] = true;
        blArray2[28] = false;
        blArray2[29] = false;
        blArray2[30] = true;
        blArray2[31] = false;
        blArray2[32] = true;
        blArray2[33] = true;
        blArray2[34] = false;
        blArray2[35] = false;
        blArray2[36] = true;
        blArray2[37] = false;
        blArray2[38] = false;
        blArray2[39] = false;
        blArray2[40] = true;
        byte[] byArray3 = f_long;
        Object[] objectArray = new Object[5];
        Object[] objectArray2 = f_super = objectArray;
        boolean[] blArray3 = f_static;
        double[] dArray3 = f_try;
        Double d = 1.05;
        objectArray2[0] = d;
        boolean[] blArray4 = f_static;
        double[] dArray4 = f_try;
        Double d2 = 0.08;
        objectArray2[1] = d2;
        byte[] byArray4 = f_long;
        double[] dArray5 = f_try;
        Double d3 = 0.025;
        objectArray2[2] = d3;
        byte[] byArray5 = f_long;
        double[] dArray6 = f_try;
        Double d4 = 1.0;
        objectArray2[3] = d4;
        byte[] byArray6 = f_long;
        long[] lArray3 = f_transient;
        Long l = 420L;
        objectArray2[4] = l;
    }
}
