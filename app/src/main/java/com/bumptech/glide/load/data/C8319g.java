package com.bumptech.glide.load.data;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.UByte;

/* renamed from: com.bumptech.glide.load.data.g */
/* loaded from: classes4.dex */
public final class C8319g extends FilterInputStream {

    /* renamed from: c */
    public static final byte[] f25619c;

    /* renamed from: d */
    public static final int f25620d;

    /* renamed from: e */
    public static final int f25621e;

    /* renamed from: a */
    public final byte f25622a;

    /* renamed from: b */
    public int f25623b;

    static {
        byte[] bArr = {-1, -31, 0, 28, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};
        f25619c = bArr;
        int length = bArr.length;
        f25620d = length;
        f25621e = length + 2;
    }

    public C8319g(InputStream inputStream, int i11) {
        super(inputStream);
        if (i11 >= -1 && i11 <= 8) {
            this.f25622a = (byte) i11;
            return;
        }
        throw new IllegalArgumentException("Cannot add invalid orientation: " + i11);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i11) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        int i11;
        int i12 = this.f25623b;
        int i13 = (i12 < 2 || i12 > (i11 = f25621e)) ? super.read() : i12 == i11 ? this.f25622a : f25619c[i12 - 2] & UByte.MAX_VALUE;
        if (i13 != -1) {
            this.f25623b++;
        }
        return i13;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j11) throws IOException {
        long jSkip = super.skip(j11);
        if (jSkip > 0) {
            this.f25623b = (int) (this.f25623b + jSkip);
        }
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        int i13;
        int i14 = this.f25623b;
        int i15 = f25621e;
        if (i14 > i15) {
            i13 = super.read(bArr, i11, i12);
        } else if (i14 == i15) {
            bArr[i11] = this.f25622a;
            i13 = 1;
        } else if (i14 < 2) {
            i13 = super.read(bArr, i11, 2 - i14);
        } else {
            int iMin = Math.min(i15 - i14, i12);
            System.arraycopy(f25619c, this.f25623b - 2, bArr, i11, iMin);
            i13 = iMin;
        }
        if (i13 > 0) {
            this.f25623b += i13;
        }
        return i13;
    }
}
