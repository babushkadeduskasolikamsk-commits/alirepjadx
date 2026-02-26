package p807z7;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import p211f8.C14453b;

/* renamed from: z7.e */
/* loaded from: classes4.dex */
public class C23348e extends FilterInputStream {

    /* renamed from: a */
    public C14453b f69511a;

    public C23348e(InputStream inputStream, C14453b c14453b) {
        super(inputStream);
        this.f69511a = c14453b;
    }

    /* renamed from: a */
    public final int m73884a(int i11) {
        if (i11 < 0) {
            this.f69511a.f42763c = System.currentTimeMillis();
        }
        return i11;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        int i13;
        if (this.f69511a.f42762b > 0) {
            return m73884a(super.read(bArr, i11, i12));
        }
        int i14 = super.read(bArr, i11, 1);
        this.f69511a.f42762b = System.currentTimeMillis();
        if (i14 > 0 && (i13 = super.read(bArr, i11 + 1, i12 - 1)) > 0) {
            i14 += i13;
        }
        return m73884a(i14);
    }
}
