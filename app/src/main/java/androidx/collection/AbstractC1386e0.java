package androidx.collection;

import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.collection.e0 */
/* loaded from: classes.dex */
public abstract class AbstractC1386e0 {

    /* renamed from: a */
    public static final long[] f4801a = {-9187201950435737345L, -1};

    /* renamed from: b */
    public static final C1410x f4802b = new C1410x(0);

    /* renamed from: a */
    public static final void m5507a(long[] metadata, int i11) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        int i12 = (i11 + 7) >> 3;
        for (int i13 = 0; i13 < i12; i13++) {
            long j11 = metadata[i13] & (-9187201950435737472L);
            metadata[i13] = (-72340172838076674L) & ((~j11) + (j11 >>> 7));
        }
        int lastIndex = ArraysKt.getLastIndex(metadata);
        int i14 = lastIndex - 1;
        metadata[i14] = (metadata[i14] & 72057594037927935L) | (-72057594037927936L);
        metadata[lastIndex] = metadata[0];
    }

    /* renamed from: b */
    public static final int m5508b(long[] metadata, int i11, int i12) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        while (i11 < i12) {
            if (((metadata[i11 >> 3] >> ((i11 & 7) << 3)) & 255) == 128) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    /* renamed from: c */
    public static final int m5509c(int i11) {
        if (i11 == 7) {
            return 6;
        }
        return i11 - (i11 / 8);
    }

    /* renamed from: d */
    public static final int m5510d(int i11) {
        if (i11 == 0) {
            return 6;
        }
        return (i11 * 2) + 1;
    }

    /* renamed from: e */
    public static final int m5511e(int i11) {
        if (i11 > 0) {
            return (-1) >>> Integer.numberOfLeadingZeros(i11);
        }
        return 0;
    }

    /* renamed from: f */
    public static final int m5512f(int i11) {
        if (i11 == 7) {
            return 8;
        }
        return i11 + ((i11 - 1) / 7);
    }
}
