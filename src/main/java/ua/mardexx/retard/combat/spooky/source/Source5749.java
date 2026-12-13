package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public final class Source5749 {
   private static boolean[] f_long;
   public boolean f_super;
   public float f_while;
   public float f_static;
   public cg f_try;

   public boolean m_try() {
      return this.f_super;
   }

   public float m_super() {
      return this.f_while;
   }

   public static Source5749 m_super(cg var0, float var1, float var2) {
      return new Source5749(var0, var1, var2, false);
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ 177559632;
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ -222977636338953020L;
   }

   public cg m_while() {
      return this.f_try;
   }

   public Source5749(cg var1, float var2, float var3, boolean var4) {
      this.f_try = var1;
      this.f_while = var2;
      this.f_static = var3;
      this.f_super = var4;
   }

   static {
      ntfClinit();
   }

   public float m_static() {
      return this.f_static;
   }

    private static /* synthetic */ void ntfClinit() {
        Class<Source5749> clazz = Source5749.class;
        boolean[] blArray = new boolean[1];
        boolean[] blArray2 = f_long = blArray;
        blArray2[0] = false;
    }
}
