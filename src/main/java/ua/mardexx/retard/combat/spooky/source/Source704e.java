package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source704e {
   private static boolean[] f_while;
   private static byte[] f_static;
   private static long[] f_try;
   private static float[] f_long;
   private static short[] f_transient;
   public Object[] f_super;
   private static double[] f_double;

   private float m_transient() {
      if ((uF)((uy)Source7061.f_super[0]).f_while[21] == null) {
         return 1.0F;
      }

      double var1 = ((uF)((uy)Source7061.f_super[0]).f_while[21]).f_super;
      double var3 = var1 * 0.6 + 0.2;
      return OOCJ.m_super((float)(0.64 + var3 * var3 * 1.72), 0.62F, 1.72F);
   }

   private void m_try() {
      Object[] var1 = this.f_super;
      if (var1 == null) {
         byte[] var2 = f_static;
         Object[] var3 = new Object[16];
         this.f_super = var3;
         Object[] var4 = this.f_super;
         byte[] var5 = f_static;
         long[] var6 = f_try;
         Long var7 = 0L;
         var4[6] = var7;
         byte[] var8 = f_static;
         long[] var9 = f_try;
         Long var10 = 0L;
         var4[7] = var10;
         byte[] var11 = f_static;
         long[] var12 = f_try;
         Long var13 = 0L;
         var4[8] = var13;
         byte[] var14 = f_static;
         long[] var15 = f_try;
         Long var16 = 0L;
         var4[9] = var16;
         byte[] var17 = f_static;
         float[] var18 = f_long;
         Float var19 = 0.0F;
         var4[10] = var19;
         byte[] var20 = f_static;
         float[] var21 = f_long;
         Float var22 = 0.0F;
         var4[11] = var22;
         byte[] var23 = f_static;
         float[] var24 = f_long;
         Float var25 = 0.0F;
         var4[12] = var25;
         byte[] var26 = f_static;
         float[] var27 = f_long;
         Float var28 = 0.0F;
         var4[13] = var28;
         byte[] var29 = f_static;
         float[] var30 = f_long;
         Float var31 = 0.0F;
         var4[14] = var31;
         byte[] var32 = f_static;
         float[] var33 = f_long;
         Float var34 = 0.0F;
         var4[15] = var34;
      }
   }

   private float m_super(int var1) {
      return OOCJ.m_super((float)Math.sqrt(Math.max(400.0F, var1) / 800.0F), 0.7F, 2.0F);
   }

   public void m_super() {
      Long var5 = 0L;
      this.f_super[6] = var5;
      Long var6 = 0L;
      this.f_super[7] = var6;
      Long var7 = 0L;
      this.f_super[8] = var7;
      Long var8 = 0L;
      this.f_super[9] = var8;
      Float var9 = 0.0F;
      this.f_super[10] = var9;
      Float var10 = 0.0F;
      this.f_super[11] = var10;
      Float var11 = 1.0F;
      this.f_super[12] = var11;
      Float var12 = 1.0F;
      this.f_super[13] = var12;
      Float var13 = 1.0F;
      this.f_super[14] = var13;
      Float var14 = Source5771.randomRange(0.0, Math.PI * 2);
      this.f_super[15] = var14;
      ((Source7048)((Source7048)this.f_super[0])).m_super();
      ((Source7068)((Source7068)this.f_super[1])).m_super();
      ((Source5750)((Source5750)this.f_super[2])).m_super();
      ((Source5755)((Source5755)this.f_super[3])).m_super();
      ((Source707a)((Source707a)this.f_super[4])).m_super();
      ((Source5759)((Source5759)this.f_super[5])).m_super();
   }

   private float m_super(float var1, float var2, float var3, boolean var4, boolean var5) {
      if (var1 <= 1.0E-4F) {
         return var2;
      }

      float var6 = var1 / var2;
      float var7 = var4 ? (var5 ? 0.76F : 0.69F) : (var5 ? 0.62F : 0.56F);
      float var8 = (float)Math.pow(Math.max(1.0F, var6), var7) * var2 * var3 * (var4 ? (var5 ? 2.35F : 1.55F) : (var5 ? 1.24F : 0.82F));
      float var9 = var4 ? (var5 ? 0.76F : 0.58F) : (var5 ? 0.42F : 0.3F);
      float var10 = var1 * var9;
      float var11 = Math.max(var8, var10);
      float var12 = var5 ? (var4 ? 58.0F : 28.0F) : (var4 ? 12.0F : 6.6F);
      return OOCJ.m_super(var11, var2, var12);
   }

   private float m_super(float var1, float var2, float var3, boolean var4) {
      if (var2 <= var3 * 2.4F) {
         return Math.max(var3, var1);
      }

      float var5 = var4 ? 0.95F : 1.55F;
      float var6 = var3 * var5;
      return OOCJ.m_super(var1, var3, Math.max(var3, var2 - var6));
   }

   private float m_super(long var1) {
      if ((Long)((Long)this.f_super[6]) <= 0L) {
         Long var8 = var1;
         this.f_super[6] = var8;
         return 1.0F;
      } else {
         float var3 = OOCJ.m_super((float)(var1 - (Long)((Long)this.f_super[6])) / 50.0F, 0.35F, 1.8F);
         Long var9 = var1;
         this.f_super[6] = var9;
         return var3;
      }
   }

   public Source5743 m_super(Source7061 var1, cg var2, Source7069 var3, boolean var4, boolean var5, boolean var6) {
      long var11 = System.currentTimeMillis();
      float var13 = this.m_super(var11);
      this.m_super(var11, var5);
      double var14 = Source576f.m_super();
      float var16 = (float)Math.max(var14, 0.035F);
      float var17 = var3.m_interface();
      float var18 = var3.m_super();
      Source7077 var19 = ((Source7048)((Source7048)this.f_super[0])).m_super(var3, var4, var5, var6, var1.m_while().m_super());
      Source7074 var20 = ((Source7068)((Source7068)this.f_super[1])).m_super(var3, var16, var5);
      int var21 = var3.m_static() && !var3.m_const() && !var3.m_while() && !var3.m_protected() && !var5 && !var4 && var17 <= 7.2F && var18 <= 3.1F ? 1 : 0;
      boolean var22 = this.m_super(var11, var3, var4, var6);
      int var23 = !var3.m_protected() && !var22 && !var19.m_protected() ? 0 : 1;
      float var24 = this.m_transient();
      float var25 = this.m_super(var1.m_static());
      float var26 = var24 * var25;
      float var27 = this.m_super(var17, var16, var26, (var23 != 0), true);
      float var10 = var3.m_long() ? var16 : this.m_super(var18, var16, var26 * 0.64F, (var23 != 0), false);
      if (var23 != 0) {
         var27 = Math.max(var27, var17 * Source5771.randomRange(0.54, 0.78) * (Float)((Float)this.f_super[12]));
         var10 = var3.m_long() ? var16 : Math.max(var10, var18 * Source5771.randomRange(0.34, 0.54) * (Float)((Float)this.f_super[12]));
      }

      if (var3.m_protected()) {
         var27 = Math.max(var27, var17 * Source5771.randomRange(0.92, 1.06));
         var10 = var3.m_long() ? var16 : Math.max(var10, var18 * Source5771.randomRange(0.68, 0.9));
      }

      if (var19.m_protected()) {
         var27 = Math.max(var27, var17 * var19.m_long() * var19.m_double() * Source5771.randomRange(1.06, 1.18));
         var10 = var3.m_long() ? var16 : Math.max(var10, var18 * var19.m_interface() * var19.m_static() * Source5771.randomRange(1.02, 1.12));
      }

      if (var19.m_const()) {
         var27 = Math.max(var27, Math.abs(var19.m_super()) * Source5771.randomRange(0.92, 1.18));
         var10 = var3.m_long() ? var16 : Math.max(var10, Math.abs(var19.m_transient()) * Source5771.randomRange(0.75, 1.05));
      }

      if (var20.m_super()) {
         float var29 = OOCJ.m_const(var20.m_static(), 1.0F, var20.m_while());
         var27 = Math.max(var27, var17 * Source5771.randomRange(0.82, 1.04) * var29);
         var10 = var3.m_long() ? var16 : Math.max(var10, var18 * Source5771.randomRange(0.54, 0.82) * var29);
      }

      if (var21 != 0 && !var19.m_protected()) {
         var27 = Math.max(var16, Math.min(var27, var17 * 0.62F + var16 * 1.4F));
         var10 = var3.m_long() ? var16 : Math.max(var16, Math.min(var10, var18 * 0.56F + var16 * 1.2F));
      } else {
         var27 = ((Source5755)((Source5755)this.f_super[3])).m_super(var27, var17, var16, (var23 != 0), var3.m_const(), true);
         var10 = var3.m_long() ? var16 : ((Source5755)((Source5755)this.f_super[3])).m_super(var10, var18, var16, (var23 != 0), var3.m_const(), false);
      }

      if (var3.m_static() && var17 < 1.15F && var18 < 0.72F) {
         var27 = Math.min(var27, var16 * Source5771.randomRange(1.2, 3.3));
         var10 = var3.m_long() ? var16 : Math.min(var10, var16 * Source5771.randomRange(0.8, 1.9));
      }

      var27 = this.m_super(var27, var17, var16, (var23 != 0));
      var10 = this.m_super(var10, var18, var16, (var23 != 0));
      float var9 = var20.m_super()
         ? Source5771.randomRange(0.86, 1.0)
         : (
            var19.m_protected()
               ? var19.m_try()
               : (
                  var3.m_protected()
                     ? Source5771.randomRange(0.82, 1.0)
                     : (var22 ? Source5771.randomRange(0.82, 1.0) : (var3.m_static() ? Source5771.randomRange(0.42, 0.66) : Source5771.randomRange(0.66, 0.9)))
               )
         );
      float var8 = var20.m_super()
         ? Source5771.randomRange(0.72, 0.94)
         : (
            var19.m_protected()
               ? Math.max(0.78F, var19.m_try() * 0.72F)
               : (
                  var3.m_protected()
                     ? Source5771.randomRange(0.68, 0.92)
                     : (var22 ? Source5771.randomRange(0.64, 0.86) : (var3.m_static() ? Source5771.randomRange(0.28, 0.46) : Source5771.randomRange(0.48, 0.7)))
               )
         );
      if (var21 != 0 && !var19.m_protected()) {
         var9 = Math.min(var9, 0.34F);
         var8 = Math.min(var8, 0.26F);
      }

      Source574f var52 = ((Source707a)((Source707a)this.f_super[4])).m_super(var3, var10, var8, var16, (var23 != 0));
      var10 = var52.m_while();
      var8 = var52.m_super();
      Float var40 = (Float)((Float)this.f_super[10]) + (var27 - (Float)((Float)this.f_super[10])) * OOCJ.m_super(var9 * var13, 0.0F, 1.0F);
      this.f_super[10] = var40;
      Float var41 = (Float)((Float)this.f_super[11]) + (var10 - (Float)((Float)this.f_super[11])) * OOCJ.m_super(var8 * var13, 0.0F, 1.0F);
      this.f_super[11] = var41;
      if (var19.m_protected() || var20.m_super()) {
         float var30 = OOCJ.m_super(
            Source5771.randomRange(var20.m_super() ? 0.42 : 0.28, var20.m_super() ? 0.68 : 0.48) * var13, 0.0F, var20.m_super() ? 0.78F : 0.62F
         );
         Float var42 = OOCJ.m_const(var30, (Float)((Float)this.f_super[10]), var27);
         this.f_super[10] = var42;
         if (!var3.m_long()) {
            float var31 = OOCJ.m_super(var30 * Source5771.randomRange(0.58, 0.82), 0.0F, 0.48F);
            Float var43 = OOCJ.m_const(var31, (Float)((Float)this.f_super[11]), var10);
            this.f_super[11] = var43;
         }

         float var54 = var20.m_super() ? Source5771.randomRange(0.68, 0.92) : var19.m_long();
         float var32 = var20.m_super() ? Source5771.randomRange(0.44, 0.7) : var19.m_interface();
         Float var44 = Math.max((Float)((Float)this.f_super[10]), this.m_super(var17 * var54 * 0.94F, var17, var16, true));
         this.f_super[10] = var44;
         if (!var3.m_long()) {
            Float var45 = Math.max((Float)((Float)this.f_super[11]), this.m_super(var18 * var32 * 0.82F, var18, var16, true));
            this.f_super[11] = var45;
         }
      }

      float var53 = (float)Math.sin(var11 * 0.018 + ((Float)((Float)this.f_super[15])).floatValue()) * var16 * 0.72F * (Float)((Float)this.f_super[13]);
      float var7 = var3.m_const() ? 1.24F : (var19.m_const() ? 1.12F : 1.0F);
      if (var21 != 0 && !var19.m_protected()) {
         var7 *= 0.14F;
      }

      if (var21 != 0 && !var19.m_protected()) {
         var53 *= 0.18F;
      }

      float var55 = (float)Math.cos(var11 * 0.014 + (Float)((Float)this.f_super[15]) * 0.61F) * var16 * 0.28F * (Float)((Float)this.f_super[14]) * var7;
      float var56 = Math.max(var16, (Float)((Float)this.f_super[10]) + var53);
      Source5754 var33 = ((Source5759)((Source5759)this.f_super[5])).m_super(var56, var17, var16, (var23 != 0), (var21 != 0), var19.m_protected());
      var56 = var33.m_while();
      Source576d var34 = ((Source5750)((Source5750)this.f_super[2]))
         .m_super(var1, var2, var3, var56, var16, var23 != 0 || var33.m_super(), var19.m_protected() || var20.m_super(), var6);
      var56 = var34.m_super();
      float var35 = Math.max(var16, (Float)((Float)this.f_super[11]) + (var3.m_long() ? 0.0F : var55));
      return new Source5743(
         this.m_super(var56, var17, var16, var23 != 0 || var33.m_super() || var34.m_while()),
         var3.m_long() ? var16 : this.m_super(var35, var18, var16, (var23 != 0)),
         var23 != 0 || var33.m_super() || var34.m_while(),
         var19.m_super(),
         var19.m_transient(),
         var19.m_const()
      );
   }

   private void m_super(long var1, boolean var3) {
      if (var1 >= (Long)((Long)this.f_super[9])) {
         Float var8 = Source5771.randomRange(var3 ? 0.9 : 0.78, var3 ? 1.28 : 1.16);
         this.f_super[13] = var8;
         Float var9 = Source5771.randomRange(0.72, var3 ? 1.18 : 1.06);
         this.f_super[14] = var9;
         Float var10 = Source5771.randomRange(0.0, Math.PI * 2);
         this.f_super[15] = var10;
         Long var11 = var1 + (long)Source5771.randomRange(var3 ? 85.0 : 160.0, var3 ? 210.0 : 420.0);
         this.f_super[9] = var11;
      }
   }

   private boolean m_super(long var1, Source7069 var3, boolean var4, boolean var5) {
      int var7 = !var3.m_protected()
            && (!var3.m_double() || var3.m_static() && !(var3.m_interface() > 8.2F) && !(var3.m_super() > 3.5F))
            && (!var5 || !var4 || !(var3.m_interface() > 4.0F) && !(var3.m_super() > 2.25F))
         ? 0
         : 1;
      int var6 = var1 < ((Long)this.f_super[8]) ? 1 : 0;
      if (var7 != 0 && var1 >= (Long)((Long)this.f_super[7]) && var1 >= (Long)((Long)this.f_super[8])) {
         Float var13 = Source5771.randomRange(1.04, var3.m_interface() > 18.0F ? 1.46 : 1.28);
         this.f_super[12] = var13;
         Long var14 = var1 + (long)Source5771.randomRange(55.0, 138.0);
         this.f_super[8] = var14;
         Long var15 = var1 + (long)Source5771.randomRange(230.0, 620.0);
         this.f_super[7] = var15;
         var6 = 1;
      }

      if (var6 == 0) {
         Float var16 = 1.0F;
         this.f_super[12] = var16;
      }

      return var7 != 0 || var6 != 0;
   }

   private static long m_while(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ 5242975339259124868L;
   }

   private static int m_while(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ -1805130963;
   }

   public Source704e() {
      this.m_try();
      Source7048 var5 = new Source7048();
      this.f_super[0] = var5;
      Source7068 var6 = new Source7068();
      this.f_super[1] = var6;
      Source5750 var7 = new Source5750();
      this.f_super[2] = var7;
      Source5755 var8 = new Source5755();
      this.f_super[3] = var8;
      Source707a var9 = new Source707a();
      this.f_super[4] = var9;
      Source5759 var10 = new Source5759();
      this.f_super[5] = var10;
      Float var11 = 1.0F;
      this.f_super[12] = var11;
      Float var12 = 1.0F;
      this.f_super[13] = var12;
      Float var13 = 1.0F;
      this.f_super[14] = var13;
      Float var14 = Source5771.randomRange(0.0, Math.PI * 2);
      this.f_super[15] = var14;
   }

   static {
      ntfClinit();
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[75];
        short[] sArray2 = f_transient = sArray;
        sArray2[0] = 0;
        sArray2[1] = 1;
        sArray2[2] = 2;
        sArray2[3] = 3;
        sArray2[4] = 4;
        sArray2[5] = 5;
        sArray2[6] = 12;
        sArray2[7] = 13;
        sArray2[8] = 14;
        sArray2[9] = 15;
        sArray2[10] = 6;
        sArray2[11] = 7;
        sArray2[12] = 8;
        sArray2[13] = 9;
        sArray2[14] = 10;
        sArray2[15] = 11;
        sArray2[16] = 12;
        sArray2[17] = 13;
        sArray2[18] = 14;
        sArray2[19] = 15;
        sArray2[20] = 0;
        sArray2[21] = 1;
        sArray2[22] = 2;
        sArray2[23] = 3;
        sArray2[24] = 4;
        sArray2[25] = 5;
        sArray2[26] = 0;
        sArray2[27] = 1;
        sArray2[28] = 12;
        sArray2[29] = 12;
        sArray2[30] = 3;
        sArray2[31] = 3;
        sArray2[32] = 4;
        sArray2[33] = 10;
        sArray2[34] = 10;
        sArray2[35] = 10;
        sArray2[36] = 11;
        sArray2[37] = 11;
        sArray2[38] = 11;
        sArray2[39] = 10;
        sArray2[40] = 10;
        sArray2[41] = 11;
        sArray2[42] = 11;
        sArray2[43] = 10;
        sArray2[44] = 10;
        sArray2[45] = 11;
        sArray2[46] = 11;
        sArray2[47] = 15;
        sArray2[48] = 13;
        sArray2[49] = 15;
        sArray2[50] = 14;
        sArray2[51] = 10;
        sArray2[52] = 5;
        sArray2[53] = 2;
        sArray2[54] = 11;
        sArray2[55] = 6;
        sArray2[56] = 6;
        sArray2[57] = 6;
        sArray2[58] = 6;
        sArray2[59] = 9;
        sArray2[60] = 13;
        sArray2[61] = 14;
        sArray2[62] = 15;
        sArray2[63] = 9;
        sArray2[64] = 8;
        sArray2[65] = 7;
        sArray2[66] = 8;
        sArray2[67] = 12;
        sArray2[68] = 8;
        sArray2[69] = 7;
        sArray2[70] = 12;
        sArray2[71] = 0;
        sArray2[72] = 21;
        sArray2[73] = 0;
        sArray2[74] = 21;
        byte[] byArray = new byte[11];
        byte[] byArray2 = f_static = byArray;
        byArray2[0] = 16;
        byArray2[1] = 6;
        byArray2[2] = 7;
        byArray2[3] = 8;
        byArray2[4] = 9;
        byArray2[5] = 10;
        byArray2[6] = 11;
        byArray2[7] = 12;
        byArray2[8] = 13;
        byArray2[9] = 14;
        byArray2[10] = 15;
        double[] dArray = new double[85];
        double[] dArray2 = f_double = dArray;
        dArray2[0] = 0.0;
        dArray2[1] = Math.PI * 2;
        dArray2[2] = 0.0;
        dArray2[3] = Math.PI * 2;
        dArray2[4] = 0.035f;
        dArray2[5] = 0.54;
        dArray2[6] = 0.78;
        dArray2[7] = 0.34;
        dArray2[8] = 0.54;
        dArray2[9] = 0.92;
        dArray2[10] = 1.06;
        dArray2[11] = 0.68;
        dArray2[12] = 0.9;
        dArray2[13] = 1.06;
        dArray2[14] = 1.18;
        dArray2[15] = 1.02;
        dArray2[16] = 1.12;
        dArray2[17] = 0.92;
        dArray2[18] = 1.18;
        dArray2[19] = 0.75;
        dArray2[20] = 1.05;
        dArray2[21] = 0.82;
        dArray2[22] = 1.04;
        dArray2[23] = 0.54;
        dArray2[24] = 0.82;
        dArray2[25] = 1.2;
        dArray2[26] = 3.3;
        dArray2[27] = 0.8;
        dArray2[28] = 1.9;
        dArray2[29] = 0.86;
        dArray2[30] = 1.0;
        dArray2[31] = 0.82;
        dArray2[32] = 1.0;
        dArray2[33] = 0.82;
        dArray2[34] = 1.0;
        dArray2[35] = 0.42;
        dArray2[36] = 0.66;
        dArray2[37] = 0.66;
        dArray2[38] = 0.9;
        dArray2[39] = 0.72;
        dArray2[40] = 0.94;
        dArray2[41] = 0.68;
        dArray2[42] = 0.92;
        dArray2[43] = 0.64;
        dArray2[44] = 0.86;
        dArray2[45] = 0.28;
        dArray2[46] = 0.46;
        dArray2[47] = 0.48;
        dArray2[48] = 0.7;
        dArray2[49] = 0.42;
        dArray2[50] = 0.28;
        dArray2[51] = 0.68;
        dArray2[52] = 0.48;
        dArray2[53] = 0.58;
        dArray2[54] = 0.82;
        dArray2[55] = 0.68;
        dArray2[56] = 0.92;
        dArray2[57] = 0.44;
        dArray2[58] = 0.7;
        dArray2[59] = 0.018;
        dArray2[60] = 0.014;
        dArray2[61] = 0.9;
        dArray2[62] = 0.78;
        dArray2[63] = 1.28;
        dArray2[64] = 1.16;
        dArray2[65] = 0.72;
        dArray2[66] = 1.18;
        dArray2[67] = 1.06;
        dArray2[68] = 0.0;
        dArray2[69] = Math.PI * 2;
        dArray2[70] = 85.0;
        dArray2[71] = 160.0;
        dArray2[72] = 210.0;
        dArray2[73] = 420.0;
        dArray2[74] = 1.04;
        dArray2[75] = 1.46;
        dArray2[76] = 1.28;
        dArray2[77] = 55.0;
        dArray2[78] = 138.0;
        dArray2[79] = 230.0;
        dArray2[80] = 620.0;
        dArray2[81] = 0.6;
        dArray2[82] = 0.2;
        dArray2[83] = 0.64;
        dArray2[84] = 1.72;
        float[] fArray = new float[86];
        float[] fArray2 = f_long = fArray;
        fArray2[0] = 1.0f;
        fArray2[1] = 1.0f;
        fArray2[2] = 1.0f;
        fArray2[3] = 0.0f;
        fArray2[4] = 0.0f;
        fArray2[5] = 1.0f;
        fArray2[6] = 1.0f;
        fArray2[7] = 1.0f;
        fArray2[8] = 7.2f;
        fArray2[9] = 3.1f;
        fArray2[10] = 0.64f;
        fArray2[11] = 1.0f;
        fArray2[12] = 0.62f;
        fArray2[13] = 1.4f;
        fArray2[14] = 0.56f;
        fArray2[15] = 1.2f;
        fArray2[16] = 1.15f;
        fArray2[17] = 0.72f;
        fArray2[18] = 0.78f;
        fArray2[19] = 0.72f;
        fArray2[20] = 0.34f;
        fArray2[21] = 0.26f;
        fArray2[22] = 0.0f;
        fArray2[23] = 1.0f;
        fArray2[24] = 0.0f;
        fArray2[25] = 1.0f;
        fArray2[26] = 0.0f;
        fArray2[27] = 0.78f;
        fArray2[28] = 0.62f;
        fArray2[29] = 0.0f;
        fArray2[30] = 0.48f;
        fArray2[31] = 0.94f;
        fArray2[32] = 0.82f;
        fArray2[33] = 0.72f;
        fArray2[34] = 1.24f;
        fArray2[35] = 1.12f;
        fArray2[36] = 1.0f;
        fArray2[37] = 0.14f;
        fArray2[38] = 0.18f;
        fArray2[39] = 0.61f;
        fArray2[40] = 0.28f;
        fArray2[41] = 0.0f;
        fArray2[42] = 1.0f;
        fArray2[43] = 50.0f;
        fArray2[44] = 0.35f;
        fArray2[45] = 1.8f;
        fArray2[46] = 8.2f;
        fArray2[47] = 3.5f;
        fArray2[48] = 4.0f;
        fArray2[49] = 2.25f;
        fArray2[50] = 18.0f;
        fArray2[51] = 1.0f;
        fArray2[52] = 1.0E-4f;
        fArray2[53] = 0.76f;
        fArray2[54] = 0.69f;
        fArray2[55] = 0.62f;
        fArray2[56] = 0.56f;
        fArray2[57] = 1.0f;
        fArray2[58] = 2.35f;
        fArray2[59] = 1.55f;
        fArray2[60] = 1.24f;
        fArray2[61] = 0.82f;
        fArray2[62] = 0.76f;
        fArray2[63] = 0.58f;
        fArray2[64] = 0.42f;
        fArray2[65] = 0.3f;
        fArray2[66] = 58.0f;
        fArray2[67] = 28.0f;
        fArray2[68] = 12.0f;
        fArray2[69] = 6.6f;
        fArray2[70] = 2.4f;
        fArray2[71] = 0.95f;
        fArray2[72] = 1.55f;
        fArray2[73] = 1.0f;
        fArray2[74] = 0.62f;
        fArray2[75] = 1.72f;
        fArray2[76] = 400.0f;
        fArray2[77] = 800.0f;
        fArray2[78] = 0.7f;
        fArray2[79] = 2.0f;
        fArray2[80] = 0.0f;
        fArray2[81] = 0.0f;
        fArray2[82] = 0.0f;
        fArray2[83] = 0.0f;
        fArray2[84] = 0.0f;
        fArray2[85] = 0.0f;
        long[] lArray = new long[9];
        long[] lArray2 = f_try = lArray;
        lArray2[0] = 0L;
        lArray2[1] = 0L;
        lArray2[2] = 0L;
        lArray2[3] = 0L;
        lArray2[4] = 0L;
        lArray2[5] = 0L;
        lArray2[6] = 0L;
        lArray2[7] = 0L;
        lArray2[8] = 0L;
        boolean[] blArray = new boolean[25];
        boolean[] blArray2 = f_while = blArray;
        blArray2[0] = true;
        blArray2[1] = false;
        blArray2[2] = true;
        blArray2[3] = false;
        blArray2[4] = true;
        blArray2[5] = false;
        blArray2[6] = true;
        blArray2[7] = false;
        blArray2[8] = true;
        blArray2[9] = true;
        blArray2[10] = true;
        blArray2[11] = false;
        blArray2[12] = true;
        blArray2[13] = false;
        blArray2[14] = true;
        blArray2[15] = false;
        blArray2[16] = true;
        blArray2[17] = false;
        blArray2[18] = true;
        blArray2[19] = false;
        blArray2[20] = true;
        blArray2[21] = false;
        blArray2[22] = true;
        blArray2[23] = true;
        blArray2[24] = false;
    }
}
