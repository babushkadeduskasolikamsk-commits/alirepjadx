package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.ReporterConfig;

/* renamed from: io.appmetrica.analytics.impl.La */
/* loaded from: classes6.dex */
public interface InterfaceC15768La extends InterfaceC15792Ma {
    @NonNull
    @WorkerThread
    /* renamed from: a */
    InterfaceC15520Ba mo53899a(@NonNull AppMetricaConfig appMetricaConfig, boolean z11);

    @Override // io.appmetrica.analytics.impl.InterfaceC15792Ma
    @NonNull
    /* renamed from: a */
    /* synthetic */ InterfaceC15768La mo53900a();

    @NonNull
    /* renamed from: a */
    InterfaceC15816Na mo53901a(@NonNull AppMetricaConfig appMetricaConfig);

    /* renamed from: a */
    void mo53902a(@NonNull ReporterConfig reporterConfig);

    @NonNull
    /* renamed from: b */
    InterfaceC15744Ka mo53904b(@NonNull ReporterConfig reporterConfig);
}
