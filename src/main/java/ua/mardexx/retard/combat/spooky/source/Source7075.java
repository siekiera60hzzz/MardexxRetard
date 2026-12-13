package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public final class Source7075 {
   public float f_super;
   public boolean f_while;
   public float f_static;
   private static boolean[] f_long;
   public cg f_try;

   public float m_try() {
      return this.f_static;
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ -356242983;
   }

   public static Source7075 m_super(cg var0, float var1, float var2) {
      return new Source7075(var0, var1, var2, false);
   }

   public cg m_super() {
      return this.f_try;
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ -6113208526274160105L;
   }

   public boolean m_while() {
      return this.f_while;
   }

   public Source7075(cg var1, float var2, float var3, boolean var4) {
      this.f_try = var1;
      this.f_static = var2;
      this.f_super = var3;
      this.f_while = var4;
   }

   static {
      ntfClinit();
   }

   public float m_static() {
      return this.f_super;
   }

    private static /* synthetic */ void ntfClinit() {
        Class<Source7075> clazz = Source7075.class;
        boolean[] blArray = new boolean[1];
        boolean[] blArray2 = f_long = blArray;
        blArray2[0] = false;
    }
}
