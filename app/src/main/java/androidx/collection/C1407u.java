package androidx.collection;

import kotlin.ULong;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p237g2.AbstractC14691d;

/* renamed from: androidx.collection.u */
/* loaded from: classes.dex */
public final class C1407u extends AbstractC1378a0 {

    /* renamed from: f */
    public int f4842f;

    public /* synthetic */ C1407u(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 6 : i11);
    }

    /* renamed from: f */
    public final void m5590f() {
        if (this.f4783d <= 8 || Long.compare(ULong.m74491constructorimpl(ULong.m74491constructorimpl(this.f4784e) * 32) ^ Long.MIN_VALUE, ULong.m74491constructorimpl(ULong.m74491constructorimpl(this.f4783d) * 25) ^ Long.MIN_VALUE) > 0) {
            m5597m(AbstractC1386e0.m5510d(this.f4783d));
        } else {
            m5591g();
        }
    }

    /* renamed from: g */
    public final void m5591g() {
        long[] jArr = this.f4780a;
        int i11 = this.f4783d;
        Object[] objArr = this.f4781b;
        int[] iArr = this.f4782c;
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
                    Object obj = objArr[i12];
                    int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                    int i15 = (iHashCode ^ (iHashCode << 16)) >>> 7;
                    int iM5592h = m5592h(i15);
                    int i16 = i15 & i11;
                    if (((iM5592h - i16) & i11) / 8 == ((i12 - i16) & i11) / 8) {
                        jArr[i13] = ((r10 & 127) << i14) | ((~(255 << i14)) & jArr[i13]);
                        jArr[ArraysKt.getLastIndex(jArr)] = (jArr[0] & 72057594037927935L) | Long.MIN_VALUE;
                    } else {
                        int i17 = iM5592h >> 3;
                        long j12 = jArr[i17];
                        int i18 = (iM5592h & 7) << 3;
                        if (((j12 >> i18) & 255) == 128) {
                            jArr[i17] = (j12 & (~(255 << i18))) | ((r10 & 127) << i18);
                            jArr[i13] = (jArr[i13] & (~(255 << i14))) | (128 << i14);
                            objArr[iM5592h] = objArr[i12];
                            objArr[i12] = null;
                            iArr[iM5592h] = iArr[i12];
                            iArr[i12] = 0;
                            iM5508b = i12;
                        } else {
                            jArr[i17] = ((r10 & 127) << i18) | (j12 & (~(255 << i18)));
                            if (iM5508b == -1) {
                                iM5508b = AbstractC1386e0.m5508b(jArr, i12 + 1, i11);
                            }
                            objArr[iM5508b] = objArr[iM5592h];
                            objArr[iM5592h] = objArr[i12];
                            objArr[i12] = objArr[iM5508b];
                            iArr[iM5508b] = iArr[iM5592h];
                            iArr[iM5592h] = iArr[i12];
                            iArr[i12] = iArr[iM5508b];
                            i12--;
                        }
                        jArr[ArraysKt.getLastIndex(jArr)] = (jArr[0] & 72057594037927935L) | Long.MIN_VALUE;
                    }
                }
                i12++;
            }
        }
        m5594j();
    }

    /* renamed from: h */
    public final int m5592h(int i11) {
        int i12 = this.f4783d;
        int i13 = i11 & i12;
        int i14 = 0;
        while (true) {
            long[] jArr = this.f4780a;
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

    /* renamed from: i */
    public final int m5593i(Object obj) {
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i11 = iHashCode ^ (iHashCode << 16);
        int i12 = i11 >>> 7;
        int i13 = i11 & 127;
        int i14 = this.f4783d;
        int i15 = i12 & i14;
        int i16 = 0;
        while (true) {
            long[] jArr = this.f4780a;
            int i17 = i15 >> 3;
            int i18 = (i15 & 7) << 3;
            long j11 = ((jArr[i17 + 1] << (64 - i18)) & ((-i18) >> 63)) | (jArr[i17] >>> i18);
            long j12 = i13;
            int i19 = i13;
            long j13 = j11 ^ (j12 * 72340172838076673L);
            for (long j14 = (~j13) & (j13 - 72340172838076673L) & (-9187201950435737472L); j14 != 0; j14 &= j14 - 1) {
                int iNumberOfTrailingZeros = (i15 + (Long.numberOfTrailingZeros(j14) >> 3)) & i14;
                if (Intrinsics.areEqual(this.f4781b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j11) << 6) & j11 & (-9187201950435737472L)) != 0) {
                int iM5592h = m5592h(i12);
                if (this.f4842f == 0 && ((this.f4780a[iM5592h >> 3] >> ((iM5592h & 7) << 3)) & 255) != 254) {
                    m5590f();
                    iM5592h = m5592h(i12);
                }
                this.f4784e++;
                int i21 = this.f4842f;
                long[] jArr2 = this.f4780a;
                int i22 = iM5592h >> 3;
                long j15 = jArr2[i22];
                int i23 = (iM5592h & 7) << 3;
                this.f4842f = i21 - (((j15 >> i23) & 255) == 128 ? 1 : 0);
                int i24 = this.f4783d;
                long j16 = ((~(255 << i23)) & j15) | (j12 << i23);
                jArr2[i22] = j16;
                jArr2[(((iM5592h - 7) & i24) + (i24 & 7)) >> 3] = j16;
                return ~iM5592h;
            }
            i16 += 8;
            i15 = (i15 + i16) & i14;
            i13 = i19;
        }
    }

    /* renamed from: j */
    public final void m5594j() {
        this.f4842f = AbstractC1386e0.m5509c(m5476c()) - this.f4784e;
    }

    /* renamed from: k */
    public final void m5595k(int i11) {
        long[] jArr;
        if (i11 == 0) {
            jArr = AbstractC1386e0.f4801a;
        } else {
            long[] jArr2 = new long[((i11 + 15) & (-8)) >> 3];
            ArraysKt.fill$default(jArr2, -9187201950435737472L, 0, 0, 6, (Object) null);
            jArr = jArr2;
        }
        this.f4780a = jArr;
        int i12 = i11 >> 3;
        long j11 = 255 << ((i11 & 7) << 3);
        jArr[i12] = (jArr[i12] & (~j11)) | j11;
        m5594j();
    }

    /* renamed from: l */
    public final void m5596l(int i11) {
        int iMax = i11 > 0 ? Math.max(7, AbstractC1386e0.m5511e(i11)) : 0;
        this.f4783d = iMax;
        m5595k(iMax);
        this.f4781b = new Object[iMax];
        this.f4782c = new int[iMax];
    }

    /* renamed from: m */
    public final void m5597m(int i11) {
        int i12;
        long[] jArr = this.f4780a;
        Object[] objArr = this.f4781b;
        int[] iArr = this.f4782c;
        int i13 = this.f4783d;
        m5596l(i11);
        long[] jArr2 = this.f4780a;
        Object[] objArr2 = this.f4781b;
        int[] iArr2 = this.f4782c;
        int i14 = this.f4783d;
        int i15 = 0;
        while (i15 < i13) {
            if (((jArr[i15 >> 3] >> ((i15 & 7) << 3)) & 255) < 128) {
                Object obj = objArr[i15];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                int i16 = iHashCode ^ (iHashCode << 16);
                int iM5592h = m5592h(i16 >>> 7);
                i12 = i15;
                long j11 = i16 & 127;
                int i17 = iM5592h >> 3;
                int i18 = (iM5592h & 7) << 3;
                long j12 = (j11 << i18) | (jArr2[i17] & (~(255 << i18)));
                jArr2[i17] = j12;
                jArr2[(((iM5592h - 7) & i14) + (i14 & 7)) >> 3] = j12;
                objArr2[iM5592h] = obj;
                iArr2[iM5592h] = iArr[i12];
            } else {
                i12 = i15;
            }
            i15 = i12 + 1;
        }
    }

    /* renamed from: n */
    public final void m5598n(Object obj, int i11) {
        int iM5593i = m5593i(obj);
        if (iM5593i < 0) {
            iM5593i = ~iM5593i;
        }
        this.f4781b[iM5593i] = obj;
        this.f4782c[iM5593i] = i11;
    }

    public C1407u(int i11) {
        super(null);
        if (!(i11 >= 0)) {
            AbstractC14691d.m51787a("Capacity must be a positive value.");
        }
        m5596l(AbstractC1386e0.m5512f(i11));
    }
}
