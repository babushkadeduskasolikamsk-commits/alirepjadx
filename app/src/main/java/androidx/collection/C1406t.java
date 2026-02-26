package androidx.collection;

import kotlin.collections.ArraysKt;
import p237g2.AbstractC14691d;

/* renamed from: androidx.collection.t */
/* loaded from: classes.dex */
public final class C1406t extends AbstractC1397k {

    /* renamed from: e */
    public int f4841e;

    public C1406t(int i11) {
        super(null);
        if (!(i11 >= 0)) {
            AbstractC14691d.m51787a("Capacity must be a positive value.");
        }
        m5589g(AbstractC1386e0.m5512f(i11));
    }

    /* renamed from: e */
    public final void m5587e() {
        this.f4841e = AbstractC1386e0.m5509c(m5555b()) - this.f4830d;
    }

    /* renamed from: f */
    public final void m5588f(int i11) {
        long[] jArr;
        if (i11 == 0) {
            jArr = AbstractC1386e0.f4801a;
        } else {
            long[] jArr2 = new long[((i11 + 15) & (-8)) >> 3];
            ArraysKt.fill$default(jArr2, -9187201950435737472L, 0, 0, 6, (Object) null);
            jArr = jArr2;
        }
        this.f4827a = jArr;
        int i12 = i11 >> 3;
        long j11 = 255 << ((i11 & 7) << 3);
        jArr[i12] = (jArr[i12] & (~j11)) | j11;
        m5587e();
    }

    /* renamed from: g */
    public final void m5589g(int i11) {
        int iMax = i11 > 0 ? Math.max(7, AbstractC1386e0.m5511e(i11)) : 0;
        this.f4829c = iMax;
        m5588f(iMax);
        this.f4828b = new int[iMax];
    }
}
