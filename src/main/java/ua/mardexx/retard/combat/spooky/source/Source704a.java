package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source704a {
   private static boolean[] f_static;
   public Object[] f_super;
   public static Object[] f_while;
   private static double[] f_try;
   private static byte[] f_long;
   private static float[] f_transient;
   private static short[] f_double;
   private static long[] f_protected;

   private static long m_try(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ 2417013721929858652L;
   }

   private float m_super(long var1, boolean var3) {
      float var4 = var3 ? 0.067F : 0.052F;
      float var5 = (float)Math.sin((float)var1 * var4 + (Float)((Float)this.f_super[26]));
      float var6 = (float)Math.sin((float)var1 * (var4 * 1.91F) + (Float)((Float)this.f_super[26]) * (var3 ? 1.43F : 0.81F));
      float var7 = var6 > 0.0F ? 0.32F : -0.32F;
      return OOCJ.m_super(var5 * 0.58F + var6 * 0.28F + var7, -1.0F, 1.0F);
   }

   private float m_super(float var1, float var2, float var3, float var4) {
      float var5 = ((Source576a)((Source576a)this.f_super[0])).m_while(var2, var3);
      if (Math.abs(var5 - var1) < var4) {
         var5 += ((Source576a)((Source576a)this.f_super[0])).m_while() * ((Source576a)((Source576a)this.f_super[0])).m_while(var4, var4 * 3.4F);
      }

      return OOCJ.m_super(var5, var2, var3);
   }

   private Source7079 m_super(float var1, float var2, float var3, float var4, float var5, float var6, boolean var7) {
      float var8 = var1;
      float var9 = var2;

      for (int var10 = 0; var10 < 7 && this.m_super(var8, var9, var5); var10++) {
         float var11 = this.m_while(var8, var3);
         float var12 = this.m_while(var9, var4);
         float var13 = 0.75F + var10 * 0.34F + var6 * 0.75F;
         float var14 = var7 ? 0.66F : 1.0F;
         float var15 = var11 * var5 * ((Source576a)((Source576a)this.f_super[0])).m_while(0.65F, 2.15F + var13) * var14;
         float var16 = var12 * var5 * ((Source576a)((Source576a)this.f_super[0])).m_while(0.28F, 1.32F + var13 * 0.44F) * (var7 ? 0.58F : 1.0F);
         if ((var10 & 1) == 1) {
            var16 = -var16 * ((Source576a)((Source576a)this.f_super[0])).m_while(0.55F, 1.18F);
         }

         var8 = this.m_super(var8 + var15, var3, var5, true, var7);
         var9 = this.m_super(var9 + var16, var4, var5, false, var7);
      }

      return new Source7079(var8, var9);
   }

   public void m_super() {
      Long var6 = 0L;
      this.f_super[5] = var6;
      Long var7 = 0L;
      this.f_super[6] = var7;
      Long var8 = 0L;
      this.f_super[7] = var8;
      Long var9 = 0L;
      this.f_super[8] = var9;
      Long var10 = 0L;
      this.f_super[9] = var10;
      Float var11 = 1.0F;
      this.f_super[10] = var11;
      Float var12 = 1.0F;
      this.f_super[11] = var12;
      Float var13 = 0.0F;
      this.f_super[12] = var13;
      Float var14 = 0.0F;
      this.f_super[13] = var14;
      Float var15 = 0.0F;
      this.f_super[14] = var15;
      Float var16 = 0.0F;
      this.f_super[15] = var16;
      Float var17 = 0.0F;
      this.f_super[16] = var17;
      Float var18 = 0.0F;
      this.f_super[17] = var18;
      Float var19 = 0.0F;
      this.f_super[18] = var19;
      Float var20 = 0.0F;
      this.f_super[19] = var20;
      Float var21 = 0.0F;
      this.f_super[20] = var21;
      Float var22 = 0.0F;
      this.f_super[21] = var22;
      Float var23 = 0.0F;
      this.f_super[22] = var23;
      Float var24 = 1.0F;
      this.f_super[23] = var24;
      Float var25 = 1.0F;
      this.f_super[24] = var25;
      Float var26 = 1.0F;
      this.f_super[25] = var26;
      Float var27 = 0.0F;
      this.f_super[26] = var27;
      Integer var28 = 0;
      this.f_super[27] = var28;
      Integer var29 = -1;
      this.f_super[28] = var29;
      Integer var30 = 0;
      this.f_super[29] = var30;
      Integer var31 = 0;
      this.f_super[30] = var31;
      Integer var32 = 0;
      this.f_super[31] = var32;
      Integer var33 = 0;
      this.f_super[32] = var33;
      Integer var34 = 0;
      this.f_super[33] = var34;
      Integer var35 = 0;
      this.f_super[34] = var35;
      Boolean var36 = false;
      this.f_super[35] = var36;
      Boolean var37 = false;
      this.f_super[36] = var37;
      Boolean var38 = false;
      this.f_super[37] = var38;

      for (int var1 = 0; var1 < 12; var1++) {
         ((int[])((int[])this.f_super[1]))[var1] = 0;
         ((int[])((int[])this.f_super[2]))[var1] = 0;
         ((int[])((int[])this.f_super[3]))[var1] = 0;
         ((int[])((int[])this.f_super[4]))[var1] = 0;
      }

      ((Source576a)((Source576a)this.f_super[0])).m_super();
   }

   private void m_super(long var1, float var3, float var4, float var5, boolean var6, boolean var7, boolean var8, boolean var9, boolean var10) {
      int var11 = !var9 && !var10 ? 0 : 1;
      if (var1 >= (Long)((Long)this.f_super[5])) {
         Integer var20 = (Integer)((Integer)this.f_super[27]);
         this.f_super[28] = var20;
         Integer var21 = this.m_while();
         this.f_super[27] = var21;
         float var13 = Math.abs(var5) > 0.45F ? Math.signum(var5) : 0.0F;
         Float var22 = var13 != 0.0F && ((Source576a)((Source576a)this.f_super[0])).m_super(0.58F + var4 * 0.16F)
            ? -var13
            : (((Source576a)((Source576a)this.f_super[0])).m_super(0.62F + var4 * 0.12F) ? -(Float)((Float)this.f_super[25]) : ((Source576a)((Source576a)this.f_super[0])).m_while());
         this.f_super[25] = var22;
         float var15 = var3 * 0.62F + var4 * 0.92F + (var7 ? 0.42F : 0.0F) + (var8 ? 0.26F : 0.0F);
         Float var23 = this.m_super((Float)((Float)this.f_super[10]), var11 != 0 ? 0.96F : (var6 ? 0.82F : 0.88F), var11 != 0 ? 1.08F : 1.1F, 0.045F);
         this.f_super[10] = var23;
         Float var24 = this.m_super((Float)((Float)this.f_super[11]), var11 != 0 ? 0.9F : (var6 ? 0.74F : 0.82F), var11 != 0 ? 1.03F : 1.03F, 0.04F);
         this.f_super[11] = var24;
         Float var25 = ((Source576a)((Source576a)this.f_super[0])).m_while(0.08F, 0.25F + var15 * 0.09F);
         this.f_super[12] = var25;
         Float var26 = ((Source576a)((Source576a)this.f_super[0])).m_while(0.04F, 0.18F + var15 * 0.06F);
         this.f_super[13] = var26;
         Float var27 = ((Source576a)((Source576a)this.f_super[0])).m_while(0.06F, var11 != 0 ? 0.13F : 0.22F);
         this.f_super[14] = var27;
         Float var28 = ((Source576a)((Source576a)this.f_super[0])).m_while(0.04F, var11 != 0 ? 0.1F : 0.18F);
         this.f_super[15] = var28;
         Float var29 = ((Source576a)((Source576a)this.f_super[0])).m_while(0.7F, 3.6F + var15 * 1.55F);
         this.f_super[18] = var29;
         Float var30 = ((Source576a)((Source576a)this.f_super[0])).m_while(0.26F, 1.65F + var15 * 0.84F);
         this.f_super[19] = var30;
         Float var31 = ((Source576a)((Source576a)this.f_super[0])).m_while(0.42F, 1.55F + var15 * 0.58F);
         this.f_super[20] = var31;
         Float var32 = ((Source576a)((Source576a)this.f_super[0])).m_while(0.14F, 0.82F + var15 * 0.28F);
         this.f_super[21] = var32;
         Float var33 = ((Source576a)((Source576a)this.f_super[0])).m_while(1.15F, 4.7F + var15 * 2.3F);
         this.f_super[22] = var33;
         Float var34 = ((Source576a)((Source576a)this.f_super[0])).m_while(0.35F, 1.18F);
         this.f_super[23] = var34;
         Float var35 = ((Source576a)((Source576a)this.f_super[0])).m_while(!var8 && var11 == 0 ? 0.82F : 1.08F, !var8 && var11 == 0 ? 1.36F : 1.72F);
         this.f_super[24] = var35;
         Float var36 = ((Source576a)((Source576a)this.f_super[0])).m_super(0.0F, (float) (Math.PI * 2));
         this.f_super[26] = var36;
         Boolean var37 = ((Source576a)((Source576a)this.f_super[0])).m_super(!var8 && var11 == 0 ? 0.3F : 0.46F);
         this.f_super[37] = var37;
         Long var38 = var1;
         this.f_super[6] = var38;
         Long var39 = var1 + (long)((Source576a)((Source576a)this.f_super[0])).m_while(var8 ? 62.0F : 84.0F, var11 != 0 ? 145.0F : 230.0F);
         this.f_super[7] = var39;
         Long var40 = var1 + (long)((Source576a)((Source576a)this.f_super[0])).m_while(var8 ? 54.0F : 78.0F, var11 != 0 ? 155.0F : 250.0F);
         this.f_super[5] = var40;
      }

      if (var1 >= (Long)((Long)this.f_super[9]) && ((Source576a)((Source576a)this.f_super[0])).m_super(!var8 && !var9 ? 0.26F : 0.44F)) {
         boolean var46 = ((Source576a)((Source576a)this.f_super[0])).m_super(!var9 && !var10 ? 0.54F : 0.76F);
         Float var41 = var46 ? ((Source576a)((Source576a)this.f_super[0])).m_while(0.1F, 0.28F) : -((Source576a)((Source576a)this.f_super[0])).m_while(0.07F, 0.18F);
         this.f_super[16] = var41;
         Float var42 = var46 ? ((Source576a)((Source576a)this.f_super[0])).m_while(0.05F, 0.16F) : -((Source576a)((Source576a)this.f_super[0])).m_while(0.04F, 0.13F);
         this.f_super[17] = var42;
         Boolean var43 = var46 && ((Source576a)((Source576a)this.f_super[0])).m_super(0.62F);
         this.f_super[36] = var43;
         Long var44 = var1;
         this.f_super[8] = var44;
         Long var45 = var1 + (long)((Source576a)((Source576a)this.f_super[0])).m_while(28.0F, var9 ? 86.0F : 118.0F);
         this.f_super[9] = var45;
      }
   }

   public Source7058 m_super(
      float var1, float var2, float var3, float var4, float var5, float var6, boolean var7, boolean var8, boolean var9, boolean var10, boolean var11
   ) {
      long var17 = System.currentTimeMillis();
      this.m_super(var17, var4, var5, var6, var7, var8, var9, var10, var11);
      float var19 = Math.abs(var1);
      float var20 = Math.abs(var2);
      int var21 = !var10 && !var11 ? 0 : 1;
      float var22 = OOCJ.m_super((var19 + var20 * 1.45F) / 34.0F, 0.0F, 1.0F);
      float var23 = OOCJ.m_super(var4 * 0.72F + var5 * 0.82F + (var8 ? 0.35F : 0.0F), 0.0F, 1.65F);
      float var24 = this.m_static(var17);
      float var25 = this.m_static(var24);
      float var26 = this.m_while(var24);
      float var27 = this.m_super(var24);
      float var28 = this.m_while(var17);
      float var29 = this.m_super(var17);
      float var30 = var21 != 0 ? 0.64F : 1.0F;
      float var31 = (Float)((Float)this.f_super[10]) + (Float)((Float)this.f_super[12]) * var25 * var30 + (Float)((Float)this.f_super[16]) * var28 - (Float)((Float)this.f_super[14]) * var26;
      float var32 = (Float)((Float)this.f_super[11])
         - (Float)((Float)this.f_super[13]) * var25 * 0.72F
         + var29 * (Float)((Float)this.f_super[13]) * 0.34F
         + (Float)((Float)this.f_super[17]) * var28
         - (Float)((Float)this.f_super[15]) * var26;
      float var33 = (Float)((Float)this.f_super[25]) * var3 * (Float)((Float)this.f_super[18]) * var23 * var22 * var30;
      float var34 = -(Float)((Float)this.f_super[25]) * var3 * (Float)((Float)this.f_super[19]) * var23 * var22 * (var21 != 0 ? 0.58F : 1.0F);
      float var35 = this.m_super(var17, true) * var3 * (Float)((Float)this.f_super[20]) * var22 * var30;
      float var36 = this.m_super(var17, false) * var3 * (Float)((Float)this.f_super[21]) * var22;
      float var37 = var3 * (Float)((Float)this.f_super[22]) * var23 * OOCJ.m_super(0.35F + var22, 0.0F, 1.25F) * var27 * var30;
      float var38 = (float)Math.sqrt(var1 * var1 + var2 * var2);
      float var15;
      float var16;
      if (var38 > 1.0E-4F) {
         var16 = -var2 / var38 * (Float)((Float)this.f_super[25]);
         var15 = var1 / var38 * (Float)((Float)this.f_super[25]) * (Float)((Float)this.f_super[23]);
      } else {
         var16 = (Float)((Float)this.f_super[25]);
         var15 = -(Float)((Float)this.f_super[25]) * (Float)((Float)this.f_super[23]);
      }

      if (var19 > 54.0F) {
         var33 *= 0.42F;
         var35 *= 0.55F;
         var37 *= 0.62F;
      }

      float var39 = var1 * var31 + var33 + var35 + var16 * var37;
      float var40 = var2 * var32 + var34 + var36 + var15 * var37;
      Source7079 var41 = this.m_super(var39, var40, var1, var2, var3, var22, (var21 != 0));
      var39 = var41.m_while();
      var40 = var41.m_super();
      this.m_while(var39, var40, var3);
      float var14 = var21 != 0 ? 0.94F : (var7 ? 0.8F : 0.86F);
      float var13 = var21 != 0 ? 0.88F : (var7 ? 0.7F : 0.78F);
      float var12 = var21 != 0 ? 1.14F : (var7 ? 1.18F : 1.24F);
      float var42 = var21 != 0 ? 1.1F : (var7 ? 1.14F : 1.18F);
      int var43 = (!(var28 > 0.36F) || !((Boolean)this.f_super[36])) && (!(var27 > 0.55F) || !((Boolean)this.f_super[37])) ? 0 : 1;
      int var44 = var43 == 0 || var21 == 0 && !var9 && !(var22 > 0.34F) ? 0 : 1;
      return new Source7058(
         var39,
         var40,
         var14,
         var13,
         var12,
         var42,
         OOCJ.m_super((Float)((Float)this.f_super[24]) + var28 * 0.72F + Math.max(var25, 0.0F) * 0.44F, 0.76F, 2.15F),
         OOCJ.m_super((Float)((Float)this.f_super[24]) * 0.88F + var28 * 0.44F + Math.abs(var29) * 0.28F, 0.66F, 1.75F),
         (var43 != 0),
         (var44 != 0)
      );
   }

   private boolean m_super(float var1, float var2, float var3) {
      int var5 = this.m_super(var1, var3);
      int var6 = this.m_super(var2, var3);
      if (var5 == 0 && var6 == 0) {
         return false;
      }

      int var7 = ((Boolean)this.f_super[35]) ? var5 - (Integer)((Integer)this.f_super[31]) : 0;
      int var4 = ((Boolean)this.f_super[35]) ? var6 - (Integer)((Integer)this.f_super[32]) : 0;
      if ((Boolean)((Boolean)this.f_super[35]) && var5 == (Integer)((Integer)this.f_super[31]) && var6 == (Integer)((Integer)this.f_super[32])) {
         return true;
      }

      if ((Boolean)((Boolean)this.f_super[35])
         && (var7 != 0 || var4 != 0)
         && var7 == (Integer)((Integer)this.f_super[33])
         && var4 == (Integer)((Integer)this.f_super[34])
         && Math.abs(var5) + Math.abs(var6) > 3) {
         return true;
      }

      for (int var9 = 0; var9 < ((Integer)this.f_super[30]); var9++) {
         if (((int[])((int[])this.f_super[1]))[var9] == var5 && ((int[])((int[])this.f_super[2]))[var9] == var6) {
            return true;
         }

         if (((int[])((int[])this.f_super[3]))[var9] == var7 && ((int[])((int[])this.f_super[4]))[var9] == var4 && (var7 != 0 || var4 != 0)) {
            return true;
         }
      }

      return false;
   }

   private int m_super(float var1, float var2) {
      return Math.abs(var1) <= 1.0E-4F ? 0 : Math.round(var1 / var2);
   }

   private float m_super(long var1) {
      float var3 = (float)Math.sin((float)var1 * 0.021F + (Float)((Float)this.f_super[26]));
      float var4 = (float)Math.sin((float)var1 * 0.047F + (Float)((Float)this.f_super[26]) * 1.7F);
      return OOCJ.m_super(var3 * 0.65F + var4 * 0.35F, -1.0F, 1.0F);
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ 1266655595;
   }

   private float m_super(float var1, float var2, float var3, boolean var4, boolean var5) {
      if (Math.abs(var2) <= 1.0E-4F) {
         return OOCJ.m_super(var1, -var3 * (var4 ? 3.0F : 1.8F), var3 * (var4 ? 3.0F : 1.8F));
      }

      float var6 = Math.signum(var2);
      if (Math.signum(var1) != var6 && Math.abs(var2) > var3 * 2.5F) {
         return OOCJ.m_super(var1, -var3 * (var4 ? 1.1F : 0.85F), var3 * (var4 ? 1.1F : 0.85F));
      }

      float var7 = var5 ? (var4 ? 1.14F : 1.1F) : (var4 ? 1.24F : 1.18F);
      float var8 = var3 * (var4 ? 2.4F : 1.35F);
      return OOCJ.m_super(var1, -Math.abs(var2) * var7 - var8, Math.abs(var2) * var7 + var8);
   }

   private float m_super(float var1) {
      float var2 = OOCJ.m_super(var1, 0.0F, 1.0F);
      float var3 = (float)Math.sin(var2 * Math.PI);
      float var4 = 1.0F + (float)Math.sin(var2 * Math.PI * (((Integer)((Integer)this.f_super[27])).intValue() + 1.35F) + ((Float)((Float)this.f_super[26])).floatValue()) * 0.34F;
      if ((Integer)((Integer)this.f_super[27]) == 0) {
         var3 = (float)Math.pow(1.0F - var2, 0.62) * 0.72F + var3 * 0.34F;
      } else if ((Integer)((Integer)this.f_super[27]) == 1) {
         var3 = (float)Math.pow(var2, 1.65) * 0.84F + var3 * 0.22F;
      }

      return OOCJ.m_super(var3 * var4, 0.0F, 1.0F);
   }

   private int m_while() {
      int var1 = ((Source576a)((Source576a)this.f_super[0])).m_super(0, 4);
      if (var1 == (Integer)((Integer)this.f_super[28])) {
         var1 = (var1 + ((Source576a)((Source576a)this.f_super[0])).m_super(1, 4)) % 5;
      }

      return var1;
   }

   private float m_while(float var1, float var2) {
      if (Math.abs(var2) > 1.0E-4F) {
         return var2 > 0.0F ? 1.0F : -1.0F;
      } else if (Math.abs(var1) > 1.0E-4F) {
         return var1 > 0.0F ? 1.0F : -1.0F;
      } else {
         return ((Source576a)((Source576a)this.f_super[0])).m_while();
      }
   }

   private float m_while(long var1) {
      if (var1 >= (Long)((Long)this.f_super[8]) && var1 < (Long)((Long)this.f_super[9])) {
         float var3 = OOCJ.m_super((float)(var1 - (Long)((Long)this.f_super[8])) / (float)Math.max(1L, (Long)((Long)this.f_super[9]) - (Long)((Long)this.f_super[8])), 0.0F, 1.0F);
         return OOCJ.m_super((float)Math.sin(var3 * Math.PI), 0.0F, 1.0F);
      } else {
         return 0.0F;
      }
   }

   private float m_while(float var1) {
      float var2 = OOCJ.m_super(var1, 0.0F, 1.0F);

      return switch (((Integer)this.f_super[27])) {
         case 1 -> OOCJ.m_super(1.0F - var2 * 2.7F, 0.0F, 1.0F);
         case 3 -> var2 < 0.34F ? OOCJ.m_super(1.0F - var2 * 2.1F, 0.0F, 1.0F) : OOCJ.m_super((var2 - 0.76F) * 3.8F, 0.0F, 1.0F);
         default -> OOCJ.m_super((float)Math.sin(var2 * Math.PI * 2.0 + ((Float)((Float)this.f_super[26])).floatValue()) * 0.38F, 0.0F, 1.0F);
      };
   }

   private void m_while(float var1, float var2, float var3) {
      int var4 = this.m_super(var1, var3);
      int var5 = this.m_super(var2, var3);
      int var6 = ((Boolean)this.f_super[35]) ? var4 - (Integer)((Integer)this.f_super[31]) : 0;
      int var7 = ((Boolean)this.f_super[35]) ? var5 - (Integer)((Integer)this.f_super[32]) : 0;
      ((int[])((int[])this.f_super[1]))[((Integer)this.f_super[29])] = var4;
      ((int[])((int[])this.f_super[2]))[((Integer)this.f_super[29])] = var5;
      ((int[])((int[])this.f_super[3]))[((Integer)this.f_super[29])] = var6;
      ((int[])((int[])this.f_super[4]))[((Integer)this.f_super[29])] = var7;
      Integer var12 = ((Integer)((Integer)this.f_super[29]) + 1) % 12;
      this.f_super[29] = var12;
      Integer var13 = Math.min(12, (Integer)((Integer)this.f_super[30]) + 1);
      this.f_super[30] = var13;
      Integer var14 = var4;
      this.f_super[31] = var14;
      Integer var15 = var5;
      this.f_super[32] = var15;
      Integer var16 = var6;
      this.f_super[33] = var16;
      Integer var17 = var7;
      this.f_super[34] = var17;
      Boolean var18 = true;
      this.f_super[35] = var18;
   }

   public Source704a() {
      this.m_const();
      Source576a var5 = new Source576a();
      this.f_super[0] = var5;
      int[] var6 = new int[12];
      this.f_super[1] = var6;
      int[] var7 = new int[12];
      this.f_super[2] = var7;
      int[] var8 = new int[12];
      this.f_super[3] = var8;
      int[] var9 = new int[12];
      this.f_super[4] = var9;
      Float var10 = 1.0F;
      this.f_super[10] = var10;
      Float var11 = 1.0F;
      this.f_super[11] = var11;
      Float var12 = 1.0F;
      this.f_super[23] = var12;
      Float var13 = 1.0F;
      this.f_super[24] = var13;
      Float var14 = 1.0F;
      this.f_super[25] = var14;
      Integer var15 = -1;
      this.f_super[28] = var15;
   }

   static {
      ntfClinit();
   }

   private float m_static(float var1) {
      float var2 = OOCJ.m_super(var1, 0.0F, 1.0F);

      return switch (((Integer)this.f_super[27])) {
         case 0 -> 0.78F * (1.0F - (float)Math.pow(var2, 0.42)) - 0.22F * (float)Math.sin(var2 * Math.PI);
         case 1 -> -0.34F * (1.0F - var2) + 0.92F * (float)Math.pow(var2, 2.2);
         case 2 -> (float)Math.sin(var2 * Math.PI * 2.15F + ((Float)((Float)this.f_super[26])).floatValue()) * 0.58F;
         case 3 -> var2 < 0.36F ? -0.54F + var2 * 0.72F : (var2 < 0.72F ? 0.84F : -0.18F);
         default -> (float)Math.sin((var2 * 1.35F + 0.18F) * Math.PI + ((Float)((Float)this.f_super[26])).floatValue()) * 0.66F;
      };
   }

   private float m_static(long var1) {
      return ((Long)this.f_super[7]) <= ((Long)this.f_super[6])
         ? 1.0F
         : OOCJ.m_super((float)(var1 - (Long)((Long)this.f_super[6])) / (float)((Long)((Long)this.f_super[7]) - (Long)((Long)this.f_super[6])), 0.0F, 1.0F);
   }

   private void m_const() {
      Object[] var1 = this.f_super;
      if (var1 == null) {
         byte[] var2 = f_long;
         Object[] var3 = new Object[38];
         this.f_super = var3;
         Object[] var4 = this.f_super;
         byte[] var5 = f_long;
         long[] var6 = f_protected;
         Long var7 = 0L;
         var4[5] = var7;
         byte[] var8 = f_long;
         long[] var9 = f_protected;
         Long var10 = 0L;
         var4[6] = var10;
         byte[] var11 = f_long;
         long[] var12 = f_protected;
         Long var13 = 0L;
         var4[7] = var13;
         byte[] var14 = f_long;
         long[] var15 = f_protected;
         Long var16 = 0L;
         var4[8] = var16;
         byte[] var17 = f_long;
         long[] var18 = f_protected;
         Long var19 = 0L;
         var4[9] = var19;
         byte[] var20 = f_long;
         float[] var21 = f_transient;
         Float var22 = 0.0F;
         var4[10] = var22;
         byte[] var23 = f_long;
         float[] var24 = f_transient;
         Float var25 = 0.0F;
         var4[11] = var25;
         byte[] var26 = f_long;
         float[] var27 = f_transient;
         Float var28 = 0.0F;
         var4[12] = var28;
         byte[] var29 = f_long;
         float[] var30 = f_transient;
         Float var31 = 0.0F;
         var4[13] = var31;
         byte[] var32 = f_long;
         float[] var33 = f_transient;
         Float var34 = 0.0F;
         var4[14] = var34;
         byte[] var35 = f_long;
         float[] var36 = f_transient;
         Float var37 = 0.0F;
         var4[15] = var37;
         byte[] var38 = f_long;
         float[] var39 = f_transient;
         Float var40 = 0.0F;
         var4[16] = var40;
         byte[] var41 = f_long;
         float[] var42 = f_transient;
         Float var43 = 0.0F;
         var4[17] = var43;
         byte[] var44 = f_long;
         float[] var45 = f_transient;
         Float var46 = 0.0F;
         var4[18] = var46;
         byte[] var47 = f_long;
         float[] var48 = f_transient;
         Float var49 = 0.0F;
         var4[19] = var49;
         byte[] var50 = f_long;
         float[] var51 = f_transient;
         Float var52 = 0.0F;
         var4[20] = var52;
         byte[] var53 = f_long;
         float[] var54 = f_transient;
         Float var55 = 0.0F;
         var4[21] = var55;
         byte[] var56 = f_long;
         float[] var57 = f_transient;
         Float var58 = 0.0F;
         var4[22] = var58;
         byte[] var59 = f_long;
         float[] var60 = f_transient;
         Float var61 = 0.0F;
         var4[23] = var61;
         byte[] var62 = f_long;
         float[] var63 = f_transient;
         Float var64 = 0.0F;
         var4[24] = var64;
         byte[] var65 = f_long;
         float[] var66 = f_transient;
         Float var67 = 0.0F;
         var4[25] = var67;
         byte[] var68 = f_long;
         float[] var69 = f_transient;
         Float var70 = 0.0F;
         var4[26] = var70;
         byte[] var71 = f_long;
         boolean[] var72 = f_static;
         Integer var73 = 0;
         var4[27] = var73;
         byte[] var74 = f_long;
         boolean[] var75 = f_static;
         Integer var76 = 0;
         var4[28] = var76;
         byte[] var77 = f_long;
         boolean[] var78 = f_static;
         Integer var79 = 0;
         var4[29] = var79;
         byte[] var80 = f_long;
         boolean[] var81 = f_static;
         Integer var82 = 0;
         var4[30] = var82;
         byte[] var83 = f_long;
         boolean[] var84 = f_static;
         Integer var85 = 0;
         var4[31] = var85;
         byte[] var86 = f_long;
         boolean[] var87 = f_static;
         Integer var88 = 0;
         var4[32] = var88;
         byte[] var89 = f_long;
         boolean[] var90 = f_static;
         Integer var91 = 0;
         var4[33] = var91;
         byte[] var92 = f_long;
         boolean[] var93 = f_static;
         Integer var94 = 0;
         var4[34] = var94;
         byte[] var95 = f_long;
         boolean[] var96 = f_static;
         Boolean var97 = false;
         var4[35] = var97;
         byte[] var98 = f_long;
         boolean[] var99 = f_static;
         Boolean var100 = false;
         var4[36] = var100;
         byte[] var101 = f_long;
         boolean[] var102 = f_static;
         Boolean var103 = false;
         var4[37] = var103;
      }
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[202];
        short[] sArray2 = f_double = sArray;
        sArray2[0] = 0;
        sArray2[1] = 1;
        sArray2[2] = 2;
        sArray2[3] = 3;
        sArray2[4] = 4;
        sArray2[5] = 10;
        sArray2[6] = 11;
        sArray2[7] = 23;
        sArray2[8] = 24;
        sArray2[9] = 25;
        sArray2[10] = 28;
        sArray2[11] = 5;
        sArray2[12] = 6;
        sArray2[13] = 7;
        sArray2[14] = 8;
        sArray2[15] = 9;
        sArray2[16] = 10;
        sArray2[17] = 11;
        sArray2[18] = 12;
        sArray2[19] = 13;
        sArray2[20] = 14;
        sArray2[21] = 15;
        sArray2[22] = 16;
        sArray2[23] = 17;
        sArray2[24] = 18;
        sArray2[25] = 19;
        sArray2[26] = 20;
        sArray2[27] = 21;
        sArray2[28] = 22;
        sArray2[29] = 23;
        sArray2[30] = 24;
        sArray2[31] = 25;
        sArray2[32] = 26;
        sArray2[33] = 27;
        sArray2[34] = 28;
        sArray2[35] = 29;
        sArray2[36] = 30;
        sArray2[37] = 31;
        sArray2[38] = 32;
        sArray2[39] = 33;
        sArray2[40] = 34;
        sArray2[41] = 35;
        sArray2[42] = 36;
        sArray2[43] = 37;
        sArray2[44] = 1;
        sArray2[45] = 2;
        sArray2[46] = 3;
        sArray2[47] = 4;
        sArray2[48] = 0;
        sArray2[49] = 10;
        sArray2[50] = 12;
        sArray2[51] = 16;
        sArray2[52] = 14;
        sArray2[53] = 11;
        sArray2[54] = 13;
        sArray2[55] = 13;
        sArray2[56] = 17;
        sArray2[57] = 15;
        sArray2[58] = 25;
        sArray2[59] = 18;
        sArray2[60] = 25;
        sArray2[61] = 19;
        sArray2[62] = 20;
        sArray2[63] = 21;
        sArray2[64] = 22;
        sArray2[65] = 25;
        sArray2[66] = 25;
        sArray2[67] = 23;
        sArray2[68] = 25;
        sArray2[69] = 25;
        sArray2[70] = 23;
        sArray2[71] = 36;
        sArray2[72] = 37;
        sArray2[73] = 24;
        sArray2[74] = 24;
        sArray2[75] = 5;
        sArray2[76] = 27;
        sArray2[77] = 28;
        sArray2[78] = 27;
        sArray2[79] = 0;
        sArray2[80] = 0;
        sArray2[81] = 25;
        sArray2[82] = 0;
        sArray2[83] = 25;
        sArray2[84] = 10;
        sArray2[85] = 10;
        sArray2[86] = 11;
        sArray2[87] = 11;
        sArray2[88] = 0;
        sArray2[89] = 12;
        sArray2[90] = 0;
        sArray2[91] = 13;
        sArray2[92] = 0;
        sArray2[93] = 14;
        sArray2[94] = 0;
        sArray2[95] = 15;
        sArray2[96] = 0;
        sArray2[97] = 18;
        sArray2[98] = 0;
        sArray2[99] = 19;
        sArray2[100] = 0;
        sArray2[101] = 20;
        sArray2[102] = 0;
        sArray2[103] = 21;
        sArray2[104] = 0;
        sArray2[105] = 22;
        sArray2[106] = 0;
        sArray2[107] = 23;
        sArray2[108] = 0;
        sArray2[109] = 24;
        sArray2[110] = 0;
        sArray2[111] = 26;
        sArray2[112] = 0;
        sArray2[113] = 37;
        sArray2[114] = 6;
        sArray2[115] = 0;
        sArray2[116] = 7;
        sArray2[117] = 0;
        sArray2[118] = 5;
        sArray2[119] = 9;
        sArray2[120] = 0;
        sArray2[121] = 0;
        sArray2[122] = 0;
        sArray2[123] = 0;
        sArray2[124] = 16;
        sArray2[125] = 0;
        sArray2[126] = 0;
        sArray2[127] = 17;
        sArray2[128] = 0;
        sArray2[129] = 36;
        sArray2[130] = 8;
        sArray2[131] = 0;
        sArray2[132] = 9;
        sArray2[133] = 0;
        sArray2[134] = 28;
        sArray2[135] = 0;
        sArray2[136] = 0;
        sArray2[137] = 0;
        sArray2[138] = 0;
        sArray2[139] = 7;
        sArray2[140] = 6;
        sArray2[141] = 6;
        sArray2[142] = 7;
        sArray2[143] = 6;
        sArray2[144] = 27;
        sArray2[145] = 26;
        sArray2[146] = 26;
        sArray2[147] = 27;
        sArray2[148] = 26;
        sArray2[149] = 27;
        sArray2[150] = 26;
        sArray2[151] = 27;
        sArray2[152] = 27;
        sArray2[153] = 8;
        sArray2[154] = 9;
        sArray2[155] = 8;
        sArray2[156] = 9;
        sArray2[157] = 8;
        sArray2[158] = 26;
        sArray2[159] = 26;
        sArray2[160] = 26;
        sArray2[161] = 26;
        sArray2[162] = 0;
        sArray2[163] = 0;
        sArray2[164] = 0;
        sArray2[165] = 35;
        sArray2[166] = 31;
        sArray2[167] = 35;
        sArray2[168] = 32;
        sArray2[169] = 35;
        sArray2[170] = 31;
        sArray2[171] = 32;
        sArray2[172] = 35;
        sArray2[173] = 33;
        sArray2[174] = 34;
        sArray2[175] = 30;
        sArray2[176] = 1;
        sArray2[177] = 2;
        sArray2[178] = 3;
        sArray2[179] = 4;
        sArray2[180] = 35;
        sArray2[181] = 31;
        sArray2[182] = 35;
        sArray2[183] = 32;
        sArray2[184] = 1;
        sArray2[185] = 29;
        sArray2[186] = 2;
        sArray2[187] = 29;
        sArray2[188] = 3;
        sArray2[189] = 29;
        sArray2[190] = 4;
        sArray2[191] = 29;
        sArray2[192] = 29;
        sArray2[193] = 29;
        sArray2[194] = 30;
        sArray2[195] = 30;
        sArray2[196] = 31;
        sArray2[197] = 32;
        sArray2[198] = 33;
        sArray2[199] = 34;
        sArray2[200] = 35;
        sArray2[201] = 0;
        byte[] byArray = new byte[49];
        byte[] byArray2 = f_long = byArray;
        byArray2[0] = 12;
        byArray2[1] = 12;
        byArray2[2] = 12;
        byArray2[3] = 12;
        byArray2[4] = -1;
        byArray2[5] = -1;
        byArray2[6] = 12;
        byArray2[7] = 4;
        byArray2[8] = 4;
        byArray2[9] = 5;
        byArray2[10] = 7;
        byArray2[11] = 3;
        byArray2[12] = 12;
        byArray2[13] = 12;
        byArray2[14] = 38;
        byArray2[15] = 5;
        byArray2[16] = 6;
        byArray2[17] = 7;
        byArray2[18] = 8;
        byArray2[19] = 9;
        byArray2[20] = 10;
        byArray2[21] = 11;
        byArray2[22] = 12;
        byArray2[23] = 13;
        byArray2[24] = 14;
        byArray2[25] = 15;
        byArray2[26] = 16;
        byArray2[27] = 17;
        byArray2[28] = 18;
        byArray2[29] = 19;
        byArray2[30] = 20;
        byArray2[31] = 21;
        byArray2[32] = 22;
        byArray2[33] = 23;
        byArray2[34] = 24;
        byArray2[35] = 25;
        byArray2[36] = 26;
        byArray2[37] = 27;
        byArray2[38] = 28;
        byArray2[39] = 29;
        byArray2[40] = 30;
        byArray2[41] = 31;
        byArray2[42] = 32;
        byArray2[43] = 33;
        byArray2[44] = 34;
        byArray2[45] = 35;
        byArray2[46] = 36;
        byArray2[47] = 37;
        byArray2[48] = 12;
        double[] dArray = new double[13];
        double[] dArray2 = f_try = dArray;
        dArray2[0] = 0.42;
        dArray2[1] = Math.PI;
        dArray2[2] = 2.2;
        dArray2[3] = Math.PI;
        dArray2[4] = 2.15f;
        dArray2[5] = Math.PI;
        dArray2[6] = Math.PI;
        dArray2[7] = 2.0;
        dArray2[8] = Math.PI;
        dArray2[9] = Math.PI;
        dArray2[10] = 0.62;
        dArray2[11] = 1.65;
        dArray2[12] = Math.PI;
        float[] fArray = new float[289];
        float[] fArray2 = f_transient = fArray;
        fArray2[0] = 1.0f;
        fArray2[1] = 1.0f;
        fArray2[2] = 1.0f;
        fArray2[3] = 1.0f;
        fArray2[4] = 1.0f;
        fArray2[5] = 1.0f;
        fArray2[6] = 1.0f;
        fArray2[7] = 0.0f;
        fArray2[8] = 0.0f;
        fArray2[9] = 0.0f;
        fArray2[10] = 0.0f;
        fArray2[11] = 0.0f;
        fArray2[12] = 0.0f;
        fArray2[13] = 0.0f;
        fArray2[14] = 0.0f;
        fArray2[15] = 0.0f;
        fArray2[16] = 0.0f;
        fArray2[17] = 0.0f;
        fArray2[18] = 1.0f;
        fArray2[19] = 1.0f;
        fArray2[20] = 1.0f;
        fArray2[21] = 0.0f;
        fArray2[22] = 1.45f;
        fArray2[23] = 34.0f;
        fArray2[24] = 0.0f;
        fArray2[25] = 1.0f;
        fArray2[26] = 0.72f;
        fArray2[27] = 0.82f;
        fArray2[28] = 0.35f;
        fArray2[29] = 0.0f;
        fArray2[30] = 0.0f;
        fArray2[31] = 1.65f;
        fArray2[32] = 0.64f;
        fArray2[33] = 1.0f;
        fArray2[34] = 0.72f;
        fArray2[35] = 0.34f;
        fArray2[36] = 0.58f;
        fArray2[37] = 1.0f;
        fArray2[38] = 0.35f;
        fArray2[39] = 0.0f;
        fArray2[40] = 1.25f;
        fArray2[41] = 1.0E-4f;
        fArray2[42] = 54.0f;
        fArray2[43] = 0.42f;
        fArray2[44] = 0.55f;
        fArray2[45] = 0.62f;
        fArray2[46] = 0.94f;
        fArray2[47] = 0.8f;
        fArray2[48] = 0.86f;
        fArray2[49] = 0.88f;
        fArray2[50] = 0.7f;
        fArray2[51] = 0.78f;
        fArray2[52] = 1.14f;
        fArray2[53] = 1.18f;
        fArray2[54] = 1.24f;
        fArray2[55] = 1.1f;
        fArray2[56] = 1.14f;
        fArray2[57] = 1.18f;
        fArray2[58] = 0.36f;
        fArray2[59] = 0.55f;
        fArray2[60] = 0.34f;
        fArray2[61] = 0.72f;
        fArray2[62] = 0.0f;
        fArray2[63] = 0.44f;
        fArray2[64] = 0.76f;
        fArray2[65] = 2.15f;
        fArray2[66] = 0.88f;
        fArray2[67] = 0.44f;
        fArray2[68] = 0.28f;
        fArray2[69] = 0.66f;
        fArray2[70] = 1.75f;
        fArray2[71] = 0.45f;
        fArray2[72] = 0.0f;
        fArray2[73] = 0.0f;
        fArray2[74] = 0.58f;
        fArray2[75] = 0.16f;
        fArray2[76] = 0.62f;
        fArray2[77] = 0.12f;
        fArray2[78] = 0.62f;
        fArray2[79] = 0.92f;
        fArray2[80] = 0.42f;
        fArray2[81] = 0.0f;
        fArray2[82] = 0.26f;
        fArray2[83] = 0.0f;
        fArray2[84] = 0.96f;
        fArray2[85] = 0.82f;
        fArray2[86] = 0.88f;
        fArray2[87] = 1.08f;
        fArray2[88] = 1.1f;
        fArray2[89] = 0.045f;
        fArray2[90] = 0.9f;
        fArray2[91] = 0.74f;
        fArray2[92] = 0.82f;
        fArray2[93] = 1.03f;
        fArray2[94] = 1.03f;
        fArray2[95] = 0.04f;
        fArray2[96] = 0.08f;
        fArray2[97] = 0.25f;
        fArray2[98] = 0.09f;
        fArray2[99] = 0.04f;
        fArray2[100] = 0.18f;
        fArray2[101] = 0.06f;
        fArray2[102] = 0.06f;
        fArray2[103] = 0.13f;
        fArray2[104] = 0.22f;
        fArray2[105] = 0.04f;
        fArray2[106] = 0.1f;
        fArray2[107] = 0.18f;
        fArray2[108] = 0.7f;
        fArray2[109] = 3.6f;
        fArray2[110] = 1.55f;
        fArray2[111] = 0.26f;
        fArray2[112] = 1.65f;
        fArray2[113] = 0.84f;
        fArray2[114] = 0.42f;
        fArray2[115] = 1.55f;
        fArray2[116] = 0.58f;
        fArray2[117] = 0.14f;
        fArray2[118] = 0.82f;
        fArray2[119] = 0.28f;
        fArray2[120] = 1.15f;
        fArray2[121] = 4.7f;
        fArray2[122] = 2.3f;
        fArray2[123] = 0.35f;
        fArray2[124] = 1.18f;
        fArray2[125] = 1.08f;
        fArray2[126] = 0.82f;
        fArray2[127] = 1.72f;
        fArray2[128] = 1.36f;
        fArray2[129] = 0.0f;
        fArray2[130] = (float)Math.PI * 2;
        fArray2[131] = 0.46f;
        fArray2[132] = 0.3f;
        fArray2[133] = 62.0f;
        fArray2[134] = 84.0f;
        fArray2[135] = 145.0f;
        fArray2[136] = 230.0f;
        fArray2[137] = 54.0f;
        fArray2[138] = 78.0f;
        fArray2[139] = 155.0f;
        fArray2[140] = 250.0f;
        fArray2[141] = 0.44f;
        fArray2[142] = 0.26f;
        fArray2[143] = 0.76f;
        fArray2[144] = 0.54f;
        fArray2[145] = 0.1f;
        fArray2[146] = 0.28f;
        fArray2[147] = 0.07f;
        fArray2[148] = 0.18f;
        fArray2[149] = 0.05f;
        fArray2[150] = 0.16f;
        fArray2[151] = 0.04f;
        fArray2[152] = 0.13f;
        fArray2[153] = 0.62f;
        fArray2[154] = 28.0f;
        fArray2[155] = 86.0f;
        fArray2[156] = 118.0f;
        fArray2[157] = 3.4f;
        fArray2[158] = 1.0f;
        fArray2[159] = 0.0f;
        fArray2[160] = 1.0f;
        fArray2[161] = 0.0f;
        fArray2[162] = 1.0f;
        fArray2[163] = 0.78f;
        fArray2[164] = 1.0f;
        fArray2[165] = 0.22f;
        fArray2[166] = -0.34f;
        fArray2[167] = 1.0f;
        fArray2[168] = 0.92f;
        fArray2[169] = 0.58f;
        fArray2[170] = 0.36f;
        fArray2[171] = -0.54f;
        fArray2[172] = 0.72f;
        fArray2[173] = 0.72f;
        fArray2[174] = 0.84f;
        fArray2[175] = -0.18f;
        fArray2[176] = 1.35f;
        fArray2[177] = 0.18f;
        fArray2[178] = 0.66f;
        fArray2[179] = 0.0f;
        fArray2[180] = 1.0f;
        fArray2[181] = 1.0f;
        fArray2[182] = 2.7f;
        fArray2[183] = 0.0f;
        fArray2[184] = 1.0f;
        fArray2[185] = 0.34f;
        fArray2[186] = 1.0f;
        fArray2[187] = 2.1f;
        fArray2[188] = 0.0f;
        fArray2[189] = 1.0f;
        fArray2[190] = 0.76f;
        fArray2[191] = 3.8f;
        fArray2[192] = 0.0f;
        fArray2[193] = 1.0f;
        fArray2[194] = 0.38f;
        fArray2[195] = 0.0f;
        fArray2[196] = 1.0f;
        fArray2[197] = 0.0f;
        fArray2[198] = 1.0f;
        fArray2[199] = 1.0f;
        fArray2[200] = 1.35f;
        fArray2[201] = 0.34f;
        fArray2[202] = 1.0f;
        fArray2[203] = 0.72f;
        fArray2[204] = 0.34f;
        fArray2[205] = 0.84f;
        fArray2[206] = 0.22f;
        fArray2[207] = 0.0f;
        fArray2[208] = 1.0f;
        fArray2[209] = 0.0f;
        fArray2[210] = 0.0f;
        fArray2[211] = 1.0f;
        fArray2[212] = 0.0f;
        fArray2[213] = 1.0f;
        fArray2[214] = 0.021f;
        fArray2[215] = 0.047f;
        fArray2[216] = 1.7f;
        fArray2[217] = 0.65f;
        fArray2[218] = 0.35f;
        fArray2[219] = -1.0f;
        fArray2[220] = 1.0f;
        fArray2[221] = 0.067f;
        fArray2[222] = 0.052f;
        fArray2[223] = 1.91f;
        fArray2[224] = 1.43f;
        fArray2[225] = 0.81f;
        fArray2[226] = 0.0f;
        fArray2[227] = 0.32f;
        fArray2[228] = -0.32f;
        fArray2[229] = 0.58f;
        fArray2[230] = 0.28f;
        fArray2[231] = -1.0f;
        fArray2[232] = 1.0f;
        fArray2[233] = 0.75f;
        fArray2[234] = 0.34f;
        fArray2[235] = 0.75f;
        fArray2[236] = 0.66f;
        fArray2[237] = 1.0f;
        fArray2[238] = 0.65f;
        fArray2[239] = 2.15f;
        fArray2[240] = 0.28f;
        fArray2[241] = 1.32f;
        fArray2[242] = 0.44f;
        fArray2[243] = 0.58f;
        fArray2[244] = 1.0f;
        fArray2[245] = 0.55f;
        fArray2[246] = 1.18f;
        fArray2[247] = 1.0E-4f;
        fArray2[248] = 3.0f;
        fArray2[249] = 1.8f;
        fArray2[250] = 3.0f;
        fArray2[251] = 1.8f;
        fArray2[252] = 2.5f;
        fArray2[253] = 1.1f;
        fArray2[254] = 0.85f;
        fArray2[255] = 1.1f;
        fArray2[256] = 0.85f;
        fArray2[257] = 1.14f;
        fArray2[258] = 1.1f;
        fArray2[259] = 1.24f;
        fArray2[260] = 1.18f;
        fArray2[261] = 2.4f;
        fArray2[262] = 1.35f;
        fArray2[263] = 1.0E-4f;
        fArray2[264] = 0.0f;
        fArray2[265] = 1.0f;
        fArray2[266] = -1.0f;
        fArray2[267] = 1.0E-4f;
        fArray2[268] = 0.0f;
        fArray2[269] = 1.0f;
        fArray2[270] = -1.0f;
        fArray2[271] = 1.0E-4f;
        fArray2[272] = 0.0f;
        fArray2[273] = 0.0f;
        fArray2[274] = 0.0f;
        fArray2[275] = 0.0f;
        fArray2[276] = 0.0f;
        fArray2[277] = 0.0f;
        fArray2[278] = 0.0f;
        fArray2[279] = 0.0f;
        fArray2[280] = 0.0f;
        fArray2[281] = 0.0f;
        fArray2[282] = 0.0f;
        fArray2[283] = 0.0f;
        fArray2[284] = 0.0f;
        fArray2[285] = 0.0f;
        fArray2[286] = 0.0f;
        fArray2[287] = 0.0f;
        fArray2[288] = 0.0f;
        long[] lArray = new long[11];
        long[] lArray2 = f_protected = lArray;
        lArray2[0] = 0L;
        lArray2[1] = 0L;
        lArray2[2] = 0L;
        lArray2[3] = 0L;
        lArray2[4] = 0L;
        lArray2[5] = 1L;
        lArray2[6] = 0L;
        lArray2[7] = 0L;
        lArray2[8] = 0L;
        lArray2[9] = 0L;
        lArray2[10] = 0L;
        boolean[] blArray = new boolean[63];
        boolean[] blArray2 = f_static = blArray;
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
        blArray2[14] = false;
        blArray2[15] = true;
        blArray2[16] = false;
        blArray2[17] = true;
        blArray2[18] = false;
        blArray2[19] = true;
        blArray2[20] = false;
        blArray2[21] = true;
        blArray2[22] = false;
        blArray2[23] = true;
        blArray2[24] = false;
        blArray2[25] = true;
        blArray2[26] = false;
        blArray2[27] = false;
        blArray2[28] = true;
        blArray2[29] = true;
        blArray2[30] = false;
        blArray2[31] = true;
        blArray2[32] = true;
        blArray2[33] = true;
        blArray2[34] = false;
        blArray2[35] = false;
        blArray2[36] = false;
        blArray2[37] = false;
        blArray2[38] = true;
        blArray2[39] = true;
        blArray2[40] = false;
        blArray2[41] = true;
        blArray2[42] = true;
        blArray2[43] = false;
        blArray2[44] = false;
        blArray2[45] = false;
        blArray2[46] = true;
        blArray2[47] = true;
        blArray2[48] = true;
        blArray2[49] = false;
        blArray2[50] = false;
        blArray2[51] = false;
        blArray2[52] = false;
        blArray2[53] = false;
        blArray2[54] = false;
        blArray2[55] = false;
        blArray2[56] = false;
        blArray2[57] = false;
        blArray2[58] = false;
        blArray2[59] = false;
        blArray2[60] = false;
        blArray2[61] = true;
        blArray2[62] = false;
        boolean[] blArray3 = f_static;
        Object[] objectArray = new Object[1];
        Object[] objectArray2 = f_while = objectArray;
        boolean[] blArray4 = f_static;
        byte[] byArray3 = f_long;
        Integer n = 12;
        objectArray2[0] = n;
    }
}
