package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source576f {
   private static double[] f_super;
   private static short[] f_while;

   public static double m_super() {
      if ((uy)Source7061.f_super[0] != null && (uF)((uy)Source7061.f_super[0]).f_while[21] != null) {
         double var0 = ((uF)((uy)Source7061.f_super[0]).f_while[21]).f_super * 0.6 + 0.2;
         return var0 * var0 * var0 * 8.0 * 0.15;
      } else {
         return 0.035;
      }
   }

   public static cg m_super(OOjo var0) {
      return cW.m_super(var0);
   }

   public static float m_super(float var0, float var1) {
      return OOCJ.m_double(var1 - var0);
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ 1353524874;
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ -1820338178831195905L;
   }

   private Source576f() {
   }

   static {
      ntfClinit();
   }

    private static /* synthetic */ void ntfClinit() {
        Class<Source576f> clazz = Source576f.class;
        short[] sArray = new short[5];
        short[] sArray2 = f_while = sArray;
        sArray2[0] = 0;
        sArray2[1] = 0;
        sArray2[2] = 21;
        sArray2[3] = 0;
        sArray2[4] = 21;
        double[] dArray = new double[5];
        double[] dArray2 = f_super = dArray;
        dArray2[0] = 0.035;
        dArray2[1] = 0.6;
        dArray2[2] = 0.2;
        dArray2[3] = 8.0;
        dArray2[4] = 0.15;
    }
}
