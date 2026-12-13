package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source7057 {
   private static boolean[] f_while;
   private static float[] f_static;
   private static byte[] f_try;
   private static double[] f_long;
   private static short[] f_transient;
   public static Object[] f_super;

   public static OOCI m_try(OWw var0) {
      OOCI var1 = m_while(var0);
      double var2 = Math.min(0.04, Math.max(0.0, (var1.f_try - var1.f_super) * 0.12));
      double var4 = Math.min(0.04, Math.max(0.0, (var1.f_transient - var1.f_static) * 0.12));
      double var6 = Math.min(0.02, Math.max(0.0, (var1.f_long - var1.f_while) * 0.04));
      return !(var1.f_try - var1.f_super <= var2 * 2.0) && !(var1.f_long - var1.f_while <= var6 * 2.0) && !(var1.f_transient - var1.f_static <= var4 * 2.0)
         ? new OOCI(var1.f_super + var2, var1.f_while + var6, var1.f_static + var4, var1.f_try - var2, var1.f_long - var6, var1.f_transient - var4)
         : var1;
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ 277323277;
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ 4157638399267434681L;
   }

   public static OOjo m_super(OWw var0) {
      return m_super(var0, ((yY)((uy)Source7061.f_super[0]).f_while[54]).m_this(1.0F));
   }

   public static OOjo m_super(OWw var0, OOjo var1) {
      OOCI var2 = m_while(var0);
      return new OOjo(
         OOCJ.m_super(var1.f_while, var2.f_super, var2.f_try),
         OOCJ.m_super(var1.f_static, var2.f_while, var2.f_long),
         OOCJ.m_super(var1.f_try, var2.f_static, var2.f_transient)
      );
   }

   public static OOjo m_while(OWw var0, OOjo var1) {
      OOCI var2 = m_while(var0);
      return new OOjo(
         OOCJ.m_super(var1.f_while, var2.f_super, var2.f_try),
         OOCJ.m_super(var1.f_static, var2.f_while, var2.f_long),
         OOCJ.m_super(var1.f_try, var2.f_static, var2.f_transient)
      );
   }

   public static OOCI m_while(OWw var0) {
      return var0.Of();
   }

   private Source7057() {
   }

   static {
      ntfClinit();
   }

   public static OOjo m_static(OWw var0) {
      return m_while(var0).m_transient();
   }

    private static /* synthetic */ void ntfClinit() {
        Class<Source7057> clazz = Source7057.class;
        short[] sArray = new short[2];
        short[] sArray2 = f_transient = sArray;
        sArray2[0] = 0;
        sArray2[1] = 54;
        byte[] byArray = new byte[1];
        byte[] byArray2 = f_try = byArray;
        byArray2[0] = 2;
        double[] dArray = new double[14];
        double[] dArray2 = f_long = dArray;
        dArray2[0] = 0.04;
        dArray2[1] = 0.0;
        dArray2[2] = 0.12;
        dArray2[3] = 0.04;
        dArray2[4] = 0.0;
        dArray2[5] = 0.12;
        dArray2[6] = 0.02;
        dArray2[7] = 0.0;
        dArray2[8] = 0.04;
        dArray2[9] = 2.0;
        dArray2[10] = 2.0;
        dArray2[11] = 2.0;
        dArray2[12] = 0.04;
        dArray2[13] = 0.02;
        float[] fArray = new float[1];
        float[] fArray2 = f_static = fArray;
        fArray2[0] = 1.0f;
        boolean[] blArray = new boolean[2];
        boolean[] blArray2 = f_while = blArray;
        blArray2[0] = false;
        blArray2[1] = true;
        byte[] byArray3 = f_try;
        Object[] objectArray = new Object[2];
        Object[] objectArray2 = f_super = objectArray;
        boolean[] blArray3 = f_while;
        double[] dArray3 = f_long;
        Double d = 0.04;
        objectArray2[0] = d;
        boolean[] blArray4 = f_while;
        double[] dArray4 = f_long;
        Double d2 = 0.02;
        objectArray2[1] = d2;
    }
}
