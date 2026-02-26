package okhttp3.internal.cache;

import java.io.EOFException;
import java.io.IOException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okio.AbstractC19805m;
import okio.C19781e;
import okio.InterfaceC19790i0;

/* renamed from: okhttp3.internal.cache.d */
/* loaded from: classes3.dex */
public class C19705d extends AbstractC19805m {

    /* renamed from: b */
    public boolean f57992b;

    /* renamed from: c */
    public final Function1 f57993c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19705d(InterfaceC19790i0 delegate, Function1 onException) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(onException, "onException");
        this.f57993c = onException;
    }

    @Override // okio.AbstractC19805m, okio.InterfaceC19790i0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f57992b) {
            return;
        }
        try {
            super.close();
        } catch (IOException e11) {
            this.f57992b = true;
            this.f57993c.invoke(e11);
        }
    }

    @Override // okio.AbstractC19805m, okio.InterfaceC19790i0, java.io.Flushable
    public void flush() {
        if (this.f57992b) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e11) {
            this.f57992b = true;
            this.f57993c.invoke(e11);
        }
    }

    @Override // okio.AbstractC19805m, okio.InterfaceC19790i0
    /* renamed from: l0 */
    public void mo16242l0(C19781e source, long j11) throws EOFException {
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.f57992b) {
            source.skip(j11);
            return;
        }
        try {
            super.mo16242l0(source, j11);
        } catch (IOException e11) {
            this.f57992b = true;
            this.f57993c.invoke(e11);
        }
    }
}
