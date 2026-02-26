package com.google.common.primitives;

import com.google.common.base.AbstractC11267o;
import java.math.BigInteger;
import java.util.Comparator;

/* loaded from: classes5.dex */
public abstract class UnsignedLongs {

    public enum LexicographicalComparator implements Comparator<long[]> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "UnsignedLongs.lexicographicalComparator()";
        }

        @Override // java.util.Comparator
        public int compare(long[] jArr, long[] jArr2) {
            int iMin = Math.min(jArr.length, jArr2.length);
            for (int i11 = 0; i11 < iMin; i11++) {
                long j11 = jArr[i11];
                long j12 = jArr2[i11];
                if (j11 != j12) {
                    return UnsignedLongs.m41753a(j11, j12);
                }
            }
            return jArr.length - jArr2.length;
        }
    }

    /* renamed from: com.google.common.primitives.UnsignedLongs$a */
    public static final class C11692a {

        /* renamed from: a */
        public static final long[] f35655a = new long[37];

        /* renamed from: b */
        public static final int[] f35656b = new int[37];

        /* renamed from: c */
        public static final int[] f35657c = new int[37];

        static {
            BigInteger bigInteger = new BigInteger("10000000000000000", 16);
            for (int i11 = 2; i11 <= 36; i11++) {
                long j11 = i11;
                f35655a[i11] = UnsignedLongs.m41754b(-1L, j11);
                f35656b[i11] = (int) UnsignedLongs.m41757e(-1L, j11);
                f35657c[i11] = bigInteger.toString(i11).length() - 1;
            }
        }

        /* renamed from: a */
        public static boolean m41760a(long j11, int i11, int i12) {
            if (j11 < 0) {
                return true;
            }
            long j12 = f35655a[i12];
            if (j11 < j12) {
                return false;
            }
            return j11 > j12 || i11 > f35656b[i12];
        }
    }

    /* renamed from: a */
    public static int m41753a(long j11, long j12) {
        return Longs.m41731c(m41755c(j11), m41755c(j12));
    }

    /* renamed from: b */
    public static long m41754b(long j11, long j12) {
        if (j12 < 0) {
            return m41753a(j11, j12) < 0 ? 0L : 1L;
        }
        if (j11 >= 0) {
            return j11 / j12;
        }
        long j13 = ((j11 >>> 1) / j12) << 1;
        return j13 + (m41753a(j11 - (j13 * j12), j12) < 0 ? 0 : 1);
    }

    /* renamed from: c */
    public static long m41755c(long j11) {
        return j11 ^ Long.MIN_VALUE;
    }

    /* renamed from: d */
    public static long m41756d(String str, int i11) {
        AbstractC11267o.m40615p(str);
        if (str.length() == 0) {
            throw new NumberFormatException("empty string");
        }
        if (i11 < 2 || i11 > 36) {
            StringBuilder sb2 = new StringBuilder(26);
            sb2.append("illegal radix: ");
            sb2.append(i11);
            throw new NumberFormatException(sb2.toString());
        }
        int i12 = C11692a.f35657c[i11] - 1;
        long j11 = 0;
        for (int i13 = 0; i13 < str.length(); i13++) {
            int iDigit = Character.digit(str.charAt(i13), i11);
            if (iDigit == -1) {
                throw new NumberFormatException(str);
            }
            if (i13 > i12 && C11692a.m41760a(j11, iDigit, i11)) {
                throw new NumberFormatException(str.length() != 0 ? "Too large for unsigned long: ".concat(str) : new String("Too large for unsigned long: "));
            }
            j11 = (j11 * i11) + iDigit;
        }
        return j11;
    }

    /* renamed from: e */
    public static long m41757e(long j11, long j12) {
        if (j12 < 0) {
            return m41753a(j11, j12) < 0 ? j11 : j11 - j12;
        }
        if (j11 >= 0) {
            return j11 % j12;
        }
        long j13 = j11 - ((((j11 >>> 1) / j12) << 1) * j12);
        if (m41753a(j13, j12) < 0) {
            j12 = 0;
        }
        return j13 - j12;
    }

    /* renamed from: f */
    public static String m41758f(long j11) {
        return m41759g(j11, 10);
    }

    /* renamed from: g */
    public static String m41759g(long j11, int i11) {
        AbstractC11267o.m40605f(i11 >= 2 && i11 <= 36, "radix (%s) must be between Character.MIN_RADIX and Character.MAX_RADIX", i11);
        if (j11 == 0) {
            return "0";
        }
        if (j11 > 0) {
            return Long.toString(j11, i11);
        }
        int i12 = 64;
        char[] cArr = new char[64];
        int i13 = i11 - 1;
        if ((i11 & i13) == 0) {
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i11);
            do {
                i12--;
                cArr[i12] = Character.forDigit(((int) j11) & i13, i11);
                j11 >>>= iNumberOfTrailingZeros;
            } while (j11 != 0);
        } else {
            long jM41754b = (i11 & 1) == 0 ? (j11 >>> 1) / (i11 >>> 1) : m41754b(j11, i11);
            long j12 = i11;
            int i14 = 63;
            cArr[63] = Character.forDigit((int) (j11 - (jM41754b * j12)), i11);
            while (jM41754b > 0) {
                i14--;
                cArr[i14] = Character.forDigit((int) (jM41754b % j12), i11);
                jM41754b /= j12;
            }
            i12 = i14;
        }
        return new String(cArr, i12, 64 - i12);
    }
}
