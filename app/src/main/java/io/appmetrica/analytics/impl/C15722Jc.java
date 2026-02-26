package io.appmetrica.analytics.impl;

import android.content.Intent;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServiceLifecycleObserver;

/* renamed from: io.appmetrica.analytics.impl.Jc */
/* loaded from: classes6.dex */
public final class C15722Jc implements InterfaceC15879Q1 {

    /* renamed from: a */
    public final /* synthetic */ ModuleServiceLifecycleObserver f46339a;

    public C15722Jc(ModuleServiceLifecycleObserver moduleServiceLifecycleObserver) {
        this.f46339a = moduleServiceLifecycleObserver;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15879Q1
    /* renamed from: a */
    public final void mo53816a(Intent intent) {
        this.f46339a.onFirstClientConnected();
    }
}
