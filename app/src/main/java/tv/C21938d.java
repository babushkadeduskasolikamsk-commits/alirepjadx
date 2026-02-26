package tv;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* renamed from: tv.d */
/* loaded from: classes4.dex */
public final class C21938d extends InputStream {

    /* renamed from: c */
    public static final Queue f65315c = AbstractC21946l.m70061g(0);

    /* renamed from: a */
    public InputStream f65316a;

    /* renamed from: b */
    public IOException f65317b;

    /* renamed from: b */
    public static C21938d m70037b(InputStream inputStream) {
        C21938d c21938d;
        Queue queue = f65315c;
        synchronized (queue) {
            c21938d = (C21938d) queue.poll();
        }
        if (c21938d == null) {
            c21938d = new C21938d();
        }
        c21938d.m70040e(inputStream);
        return c21938d;
    }

    /* renamed from: a */
    public IOException m70038a() {
        return this.f65317b;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f65316a.available();
    }

    /* renamed from: c */
    public void m70039c() {
        this.f65317b = null;
        this.f65316a = null;
        Queue queue = f65315c;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f65316a.close();
    }

    /* renamed from: e */
    public void m70040e(InputStream inputStream) {
        this.f65316a = inputStream;
    }

    @Override // java.io.InputStream
    public void mark(int i11) {
        this.f65316a.mark(i11);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f65316a.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            return this.f65316a.read();
        } catch (IOException e11) {
            this.f65317b = e11;
            throw e11;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.f65316a.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j11) throws IOException {
        try {
            return this.f65316a.skip(j11);
        } catch (IOException e11) {
            this.f65317b = e11;
            throw e11;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            return this.f65316a.read(bArr);
        } catch (IOException e11) {
            this.f65317b = e11;
            throw e11;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        try {
            return this.f65316a.read(bArr, i11, i12);
        } catch (IOException e11) {
            this.f65317b = e11;
            throw e11;
        }
    }
}
