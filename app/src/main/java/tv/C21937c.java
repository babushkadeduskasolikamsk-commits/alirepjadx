package tv;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: tv.c */
/* loaded from: classes.dex */
public final class C21937c extends FilterInputStream {

    /* renamed from: a */
    public final long f65313a;

    /* renamed from: b */
    public int f65314b;

    public C21937c(InputStream inputStream, long j11) {
        super(inputStream);
        this.f65313a = j11;
    }

    /* renamed from: b */
    public static InputStream m70035b(InputStream inputStream, long j11) {
        return new C21937c(inputStream, j11);
    }

    /* renamed from: a */
    public final int m70036a(int i11) throws IOException {
        if (i11 >= 0) {
            this.f65314b += i11;
            return i11;
        }
        if (this.f65313a - this.f65314b <= 0) {
            return i11;
        }
        throw new IOException("Failed to read all expected data, expected: " + this.f65313a + ", but read: " + this.f65314b);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        return (int) Math.max(this.f65313a - this.f65314b, ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() {
        int i11;
        i11 = super.read();
        m70036a(i11 >= 0 ? 1 : -1);
        return i11;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i11, int i12) {
        return m70036a(super.read(bArr, i11, i12));
    }
}
