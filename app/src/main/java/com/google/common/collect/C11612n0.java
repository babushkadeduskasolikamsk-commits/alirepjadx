package com.google.common.collect;

import java.util.Arrays;

/* renamed from: com.google.common.collect.n0 */
/* loaded from: classes5.dex */
public class C11612n0 extends C11610m0 {

    /* renamed from: i */
    public transient long[] f35563i;

    /* renamed from: j */
    public transient int f35564j;

    /* renamed from: k */
    public transient int f35565k;

    public C11612n0(int i11) {
        this(i11, 1.0f);
    }

    /* renamed from: E */
    public final int m41500E(int i11) {
        return (int) (this.f35563i[i11] >>> 32);
    }

    /* renamed from: F */
    public final int m41501F(int i11) {
        return (int) this.f35563i[i11];
    }

    /* renamed from: G */
    public final void m41502G(int i11, int i12) {
        long[] jArr = this.f35563i;
        jArr[i11] = (jArr[i11] & 4294967295L) | (i12 << 32);
    }

    /* renamed from: H */
    public final void m41503H(int i11, int i12) {
        if (i11 == -2) {
            this.f35564j = i12;
        } else {
            m41504I(i11, i12);
        }
        if (i12 == -2) {
            this.f35565k = i11;
        } else {
            m41502G(i12, i11);
        }
    }

    /* renamed from: I */
    public final void m41504I(int i11, int i12) {
        long[] jArr = this.f35563i;
        jArr[i11] = (jArr[i11] & (-4294967296L)) | (i12 & 4294967295L);
    }

    @Override // com.google.common.collect.C11610m0
    /* renamed from: a */
    public void mo41474a() {
        super.mo41474a();
        this.f35564j = -2;
        this.f35565k = -2;
    }

    @Override // com.google.common.collect.C11610m0
    /* renamed from: e */
    public int mo41476e() {
        int i11 = this.f35564j;
        if (i11 == -2) {
            return -1;
        }
        return i11;
    }

    @Override // com.google.common.collect.C11610m0
    /* renamed from: n */
    public void mo41483n(int i11, float f11) {
        super.mo41483n(i11, f11);
        this.f35564j = -2;
        this.f35565k = -2;
        long[] jArr = new long[i11];
        this.f35563i = jArr;
        Arrays.fill(jArr, -1L);
    }

    @Override // com.google.common.collect.C11610m0
    /* renamed from: o */
    public void mo41484o(int i11, Object obj, int i12, int i13) {
        super.mo41484o(i11, obj, i12, i13);
        m41503H(this.f35565k, i11);
        m41503H(i11, -2);
    }

    @Override // com.google.common.collect.C11610m0
    /* renamed from: p */
    public void mo41485p(int i11) {
        int iM41473C = m41473C() - 1;
        m41503H(m41500E(i11), m41501F(i11));
        if (i11 < iM41473C) {
            m41503H(m41500E(iM41473C), i11);
            m41503H(i11, m41501F(iM41473C));
        }
        super.mo41485p(i11);
    }

    @Override // com.google.common.collect.C11610m0
    /* renamed from: s */
    public int mo41486s(int i11) {
        int iM41501F = m41501F(i11);
        if (iM41501F == -2) {
            return -1;
        }
        return iM41501F;
    }

    @Override // com.google.common.collect.C11610m0
    /* renamed from: t */
    public int mo41487t(int i11, int i12) {
        return i11 == m41473C() ? i12 : i11;
    }

    @Override // com.google.common.collect.C11610m0
    /* renamed from: y */
    public void mo41492y(int i11) {
        super.mo41492y(i11);
        long[] jArr = this.f35563i;
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, i11);
        this.f35563i = jArrCopyOf;
        Arrays.fill(jArrCopyOf, length, i11, -1L);
    }

    public C11612n0(int i11, float f11) {
        super(i11, f11);
    }
}
