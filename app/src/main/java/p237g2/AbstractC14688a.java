package p237g2;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: g2.a */
/* loaded from: classes.dex */
public abstract class AbstractC14688a {

    /* renamed from: a */
    public static final int[] f43560a = new int[0];

    /* renamed from: b */
    public static final long[] f43561b = new long[0];

    /* renamed from: c */
    public static final Object[] f43562c = new Object[0];

    /* renamed from: a */
    public static final int m51776a(int[] array, int i11, int i12) {
        Intrinsics.checkNotNullParameter(array, "array");
        int i13 = i11 - 1;
        int i14 = 0;
        while (i14 <= i13) {
            int i15 = (i14 + i13) >>> 1;
            int i16 = array[i15];
            if (i16 < i12) {
                i14 = i15 + 1;
            } else {
                if (i16 <= i12) {
                    return i15;
                }
                i13 = i15 - 1;
            }
        }
        return ~i14;
    }

    /* renamed from: b */
    public static final int m51777b(long[] array, int i11, long j11) {
        Intrinsics.checkNotNullParameter(array, "array");
        int i12 = i11 - 1;
        int i13 = 0;
        while (i13 <= i12) {
            int i14 = (i13 + i12) >>> 1;
            long j12 = array[i14];
            if (j12 < j11) {
                i13 = i14 + 1;
            } else {
                if (j12 <= j11) {
                    return i14;
                }
                i12 = i14 - 1;
            }
        }
        return ~i13;
    }

    /* renamed from: c */
    public static final boolean m51778c(Object obj, Object obj2) {
        return Intrinsics.areEqual(obj, obj2);
    }

    /* renamed from: d */
    public static final int m51779d(int i11) {
        for (int i12 = 4; i12 < 32; i12++) {
            int i13 = (1 << i12) - 12;
            if (i11 <= i13) {
                return i13;
            }
        }
        return i11;
    }

    /* renamed from: e */
    public static final int m51780e(int i11) {
        return m51779d(i11 * 4) / 4;
    }

    /* renamed from: f */
    public static final int m51781f(int i11) {
        return m51779d(i11 * 8) / 8;
    }
}
