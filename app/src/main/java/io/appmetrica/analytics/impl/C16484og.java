package io.appmetrica.analytics.impl;

import android.os.RemoteException;
import io.appmetrica.analytics.internal.IAppMetricaService;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: io.appmetrica.analytics.impl.og */
/* loaded from: classes6.dex */
public class C16484og extends AbstractCallableC16109Zg {

    /* renamed from: e */
    public final C16061Xg f48301e;

    public C16484og(@NotNull C16318i0 c16318i0, @Nullable InterfaceC16338ik interfaceC16338ik, @NotNull C16061Xg c16061Xg) {
        super(c16318i0, interfaceC16338ik);
        this.f48301e = c16061Xg;
    }

    @Override // io.appmetrica.analytics.impl.AbstractCallableC16109Zg
    /* renamed from: a */
    public final void mo54535a(@Nullable Throwable th2) {
    }

    @Override // io.appmetrica.analytics.impl.AbstractCallableC16109Zg
    /* renamed from: a */
    public final void mo54072a(@NotNull IAppMetricaService iAppMetricaService) throws RemoteException {
        C16061Xg c16061Xg = this.f48301e;
        iAppMetricaService.reportData(c16061Xg.f47093c, c16061Xg.f47091a.m54273d(c16061Xg.f47095e.m54887c()));
    }
}
