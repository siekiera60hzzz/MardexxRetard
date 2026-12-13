package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;

public class Source5746 {
   private static long[] f_while;
   public Object[] f_super;
   private static short[] f_static;
   private static boolean[] f_try;

   private void m_try() {
      if (this.f_super == null) {
         boolean[] var1 = f_try;
         Object[] var2 = new Object[1];
         this.f_super = var2;
         Object[] var3 = this.f_super;
         boolean[] var4 = f_try;
         long[] var5 = f_while;
         Long var6 = 0L;
         var3[0] = var6;
      }
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ 1116061425;
   }

   public boolean m_super(long var1) {
      return this.m_super() >= var1;
   }

   public long m_super() {
      return System.currentTimeMillis() - (Long)((Long)this.f_super[0]);
   }

   public void m_while() {
      Long var5 = System.currentTimeMillis();
      this.f_super[0] = var5;
   }

   private static long m_while(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ -9175410812412063905L;
   }

   public Source5746() {
      this.m_try();
      Long var5 = System.currentTimeMillis();
      this.f_super[0] = var5;
   }

   static {
      ntfClinit();
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[3];
        short[] sArray2 = f_static = sArray;
        sArray2[0] = 0;
        sArray2[1] = 0;
        sArray2[2] = 0;
        long[] lArray = new long[1];
        long[] lArray2 = f_while = lArray;
        lArray2[0] = 0L;
        boolean[] blArray = new boolean[4];
        boolean[] blArray2 = f_try = blArray;
        blArray2[0] = true;
        blArray2[1] = false;
        blArray2[2] = true;
        blArray2[3] = false;
    }
}
