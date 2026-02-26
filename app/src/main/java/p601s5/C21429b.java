package p601s5;

import java.io.IOException;
import java.io.InputStream;

/* renamed from: s5.b */
/* loaded from: classes3.dex */
public class C21429b extends InputStream {

    /* renamed from: a */
    public InputStream f63450a;

    /* renamed from: b */
    public long f63451b = 0;

    public C21429b(InputStream inputStream) {
        this.f63450a = null;
        if (inputStream == null) {
            throw new NullPointerException("input stream cannot be null");
        }
        this.f63450a = inputStream;
    }

    /* renamed from: a */
    public long m68798a() {
        return this.f63451b;
    }

    @Override // java.io.InputStream
    public int read() {
        this.f63451b++;
        return this.f63450a.read();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        int i13 = this.f63450a.read(bArr, i11, i12);
        if (i13 != -1) {
            this.f63451b += i13;
        }
        return i13;
    }
}
