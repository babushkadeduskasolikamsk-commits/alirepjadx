package com.bumptech.glide.load.data;

import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8337b;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: com.bumptech.glide.load.data.c */
/* loaded from: classes4.dex */
public final class C8315c extends OutputStream {

    /* renamed from: a */
    public final OutputStream f25612a;

    /* renamed from: b */
    public byte[] f25613b;

    /* renamed from: c */
    public InterfaceC8337b f25614c;

    /* renamed from: d */
    public int f25615d;

    public C8315c(OutputStream outputStream, InterfaceC8337b interfaceC8337b) {
        this(outputStream, interfaceC8337b, 65536);
    }

    /* renamed from: a */
    public final void m31366a() throws IOException {
        int i11 = this.f25615d;
        if (i11 > 0) {
            this.f25612a.write(this.f25613b, 0, i11);
            this.f25615d = 0;
        }
    }

    /* renamed from: b */
    public final void m31367b() throws IOException {
        if (this.f25615d == this.f25613b.length) {
            m31366a();
        }
    }

    /* renamed from: c */
    public final void m31368c() {
        byte[] bArr = this.f25613b;
        if (bArr != null) {
            this.f25614c.put(bArr);
            this.f25613b = null;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.f25612a.close();
            m31368c();
        } catch (Throwable th2) {
            this.f25612a.close();
            throw th2;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        m31366a();
        this.f25612a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i11) throws IOException {
        byte[] bArr = this.f25613b;
        int i12 = this.f25615d;
        this.f25615d = i12 + 1;
        bArr[i12] = (byte) i11;
        m31367b();
    }

    public C8315c(OutputStream outputStream, InterfaceC8337b interfaceC8337b, int i11) {
        this.f25612a = outputStream;
        this.f25614c = interfaceC8337b;
        this.f25613b = (byte[]) interfaceC8337b.mo31449b(i11, byte[].class);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i11, int i12) throws IOException {
        int i13 = 0;
        do {
            int i14 = i12 - i13;
            int i15 = i11 + i13;
            int i16 = this.f25615d;
            if (i16 == 0 && i14 >= this.f25613b.length) {
                this.f25612a.write(bArr, i15, i14);
                return;
            }
            int iMin = Math.min(i14, this.f25613b.length - i16);
            System.arraycopy(bArr, i15, this.f25613b, this.f25615d, iMin);
            this.f25615d += iMin;
            i13 += iMin;
            m31367b();
        } while (i13 < i12);
    }
}
