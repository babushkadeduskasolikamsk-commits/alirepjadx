package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.ReporterConfig;

/* renamed from: io.appmetrica.analytics.impl.Jh */
/* loaded from: classes6.dex */
public final class C15727Jh implements InterfaceC15768La {
    @Override // io.appmetrica.analytics.impl.InterfaceC15768La, io.appmetrica.analytics.impl.InterfaceC15792Ma
    @NonNull
    /* renamed from: a */
    public final InterfaceC15768La mo53900a() {
        return this;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15768La
    @NonNull
    /* renamed from: b */
    public final InterfaceC15744Ka mo53904b(@NonNull ReporterConfig reporterConfig) {
        return new C15652Gh();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15768La
    /* renamed from: a */
    public final void mo53902a(@NonNull ReporterConfig reporterConfig) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15768La
    @NonNull
    /* renamed from: a */
    public final InterfaceC15520Ba mo53899a(@NonNull AppMetricaConfig appMetricaConfig, boolean z11) {
        return new C16280gc();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15768La
    @NonNull
    /* renamed from: a */
    public final InterfaceC15816Na mo53901a(@NonNull AppMetricaConfig appMetricaConfig) {
        return new C15652Gh();
    }
}
