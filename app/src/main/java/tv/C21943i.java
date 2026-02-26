package tv;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: tv.i */
/* loaded from: classes4.dex */
public class C21943i extends FilterInputStream {

    /* renamed from: a */
    public int f65325a;

    public C21943i(InputStream inputStream) {
        super(inputStream);
        this.f65325a = Integer.MIN_VALUE;
    }

    /* renamed from: a */
    public final long m70047a(long j11) {
        int i11 = this.f65325a;
        if (i11 == 0) {
            return -1L;
        }
        return (i11 == Integer.MIN_VALUE || j11 <= ((long) i11)) ? j11 : i11;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        int i11 = this.f65325a;
        return i11 == Integer.MIN_VALUE ? super.available() : Math.min(i11, super.available());
    }

    /* renamed from: b */
    public final void m70048b(long j11) {
        int i11 = this.f65325a;
        if (i11 == Integer.MIN_VALUE || j11 == -1) {
            return;
        }
        this.f65325a = (int) (i11 - j11);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i11) {
        super.mark(i11);
        this.f65325a = i11;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (m70047a(1L) == -1) {
            return -1;
        }
        int i11 = super.read();
        m70048b(1L);
        return i11;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        super.reset();
        this.f65325a = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j11) throws IOException {
        long jM70047a = m70047a(j11);
        if (jM70047a == -1) {
            return 0L;
        }
        long jSkip = super.skip(jM70047a);
        m70048b(jSkip);
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        int iM70047a = (int) m70047a(i12);
        if (iM70047a == -1) {
            return -1;
        }
        int i13 = super.read(bArr, i11, iM70047a);
        m70048b(i13);
        return i13;
    }
}
