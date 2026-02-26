package com.google.zxing;

import kotlin.KotlinVersion;

/* renamed from: com.google.zxing.d */
/* loaded from: classes5.dex */
public final class C12598d extends AbstractC12597c {

    /* renamed from: c */
    public final byte[] f37748c;

    /* renamed from: d */
    public final int f37749d;

    /* renamed from: e */
    public final int f37750e;

    /* renamed from: f */
    public final int f37751f;

    /* renamed from: g */
    public final int f37752g;

    public C12598d(int i11, int i12, int[] iArr) {
        super(i11, i12);
        this.f37749d = i11;
        this.f37750e = i12;
        this.f37751f = 0;
        this.f37752g = 0;
        int i13 = i11 * i12;
        this.f37748c = new byte[i13];
        for (int i14 = 0; i14 < i13; i14++) {
            int i15 = iArr[i14];
            int i16 = (i15 >> 16) & KotlinVersion.MAX_COMPONENT_VALUE;
            int i17 = (i15 >> 7) & 510;
            this.f37748c[i14] = (byte) (((i16 + i17) + (i15 & KotlinVersion.MAX_COMPONENT_VALUE)) / 4);
        }
    }

    @Override // com.google.zxing.AbstractC12597c
    /* renamed from: b */
    public byte[] mo45738b() {
        int iM45740d = m45740d();
        int iM45737a = m45737a();
        int i11 = this.f37749d;
        if (iM45740d == i11 && iM45737a == this.f37750e) {
            return this.f37748c;
        }
        int i12 = iM45740d * iM45737a;
        byte[] bArr = new byte[i12];
        int i13 = (this.f37752g * i11) + this.f37751f;
        if (iM45740d == i11) {
            System.arraycopy(this.f37748c, i13, bArr, 0, i12);
            return bArr;
        }
        for (int i14 = 0; i14 < iM45737a; i14++) {
            System.arraycopy(this.f37748c, i13, bArr, i14 * iM45740d, iM45740d);
            i13 += this.f37749d;
        }
        return bArr;
    }

    @Override // com.google.zxing.AbstractC12597c
    /* renamed from: c */
    public byte[] mo45739c(int i11, byte[] bArr) {
        if (i11 < 0 || i11 >= m45737a()) {
            throw new IllegalArgumentException("Requested row is outside the image: ".concat(String.valueOf(i11)));
        }
        int iM45740d = m45740d();
        if (bArr == null || bArr.length < iM45740d) {
            bArr = new byte[iM45740d];
        }
        System.arraycopy(this.f37748c, ((i11 + this.f37752g) * this.f37749d) + this.f37751f, bArr, 0, iM45740d);
        return bArr;
    }
}
