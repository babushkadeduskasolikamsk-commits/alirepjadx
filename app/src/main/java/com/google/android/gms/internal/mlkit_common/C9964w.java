package com.google.android.gms.internal.mlkit_common;

import java.io.OutputStream;

/* renamed from: com.google.android.gms.internal.mlkit_common.w */
/* loaded from: classes5.dex */
public final class C9964w extends OutputStream {

    /* renamed from: a */
    public long f30281a = 0;

    /* renamed from: a */
    public final long m36418a() {
        return this.f30281a;
    }

    @Override // java.io.OutputStream
    public final void write(int i11) {
        this.f30281a++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f30281a += bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i11, int i12) {
        int length;
        int i13;
        if (i11 >= 0 && i11 <= (length = bArr.length) && i12 >= 0 && (i13 = i11 + i12) <= length && i13 >= 0) {
            this.f30281a += i12;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
