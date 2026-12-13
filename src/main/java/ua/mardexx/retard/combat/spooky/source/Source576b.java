package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public final class Source576b {
   public boolean f_super;
   public cg f_while;
   public float f_static;
   private static boolean[] f_long;
   public float f_try;

   public float m_try() {
      return this.f_static;
   }

   public static Source576b m_super(cg var0, float var1, float var2) {
      return new Source576b(var0, var1, var2, false);
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ 5292017812440692262L;
   }

   public float m_super() {
      return this.f_try;
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ -1048163457;
   }

   public boolean m_while() {
      return this.f_super;
   }

   public Source576b(cg var1, float var2, float var3, boolean var4) {
      this.f_while = var1;
      this.f_static = var2;
      this.f_try = var3;
      this.f_super = var4;
   }

   static {
      ntfClinit();
   }

   public cg m_static() {
      return this.f_while;
   }

    private static /* synthetic */ void ntfClinit() {
        Class<Source576b> clazz = Source576b.class;
        boolean[] blArray = new boolean[1];
        boolean[] blArray2 = f_long = blArray;
        blArray2[0] = false;
    }
}
