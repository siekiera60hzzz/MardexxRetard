package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;

public final class Source7077 {
   public float f_super;
   private static float[] f_const;
   public float f_while;
   public float f_static;
   public float f_try;
   public boolean f_long;
   private static boolean[] f_this;
   public float f_transient;
   public boolean f_double;
   public float f_protected;
   public float f_interface;

   public float m_long() {
      return this.f_transient;
   }

   public float m_double() {
      return this.f_interface;
   }

   public boolean m_protected() {
      return this.f_long;
   }

   public float m_transient() {
      return this.f_protected;
   }

   public float m_try() {
      return this.f_while;
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ -720867788;
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ -8906736057580296576L;
   }

   public float m_super() {
      return this.f_try;
   }

   public static Source7077 m_while() {
      return new Source7077(false, 1.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, false);
   }

   public Source7077(boolean var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, boolean var9) {
      this.f_long = var1;
      this.f_interface = var2;
      this.f_super = var3;
      this.f_while = var4;
      this.f_transient = var5;
      this.f_static = var6;
      this.f_try = var7;
      this.f_protected = var8;
      this.f_double = var9;
   }

   static {
      ntfClinit();
   }

   public float m_interface() {
      return this.f_static;
   }

   public float m_static() {
      return this.f_super;
   }

   public boolean m_const() {
      return this.f_double;
   }

    private static /* synthetic */ void ntfClinit() {
        Class<Source7077> clazz = Source7077.class;
        float[] fArray = new float[7];
        float[] fArray2 = f_const = fArray;
        fArray2[0] = 1.0f;
        fArray2[1] = 1.0f;
        fArray2[2] = 0.0f;
        fArray2[3] = 0.0f;
        fArray2[4] = 0.0f;
        fArray2[5] = 0.0f;
        fArray2[6] = 0.0f;
        boolean[] blArray = new boolean[2];
        boolean[] blArray2 = f_this = blArray;
        blArray2[0] = false;
        blArray2[1] = false;
    }
}
