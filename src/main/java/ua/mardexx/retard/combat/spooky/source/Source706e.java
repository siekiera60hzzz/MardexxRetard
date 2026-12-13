package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public final class Source706e {
   public boolean f_super;
   public boolean f_while;
   public OOjo f_static;
   private static boolean[] f_try;

   public boolean m_super() {
      return this.f_while;
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ 1650737115;
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ -3350088681387523958L;
   }

   public boolean m_while() {
      return this.f_super;
   }

   public Source706e(OOjo var1, boolean var2) {
      this(var1, var2, false);
   }

   public Source706e(OOjo var1, boolean var2, boolean var3) {
      this.f_static = var1;
      this.f_while = var2;
      this.f_super = var3;
   }

   static {
      ntfClinit();
   }

   public OOjo m_static() {
      return this.f_static;
   }

    private static /* synthetic */ void ntfClinit() {
        Class<Source706e> clazz = Source706e.class;
        boolean[] blArray = new boolean[1];
        boolean[] blArray2 = f_try = blArray;
        blArray2[0] = false;
    }
}
