package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source7067 extends pj {
   private static byte[] f_while;
   private static double[] f_static;
   private static boolean[] f_try;
   public Object[] f_super;
   private static int[] f_long;
   private static float[] f_transient;
   private static short[] f_double;

   public cg m_super(uy var1, ORn var2, boolean var3, float var4, cg var5) {
      this.m_const();
      if (var3) {
         return null;
      }

      uy var21 = var1;
      Source7061.f_super[0] = var21;
      ((Source7061)((Source7061)this.f_super[0])).m_super(var4, var3, true);
      if ((yY)var1.f_while[54] != null && var2 != null) {
         cg var24 = cW.m_while();
         int var7 = ((Integer)this.f_super[6]) != var2.PS() ? 1 : 0;
         if (var7 != 0) {
            Integer var22 = var2.PS();
            this.f_super[6] = var22;
            ((Source7052)((Source7052)this.f_super[1])).m_super();
            ((Source704e)((Source704e)this.f_super[2])).m_super();
            ((Source575a)((Source575a)this.f_super[3])).m_super(var24);
            ((Source5776)((Source5776)this.f_super[4])).m_super(var24);
            ((Source7064)((Source7064)this.f_super[5])).m_super();
            Source7061 var10000 = (Source7061)((Source7061)this.f_super[0]);
            Long var23 = System.currentTimeMillis();
            var10000.f_while[4] = var23;
         }

         boolean var8 = ((Source7061)((Source7061)this.f_super[0])).m_super();
         boolean var9 = ((Source7070)((Source7061)((Source7061)this.f_super[0])).f_while[0]).m_super((Source7061)((Source7061)this.f_super[0]), var2);
         int var10 = (wf)var1.f_while[52] != null && ((wf)var1.f_while[52]).m_class() < 2 ? 1 : 0;
         Source7069 var11 = ((Source7052)((Source7052)this.f_super[1]))
            .m_super((Source7061)((Source7061)this.f_super[0]), var2, var24, var5 == null ? var24 : var5, var8, (var10 != 0), var9);
         Source5743 var12 = ((Source704e)((Source704e)this.f_super[2])).m_super((Source7061)((Source7061)this.f_super[0]), var24, var11, var8, (var10 != 0), var9);
         cg var13 = new cg(var11.m_transient().m_protected() + var12.m_long(), var11.m_transient().m_super() + var12.m_transient()).m_interface();
         Source5765 var14 = ((Source575a)((Source575a)this.f_super[3]))
            .m_super(
               (Source7061)((Source7061)this.f_super[0]),
               var2,
               var24,
               var13,
               var12.m_while(),
               var12.m_try(),
               var12.m_super(),
               var11.m_long(),
               var11.m_static() && !var11.m_while() && !var12.m_static()
            );
         Source5745 var15 = ((Source5776)((Source5776)this.f_super[4]))
            .m_super(
               (Source7061)((Source7061)this.f_super[0]),
               var2,
               var24,
               var14.m_while(),
               var14.m_static(),
               var14.m_super(),
               var8 && var9,
               (var10 != 0),
               var12.m_super(),
               var11.m_long(),
               var11.m_static(),
               var11.m_const() || var11.m_while() || var12.m_static()
            );
         cg var16 = var15.m_static();
         return var16.m_interface().m_static(true).m_super(true);
      } else {
         cg var6 = cW.m_super();
         this.m_super(var6);
         return var6;
      }
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ 734370342;
   }

   public static OOjo m_super(ORn var0, cg var1, float var2) {
      uy var3 = (uy)Source7061.f_super[0];
      if ((yY)var3.f_while[54] != null && var0 != null) {
         OOCI var4 = Source7057.m_while(var0);
         double var5 = (var4.f_super + var4.f_try) * 0.5;
         double var7 = (var4.f_static + var4.f_transient) * 0.5;
         double var9 = Math.max(0.015, var4.m_while() * 0.18);
         double var11 = Math.max(0.015, var4.m_try() * 0.18);
         double var13 = var4.f_super + var9;
         double var15 = var4.f_try - var9;
         double var17 = var4.f_static + var11;
         double var19 = var4.f_transient - var11;
         OOjo var21 = Source7057.m_super(var0);
         double var22 = OOCJ.m_try(0.28, var4.f_while, var4.f_long);
         double var24 = OOCJ.m_try(0.18, var4.f_while, var4.f_long);
         double var26 = OOCJ.m_try(0.38, var4.f_while, var4.f_long);
         double var28 = OOCJ.m_try(0.46, var4.f_while, var4.f_long);
         OOjo[] var30 = new OOjo[]{
            new OOjo(var5, var22, var7),
            new OOjo(OOCJ.m_super(var21.f_while, var13, var15), OOCJ.m_super(var21.f_static, var24, var26), OOCJ.m_super(var21.f_try, var17, var19)),
            new OOjo(var13, var22, var7),
            new OOjo(var15, var22, var7),
            new OOjo(var5, var22, var17),
            new OOjo(var5, var22, var19),
            new OOjo(var5, var24, var7),
            new OOjo(var5, var26, var7),
            new OOjo(var5, var28, var7)
         };
         OOjo var31 = var30[0];
         double var32 = Double.MAX_VALUE;
         OOjo var34 = ((yY)var3.f_while[54]).m_this(1.0F);

         for (OOjo var38 : var30) {
            cg var39 = Source576f.m_super(var38);
            if (m_while(var0, var39, var2)) {
               double var40 = Math.abs(Source576f.m_super(var1.m_protected(), var39.m_protected()));
               double var42 = Math.abs(var1.m_super() - var39.m_super());
               double var44 = Math.max(0.0, var38.f_static - var26) * 3.8;
               double var46 = var40 * 0.86 + var42 * 4.2 + var44 + var34.m_interface(var38) * 0.01;
               if (var46 < var32) {
                  var31 = var38;
                  var32 = var46;
               }
            }
         }

         return var31;
      } else {
         return null;
      }
   }

   public void m_super(uy var1, ORn var2, float var3) {
      this.m_const();
      uy var8 = var1;
      Source7061.f_super[0] = var8;
      ((Source7061)((Source7061)this.f_super[0])).m_super(var3);
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ 5867125120063706754L;
   }

   public cg m_super(uy var1, ORn var2, boolean var3, float var4) {
      return var3 ? null : this.m_super(var1, var2, var3, var4, cW.m_while());
   }

   public cg m_super(uy var1, float var2) {
      uy var8 = var1;
      Source7061.f_super[0] = var8;
      cg var3 = cW.m_super();
      this.m_super(var3);
      return var3;
   }

   private void m_super(cg var1) {
      this.m_const();
      Integer var6 = Integer.MIN_VALUE;
      this.f_super[6] = var6;
      ((Source7052)((Source7052)this.f_super[1])).m_super();
      ((Source704e)((Source704e)this.f_super[2])).m_super();
      ((Source575a)((Source575a)this.f_super[3])).m_super(var1);
      ((Source5776)((Source5776)this.f_super[4])).m_super(var1);
      ((Source7064)((Source7064)this.f_super[5])).m_super();
      Source7061 var10000 = (Source7061)((Source7061)this.f_super[0]);
      Long var7 = System.currentTimeMillis();
      var10000.f_while[4] = var7;
   }

   public boolean m_while() {
      return true;
   }

   public static boolean m_while(ORn var0, cg var1, float var2) {
      uy var3 = (uy)Source7061.f_super[0];
      if ((yY)var3.f_while[54] != null && (OLm)var3.f_while[53] != null && var0 != null && var1 != null && !(var2 <= 0.0F)) {
         OOjo var4 = ((yY)var3.f_while[54]).m_this(1.0F);
         OOjo var5 = ((yY)var3.f_while[54]).m_long(var1.m_protected(), var1.m_super());
         OOjo var6 = var4.m_long(var5.m_super(var2));
         OOCI var7 = new OOCI(var4, var4).m_while(var5.m_super(var2)).m_super(1.0);
         OWw var8 = null;
         double var9 = var2 * var2;

         for (OWw var12 : ((OLm)var3.f_while[53]).m_while((yY)var3.f_while[54], var7, var0x -> !var0x.m_continue() && var0x.UT())) {
            OOCI var13 = var12 == var0 ? Source7057.m_try(var12) : Source7057.m_while(var12).m_super(Math.max(1.0E-4, var12.UK()));
            OOjo var14 = var13.m_try(var4) ? var4 : (OOjo)var13.m_while(var4, var6).orElse(null);
            if (var14 != null) {
               double var15 = var4.m_interface(var14);
               if (var8 == null || !(var15 >= var9)) {
                  var8 = var12;
                  var9 = var15;
               }
            }
         }

         OOCe var17 = ((OLm)var3.f_while[53]).m_super(new OOCr(var4, var6, OOCQ.COLLIDER, OOCN.NONE, (yY)var3.f_while[54]));
         int var18 = var17 != null && var17.m_static() == OOCh.BLOCK && var4.m_interface(var17.m_long()) <= var9 ? 1 : 0;
         return var18 == 0 && var8 == var0;
      } else {
         return false;
      }
   }

   public OOjo m_while(uy var1, ORn var2, float var3) {
      this.m_const();
      uy var12 = var1;
      Source7061.f_super[0] = var12;
      ((Source7061)((Source7061)this.f_super[0])).m_super(var3, false, false);
      if ((yY)var1.f_while[54] != null && var2 != null) {
         cg var4 = cW.m_while();
         boolean var5 = ((Source7061)((Source7061)this.f_super[0])).m_super(var2, var4);
         boolean var6 = ((Source7061)((Source7061)this.f_super[0])).m_super();
         boolean var7 = ((Source7070)((Source7061)((Source7061)this.f_super[0])).f_while[0]).m_super((Source7061)((Source7061)this.f_super[0]), var2);
         return ((Source7064)((Source7064)this.f_super[5])).m_super(Source7057.m_try(var2), var2, var5, var6, var7);
      } else {
         return var2 == null ? OOjo.f_super : var2.m_this(1.0F);
      }
   }

   public Source7067() {
      this.m_const();
      Source7061 var5 = new Source7061();
      this.f_super[0] = var5;
      Source7052 var6 = new Source7052();
      this.f_super[1] = var6;
      Source704e var7 = new Source704e();
      this.f_super[2] = var7;
      Source575a var8 = new Source575a();
      this.f_super[3] = var8;
      Source5776 var9 = new Source5776();
      this.f_super[4] = var9;
      Source7064 var10 = new Source7064();
      this.f_super[5] = var10;
      Integer var11 = Integer.MIN_VALUE;
      this.f_super[6] = var11;
   }

   static {
      ntfClinit();
   }

   public boolean m_static() {
      this.m_const();
      return ((Source5776)((Source5776)this.f_super[4])).m_super();
   }

   private void m_const() {
      if (this.f_super == null) {
         byte[] var1 = f_while;
         Object[] var2 = new Object[7];
         this.f_super = var2;
         Object[] var3 = this.f_super;
         byte[] var4 = f_while;
         boolean[] var5 = f_try;
         Integer var6 = 0;
         var3[6] = var6;
      }
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[66];
        short[] sArray2 = f_double = sArray;
        sArray2[0] = 0;
        sArray2[1] = 1;
        sArray2[2] = 2;
        sArray2[3] = 3;
        sArray2[4] = 4;
        sArray2[5] = 5;
        sArray2[6] = 6;
        sArray2[7] = 0;
        sArray2[8] = 0;
        sArray2[9] = 54;
        sArray2[10] = 0;
        sArray2[11] = 0;
        sArray2[12] = 0;
        sArray2[13] = 0;
        sArray2[14] = 0;
        sArray2[15] = 5;
        sArray2[16] = 0;
        sArray2[17] = 0;
        sArray2[18] = 54;
        sArray2[19] = 6;
        sArray2[20] = 6;
        sArray2[21] = 1;
        sArray2[22] = 2;
        sArray2[23] = 3;
        sArray2[24] = 4;
        sArray2[25] = 5;
        sArray2[26] = 0;
        sArray2[27] = 4;
        sArray2[28] = 0;
        sArray2[29] = 0;
        sArray2[30] = 0;
        sArray2[31] = 0;
        sArray2[32] = 52;
        sArray2[33] = 52;
        sArray2[34] = 1;
        sArray2[35] = 0;
        sArray2[36] = 2;
        sArray2[37] = 0;
        sArray2[38] = 3;
        sArray2[39] = 0;
        sArray2[40] = 4;
        sArray2[41] = 0;
        sArray2[42] = 0;
        sArray2[43] = 0;
        sArray2[44] = 0;
        sArray2[45] = 4;
        sArray2[46] = 6;
        sArray2[47] = 1;
        sArray2[48] = 2;
        sArray2[49] = 3;
        sArray2[50] = 4;
        sArray2[51] = 5;
        sArray2[52] = 0;
        sArray2[53] = 4;
        sArray2[54] = 0;
        sArray2[55] = 54;
        sArray2[56] = 53;
        sArray2[57] = 54;
        sArray2[58] = 54;
        sArray2[59] = 53;
        sArray2[60] = 54;
        sArray2[61] = 53;
        sArray2[62] = 54;
        sArray2[63] = 0;
        sArray2[64] = 54;
        sArray2[65] = 54;
        byte[] byArray = new byte[11];
        byte[] byArray2 = f_while = byArray;
        byArray2[0] = 2;
        byArray2[1] = 9;
        byArray2[2] = 2;
        byArray2[3] = 3;
        byArray2[4] = 4;
        byArray2[5] = 5;
        byArray2[6] = 6;
        byArray2[7] = 7;
        byArray2[8] = 8;
        byArray2[9] = 7;
        byArray2[10] = 6;
        int[] nArray = new int[2];
        int[] nArray2 = f_long = nArray;
        nArray2[0] = Integer.MIN_VALUE;
        nArray2[1] = Integer.MIN_VALUE;
        double[] dArray = new double[18];
        double[] dArray2 = f_static = dArray;
        dArray2[0] = 1.0;
        dArray2[1] = 1.0E-4;
        dArray2[2] = 0.5;
        dArray2[3] = 0.5;
        dArray2[4] = 0.015;
        dArray2[5] = 0.18;
        dArray2[6] = 0.015;
        dArray2[7] = 0.18;
        dArray2[8] = 0.28;
        dArray2[9] = 0.18;
        dArray2[10] = 0.38;
        dArray2[11] = 0.46;
        dArray2[12] = Double.MAX_VALUE;
        dArray2[13] = 0.0;
        dArray2[14] = 3.8;
        dArray2[15] = 0.86;
        dArray2[16] = 4.2;
        dArray2[17] = 0.01;
        float[] fArray = new float[4];
        float[] fArray2 = f_transient = fArray;
        fArray2[0] = 1.0f;
        fArray2[1] = 0.0f;
        fArray2[2] = 1.0f;
        fArray2[3] = 1.0f;
        boolean[] blArray = new boolean[28];
        boolean[] blArray2 = f_try = blArray;
        blArray2[0] = false;
        blArray2[1] = false;
        blArray2[2] = true;
        blArray2[3] = true;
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
        blArray2[14] = true;
        blArray2[15] = true;
        blArray2[16] = false;
        blArray2[17] = true;
        blArray2[18] = false;
        blArray2[19] = true;
        blArray2[20] = false;
        blArray2[21] = false;
        blArray2[22] = true;
        blArray2[23] = false;
        blArray2[24] = false;
        blArray2[25] = true;
        blArray2[26] = false;
        blArray2[27] = false;
    }
}
