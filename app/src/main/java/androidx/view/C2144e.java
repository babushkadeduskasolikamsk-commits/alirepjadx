package androidx.view;

import java.io.Closeable;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.JobKt__JobKt;

/* renamed from: androidx.lifecycle.e */
/* loaded from: classes.dex */
public final class C2144e implements Closeable, InterfaceC18448n0 {

    /* renamed from: a */
    public final CoroutineContext f7806a;

    public C2144e(CoroutineContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f7806a = context;
    }

    @Override // kotlinx.coroutines.InterfaceC18448n0
    /* renamed from: D0 */
    public CoroutineContext mo10269D0() {
        return this.f7806a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        JobKt__JobKt.m58201d(mo10269D0(), null, 1, null);
    }
}
