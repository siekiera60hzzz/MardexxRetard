package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public final class Source7051 {
   private static float[] f_switch;
   public boolean f_super;
   private static boolean[] f_continue;
   public boolean f_while;
   public float f_static;
   public cg f_try;
   public float f_long;
   public boolean f_transient;
   public boolean f_double;
   public float f_protected;
   public boolean f_interface;
   public boolean f_const;
   public boolean f_this;

   public float m_long() {
      return this.f_protected;
   }

   public float m_double() {
      return this.f_static;
   }

   public cg m_protected() {
      return this.f_try;
   }

   public boolean m_transient() {
      return this.f_const;
   }

   public boolean m_try() {
      return this.f_this;
   }

   public boolean m_super() {
      return this.f_interface;
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ 1683748730;
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ 228814099231377332L;
   }

   public boolean m_while() {
      return this.f_double;
   }

   public Source7051(
      cg var1, float var2, float var3, boolean var4, boolean var5, boolean var6, boolean var7, boolean var8, float var9, boolean var10, boolean var11
   ) {
      this.f_try = var1;
      this.f_static = var2;
      this.f_long = var3;
      this.f_double = var4;
      this.f_transient = var5;
      this.f_this = var6;
      this.f_const = var7;
      this.f_while = var8;
      this.f_protected = var9;
      this.f_super = var10;
      this.f_interface = var11;
   }

   public Source7051(cg var1, float var2, float var3, boolean var4, boolean var5, boolean var6) {
      this(var1, var2, var3, var4, var5, var6, false, false, 0.0F, false, false);
   }

   static {
      ntfClinit();
   }

   public boolean m_this() {
      return this.f_super;
   }

   public boolean m_interface() {
      return this.f_while;
   }

   public float m_static() {
      return this.f_long;
   }

   public boolean m_const() {
      return this.f_transient;
   }

    private static /* synthetic */ void ntfClinit() {
        Class<Source7051> clazz = Source7051.class;
        float[] fArray = new float[1];
        float[] fArray2 = f_switch = fArray;
        fArray2[0] = 0.0f;
        boolean[] blArray = new boolean[4];
        boolean[] blArray2 = f_continue = blArray;
        blArray2[0] = false;
        blArray2[1] = false;
        blArray2[2] = false;
        blArray2[3] = false;
    }
}
