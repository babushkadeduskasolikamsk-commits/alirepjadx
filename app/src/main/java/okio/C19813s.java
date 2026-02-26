package okio;

import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: okio.s */
/* loaded from: classes3.dex */
public class C19813s implements InterfaceC19802k0 {

    /* renamed from: a */
    public final InputStream f58549a;

    /* renamed from: b */
    public final C19804l0 f58550b;

    public C19813s(InputStream input, C19804l0 timeout) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        this.f58549a = input;
        this.f58550b = timeout;
    }

    @Override // okio.InterfaceC19802k0
    /* renamed from: Q1 */
    public long mo16137Q1(C19781e sink, long j11) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j11 == 0) {
            return 0L;
        }
        if (j11 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j11).toString());
        }
        try {
            this.f58550b.mo63980f();
            C19786g0 c19786g0M63833s0 = sink.m63833s0(1);
            int i11 = this.f58549a.read(c19786g0M63833s0.f58456a, c19786g0M63833s0.f58458c, (int) Math.min(j11, 8192 - c19786g0M63833s0.f58458c));
            if (i11 != -1) {
                c19786g0M63833s0.f58458c += i11;
                long j12 = i11;
                sink.m63821i0(sink.size() + j12);
                return j12;
            }
            if (c19786g0M63833s0.f58457b != c19786g0M63833s0.f58458c) {
                return -1L;
            }
            sink.f58437a = c19786g0M63833s0.m63849b();
            C19788h0.m63856b(c19786g0M63833s0);
            return -1L;
        } catch (AssertionError e11) {
            if (AbstractC19818x.m64010e(e11)) {
                throw new IOException(e11);
            }
            throw e11;
        }
    }

    @Override // okio.InterfaceC19802k0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f58549a.close();
    }

    @Override // okio.InterfaceC19802k0
    /* renamed from: o */
    public C19804l0 mo60810o() {
        return this.f58550b;
    }

    public String toString() {
        return "source(" + this.f58549a + ')';
    }
}
