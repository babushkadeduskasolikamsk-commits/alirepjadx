package okio;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: okio.e0 */
/* loaded from: classes3.dex */
public final class C19782e0 implements InterfaceC19783f {

    /* renamed from: a */
    public final InterfaceC19790i0 f58447a;

    /* renamed from: b */
    public final C19781e f58448b;

    /* renamed from: c */
    public boolean f58449c;

    public C19782e0(InterfaceC19790i0 sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.f58447a = sink;
        this.f58448b = new C19781e();
    }

    @Override // okio.InterfaceC19783f
    /* renamed from: J0 */
    public InterfaceC19783f mo63788J0(long j11) {
        if (this.f58449c) {
            throw new IllegalStateException("closed");
        }
        this.f58448b.mo63788J0(j11);
        return mo63797R();
    }

    @Override // okio.InterfaceC19783f
    /* renamed from: M1 */
    public InterfaceC19783f mo63792M1(ByteString byteString) {
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        if (this.f58449c) {
            throw new IllegalStateException("closed");
        }
        this.f58448b.mo63792M1(byteString);
        return mo63797R();
    }

    @Override // okio.InterfaceC19783f
    /* renamed from: R */
    public InterfaceC19783f mo63797R() {
        if (this.f58449c) {
            throw new IllegalStateException("closed");
        }
        long jM63814e = this.f58448b.m63814e();
        if (jM63814e > 0) {
            this.f58447a.mo16242l0(this.f58448b, jM63814e);
        }
        return this;
    }

    @Override // okio.InterfaceC19783f
    /* renamed from: Z1 */
    public OutputStream mo63805Z1() {
        return new a();
    }

    /* renamed from: a */
    public InterfaceC19783f m63843a(int i11) {
        if (this.f58449c) {
            throw new IllegalStateException("closed");
        }
        this.f58448b.m63804Z0(i11);
        return mo63797R();
    }

    @Override // okio.InterfaceC19790i0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f58449c) {
            return;
        }
        try {
            if (this.f58448b.size() > 0) {
                InterfaceC19790i0 interfaceC19790i0 = this.f58447a;
                C19781e c19781e = this.f58448b;
                interfaceC19790i0.mo16242l0(c19781e, c19781e.size());
            }
            th = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.f58447a.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.f58449c = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // okio.InterfaceC19783f
    /* renamed from: f */
    public C19781e mo63815f() {
        return this.f58448b;
    }

    @Override // okio.InterfaceC19783f
    /* renamed from: f0 */
    public InterfaceC19783f mo63816f0(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        if (this.f58449c) {
            throw new IllegalStateException("closed");
        }
        this.f58448b.mo63816f0(string);
        return mo63797R();
    }

    @Override // okio.InterfaceC19783f, okio.InterfaceC19790i0, java.io.Flushable
    public void flush() {
        if (this.f58449c) {
            throw new IllegalStateException("closed");
        }
        if (this.f58448b.size() > 0) {
            InterfaceC19790i0 interfaceC19790i0 = this.f58447a;
            C19781e c19781e = this.f58448b;
            interfaceC19790i0.mo16242l0(c19781e, c19781e.size());
        }
        this.f58447a.flush();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f58449c;
    }

    @Override // okio.InterfaceC19790i0
    /* renamed from: l0 */
    public void mo16242l0(C19781e source, long j11) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.f58449c) {
            throw new IllegalStateException("closed");
        }
        this.f58448b.mo16242l0(source, j11);
        mo63797R();
    }

    @Override // okio.InterfaceC19783f
    /* renamed from: n0 */
    public InterfaceC19783f mo63826n0(String string, int i11, int i12) {
        Intrinsics.checkNotNullParameter(string, "string");
        if (this.f58449c) {
            throw new IllegalStateException("closed");
        }
        this.f58448b.mo63826n0(string, i11, i12);
        return mo63797R();
    }

    @Override // okio.InterfaceC19790i0
    /* renamed from: o */
    public C19804l0 mo60811o() {
        return this.f58447a.mo60811o();
    }

    @Override // okio.InterfaceC19783f
    /* renamed from: o0 */
    public long mo63828o0(InterfaceC19802k0 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        long j11 = 0;
        while (true) {
            long jMo16137Q1 = source.mo16137Q1(this.f58448b, 8192L);
            if (jMo16137Q1 == -1) {
                return j11;
            }
            j11 += jMo16137Q1;
            mo63797R();
        }
    }

    public String toString() {
        return "buffer(" + this.f58447a + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.f58449c) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.f58448b.write(source);
        mo63797R();
        return iWrite;
    }

    @Override // okio.InterfaceC19783f
    public InterfaceC19783f writeByte(int i11) {
        if (this.f58449c) {
            throw new IllegalStateException("closed");
        }
        this.f58448b.writeByte(i11);
        return mo63797R();
    }

    @Override // okio.InterfaceC19783f
    public InterfaceC19783f writeInt(int i11) {
        if (this.f58449c) {
            throw new IllegalStateException("closed");
        }
        this.f58448b.writeInt(i11);
        return mo63797R();
    }

    @Override // okio.InterfaceC19783f
    public InterfaceC19783f writeShort(int i11) {
        if (this.f58449c) {
            throw new IllegalStateException("closed");
        }
        this.f58448b.writeShort(i11);
        return mo63797R();
    }

    @Override // okio.InterfaceC19783f
    /* renamed from: x1 */
    public InterfaceC19783f mo63838x1(long j11) {
        if (this.f58449c) {
            throw new IllegalStateException("closed");
        }
        this.f58448b.mo63838x1(j11);
        return mo63797R();
    }

    @Override // okio.InterfaceC19783f
    /* renamed from: z1 */
    public InterfaceC19783f mo63841z1(String string, Charset charset) {
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (this.f58449c) {
            throw new IllegalStateException("closed");
        }
        this.f58448b.mo63841z1(string, charset);
        return mo63797R();
    }

    /* renamed from: okio.e0$a */
    /* loaded from: classes6.dex */
    public static final class a extends OutputStream {
        public a() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws Throwable {
            C19782e0.this.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
            C19782e0 c19782e0 = C19782e0.this;
            if (c19782e0.f58449c) {
                return;
            }
            c19782e0.flush();
        }

        public String toString() {
            return C19782e0.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i11) throws IOException {
            C19782e0 c19782e0 = C19782e0.this;
            if (c19782e0.f58449c) {
                throw new IOException("closed");
            }
            c19782e0.f58448b.writeByte((byte) i11);
            C19782e0.this.mo63797R();
        }

        @Override // java.io.OutputStream
        public void write(byte[] data, int i11, int i12) throws IOException {
            Intrinsics.checkNotNullParameter(data, "data");
            C19782e0 c19782e0 = C19782e0.this;
            if (!c19782e0.f58449c) {
                c19782e0.f58448b.write(data, i11, i12);
                C19782e0.this.mo63797R();
                return;
            }
            throw new IOException("closed");
        }
    }

    @Override // okio.InterfaceC19783f
    public InterfaceC19783f write(byte[] source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!this.f58449c) {
            this.f58448b.write(source);
            return mo63797R();
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.InterfaceC19783f
    public InterfaceC19783f write(byte[] source, int i11, int i12) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!this.f58449c) {
            this.f58448b.write(source, i11, i12);
            return mo63797R();
        }
        throw new IllegalStateException("closed");
    }
}
