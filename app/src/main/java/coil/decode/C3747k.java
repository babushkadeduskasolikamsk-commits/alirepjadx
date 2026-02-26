package coil.decode;

import com.p125uc.webview.export.extension.UCCore;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: coil.decode.k */
/* loaded from: classes3.dex */
public final class C3747k extends InputStream {

    /* renamed from: a */
    public final InputStream f12769a;

    /* renamed from: b */
    public int f12770b = UCCore.VERIFY_POLICY_QUICK;

    public C3747k(InputStream inputStream) {
        this.f12769a = inputStream;
    }

    /* renamed from: a */
    public final int m16158a(int i11) {
        if (i11 == -1) {
            this.f12770b = 0;
        }
        return i11;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f12770b;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f12769a.close();
    }

    @Override // java.io.InputStream
    public int read() {
        return m16158a(this.f12769a.read());
    }

    @Override // java.io.InputStream
    public long skip(long j11) {
        return this.f12769a.skip(j11);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return m16158a(this.f12769a.read(bArr));
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) {
        return m16158a(this.f12769a.read(bArr, i11, i12));
    }
}
