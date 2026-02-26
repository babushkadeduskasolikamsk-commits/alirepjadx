package io.appmetrica.analytics.impl;

import androidx.annotation.WorkerThread;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.zf */
/* loaded from: classes6.dex */
public final class C16758zf implements InterfaceC15916Rf {

    /* renamed from: a */
    public final /* synthetic */ C15525Bf f48928a;

    public C16758zf(C15525Bf c15525Bf) {
        this.f48928a = c15525Bf;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15916Rf
    @WorkerThread
    /* renamed from: a */
    public final void mo54195a(@Nullable C15797Mf c15797Mf) {
        C15525Bf c15525Bf = this.f48928a;
        C15525Bf.m53683a(c15525Bf, c15797Mf, (InterfaceC16608tf) c15525Bf.f45926e.getValue());
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15916Rf
    @WorkerThread
    /* renamed from: a */
    public final void mo54196a(@NotNull Throwable th2) {
        C15525Bf c15525Bf = this.f48928a;
        C15525Bf.m53683a(c15525Bf, null, (InterfaceC16608tf) c15525Bf.f45926e.getValue());
    }
}
