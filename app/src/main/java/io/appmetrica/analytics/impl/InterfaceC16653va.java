package io.appmetrica.analytics.impl;

import android.location.Location;
import android.os.Bundle;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import io.appmetrica.analytics.AdvIdentifiersResult;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.DeferredDeeplinkListener;
import io.appmetrica.analytics.DeferredDeeplinkParametersListener;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.StartupParamsCallback;
import java.util.List;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.va */
/* loaded from: classes6.dex */
public interface InterfaceC16653va extends InterfaceC16580sc, InterfaceC15516B6, InterfaceC15792Ma {
    @NonNull
    /* renamed from: a */
    /* synthetic */ InterfaceC15768La mo53900a();

    /* renamed from: a */
    /* synthetic */ void mo53660a(int i11, @NonNull Bundle bundle);

    @Override // io.appmetrica.analytics.impl.InterfaceC16580sc
    /* renamed from: a */
    /* synthetic */ void mo53664a(@Nullable Location location);

    @WorkerThread
    /* renamed from: a */
    void mo55411a(@NonNull AppMetricaConfig appMetricaConfig, @NonNull AppMetricaConfig appMetricaConfig2);

    @WorkerThread
    /* renamed from: a */
    void mo55412a(DeferredDeeplinkListener deferredDeeplinkListener);

    @WorkerThread
    /* renamed from: a */
    void mo55413a(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener);

    @WorkerThread
    /* renamed from: a */
    void mo55414a(@NonNull ReporterConfig reporterConfig);

    @WorkerThread
    /* renamed from: a */
    void mo55415a(@NonNull StartupParamsCallback startupParamsCallback, @NonNull List<String> list);

    @Override // io.appmetrica.analytics.impl.InterfaceC16580sc
    /* renamed from: a */
    /* synthetic */ void mo53670a(String str, String str2);

    @Override // io.appmetrica.analytics.impl.InterfaceC16580sc
    /* renamed from: a */
    /* synthetic */ void mo53672a(boolean z11);

    @NonNull
    @WorkerThread
    /* renamed from: c */
    InterfaceC15744Ka mo55417c(@NonNull ReporterConfig reporterConfig);

    @Override // io.appmetrica.analytics.impl.InterfaceC16580sc
    /* synthetic */ void clearAppEnvironment();

    @Nullable
    @AnyThread
    /* renamed from: d */
    String mo55418d();

    @Nullable
    @AnyThread
    /* renamed from: f */
    Map<String, String> mo55419f();

    @NonNull
    @AnyThread
    /* renamed from: g */
    AdvIdentifiersResult mo55420g();

    @NonNull
    @AnyThread
    C15910R9 getFeatures();

    @Nullable
    @AnyThread
    /* renamed from: h */
    C16080Yb mo55421h();

    @Override // io.appmetrica.analytics.impl.InterfaceC16580sc
    /* synthetic */ void putAppEnvironmentValue(String str, String str2);

    @Override // io.appmetrica.analytics.impl.InterfaceC16580sc
    /* synthetic */ void setDataSendingEnabled(boolean z11);

    @Override // io.appmetrica.analytics.impl.InterfaceC16580sc
    /* synthetic */ void setUserProfileID(@Nullable String str);
}
