package okio;

import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: okio.b0 */
/* loaded from: classes3.dex */
public final class C19776b0 implements InterfaceC19790i0 {

    /* renamed from: a */
    public final OutputStream f58413a;

    /* renamed from: b */
    public final C19804l0 f58414b;

    public C19776b0(OutputStream out, C19804l0 timeout) {
        Intrinsics.checkNotNullParameter(out, "out");
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        this.f58413a = out;
        this.f58414b = timeout;
    }

    @Override // okio.InterfaceC19790i0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f58413a.close();
    }

    @Override // okio.InterfaceC19790i0, java.io.Flushable
    public void flush() throws IOException {
        this.f58413a.flush();
    }

    @Override // okio.InterfaceC19790i0
    /* renamed from: l0 */
    public void mo16242l0(C19781e source, long j11) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        AbstractC19775b.m63719b(source.size(), 0L, j11);
        while (j11 > 0) {
            this.f58414b.mo63980f();
            C19786g0 c19786g0 = source.f58437a;
            Intrinsics.checkNotNull(c19786g0);
            int iMin = (int) Math.min(j11, c19786g0.f58458c - c19786g0.f58457b);
            this.f58413a.write(c19786g0.f58456a, c19786g0.f58457b, iMin);
            c19786g0.f58457b += iMin;
            long j12 = iMin;
            j11 -= j12;
            source.m63821i0(source.size() - j12);
            if (c19786g0.f58457b == c19786g0.f58458c) {
                source.f58437a = c19786g0.m63849b();
                C19788h0.m63856b(c19786g0);
            }
        }
    }

    @Override // okio.InterfaceC19790i0
    /* renamed from: o */
    public C19804l0 mo60811o() {
        return this.f58414b;
    }

    public String toString() {
        return "sink(" + this.f58413a + ')';
    }
}
