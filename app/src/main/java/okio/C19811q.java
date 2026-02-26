package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import kotlin.UShort;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: okio.q */
/* loaded from: classes3.dex */
public final class C19811q implements InterfaceC19802k0 {

    /* renamed from: a */
    public byte f58540a;

    /* renamed from: b */
    public final C19784f0 f58541b;

    /* renamed from: c */
    public final Inflater f58542c;

    /* renamed from: d */
    public final C19812r f58543d;

    /* renamed from: e */
    public final CRC32 f58544e;

    public C19811q(InterfaceC19802k0 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        C19784f0 c19784f0 = new C19784f0(source);
        this.f58541b = c19784f0;
        Inflater inflater = new Inflater(true);
        this.f58542c = inflater;
        this.f58543d = new C19812r((InterfaceC19785g) c19784f0, inflater);
        this.f58544e = new CRC32();
    }

    @Override // okio.InterfaceC19802k0
    /* renamed from: Q1 */
    public long mo16137Q1(C19781e sink, long j11) throws IOException {
        C19811q c19811q;
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j11 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j11).toString());
        }
        if (j11 == 0) {
            return 0L;
        }
        if (this.f58540a == 0) {
            m63994b();
            this.f58540a = (byte) 1;
        }
        if (this.f58540a == 1) {
            long size = sink.size();
            long jMo16137Q1 = this.f58543d.mo16137Q1(sink, j11);
            if (jMo16137Q1 != -1) {
                m63996e(sink, size, jMo16137Q1);
                return jMo16137Q1;
            }
            c19811q = this;
            c19811q.f58540a = (byte) 2;
        } else {
            c19811q = this;
        }
        if (c19811q.f58540a == 2) {
            m63995c();
            c19811q.f58540a = (byte) 3;
            if (!c19811q.f58541b.mo63811c1()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    /* renamed from: a */
    public final void m63993a(String str, int i11, int i12) throws IOException {
        if (i12 == i11) {
            return;
        }
        String str2 = String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i12), Integer.valueOf(i11)}, 3));
        Intrinsics.checkNotNullExpressionValue(str2, "format(this, *args)");
        throw new IOException(str2);
    }

    /* renamed from: b */
    public final void m63994b() throws IOException {
        this.f58541b.mo63786I0(10L);
        byte bM63825n = this.f58541b.f58452b.m63825n(3L);
        boolean z11 = ((bM63825n >> 1) & 1) == 1;
        if (z11) {
            m63996e(this.f58541b.f58452b, 0L, 10L);
        }
        m63993a("ID1ID2", 8075, this.f58541b.readShort());
        this.f58541b.skip(8L);
        if (((bM63825n >> 2) & 1) == 1) {
            this.f58541b.mo63786I0(2L);
            if (z11) {
                m63996e(this.f58541b.f58452b, 0L, 2L);
            }
            long jMo63776C0 = this.f58541b.f58452b.mo63776C0() & UShort.MAX_VALUE;
            this.f58541b.mo63786I0(jMo63776C0);
            if (z11) {
                m63996e(this.f58541b.f58452b, 0L, jMo63776C0);
            }
            this.f58541b.skip(jMo63776C0);
        }
        if (((bM63825n >> 3) & 1) == 1) {
            long jM63844a = this.f58541b.m63844a((byte) 0);
            if (jM63844a == -1) {
                throw new EOFException();
            }
            if (z11) {
                m63996e(this.f58541b.f58452b, 0L, jM63844a + 1);
            }
            this.f58541b.skip(jM63844a + 1);
        }
        if (((bM63825n >> 4) & 1) == 1) {
            long jM63844a2 = this.f58541b.m63844a((byte) 0);
            if (jM63844a2 == -1) {
                throw new EOFException();
            }
            if (z11) {
                m63996e(this.f58541b.f58452b, 0L, jM63844a2 + 1);
            }
            this.f58541b.skip(jM63844a2 + 1);
        }
        if (z11) {
            m63993a("FHCRC", this.f58541b.mo63776C0(), (short) this.f58544e.getValue());
            this.f58544e.reset();
        }
    }

    /* renamed from: c */
    public final void m63995c() throws IOException {
        m63993a("CRC", this.f58541b.mo63782F1(), (int) this.f58544e.getValue());
        m63993a("ISIZE", this.f58541b.mo63782F1(), (int) this.f58542c.getBytesWritten());
    }

    @Override // okio.InterfaceC19802k0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f58543d.close();
    }

    /* renamed from: e */
    public final void m63996e(C19781e c19781e, long j11, long j12) {
        C19786g0 c19786g0 = c19781e.f58437a;
        Intrinsics.checkNotNull(c19786g0);
        while (true) {
            int i11 = c19786g0.f58458c;
            int i12 = c19786g0.f58457b;
            if (j11 < i11 - i12) {
                break;
            }
            j11 -= i11 - i12;
            c19786g0 = c19786g0.f58461f;
            Intrinsics.checkNotNull(c19786g0);
        }
        while (j12 > 0) {
            int iMin = (int) Math.min(c19786g0.f58458c - r7, j12);
            this.f58544e.update(c19786g0.f58456a, (int) (c19786g0.f58457b + j11), iMin);
            j12 -= iMin;
            c19786g0 = c19786g0.f58461f;
            Intrinsics.checkNotNull(c19786g0);
            j11 = 0;
        }
    }

    @Override // okio.InterfaceC19802k0
    /* renamed from: o */
    public C19804l0 mo60810o() {
        return this.f58541b.mo60810o();
    }
}
