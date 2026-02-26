package androidx.collection;

import kotlin.jvm.internal.Intrinsics;
import p237g2.AbstractC14688a;

/* renamed from: androidx.collection.i0 */
/* loaded from: classes3.dex */
public abstract class AbstractC1394i0 {

    /* renamed from: a */
    public static final Object f4821a = new Object();

    /* renamed from: c */
    public static final Object m5547c(C1392h0 c1392h0, int i11) {
        Object obj;
        Intrinsics.checkNotNullParameter(c1392h0, "<this>");
        int iM51776a = AbstractC14688a.m51776a(c1392h0.f4813b, c1392h0.f4815d, i11);
        if (iM51776a < 0 || (obj = c1392h0.f4814c[iM51776a]) == f4821a) {
            return null;
        }
        return obj;
    }

    /* renamed from: d */
    public static final Object m5548d(C1392h0 c1392h0, int i11, Object obj) {
        Object obj2;
        Intrinsics.checkNotNullParameter(c1392h0, "<this>");
        int iM51776a = AbstractC14688a.m51776a(c1392h0.f4813b, c1392h0.f4815d, i11);
        return (iM51776a < 0 || (obj2 = c1392h0.f4814c[iM51776a]) == f4821a) ? obj : obj2;
    }

    /* renamed from: e */
    public static final void m5549e(C1392h0 c1392h0) {
        int i11 = c1392h0.f4815d;
        int[] iArr = c1392h0.f4813b;
        Object[] objArr = c1392h0.f4814c;
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            Object obj = objArr[i13];
            if (obj != f4821a) {
                if (i13 != i12) {
                    iArr[i12] = iArr[i13];
                    objArr[i12] = obj;
                    objArr[i13] = null;
                }
                i12++;
            }
        }
        c1392h0.f4812a = false;
        c1392h0.f4815d = i12;
    }
}
