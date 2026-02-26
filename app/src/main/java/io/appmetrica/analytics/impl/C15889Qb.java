package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.AppMetricaConfig;

/* renamed from: io.appmetrica.analytics.impl.Qb */
/* loaded from: classes6.dex */
public final class C15889Qb extends C16019Vm {

    /* renamed from: c */
    public final AppMetricaConfig f46737c;

    public C15889Qb(@NonNull InterfaceC15792Ma interfaceC15792Ma, @NonNull AppMetricaConfig appMetricaConfig) {
        super(interfaceC15792Ma, appMetricaConfig.apiKey);
        this.f46737c = appMetricaConfig;
    }

    @Override // io.appmetrica.analytics.impl.C16019Vm
    @NonNull
    /* renamed from: a */
    public final InterfaceC15816Na mo54147a() {
        return this.f46989b.mo53900a().mo53901a(this.f46737c);
    }
}
