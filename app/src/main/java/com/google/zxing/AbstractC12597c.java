package com.google.zxing;

import kotlin.UByte;

/* renamed from: com.google.zxing.c */
/* loaded from: classes5.dex */
public abstract class AbstractC12597c {

    /* renamed from: a */
    public final int f37746a;

    /* renamed from: b */
    public final int f37747b;

    public AbstractC12597c(int i11, int i12) {
        this.f37746a = i11;
        this.f37747b = i12;
    }

    /* renamed from: a */
    public final int m45737a() {
        return this.f37747b;
    }

    /* renamed from: b */
    public abstract byte[] mo45738b();

    /* renamed from: c */
    public abstract byte[] mo45739c(int i11, byte[] bArr);

    /* renamed from: d */
    public final int m45740d() {
        return this.f37746a;
    }

    public final String toString() {
        int i11 = this.f37746a;
        byte[] bArrMo45739c = new byte[i11];
        StringBuilder sb2 = new StringBuilder(this.f37747b * (i11 + 1));
        for (int i12 = 0; i12 < this.f37747b; i12++) {
            bArrMo45739c = mo45739c(i12, bArrMo45739c);
            for (int i13 = 0; i13 < this.f37746a; i13++) {
                int i14 = bArrMo45739c[i13] & UByte.MAX_VALUE;
                sb2.append(i14 < 64 ? '#' : i14 < 128 ? '+' : i14 < 192 ? '.' : ' ');
            }
            sb2.append('\n');
        }
        return sb2.toString();
    }
}
