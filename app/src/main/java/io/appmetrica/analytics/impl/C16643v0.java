package io.appmetrica.analytics.impl;

import android.location.Location;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.AdvIdentifiersResult;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.DeferredDeeplinkListener;
import io.appmetrica.analytics.DeferredDeeplinkParametersListener;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.StartupParamsCallback;
import java.util.List;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.v0 */
/* loaded from: classes6.dex */
public final class C16643v0 implements InterfaceC16653va {
    @Override // io.appmetrica.analytics.impl.InterfaceC16653va, io.appmetrica.analytics.impl.InterfaceC15516B6
    /* renamed from: a */
    public final void mo53660a(int i11, @NonNull Bundle bundle) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va
    @NonNull
    /* renamed from: c */
    public final InterfaceC15744Ka mo55417c(@NonNull ReporterConfig reporterConfig) {
        return new C15652Gh();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va, io.appmetrica.analytics.impl.InterfaceC16580sc
    public final void clearAppEnvironment() {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va
    @Nullable
    /* renamed from: d */
    public final String mo55418d() {
        return null;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va
    @Nullable
    /* renamed from: f */
    public final Map<String, String> mo55419f() {
        return null;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va
    @NonNull
    /* renamed from: g */
    public final AdvIdentifiersResult mo55420g() {
        AdvIdentifiersResult.Details details = AdvIdentifiersResult.Details.INTERNAL_ERROR;
        return new AdvIdentifiersResult(new AdvIdentifiersResult.AdvId(null, details, C15996V.f46948b), new AdvIdentifiersResult.AdvId(null, details, C15996V.f46948b), new AdvIdentifiersResult.AdvId(null, details, C15996V.f46948b));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va
    @NonNull
    public final C15910R9 getFeatures() {
        return new C15910R9();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va
    @Nullable
    /* renamed from: h */
    public final C16080Yb mo55421h() {
        C16280gc c16280gc = new C16280gc();
        return new C16080Yb(c16280gc, new C16750z7(c16280gc));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va, io.appmetrica.analytics.impl.InterfaceC16580sc
    public final void putAppEnvironmentValue(String str, String str2) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va, io.appmetrica.analytics.impl.InterfaceC16580sc
    public final void setDataSendingEnabled(boolean z11) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va, io.appmetrica.analytics.impl.InterfaceC16580sc
    public final void setUserProfileID(@Nullable String str) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va, io.appmetrica.analytics.impl.InterfaceC16580sc
    /* renamed from: a */
    public final void mo53664a(@Nullable Location location) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va
    /* renamed from: a */
    public final void mo55411a(@NonNull AppMetricaConfig appMetricaConfig, @NonNull AppMetricaConfig appMetricaConfig2) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va
    /* renamed from: a */
    public final void mo55412a(DeferredDeeplinkListener deferredDeeplinkListener) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va
    /* renamed from: a */
    public final void mo55413a(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va
    /* renamed from: a */
    public final void mo55414a(@NonNull ReporterConfig reporterConfig) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va, io.appmetrica.analytics.impl.InterfaceC16580sc
    /* renamed from: a */
    public final void mo53670a(String str, String str2) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va, io.appmetrica.analytics.impl.InterfaceC16580sc
    /* renamed from: a */
    public final void mo53672a(boolean z11) {
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va
    /* renamed from: a */
    public final void mo55415a(@NonNull StartupParamsCallback startupParamsCallback, @NonNull List<String> list) {
        startupParamsCallback.onRequestError(StartupParamsCallback.Reason.UNKNOWN, null);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16653va, io.appmetrica.analytics.impl.InterfaceC15792Ma
    @NonNull
    /* renamed from: a */
    public final InterfaceC15768La mo53900a() {
        return new C15727Jh();
    }
}
