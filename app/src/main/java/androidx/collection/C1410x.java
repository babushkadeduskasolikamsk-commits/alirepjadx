package androidx.collection;

import kotlin.collections.ArraysKt;
import p237g2.AbstractC14691d;

/* renamed from: androidx.collection.x */
/* loaded from: classes.dex */
public final class C1410x extends AbstractC1384d0 {

    /* renamed from: f */
    public int f4843f;

    public C1410x(int i11) {
        super(null);
        if (!(i11 >= 0)) {
            AbstractC14691d.m51787a("Capacity must be a positive value.");
        }
        m5603h(AbstractC1386e0.m5512f(i11));
    }

    /* renamed from: f */
    public final void m5601f() {
        this.f4843f = AbstractC1386e0.m5509c(m5498c()) - this.f4796e;
    }

    /* renamed from: g */
    public final void m5602g(int i11) {
        long[] jArr;
        if (i11 == 0) {
            jArr = AbstractC1386e0.f4801a;
        } else {
            long[] jArr2 = new long[((i11 + 15) & (-8)) >> 3];
            ArraysKt.fill$default(jArr2, -9187201950435737472L, 0, 0, 6, (Object) null);
            jArr = jArr2;
        }
        this.f4792a = jArr;
        int i12 = i11 >> 3;
        long j11 = 255 << ((i11 & 7) << 3);
        jArr[i12] = (jArr[i12] & (~j11)) | j11;
        m5601f();
    }

    /* renamed from: h */
    public final void m5603h(int i11) {
        int iMax = i11 > 0 ? Math.max(7, AbstractC1386e0.m5511e(i11)) : 0;
        this.f4795d = iMax;
        m5602g(iMax);
        this.f4793b = new Object[iMax];
        this.f4794c = new Object[iMax];
    }
}
