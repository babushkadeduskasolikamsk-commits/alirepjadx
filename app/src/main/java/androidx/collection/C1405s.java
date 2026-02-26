package androidx.collection;

import kotlin.ULong;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p237g2.AbstractC14691d;

/* renamed from: androidx.collection.s */
/* loaded from: classes.dex */
public final class C1405s extends AbstractC1393i {

    /* renamed from: f */
    public int f4840f;

    public /* synthetic */ C1405s(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 6 : i11);
    }

    /* renamed from: f */
    public final void m5576f() {
        if (this.f4819d <= 8 || Long.compare(ULong.m74491constructorimpl(ULong.m74491constructorimpl(this.f4820e) * 32) ^ Long.MIN_VALUE, ULong.m74491constructorimpl(ULong.m74491constructorimpl(this.f4819d) * 25) ^ Long.MIN_VALUE) > 0) {
            m5585o(AbstractC1386e0.m5510d(this.f4819d));
        } else {
            m5578h();
        }
    }

    /* renamed from: g */
    public final void m5577g() {
        this.f4820e = 0;
        long[] jArr = this.f4816a;
        if (jArr != AbstractC1386e0.f4801a) {
            ArraysKt.fill$default(jArr, -9187201950435737472L, 0, 0, 6, (Object) null);
            long[] jArr2 = this.f4816a;
            int i11 = this.f4819d;
            int i12 = i11 >> 3;
            long j11 = 255 << ((i11 & 7) << 3);
            jArr2[i12] = (jArr2[i12] & (~j11)) | j11;
        }
        ArraysKt.fill(this.f4818c, (Object) null, 0, this.f4819d);
        m5581k();
    }

    /* renamed from: h */
    public final void m5578h() {
        long[] jArr = this.f4816a;
        int i11 = this.f4819d;
        int[] iArr = this.f4817b;
        Object[] objArr = this.f4818c;
        AbstractC1386e0.m5507a(jArr, i11);
        int i12 = 0;
        int iM5508b = -1;
        while (i12 != i11) {
            int i13 = i12 >> 3;
            int i14 = (i12 & 7) << 3;
            long j11 = (jArr[i13] >> i14) & 255;
            if (j11 == 128) {
                iM5508b = i12;
                i12++;
            } else {
                if (j11 == 254) {
                    int i15 = iArr[i12] * (-862048943);
                    int i16 = (i15 ^ (i15 << 16)) >>> 7;
                    int iM5580j = m5580j(i16);
                    int i17 = i16 & i11;
                    if (((iM5580j - i17) & i11) / 8 == ((i12 - i17) & i11) / 8) {
                        jArr[i13] = ((r10 & 127) << i14) | ((~(255 << i14)) & jArr[i13]);
                        jArr[ArraysKt.getLastIndex(jArr)] = (jArr[0] & 72057594037927935L) | Long.MIN_VALUE;
                    } else {
                        int i18 = iM5580j >> 3;
                        long j12 = jArr[i18];
                        int i19 = (iM5580j & 7) << 3;
                        if (((j12 >> i19) & 255) == 128) {
                            jArr[i18] = (j12 & (~(255 << i19))) | ((r10 & 127) << i19);
                            jArr[i13] = (jArr[i13] & (~(255 << i14))) | (128 << i14);
                            iArr[iM5580j] = iArr[i12];
                            iArr[i12] = 0;
                            objArr[iM5580j] = objArr[i12];
                            objArr[i12] = null;
                            iM5508b = i12;
                        } else {
                            jArr[i18] = ((r10 & 127) << i19) | (j12 & (~(255 << i19)));
                            if (iM5508b == -1) {
                                iM5508b = AbstractC1386e0.m5508b(jArr, i12 + 1, i11);
                            }
                            iArr[iM5508b] = iArr[iM5580j];
                            iArr[iM5580j] = iArr[i12];
                            iArr[i12] = iArr[iM5508b];
                            objArr[iM5508b] = objArr[iM5580j];
                            objArr[iM5580j] = objArr[i12];
                            objArr[i12] = objArr[iM5508b];
                            i12--;
                        }
                        jArr[ArraysKt.getLastIndex(jArr)] = (jArr[0] & 72057594037927935L) | Long.MIN_VALUE;
                    }
                }
                i12++;
            }
        }
        m5581k();
    }

    /* renamed from: i */
    public final int m5579i(int i11) {
        int i12 = (-862048943) * i11;
        int i13 = i12 ^ (i12 << 16);
        int i14 = i13 >>> 7;
        int i15 = i13 & 127;
        int i16 = this.f4819d;
        int i17 = i14 & i16;
        int i18 = 0;
        while (true) {
            long[] jArr = this.f4816a;
            int i19 = i17 >> 3;
            int i21 = (i17 & 7) << 3;
            long j11 = ((jArr[i19 + 1] << (64 - i21)) & ((-i21) >> 63)) | (jArr[i19] >>> i21);
            long j12 = i15;
            int i22 = i18;
            long j13 = j11 ^ (j12 * 72340172838076673L);
            for (long j14 = (~j13) & (j13 - 72340172838076673L) & (-9187201950435737472L); j14 != 0; j14 &= j14 - 1) {
                int iNumberOfTrailingZeros = (i17 + (Long.numberOfTrailingZeros(j14) >> 3)) & i16;
                if (this.f4817b[iNumberOfTrailingZeros] == i11) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j11) << 6) & j11 & (-9187201950435737472L)) != 0) {
                int iM5580j = m5580j(i14);
                if (this.f4840f == 0 && ((this.f4816a[iM5580j >> 3] >> ((iM5580j & 7) << 3)) & 255) != 254) {
                    m5576f();
                    iM5580j = m5580j(i14);
                }
                this.f4820e++;
                int i23 = this.f4840f;
                long[] jArr2 = this.f4816a;
                int i24 = iM5580j >> 3;
                long j15 = jArr2[i24];
                int i25 = (iM5580j & 7) << 3;
                this.f4840f = i23 - (((j15 >> i25) & 255) == 128 ? 1 : 0);
                int i26 = this.f4819d;
                long j16 = ((~(255 << i25)) & j15) | (j12 << i25);
                jArr2[i24] = j16;
                jArr2[(((iM5580j - 7) & i26) + (i26 & 7)) >> 3] = j16;
                return iM5580j;
            }
            i18 = i22 + 8;
            i17 = (i17 + i18) & i16;
        }
    }

    /* renamed from: j */
    public final int m5580j(int i11) {
        int i12 = this.f4819d;
        int i13 = i11 & i12;
        int i14 = 0;
        while (true) {
            long[] jArr = this.f4816a;
            int i15 = i13 >> 3;
            int i16 = (i13 & 7) << 3;
            long j11 = ((jArr[i15 + 1] << (64 - i16)) & ((-i16) >> 63)) | (jArr[i15] >>> i16);
            long j12 = j11 & ((~j11) << 7) & (-9187201950435737472L);
            if (j12 != 0) {
                return (i13 + (Long.numberOfTrailingZeros(j12) >> 3)) & i12;
            }
            i14 += 8;
            i13 = (i13 + i14) & i12;
        }
    }

    /* renamed from: k */
    public final void m5581k() {
        this.f4840f = AbstractC1386e0.m5509c(m5542c()) - this.f4820e;
    }

    /* renamed from: l */
    public final void m5582l(int i11) {
        long[] jArr;
        if (i11 == 0) {
            jArr = AbstractC1386e0.f4801a;
        } else {
            long[] jArr2 = new long[((i11 + 15) & (-8)) >> 3];
            ArraysKt.fill$default(jArr2, -9187201950435737472L, 0, 0, 6, (Object) null);
            jArr = jArr2;
        }
        this.f4816a = jArr;
        int i12 = i11 >> 3;
        long j11 = 255 << ((i11 & 7) << 3);
        jArr[i12] = (jArr[i12] & (~j11)) | j11;
        m5581k();
    }

    /* renamed from: m */
    public final void m5583m(int i11) {
        int iMax = i11 > 0 ? Math.max(7, AbstractC1386e0.m5511e(i11)) : 0;
        this.f4819d = iMax;
        m5582l(iMax);
        this.f4817b = new int[iMax];
        this.f4818c = new Object[iMax];
    }

    /* renamed from: n */
    public final Object m5584n(int i11, Object obj) {
        int iM5579i = m5579i(i11);
        Object[] objArr = this.f4818c;
        Object obj2 = objArr[iM5579i];
        this.f4817b[iM5579i] = i11;
        objArr[iM5579i] = obj;
        return obj2;
    }

    /* renamed from: o */
    public final void m5585o(int i11) {
        long[] jArr;
        C1405s c1405s = this;
        long[] jArr2 = c1405s.f4816a;
        int[] iArr = c1405s.f4817b;
        Object[] objArr = c1405s.f4818c;
        int i12 = c1405s.f4819d;
        m5583m(i11);
        long[] jArr3 = c1405s.f4816a;
        int[] iArr2 = c1405s.f4817b;
        Object[] objArr2 = c1405s.f4818c;
        int i13 = c1405s.f4819d;
        int i14 = 0;
        while (i14 < i12) {
            if (((jArr2[i14 >> 3] >> ((i14 & 7) << 3)) & 255) < 128) {
                int i15 = iArr[i14];
                int i16 = (-862048943) * i15;
                int i17 = i16 ^ (i16 << 16);
                int iM5580j = c1405s.m5580j(i17 >>> 7);
                long j11 = i17 & 127;
                int i18 = iM5580j >> 3;
                int i19 = (iM5580j & 7) << 3;
                jArr = jArr2;
                long j12 = (jArr3[i18] & (~(255 << i19))) | (j11 << i19);
                jArr3[i18] = j12;
                jArr3[(((iM5580j - 7) & i13) + (i13 & 7)) >> 3] = j12;
                iArr2[iM5580j] = i15;
                objArr2[iM5580j] = objArr[i14];
            } else {
                jArr = jArr2;
            }
            i14++;
            c1405s = this;
            jArr2 = jArr;
        }
    }

    /* renamed from: p */
    public final void m5586p(int i11, Object obj) {
        int iM5579i = m5579i(i11);
        this.f4817b[iM5579i] = i11;
        this.f4818c[iM5579i] = obj;
    }

    public C1405s(int i11) {
        super(null);
        if (!(i11 >= 0)) {
            AbstractC14691d.m51787a("Capacity must be a positive value.");
        }
        m5583m(AbstractC1386e0.m5512f(i11));
    }
}
