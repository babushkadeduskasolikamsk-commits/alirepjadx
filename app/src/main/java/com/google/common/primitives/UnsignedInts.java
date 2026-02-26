package com.google.common.primitives;

import com.google.common.base.AbstractC11267o;
import java.util.Comparator;

/* loaded from: classes5.dex */
public abstract class UnsignedInts {

    public enum LexicographicalComparator implements Comparator<int[]> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "UnsignedInts.lexicographicalComparator()";
        }

        @Override // java.util.Comparator
        public int compare(int[] iArr, int[] iArr2) {
            int iMin = Math.min(iArr.length, iArr2.length);
            for (int i11 = 0; i11 < iMin; i11++) {
                int i12 = iArr[i11];
                int i13 = iArr2[i11];
                if (i12 != i13) {
                    return UnsignedInts.m41746a(i12, i13);
                }
            }
            return iArr.length - iArr2.length;
        }
    }

    /* renamed from: a */
    public static int m41746a(int i11, int i12) {
        return Ints.m41720d(m41748c(i11), m41748c(i12));
    }

    /* renamed from: b */
    public static int m41747b(int i11, int i12) {
        return (int) (m41751f(i11) / m41751f(i12));
    }

    /* renamed from: c */
    public static int m41748c(int i11) {
        return i11 ^ Integer.MIN_VALUE;
    }

    /* renamed from: d */
    public static int m41749d(String str, int i11) throws NumberFormatException {
        AbstractC11267o.m40615p(str);
        long j11 = Long.parseLong(str, i11);
        if ((4294967295L & j11) == j11) {
            return (int) j11;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 69);
        sb2.append("Input ");
        sb2.append(str);
        sb2.append(" in base ");
        sb2.append(i11);
        sb2.append(" is not in the range of an unsigned integer");
        throw new NumberFormatException(sb2.toString());
    }

    /* renamed from: e */
    public static int m41750e(int i11, int i12) {
        return (int) (m41751f(i11) % m41751f(i12));
    }

    /* renamed from: f */
    public static long m41751f(int i11) {
        return i11 & 4294967295L;
    }

    /* renamed from: g */
    public static String m41752g(int i11, int i12) {
        return Long.toString(i11 & 4294967295L, i12);
    }
}
