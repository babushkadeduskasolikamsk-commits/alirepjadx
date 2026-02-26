package com.google.common.collect;

import com.google.common.base.AbstractC11264l;
import java.util.Arrays;
import kotlin.UByte;
import kotlin.UShort;

/* renamed from: com.google.common.collect.o */
/* loaded from: classes5.dex */
public abstract class AbstractC11613o {
    /* renamed from: a */
    public static Object m41505a(int i11) {
        if (i11 >= 2 && i11 <= 1073741824 && Integer.highestOneBit(i11) == i11) {
            return i11 <= 256 ? new byte[i11] : i11 <= 65536 ? new short[i11] : new int[i11];
        }
        StringBuilder sb2 = new StringBuilder(52);
        sb2.append("must be power of 2 between 2^1 and 2^30: ");
        sb2.append(i11);
        throw new IllegalArgumentException(sb2.toString());
    }

    /* renamed from: b */
    public static int m41506b(int i11, int i12) {
        return i11 & (~i12);
    }

    /* renamed from: c */
    public static int m41507c(int i11, int i12) {
        return i11 & i12;
    }

    /* renamed from: d */
    public static int m41508d(int i11, int i12, int i13) {
        return (i11 & (~i13)) | (i12 & i13);
    }

    /* renamed from: e */
    public static int m41509e(int i11) {
        return (i11 < 32 ? 4 : 2) * (i11 + 1);
    }

    /* renamed from: f */
    public static int m41510f(Object obj, Object obj2, int i11, Object obj3, int[] iArr, Object[] objArr, Object[] objArr2) {
        int i12;
        int i13;
        int iM41429d = AbstractC11595f0.m41429d(obj);
        int i14 = iM41429d & i11;
        int iM41512h = m41512h(obj3, i14);
        if (iM41512h == 0) {
            return -1;
        }
        int iM41506b = m41506b(iM41429d, i11);
        int i15 = -1;
        while (true) {
            i12 = iM41512h - 1;
            i13 = iArr[i12];
            if (m41506b(i13, i11) == iM41506b && AbstractC11264l.m40589a(obj, objArr[i12]) && (objArr2 == null || AbstractC11264l.m40589a(obj2, objArr2[i12]))) {
                break;
            }
            int iM41507c = m41507c(i13, i11);
            if (iM41507c == 0) {
                return -1;
            }
            i15 = i12;
            iM41512h = iM41507c;
        }
        int iM41507c2 = m41507c(i13, i11);
        if (i15 == -1) {
            m41513i(obj3, i14, iM41507c2);
            return i12;
        }
        iArr[i15] = m41508d(iArr[i15], iM41507c2, i11);
        return i12;
    }

    /* renamed from: g */
    public static void m41511g(Object obj) {
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
    }

    /* renamed from: h */
    public static int m41512h(Object obj, int i11) {
        return obj instanceof byte[] ? ((byte[]) obj)[i11] & UByte.MAX_VALUE : obj instanceof short[] ? ((short[]) obj)[i11] & UShort.MAX_VALUE : ((int[]) obj)[i11];
    }

    /* renamed from: i */
    public static void m41513i(Object obj, int i11, int i12) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i11] = (byte) i12;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i11] = (short) i12;
        } else {
            ((int[]) obj)[i11] = i12;
        }
    }

    /* renamed from: j */
    public static int m41514j(int i11) {
        return Math.max(4, AbstractC11595f0.m41426a(i11 + 1, 1.0d));
    }
}
