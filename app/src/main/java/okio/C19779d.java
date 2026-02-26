package okio;

import java.io.EOFException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: okio.d */
/* loaded from: classes6.dex */
public final class C19779d implements InterfaceC19790i0 {
    @Override // okio.InterfaceC19790i0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // okio.InterfaceC19790i0, java.io.Flushable
    public void flush() {
    }

    @Override // okio.InterfaceC19790i0
    /* renamed from: l0 */
    public void mo16242l0(C19781e source, long j11) throws EOFException {
        Intrinsics.checkNotNullParameter(source, "source");
        source.skip(j11);
    }

    @Override // okio.InterfaceC19790i0
    /* renamed from: o */
    public C19804l0 mo60811o() {
        return C19804l0.f58522e;
    }
}
