package androidx.datastore.preferences.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;
import kotlin.UByte;

/* renamed from: androidx.datastore.preferences.protobuf.x */
/* loaded from: classes3.dex */
public class C1935x extends InputStream {

    /* renamed from: a */
    public Iterator f6892a;

    /* renamed from: b */
    public ByteBuffer f6893b;

    /* renamed from: c */
    public int f6894c = 0;

    /* renamed from: d */
    public int f6895d;

    /* renamed from: e */
    public int f6896e;

    /* renamed from: f */
    public boolean f6897f;

    /* renamed from: g */
    public byte[] f6898g;

    /* renamed from: h */
    public int f6899h;

    /* renamed from: i */
    public long f6900i;

    public C1935x(Iterable iterable) {
        this.f6892a = iterable.iterator();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.f6894c++;
        }
        this.f6895d = -1;
        if (m9088a()) {
            return;
        }
        this.f6893b = AbstractC1933w.f6886e;
        this.f6895d = 0;
        this.f6896e = 0;
        this.f6900i = 0L;
    }

    /* renamed from: a */
    public final boolean m9088a() {
        this.f6895d++;
        if (!this.f6892a.hasNext()) {
            return false;
        }
        ByteBuffer byteBuffer = (ByteBuffer) this.f6892a.next();
        this.f6893b = byteBuffer;
        this.f6896e = byteBuffer.position();
        if (this.f6893b.hasArray()) {
            this.f6897f = true;
            this.f6898g = this.f6893b.array();
            this.f6899h = this.f6893b.arrayOffset();
        } else {
            this.f6897f = false;
            this.f6900i = AbstractC1908j1.m8869k(this.f6893b);
            this.f6898g = null;
        }
        return true;
    }

    /* renamed from: b */
    public final void m9089b(int i11) {
        int i12 = this.f6896e + i11;
        this.f6896e = i12;
        if (i12 == this.f6893b.limit()) {
            m9088a();
        }
    }

    @Override // java.io.InputStream
    public int read() {
        if (this.f6895d == this.f6894c) {
            return -1;
        }
        if (this.f6897f) {
            int i11 = this.f6898g[this.f6896e + this.f6899h] & UByte.MAX_VALUE;
            m9089b(1);
            return i11;
        }
        int iM8881w = AbstractC1908j1.m8881w(this.f6896e + this.f6900i) & UByte.MAX_VALUE;
        m9089b(1);
        return iM8881w;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) {
        if (this.f6895d == this.f6894c) {
            return -1;
        }
        int iLimit = this.f6893b.limit();
        int i13 = this.f6896e;
        int i14 = iLimit - i13;
        if (i12 > i14) {
            i12 = i14;
        }
        if (this.f6897f) {
            System.arraycopy(this.f6898g, i13 + this.f6899h, bArr, i11, i12);
            m9089b(i12);
            return i12;
        }
        int iPosition = this.f6893b.position();
        AbstractC1937y.m9097c(this.f6893b, this.f6896e);
        this.f6893b.get(bArr, i11, i12);
        AbstractC1937y.m9097c(this.f6893b, iPosition);
        m9089b(i12);
        return i12;
    }
}
