package okio;

import java.util.zip.CRC32;
import java.util.zip.Deflater;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: okio.p */
/* loaded from: classes6.dex */
public final class C19810p implements InterfaceC19790i0 {

    /* renamed from: a */
    public final C19782e0 f58535a;

    /* renamed from: b */
    public final Deflater f58536b;

    /* renamed from: c */
    public final C19787h f58537c;

    /* renamed from: d */
    public boolean f58538d;

    /* renamed from: e */
    public final CRC32 f58539e;

    public C19810p(InterfaceC19790i0 sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        C19782e0 c19782e0 = new C19782e0(sink);
        this.f58535a = c19782e0;
        Deflater deflater = new Deflater(-1, true);
        this.f58536b = deflater;
        this.f58537c = new C19787h(c19782e0, deflater);
        this.f58539e = new CRC32();
        C19781e c19781e = c19782e0.f58448b;
        c19781e.writeShort(8075);
        c19781e.writeByte(8);
        c19781e.writeByte(0);
        c19781e.writeInt(0);
        c19781e.writeByte(0);
        c19781e.writeByte(0);
    }

    /* renamed from: a */
    public final void m63991a(C19781e c19781e, long j11) {
        C19786g0 c19786g0 = c19781e.f58437a;
        Intrinsics.checkNotNull(c19786g0);
        while (j11 > 0) {
            int iMin = (int) Math.min(j11, c19786g0.f58458c - c19786g0.f58457b);
            this.f58539e.update(c19786g0.f58456a, c19786g0.f58457b, iMin);
            j11 -= iMin;
            c19786g0 = c19786g0.f58461f;
            Intrinsics.checkNotNull(c19786g0);
        }
    }

    /* renamed from: b */
    public final void m63992b() {
        this.f58535a.m63843a((int) this.f58539e.getValue());
        this.f58535a.m63843a((int) this.f58536b.getBytesRead());
    }

    @Override // okio.InterfaceC19790i0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f58538d) {
            return;
        }
        try {
            this.f58537c.m63855b();
            m63992b();
            th = null;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.f58536b.end();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        try {
            this.f58535a.close();
        } catch (Throwable th4) {
            if (th == null) {
                th = th4;
            }
        }
        this.f58538d = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // okio.InterfaceC19790i0, java.io.Flushable
    public void flush() {
        this.f58537c.flush();
    }

    @Override // okio.InterfaceC19790i0
    /* renamed from: l0 */
    public void mo16242l0(C19781e source, long j11) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (j11 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j11).toString());
        }
        if (j11 == 0) {
            return;
        }
        m63991a(source, j11);
        this.f58537c.mo16242l0(source, j11);
    }

    @Override // okio.InterfaceC19790i0
    /* renamed from: o */
    public C19804l0 mo60811o() {
        return this.f58535a.mo60811o();
    }
}
