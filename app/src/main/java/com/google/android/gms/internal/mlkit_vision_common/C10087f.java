package com.google.android.gms.internal.mlkit_vision_common;

import java.io.OutputStream;

/* renamed from: com.google.android.gms.internal.mlkit_vision_common.f */
/* loaded from: classes5.dex */
public final class C10087f extends OutputStream {

    /* renamed from: a */
    public long f30554a = 0;

    /* renamed from: a */
    public final long m36532a() {
        return this.f30554a;
    }

    @Override // java.io.OutputStream
    public final void write(int i11) {
        this.f30554a++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f30554a += bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i11, int i12) {
        int length;
        int i13;
        if (i11 >= 0 && i11 <= (length = bArr.length) && i12 >= 0 && (i13 = i11 + i12) <= length && i13 >= 0) {
            this.f30554a += i12;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
