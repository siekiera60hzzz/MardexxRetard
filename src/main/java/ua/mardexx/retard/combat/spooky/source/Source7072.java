package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source7072 {
   public Object[] f_super;
   private static float[] f_while;
   private static byte[] f_static;
   private static short[] f_try;
   private static boolean[] f_long;

   private void m_try() {
      if (this.f_super == null) {
         boolean[] var1 = f_long;
         Object[] var2 = new Object[1];
         this.f_super = var2;
         Object[] var3 = this.f_super;
         boolean[] var4 = f_long;
         boolean[] var5 = f_long;
         Integer var6 = 0;
         var3[0] = var6;
      }
   }

   public void m_super() {
      Integer var5 = 0;
      this.f_super[0] = var5;
   }

   public boolean m_super(ORn var1, OOCI var2, OOjo var3, double var4, float var6) {
      if ((yY)((uy)Source7061.f_super[0]).f_while[54] == null
         || (OLm)((uy)Source7061.f_super[0]).f_while[53] == null
         || var1 == null
         || var2 == null
         || var3 == null) {
         Integer var19 = 0;
         this.f_super[0] = var19;
         return false;
      }

      if (var4 > var6 + 0.75F) {
         Integer var20 = Math.max(0, (Integer)((Integer)this.f_super[0]) - 1);
         this.f_super[0] = var20;
         return (Integer)((Integer)this.f_super[0]) >= 2;
      }

      OOCS var7 = new OOCS(
         ((yY)((uy)Source7061.f_super[0]).f_while[54]).UC(),
         ((yY)((uy)Source7061.f_super[0]).f_while[54]).Us(),
         ((yY)((uy)Source7061.f_super[0]).f_while[54]).Pq()
      );
      int var8 = this.m_super(var7);
      int var9 = this.m_super(var7, 1, var7.m_boolean(), var7.m_boolean() + 1);
      int var10 = this.m_super(var7, 2, var7.m_boolean(), var7.m_boolean() + 1);
      int var11 = this.m_static(var7);
      int var12 = var8 < 3 && var9 < 6 ? 0 : 1;
      int var13 = var11 < 2 || var9 < 3 && var10 < 8 ? 0 : 1;
      int var14 = var9 >= 5 && var10 >= 8 ? 1 : 0;
      if (var12 == 0 && var13 == 0 && var14 == 0) {
         Integer var22 = Math.max(0, (Integer)((Integer)this.f_super[0]) - 1);
         this.f_super[0] = var22;
      } else {
         Integer var21 = Math.min(8, (Integer)((Integer)this.f_super[0]) + 2);
         this.f_super[0] = var21;
      }

      return (Integer)((Integer)this.f_super[0]) >= 2;
   }

   private int m_super(OOCS var1, int var2, int var3, int var4) {
      int var5 = 0;

      for (int var6 = -var2; var6 <= var2; var6++) {
         for (int var7 = -var2; var7 <= var2; var7++) {
            if (Math.abs(var6) == var2 || Math.abs(var7) == var2) {
               for (int var8 = var3; var8 <= var4; var8++) {
                  if (this.m_while(new OOCS(var1.m_synchronized() + var6, var8, var1.m_else() + var7))) {
                     var5++;
                     break;
                  }
               }
            }
         }
      }

      return var5;
   }

   private int m_super(OOCS var1) {
      int var2 = 0;
      if (this.m_while(var1.m_static(1, 0, 0)) || this.m_while(var1.m_static(1, 1, 0))) {
         var2++;
      }

      if (this.m_while(var1.m_static(-1, 0, 0)) || this.m_while(var1.m_static(-1, 1, 0))) {
         var2++;
      }

      if (this.m_while(var1.m_static(0, 0, 1)) || this.m_while(var1.m_static(0, 1, 1))) {
         var2++;
      }

      if (this.m_while(var1.m_static(0, 0, -1)) || this.m_while(var1.m_static(0, 1, -1))) {
         var2++;
      }

      return var2;
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ -999354689;
   }

   private boolean m_while(OOCS var1) {
      FS var2 = ((OLm)((uy)Source7061.f_super[0]).f_while[53]).m_while(var1);
      if (var2 != null && !var2.m_double()) {
         OOjp var3 = var2.m_this((OLm)((uy)Source7061.f_super[0]).f_while[53], var1);
         return var3 != null && !var3.m_while();
      } else {
         return false;
      }
   }

   public Source7072() {
      this.m_try();
   }

   static {
      ntfClinit();
   }

   private int m_static(OOCS var1) {
      int var2 = 0;
      int var3 = var1.m_boolean() + 2;

      for (int var4 = -1; var4 <= 1; var4++) {
         for (int var5 = -1; var5 <= 1; var5++) {
            if (this.m_while(new OOCS(var1.m_synchronized() + var4, var3, var1.m_else() + var5))) {
               var2++;
            }
         }
      }

      return var2;
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[24];
        short[] sArray2 = f_try = sArray;
        sArray2[0] = 0;
        sArray2[1] = 0;
        sArray2[2] = 54;
        sArray2[3] = 0;
        sArray2[4] = 53;
        sArray2[5] = 0;
        sArray2[6] = 0;
        sArray2[7] = 0;
        sArray2[8] = 0;
        sArray2[9] = 0;
        sArray2[10] = 54;
        sArray2[11] = 0;
        sArray2[12] = 54;
        sArray2[13] = 0;
        sArray2[14] = 54;
        sArray2[15] = 0;
        sArray2[16] = 0;
        sArray2[17] = 0;
        sArray2[18] = 0;
        sArray2[19] = 0;
        sArray2[20] = 0;
        sArray2[21] = 53;
        sArray2[22] = 0;
        sArray2[23] = 53;
        byte[] byArray = new byte[19];
        byte[] byArray2 = f_static = byArray;
        byArray2[0] = 2;
        byArray2[1] = 2;
        byArray2[2] = 3;
        byArray2[3] = 6;
        byArray2[4] = 2;
        byArray2[5] = 3;
        byArray2[6] = 8;
        byArray2[7] = 5;
        byArray2[8] = 8;
        byArray2[9] = 8;
        byArray2[10] = 2;
        byArray2[11] = 2;
        byArray2[12] = -1;
        byArray2[13] = -1;
        byArray2[14] = -1;
        byArray2[15] = -1;
        byArray2[16] = 2;
        byArray2[17] = -1;
        byArray2[18] = -1;
        float[] fArray = new float[1];
        float[] fArray2 = f_while = fArray;
        fArray2[0] = 0.75f;
        boolean[] blArray = new boolean[51];
        boolean[] blArray2 = f_long = blArray;
        blArray2[0] = false;
        blArray2[1] = false;
        blArray2[2] = false;
        blArray2[3] = false;
        blArray2[4] = true;
        blArray2[5] = true;
        blArray2[6] = false;
        blArray2[7] = true;
        blArray2[8] = true;
        blArray2[9] = true;
        blArray2[10] = true;
        blArray2[11] = false;
        blArray2[12] = true;
        blArray2[13] = false;
        blArray2[14] = true;
        blArray2[15] = false;
        blArray2[16] = false;
        blArray2[17] = true;
        blArray2[18] = true;
        blArray2[19] = false;
        blArray2[20] = false;
        blArray2[21] = true;
        blArray2[22] = false;
        blArray2[23] = false;
        blArray2[24] = true;
        blArray2[25] = true;
        blArray2[26] = false;
        blArray2[27] = false;
        blArray2[28] = false;
        blArray2[29] = true;
        blArray2[30] = false;
        blArray2[31] = false;
        blArray2[32] = false;
        blArray2[33] = true;
        blArray2[34] = false;
        blArray2[35] = true;
        blArray2[36] = true;
        blArray2[37] = false;
        blArray2[38] = false;
        blArray2[39] = false;
        blArray2[40] = true;
        blArray2[41] = false;
        blArray2[42] = false;
        blArray2[43] = true;
        blArray2[44] = true;
        blArray2[45] = false;
        blArray2[46] = true;
        blArray2[47] = false;
        blArray2[48] = true;
        blArray2[49] = false;
        blArray2[50] = false;
    }
}
