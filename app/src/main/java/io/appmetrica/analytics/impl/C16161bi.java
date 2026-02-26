package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.RemoteException;
import io.appmetrica.analytics.internal.IAppMetricaService;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.bi */
/* loaded from: classes6.dex */
public final class C16161bi extends AbstractCallableC16109Zg {

    /* renamed from: e */
    public final C16035We f47396e;

    public C16161bi(@NotNull C16318i0 c16318i0, @Nullable InterfaceC16338ik interfaceC16338ik, @NotNull C16035We c16035We) {
        super(c16318i0, interfaceC16338ik);
        this.f47396e = c16035We;
    }

    @Override // io.appmetrica.analytics.impl.AbstractCallableC16109Zg
    /* renamed from: a */
    public final void mo54072a(@NotNull IAppMetricaService iAppMetricaService) throws RemoteException {
        Bundle bundle = new Bundle();
        C16035We c16035We = this.f47396e;
        synchronized (c16035We) {
            bundle.putParcelable("PROCESS_CFG_OBJ", c16035We);
        }
        iAppMetricaService.resumeUserSession(bundle);
    }
}
