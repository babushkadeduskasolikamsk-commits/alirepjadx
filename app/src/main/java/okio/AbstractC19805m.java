package okio;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: okio.m */
/* loaded from: classes3.dex */
public abstract class AbstractC19805m implements InterfaceC19790i0 {

    /* renamed from: a */
    public final InterfaceC19790i0 f58526a;

    public AbstractC19805m(InterfaceC19790i0 delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f58526a = delegate;
    }

    @Override // okio.InterfaceC19790i0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f58526a.close();
    }

    @Override // okio.InterfaceC19790i0, java.io.Flushable
    public void flush() {
        this.f58526a.flush();
    }

    @Override // okio.InterfaceC19790i0
    /* renamed from: l0 */
    public void mo16242l0(C19781e source, long j11) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f58526a.mo16242l0(source, j11);
    }

    @Override // okio.InterfaceC19790i0
    /* renamed from: o */
    public C19804l0 mo60811o() {
        return this.f58526a.mo60811o();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.f58526a + ')';
    }
}
