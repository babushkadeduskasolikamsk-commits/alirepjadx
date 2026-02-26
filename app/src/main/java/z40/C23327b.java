package z40;

import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import java.io.OutputStream;
import x40.C22913g;

/* renamed from: z40.b */
/* loaded from: classes.dex */
public final class C23327b extends OutputStream {

    /* renamed from: a */
    public final OutputStream f69435a;

    /* renamed from: b */
    public final Timer f69436b;

    /* renamed from: c */
    public C22913g f69437c;

    /* renamed from: d */
    public long f69438d = -1;

    public C23327b(OutputStream outputStream, C22913g c22913g, Timer timer) {
        this.f69435a = outputStream;
        this.f69437c = c22913g;
        this.f69436b = timer;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        long j11 = this.f69438d;
        if (j11 != -1) {
            this.f69437c.m72582m(j11);
        }
        this.f69437c.m72586t(this.f69436b.m43861c());
        try {
            this.f69435a.close();
        } catch (IOException e11) {
            this.f69437c.m72587u(this.f69436b.m43861c());
            AbstractC23333h.m73855d(this.f69437c);
            throw e11;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        try {
            this.f69435a.flush();
        } catch (IOException e11) {
            this.f69437c.m72587u(this.f69436b.m43861c());
            AbstractC23333h.m73855d(this.f69437c);
            throw e11;
        }
    }

    @Override // java.io.OutputStream
    public void write(int i11) throws IOException {
        try {
            this.f69435a.write(i11);
            long j11 = this.f69438d + 1;
            this.f69438d = j11;
            this.f69437c.m72582m(j11);
        } catch (IOException e11) {
            this.f69437c.m72587u(this.f69436b.m43861c());
            AbstractC23333h.m73855d(this.f69437c);
            throw e11;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        try {
            this.f69435a.write(bArr);
            long length = this.f69438d + bArr.length;
            this.f69438d = length;
            this.f69437c.m72582m(length);
        } catch (IOException e11) {
            this.f69437c.m72587u(this.f69436b.m43861c());
            AbstractC23333h.m73855d(this.f69437c);
            throw e11;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i11, int i12) throws IOException {
        try {
            this.f69435a.write(bArr, i11, i12);
            long j11 = this.f69438d + i12;
            this.f69438d = j11;
            this.f69437c.m72582m(j11);
        } catch (IOException e11) {
            this.f69437c.m72587u(this.f69436b.m43861c());
            AbstractC23333h.m73855d(this.f69437c);
            throw e11;
        }
    }
}
