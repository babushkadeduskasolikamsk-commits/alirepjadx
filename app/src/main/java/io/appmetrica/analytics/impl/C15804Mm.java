package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.RemoteException;
import io.appmetrica.analytics.internal.IAppMetricaService;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.Mm */
/* loaded from: classes6.dex */
public final class C15804Mm extends AbstractCallableC16109Zg {

    /* renamed from: e */
    public final int f46567e;

    /* renamed from: f */
    public final Bundle f46568f;

    public C15804Mm(@NotNull C16318i0 c16318i0, @Nullable InterfaceC16338ik interfaceC16338ik, int i11, @NotNull Bundle bundle) {
        super(c16318i0, interfaceC16338ik);
        this.f46567e = i11;
        this.f46568f = bundle;
    }

    @Override // io.appmetrica.analytics.impl.AbstractCallableC16109Zg
    /* renamed from: a */
    public final void mo54072a(@NotNull IAppMetricaService iAppMetricaService) throws RemoteException {
        iAppMetricaService.reportData(this.f46567e, this.f46568f);
    }
}
