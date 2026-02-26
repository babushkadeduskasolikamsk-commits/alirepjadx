package okio.internal;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.AbstractC19807n;
import okio.C19781e;
import okio.InterfaceC19802k0;

/* renamed from: okio.internal.f */
/* loaded from: classes6.dex */
public final class C19797f extends AbstractC19807n {

    /* renamed from: b */
    public final long f58494b;

    /* renamed from: c */
    public final boolean f58495c;

    /* renamed from: d */
    public long f58496d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19797f(InterfaceC19802k0 delegate, long j11, boolean z11) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f58494b = j11;
        this.f58495c = z11;
    }

    @Override // okio.AbstractC19807n, okio.InterfaceC19802k0
    /* renamed from: Q1 */
    public long mo16137Q1(C19781e sink, long j11) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long j12 = this.f58496d;
        long j13 = this.f58494b;
        if (j12 > j13) {
            j11 = 0;
        } else if (this.f58495c) {
            long j14 = j13 - j12;
            if (j14 == 0) {
                return -1L;
            }
            j11 = Math.min(j11, j14);
        }
        long jMo16137Q1 = super.mo16137Q1(sink, j11);
        if (jMo16137Q1 != -1) {
            this.f58496d += jMo16137Q1;
        }
        long j15 = this.f58496d;
        long j16 = this.f58494b;
        if ((j15 >= j16 || jMo16137Q1 != -1) && j15 <= j16) {
            return jMo16137Q1;
        }
        if (jMo16137Q1 > 0 && j15 > j16) {
            m63948b(sink, sink.size() - (this.f58496d - this.f58494b));
        }
        throw new IOException("expected " + this.f58494b + " bytes but got " + this.f58496d);
    }

    /* renamed from: b */
    public final void m63948b(C19781e c19781e, long j11) {
        C19781e c19781e2 = new C19781e();
        c19781e2.mo63828o0(c19781e);
        c19781e.mo16242l0(c19781e2, j11);
        c19781e2.m63806a();
    }
}
