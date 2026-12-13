package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public final class Source706f {
   private static boolean[] f_long;
   public OOjo f_super;
   public cg f_while;
   public boolean f_static;
   public boolean f_try;

   public boolean m_try() {
      return this.f_try;
   }

   public boolean m_super() {
      return this.f_static;
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ -4501342226784190075L;
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ -1272183099;
   }

   public static Source706f m_super(OOjo var0, cg var1) {
      return new Source706f(var0, var1, false, false);
   }

   public cg m_while() {
      return this.f_while;
   }

   public Source706f(OOjo var1, cg var2, boolean var3, boolean var4) {
      this.f_super = var1;
      this.f_while = var2;
      this.f_static = var3;
      this.f_try = var4;
   }

   static {
      ntfClinit();
   }

   public OOjo m_static() {
      return this.f_super;
   }

    private static /* synthetic */ void ntfClinit() {
        Class<Source706f> clazz = Source706f.class;
        boolean[] blArray = new boolean[2];
        boolean[] blArray2 = f_long = blArray;
        blArray2[0] = false;
        blArray2[1] = false;
    }
}
