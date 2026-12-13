package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;

import java.util.concurrent.ThreadLocalRandom;

public class Source5771 {
   private static float[] f_super;

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ 1903950225;
   }

   public static float randomRange(double var0, double var2) {
      return var2 <= var0 ? (float)var0 : (float)(var0 + (var2 - var0) * ThreadLocalRandom.current().nextDouble());
   }

   public static OOjo direction(float var0, float var1) {
      float var2 = var0 * (float) (Math.PI / 180.0);
      float var3 = -var1 * (float) (Math.PI / 180.0);
      float var4 = OOCJ.m_while(var3);
      float var5 = OOCJ.m_super(var3);
      float var6 = OOCJ.m_while(var2);
      float var7 = OOCJ.m_super(var2);
      return new OOjo(var5 * var6, -var7, var4 * var6);
   }

   private Source5771() {
   }

   static {
      ntfClinit();
   }

    private static /* synthetic */ void ntfClinit() {
        float[] fArray = new float[2];
        float[] fArray2 = f_super = fArray;
        fArray2[0] = (float)Math.PI / 180;
        fArray2[1] = (float)Math.PI / 180;
    }
}
