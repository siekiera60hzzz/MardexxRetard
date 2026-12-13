package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source5763 {
   public static Object[] f_super;
   private static byte[] f_static;
   private static boolean[] f_try;
   private static float[] f_long;
   public Object[] f_while;
   private static short[] f_transient;
   private static double[] f_double;
   private static long[] f_protected;

   private void m_super(float[] var1, float var2, float var3, float var4) {
      float var5 = 0.0F;

      for (int var6 = 0; var6 < ((Integer)this.f_while[8]); var6++) {
         float var7 = ((Source576a)((Source576a)this.f_while[0])).m_while(var2, var3);
         if (var6 > 0 && Math.abs(var7 - var5) < var4) {
            var7 += ((Source576a)((Source576a)this.f_while[0])).m_while() * ((Source576a)((Source576a)this.f_while[0])).m_while(var4, var4 * 4.736284F);
            var7 = OOCJ.m_super(var7, var2, var3);
         }

         var1[var6] = var7;
         var5 = var7;
      }
   }

   public void m_super() {
      Long var6 = 0L;
      this.f_while[7] = var6;
      Integer var7 = 0;
      this.f_while[8] = var7;
      Integer var8 = 0;
      this.f_while[9] = var8;
      Integer var9 = 0;
      this.f_while[10] = var9;
      Integer var10 = 0;
      this.f_while[11] = var10;
      Integer var11 = 0;
      this.f_while[12] = var11;
      Integer var12 = 0;
      this.f_while[13] = var12;
      Float var13 = 0.0F;
      this.f_while[14] = var13;
      Float var14 = 0.0F;
      this.f_while[15] = var14;
      Float var15 = 0.0F;
      this.f_while[16] = var15;
      Boolean var16 = false;
      this.f_while[17] = var16;
      Boolean var17 = false;
      this.f_while[18] = var17;

      for (int var1 = 0; var1 < 9; var1++) {
         ((float[])((float[])this.f_while[1]))[var1] = 0.0F;
         ((float[])((float[])this.f_while[2]))[var1] = 0.0F;
         ((float[])((float[])this.f_while[3]))[var1] = 0.0F;
         ((float[])((float[])this.f_while[4]))[var1] = 0.0F;
         ((float[])((float[])this.f_while[5]))[var1] = 1.0F;
         ((float[])((float[])this.f_while[6]))[var1] = 1.0F;
      }

      ((Source576a)((Source576a)this.f_while[0])).m_super();
   }

   private float m_super(float var1, float var2, float var3, boolean var4) {
      float var5 = var4 ? (Float)((Float)this.f_while[15]) : (Float)((Float)this.f_while[16]);
      float var6 = var3 * (var4 ? 3.8273628F + (Float)((Float)this.f_while[14]) * 3.1726382F : 1.6273628F + (Float)((Float)this.f_while[14]) * 1.3726382F);
      float var7 = Math.abs(var2) + var6;
      if (Math.abs(var2) > var3 * (var4 ? 5.8273625F : 2.7362838F) && Math.signum(var1) != Math.signum(var2)) {
         var7 = Math.min(var7, var6 * ((Source576a)((Source576a)this.f_while[0])).m_while(0.43628374F, 0.82736284F));
      }

      return OOCJ.m_super(var1, -Math.min(var5, var7), Math.min(var5, var7));
   }

   public boolean m_super(long var1) {
      if (!(Boolean)((Boolean)this.f_while[18])) {
         return false;
      }

      if (var1 <= (Long)((Long)this.f_while[7]) && (Integer)((Integer)this.f_while[9]) < (Integer)((Integer)this.f_while[8])) {
         return true;
      }

      Boolean var7 = false;
      this.f_while[18] = var7;
      return false;
   }

   private float m_super(float var1, float var2, boolean var3) {
      int var4 = Math.max(1, Math.round(var1 / var2));
      int var5 = var3 ? (Integer)((Integer)this.f_while[12]) : (Integer)((Integer)this.f_while[13]);
      if (var4 == var5) {
         var4 += ((Source576a)((Source576a)this.f_while[0])).m_while() * ((Source576a)((Source576a)this.f_while[0])).m_super(1, var3 ? 6 : 4);
         var4 = Math.max(1, var4);
      }

      if (var3) {
         Integer var10 = var4;
         this.f_while[12] = var10;
      } else {
         Integer var11 = var4;
         this.f_while[13] = var11;
      }

      return var4 * var2;
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ -1971512842;
   }

   private float m_super(float var1, float var2, double var3, boolean var5) {
      if (!(Math.abs(var1) <= 1.0E-4F) && !(var3 <= 1.0E-5)) {
         int var6 = Math.round(var1 / (float)var3);
         if (var6 == 0 && Math.abs(var2) > (float)var3) {
            var6 = var2 > 0.0F ? 1 : -1;
         } else if (var6 == 0) {
            var6 = var1 > 0.0F ? 1 : -1;
         }

         int var7 = var5 ? (Integer)((Integer)this.f_while[10]) : (Integer)((Integer)this.f_while[11]);
         if (var6 == var7 && Math.abs(var6) > 1) {
            var6 += var6 > 0 ? ((Source576a)((Source576a)this.f_while[0])).m_super(-1, 2) : ((Source576a)((Source576a)this.f_while[0])).m_super(-2, 1);
            if (var6 == 0) {
               var6 = var7 > 0 ? 1 : -1;
            }
         }

         if (var5) {
            Integer var12 = var6;
            this.f_while[10] = var12;
         } else {
            Integer var13 = var6;
            this.f_while[11] = var13;
         }

         return var6 * (float)var3;
      } else {
         return var1;
      }
   }

   private int m_super(float var1, float var2) {
      return Math.abs(var1) <= 1.0E-4F ? 0 : Math.round(var1 / var2);
   }

   private float m_super(float var1, float[] var2, int var3, float var4, boolean var5) {
      if (var3 <= 0) {
         return var1;
      }

      int var6 = this.m_super(var1, var4);
      int var7 = this.m_super(var2[var3 - 1], var4);
      if (var6 == var7 || var3 > 1 && var6 - var7 == var7 - this.m_super(var2[var3 - 2], var4)) {
         float var8 = Math.abs(var1) > 1.0E-4F ? Math.signum(var1) : ((Source576a)((Source576a)this.f_while[0])).m_while();
         var1 += var8 * var4 * ((Source576a)((Source576a)this.f_while[0])).m_while(var5 ? 0.6273628F : 0.32736284F, var5 ? 2.1726382F : 1.1726383F);
      }

      return var1;
   }

   private void m_super(float[] var1, float[] var2, float var3, float var4, float var5, float var6, boolean var7, boolean var8) {
      float var9 = this.m_while(var3, var4);
      float var10 = Math.max(Math.abs(var3), Math.abs(var4) * ((Source576a)((Source576a)this.f_while[0])).m_while(0.09273628F, var7 ? 0.26372838F : 0.17263828F));
      float var11 = var9
         * (
            var10 * ((Source576a)((Source576a)this.f_while[0])).m_while(var7 ? 0.43628374F : 0.32736284F, var7 ? 0.8726383F : 0.7362837F)
               + var5 * ((Source576a)((Source576a)this.f_while[0])).m_while(var7 ? 0.7362837F : 0.26372838F, var7 ? 4.1726384F : 1.7362838F)
         );
      float var12 = 0.0F;
      float[] var13 = new float[9];

      for (int var14 = 0; var14 < ((Integer)this.f_while[8]); var14++) {
         float var15 = ((Source576a)((Source576a)this.f_while[0])).m_while(0.11726373F, 1.0F);
         if (var14 == 0 && ((Source576a)((Source576a)this.f_while[0])).m_super(var7 ? 0.42736283F : 0.32736284F)) {
            var15 += ((Source576a)((Source576a)this.f_while[0])).m_while(0.32736284F, 0.9273628F);
         }

         if (var14 > 1 && ((Source576a)((Source576a)this.f_while[0])).m_super(0.26372838F)) {
            var15 *= ((Source576a)((Source576a)this.f_while[0])).m_while(0.32736284F, 0.7362837F);
         }

         var13[var14] = var15;
         var12 += var15;
      }

      for (int var18 = 0; var18 < ((Integer)this.f_while[8]); var18++) {
         float var19 = var9;
         if (var18 > 0 && ((Source576a)((Source576a)this.f_while[0])).m_super((var7 ? 0.17263828F : 0.21736284F) + (Float)((Float)this.f_while[14]) * 0.06372837F)) {
            var19 = -var19;
         }

         if (var8 && var7 && ((Source576a)((Source576a)this.f_while[0])).m_super(0.32736284F)) {
            var19 = -var19;
         }

         float var16 = var11 * (var13[var18] / Math.max(0.001F, var12));
         float var17 = var19
            * var5
            * ((Source576a)((Source576a)this.f_while[0]))
               .m_while(
                  var7 ? 0.21736284F : 0.08273628F,
                  var7 ? 2.8273628F + (Float)((Float)this.f_while[14]) * 1.9273628F : 0.9273628F + (Float)((Float)this.f_while[14]) * 0.82736284F
               );
         if (((Source576a)((Source576a)this.f_while[0])).m_super(0.38273627F)) {
            var17 *= ((Source576a)((Source576a)this.f_while[0])).m_while(-0.82736284F, 0.5637284F);
         }

         var16 = OOCJ.m_super(var16 + var17, -var6, var6);
         var1[var18] = this.m_super(var16, var1, var18, var5, var7);
         var2[var18] = ((Source576a)((Source576a)this.f_while[0]))
            .m_while(
               var7 ? 0.08372837F : 0.06372837F,
               var7 ? 0.32736284F + (Float)((Float)this.f_while[14]) * 0.16372837F : 0.23628373F + (Float)((Float)this.f_while[14]) * 0.12736283F
            );
      }
   }

   public void m_super(long var1, cg var3, cg var4, cg var5, double var6, float var8, float var9, boolean var10, float var11, boolean var12) {
      float var13 = (float)Math.max(var6, 0.035F);
      float var14 = Source576f.m_super(var3.m_protected(), var4.m_protected());
      float var15 = var4.m_super() - var3.m_super();
      float var16 = Source576f.m_super(var5.m_protected(), var4.m_protected());
      float var17 = var4.m_super() - var5.m_super();
      if (Math.abs(var16) <= var13 * 0.82736284F) {
         var16 = var14 * ((Source576a)((Source576a)this.f_while[0])).m_while(0.17263828F, var10 ? 0.47263828F : 0.32736284F);
      }

      if (Math.abs(var17) <= var13 * 0.5273628F) {
         var17 = var15 * ((Source576a)((Source576a)this.f_while[0])).m_while(0.11726373F, var10 ? 0.38273627F : 0.26372838F);
      }

      Boolean var24 = var10;
      this.f_while[17] = var24;
      Float var25 = var11;
      this.f_while[14] = var25;
      Integer var26 = 0;
      this.f_while[9] = var26;
      Integer var27 = var10 ? ((Source576a)((Source576a)this.f_while[0])).m_super(4, 7) : ((Source576a)((Source576a)this.f_while[0])).m_super(3, 6);
      this.f_while[8] = var27;
      Long var28 = var1 + (long)((Source576a)((Source576a)this.f_while[0])).m_while(var10 ? 96.273636F : 136.37263F, var10 ? 196.93738F : 264.82736F);
      this.f_while[7] = var28;
      Integer var29 = 0;
      this.f_while[10] = var29;
      Integer var30 = 0;
      this.f_while[11] = var30;
      Integer var31 = 0;
      this.f_while[12] = var31;
      Integer var32 = 0;
      this.f_while[13] = var32;
      float var18 = var10 ? 1.9373773F : 1.5273628F;
      float var19 = var10 ? 1.6273628F : 1.3726382F;
      Float var33 = Math.max(
         var13 * (var10 ? 6.8273625F : 4.736284F), Math.min(var8 * var18, Math.abs(var14) * 0.7362837F + var13 * (var10 ? 12.827362F : 7.736284F))
      );
      this.f_while[15] = var33;
      Float var34 = Math.max(
         var13 * (var10 ? 3.2726383F : 2.1726382F), Math.min(var9 * var19, Math.abs(var15) * 0.6273628F + var13 * (var10 ? 5.6273627F : 3.5273628F))
      );
      this.f_while[16] = var34;
      this.m_super((float[])((float[])this.f_while[1]), (float[])((float[])this.f_while[3]), var16, var14, var13, (Float)((Float)this.f_while[15]), true, var12);
      this.m_super((float[])((float[])this.f_while[2]), (float[])((float[])this.f_while[4]), var17, var15, var13, (Float)((Float)this.f_while[16]), false, false);
      this.m_super((float[])((float[])this.f_while[5]), var10 ? 1.6232324F : 1.0273628F, var10 ? 1.9373773F : 1.4273628F, 0.04736283F);
      this.m_super((float[])((float[])this.f_while[6]), var10 ? 1.1172637F : 0.9273628F, var10 ? 1.6273628F : 1.2637284F, 0.03628373F);
      Boolean var35 = true;
      this.f_while[18] = var35;
   }

   public Source5778 m_super(cg var1, cg var2, cg var3, double var4, boolean var6, float var7, float var8, long var9) {
      if (!this.m_super(var9)) {
         return Source5778.m_super(var3, var7, var8);
      }

      float var11 = (float)Math.max(var4, 0.035F);
      int var10002 = (Integer)((Integer)this.f_while[9]);
      Integer var24 = var10002 + 1;
      this.f_while[9] = var24;
      int var12 = var10002;
      float var13 = Source576f.m_super(var3.m_protected(), var2.m_protected());
      float var14 = var6 ? 0.0F : var2.m_super() - var3.m_super();
      float var15 = ((float[])((float[])this.f_while[1]))[var12]
         + var13 * ((float[])((float[])this.f_while[3]))[var12]
         + ((Source576a)((Source576a)this.f_while[0])).m_super(true, var11 * (0.26372838F + (Float)((Float)this.f_while[14]) * 0.6273628F));
      float var16 = var6
         ? 0.0F
         : ((float[])((float[])this.f_while[2]))[var12]
            + var14 * ((float[])((float[])this.f_while[4]))[var12]
            + ((Source576a)((Source576a)this.f_while[0])).m_super(false, var11 * (0.11726373F + (Float)((Float)this.f_while[14]) * 0.32736284F));
      var15 = this.m_super(var15, var13, var11, true);
      var16 = var6 ? 0.0F : this.m_super(var16, var14, var11, false);
      var15 = this.m_super(var15, var13, var4, true);
      var16 = var6 ? 0.0F : this.m_super(var16, var14, var4, false);
      cg var17 = new cg(var3.m_protected() + var15, OOCJ.m_super(var3.m_super() + var16, -90.0F, 90.0F));
      float var18 = this.m_super(
         Math.max(
            Math.abs(Source576f.m_super(var1.m_protected(), var17.m_protected())) + var11,
            var7 * ((float[])((float[])this.f_while[5]))[var12] + Math.abs(var15) * ((Source576a)((Source576a)this.f_while[0])).m_while(0.26372838F, 0.82736284F)
         ),
         var11,
         true
      );
      float var19 = this.m_super(
         Math.max(
            Math.abs(var17.m_super() - var1.m_super()) + var11,
            var8 * ((float[])((float[])this.f_while[6]))[var12] + Math.abs(var16) * ((Source576a)((Source576a)this.f_while[0])).m_while(0.17263828F, 0.6273628F)
         ),
         var11,
         false
      );
      return new Source5778(var17, var15, var16, var18, var19, true);
   }

   private float m_while(float var1, float var2) {
      if (Math.abs(var1) > 1.0E-4F) {
         return var1 > 0.0F ? 1.0F : -1.0F;
      } else if (Math.abs(var2) > 1.0E-4F) {
         return var2 > 0.0F ? 1.0F : -1.0F;
      } else {
         return ((Source576a)((Source576a)this.f_while[0])).m_while();
      }
   }

   private static long m_while(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ 354385569146599834L;
   }

   public Source5763() {
      this.m_static();
      Source576a var5 = new Source576a();
      this.f_while[0] = var5;
      float[] var6 = new float[9];
      this.f_while[1] = var6;
      float[] var7 = new float[9];
      this.f_while[2] = var7;
      float[] var8 = new float[9];
      this.f_while[3] = var8;
      float[] var9 = new float[9];
      this.f_while[4] = var9;
      float[] var10 = new float[9];
      this.f_while[5] = var10;
      float[] var11 = new float[9];
      this.f_while[6] = var11;
   }

   static {
      ntfClinit();
   }

   private void m_static() {
      Object[] var1 = this.f_while;
      if (var1 == null) {
         byte[] var2 = f_static;
         Object[] var3 = new Object[19];
         this.f_while = var3;
         Object[] var4 = this.f_while;
         byte[] var5 = f_static;
         long[] var6 = f_protected;
         Long var7 = 0L;
         var4[7] = var7;
         byte[] var8 = f_static;
         boolean[] var9 = f_try;
         Integer var10 = 0;
         var4[8] = var10;
         byte[] var11 = f_static;
         boolean[] var12 = f_try;
         Integer var13 = 0;
         var4[9] = var13;
         byte[] var14 = f_static;
         boolean[] var15 = f_try;
         Integer var16 = 0;
         var4[10] = var16;
         byte[] var17 = f_static;
         boolean[] var18 = f_try;
         Integer var19 = 0;
         var4[11] = var19;
         byte[] var20 = f_static;
         boolean[] var21 = f_try;
         Integer var22 = 0;
         var4[12] = var22;
         byte[] var23 = f_static;
         boolean[] var24 = f_try;
         Integer var25 = 0;
         var4[13] = var25;
         byte[] var26 = f_static;
         float[] var27 = f_long;
         Float var28 = 0.0F;
         var4[14] = var28;
         byte[] var29 = f_static;
         float[] var30 = f_long;
         Float var31 = 0.0F;
         var4[15] = var31;
         byte[] var32 = f_static;
         float[] var33 = f_long;
         Float var34 = 0.0F;
         var4[16] = var34;
         byte[] var35 = f_static;
         boolean[] var36 = f_try;
         Boolean var37 = false;
         var4[17] = var37;
         byte[] var38 = f_static;
         boolean[] var39 = f_try;
         Boolean var40 = false;
         var4[18] = var40;
      }
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[115];
        short[] sArray2 = f_transient = sArray;
        sArray2[0] = 0;
        sArray2[1] = 1;
        sArray2[2] = 2;
        sArray2[3] = 3;
        sArray2[4] = 4;
        sArray2[5] = 5;
        sArray2[6] = 6;
        sArray2[7] = 7;
        sArray2[8] = 8;
        sArray2[9] = 9;
        sArray2[10] = 10;
        sArray2[11] = 11;
        sArray2[12] = 12;
        sArray2[13] = 13;
        sArray2[14] = 14;
        sArray2[15] = 15;
        sArray2[16] = 16;
        sArray2[17] = 17;
        sArray2[18] = 18;
        sArray2[19] = 1;
        sArray2[20] = 2;
        sArray2[21] = 3;
        sArray2[22] = 4;
        sArray2[23] = 5;
        sArray2[24] = 6;
        sArray2[25] = 0;
        sArray2[26] = 0;
        sArray2[27] = 0;
        sArray2[28] = 17;
        sArray2[29] = 14;
        sArray2[30] = 9;
        sArray2[31] = 0;
        sArray2[32] = 0;
        sArray2[33] = 8;
        sArray2[34] = 0;
        sArray2[35] = 7;
        sArray2[36] = 10;
        sArray2[37] = 11;
        sArray2[38] = 12;
        sArray2[39] = 13;
        sArray2[40] = 15;
        sArray2[41] = 16;
        sArray2[42] = 1;
        sArray2[43] = 3;
        sArray2[44] = 15;
        sArray2[45] = 2;
        sArray2[46] = 4;
        sArray2[47] = 16;
        sArray2[48] = 5;
        sArray2[49] = 6;
        sArray2[50] = 18;
        sArray2[51] = 18;
        sArray2[52] = 7;
        sArray2[53] = 9;
        sArray2[54] = 8;
        sArray2[55] = 18;
        sArray2[56] = 9;
        sArray2[57] = 9;
        sArray2[58] = 1;
        sArray2[59] = 3;
        sArray2[60] = 0;
        sArray2[61] = 14;
        sArray2[62] = 2;
        sArray2[63] = 4;
        sArray2[64] = 0;
        sArray2[65] = 14;
        sArray2[66] = 5;
        sArray2[67] = 0;
        sArray2[68] = 6;
        sArray2[69] = 0;
        sArray2[70] = 0;
        sArray2[71] = 0;
        sArray2[72] = 0;
        sArray2[73] = 8;
        sArray2[74] = 0;
        sArray2[75] = 0;
        sArray2[76] = 0;
        sArray2[77] = 0;
        sArray2[78] = 0;
        sArray2[79] = 8;
        sArray2[80] = 0;
        sArray2[81] = 14;
        sArray2[82] = 0;
        sArray2[83] = 0;
        sArray2[84] = 14;
        sArray2[85] = 14;
        sArray2[86] = 0;
        sArray2[87] = 0;
        sArray2[88] = 0;
        sArray2[89] = 14;
        sArray2[90] = 14;
        sArray2[91] = 0;
        sArray2[92] = 0;
        sArray2[93] = 8;
        sArray2[94] = 0;
        sArray2[95] = 0;
        sArray2[96] = 0;
        sArray2[97] = 15;
        sArray2[98] = 16;
        sArray2[99] = 14;
        sArray2[100] = 14;
        sArray2[101] = 0;
        sArray2[102] = 10;
        sArray2[103] = 11;
        sArray2[104] = 0;
        sArray2[105] = 0;
        sArray2[106] = 10;
        sArray2[107] = 11;
        sArray2[108] = 12;
        sArray2[109] = 13;
        sArray2[110] = 0;
        sArray2[111] = 0;
        sArray2[112] = 12;
        sArray2[113] = 13;
        sArray2[114] = 0;
        byte[] byArray = new byte[35];
        byte[] byArray2 = f_static = byArray;
        byArray2[0] = 9;
        byArray2[1] = 9;
        byArray2[2] = 9;
        byArray2[3] = 9;
        byArray2[4] = 9;
        byArray2[5] = 9;
        byArray2[6] = 9;
        byArray2[7] = 4;
        byArray2[8] = 7;
        byArray2[9] = 3;
        byArray2[10] = 6;
        byArray2[11] = 9;
        byArray2[12] = 2;
        byArray2[13] = -1;
        byArray2[14] = -1;
        byArray2[15] = -1;
        byArray2[16] = 2;
        byArray2[17] = -2;
        byArray2[18] = -1;
        byArray2[19] = 6;
        byArray2[20] = 4;
        byArray2[21] = 19;
        byArray2[22] = 7;
        byArray2[23] = 8;
        byArray2[24] = 9;
        byArray2[25] = 10;
        byArray2[26] = 11;
        byArray2[27] = 12;
        byArray2[28] = 13;
        byArray2[29] = 14;
        byArray2[30] = 15;
        byArray2[31] = 16;
        byArray2[32] = 17;
        byArray2[33] = 18;
        byArray2[34] = 9;
        double[] dArray = new double[3];
        double[] dArray2 = f_double = dArray;
        dArray2[0] = 0.035f;
        dArray2[1] = 0.035f;
        dArray2[2] = 1.0E-5;
        long[] lArray = new long[2];
        long[] lArray2 = f_protected = lArray;
        lArray2[0] = 0L;
        lArray2[1] = 0L;
        float[] fArray = new float[130];
        float[] fArray2 = f_long = fArray;
        fArray2[0] = 0.0f;
        fArray2[1] = 0.0f;
        fArray2[2] = 0.0f;
        fArray2[3] = 0.0f;
        fArray2[4] = 0.0f;
        fArray2[5] = 0.0f;
        fArray2[6] = 0.0f;
        fArray2[7] = 1.0f;
        fArray2[8] = 1.0f;
        fArray2[9] = 0.82736284f;
        fArray2[10] = 0.17263828f;
        fArray2[11] = 0.47263828f;
        fArray2[12] = 0.32736284f;
        fArray2[13] = 0.5273628f;
        fArray2[14] = 0.11726373f;
        fArray2[15] = 0.38273627f;
        fArray2[16] = 0.26372838f;
        fArray2[17] = 96.273636f;
        fArray2[18] = 136.37263f;
        fArray2[19] = 196.93738f;
        fArray2[20] = 264.82736f;
        fArray2[21] = 1.9373773f;
        fArray2[22] = 1.5273628f;
        fArray2[23] = 1.6273628f;
        fArray2[24] = 1.3726382f;
        fArray2[25] = 6.8273625f;
        fArray2[26] = 4.736284f;
        fArray2[27] = 0.7362837f;
        fArray2[28] = 12.827362f;
        fArray2[29] = 7.736284f;
        fArray2[30] = 3.2726383f;
        fArray2[31] = 2.1726382f;
        fArray2[32] = 0.6273628f;
        fArray2[33] = 5.6273627f;
        fArray2[34] = 3.5273628f;
        fArray2[35] = 1.6232324f;
        fArray2[36] = 1.0273628f;
        fArray2[37] = 1.9373773f;
        fArray2[38] = 1.4273628f;
        fArray2[39] = 0.04736283f;
        fArray2[40] = 1.1172637f;
        fArray2[41] = 0.9273628f;
        fArray2[42] = 1.6273628f;
        fArray2[43] = 1.2637284f;
        fArray2[44] = 0.03628373f;
        fArray2[45] = 0.0f;
        fArray2[46] = 0.26372838f;
        fArray2[47] = 0.6273628f;
        fArray2[48] = 0.0f;
        fArray2[49] = 0.11726373f;
        fArray2[50] = 0.32736284f;
        fArray2[51] = 0.0f;
        fArray2[52] = 0.0f;
        fArray2[53] = -90.0f;
        fArray2[54] = 90.0f;
        fArray2[55] = 0.26372838f;
        fArray2[56] = 0.82736284f;
        fArray2[57] = 0.17263828f;
        fArray2[58] = 0.6273628f;
        fArray2[59] = 0.09273628f;
        fArray2[60] = 0.26372838f;
        fArray2[61] = 0.17263828f;
        fArray2[62] = 0.43628374f;
        fArray2[63] = 0.32736284f;
        fArray2[64] = 0.8726383f;
        fArray2[65] = 0.7362837f;
        fArray2[66] = 0.7362837f;
        fArray2[67] = 0.26372838f;
        fArray2[68] = 4.1726384f;
        fArray2[69] = 1.7362838f;
        fArray2[70] = 0.0f;
        fArray2[71] = 0.11726373f;
        fArray2[72] = 1.0f;
        fArray2[73] = 0.42736283f;
        fArray2[74] = 0.32736284f;
        fArray2[75] = 0.32736284f;
        fArray2[76] = 0.9273628f;
        fArray2[77] = 0.26372838f;
        fArray2[78] = 0.32736284f;
        fArray2[79] = 0.7362837f;
        fArray2[80] = 0.17263828f;
        fArray2[81] = 0.21736284f;
        fArray2[82] = 0.06372837f;
        fArray2[83] = 0.32736284f;
        fArray2[84] = 0.001f;
        fArray2[85] = 0.21736284f;
        fArray2[86] = 0.08273628f;
        fArray2[87] = 2.8273628f;
        fArray2[88] = 1.9273628f;
        fArray2[89] = 0.9273628f;
        fArray2[90] = 0.82736284f;
        fArray2[91] = 0.38273627f;
        fArray2[92] = -0.82736284f;
        fArray2[93] = 0.5637284f;
        fArray2[94] = 0.08372837f;
        fArray2[95] = 0.06372837f;
        fArray2[96] = 0.32736284f;
        fArray2[97] = 0.16372837f;
        fArray2[98] = 0.23628373f;
        fArray2[99] = 0.12736283f;
        fArray2[100] = 1.0E-4f;
        fArray2[101] = 0.6273628f;
        fArray2[102] = 0.32736284f;
        fArray2[103] = 2.1726382f;
        fArray2[104] = 1.1726383f;
        fArray2[105] = 0.0f;
        fArray2[106] = 4.736284f;
        fArray2[107] = 3.8273628f;
        fArray2[108] = 3.1726382f;
        fArray2[109] = 1.6273628f;
        fArray2[110] = 1.3726382f;
        fArray2[111] = 5.8273625f;
        fArray2[112] = 2.7362838f;
        fArray2[113] = 0.43628374f;
        fArray2[114] = 0.82736284f;
        fArray2[115] = 1.0E-4f;
        fArray2[116] = 0.0f;
        fArray2[117] = 0.0f;
        fArray2[118] = 1.0E-4f;
        fArray2[119] = 1.0E-4f;
        fArray2[120] = 0.0f;
        fArray2[121] = 1.0f;
        fArray2[122] = -1.0f;
        fArray2[123] = 1.0E-4f;
        fArray2[124] = 0.0f;
        fArray2[125] = 1.0f;
        fArray2[126] = -1.0f;
        fArray2[127] = 0.0f;
        fArray2[128] = 0.0f;
        fArray2[129] = 0.0f;
        boolean[] blArray = new boolean[57];
        boolean[] blArray2 = f_try = blArray;
        blArray2[0] = false;
        blArray2[1] = false;
        blArray2[2] = false;
        blArray2[3] = false;
        blArray2[4] = false;
        blArray2[5] = false;
        blArray2[6] = false;
        blArray2[7] = false;
        blArray2[8] = false;
        blArray2[9] = false;
        blArray2[10] = false;
        blArray2[11] = false;
        blArray2[12] = false;
        blArray2[13] = false;
        blArray2[14] = true;
        blArray2[15] = false;
        blArray2[16] = false;
        blArray2[17] = true;
        blArray2[18] = false;
        blArray2[19] = false;
        blArray2[20] = false;
        blArray2[21] = true;
        blArray2[22] = true;
        blArray2[23] = true;
        blArray2[24] = false;
        blArray2[25] = true;
        blArray2[26] = false;
        blArray2[27] = true;
        blArray2[28] = false;
        blArray2[29] = true;
        blArray2[30] = false;
        blArray2[31] = true;
        blArray2[32] = false;
        blArray2[33] = true;
        blArray2[34] = false;
        blArray2[35] = true;
        blArray2[36] = true;
        blArray2[37] = false;
        blArray2[38] = true;
        blArray2[39] = true;
        blArray2[40] = true;
        blArray2[41] = true;
        blArray2[42] = true;
        blArray2[43] = true;
        blArray2[44] = true;
        blArray2[45] = true;
        blArray2[46] = false;
        blArray2[47] = false;
        blArray2[48] = false;
        blArray2[49] = false;
        blArray2[50] = false;
        blArray2[51] = false;
        blArray2[52] = false;
        blArray2[53] = false;
        blArray2[54] = false;
        blArray2[55] = true;
        blArray2[56] = false;
        boolean[] blArray3 = f_try;
        Object[] objectArray = new Object[1];
        Object[] objectArray2 = f_super = objectArray;
        boolean[] blArray4 = f_try;
        byte[] byArray3 = f_static;
        Integer n = 9;
        objectArray2[0] = n;
    }
}
