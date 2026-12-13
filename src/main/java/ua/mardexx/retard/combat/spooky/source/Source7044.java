package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source7044 {
   private static double[] f_while;
   public Object[] f_super;
   private static boolean[] f_static;
   private static byte[] f_try;
   private static float[] f_long;
   private static short[] f_transient;

   private float m_transient() {
      return ((Integer)this.f_super[14]) <= 1 ? 1.0F : OOCJ.m_super((float)((Integer)((Integer)this.f_super[13])).intValue() / ((Integer)((Integer)this.f_super[14]) - 1), 0.0F, 1.0F);
   }

   private void m_super(float var1, boolean var2, boolean var3, boolean var4, boolean var5, float var6, float var7) {
      float var8 = OOCJ.m_super(var1 + (var2 ? 0.32F : 0.0F) + (var4 ? 0.18F : 0.0F) + (var5 ? 0.16F : 0.0F), 0.0F, 1.35F);
      Integer var13 = ((Source576a)((Source576a)this.f_super[0])).m_super(0, 4);
      this.f_super[15] = var13;
      Integer var14 = ((Source576a)((Source576a)this.f_super[0])).m_super(3, !var5 && !var4 ? 7 : 5);
      this.f_super[14] = var14;
      Integer var15 = (Integer)((Integer)this.f_super[14]);
      this.f_super[12] = var15;
      Integer var16 = 0;
      this.f_super[13] = var16;
      Float var17 = ((Source576a)((Source576a)this.f_super[0])).m_while(var3 ? 0.42F : 0.56F, var3 ? 0.76F : 0.92F)
         + var8 * ((Source576a)((Source576a)this.f_super[0])).m_while(0.04F, 0.16F);
      this.f_super[3] = var17;
      Float var18 = ((Source576a)((Source576a)this.f_super[0])).m_while(0.26F, 0.58F) + var8 * ((Source576a)((Source576a)this.f_super[0])).m_while(0.02F, 0.1F);
      this.f_super[4] = var18;
      Float var19 = ((Source576a)((Source576a)this.f_super[0])).m_while(1.4F, 6.8F + var8 * 2.2F);
      this.f_super[5] = var19;
      Float var20 = ((Source576a)((Source576a)this.f_super[0])).m_while(0.85F, var2 ? 4.1F : 2.6F) + OOCJ.m_super(var7 / 8.0F, 0.0F, 1.4F);
      this.f_super[6] = var20;
      Float var21 = ((Source576a)((Source576a)this.f_super[0])).m_while(0.8F, 3.4F + var8);
      this.f_super[7] = var21;
      Float var22 = ((Source576a)((Source576a)this.f_super[0])).m_while(0.22F, 1.25F);
      this.f_super[8] = var22;
      Float var23 = this.m_while(var6);
      this.f_super[9] = var23;
      Float var24 = ((Source576a)((Source576a)this.f_super[0])).m_super(0.0F, 2.0F);
      this.f_super[10] = var24;
      if ((Integer)((Integer)this.f_super[15]) == 1) {
         Float var25 = (Float)((Float)this.f_super[3]) * ((Source576a)((Source576a)this.f_super[0])).m_while(0.82F, 0.96F);
         this.f_super[3] = var25;
         Float var26 = (Float)((Float)this.f_super[5]) * ((Source576a)((Source576a)this.f_super[0])).m_while(1.25F, 1.7F);
         this.f_super[5] = var26;
      } else if ((Integer)((Integer)this.f_super[15]) == 2) {
         Float var27 = (Float)((Float)this.f_super[3]) * ((Source576a)((Source576a)this.f_super[0])).m_while(1.04F, 1.18F);
         this.f_super[3] = var27;
         Float var28 = (Float)((Float)this.f_super[4]) * ((Source576a)((Source576a)this.f_super[0])).m_while(0.72F, 0.9F);
         this.f_super[4] = var28;
      } else if ((Integer)((Integer)this.f_super[15]) == 3) {
         Float var29 = (Float)((Float)this.f_super[6]) * ((Source576a)((Source576a)this.f_super[0])).m_while(1.25F, 1.75F);
         this.f_super[6] = var29;
         Float var30 = (Float)((Float)this.f_super[4]) * ((Source576a)((Source576a)this.f_super[0])).m_while(0.58F, 0.82F);
         this.f_super[4] = var30;
      } else if ((Integer)((Integer)this.f_super[15]) == 4) {
         Float var31 = (Float)((Float)this.f_super[7]) * ((Source576a)((Source576a)this.f_super[0])).m_while(1.35F, 1.9F);
         this.f_super[7] = var31;
      }
   }

   public Source7075 m_super(
      cg var1, cg var2, float var3, float var4, float var5, boolean var6, boolean var7, boolean var8, boolean var9, float var10, float var11
   ) {
      float var12 = Source576f.m_super(var1.m_protected(), var2.m_protected());
      float var13 = var2.m_super() - var1.m_super();
      float var14 = Math.abs(var12);
      int var15 = var12 > 0.0F ? 1 : (var12 < 0.0F ? -1 : 0);
      int var16 = ((Integer)this.f_super[11]) != 0 && var15 != 0 && var15 != ((Integer)this.f_super[11]) ? 1 : 0;
      int var17 = !var6 || !(var14 > 54.0F - var4 * 16.0F) && (var16 == 0 || !(var14 > 22.0F)) && (!(Math.abs(var5) > 18.0F) || !(var14 > 18.0F)) ? 0 : 1;
      if (var17 == 0 && (Integer)((Integer)this.f_super[12]) <= 0) {
         if (var15 != 0) {
            Integer var37 = var15;
            this.f_super[11] = var37;
         }

         this.m_super(0.0F, 0.0F);
         return Source7075.m_super(var2, var10, var11);
      } else {
         if (var17 != 0) {
            if ((Integer)((Integer)this.f_super[12]) <= 0) {
               this.m_super(var4, var6, var7, var8, var9, var14, Math.abs(var13));
            } else {
               Integer var38 = Math.max((Integer)((Integer)this.f_super[12]), ((Source576a)((Source576a)this.f_super[0])).m_super(2, !var9 && !var8 ? 5 : 4));
               this.f_super[12] = var38;
            }
         } else {
            Integer var39 = (Integer)((Integer)this.f_super[12]) - 1;
            this.f_super[12] = var39;
         }

         float var18 = OOCJ.m_super(0.48F + var4 * 0.34F + (var9 ? 0.12F : 0.0F) + (var8 ? 0.1F : 0.0F), 0.0F, 1.0F);
         float var19 = this.m_transient();
         float var20 = this.m_super(var19);
         float var21 = (Float)((Float)this.f_super[3]) + var20 * ((Source576a)((Source576a)this.f_super[0])).m_while(-0.08F, 0.16F);
         float var22 = (Float)((Float)this.f_super[4]) - var20 * ((Source576a)((Source576a)this.f_super[0])).m_while(0.03F, 0.14F);
         if (var7) {
            var21 *= ((Source576a)((Source576a)this.f_super[0])).m_super(0.62F, 0.84F);
            var22 *= ((Source576a)((Source576a)this.f_super[0])).m_super(0.55F, 0.78F);
         }

         float var23 = (float)Math.sin((var19 * 2.35F + (Float)((Float)this.f_super[10])) * Math.PI);
         float var24 = (float)Math.sin((var19 * 4.7F + (Float)((Float)this.f_super[10]) * 0.41F) * Math.PI);
         float var25 = (Float)((Float)this.f_super[9]) * var3 * (Float)((Float)this.f_super[5]) * (0.55F + var18 * 0.45F) * var20;
         float var26 = var12 * var21 + var25 + var23 * var3 * (Float)((Float)this.f_super[7]) + var24 * var3 * ((Source576a)((Source576a)this.f_super[0])).m_while(-0.8F, 0.8F);
         float var27 = -var3 * (Float)((Float)this.f_super[6]) * (0.35F + var20) * (var13 > 0.0F ? 1.0F : 0.42F);
         float var28 = var13 * var22 + var27 + var23 * var3 * (Float)((Float)this.f_super[8]);
         if ((Boolean)((Boolean)this.f_super[16])) {
            float var29 = Math.max(var3 * ((Source576a)((Source576a)this.f_super[0])).m_super(26.0F, 48.0F), var14 * ((Source576a)((Source576a)this.f_super[0])).m_super(0.54F, 0.92F));
            float var30 = Math.max(
               var3 * ((Source576a)((Source576a)this.f_super[0])).m_super(10.0F, 22.0F), Math.abs(var13) * ((Source576a)((Source576a)this.f_super[0])).m_super(0.46F, 0.82F)
            );
            if ((Integer)((Integer)this.f_super[15]) == 2 || (Integer)((Integer)this.f_super[15]) == 4) {
               var29 *= ((Source576a)((Source576a)this.f_super[0])).m_while(1.18F, 1.65F);
            }

            var26 = (Float)((Float)this.f_super[1]) + OOCJ.m_super(var26 - (Float)((Float)this.f_super[1]), -var29, var29);
            var28 = (Float)((Float)this.f_super[2]) + OOCJ.m_super(var28 - (Float)((Float)this.f_super[2]), -var30, var30);
         }

         float var44 = Math.min(var14, Math.max(var3 * 7.0F, var14 * (!var8 && !var9 ? 0.34F : 0.42F)));
         if (var14 > var3 && Math.abs(var26) < var44) {
            var26 = Math.signum(var12) * var44;
         }

         var26 = OOCJ.m_super(var26, -Math.max(var3 * 12.0F, var14 * 0.94F), Math.max(var3 * 12.0F, var14 * 0.94F));
         var28 = OOCJ.m_super(var28, -Math.max(var3 * 3.5F, Math.abs(var13) * 0.86F + var3), Math.max(var3 * 3.5F, Math.abs(var13) * 0.86F + var3));
         cg var45 = new cg(var1.m_protected() + var26, OOCJ.m_super(var1.m_super() + var28, -90.0F, 90.0F));
         float var31 = ((Source576a)((Source576a)this.f_super[0])).m_super(1.6232324F, 1.9373773F);
         float var32 = ((Source576a)((Source576a)this.f_super[0])).m_super(1.1736283F, 1.6737733F);
         Integer var40 = var15 != 0 ? var15 : (Integer)((Integer)this.f_super[11]);
         this.f_super[11] = var40;
         this.m_super(var26, var28);
         Integer var41 = (Integer)((Integer)this.f_super[13]) + 1;
         this.f_super[13] = var41;
         return new Source7075(var45, Math.max(var10, Math.abs(var26) * var31), Math.max(var11, Math.abs(var28) * var32), true);
      }
   }

   private float m_super(float var1) {
      float var2 = OOCJ.m_super(var1, 0.0F, 1.0F);

      return switch (((Integer)this.f_super[15])) {
         case 0 -> (float)Math.sin(var2 * Math.PI);
         case 1 -> (float)Math.pow(1.0F - var2, 0.58);
         case 2 -> (float)Math.pow(var2, 0.72);
         case 3 -> var2 < 0.42F ? 1.0F - var2 * 0.45F : (float)Math.sin(var2 * Math.PI) * 0.72F;
         default -> 0.45F + (float)Math.sin((var2 * 1.7F + (Float)((Float)this.f_super[10])) * Math.PI) * 0.55F;
      };
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ 1053181858;
   }

   public void m_super() {
      Float var5 = 0.0F;
      this.f_super[1] = var5;
      Float var6 = 0.0F;
      this.f_super[2] = var6;
      Float var7 = 0.0F;
      this.f_super[3] = var7;
      Float var8 = 0.0F;
      this.f_super[4] = var8;
      Float var9 = 0.0F;
      this.f_super[5] = var9;
      Float var10 = 0.0F;
      this.f_super[6] = var10;
      Float var11 = 0.0F;
      this.f_super[7] = var11;
      Float var12 = 0.0F;
      this.f_super[8] = var12;
      Float var13 = 1.0F;
      this.f_super[9] = var13;
      Float var14 = 0.0F;
      this.f_super[10] = var14;
      Integer var15 = 0;
      this.f_super[11] = var15;
      Integer var16 = 0;
      this.f_super[12] = var16;
      Integer var17 = 0;
      this.f_super[13] = var17;
      Integer var18 = 0;
      this.f_super[14] = var18;
      Integer var19 = 0;
      this.f_super[15] = var19;
      Boolean var20 = false;
      this.f_super[16] = var20;
      ((Source576a)((Source576a)this.f_super[0])).m_super();
   }

   private void m_super(float var1, float var2) {
      Float var7 = var1;
      this.f_super[1] = var7;
      Float var8 = var2;
      this.f_super[2] = var8;
      Boolean var9 = true;
      this.f_super[16] = var9;
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ 8285350859075660088L;
   }

   private float m_while(float var1) {
      if ((Integer)((Integer)this.f_super[11]) != 0 && var1 > 18.0F && ((Source576a)((Source576a)this.f_super[0])).m_super(0.58F)) {
         return -(Integer)((Integer)this.f_super[11]);
      } else {
         return ((Boolean)this.f_super[16]) && Math.abs((Float)((Float)this.f_super[1])) > 1.0E-4F && ((Source576a)((Source576a)this.f_super[0])).m_super(0.52F)
            ? -Math.signum((Float)((Float)this.f_super[1]))
            : ((Source576a)((Source576a)this.f_super[0])).m_while();
      }
   }

   public Source7044() {
      this.m_static();
      Source576a var5 = new Source576a();
      this.f_super[0] = var5;
   }

   static {
      ntfClinit();
   }

   private void m_static() {
      Object[] var1 = this.f_super;
      if (var1 == null) {
         byte[] var2 = f_try;
         Object[] var3 = new Object[17];
         this.f_super = var3;
         Object[] var4 = this.f_super;
         boolean[] var5 = f_static;
         float[] var6 = f_long;
         Float var7 = 0.0F;
         var4[1] = var7;
         byte[] var8 = f_try;
         float[] var9 = f_long;
         Float var10 = 0.0F;
         var4[2] = var10;
         byte[] var11 = f_try;
         float[] var12 = f_long;
         Float var13 = 0.0F;
         var4[3] = var13;
         byte[] var14 = f_try;
         float[] var15 = f_long;
         Float var16 = 0.0F;
         var4[4] = var16;
         byte[] var17 = f_try;
         float[] var18 = f_long;
         Float var19 = 0.0F;
         var4[5] = var19;
         byte[] var20 = f_try;
         float[] var21 = f_long;
         Float var22 = 0.0F;
         var4[6] = var22;
         byte[] var23 = f_try;
         float[] var24 = f_long;
         Float var25 = 0.0F;
         var4[7] = var25;
         byte[] var26 = f_try;
         float[] var27 = f_long;
         Float var28 = 0.0F;
         var4[8] = var28;
         byte[] var29 = f_try;
         float[] var30 = f_long;
         Float var31 = 0.0F;
         var4[9] = var31;
         byte[] var32 = f_try;
         float[] var33 = f_long;
         Float var34 = 0.0F;
         var4[10] = var34;
         byte[] var35 = f_try;
         boolean[] var36 = f_static;
         Integer var37 = 0;
         var4[11] = var37;
         byte[] var38 = f_try;
         boolean[] var39 = f_static;
         Integer var40 = 0;
         var4[12] = var40;
         byte[] var41 = f_try;
         boolean[] var42 = f_static;
         Integer var43 = 0;
         var4[13] = var43;
         byte[] var44 = f_try;
         boolean[] var45 = f_static;
         Integer var46 = 0;
         var4[14] = var46;
         byte[] var47 = f_try;
         boolean[] var48 = f_static;
         Integer var49 = 0;
         var4[15] = var49;
         byte[] var50 = f_try;
         boolean[] var51 = f_static;
         Boolean var52 = false;
         var4[16] = var52;
      }
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[125];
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
        sArray2[17] = 0;
        sArray2[18] = 11;
        sArray2[19] = 11;
        sArray2[20] = 12;
        sArray2[21] = 11;
        sArray2[22] = 12;
        sArray2[23] = 12;
        sArray2[24] = 0;
        sArray2[25] = 12;
        sArray2[26] = 12;
        sArray2[27] = 12;
        sArray2[28] = 3;
        sArray2[29] = 0;
        sArray2[30] = 4;
        sArray2[31] = 0;
        sArray2[32] = 0;
        sArray2[33] = 0;
        sArray2[34] = 10;
        sArray2[35] = 10;
        sArray2[36] = 9;
        sArray2[37] = 5;
        sArray2[38] = 7;
        sArray2[39] = 0;
        sArray2[40] = 6;
        sArray2[41] = 8;
        sArray2[42] = 16;
        sArray2[43] = 0;
        sArray2[44] = 0;
        sArray2[45] = 0;
        sArray2[46] = 0;
        sArray2[47] = 15;
        sArray2[48] = 15;
        sArray2[49] = 0;
        sArray2[50] = 1;
        sArray2[51] = 1;
        sArray2[52] = 2;
        sArray2[53] = 2;
        sArray2[54] = 0;
        sArray2[55] = 0;
        sArray2[56] = 11;
        sArray2[57] = 11;
        sArray2[58] = 13;
        sArray2[59] = 13;
        sArray2[60] = 0;
        sArray2[61] = 15;
        sArray2[62] = 0;
        sArray2[63] = 14;
        sArray2[64] = 14;
        sArray2[65] = 12;
        sArray2[66] = 13;
        sArray2[67] = 0;
        sArray2[68] = 0;
        sArray2[69] = 3;
        sArray2[70] = 0;
        sArray2[71] = 0;
        sArray2[72] = 4;
        sArray2[73] = 0;
        sArray2[74] = 5;
        sArray2[75] = 0;
        sArray2[76] = 6;
        sArray2[77] = 0;
        sArray2[78] = 7;
        sArray2[79] = 0;
        sArray2[80] = 8;
        sArray2[81] = 9;
        sArray2[82] = 0;
        sArray2[83] = 10;
        sArray2[84] = 15;
        sArray2[85] = 3;
        sArray2[86] = 0;
        sArray2[87] = 3;
        sArray2[88] = 5;
        sArray2[89] = 0;
        sArray2[90] = 5;
        sArray2[91] = 15;
        sArray2[92] = 3;
        sArray2[93] = 0;
        sArray2[94] = 3;
        sArray2[95] = 4;
        sArray2[96] = 0;
        sArray2[97] = 4;
        sArray2[98] = 15;
        sArray2[99] = 6;
        sArray2[100] = 0;
        sArray2[101] = 6;
        sArray2[102] = 4;
        sArray2[103] = 0;
        sArray2[104] = 4;
        sArray2[105] = 15;
        sArray2[106] = 7;
        sArray2[107] = 0;
        sArray2[108] = 7;
        sArray2[109] = 11;
        sArray2[110] = 0;
        sArray2[111] = 11;
        sArray2[112] = 16;
        sArray2[113] = 1;
        sArray2[114] = 0;
        sArray2[115] = 1;
        sArray2[116] = 0;
        sArray2[117] = 14;
        sArray2[118] = 13;
        sArray2[119] = 14;
        sArray2[120] = 15;
        sArray2[121] = 10;
        sArray2[122] = 1;
        sArray2[123] = 2;
        sArray2[124] = 16;
        byte[] byArray = new byte[29];
        byte[] byArray2 = f_try = byArray;
        byArray2[0] = -1;
        byArray2[1] = 2;
        byArray2[2] = 4;
        byArray2[3] = 5;
        byArray2[4] = 2;
        byArray2[5] = 4;
        byArray2[6] = 4;
        byArray2[7] = 3;
        byArray2[8] = 5;
        byArray2[9] = 7;
        byArray2[10] = 2;
        byArray2[11] = 3;
        byArray2[12] = 4;
        byArray2[13] = 17;
        byArray2[14] = 2;
        byArray2[15] = 3;
        byArray2[16] = 4;
        byArray2[17] = 5;
        byArray2[18] = 6;
        byArray2[19] = 7;
        byArray2[20] = 8;
        byArray2[21] = 9;
        byArray2[22] = 10;
        byArray2[23] = 11;
        byArray2[24] = 12;
        byArray2[25] = 13;
        byArray2[26] = 14;
        byArray2[27] = 15;
        byArray2[28] = 16;
        double[] dArray = new double[7];
        double[] dArray2 = f_while = dArray;
        dArray2[0] = Math.PI;
        dArray2[1] = Math.PI;
        dArray2[2] = Math.PI;
        dArray2[3] = 0.58;
        dArray2[4] = 0.72;
        dArray2[5] = Math.PI;
        dArray2[6] = Math.PI;
        float[] fArray = new float[147];
        float[] fArray2 = f_long = fArray;
        fArray2[0] = 0.0f;
        fArray2[1] = 0.0f;
        fArray2[2] = 0.0f;
        fArray2[3] = 0.0f;
        fArray2[4] = 0.0f;
        fArray2[5] = 0.0f;
        fArray2[6] = 0.0f;
        fArray2[7] = 0.0f;
        fArray2[8] = 1.0f;
        fArray2[9] = 0.0f;
        fArray2[10] = 0.0f;
        fArray2[11] = 0.0f;
        fArray2[12] = 54.0f;
        fArray2[13] = 16.0f;
        fArray2[14] = 22.0f;
        fArray2[15] = 18.0f;
        fArray2[16] = 18.0f;
        fArray2[17] = 0.0f;
        fArray2[18] = 0.0f;
        fArray2[19] = 0.48f;
        fArray2[20] = 0.34f;
        fArray2[21] = 0.12f;
        fArray2[22] = 0.0f;
        fArray2[23] = 0.1f;
        fArray2[24] = 0.0f;
        fArray2[25] = 0.0f;
        fArray2[26] = 1.0f;
        fArray2[27] = -0.08f;
        fArray2[28] = 0.16f;
        fArray2[29] = 0.03f;
        fArray2[30] = 0.14f;
        fArray2[31] = 0.62f;
        fArray2[32] = 0.84f;
        fArray2[33] = 0.55f;
        fArray2[34] = 0.78f;
        fArray2[35] = 2.35f;
        fArray2[36] = 4.7f;
        fArray2[37] = 0.41f;
        fArray2[38] = 0.55f;
        fArray2[39] = 0.45f;
        fArray2[40] = -0.8f;
        fArray2[41] = 0.8f;
        fArray2[42] = 0.35f;
        fArray2[43] = 0.0f;
        fArray2[44] = 1.0f;
        fArray2[45] = 0.42f;
        fArray2[46] = 26.0f;
        fArray2[47] = 48.0f;
        fArray2[48] = 0.54f;
        fArray2[49] = 0.92f;
        fArray2[50] = 10.0f;
        fArray2[51] = 22.0f;
        fArray2[52] = 0.46f;
        fArray2[53] = 0.82f;
        fArray2[54] = 1.18f;
        fArray2[55] = 1.65f;
        fArray2[56] = 7.0f;
        fArray2[57] = 0.42f;
        fArray2[58] = 0.34f;
        fArray2[59] = 12.0f;
        fArray2[60] = 0.94f;
        fArray2[61] = 12.0f;
        fArray2[62] = 0.94f;
        fArray2[63] = 3.5f;
        fArray2[64] = 0.86f;
        fArray2[65] = 3.5f;
        fArray2[66] = 0.86f;
        fArray2[67] = -90.0f;
        fArray2[68] = 90.0f;
        fArray2[69] = 1.6232324f;
        fArray2[70] = 1.9373773f;
        fArray2[71] = 1.1736283f;
        fArray2[72] = 1.6737733f;
        fArray2[73] = 0.32f;
        fArray2[74] = 0.0f;
        fArray2[75] = 0.18f;
        fArray2[76] = 0.0f;
        fArray2[77] = 0.16f;
        fArray2[78] = 0.0f;
        fArray2[79] = 0.0f;
        fArray2[80] = 1.35f;
        fArray2[81] = 0.42f;
        fArray2[82] = 0.56f;
        fArray2[83] = 0.76f;
        fArray2[84] = 0.92f;
        fArray2[85] = 0.04f;
        fArray2[86] = 0.16f;
        fArray2[87] = 0.26f;
        fArray2[88] = 0.58f;
        fArray2[89] = 0.02f;
        fArray2[90] = 0.1f;
        fArray2[91] = 1.4f;
        fArray2[92] = 6.8f;
        fArray2[93] = 2.2f;
        fArray2[94] = 0.85f;
        fArray2[95] = 4.1f;
        fArray2[96] = 2.6f;
        fArray2[97] = 8.0f;
        fArray2[98] = 0.0f;
        fArray2[99] = 1.4f;
        fArray2[100] = 0.8f;
        fArray2[101] = 3.4f;
        fArray2[102] = 0.22f;
        fArray2[103] = 1.25f;
        fArray2[104] = 0.0f;
        fArray2[105] = 2.0f;
        fArray2[106] = 0.82f;
        fArray2[107] = 0.96f;
        fArray2[108] = 1.25f;
        fArray2[109] = 1.7f;
        fArray2[110] = 1.04f;
        fArray2[111] = 1.18f;
        fArray2[112] = 0.72f;
        fArray2[113] = 0.9f;
        fArray2[114] = 1.25f;
        fArray2[115] = 1.75f;
        fArray2[116] = 0.58f;
        fArray2[117] = 0.82f;
        fArray2[118] = 1.35f;
        fArray2[119] = 1.9f;
        fArray2[120] = 18.0f;
        fArray2[121] = 0.58f;
        fArray2[122] = 1.0E-4f;
        fArray2[123] = 0.52f;
        fArray2[124] = 1.0f;
        fArray2[125] = 0.0f;
        fArray2[126] = 1.0f;
        fArray2[127] = 0.0f;
        fArray2[128] = 1.0f;
        fArray2[129] = 1.0f;
        fArray2[130] = 0.42f;
        fArray2[131] = 1.0f;
        fArray2[132] = 0.45f;
        fArray2[133] = 0.72f;
        fArray2[134] = 0.45f;
        fArray2[135] = 1.7f;
        fArray2[136] = 0.55f;
        fArray2[137] = 0.0f;
        fArray2[138] = 0.0f;
        fArray2[139] = 0.0f;
        fArray2[140] = 0.0f;
        fArray2[141] = 0.0f;
        fArray2[142] = 0.0f;
        fArray2[143] = 0.0f;
        fArray2[144] = 0.0f;
        fArray2[145] = 0.0f;
        fArray2[146] = 0.0f;
        boolean[] blArray = new boolean[28];
        boolean[] blArray2 = f_static = blArray;
        blArray2[0] = false;
        blArray2[1] = false;
        blArray2[2] = false;
        blArray2[3] = false;
        blArray2[4] = false;
        blArray2[5] = false;
        blArray2[6] = true;
        blArray2[7] = false;
        blArray2[8] = true;
        blArray2[9] = false;
        blArray2[10] = true;
        blArray2[11] = false;
        blArray2[12] = true;
        blArray2[13] = true;
        blArray2[14] = true;
        blArray2[15] = false;
        blArray2[16] = false;
        blArray2[17] = true;
        blArray2[18] = true;
        blArray2[19] = true;
        blArray2[20] = true;
        blArray2[21] = true;
        blArray2[22] = false;
        blArray2[23] = false;
        blArray2[24] = false;
        blArray2[25] = false;
        blArray2[26] = false;
        blArray2[27] = false;
    }
}
