package com.google.firebase.encoders.proto;

import java.io.OutputStream;

/* renamed from: com.google.firebase.encoders.proto.a */
/* loaded from: classes.dex */
public final class C12089a extends OutputStream {

    /* renamed from: a */
    public long f36429a = 0;

    /* renamed from: a */
    public long m43452a() {
        return this.f36429a;
    }

    @Override // java.io.OutputStream
    public void write(int i11) {
        this.f36429a++;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        this.f36429a += bArr.length;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i11, int i12) {
        int i13;
        if (i11 >= 0 && i11 <= bArr.length && i12 >= 0 && (i13 = i11 + i12) <= bArr.length && i13 >= 0) {
            this.f36429a += i12;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
