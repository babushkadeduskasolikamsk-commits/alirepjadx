package com.google.common.math;

import com.alibaba.wireless.security.SecExceptionCode;
import com.google.common.primitives.UnsignedLongs;
import com.taobao.accs.antibrush.AntiBrush;
import java.math.RoundingMode;
import kotlin.jvm.internal.LongCompanionObject;

/* loaded from: classes5.dex */
public abstract class LongMath {

    /* renamed from: a */
    public static final byte[] f35618a = {19, 18, 18, 18, 18, 17, 17, 17, 16, 16, 16, 15, 15, 15, 15, 14, 14, 14, 13, 13, 13, 12, 12, 12, 12, 11, 11, 11, 10, 10, 10, 9, 9, 9, 9, 8, 8, 8, 7, 7, 7, 6, 6, 6, 6, 5, 5, 5, 4, 4, 4, 3, 3, 3, 3, 2, 2, 2, 1, 1, 1, 0, 0, 0};

    /* renamed from: b */
    public static final long[] f35619b = {1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000, 10000000000L, 100000000000L, 1000000000000L, 10000000000000L, 100000000000000L, 1000000000000000L, 10000000000000000L, 100000000000000000L, 1000000000000000000L};

    /* renamed from: c */
    public static final long[] f35620c = {3, 31, 316, 3162, 31622, 316227, 3162277, 31622776, 316227766, 3162277660L, 31622776601L, 316227766016L, 3162277660168L, 31622776601683L, 316227766016837L, 3162277660168379L, 31622776601683793L, 316227766016837933L, 3162277660168379331L};

    /* renamed from: d */
    public static final long[] f35621d = {1, 1, 2, 6, 24, 120, 720, 5040, 40320, 362880, 3628800, 39916800, 479001600, 6227020800L, 87178291200L, 1307674368000L, 20922789888000L, 355687428096000L, 6402373705728000L, 121645100408832000L, 2432902008176640000L};

    /* renamed from: e */
    public static final int[] f35622e = {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, 3810779, 121977, 16175, 4337, 1733, 887, 534, 361, 265, 206, 169, 143, SecExceptionCode.SEC_ERROR_INIT_PARSE_USER_CONFIG_ERROR, SecExceptionCode.SEC_ERROR_INIT_PLUGIN_LOAD_FAILED, 101, 94, 88, 83, 79, 76, 74, 72, 70, 69, 68, 67, 67, 66, 66, 66, 66};

    /* renamed from: f */
    public static final int[] f35623f = {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, 2642246, 86251, 11724, 3218, 1313, 684, AntiBrush.STATUS_BRUSH, 287, 214, 169, SecExceptionCode.SEC_ERROR_INIT_CLAZZ_NULL_ERROR, SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA, 105, 95, 87, 81, 76, 73, 70, 68, 66, 64, 63, 62, 62, 61, 61, 61};

    /* renamed from: g */
    public static final long[][] f35624g = {new long[]{291830, 126401071349994536L}, new long[]{885594168, 725270293939359937L, 3569819667048198375L}, new long[]{273919523040L, 15, 7363882082L, 992620450144556L}, new long[]{47636622961200L, 2, 2570940, 211991001, 3749873356L}, new long[]{7999252175582850L, 2, 4130806001517L, 149795463772692060L, 186635894390467037L, 3967304179347715805L}, new long[]{585226005592931976L, 2, 123635709730000L, 9233062284813009L, 43835965440333360L, 761179012939631437L, 1263739024124850375L}, new long[]{LongCompanionObject.MAX_VALUE, 2, 325, 9375, 28178, 450775, 9780504, 1795265022}};

    public enum MillerRabinTester {
        SMALL { // from class: com.google.common.math.LongMath.MillerRabinTester.1
            @Override // com.google.common.math.LongMath.MillerRabinTester
            public long mulMod(long j11, long j12, long j13) {
                return (j11 * j12) % j13;
            }

            @Override // com.google.common.math.LongMath.MillerRabinTester
            public long squareMod(long j11, long j12) {
                return (j11 * j11) % j12;
            }
        },
        LARGE { // from class: com.google.common.math.LongMath.MillerRabinTester.2
            private long plusMod(long j11, long j12, long j13) {
                long j14 = j11 + j12;
                return j11 >= j13 - j12 ? j14 - j13 : j14;
            }

            private long times2ToThe32Mod(long j11, long j12) {
                int i11 = 32;
                do {
                    int iMin = Math.min(i11, Long.numberOfLeadingZeros(j11));
                    j11 = UnsignedLongs.m41757e(j11 << iMin, j12);
                    i11 -= iMin;
                } while (i11 > 0);
                return j11;
            }

            @Override // com.google.common.math.LongMath.MillerRabinTester
            public long mulMod(long j11, long j12, long j13) {
                long j14 = j11 >>> 32;
                long j15 = j12 >>> 32;
                long j16 = j11 & 4294967295L;
                long j17 = j12 & 4294967295L;
                long jTimes2ToThe32Mod = times2ToThe32Mod(j14 * j15, j13) + (j14 * j17);
                if (jTimes2ToThe32Mod < 0) {
                    jTimes2ToThe32Mod = UnsignedLongs.m41757e(jTimes2ToThe32Mod, j13);
                }
                Long.signum(j16);
                return plusMod(times2ToThe32Mod(jTimes2ToThe32Mod + (j15 * j16), j13), UnsignedLongs.m41757e(j16 * j17, j13), j13);
            }

            @Override // com.google.common.math.LongMath.MillerRabinTester
            public long squareMod(long j11, long j12) {
                long j13 = j11 >>> 32;
                long j14 = j11 & 4294967295L;
                long jTimes2ToThe32Mod = times2ToThe32Mod(j13 * j13, j12);
                long jM41757e = j13 * j14 * 2;
                if (jM41757e < 0) {
                    jM41757e = UnsignedLongs.m41757e(jM41757e, j12);
                }
                return plusMod(times2ToThe32Mod(jTimes2ToThe32Mod + jM41757e, j12), UnsignedLongs.m41757e(j14 * j14, j12), j12);
            }
        };

        private long powMod(long j11, long j12, long j13) {
            long j14;
            long jSquareMod = j11;
            long jMulMod = 1;
            while (j12 != 0) {
                if ((j12 & 1) != 0) {
                    j14 = j13;
                    jMulMod = mulMod(jMulMod, jSquareMod, j14);
                } else {
                    j14 = j13;
                }
                jSquareMod = squareMod(jSquareMod, j14);
                j12 >>= 1;
                j13 = j14;
            }
            return jMulMod;
        }

        public static boolean test(long j11, long j12) {
            return (j12 <= 3037000499L ? SMALL : LARGE).testWitness(j11, j12);
        }

        private boolean testWitness(long j11, long j12) {
            long j13 = j12 - 1;
            int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j13);
            long j14 = j13 >> iNumberOfTrailingZeros;
            long j15 = j11 % j12;
            if (j15 == 0) {
                return true;
            }
            long jPowMod = powMod(j15, j14, j12);
            if (jPowMod == 1) {
                return true;
            }
            int i11 = 0;
            while (jPowMod != j13) {
                i11++;
                if (i11 == iNumberOfTrailingZeros) {
                    return false;
                }
                jPowMod = squareMod(jPowMod, j12);
            }
            return true;
        }

        public abstract long mulMod(long j11, long j12, long j13);

        public abstract long squareMod(long j11, long j12);

        /* synthetic */ MillerRabinTester(C11678a c11678a) {
            this();
        }
    }

    /* renamed from: com.google.common.math.LongMath$a */
    public static /* synthetic */ class C11678a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f35625a;

        static {
            int[] iArr = new int[RoundingMode.values().length];
            f35625a = iArr;
            try {
                iArr[RoundingMode.UNNECESSARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f35625a[RoundingMode.DOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f35625a[RoundingMode.FLOOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f35625a[RoundingMode.UP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f35625a[RoundingMode.CEILING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f35625a[RoundingMode.HALF_DOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f35625a[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f35625a[RoundingMode.HALF_EVEN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long m41610a(long r9, long r11, java.math.RoundingMode r13) {
        /*
            com.google.common.base.AbstractC11267o.m40615p(r13)
            long r0 = r9 / r11
            long r2 = r11 * r0
            long r2 = r9 - r2
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 != 0) goto L10
            goto L66
        L10:
            long r9 = r9 ^ r11
            r7 = 63
            long r9 = r9 >> r7
            int r10 = (int) r9
            r9 = 1
            r10 = r10 | r9
            int[] r7 = com.google.common.math.LongMath.C11678a.f35625a
            int r8 = r13.ordinal()
            r7 = r7[r8]
            r8 = 0
            switch(r7) {
                case 1: goto L5a;
                case 2: goto L61;
                case 3: goto L57;
                case 4: goto L62;
                case 5: goto L54;
                case 6: goto L29;
                case 7: goto L29;
                case 8: goto L29;
                default: goto L23;
            }
        L23:
            java.lang.AssertionError r9 = new java.lang.AssertionError
            r9.<init>()
            throw r9
        L29:
            long r2 = java.lang.Math.abs(r2)
            long r11 = java.lang.Math.abs(r11)
            long r11 = r11 - r2
            long r2 = r2 - r11
            int r11 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r11 != 0) goto L51
            java.math.RoundingMode r11 = java.math.RoundingMode.HALF_UP
            if (r13 != r11) goto L3d
            r11 = 1
            goto L3e
        L3d:
            r11 = 0
        L3e:
            java.math.RoundingMode r12 = java.math.RoundingMode.HALF_EVEN
            if (r13 != r12) goto L44
            r12 = 1
            goto L45
        L44:
            r12 = 0
        L45:
            r2 = 1
            long r2 = r2 & r0
            int r13 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r13 == 0) goto L4d
            goto L4e
        L4d:
            r9 = 0
        L4e:
            r9 = r9 & r12
            r9 = r9 | r11
            goto L62
        L51:
            if (r11 <= 0) goto L61
            goto L62
        L54:
            if (r10 <= 0) goto L61
            goto L62
        L57:
            if (r10 >= 0) goto L61
            goto L62
        L5a:
            if (r6 != 0) goto L5d
            goto L5e
        L5d:
            r9 = 0
        L5e:
            com.google.common.math.AbstractC11683e.m41636d(r9)
        L61:
            r9 = 0
        L62:
            if (r9 == 0) goto L66
            long r9 = (long) r10
            long r0 = r0 + r9
        L66:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.math.LongMath.m41610a(long, long, java.math.RoundingMode):long");
    }
}
