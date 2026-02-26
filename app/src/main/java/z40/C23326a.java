package z40;

import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import java.io.InputStream;
import x40.C22913g;

/* renamed from: z40.a */
/* loaded from: classes.dex */
public final class C23326a extends InputStream {

    /* renamed from: a */
    public final InputStream f69429a;

    /* renamed from: b */
    public final C22913g f69430b;

    /* renamed from: c */
    public final Timer f69431c;

    /* renamed from: e */
    public long f69433e;

    /* renamed from: d */
    public long f69432d = -1;

    /* renamed from: f */
    public long f69434f = -1;

    public C23326a(InputStream inputStream, C22913g c22913g, Timer timer) {
        this.f69431c = timer;
        this.f69429a = inputStream;
        this.f69430b = c22913g;
        this.f69433e = c22913g.m72577e();
    }

    /* renamed from: a */
    public final void m73797a(long j11) {
        long j12 = this.f69432d;
        if (j12 == -1) {
            this.f69432d = j11;
        } else {
            this.f69432d = j12 + j11;
        }
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        try {
            return this.f69429a.available();
        } catch (IOException e11) {
            this.f69430b.m72587u(this.f69431c.m43861c());
            AbstractC23333h.m73855d(this.f69430b);
            throw e11;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        long jM43861c = this.f69431c.m43861c();
        if (this.f69434f == -1) {
            this.f69434f = jM43861c;
        }
        try {
            this.f69429a.close();
            long j11 = this.f69432d;
            if (j11 != -1) {
                this.f69430b.m72585p(j11);
            }
            long j12 = this.f69433e;
            if (j12 != -1) {
                this.f69430b.m72588v(j12);
            }
            this.f69430b.m72587u(this.f69434f);
            this.f69430b.m72575b();
        } catch (IOException e11) {
            this.f69430b.m72587u(this.f69431c.m43861c());
            AbstractC23333h.m73855d(this.f69430b);
            throw e11;
        }
    }

    @Override // java.io.InputStream
    public void mark(int i11) {
        this.f69429a.mark(i11);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f69429a.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            int i11 = this.f69429a.read();
            long jM43861c = this.f69431c.m43861c();
            if (this.f69433e == -1) {
                this.f69433e = jM43861c;
            }
            if (i11 != -1 || this.f69434f != -1) {
                m73797a(1L);
                this.f69430b.m72585p(this.f69432d);
                return i11;
            }
            this.f69434f = jM43861c;
            this.f69430b.m72587u(jM43861c);
            this.f69430b.m72575b();
            return i11;
        } catch (IOException e11) {
            this.f69430b.m72587u(this.f69431c.m43861c());
            AbstractC23333h.m73855d(this.f69430b);
            throw e11;
        }
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        try {
            this.f69429a.reset();
        } catch (IOException e11) {
            this.f69430b.m72587u(this.f69431c.m43861c());
            AbstractC23333h.m73855d(this.f69430b);
            throw e11;
        }
    }

    @Override // java.io.InputStream
    public long skip(long j11) throws IOException {
        try {
            long jSkip = this.f69429a.skip(j11);
            long jM43861c = this.f69431c.m43861c();
            if (this.f69433e == -1) {
                this.f69433e = jM43861c;
            }
            if (jSkip == 0 && j11 != 0 && this.f69434f == -1) {
                this.f69434f = jM43861c;
                this.f69430b.m72587u(jM43861c);
                return jSkip;
            }
            m73797a(jSkip);
            this.f69430b.m72585p(this.f69432d);
            return jSkip;
        } catch (IOException e11) {
            this.f69430b.m72587u(this.f69431c.m43861c());
            AbstractC23333h.m73855d(this.f69430b);
            throw e11;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        try {
            int i13 = this.f69429a.read(bArr, i11, i12);
            long jM43861c = this.f69431c.m43861c();
            if (this.f69433e == -1) {
                this.f69433e = jM43861c;
            }
            if (i13 == -1 && this.f69434f == -1) {
                this.f69434f = jM43861c;
                this.f69430b.m72587u(jM43861c);
                this.f69430b.m72575b();
                return i13;
            }
            m73797a(i13);
            this.f69430b.m72585p(this.f69432d);
            return i13;
        } catch (IOException e11) {
            this.f69430b.m72587u(this.f69431c.m43861c());
            AbstractC23333h.m73855d(this.f69430b);
            throw e11;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            int i11 = this.f69429a.read(bArr);
            long jM43861c = this.f69431c.m43861c();
            if (this.f69433e == -1) {
                this.f69433e = jM43861c;
            }
            if (i11 == -1 && this.f69434f == -1) {
                this.f69434f = jM43861c;
                this.f69430b.m72587u(jM43861c);
                this.f69430b.m72575b();
                return i11;
            }
            m73797a(i11);
            this.f69430b.m72585p(this.f69432d);
            return i11;
        } catch (IOException e11) {
            this.f69430b.m72587u(this.f69431c.m43861c());
            AbstractC23333h.m73855d(this.f69430b);
            throw e11;
        }
    }
}
