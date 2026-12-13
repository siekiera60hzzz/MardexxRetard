package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;

public final class Source705a {
   public boolean f_super;
   public float f_while;
   public float f_static;
   private static boolean[] f_long;
   private static float[] f_transient;
   public boolean f_try;

   public static Source705a m_long() {
      return new Source705a(false, 0.0F, 0.0F, false);
   }

   public float m_try() {
      return this.f_static;
   }

   public boolean m_super() {
      return this.f_try;
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ 2586841001277233182L;
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ -834506671;
   }

   public float m_while() {
      return this.f_while;
   }

   public Source705a(boolean var1, float var2, float var3, boolean var4) {
      this.f_try = var1;
      this.f_while = var2;
      this.f_static = var3;
      this.f_super = var4;
   }

   static {
      ntfClinit();
   }

   public boolean m_static() {
      return this.f_super;
   }

    private static /* synthetic */ void ntfClinit() {
        Class<Source705a> clazz = Source705a.class;
        float[] fArray = new float[2];
        float[] fArray2 = f_transient = fArray;
        fArray2[0] = 0.0f;
        fArray2[1] = 0.0f;
        boolean[] blArray = new boolean[2];
        boolean[] blArray2 = f_long = blArray;
        blArray2[0] = false;
        blArray2[1] = false;
    }
}
