package io.appmetrica.analytics.impl;

import android.content.Intent;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServiceLifecycleObserver;

/* renamed from: io.appmetrica.analytics.impl.Kc */
/* loaded from: classes6.dex */
public final class C15746Kc implements InterfaceC15879Q1 {

    /* renamed from: a */
    public final /* synthetic */ ModuleServiceLifecycleObserver f46390a;

    public C15746Kc(ModuleServiceLifecycleObserver moduleServiceLifecycleObserver) {
        this.f46390a = moduleServiceLifecycleObserver;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15879Q1
    /* renamed from: a */
    public final void mo53816a(Intent intent) {
        this.f46390a.onAllClientsDisconnected();
    }
}
