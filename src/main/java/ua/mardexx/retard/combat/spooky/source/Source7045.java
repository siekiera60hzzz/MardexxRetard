package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source7045 {
   private static float[] f_while;
   private static byte[] f_static;
   private static boolean[] f_try;
   private static long[] f_long;
   public Object[] f_super;
   private static short[] f_transient;
   private static double[] f_double;

   private void m_double() {
      Object[] var1 = this.f_super;
      if (var1 == null) {
         byte[] var2 = f_static;
         Object[] var3 = new Object[9];
         this.f_super = var3;
         Object[] var4 = this.f_super;
         boolean[] var5 = f_try;
         long[] var6 = f_long;
         Long var7 = 0L;
         var4[0] = var7;
         boolean[] var8 = f_try;
         long[] var9 = f_long;
         Long var10 = 0L;
         var4[1] = var10;
         byte[] var11 = f_static;
         long[] var12 = f_long;
         Long var13 = 0L;
         var4[2] = var13;
         byte[] var14 = f_static;
         float[] var15 = f_while;
         Float var16 = 0.0F;
         var4[3] = var16;
         byte[] var17 = f_static;
         float[] var18 = f_while;
         Float var19 = 0.0F;
         var4[4] = var19;
         byte[] var20 = f_static;
         float[] var21 = f_while;
         Float var22 = 0.0F;
         var4[5] = var22;
         byte[] var23 = f_static;
         float[] var24 = f_while;
         Float var25 = 0.0F;
         var4[6] = var25;
         byte[] var26 = f_static;
         float[] var27 = f_while;
         Float var28 = 0.0F;
         var4[7] = var28;
         byte[] var29 = f_static;
         boolean[] var30 = f_try;
         Boolean var31 = false;
         var4[8] = var31;
      }
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ 1588068993988583716L;
   }

   public void m_super() {
      Long var5 = 0L;
      this.f_super[0] = var5;
      Long var6 = 0L;
      this.f_super[1] = var6;
      Long var7 = 0L;
      this.f_super[2] = var7;
      Float var8 = 0.0F;
      this.f_super[3] = var8;
      Float var9 = 0.0F;
      this.f_super[4] = var9;
      Float var10 = 1.0F;
      this.f_super[5] = var10;
      Float var11 = 0.0F;
      this.f_super[6] = var11;
      Float var12 = 0.0F;
      this.f_super[7] = var12;
      Boolean var13 = false;
      this.f_super[8] = var13;
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ 486952273;
   }

   private boolean m_super(Source7061 var1, boolean var2, boolean var3) {
      return var2 || var3 || var1.m_while().m_super() > 530L;
   }

   public Source705a m_super(Source7061 var1, ORn var2, cg var3, cg var4, boolean var5, boolean var6, boolean var7, boolean var8) {
      long var9 = System.currentTimeMillis();
      if (this.m_super(var1, var6, var7)) {
         Boolean var22 = false;
         this.f_super[8] = var22;
      }

      if (var9 >= (Long)((Long)this.f_super[2])) {
         Boolean var23 = false;
         this.f_super[8] = var23;
      }

      if (!(Boolean)((Boolean)this.f_super[8]) && var9 >= (Long)((Long)this.f_super[0]) && this.m_while(var1, var2, var3, var4, var5, var6, var7, var8)) {
         this.m_while(var9);
      }

      if (!(Boolean)((Boolean)this.f_super[8])) {
         return Source705a.m_long();
      }

      float var11 = OOCJ.m_super((float)(var9 - (Long)((Long)this.f_super[1])) / (float)Math.max(1L, (Long)((Long)this.f_super[2]) - (Long)((Long)this.f_super[1])), 0.0F, 1.0F);
      float var12 = (float)Math.sin(var11 * Math.PI);
      float var13 = 1.0F + (float)Math.sin(var11 * Math.PI * 2.0 + ((Float)((Float)this.f_super[6])).floatValue()) * 0.18F;
      float var14 = OOCJ.m_super((float)Math.pow(var12, ((Float)((Float)this.f_super[5])).floatValue()) * var13, 0.0F, 1.0F);
      float var15 = (Float)((Float)this.f_super[3]) * var14;
      float var16 = (Float)((Float)this.f_super[4]) * var14
         + (float)Math.sin(var11 * Math.PI * 3.35F + ((Float)((Float)this.f_super[6])).floatValue()) * (Float)((Float)this.f_super[7]) * var14;
      int var17 = var14 > 0.18F ? 1 : 0;
      return new Source705a(true, var15, var16, (var17 != 0));
   }

   private boolean m_while(Source7061 var1, ORn var2, cg var3, cg var4, boolean var5, boolean var6, boolean var7, boolean var8) {
      if (var5 && !var6 && !var7 && !var8) {
         long var10 = var1.m_while().m_super();
         if (var10 >= 42L && var10 <= 500L) {
            float var12 = Math.abs(Source576f.m_super(var3.m_protected(), var4.m_protected()));
            float var13 = Math.abs(var4.m_super() - var3.m_super());
            if (!(var12 > 4.5F) && !(var13 > 2.35F)) {
               double var14 = ((yY)((uy)Source7061.f_super[0]).f_while[54]).m_this(1.0F).m_transient(Source7057.m_static(var2));
               if (var14 > var1.m_super(var2) + 0.9F) {
                  return false;
               }

               float var9 = var10 < 180L ? 0.055F : 0.09F;
               if (var12 < 1.7F && var13 < 0.65F) {
                  var9 += 0.025F;
               }

               return Math.random() < var9;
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

   private void m_while(long var1) {
      float var3 = Math.random() > 0.5 ? 1.0F : -1.0F;
      float var4 = Math.random() > 0.5 ? 1.0F : -1.0F;
      int var5 = Math.random() < 0.16 ? 1 : 0;
      Float var10 = var3 * Source5771.randomRange(var5 != 0 ? 0.72 : 0.32, var5 != 0 ? 1.45 : 0.92);
      this.f_super[4] = var10;
      Float var11 = var4 * Source5771.randomRange(0.12, var5 != 0 ? 0.82 : 0.48);
      this.f_super[3] = var11;
      Float var12 = Source5771.randomRange(0.82, var5 != 0 ? 1.32 : 1.12);
      this.f_super[5] = var12;
      Float var13 = Source5771.randomRange(0.0, Math.PI * 2);
      this.f_super[6] = var13;
      Float var14 = var3 * Source5771.randomRange(var5 != 0 ? 0.08 : 0.035, var5 != 0 ? 0.28 : 0.14);
      this.f_super[7] = var14;
      Long var15 = var1;
      this.f_super[1] = var15;
      Long var16 = var1 + (long)Source5771.randomRange(var5 != 0 ? 135.0 : 110.0, var5 != 0 ? 265.0 : 225.0);
      this.f_super[2] = var16;
      Long var17 = var1 + (long)Source5771.randomRange(var5 != 0 ? 720.0 : 560.0, var5 != 0 ? 1750.0 : 1350.0);
      this.f_super[0] = var17;
      Boolean var18 = true;
      this.f_super[8] = var18;
   }

   public Source7045() {
      this.m_double();
      Float var5 = 1.0F;
      this.f_super[5] = var5;
   }

   static {
      ntfClinit();
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[36];
        short[] sArray2 = f_transient = sArray;
        sArray2[0] = 5;
        sArray2[1] = 0;
        sArray2[2] = 1;
        sArray2[3] = 2;
        sArray2[4] = 3;
        sArray2[5] = 4;
        sArray2[6] = 5;
        sArray2[7] = 6;
        sArray2[8] = 7;
        sArray2[9] = 8;
        sArray2[10] = 8;
        sArray2[11] = 2;
        sArray2[12] = 8;
        sArray2[13] = 8;
        sArray2[14] = 0;
        sArray2[15] = 8;
        sArray2[16] = 1;
        sArray2[17] = 2;
        sArray2[18] = 1;
        sArray2[19] = 6;
        sArray2[20] = 5;
        sArray2[21] = 3;
        sArray2[22] = 4;
        sArray2[23] = 6;
        sArray2[24] = 7;
        sArray2[25] = 0;
        sArray2[26] = 54;
        sArray2[27] = 4;
        sArray2[28] = 3;
        sArray2[29] = 5;
        sArray2[30] = 6;
        sArray2[31] = 7;
        sArray2[32] = 1;
        sArray2[33] = 2;
        sArray2[34] = 0;
        sArray2[35] = 8;
        byte[] byArray = new byte[8];
        byte[] byArray2 = f_static = byArray;
        byArray2[0] = 9;
        byArray2[1] = 2;
        byArray2[2] = 3;
        byArray2[3] = 4;
        byArray2[4] = 5;
        byArray2[5] = 6;
        byArray2[6] = 7;
        byArray2[7] = 8;
        double[] dArray = new double[32];
        double[] dArray2 = f_double = dArray;
        dArray2[0] = Math.PI;
        dArray2[1] = Math.PI;
        dArray2[2] = 2.0;
        dArray2[3] = Math.PI;
        dArray2[4] = 3.35f;
        dArray2[5] = 0.5;
        dArray2[6] = 0.5;
        dArray2[7] = 0.16;
        dArray2[8] = 0.72;
        dArray2[9] = 0.32;
        dArray2[10] = 1.45;
        dArray2[11] = 0.92;
        dArray2[12] = 0.12;
        dArray2[13] = 0.82;
        dArray2[14] = 0.48;
        dArray2[15] = 0.82;
        dArray2[16] = 1.32;
        dArray2[17] = 1.12;
        dArray2[18] = 0.0;
        dArray2[19] = Math.PI * 2;
        dArray2[20] = 0.08;
        dArray2[21] = 0.035;
        dArray2[22] = 0.28;
        dArray2[23] = 0.14;
        dArray2[24] = 135.0;
        dArray2[25] = 110.0;
        dArray2[26] = 265.0;
        dArray2[27] = 225.0;
        dArray2[28] = 720.0;
        dArray2[29] = 560.0;
        dArray2[30] = 1750.0;
        dArray2[31] = 1350.0;
        float[] fArray = new float[31];
        float[] fArray2 = f_while = fArray;
        fArray2[0] = 1.0f;
        fArray2[1] = 0.0f;
        fArray2[2] = 0.0f;
        fArray2[3] = 1.0f;
        fArray2[4] = 0.0f;
        fArray2[5] = 0.0f;
        fArray2[6] = 0.0f;
        fArray2[7] = 1.0f;
        fArray2[8] = 1.0f;
        fArray2[9] = 0.18f;
        fArray2[10] = 0.0f;
        fArray2[11] = 1.0f;
        fArray2[12] = 0.18f;
        fArray2[13] = 4.5f;
        fArray2[14] = 2.35f;
        fArray2[15] = 1.0f;
        fArray2[16] = 0.9f;
        fArray2[17] = 0.055f;
        fArray2[18] = 0.09f;
        fArray2[19] = 1.7f;
        fArray2[20] = 0.65f;
        fArray2[21] = 0.025f;
        fArray2[22] = 1.0f;
        fArray2[23] = -1.0f;
        fArray2[24] = 1.0f;
        fArray2[25] = -1.0f;
        fArray2[26] = 0.0f;
        fArray2[27] = 0.0f;
        fArray2[28] = 0.0f;
        fArray2[29] = 0.0f;
        fArray2[30] = 0.0f;
        long[] lArray = new long[11];
        long[] lArray2 = f_long = lArray;
        lArray2[0] = 0L;
        lArray2[1] = 0L;
        lArray2[2] = 0L;
        lArray2[3] = 1L;
        lArray2[4] = 42L;
        lArray2[5] = 500L;
        lArray2[6] = 180L;
        lArray2[7] = 530L;
        lArray2[8] = 0L;
        lArray2[9] = 0L;
        lArray2[10] = 0L;
        boolean[] blArray = new boolean[20];
        boolean[] blArray2 = f_try = blArray;
        blArray2[0] = false;
        blArray2[1] = false;
        blArray2[2] = false;
        blArray2[3] = true;
        blArray2[4] = false;
        blArray2[5] = true;
        blArray2[6] = false;
        blArray2[7] = false;
        blArray2[8] = false;
        blArray2[9] = false;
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
    }
}
