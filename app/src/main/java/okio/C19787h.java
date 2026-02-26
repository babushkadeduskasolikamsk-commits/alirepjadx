package okio;

import java.util.zip.Deflater;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: okio.h */
/* loaded from: classes6.dex */
public final class C19787h implements InterfaceC19790i0 {

    /* renamed from: a */
    public final InterfaceC19783f f58463a;

    /* renamed from: b */
    public final Deflater f58464b;

    /* renamed from: c */
    public boolean f58465c;

    public C19787h(InterfaceC19783f sink, Deflater deflater) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(deflater, "deflater");
        this.f58463a = sink;
        this.f58464b = deflater;
    }

    /* renamed from: a */
    public final void m63854a(boolean z11) {
        C19786g0 c19786g0M63833s0;
        int iDeflate;
        C19781e c19781eMo63815f = this.f58463a.mo63815f();
        while (true) {
            c19786g0M63833s0 = c19781eMo63815f.m63833s0(1);
            if (z11) {
                Deflater deflater = this.f58464b;
                byte[] bArr = c19786g0M63833s0.f58456a;
                int i11 = c19786g0M63833s0.f58458c;
                iDeflate = deflater.deflate(bArr, i11, 8192 - i11, 2);
            } else {
                Deflater deflater2 = this.f58464b;
                byte[] bArr2 = c19786g0M63833s0.f58456a;
                int i12 = c19786g0M63833s0.f58458c;
                iDeflate = deflater2.deflate(bArr2, i12, 8192 - i12);
            }
            if (iDeflate > 0) {
                c19786g0M63833s0.f58458c += iDeflate;
                c19781eMo63815f.m63821i0(c19781eMo63815f.size() + iDeflate);
                this.f58463a.mo63797R();
            } else if (this.f58464b.needsInput()) {
                break;
            }
        }
        if (c19786g0M63833s0.f58457b == c19786g0M63833s0.f58458c) {
            c19781eMo63815f.f58437a = c19786g0M63833s0.m63849b();
            C19788h0.m63856b(c19786g0M63833s0);
        }
    }

    /* renamed from: b */
    public final void m63855b() {
        this.f58464b.finish();
        m63854a(false);
    }

    @Override // okio.InterfaceC19790i0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f58465c) {
            return;
        }
        try {
            m63855b();
            th = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.f58464b.end();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        try {
            this.f58463a.close();
        } catch (Throwable th4) {
            if (th == null) {
                th = th4;
            }
        }
        this.f58465c = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // okio.InterfaceC19790i0, java.io.Flushable
    public void flush() {
        m63854a(true);
        this.f58463a.flush();
    }

    @Override // okio.InterfaceC19790i0
    /* renamed from: l0 */
    public void mo16242l0(C19781e source, long j11) {
        Intrinsics.checkNotNullParameter(source, "source");
        AbstractC19775b.m63719b(source.size(), 0L, j11);
        while (j11 > 0) {
            C19786g0 c19786g0 = source.f58437a;
            Intrinsics.checkNotNull(c19786g0);
            int iMin = (int) Math.min(j11, c19786g0.f58458c - c19786g0.f58457b);
            this.f58464b.setInput(c19786g0.f58456a, c19786g0.f58457b, iMin);
            m63854a(false);
            long j12 = iMin;
            source.m63821i0(source.size() - j12);
            int i11 = c19786g0.f58457b + iMin;
            c19786g0.f58457b = i11;
            if (i11 == c19786g0.f58458c) {
                source.f58437a = c19786g0.m63849b();
                C19788h0.m63856b(c19786g0);
            }
            j11 -= j12;
        }
    }

    @Override // okio.InterfaceC19790i0
    /* renamed from: o */
    public C19804l0 mo60811o() {
        return this.f58463a.mo60811o();
    }

    public String toString() {
        return "DeflaterSink(" + this.f58463a + ')';
    }
}
