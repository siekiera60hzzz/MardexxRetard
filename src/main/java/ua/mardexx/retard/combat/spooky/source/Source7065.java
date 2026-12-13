package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source7065 {
   private static float[] f_while;
   private static double[] f_static;
   private static short[] f_try;
   public Object[] f_super;
   private static boolean[] f_long;
   private static long[] f_transient;
   private static byte[] f_double;

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ -1781999808495431774L;
   }

   private void m_super(long var1, boolean var3) {
      Source7071 var8 = (Source7071)Source7071.staticFieldsce0e69dbc8d633f2a1709e3066ed0978[0];
      this.f_super[5] = var8;
      Long var9 = 0L;
      this.f_super[1] = var9;
      Long var10 = 0L;
      this.f_super[2] = var10;
      Object var11 = null;
      this.f_super[3] = var11;
      Object var12 = null;
      this.f_super[4] = var12;
      if (!var3 && var1 >= (Long)((Long)this.f_super[0])) {
         Long var13 = var1 + (long)Source5771.randomRange(260.0, 680.0);
         this.f_super[0] = var13;
      }
   }

   private OOjo m_super(OOjo var1, OOjo var2, float var3) {
      return var2 == null
         ? var1
         : new OOjo(OOCJ.m_try(var3, var1.f_while, var2.f_while), OOCJ.m_try(var3, var1.f_static, var2.f_static), OOCJ.m_try(var3, var1.f_try, var2.f_try));
   }

   private cg m_super(cg var1, cg var2, float var3) {
      return var1 == null
         ? var2
         : new cg(
            var1.m_protected() + Source576f.m_super(var1.m_protected(), var2.m_protected()) * var3,
            OOCJ.m_super(OOCJ.m_const(var3, var1.m_super(), var2.m_super()), -90.0F, 90.0F)
         );
   }

   public void m_super() {
      Long var5 = 0L;
      this.f_super[0] = var5;
      Long var6 = 0L;
      this.f_super[1] = var6;
      Long var7 = 0L;
      this.f_super[2] = var7;
      Object var8 = null;
      this.f_super[3] = var8;
      Object var9 = null;
      this.f_super[4] = var9;
      Source7071 var10 = (Source7071)Source7071.staticFieldsce0e69dbc8d633f2a1709e3066ed0978[0];
      this.f_super[5] = var10;
   }

   public Source706f m_super(Source7061 var1, ORn var2, OOCI var3, OOjo var4, cg var5, boolean var6, boolean var7, boolean var8, boolean var9) {
      long var10 = System.currentTimeMillis();
      if (this.m_super(var1, var7, var8, var9)) {
         this.m_super(var10, false);
      }

      cg var12 = Source576f.m_super(var4);
      if ((Source7071)((Source7071)this.f_super[5]) == (Source7071)Source7071.staticFieldsce0e69dbc8d633f2a1709e3066ed0978[0]
         && var10 >= (Long)((Long)this.f_super[0])
         && this.m_super(var1, var2, var5, var12, var6, var7, var8)
         && !this.m_super(var1, var2, var10, var3, var4, var5, var12)) {
         Long var21 = var10 + (long)Source5771.randomRange(85.0, 180.0);
         this.f_super[0] = var21;
      }

      if ((Source7071)((Source7071)this.f_super[5]) == (Source7071)Source7071.staticFieldsce0e69dbc8d633f2a1709e3066ed0978[0]) {
         return Source706f.m_super(var4, var12);
      }

      if (var10 >= (Long)((Long)this.f_super[2])) {
         if ((Source7071)((Source7071)this.f_super[5]) != (Source7071)Source7071.staticFieldsce0e69dbc8d633f2a1709e3066ed0978[1]) {
            this.m_super(var10, true);
            return Source706f.m_super(var4, var12);
         }

         Source7071 var22 = (Source7071)Source7071.staticFieldsce0e69dbc8d633f2a1709e3066ed0978[2];
         this.f_super[5] = var22;
         Long var23 = var10;
         this.f_super[1] = var23;
         Long var24 = var10 + (long)Source5771.randomRange(145.0, 235.0);
         this.f_super[2] = var24;
      }

      float var13 = OOCJ.m_super((float)(var10 - (Long)((Long)this.f_super[1])) / (float)Math.max(1L, (Long)((Long)this.f_super[2]) - (Long)((Long)this.f_super[1])), 0.0F, 1.0F);
      if ((Source7071)((Source7071)this.f_super[5]) == (Source7071)Source7071.staticFieldsce0e69dbc8d633f2a1709e3066ed0978[1]) {
         float var25 = this.m_while(var13);
         OOjo var26 = this.m_super(var4, (OOjo)((OOjo)this.f_super[3]), var25);
         return new Source706f(var26, (cg)((cg)this.f_super[4]), true, false);
      } else {
         float var14 = 1.0F - this.m_super(var13);
         OOjo var15 = this.m_super(var4, (OOjo)((OOjo)this.f_super[3]), var14);
         cg var16 = this.m_super((cg)((cg)this.f_super[4]), var12, 1.0F - var14);
         return new Source706f(var15, var16, true, true);
      }
   }

   private cg m_super(Source7061 var1, ORn var2, cg var3, cg var4) {
      float var5 = var3 == null ? var4.m_protected() : var3.m_protected();
      float var6 = var3 == null ? var4.m_super() : var3.m_super();
      float var7 = Source576f.m_super(var5, var4.m_protected());
      float var8 = Math.abs(var7) > 0.1F ? -Math.signum(var7) : (Math.random() > 0.5 ? 1.0F : -1.0F);
      float var9 = Math.random() > 0.5 ? 1.0F : -1.0F;
      float[] var10 = new float[]{14.0F, 18.5F, 23.0F, 28.5F, 34.0F, 41.0F, -16.0F, -22.0F, -30.0F, -38.0F};
      float[] var11 = new float[]{0.0F, 3.5F, -3.5F, 6.5F, -6.5F, 10.0F, -10.0F, 14.0F, -14.0F};
      cg var12 = null;
      float var13 = 0.0F;

      for (float var17 : var10) {
         for (float var21 : var11) {
            cg var25 = new cg(var5 + var8 * var17, OOCJ.m_super(var6 + var9 * var21, -90.0F, 90.0F));
            float var24;
            if (!var1.m_super(var2, var25)
               && (var24 = Math.abs(Source576f.m_super(var4.m_protected(), var25.m_protected())) + Math.abs(var25.m_super() - var4.m_super()) * 1.75F) >= 16.0F
               && var24 > var13) {
               var12 = var25;
               var13 = var24;
            }
         }
      }

      return var12;
   }

   private boolean m_super(Source7061 var1, ORn var2, cg var3, cg var4, boolean var5, boolean var6, boolean var7) {
      if (var5 && !var6 && !var7 && var3 != null) {
         long var8 = var1.m_while().m_super();
         if (var8 >= 135L && var8 <= 485L) {
            float var10 = Math.abs(Source576f.m_super(var3.m_protected(), var4.m_protected()));
            float var11 = Math.abs(var4.m_super() - var3.m_super());
            if (!(var10 > 4.8F) && !(var11 > 2.35F)) {
               double var12 = ((yY)((uy)Source7061.f_super[0]).f_while[54]).m_this(1.0F).m_transient(Source7057.m_static(var2));
               return var12 > var1.m_super(var2) + 0.7F ? false : Math.random() < 0.34F;
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean m_super(Source7061 var1, boolean var2, boolean var3, boolean var4) {
      return var3 || var2 && var4 || var1.m_while().m_super() > 540L;
   }

   private float m_super(float var1) {
      return (float)Math.pow(var1, 0.38);
   }

   private boolean m_super(Source7061 var1, ORn var2, long var3, OOCI var5, OOjo var6, cg var7, cg var8) {
      cg var23 = this.m_super(var1, var2, var7, var8);
      this.f_super[4] = var23;
      if ((cg)((cg)this.f_super[4]) == null) {
         return false;
      }

      float var9 = Source5771.randomRange(0.0, Math.PI * 2);
      double var10 = Math.max(0.08, (var5.f_try - var5.f_super) * 0.5);
      double var12 = Math.max(0.08, (var5.f_transient - var5.f_static) * 0.5);
      double var14 = Source5771.randomRange(1.05, 1.85);
      double var16 = Source5771.randomRange(-(var5.f_long - var5.f_while) * 0.22, (var5.f_long - var5.f_while) * 0.18);
      OOjo var18 = var5.m_transient();
      OOjo var24 = new OOjo(
         var18.f_while + Math.cos(var9) * (var10 + var14),
         OOCJ.m_super(var6.f_static + var16, var5.f_while - (var5.f_long - var5.f_while) * 0.28, var5.f_long + (var5.f_long - var5.f_while) * 0.22),
         var18.f_try + Math.sin(var9) * (var12 + var14)
      );
      this.f_super[3] = var24;
      Source7071 var25 = (Source7071)Source7071.staticFieldsce0e69dbc8d633f2a1709e3066ed0978[1];
      this.f_super[5] = var25;
      Long var26 = var3;
      this.f_super[1] = var26;
      Long var27 = var3 + (long)Source5771.randomRange(145.0, 245.0);
      this.f_super[2] = var27;
      Long var28 = var3 + (long)Source5771.randomRange(520.0, 1180.0);
      this.f_super[0] = var28;
      return true;
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ 161660141;
   }

   private float m_while(float var1) {
      return 1.0F - (float)Math.pow(1.0F - var1, 2.2);
   }

   public Source7065() {
      this.m_static();
      Source7071 var5 = (Source7071)Source7071.staticFieldsce0e69dbc8d633f2a1709e3066ed0978[0];
      this.f_super[5] = var5;
   }

   static {
      ntfClinit();
   }

   private void m_static() {
      if (this.f_super == null) {
         byte[] var1 = f_double;
         Object[] var2 = new Object[6];
         this.f_super = var2;
         Object[] var3 = this.f_super;
         boolean[] var4 = f_long;
         long[] var5 = f_transient;
         Long var6 = 0L;
         var3[0] = var6;
         boolean[] var7 = f_long;
         long[] var8 = f_transient;
         Long var9 = 0L;
         var3[1] = var9;
         byte[] var10 = f_double;
         long[] var11 = f_transient;
         Long var12 = 0L;
         var3[2] = var12;
      }
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[49];
        short[] sArray2 = f_try = sArray;
        sArray2[0] = 0;
        sArray2[1] = 5;
        sArray2[2] = 0;
        sArray2[3] = 1;
        sArray2[4] = 2;
        sArray2[5] = 3;
        sArray2[6] = 4;
        sArray2[7] = 0;
        sArray2[8] = 5;
        sArray2[9] = 5;
        sArray2[10] = 0;
        sArray2[11] = 0;
        sArray2[12] = 0;
        sArray2[13] = 5;
        sArray2[14] = 0;
        sArray2[15] = 2;
        sArray2[16] = 5;
        sArray2[17] = 1;
        sArray2[18] = 2;
        sArray2[19] = 5;
        sArray2[20] = 1;
        sArray2[21] = 2;
        sArray2[22] = 1;
        sArray2[23] = 2;
        sArray2[24] = 1;
        sArray2[25] = 5;
        sArray2[26] = 1;
        sArray2[27] = 3;
        sArray2[28] = 4;
        sArray2[29] = 3;
        sArray2[30] = 4;
        sArray2[31] = 0;
        sArray2[32] = 54;
        sArray2[33] = 4;
        sArray2[34] = 4;
        sArray2[35] = 3;
        sArray2[36] = 1;
        sArray2[37] = 5;
        sArray2[38] = 1;
        sArray2[39] = 2;
        sArray2[40] = 0;
        sArray2[41] = 0;
        sArray2[42] = 5;
        sArray2[43] = 1;
        sArray2[44] = 2;
        sArray2[45] = 3;
        sArray2[46] = 4;
        sArray2[47] = 0;
        sArray2[48] = 0;
        byte[] byArray = new byte[19];
        byte[] byArray2 = f_double = byArray;
        byArray2[0] = 10;
        byArray2[1] = 2;
        byArray2[2] = 3;
        byArray2[3] = 4;
        byArray2[4] = 5;
        byArray2[5] = 6;
        byArray2[6] = 7;
        byArray2[7] = 8;
        byArray2[8] = 9;
        byArray2[9] = 9;
        byArray2[10] = 2;
        byArray2[11] = 3;
        byArray2[12] = 4;
        byArray2[13] = 5;
        byArray2[14] = 6;
        byArray2[15] = 7;
        byArray2[16] = 8;
        byArray2[17] = 6;
        byArray2[18] = 2;
        double[] dArray = new double[27];
        double[] dArray2 = f_static = dArray;
        dArray2[0] = 85.0;
        dArray2[1] = 180.0;
        dArray2[2] = 145.0;
        dArray2[3] = 235.0;
        dArray2[4] = 0.34f;
        dArray2[5] = 0.0;
        dArray2[6] = Math.PI * 2;
        dArray2[7] = 0.08;
        dArray2[8] = 0.5;
        dArray2[9] = 0.08;
        dArray2[10] = 0.5;
        dArray2[11] = 1.05;
        dArray2[12] = 1.85;
        dArray2[13] = 0.22;
        dArray2[14] = 0.18;
        dArray2[15] = 0.28;
        dArray2[16] = 0.22;
        dArray2[17] = 145.0;
        dArray2[18] = 245.0;
        dArray2[19] = 520.0;
        dArray2[20] = 1180.0;
        dArray2[21] = 260.0;
        dArray2[22] = 680.0;
        dArray2[23] = 0.5;
        dArray2[24] = 0.5;
        dArray2[25] = 2.2;
        dArray2[26] = 0.38;
        long[] lArray = new long[12];
        long[] lArray2 = f_transient = lArray;
        lArray2[0] = 0L;
        lArray2[1] = 0L;
        lArray2[2] = 0L;
        lArray2[3] = 1L;
        lArray2[4] = 135L;
        lArray2[5] = 485L;
        lArray2[6] = 540L;
        lArray2[7] = 0L;
        lArray2[8] = 0L;
        lArray2[9] = 0L;
        lArray2[10] = 0L;
        lArray2[11] = 0L;
        float[] fArray = new float[41];
        float[] fArray2 = f_while = fArray;
        fArray2[0] = 0.0f;
        fArray2[1] = 1.0f;
        fArray2[2] = 1.0f;
        fArray2[3] = 1.0f;
        fArray2[4] = 4.8f;
        fArray2[5] = 2.35f;
        fArray2[6] = 1.0f;
        fArray2[7] = 0.7f;
        fArray2[8] = 0.1f;
        fArray2[9] = 1.0f;
        fArray2[10] = -1.0f;
        fArray2[11] = 1.0f;
        fArray2[12] = -1.0f;
        fArray2[13] = 14.0f;
        fArray2[14] = 18.5f;
        fArray2[15] = 23.0f;
        fArray2[16] = 28.5f;
        fArray2[17] = 34.0f;
        fArray2[18] = 41.0f;
        fArray2[19] = -16.0f;
        fArray2[20] = -22.0f;
        fArray2[21] = -30.0f;
        fArray2[22] = -38.0f;
        fArray2[23] = 0.0f;
        fArray2[24] = 3.5f;
        fArray2[25] = -3.5f;
        fArray2[26] = 6.5f;
        fArray2[27] = -6.5f;
        fArray2[28] = 10.0f;
        fArray2[29] = -10.0f;
        fArray2[30] = 14.0f;
        fArray2[31] = -14.0f;
        fArray2[32] = 0.0f;
        fArray2[33] = -90.0f;
        fArray2[34] = 90.0f;
        fArray2[35] = 1.75f;
        fArray2[36] = 16.0f;
        fArray2[37] = -90.0f;
        fArray2[38] = 90.0f;
        fArray2[39] = 1.0f;
        fArray2[40] = 1.0f;
        boolean[] blArray = new boolean[24];
        boolean[] blArray2 = f_long = blArray;
        blArray2[0] = false;
        blArray2[1] = true;
        blArray2[2] = true;
        blArray2[3] = false;
        blArray2[4] = true;
        blArray2[5] = true;
        blArray2[6] = false;
        blArray2[7] = false;
        blArray2[8] = false;
        blArray2[9] = false;
        blArray2[10] = true;
        blArray2[11] = false;
        blArray2[12] = true;
        blArray2[13] = false;
        blArray2[14] = false;
        blArray2[15] = true;
        blArray2[16] = false;
        blArray2[17] = true;
        blArray2[18] = false;
        blArray2[19] = true;
        blArray2[20] = false;
        blArray2[21] = false;
        blArray2[22] = false;
        blArray2[23] = true;
    }
}
