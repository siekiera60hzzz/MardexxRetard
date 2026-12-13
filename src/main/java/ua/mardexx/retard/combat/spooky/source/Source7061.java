package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source7061 {
   private static byte[] f_static;
   public static Object[] f_super;
   private static short[] f_try;
   public Object[] f_while;
   private static float[] f_long;
   private static long[] f_transient;
   private static boolean[] f_double;

   public int m_long() {
      return (Integer)((Integer)this.f_while[5]);
   }

   public boolean m_try() {
      AttackAura var1 = Mardexx.m_super().Op();
      return var1 != null && (Boolean)var1.m_import().m_continue();
   }

   public boolean m_super() {
      if ((yY)((uy)f_super[0]).f_while[54] != null && (wf)((uy)f_super[0]).f_while[52] != null) {
         AttackAura var1 = Mardexx.m_super().Op();
         int var2 = var1 != null ? Math.max(1, var1.m_short() - 1) : 9;
         return ((wf)((uy)f_super[0]).f_while[52]).m_class() >= var2;
      } else {
         return false;
      }
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ -1337584217;
   }

   public void m_super(float var1) {
      Float var6 = var1;
      this.f_while[2] = var6;
      ((Source5746)((Source5746)this.f_while[1])).m_while();
      Integer var7 = (Integer)((Integer)this.f_while[5]) + 1;
      this.f_while[5] = var7;
   }

   public boolean m_super(ORn var1, cg var2) {
      return Source7067.m_while(var1, var2, (Float)((Float)this.f_while[2]));
   }

   public void m_super(float var1, boolean var2, boolean var3) {
      Float var8 = var1;
      this.f_while[2] = var8;
      Boolean var9 = var2;
      this.f_while[3] = var9;
   }

   public float m_super(ORn var1) {
      return (Float)((Float)this.f_while[2]);
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ -8422552855594035847L;
   }

   public cg m_while(ORn var1) {
      OOjo var2 = Source7067.m_super(var1, cW.m_while(), (Float)((Float)this.f_while[2]));
      return var2 != null ? Source576f.m_super(var2) : cW.m_while();
   }

   public Source5746 m_while() {
      return (Source5746)((Source5746)this.f_while[1]);
   }

   public Source7061() {
      this.m_this();
      Source7070 var5 = new Source7070();
      this.f_while[0] = var5;
      Source5746 var6 = new Source5746();
      this.f_while[1] = var6;
      Long var7 = System.currentTimeMillis();
      this.f_while[4] = var7;
   }

   static {
      ntfClinit();
   }

   private void m_this() {
      Object[] var1 = this.f_while;
      if (var1 == null) {
         byte[] var2 = f_static;
         Object[] var3 = new Object[6];
         this.f_while = var3;
         Object[] var4 = this.f_while;
         byte[] var5 = f_static;
         float[] var6 = f_long;
         Float var7 = 0.0F;
         var4[2] = var7;
         byte[] var8 = f_static;
         boolean[] var9 = f_double;
         Boolean var10 = false;
         var4[3] = var10;
         byte[] var11 = f_static;
         long[] var12 = f_transient;
         Long var13 = 0L;
         var4[4] = var13;
         byte[] var14 = f_static;
         boolean[] var15 = f_double;
         Integer var16 = 0;
         var4[5] = var16;
      }
   }

   public int m_static() {
      return 800;
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[21];
        short[] sArray2 = f_try = sArray;
        sArray2[0] = 0;
        sArray2[1] = 1;
        sArray2[2] = 4;
        sArray2[3] = 2;
        sArray2[4] = 3;
        sArray2[5] = 2;
        sArray2[6] = 1;
        sArray2[7] = 5;
        sArray2[8] = 5;
        sArray2[9] = 0;
        sArray2[10] = 54;
        sArray2[11] = 0;
        sArray2[12] = 52;
        sArray2[13] = 0;
        sArray2[14] = 52;
        sArray2[15] = 1;
        sArray2[16] = 800;
        sArray2[17] = 5;
        sArray2[18] = 2;
        sArray2[19] = 2;
        sArray2[20] = 2;
        byte[] byArray = new byte[6];
        byte[] byArray2 = f_static = byArray;
        byArray2[0] = 9;
        byArray2[1] = 6;
        byArray2[2] = 2;
        byArray2[3] = 3;
        byArray2[4] = 4;
        byArray2[5] = 5;
        float[] fArray = new float[1];
        float[] fArray2 = f_long = fArray;
        fArray2[0] = 0.0f;
        long[] lArray = new long[1];
        long[] lArray2 = f_transient = lArray;
        lArray2[0] = 0L;
        boolean[] blArray = new boolean[12];
        boolean[] blArray2 = f_double = blArray;
        blArray2[0] = true;
        blArray2[1] = false;
        blArray2[2] = true;
        blArray2[3] = true;
        blArray2[4] = true;
        blArray2[5] = false;
        blArray2[6] = true;
        blArray2[7] = false;
        blArray2[8] = false;
        blArray2[9] = false;
        blArray2[10] = false;
        blArray2[11] = true;
        boolean[] blArray3 = f_double;
        Object[] objectArray = new Object[1];
        Object[] objectArray2 = f_super = objectArray;
        uy uy2 = uy.p();
        Object[] objectArray3 = f_super;
        boolean[] blArray4 = f_double;
        objectArray3[0] = uy2;
    }
}
