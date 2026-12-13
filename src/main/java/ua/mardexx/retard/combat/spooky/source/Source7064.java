package ua.mardexx.retard.combat.spooky.source;
import ua.mardexx.retard.combat.spooky.bridge.SpookyApi.*;


public class Source7064 {
   private static boolean[] f_while;
   private static float[] f_static;
   private static byte[] f_try;
   private static short[] f_long;
   private static double[] f_transient;
   private static long[] f_double;
   public Object[] f_super;

   private void m_long() {
      Object[] var1 = this.f_super;
      if (var1 == null) {
         byte[] var2 = f_try;
         Object[] var3 = new Object[14];
         this.f_super = var3;
         Object[] var4 = this.f_super;
         boolean[] var5 = f_while;
         long[] var6 = f_double;
         Long var7 = 0L;
         var4[1] = var7;
         byte[] var8 = f_try;
         float[] var9 = f_static;
         Float var10 = 0.0F;
         var4[3] = var10;
         byte[] var11 = f_try;
         float[] var12 = f_static;
         Float var13 = 0.0F;
         var4[4] = var13;
         byte[] var14 = f_try;
         float[] var15 = f_static;
         Float var16 = 0.0F;
         var4[5] = var16;
         byte[] var17 = f_try;
         float[] var18 = f_static;
         Float var19 = 0.0F;
         var4[6] = var19;
         byte[] var20 = f_try;
         float[] var21 = f_static;
         Float var22 = 0.0F;
         var4[7] = var22;
         byte[] var23 = f_try;
         float[] var24 = f_static;
         Float var25 = 0.0F;
         var4[8] = var25;
         byte[] var26 = f_try;
         float[] var27 = f_static;
         Float var28 = 0.0F;
         var4[9] = var28;
         byte[] var29 = f_try;
         float[] var30 = f_static;
         Float var31 = 0.0F;
         var4[10] = var31;
         byte[] var32 = f_try;
         double[] var33 = f_transient;
         Double var34 = 0.0;
         var4[11] = var34;
         byte[] var35 = f_try;
         double[] var36 = f_transient;
         Double var37 = 0.0;
         var4[12] = var37;
         byte[] var38 = f_try;
         boolean[] var39 = f_while;
         Boolean var40 = false;
         var4[13] = var40;
      }
   }

   public OOjo m_super(OOCI var1, ORn var2, boolean var3, boolean var4, boolean var5) {
      long var6 = System.currentTimeMillis();
      boolean var8 = this.m_static(var1);
      if (var8) {
         Long var44 = 0L;
         this.f_super[1] = var44;
      }

      if (var6 >= (Long)((Long)this.f_super[1]) || !var3 || var8) {
         this.m_super(var6, var3, var4, var5);
      }

      OOjo var9 = var1.m_transient();
      OOjo var10 = var2.PI();
      OOjo var11 = ((yY)((uy)Source7061.f_super[0]).f_while[54]).PI();
      double var12 = var10.f_while - var11.f_while * 0.42;
      double var14 = var10.f_try - var11.f_try * 0.42;
      double var16 = Math.hypot(var12, var14);
      double var18 = ((yY)((uy)Source7061.f_super[0]).f_while[54]).m_this(1.0F).m_transient(var9);
      double var20 = var3 ? OOCJ.m_super(var18 * 0.18 + var16 * 2.4, 0.18, 1.25) : OOCJ.m_super(var18 * 0.46 + var16 * 5.8, 0.85, 5.2);
      OOjo var22 = this.m_while(var1);
      OOjo var23 = new OOjo(var9.f_while + var12 * var20, var9.f_static + var10.f_static * OOCJ.m_super(var20 * 0.42, 0.0, 1.45), var9.f_try + var14 * var20);
      var23 = Source7057.m_while(var2, var23);
      float var24 = var3 ? 0.014F : 0.046F;
      double var25 = var1.f_try - var1.f_super;
      double var27 = var1.f_transient - var1.f_static;
      double var29 = var1.f_long - var1.f_while;
      double var31 = Math.sin(var6 * 0.0105 + ((Float)((Float)this.f_super[9])).floatValue()) * var25 * var24;
      double var33 = Math.cos(var6 * 0.0073 + (Float)((Float)this.f_super[9]) * 0.73F) * var29 * var24 * 0.28;
      double var35 = Math.sin(var6 * 0.0121 + (Float)((Float)this.f_super[9]) * 1.31F) * var27 * var24;
      double var37 = var3 && !var8 ? (var4 && var5 ? 0.13 : 0.075) : (var4 && var5 ? 0.58 : 0.38);
      OOjo var39 = this.m_super(var22, var23, var37).m_static(var31, var33, var35);
      return this.m_super(var1, var39);
   }

   private Source7049 m_super(boolean var1, boolean var2, boolean var3) {
      float var4 = ((Source576a)((Source576a)this.f_super[0])).m_super(0.0F, 1.0F);
      if (var2 && var3) {
         if (var4 < 0.42F) {
            return (Source7049)Source7049.staticFieldsf14cf5a77b233909aead260dc506cb5d[1];
         } else {
            return var4 < 0.74F
               ? (Source7049)Source7049.staticFieldsf14cf5a77b233909aead260dc506cb5d[2]
               : (Source7049)Source7049.staticFieldsf14cf5a77b233909aead260dc506cb5d[3];
         }
      } else if (var1) {
         if (var4 < 0.38F) {
            return (Source7049)Source7049.staticFieldsf14cf5a77b233909aead260dc506cb5d[2];
         } else if (var4 < 0.76F) {
            return (Source7049)Source7049.staticFieldsf14cf5a77b233909aead260dc506cb5d[1];
         } else {
            return var4 < 0.91F
               ? (Source7049)Source7049.staticFieldsf14cf5a77b233909aead260dc506cb5d[0]
               : (Source7049)Source7049.staticFieldsf14cf5a77b233909aead260dc506cb5d[3];
         }
      } else if (var4 < 0.46F) {
         return (Source7049)Source7049.staticFieldsf14cf5a77b233909aead260dc506cb5d[1];
      } else if (var4 < 0.76F) {
         return (Source7049)Source7049.staticFieldsf14cf5a77b233909aead260dc506cb5d[2];
      } else {
         return var4 < 0.92F
            ? (Source7049)Source7049.staticFieldsf14cf5a77b233909aead260dc506cb5d[0]
            : (Source7049)Source7049.staticFieldsf14cf5a77b233909aead260dc506cb5d[3];
      }
   }

   private OOjo m_super(OOCI var1, OOjo var2) {
      double var3 = var1.f_long - var1.f_while;
      return new OOjo(
         OOCJ.m_super(var2.f_while, var1.f_super, var1.f_try),
         OOCJ.m_super(var2.f_static, var1.f_while + var3 * 0.46, var1.f_while + var3 * 0.92),
         OOCJ.m_super(var2.f_try, var1.f_static, var1.f_transient)
      );
   }

   private OOjo m_super(OOjo var1, OOjo var2, double var3) {
      return new OOjo(OOCJ.m_try(var3, var1.f_while, var2.f_while), OOCJ.m_try(var3, var1.f_static, var2.f_static), OOCJ.m_try(var3, var1.f_try, var2.f_try));
   }

   private OOjo m_super(OOCI var1, float var2, float var3, float var4) {
      return new OOjo(
         OOCJ.m_try(var2, var1.f_super, var1.f_try), OOCJ.m_try(var3, var1.f_while, var1.f_long), OOCJ.m_try(var4, var1.f_static, var1.f_transient)
      );
   }

   private void m_super(long param1, boolean param3, boolean param4, boolean param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index 1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.get(ArrayList.java:427)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitchOnEnumJ21(SwitchHelper.java:667)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplify(SwitchHelper.java:41)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:30)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:410)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 004: ldc_w 2
      // 007: nop
      // 008: nop
      // 009: aaload
      // 00a: checkcast ua/mardexx/retard/combat/spooky/source/Source7049
      // 00d: astore 6
      // 00f: aload 0
      // 010: aload 0
      // 011: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 014: ldc_w 3
      // 017: nop
      // 018: nop
      // 019: aaload
      // 01a: checkcast java/lang/Float
      // 01d: invokevirtual java/lang/Float.floatValue ()F
      // 020: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 023: astore 15
      // 025: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 028: ldc_w 6
      // 02b: nop
      // 02c: nop
      // 02d: aload 15
      // 02f: aastore
      // 030: aload 0
      // 031: aload 0
      // 032: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 035: ldc_w 4
      // 038: nop
      // 039: nop
      // 03a: aaload
      // 03b: checkcast java/lang/Float
      // 03e: invokevirtual java/lang/Float.floatValue ()F
      // 041: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 044: astore 16
      // 046: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 049: ldc_w 7
      // 04c: nop
      // 04d: nop
      // 04e: aload 16
      // 050: aastore
      // 051: aload 0
      // 052: aload 0
      // 053: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 056: ldc_w 5
      // 059: nop
      // 05a: nop
      // 05b: aaload
      // 05c: checkcast java/lang/Float
      // 05f: invokevirtual java/lang/Float.floatValue ()F
      // 062: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 065: astore 17
      // 067: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 06a: ldc_w 8
      // 06d: nop
      // 06e: nop
      // 06f: aload 17
      // 071: aastore
      // 072: aload 0
      // 073: aload 0
      // 074: iload 3
      // 075: iload 4
      // 077: iload 5
      // 079: invokevirtual ua/mardexx/retard/combat/spooky/source/Source7064.m_super (ZZZ)Lua/mardexx/retard/combat/spooky/source/Source7049;
      // 07c: astore 18
      // 07e: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 081: ldc_w 2
      // 084: nop
      // 085: nop
      // 086: aload 18
      // 088: aastore
      // 089: aload 0
      // 08a: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 08d: ldc_w 2
      // 090: nop
      // 091: nop
      // 092: aaload
      // 093: checkcast ua/mardexx/retard/combat/spooky/source/Source7049
      // 096: aload 6
      // 098: if_acmpne 0e6
      // 09b: aload 0
      // 09c: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 09f: ldc 0
      // 0a1: nop
      // 0a2: nop
      // 0a3: aaload
      // 0a4: checkcast ua/mardexx/retard/combat/spooky/source/Source576a
      // 0a7: iload 3
      // 0a8: ifeq 0b2
      // 0ab: ldc 0.62
      // 0ad: nop
      // 0ae: nop
      // 0af: goto 0b6
      // 0b2: ldc 0.44
      // 0b4: nop
      // 0b5: nop
      // 0b6: invokevirtual ua/mardexx/retard/combat/spooky/source/Source576a.m_super (F)Z
      // 0b9: ifeq 0e6
      // 0bc: aload 0
      // 0bd: aload 0
      // 0be: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 0c1: ldc_w 2
      // 0c4: nop
      // 0c5: nop
      // 0c6: aaload
      // 0c7: checkcast ua/mardexx/retard/combat/spooky/source/Source7049
      // 0ca: aload 0
      // 0cb: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 0ce: ldc 0
      // 0d0: nop
      // 0d1: nop
      // 0d2: aaload
      // 0d3: checkcast ua/mardexx/retard/combat/spooky/source/Source576a
      // 0d6: invokevirtual ua/mardexx/retard/combat/spooky/source/Source7049.m_super (Lua/mardexx/retard/combat/spooky/source/Source576a;)Lua/mardexx/retard/combat/spooky/source/Source7049;
      // 0d9: astore 19
      // 0db: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 0de: ldc_w 2
      // 0e1: nop
      // 0e2: nop
      // 0e3: aload 19
      // 0e5: aastore
      // 0e6: aload 0
      // 0e7: aload 0
      // 0e8: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 0eb: ldc 0
      // 0ed: nop
      // 0ee: nop
      // 0ef: aaload
      // 0f0: checkcast ua/mardexx/retard/combat/spooky/source/Source576a
      // 0f3: ldc 0.55
      // 0f5: nop
      // 0f6: nop
      // 0f7: invokevirtual ua/mardexx/retard/combat/spooky/source/Source576a.m_super (F)Z
      // 0fa: ifeq 111
      // 0fd: aload 0
      // 0fe: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 101: ldc_w 10
      // 104: nop
      // 105: nop
      // 106: aaload
      // 107: checkcast java/lang/Float
      // 10a: invokevirtual java/lang/Float.floatValue ()F
      // 10d: fneg
      // 10e: goto 121
      // 111: aload 0
      // 112: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 115: ldc 0
      // 117: nop
      // 118: nop
      // 119: aaload
      // 11a: checkcast ua/mardexx/retard/combat/spooky/source/Source576a
      // 11d: invokevirtual ua/mardexx/retard/combat/spooky/source/Source576a.m_while ()I
      // 120: i2f
      // 121: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 124: astore 20
      // 126: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 129: ldc_w 10
      // 12c: nop
      // 12d: nop
      // 12e: aload 20
      // 130: aastore
      // 131: aload 0
      // 132: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 135: ldc_w 2
      // 138: nop
      // 139: nop
      // 13a: aaload
      // 13b: checkcast ua/mardexx/retard/combat/spooky/source/Source7049
      // 13e: invokevirtual ua/mardexx/retard/combat/spooky/source/Source7049.ordinal ()I
      // 141: tableswitch 525 0 3 370 525 186 31
      // 160: aload 0
      // 161: ldc 0.5
      // 163: nop
      // 164: nop
      // 165: aload 0
      // 166: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 169: ldc 0
      // 16b: nop
      // 16c: nop
      // 16d: aaload
      // 16e: checkcast ua/mardexx/retard/combat/spooky/source/Source576a
      // 171: ldc -0.13
      // 173: nop
      // 174: nop
      // 175: ldc 0.13
      // 177: nop
      // 178: nop
      // 179: invokevirtual ua/mardexx/retard/combat/spooky/source/Source576a.m_while (FF)F
      // 17c: fadd
      // 17d: ldc 0.34
      // 17f: nop
      // 180: nop
      // 181: ldc 0.66
      // 183: nop
      // 184: nop
      // 185: invokestatic game/runtime/OOCJ.m_super (FFF)F
      // 188: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 18b: astore 21
      // 18d: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 190: ldc_w 3
      // 193: nop
      // 194: nop
      // 195: aload 21
      // 197: aastore
      // 198: aload 0
      // 199: aload 0
      // 19a: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 19d: ldc 0
      // 19f: nop
      // 1a0: nop
      // 1a1: aaload
      // 1a2: checkcast ua/mardexx/retard/combat/spooky/source/Source576a
      // 1a5: ldc 0.78
      // 1a7: nop
      // 1a8: nop
      // 1a9: ldc 0.91
      // 1ab: nop
      // 1ac: nop
      // 1ad: invokevirtual ua/mardexx/retard/combat/spooky/source/Source576a.m_while (FF)F
      // 1b0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1b3: astore 22
      // 1b5: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 1b8: ldc_w 4
      // 1bb: nop
      // 1bc: nop
      // 1bd: aload 22
      // 1bf: aastore
      // 1c0: aload 0
      // 1c1: ldc 0.5
      // 1c3: nop
      // 1c4: nop
      // 1c5: aload 0
      // 1c6: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 1c9: ldc 0
      // 1cb: nop
      // 1cc: nop
      // 1cd: aaload
      // 1ce: checkcast ua/mardexx/retard/combat/spooky/source/Source576a
      // 1d1: ldc -0.11
      // 1d3: nop
      // 1d4: nop
      // 1d5: ldc 0.11
      // 1d7: nop
      // 1d8: nop
      // 1d9: invokevirtual ua/mardexx/retard/combat/spooky/source/Source576a.m_while (FF)F
      // 1dc: fadd
      // 1dd: ldc 0.34
      // 1df: nop
      // 1e0: nop
      // 1e1: ldc 0.66
      // 1e3: nop
      // 1e4: nop
      // 1e5: invokestatic game/runtime/OOCJ.m_super (FFF)F
      // 1e8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1eb: astore 23
      // 1ed: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 1f0: ldc_w 5
      // 1f3: nop
      // 1f4: nop
      // 1f5: aload 23
      // 1f7: aastore
      // 1f8: goto 3f7
      // 1fb: aload 0
      // 1fc: ldc 0.5
      // 1fe: nop
      // 1ff: nop
      // 200: aload 0
      // 201: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 204: ldc_w 10
      // 207: nop
      // 208: nop
      // 209: aaload
      // 20a: checkcast java/lang/Float
      // 20d: invokevirtual java/lang/Float.floatValue ()F
      // 210: aload 0
      // 211: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 214: ldc 0
      // 216: nop
      // 217: nop
      // 218: aaload
      // 219: checkcast ua/mardexx/retard/combat/spooky/source/Source576a
      // 21c: ldc 0.17
      // 21e: nop
      // 21f: nop
      // 220: ldc 0.32
      // 222: nop
      // 223: nop
      // 224: invokevirtual ua/mardexx/retard/combat/spooky/source/Source576a.m_while (FF)F
      // 227: fmul
      // 228: fadd
      // 229: ldc 0.18
      // 22b: nop
      // 22c: nop
      // 22d: ldc 0.82
      // 22f: nop
      // 230: nop
      // 231: invokestatic game/runtime/OOCJ.m_super (FFF)F
      // 234: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 237: astore 24
      // 239: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 23c: ldc_w 3
      // 23f: nop
      // 240: nop
      // 241: aload 24
      // 243: aastore
      // 244: aload 0
      // 245: aload 0
      // 246: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 249: ldc 0
      // 24b: nop
      // 24c: nop
      // 24d: aaload
      // 24e: checkcast ua/mardexx/retard/combat/spooky/source/Source576a
      // 251: ldc 0.62
      // 253: nop
      // 254: nop
      // 255: iload 4
      // 257: ifeq 261
      // 25a: ldc 0.82
      // 25c: nop
      // 25d: nop
      // 25e: goto 265
      // 261: ldc 0.78
      // 263: nop
      // 264: nop
      // 265: invokevirtual ua/mardexx/retard/combat/spooky/source/Source576a.m_while (FF)F
      // 268: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 26b: astore 25
      // 26d: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 270: ldc_w 4
      // 273: nop
      // 274: nop
      // 275: aload 25
      // 277: aastore
      // 278: aload 0
      // 279: ldc 0.5
      // 27b: nop
      // 27c: nop
      // 27d: aload 0
      // 27e: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 281: ldc 0
      // 283: nop
      // 284: nop
      // 285: aaload
      // 286: checkcast ua/mardexx/retard/combat/spooky/source/Source576a
      // 289: ldc -0.2
      // 28b: nop
      // 28c: nop
      // 28d: ldc 0.2
      // 28f: nop
      // 290: nop
      // 291: invokevirtual ua/mardexx/retard/combat/spooky/source/Source576a.m_while (FF)F
      // 294: fadd
      // 295: ldc 0.22
      // 297: nop
      // 298: nop
      // 299: ldc 0.78
      // 29b: nop
      // 29c: nop
      // 29d: invokestatic game/runtime/OOCJ.m_super (FFF)F
      // 2a0: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2a3: astore 26
      // 2a5: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 2a8: ldc_w 5
      // 2ab: nop
      // 2ac: nop
      // 2ad: aload 26
      // 2af: aastore
      // 2b0: goto 3f7
      // 2b3: aload 0
      // 2b4: ldc 0.5
      // 2b6: nop
      // 2b7: nop
      // 2b8: aload 0
      // 2b9: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 2bc: ldc 0
      // 2be: nop
      // 2bf: nop
      // 2c0: aaload
      // 2c1: checkcast ua/mardexx/retard/combat/spooky/source/Source576a
      // 2c4: ldc -0.22
      // 2c6: nop
      // 2c7: nop
      // 2c8: ldc 0.22
      // 2ca: nop
      // 2cb: nop
      // 2cc: invokevirtual ua/mardexx/retard/combat/spooky/source/Source576a.m_while (FF)F
      // 2cf: fadd
      // 2d0: ldc 0.24
      // 2d2: nop
      // 2d3: nop
      // 2d4: ldc 0.76
      // 2d6: nop
      // 2d7: nop
      // 2d8: invokestatic game/runtime/OOCJ.m_super (FFF)F
      // 2db: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 2de: astore 27
      // 2e0: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 2e3: ldc_w 3
      // 2e6: nop
      // 2e7: nop
      // 2e8: aload 27
      // 2ea: aastore
      // 2eb: aload 0
      // 2ec: aload 0
      // 2ed: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 2f0: ldc 0
      // 2f2: nop
      // 2f3: nop
      // 2f4: aaload
      // 2f5: checkcast ua/mardexx/retard/combat/spooky/source/Source576a
      // 2f8: ldc 0.56
      // 2fa: nop
      // 2fb: nop
      // 2fc: ldc 0.69
      // 2fe: nop
      // 2ff: nop
      // 300: invokevirtual ua/mardexx/retard/combat/spooky/source/Source576a.m_while (FF)F
      // 303: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 306: astore 28
      // 308: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 30b: ldc_w 4
      // 30e: nop
      // 30f: nop
      // 310: aload 28
      // 312: aastore
      // 313: aload 0
      // 314: ldc 0.5
      // 316: nop
      // 317: nop
      // 318: aload 0
      // 319: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 31c: ldc 0
      // 31e: nop
      // 31f: nop
      // 320: aaload
      // 321: checkcast ua/mardexx/retard/combat/spooky/source/Source576a
      // 324: ldc -0.22
      // 326: nop
      // 327: nop
      // 328: ldc 0.22
      // 32a: nop
      // 32b: nop
      // 32c: invokevirtual ua/mardexx/retard/combat/spooky/source/Source576a.m_while (FF)F
      // 32f: fadd
      // 330: ldc 0.24
      // 332: nop
      // 333: nop
      // 334: ldc 0.76
      // 336: nop
      // 337: nop
      // 338: invokestatic game/runtime/OOCJ.m_super (FFF)F
      // 33b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 33e: astore 29
      // 340: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 343: ldc_w 5
      // 346: nop
      // 347: nop
      // 348: aload 29
      // 34a: aastore
      // 34b: goto 3f7
      // 34e: aload 0
      // 34f: ldc 0.5
      // 351: nop
      // 352: nop
      // 353: aload 0
      // 354: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 357: ldc 0
      // 359: nop
      // 35a: nop
      // 35b: aaload
      // 35c: checkcast ua/mardexx/retard/combat/spooky/source/Source576a
      // 35f: ldc -0.19
      // 361: nop
      // 362: nop
      // 363: ldc 0.19
      // 365: nop
      // 366: nop
      // 367: invokevirtual ua/mardexx/retard/combat/spooky/source/Source576a.m_while (FF)F
      // 36a: fadd
      // 36b: ldc 0.26
      // 36d: nop
      // 36e: nop
      // 36f: ldc 0.74
      // 371: nop
      // 372: nop
      // 373: invokestatic game/runtime/OOCJ.m_super (FFF)F
      // 376: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 379: astore 30
      // 37b: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 37e: ldc_w 3
      // 381: nop
      // 382: nop
      // 383: aload 30
      // 385: aastore
      // 386: aload 0
      // 387: aload 0
      // 388: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 38b: ldc 0
      // 38d: nop
      // 38e: nop
      // 38f: aaload
      // 390: checkcast ua/mardexx/retard/combat/spooky/source/Source576a
      // 393: ldc 0.66
      // 395: nop
      // 396: nop
      // 397: iload 4
      // 399: ifeq 3a8
      // 39c: iload 5
      // 39e: ifeq 3a8
      // 3a1: ldc 0.86
      // 3a3: nop
      // 3a4: nop
      // 3a5: goto 3ac
      // 3a8: ldc 0.82
      // 3aa: nop
      // 3ab: nop
      // 3ac: invokevirtual ua/mardexx/retard/combat/spooky/source/Source576a.m_while (FF)F
      // 3af: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3b2: astore 31
      // 3b4: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 3b7: ldc_w 4
      // 3ba: nop
      // 3bb: nop
      // 3bc: aload 31
      // 3be: aastore
      // 3bf: aload 0
      // 3c0: ldc 0.5
      // 3c2: nop
      // 3c3: nop
      // 3c4: aload 0
      // 3c5: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 3c8: ldc 0
      // 3ca: nop
      // 3cb: nop
      // 3cc: aaload
      // 3cd: checkcast ua/mardexx/retard/combat/spooky/source/Source576a
      // 3d0: ldc -0.2
      // 3d2: nop
      // 3d3: nop
      // 3d4: ldc 0.2
      // 3d6: nop
      // 3d7: nop
      // 3d8: invokevirtual ua/mardexx/retard/combat/spooky/source/Source576a.m_while (FF)F
      // 3db: fadd
      // 3dc: ldc 0.24
      // 3de: nop
      // 3df: nop
      // 3e0: ldc 0.76
      // 3e2: nop
      // 3e3: nop
      // 3e4: invokestatic game/runtime/OOCJ.m_super (FFF)F
      // 3e7: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3ea: astore 32
      // 3ec: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 3ef: ldc_w 5
      // 3f2: nop
      // 3f3: nop
      // 3f4: aload 32
      // 3f6: aastore
      // 3f7: iload 3
      // 3f8: ifeq 4a3
      // 3fb: aload 0
      // 3fc: ldc 0.46
      // 3fe: nop
      // 3ff: nop
      // 400: aload 0
      // 401: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 404: ldc_w 6
      // 407: nop
      // 408: nop
      // 409: aaload
      // 40a: checkcast java/lang/Float
      // 40d: invokevirtual java/lang/Float.floatValue ()F
      // 410: aload 0
      // 411: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 414: ldc_w 3
      // 417: nop
      // 418: nop
      // 419: aaload
      // 41a: checkcast java/lang/Float
      // 41d: invokevirtual java/lang/Float.floatValue ()F
      // 420: invokestatic game/runtime/OOCJ.m_const (FFF)F
      // 423: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 426: astore 33
      // 428: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 42b: ldc_w 3
      // 42e: nop
      // 42f: nop
      // 430: aload 33
      // 432: aastore
      // 433: aload 0
      // 434: ldc 0.58
      // 436: nop
      // 437: nop
      // 438: aload 0
      // 439: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 43c: ldc_w 7
      // 43f: nop
      // 440: nop
      // 441: aaload
      // 442: checkcast java/lang/Float
      // 445: invokevirtual java/lang/Float.floatValue ()F
      // 448: aload 0
      // 449: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 44c: ldc_w 4
      // 44f: nop
      // 450: nop
      // 451: aaload
      // 452: checkcast java/lang/Float
      // 455: invokevirtual java/lang/Float.floatValue ()F
      // 458: invokestatic game/runtime/OOCJ.m_const (FFF)F
      // 45b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 45e: astore 34
      // 460: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 463: ldc_w 4
      // 466: nop
      // 467: nop
      // 468: aload 34
      // 46a: aastore
      // 46b: aload 0
      // 46c: ldc 0.46
      // 46e: nop
      // 46f: nop
      // 470: aload 0
      // 471: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 474: ldc_w 8
      // 477: nop
      // 478: nop
      // 479: aaload
      // 47a: checkcast java/lang/Float
      // 47d: invokevirtual java/lang/Float.floatValue ()F
      // 480: aload 0
      // 481: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 484: ldc_w 5
      // 487: nop
      // 488: nop
      // 489: aaload
      // 48a: checkcast java/lang/Float
      // 48d: invokevirtual java/lang/Float.floatValue ()F
      // 490: invokestatic game/runtime/OOCJ.m_const (FFF)F
      // 493: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 496: astore 35
      // 498: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 49b: ldc_w 5
      // 49e: nop
      // 49f: nop
      // 4a0: aload 35
      // 4a2: aastore
      // 4a3: aload 0
      // 4a4: ldc2_w 0.0
      // 4a7: nop
      // 4a8: nop
      // 4a9: ldc2_w 6.283185307179586
      // 4ac: nop
      // 4ad: nop
      // 4ae: invokestatic ua/mardexx/retard/combat/spooky/source/Source5771.randomRange (DD)F
      // 4b1: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 4b4: astore 36
      // 4b6: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 4b9: ldc 9
      // 4bb: nop
      // 4bc: nop
      // 4bd: aload 36
      // 4bf: aastore
      // 4c0: iload 3
      // 4c1: ifeq 4d9
      // 4c4: iload 4
      // 4c6: ifeq 4d1
      // 4c9: ldc2_w 64.0
      // 4cc: nop
      // 4cd: nop
      // 4ce: goto 4de
      // 4d1: ldc2_w 82.0
      // 4d4: nop
      // 4d5: nop
      // 4d6: goto 4de
      // 4d9: ldc2_w 58.0
      // 4dc: nop
      // 4dd: nop
      // 4de: d2l
      // 4df: lstore 7
      // 4e1: iload 3
      // 4e2: ifeq 4fa
      // 4e5: iload 4
      // 4e7: ifeq 4f2
      // 4ea: ldc2_w 145.0
      // 4ed: nop
      // 4ee: nop
      // 4ef: goto 4ff
      // 4f2: ldc2_w 205.0
      // 4f5: nop
      // 4f6: nop
      // 4f7: goto 4ff
      // 4fa: ldc2_w 165.0
      // 4fd: nop
      // 4fe: nop
      // 4ff: d2l
      // 500: lstore 9
      // 502: aload 0
      // 503: lload 1
      // 504: aload 0
      // 505: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 508: ldc 0
      // 50a: nop
      // 50b: nop
      // 50c: aaload
      // 50d: checkcast ua/mardexx/retard/combat/spooky/source/Source576a
      // 510: lload 7
      // 512: l2f
      // 513: lload 9
      // 515: l2f
      // 516: invokevirtual ua/mardexx/retard/combat/spooky/source/Source576a.m_while (FF)F
      // 519: f2l
      // 51a: ladd
      // 51b: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 51e: astore 37
      // 520: getfield ua/mardexx/retard/combat/spooky/source/Source7064.f_super [Ljava/lang/Object;
      // 523: ldc 1
      // 525: nop
      // 526: nop
      // 527: aload 37
      // 529: aastore
      // 52a: return
   }

   private static long m_super(long var0) {
      return (var0 << 32 | var0 >>> 32) ^ -9081259548007494698L;
   }

   public OOjo m_super(OOCI var1) {
      return this.m_super(
         var1,
         1.0F - (Float)((Float)this.f_super[3]),
         OOCJ.m_super((Float)((Float)this.f_super[4]) + ((Source576a)((Source576a)this.f_super[0])).m_super(-0.08F, 0.08F), 0.5F, 0.9F),
         (Float)((Float)this.f_super[5])
      );
   }

   public void m_super() {
      Long var5 = 0L;
      this.f_super[1] = var5;
      Source7049 var6 = (Source7049)Source7049.staticFieldsf14cf5a77b233909aead260dc506cb5d[1];
      this.f_super[2] = var6;
      Float var7 = 0.5F;
      this.f_super[3] = var7;
      Float var8 = 0.68F;
      this.f_super[4] = var8;
      Float var9 = 0.5F;
      this.f_super[5] = var9;
      Float var10 = 0.5F;
      this.f_super[6] = var10;
      Float var11 = 0.68F;
      this.f_super[7] = var11;
      Float var12 = 0.5F;
      this.f_super[8] = var12;
      Float var13 = Source5771.randomRange(0.0, Math.PI * 2);
      this.f_super[9] = var13;
      Float var14 = 1.0F;
      this.f_super[10] = var14;
      Double var15 = 0.0;
      this.f_super[11] = var15;
      Double var16 = 0.0;
      this.f_super[12] = var16;
      Boolean var17 = false;
      this.f_super[13] = var17;
      ((Source576a)((Source576a)this.f_super[0])).m_super();
   }

   private static int m_super(int var0) {
      return (var0 << 16 | var0 >>> 16) ^ -220366396;
   }

   public OOjo m_while(OOCI var1) {
      return this.m_super(var1, (Float)((Float)this.f_super[3]), (Float)((Float)this.f_super[4]), (Float)((Float)this.f_super[5]));
   }

   public Source7064() {
      this.m_long();
      Source576a var5 = new Source576a();
      this.f_super[0] = var5;
      Source7049 var6 = (Source7049)Source7049.staticFieldsf14cf5a77b233909aead260dc506cb5d[1];
      this.f_super[2] = var6;
      Float var7 = 0.5F;
      this.f_super[3] = var7;
      Float var8 = 0.68F;
      this.f_super[4] = var8;
      Float var9 = 0.5F;
      this.f_super[5] = var9;
      Float var10 = 0.5F;
      this.f_super[6] = var10;
      Float var11 = 0.68F;
      this.f_super[7] = var11;
      Float var12 = 0.5F;
      this.f_super[8] = var12;
      Float var13 = Source5771.randomRange(0.0, Math.PI * 2);
      this.f_super[9] = var13;
      Float var14 = 1.0F;
      this.f_super[10] = var14;
   }

   static {
      ntfClinit();
   }

   private boolean m_static(OOCI var1) {
      OOjo var2 = var1.m_transient();
      double var3 = ((yY)((uy)Source7061.f_super[0]).f_while[54]).UC() - var2.f_while;
      double var5 = ((yY)((uy)Source7061.f_super[0]).f_while[54]).Pq() - var2.f_try;
      if (!(Boolean)((Boolean)this.f_super[13])) {
         Double var23 = var3;
         this.f_super[11] = var23;
         Double var24 = var5;
         this.f_super[12] = var24;
         Boolean var25 = true;
         this.f_super[13] = var25;
         return false;
      } else {
         double var7 = (Double)((Double)this.f_super[11]) * var3 + (Double)((Double)this.f_super[12]) * var5;
         double var9 = (Double)((Double)this.f_super[11]) * var5 - (Double)((Double)this.f_super[12]) * var3;
         double var11 = var3 - (Double)((Double)this.f_super[11]);
         double var13 = var5 - (Double)((Double)this.f_super[12]);
         double var15 = Math.hypot(var11, var13);
         int var17 = var7 <= 0.0 && var15 > 0.12 ? 1 : 0;
         int var18 = Math.abs(var9) > 0.32 && var15 > 0.2 ? 1 : 0;
         Double var26 = var3;
         this.f_super[11] = var26;
         Double var27 = var5;
         this.f_super[12] = var27;
         return var17 != 0 || var18 != 0;
      }
   }

    private static /* synthetic */ void ntfClinit() {
        short[] sArray = new short[125];
        short[] sArray2 = f_long = sArray;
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
        sArray2[11] = 1;
        sArray2[12] = 1;
        sArray2[13] = 2;
        sArray2[14] = 3;
        sArray2[15] = 4;
        sArray2[16] = 5;
        sArray2[17] = 6;
        sArray2[18] = 7;
        sArray2[19] = 8;
        sArray2[20] = 9;
        sArray2[21] = 10;
        sArray2[22] = 11;
        sArray2[23] = 12;
        sArray2[24] = 13;
        sArray2[25] = 0;
        sArray2[26] = 1;
        sArray2[27] = 1;
        sArray2[28] = 0;
        sArray2[29] = 54;
        sArray2[30] = 0;
        sArray2[31] = 54;
        sArray2[32] = 9;
        sArray2[33] = 9;
        sArray2[34] = 9;
        sArray2[35] = 3;
        sArray2[36] = 4;
        sArray2[37] = 5;
        sArray2[38] = 3;
        sArray2[39] = 4;
        sArray2[40] = 0;
        sArray2[41] = 5;
        sArray2[42] = 2;
        sArray2[43] = 3;
        sArray2[44] = 6;
        sArray2[45] = 4;
        sArray2[46] = 7;
        sArray2[47] = 5;
        sArray2[48] = 8;
        sArray2[49] = 2;
        sArray2[50] = 2;
        sArray2[51] = 0;
        sArray2[52] = 2;
        sArray2[53] = 0;
        sArray2[54] = 2;
        sArray2[55] = 0;
        sArray2[56] = 10;
        sArray2[57] = 0;
        sArray2[58] = 10;
        sArray2[59] = 2;
        sArray2[60] = 0;
        sArray2[61] = 3;
        sArray2[62] = 0;
        sArray2[63] = 4;
        sArray2[64] = 0;
        sArray2[65] = 5;
        sArray2[66] = 10;
        sArray2[67] = 0;
        sArray2[68] = 3;
        sArray2[69] = 0;
        sArray2[70] = 4;
        sArray2[71] = 0;
        sArray2[72] = 5;
        sArray2[73] = 0;
        sArray2[74] = 3;
        sArray2[75] = 0;
        sArray2[76] = 4;
        sArray2[77] = 0;
        sArray2[78] = 5;
        sArray2[79] = 0;
        sArray2[80] = 3;
        sArray2[81] = 0;
        sArray2[82] = 4;
        sArray2[83] = 0;
        sArray2[84] = 5;
        sArray2[85] = 6;
        sArray2[86] = 3;
        sArray2[87] = 3;
        sArray2[88] = 7;
        sArray2[89] = 4;
        sArray2[90] = 4;
        sArray2[91] = 8;
        sArray2[92] = 5;
        sArray2[93] = 5;
        sArray2[94] = 9;
        sArray2[95] = 0;
        sArray2[96] = 1;
        sArray2[97] = 0;
        sArray2[98] = 54;
        sArray2[99] = 0;
        sArray2[100] = 54;
        sArray2[101] = 13;
        sArray2[102] = 11;
        sArray2[103] = 12;
        sArray2[104] = 13;
        sArray2[105] = 11;
        sArray2[106] = 12;
        sArray2[107] = 11;
        sArray2[108] = 12;
        sArray2[109] = 11;
        sArray2[110] = 12;
        sArray2[111] = 11;
        sArray2[112] = 12;
        sArray2[113] = 0;
        sArray2[114] = 1;
        sArray2[115] = 2;
        sArray2[116] = 3;
        sArray2[117] = 2;
        sArray2[118] = 1;
        sArray2[119] = 0;
        sArray2[120] = 3;
        sArray2[121] = 1;
        sArray2[122] = 2;
        sArray2[123] = 0;
        sArray2[124] = 3;
        byte[] byArray = new byte[12];
        byte[] byArray2 = f_try = byArray;
        byArray2[0] = 14;
        byArray2[1] = 3;
        byArray2[2] = 4;
        byArray2[3] = 5;
        byArray2[4] = 6;
        byArray2[5] = 7;
        byArray2[6] = 8;
        byArray2[7] = 9;
        byArray2[8] = 10;
        byArray2[9] = 11;
        byArray2[10] = 12;
        byArray2[11] = 13;
        double[] dArray = new double[43];
        double[] dArray2 = f_transient = dArray;
        dArray2[0] = 0.0;
        dArray2[1] = Math.PI * 2;
        dArray2[2] = 0.0;
        dArray2[3] = Math.PI * 2;
        dArray2[4] = 0.0;
        dArray2[5] = 0.0;
        dArray2[6] = 0.42;
        dArray2[7] = 0.42;
        dArray2[8] = 0.18;
        dArray2[9] = 2.4;
        dArray2[10] = 0.18;
        dArray2[11] = 1.25;
        dArray2[12] = 0.46;
        dArray2[13] = 5.8;
        dArray2[14] = 0.85;
        dArray2[15] = 5.2;
        dArray2[16] = 0.42;
        dArray2[17] = 0.0;
        dArray2[18] = 1.45;
        dArray2[19] = 0.0105;
        dArray2[20] = 0.0073;
        dArray2[21] = 0.28;
        dArray2[22] = 0.0121;
        dArray2[23] = 0.13;
        dArray2[24] = 0.075;
        dArray2[25] = 0.58;
        dArray2[26] = 0.38;
        dArray2[27] = 0.0;
        dArray2[28] = Math.PI * 2;
        dArray2[29] = 64.0;
        dArray2[30] = 82.0;
        dArray2[31] = 58.0;
        dArray2[32] = 145.0;
        dArray2[33] = 205.0;
        dArray2[34] = 165.0;
        dArray2[35] = 0.0;
        dArray2[36] = 0.12;
        dArray2[37] = 0.32;
        dArray2[38] = 0.2;
        dArray2[39] = 0.46;
        dArray2[40] = 0.92;
        dArray2[41] = 0.0;
        dArray2[42] = 0.0;
        float[] fArray = new float[98];
        float[] fArray2 = f_static = fArray;
        fArray2[0] = 0.5f;
        fArray2[1] = 0.68f;
        fArray2[2] = 0.5f;
        fArray2[3] = 0.5f;
        fArray2[4] = 0.68f;
        fArray2[5] = 0.5f;
        fArray2[6] = 1.0f;
        fArray2[7] = 0.5f;
        fArray2[8] = 0.68f;
        fArray2[9] = 0.5f;
        fArray2[10] = 0.5f;
        fArray2[11] = 0.68f;
        fArray2[12] = 0.5f;
        fArray2[13] = 1.0f;
        fArray2[14] = 1.0f;
        fArray2[15] = 0.014f;
        fArray2[16] = 0.046f;
        fArray2[17] = 0.73f;
        fArray2[18] = 1.31f;
        fArray2[19] = 1.0f;
        fArray2[20] = -0.08f;
        fArray2[21] = 0.08f;
        fArray2[22] = 0.5f;
        fArray2[23] = 0.9f;
        fArray2[24] = 0.62f;
        fArray2[25] = 0.44f;
        fArray2[26] = 0.55f;
        fArray2[27] = 0.5f;
        fArray2[28] = -0.13f;
        fArray2[29] = 0.13f;
        fArray2[30] = 0.34f;
        fArray2[31] = 0.66f;
        fArray2[32] = 0.78f;
        fArray2[33] = 0.91f;
        fArray2[34] = 0.5f;
        fArray2[35] = -0.11f;
        fArray2[36] = 0.11f;
        fArray2[37] = 0.34f;
        fArray2[38] = 0.66f;
        fArray2[39] = 0.5f;
        fArray2[40] = 0.17f;
        fArray2[41] = 0.32f;
        fArray2[42] = 0.18f;
        fArray2[43] = 0.82f;
        fArray2[44] = 0.62f;
        fArray2[45] = 0.82f;
        fArray2[46] = 0.78f;
        fArray2[47] = 0.5f;
        fArray2[48] = -0.2f;
        fArray2[49] = 0.2f;
        fArray2[50] = 0.22f;
        fArray2[51] = 0.78f;
        fArray2[52] = 0.5f;
        fArray2[53] = -0.22f;
        fArray2[54] = 0.22f;
        fArray2[55] = 0.24f;
        fArray2[56] = 0.76f;
        fArray2[57] = 0.56f;
        fArray2[58] = 0.69f;
        fArray2[59] = 0.5f;
        fArray2[60] = -0.22f;
        fArray2[61] = 0.22f;
        fArray2[62] = 0.24f;
        fArray2[63] = 0.76f;
        fArray2[64] = 0.5f;
        fArray2[65] = -0.19f;
        fArray2[66] = 0.19f;
        fArray2[67] = 0.26f;
        fArray2[68] = 0.74f;
        fArray2[69] = 0.66f;
        fArray2[70] = 0.86f;
        fArray2[71] = 0.82f;
        fArray2[72] = 0.5f;
        fArray2[73] = -0.2f;
        fArray2[74] = 0.2f;
        fArray2[75] = 0.24f;
        fArray2[76] = 0.76f;
        fArray2[77] = 0.46f;
        fArray2[78] = 0.58f;
        fArray2[79] = 0.46f;
        fArray2[80] = 0.0f;
        fArray2[81] = 1.0f;
        fArray2[82] = 0.42f;
        fArray2[83] = 0.74f;
        fArray2[84] = 0.38f;
        fArray2[85] = 0.76f;
        fArray2[86] = 0.91f;
        fArray2[87] = 0.46f;
        fArray2[88] = 0.76f;
        fArray2[89] = 0.92f;
        fArray2[90] = 0.0f;
        fArray2[91] = 0.0f;
        fArray2[92] = 0.0f;
        fArray2[93] = 0.0f;
        fArray2[94] = 0.0f;
        fArray2[95] = 0.0f;
        fArray2[96] = 0.0f;
        fArray2[97] = 0.0f;
        long[] lArray = new long[3];
        long[] lArray2 = f_double = lArray;
        lArray2[0] = 0L;
        lArray2[1] = 0L;
        lArray2[2] = 0L;
        boolean[] blArray = new boolean[11];
        boolean[] blArray2 = f_while = blArray;
        blArray2[0] = false;
        blArray2[1] = true;
        blArray2[2] = false;
        blArray2[3] = true;
        blArray2[4] = false;
        blArray2[5] = true;
        blArray2[6] = false;
        blArray2[7] = true;
        blArray2[8] = false;
        blArray2[9] = true;
        blArray2[10] = false;
    }
}
