package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: okio.r */
/* loaded from: classes3.dex */
public final class C19812r implements InterfaceC19802k0 {

    /* renamed from: a */
    public final InterfaceC19785g f58545a;

    /* renamed from: b */
    public final Inflater f58546b;

    /* renamed from: c */
    public int f58547c;

    /* renamed from: d */
    public boolean f58548d;

    public C19812r(InterfaceC19785g source, Inflater inflater) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.f58545a = source;
        this.f58546b = inflater;
    }

    @Override // okio.InterfaceC19802k0
    /* renamed from: Q1 */
    public long mo16137Q1(C19781e sink, long j11) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        do {
            long jM63997a = m63997a(sink, j11);
            if (jM63997a > 0) {
                return jM63997a;
            }
            if (this.f58546b.finished() || this.f58546b.needsDictionary()) {
                return -1L;
            }
        } while (!this.f58545a.mo63811c1());
        throw new EOFException("source exhausted prematurely");
    }

    /* renamed from: a */
    public final long m63997a(C19781e sink, long j11) throws DataFormatException, IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j11 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j11).toString());
        }
        if (this.f58548d) {
            throw new IllegalStateException("closed");
        }
        if (j11 == 0) {
            return 0L;
        }
        try {
            C19786g0 c19786g0M63833s0 = sink.m63833s0(1);
            int iMin = (int) Math.min(j11, 8192 - c19786g0M63833s0.f58458c);
            m63998b();
            int iInflate = this.f58546b.inflate(c19786g0M63833s0.f58456a, c19786g0M63833s0.f58458c, iMin);
            m63999c();
            if (iInflate > 0) {
                c19786g0M63833s0.f58458c += iInflate;
                long j12 = iInflate;
                sink.m63821i0(sink.size() + j12);
                return j12;
            }
            if (c19786g0M63833s0.f58457b == c19786g0M63833s0.f58458c) {
                sink.f58437a = c19786g0M63833s0.m63849b();
                C19788h0.m63856b(c19786g0M63833s0);
            }
            return 0L;
        } catch (DataFormatException e11) {
            throw new IOException(e11);
        }
    }

    /* renamed from: b */
    public final boolean m63998b() {
        if (!this.f58546b.needsInput()) {
            return false;
        }
        if (this.f58545a.mo63811c1()) {
            return true;
        }
        C19786g0 c19786g0 = this.f58545a.mo63815f().f58437a;
        Intrinsics.checkNotNull(c19786g0);
        int i11 = c19786g0.f58458c;
        int i12 = c19786g0.f58457b;
        int i13 = i11 - i12;
        this.f58547c = i13;
        this.f58546b.setInput(c19786g0.f58456a, i12, i13);
        return false;
    }

    /* renamed from: c */
    public final void m63999c() {
        int i11 = this.f58547c;
        if (i11 == 0) {
            return;
        }
        int remaining = i11 - this.f58546b.getRemaining();
        this.f58547c -= remaining;
        this.f58545a.skip(remaining);
    }

    @Override // okio.InterfaceC19802k0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f58548d) {
            return;
        }
        this.f58546b.end();
        this.f58548d = true;
        this.f58545a.close();
    }

    @Override // okio.InterfaceC19802k0
    /* renamed from: o */
    public C19804l0 mo60810o() {
        return this.f58545a.mo60810o();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C19812r(InterfaceC19802k0 source, Inflater inflater) {
        this(AbstractC19818x.m64009d(source), inflater);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
    }
}
