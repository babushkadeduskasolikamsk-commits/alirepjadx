package androidx.collection;

import java.util.ConcurrentModificationException;
import kotlin.jvm.internal.Intrinsics;
import p237g2.AbstractC14688a;

/* renamed from: androidx.collection.d */
/* loaded from: classes.dex */
public abstract class AbstractC1383d {
    /* renamed from: a */
    public static final void m5492a(C1379b c1379b, int i11) {
        Intrinsics.checkNotNullParameter(c1379b, "<this>");
        c1379b.m5486p(new int[i11]);
        c1379b.m5485o(new Object[i11]);
    }

    /* renamed from: b */
    public static final int m5493b(C1379b c1379b, int i11) {
        Intrinsics.checkNotNullParameter(c1379b, "<this>");
        try {
            return AbstractC14688a.m51776a(c1379b.m5481f(), c1379b.m5483k(), i11);
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: c */
    public static final int m5494c(C1379b c1379b, Object obj, int i11) {
        Intrinsics.checkNotNullParameter(c1379b, "<this>");
        int iM5483k = c1379b.m5483k();
        if (iM5483k == 0) {
            return -1;
        }
        int iM5493b = m5493b(c1379b, i11);
        if (iM5493b < 0 || Intrinsics.areEqual(obj, c1379b.m5480d()[iM5493b])) {
            return iM5493b;
        }
        int i12 = iM5493b + 1;
        while (i12 < iM5483k && c1379b.m5481f()[i12] == i11) {
            if (Intrinsics.areEqual(obj, c1379b.m5480d()[i12])) {
                return i12;
            }
            i12++;
        }
        for (int i13 = iM5493b - 1; i13 >= 0 && c1379b.m5481f()[i13] == i11; i13--) {
            if (Intrinsics.areEqual(obj, c1379b.m5480d()[i13])) {
                return i13;
            }
        }
        return ~i12;
    }

    /* renamed from: d */
    public static final int m5495d(C1379b c1379b) {
        Intrinsics.checkNotNullParameter(c1379b, "<this>");
        return m5494c(c1379b, null, 0);
    }
}
