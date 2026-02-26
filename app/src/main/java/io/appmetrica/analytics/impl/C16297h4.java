package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.AppMetrica;
import io.appmetrica.analytics.internal.CounterConfiguration;

/* renamed from: io.appmetrica.analytics.impl.h4 */
/* loaded from: classes6.dex */
public class C16297h4 {

    /* renamed from: a */
    public final C16035We f47798a;

    /* renamed from: b */
    public final CounterConfiguration f47799b;

    public C16297h4(C16035We c16035We, CounterConfiguration counterConfiguration) {
        this.f47798a = c16035We;
        this.f47799b = counterConfiguration;
    }

    @Nullable
    /* renamed from: a */
    public static C16297h4 m54910a(@NonNull Context context, @NonNull Bundle bundle) {
        C16035We c16035We;
        String str = C16035We.f47022c;
        if (bundle != null) {
            try {
                c16035We = (C16035We) bundle.getParcelable("PROCESS_CFG_OBJ");
            } catch (Throwable unused) {
            }
        } else {
            c16035We = null;
        }
        CounterConfiguration counterConfigurationFromBundle = CounterConfiguration.fromBundle(bundle);
        if (counterConfigurationFromBundle == null || c16035We == null || !context.getPackageName().equals(c16035We.f47023a.getAsString("PROCESS_CFG_PACKAGE_NAME")) || c16035We.f47023a.getAsInteger("PROCESS_CFG_SDK_API_LEVEL").intValue() != AppMetrica.getLibraryApiLevel()) {
            return null;
        }
        return new C16297h4(c16035We, counterConfigurationFromBundle);
    }

    @NonNull
    /* renamed from: b */
    public final CounterConfiguration m54912b() {
        return this.f47799b;
    }

    public final String toString() {
        return "ClientConfiguration{mProcessConfiguration=" + this.f47798a + ", mCounterConfiguration=" + this.f47799b + '}';
    }

    @NonNull
    /* renamed from: a */
    public final C16035We m54911a() {
        return this.f47798a;
    }
}
