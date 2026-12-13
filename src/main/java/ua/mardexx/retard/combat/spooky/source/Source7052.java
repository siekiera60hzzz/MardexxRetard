package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source7052 {
   private static boolean[] f_static;
   private static byte[] f_try;
   private static double[] f_long;
   private static short[] f_transient;
   private static float[] f_double;
   public Object[] f_super;
   public static Object[] f_while;

   private void m_try() {
      Object[] var1 = this.f_super;
      if (var1 == null) {
         byte[] var2 = f_try;
         Object[] var3 = new Object[7];
         this.f_super = var3;
         Object[] var4 = this.f_super;
      }
   }

   private OOjo m_super(OOCI var1, float var2, float var3, float var4) {
      return new OOjo(
         OOCJ.m_try(var2, var1.f_super, var1.f_try), OOCJ.m_try(var3, var1.f_while, var1.f_long), OOCJ.m_try(var4, var1.f_static, var1.f_transient)
      );
   }

   public Source7069 m_super(Source7061 var1, ORn var2, cg var3, cg var4, boolean var5, boolean var6, boolean var7) {
      boolean var12 = var1.m_super(var2, var3);
      boolean var13 = var1.m_super(var2, var4);
      OOCI var14 = Source7057.m_try(var2);
      OOjo var15 = ((yY)((uy)Source7061.f_super[0]).f_while[54]).m_this(1.0F);
      OOjo var16 = this.m_super(var14, var2, var12, var5, var7);
      Source706f var17 = ((Source7065)((Source7065)this.f_super[5])).m_super(var1, var2, var14, var16, var3, var12, var5, var6, var7);
      OOjo var18 = var17.m_static();
      cg var19 = this.m_super(var18);
      Source706e var20 = var17.m_super()
         ? new Source706e(var18, true, var17.m_try())
         : ((Source7053)((Source7053)this.f_super[0])).m_super(var1, var2, var14, var18, var3, var19, var12, var5, var6);
      cg var21 = this.m_super(var20.m_static());
      cg var22 = var20.m_super() ? (var17.m_super() ? var17.m_while() : var21) : this.m_super(var1, var2, var3, var21, var14, var20.m_static(), var12);
      int var11 = var12 && !var20.m_super() && !var20.m_while() ? 1 : 0;
      if (var11 != 0) {
         var22 = ((Source7063)((Source7063)this.f_super[4])).m_super(var1, var2, var3, var22, var12, var6, var5, false);
      }

      float var24 = Math.abs(Source576f.m_super(var3.m_protected(), var21.m_protected()));
      float var25 = Math.abs(var21.m_super() - var3.m_super());
      boolean var26 = false;
      if (var11 == 0 && !var20.m_super() && var12 && var24 <= 2.4F && var25 <= 1.15F && !var6) {
         Source7073 var27 = ((Source7078)((Source7078)this.f_super[2])).m_super(var1, var2, var3, var22, var12, var5, var6, var7);
         var22 = var27.m_while();
         var26 = var27.m_super();
      }

      Source705a var10 = var11 != 0 ? Source705a.m_long() : ((Source7045)((Source7045)this.f_super[1])).m_super(var1, var2, var3, var22, var12, var5, var6, var20.m_super());
      if (var10.m_super()) {
         var22 = new cg(var22.m_protected() + var10.m_while(), OOCJ.m_super(var22.m_super() + var10.m_try(), -90.0F, 90.0F));
      }

      boolean var8;
      int var9 = !(var8 = var10.m_static()) && this.m_while(var1, var2, var3, var22, var12, var20.m_super(), var20.m_while()) ? 1 : 0;
      if (var9 != 0) {
         var22 = new cg(var22.m_protected(), var3.m_super());
      }

      var22 = ((Source706b)((Source706b)this.f_super[3])).m_super(var1, var2, var3, var22, var6, var5 && var7, var20.m_super() || var8);
      var22 = ((Source7063)((Source7063)this.f_super[4])).m_super(var1, var2, var3, var22, var12, var6, var5, var20.m_super() || var8);
      float var29 = Math.abs(Source576f.m_super(var3.m_protected(), var22.m_protected()));
      float var30 = Math.abs(var22.m_super() - var3.m_super());
      double var31 = var15.m_transient(var14.m_transient());
      int var33 = !var20.m_super()
            && !var20.m_while()
            && !var17.m_try()
            && !var8
            && var12
            && !(var29 > OOCJ.m_super(7.0F + (float)var31 * 1.6F, 8.0F, 15.5F))
            && (!var7 || !var5 || !(var29 > 2.8F) && !(var30 > 1.35F))
         ? 0
         : 1;
      return new Source7069(
         var22,
         var12,
         var13,
         (var33 != 0),
         (var9 != 0),
         var20.m_super() || var8 || var17.m_super(),
         var26,
         var20.m_while() || var17.m_try(),
         var29,
         var30,
         var31
      );
   }

   private cg m_super(OOjo var1) {
      cg var2 = Source576f.m_super(var1);
      return new cg(var2.m_protected(), OOCJ.m_super(var2.m_super(), -90.0F, 90.0F));
   }

   public void m_super() {
      ((Source7064)((Source7064)this.f_super[6])).m_super();
      ((Source7053)((Source7053)this.f_super[0])).m_super();
      ((Source7045)((Source7045)this.f_super[1])).m_super();
      ((Source7078)((Source7078)this.f_super[2])).m_super();
      ((Source706b)((Source706b)this.f_super[3])).m_super();
      ((Source7063)((Source7063)this.f_super[4])).m_super();
      ((Source7065)((Source7065)this.f_super[5])).m_super();
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ 725940810;
   }

   private OOjo m_super(OOCI var1, ORn var2, boolean var3, boolean var4, boolean var5) {
      return ((Source7064)((Source7064)this.f_super[6])).m_super(var1, var2, var3, var4, var5);
   }

   private cg m_super(Source7061 var1, ORn var2, cg var3, cg var4, OOCI var5, OOjo var6, boolean var7) {
      if (var7 && var1.m_super(var2, var3)) {
         float var20 = Math.abs(Source576f.m_super(var3.m_protected(), var4.m_protected()));
         float var21 = Math.abs(var4.m_super() - var3.m_super());
         if (var20 <= 4.5F && var21 <= 2.0F) {
            return var4;
         } else {
            cg var11 = new cg(
               var3.m_protected() + Source576f.m_super(var3.m_protected(), var4.m_protected()) * 0.38F,
               OOCJ.m_super(var3.m_super() + (var4.m_super() - var3.m_super()) * 0.28F, -90.0F, 90.0F)
            );
            if (var1.m_super(var2, var11)) {
               return var11;
            } else {
               cg var22 = new cg(var4.m_protected(), var3.m_super());
               if (var1.m_super(var2, var22)) {
                  return var22;
               } else {
                  return var1.m_super(var2, var4) ? var4 : var3;
               }
            }
         }
      } else {
         cg var9 = var1.m_super(var2, var4) ? var4 : null;
         double var10 = var9 == null ? Double.MAX_VALUE : this.m_super(var3, var9);
         OOjo var12 = Source7057.m_super(var2, ((yY)((uy)Source7061.f_super[0]).f_while[54]).m_this(1.0F));

         for (OOjo var16 : new OOjo[]{
            var6,
            var5.m_transient(),
            var12,
            this.m_super(var5, 0.5F, 0.54F, 0.5F),
            this.m_super(var5, 0.5F, 0.74F, 0.5F),
            this.m_super(var5, 0.32F, 0.67F, 0.5F),
            this.m_super(var5, 0.68F, 0.67F, 0.5F),
            ((Source7064)((Source7064)this.f_super[6])).m_while(var5),
            ((Source7064)((Source7064)this.f_super[6])).m_super(var5)
         }) {
            cg var19 = this.m_super(var16);
            double var17;
            if (var1.m_super(var2, var19) && (var17 = this.m_super(var3, var19)) < var10) {
               var9 = var19;
               var10 = var17;
            }
         }

         return var9 == null ? var4 : var9;
      }
   }

   private double m_super(cg var1, cg var2) {
      float var3 = Math.abs(Source576f.m_super(var1.m_protected(), var2.m_protected()));
      float var4 = Math.abs(var2.m_super() - var1.m_super());
      return var3 * 0.88 + var4 * 1.42;
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ -234058668963481522L;
   }

   private boolean m_while(Source7061 var1, ORn var2, cg var3, cg var4, boolean var5, boolean var6, boolean var7) {
      if (!var5) {
         return false;
      }

      float var8 = Math.abs(var4.m_super() - var3.m_super());
      if (var7 && var8 > 1.2F) {
         return false;
      }

      cg var9 = new cg(var4.m_protected(), var3.m_super());
      if (var1.m_super(var2, var9)) {
         return true;
      }

      if (var6) {
         return false;
      }

      if (var8 > 1.15F) {
         return false;
      }

      float var10 = Source576f.m_super(var3.m_protected(), var4.m_protected());
      cg var11 = new cg(var3.m_protected() + var10 * 0.62F, var3.m_super());
      return var1.m_super(var2, var11);
   }

   public Source7052() {
      this.m_try();
      Source7053 var5 = new Source7053();
      this.f_super[0] = var5;
      Source7045 var6 = new Source7045();
      this.f_super[1] = var6;
      Source7078 var7 = new Source7078();
      this.f_super[2] = var7;
      Source706b var8 = new Source706b();
      this.f_super[3] = var8;
      Source7063 var9 = new Source7063();
      this.f_super[4] = var9;
      Source7065 var10 = new Source7065();
      this.f_super[5] = var10;
      Source7064 var11 = new Source7064();
      this.f_super[6] = var11;
   }

   static {
      ntfClinit();
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[28];
        short[] sArray2 = f_transient = sArray;
        sArray2[0] = 0;
        sArray2[1] = 1;
        sArray2[2] = 2;
        sArray2[3] = 3;
        sArray2[4] = 4;
        sArray2[5] = 5;
        sArray2[6] = 6;
        sArray2[7] = 6;
        sArray2[8] = 0;
        sArray2[9] = 1;
        sArray2[10] = 2;
        sArray2[11] = 3;
        sArray2[12] = 4;
        sArray2[13] = 5;
        sArray2[14] = 0;
        sArray2[15] = 54;
        sArray2[16] = 5;
        sArray2[17] = 0;
        sArray2[18] = 4;
        sArray2[19] = 2;
        sArray2[20] = 1;
        sArray2[21] = 3;
        sArray2[22] = 4;
        sArray2[23] = 6;
        sArray2[24] = 0;
        sArray2[25] = 54;
        sArray2[26] = 6;
        sArray2[27] = 6;
        byte[] byArray = new byte[10];
        byte[] byArray2 = f_try = byArray;
        byArray2[0] = 9;
        byArray2[1] = 2;
        byArray2[2] = 3;
        byArray2[3] = 4;
        byArray2[4] = 5;
        byArray2[5] = 6;
        byArray2[6] = 7;
        byArray2[7] = 8;
        byArray2[8] = 7;
        byArray2[9] = 2;
        double[] dArray = new double[3];
        double[] dArray2 = f_long = dArray;
        dArray2[0] = Double.MAX_VALUE;
        dArray2[1] = 0.88;
        dArray2[2] = 1.42;
        float[] fArray = new float[37];
        float[] fArray2 = f_double = fArray;
        fArray2[0] = 1.0f;
        fArray2[1] = 2.4f;
        fArray2[2] = 1.15f;
        fArray2[3] = -90.0f;
        fArray2[4] = 90.0f;
        fArray2[5] = 7.0f;
        fArray2[6] = 1.6f;
        fArray2[7] = 8.0f;
        fArray2[8] = 15.5f;
        fArray2[9] = 2.8f;
        fArray2[10] = 1.35f;
        fArray2[11] = 4.5f;
        fArray2[12] = 2.0f;
        fArray2[13] = 0.38f;
        fArray2[14] = 0.28f;
        fArray2[15] = -90.0f;
        fArray2[16] = 90.0f;
        fArray2[17] = 1.0f;
        fArray2[18] = 0.5f;
        fArray2[19] = 0.54f;
        fArray2[20] = 0.5f;
        fArray2[21] = 0.5f;
        fArray2[22] = 0.74f;
        fArray2[23] = 0.5f;
        fArray2[24] = 0.32f;
        fArray2[25] = 0.67f;
        fArray2[26] = 0.5f;
        fArray2[27] = 0.68f;
        fArray2[28] = 0.67f;
        fArray2[29] = 0.5f;
        fArray2[30] = 1.2f;
        fArray2[31] = 1.15f;
        fArray2[32] = 0.62f;
        fArray2[33] = -90.0f;
        fArray2[34] = 90.0f;
        fArray2[35] = -90.0f;
        fArray2[36] = 90.0f;
        boolean[] blArray = new boolean[29];
        boolean[] blArray2 = f_static = blArray;
        blArray2[0] = true;
        blArray2[1] = true;
        blArray2[2] = false;
        blArray2[3] = false;
        blArray2[4] = false;
        blArray2[5] = true;
        blArray2[6] = false;
        blArray2[7] = true;
        blArray2[8] = false;
        blArray2[9] = true;
        blArray2[10] = false;
        blArray2[11] = true;
        blArray2[12] = false;
        blArray2[13] = true;
        blArray2[14] = false;
        blArray2[15] = true;
        blArray2[16] = false;
        blArray2[17] = true;
        blArray2[18] = false;
        blArray2[19] = false;
        blArray2[20] = true;
        blArray2[21] = false;
        blArray2[22] = false;
        blArray2[23] = false;
        blArray2[24] = true;
        blArray2[25] = false;
        blArray2[26] = false;
        blArray2[27] = false;
        blArray2[28] = true;
        byte[] byArray3 = f_try;
        Object[] objectArray = new Object[2];
        Object[] objectArray2 = f_while = objectArray;
        boolean[] blArray3 = f_static;
        float[] fArray3 = f_double;
        Float f = Float.valueOf(-90.0f);
        objectArray2[0] = f;
        boolean[] blArray4 = f_static;
        float[] fArray4 = f_double;
        Float f2 = Float.valueOf(90.0f);
        objectArray2[1] = f2;
    }
}
