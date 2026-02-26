package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.networktasks.internal.NetworkServiceLocator;
import io.appmetrica.analytics.networktasks.internal.NetworkTask;

/* renamed from: io.appmetrica.analytics.impl.hg */
/* loaded from: classes6.dex */
public final class C16309hg implements InterfaceC15969Tk {

    /* renamed from: a */
    public final C15803Ml f47834a;

    public C16309hg(@NonNull C15803Ml c15803Ml) {
        this.f47834a = c15803Ml;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15969Tk
    /* renamed from: a */
    public final void mo54299a() throws Throwable {
        NetworkTask networkTaskM54067c = this.f47834a.m54067c();
        if (networkTaskM54067c != null) {
            C16278ga.f47728C.getClass();
            NetworkServiceLocator.getInstance().getNetworkCore().startTask(networkTaskM54067c);
        }
    }
}
