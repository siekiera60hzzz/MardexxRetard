package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source7070 {
   private static double[] f_while;
   public static Object[] f_super;
   private static float[] f_static;
   private static short[] f_try;
   private static byte[] f_long;
   private static boolean[] f_transient;

   private boolean m_double() {
      return ((yY)((uy)Source7061.f_super[0]).f_while[54]).h_()
         || ((yY)((uy)Source7061.f_super[0]).f_while[54]).PW()
         || ((yY)((uy)Source7061.f_super[0]).f_while[54]).Pf()
         || ((yY)((uy)Source7061.f_super[0]).f_while[54]).Up()
         || ((yY)((uy)Source7061.f_super[0]).f_while[54]).UQ()
         || ((OLm)((uy)Source7061.f_super[0]).f_while[53]).m_while(((yY)((uy)Source7061.f_super[0]).f_while[54]).Uw()).m_super(Fk.w)
         || ((yY)((uy)Source7061.f_super[0]).f_while[54]).m_static(ONj.f_strictfp)
         || ((yY)((uy)Source7061.f_super[0]).f_while[54]).m_static(ONj.f_package)
         || !AttackAura.m_public() && ((yY)((uy)Source7061.f_super[0]).f_while[54]).m_static(ONj.f_void);
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ 1952782375;
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ -8370943829297219306L;
   }

   public boolean m_super(Source7061 var1, ORn var2) {
      AttackAura var3 = Mardexx.m_super().Op();
      if (var3 == null || !(Boolean)var3.m_char().m_continue()) {
         return true;
      } else {
         return (yY)((uy)Source7061.f_super[0]).f_while[54] != null && (OLm)((uy)Source7061.f_super[0]).f_while[53] != null && var2 != null && !this.m_double()
            ? this.m_super(
                  false, (Float)((yY)((uy)Source7061.f_super[0]).f_while[54]).f_double[29], ((yY)((uy)Source7061.f_super[0]).f_while[54]).PI().f_static
               )
               || this.m_static()
            : false;
      }
   }

   private boolean m_super(boolean var1, float var2, double var3) {
      return !var1 && var3 < -0.008 && var2 + 0.018F >= 0.08F;
   }

   static {
      ntfClinit();
   }

   private boolean m_static() {
      OOjo var1 = ((yY)((uy)Source7061.f_super[0]).f_while[54]).PI();
      if (var1.f_static >= -0.008) {
         return false;
      }

      OOCI var2 = ((yY)((uy)Source7061.f_super[0]).f_while[54]).Of();
      float var3 = (Float)((yY)((uy)Source7061.f_super[0]).f_while[54]).f_double[29];
      double var4 = var1.f_static;

      for (int var6 = 0; var6 < 2; var6++) {
         var2 = var2.m_try(0.0, var4 - 0.001, 0.0);
         if (!((OLm)((uy)Source7061.f_super[0]).f_while[53]).a_((yY)((uy)Source7061.f_super[0]).f_while[54], var2)) {
            return false;
         }

         var3 += (float)Math.max(0.0, -var4);
         if (this.m_super(false, var3, var4)) {
            return true;
         }

         var4 = (var4 - 0.08) * 0.98;
      }

      return false;
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[40];
        short[] sArray2 = f_try = sArray;
        sArray2[0] = 0;
        sArray2[1] = 54;
        sArray2[2] = 0;
        sArray2[3] = 53;
        sArray2[4] = 0;
        sArray2[5] = 54;
        sArray2[6] = 29;
        sArray2[7] = 0;
        sArray2[8] = 54;
        sArray2[9] = 0;
        sArray2[10] = 54;
        sArray2[11] = 0;
        sArray2[12] = 54;
        sArray2[13] = 0;
        sArray2[14] = 54;
        sArray2[15] = 29;
        sArray2[16] = 0;
        sArray2[17] = 53;
        sArray2[18] = 0;
        sArray2[19] = 54;
        sArray2[20] = 0;
        sArray2[21] = 54;
        sArray2[22] = 0;
        sArray2[23] = 54;
        sArray2[24] = 0;
        sArray2[25] = 54;
        sArray2[26] = 0;
        sArray2[27] = 54;
        sArray2[28] = 0;
        sArray2[29] = 54;
        sArray2[30] = 0;
        sArray2[31] = 53;
        sArray2[32] = 0;
        sArray2[33] = 54;
        sArray2[34] = 0;
        sArray2[35] = 54;
        sArray2[36] = 0;
        sArray2[37] = 54;
        sArray2[38] = 0;
        sArray2[39] = 54;
        byte[] byArray = new byte[3];
        byte[] byArray2 = f_long = byArray;
        byArray2[0] = 2;
        byArray2[1] = 3;
        byArray2[2] = 2;
        double[] dArray = new double[9];
        double[] dArray2 = f_while = dArray;
        dArray2[0] = -0.008;
        dArray2[1] = 0.0;
        dArray2[2] = 0.001;
        dArray2[3] = 0.0;
        dArray2[4] = 0.0;
        dArray2[5] = 0.08;
        dArray2[6] = 0.98;
        dArray2[7] = -0.008;
        dArray2[8] = -0.008;
        float[] fArray = new float[4];
        float[] fArray2 = f_static = fArray;
        fArray2[0] = 0.018f;
        fArray2[1] = 0.08f;
        fArray2[2] = 0.018f;
        fArray2[3] = 0.08f;
        boolean[] blArray = new boolean[17];
        boolean[] blArray2 = f_transient = blArray;
        blArray2[0] = true;
        blArray2[1] = false;
        blArray2[2] = false;
        blArray2[3] = true;
        blArray2[4] = false;
        blArray2[5] = false;
        blArray2[6] = false;
        blArray2[7] = false;
        blArray2[8] = false;
        blArray2[9] = true;
        blArray2[10] = false;
        blArray2[11] = true;
        blArray2[12] = false;
        blArray2[13] = true;
        blArray2[14] = false;
        blArray2[15] = false;
        blArray2[16] = true;
        byte[] byArray3 = f_long;
        Object[] objectArray = new Object[3];
        Object[] objectArray2 = f_super = objectArray;
        boolean[] blArray3 = f_transient;
        double[] dArray3 = f_while;
        Double d = -0.008;
        objectArray2[0] = d;
        boolean[] blArray4 = f_transient;
        float[] fArray3 = f_static;
        Float f = Float.valueOf(0.018f);
        objectArray2[1] = f;
        byte[] byArray4 = f_long;
        float[] fArray4 = f_static;
        Float f2 = Float.valueOf(0.08f);
        objectArray2[2] = f2;
    }
}
