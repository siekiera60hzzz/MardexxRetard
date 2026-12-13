package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;

public final class Source7074 {
   private static boolean[] f_try;
   private static float[] f_long;
   public float f_super;
   public float f_while;
   public boolean f_static;

   public static Source7074 m_try() {
      return new Source7074(false, 1.0F, 0.0F);
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ -1873270370;
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ -4868729144301701590L;
   }

   public boolean m_super() {
      return this.f_static;
   }

   public float m_while() {
      return this.f_while;
   }

   public Source7074(boolean var1, float var2, float var3) {
      this.f_static = var1;
      this.f_while = var2;
      this.f_super = var3;
   }

   static {
      ntfClinit();
   }

   public float m_static() {
      return this.f_super;
   }

    private static /* synthetic */ void ntfClinit() {
        Class<Source7074> clazz = Source7074.class;
        float[] fArray = new float[2];
        float[] fArray2 = f_long = fArray;
        fArray2[0] = 1.0f;
        fArray2[1] = 0.0f;
        boolean[] blArray = new boolean[1];
        boolean[] blArray2 = f_try = blArray;
        blArray2[0] = false;
    }
}
