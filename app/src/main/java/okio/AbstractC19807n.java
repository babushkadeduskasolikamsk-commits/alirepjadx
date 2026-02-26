package okio;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: okio.n */
/* loaded from: classes3.dex */
public abstract class AbstractC19807n implements InterfaceC19802k0 {

    /* renamed from: a */
    public final InterfaceC19802k0 f58533a;

    public AbstractC19807n(InterfaceC19802k0 delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f58533a = delegate;
    }

    @Override // okio.InterfaceC19802k0
    /* renamed from: Q1 */
    public long mo16137Q1(C19781e sink, long j11) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        return this.f58533a.mo16137Q1(sink, j11);
    }

    /* renamed from: a */
    public final InterfaceC19802k0 m63985a() {
        return this.f58533a;
    }

    @Override // okio.InterfaceC19802k0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f58533a.close();
    }

    @Override // okio.InterfaceC19802k0
    /* renamed from: o */
    public C19804l0 mo60810o() {
        return this.f58533a.mo60810o();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.f58533a + ')';
    }
}
