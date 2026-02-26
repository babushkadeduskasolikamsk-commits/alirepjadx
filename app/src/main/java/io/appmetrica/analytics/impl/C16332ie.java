package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreapi.internal.backport.Provider;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.plugins.IPluginReporter;
import io.appmetrica.analytics.plugins.PluginErrorDetails;
import java.util.Collection;

/* renamed from: io.appmetrica.analytics.impl.ie */
/* loaded from: classes6.dex */
public final class C16332ie implements IPluginReporter {

    /* renamed from: a */
    public final C16407le f47910a = new C16407le();

    /* renamed from: b */
    public final C16432me f47911b = new C16432me();

    /* renamed from: c */
    public final ICommonExecutor f47912c;

    /* renamed from: d */
    public final Provider f47913d;

    public C16332ie(@NonNull ICommonExecutor iCommonExecutor, @NonNull Provider<InterfaceC15744Ka> provider) {
        this.f47912c = iCommonExecutor;
        this.f47913d = provider;
    }

    @Override // io.appmetrica.analytics.plugins.IPluginReporter
    public final void reportError(@NonNull PluginErrorDetails pluginErrorDetails, @Nullable String str) {
        C16407le c16407le = this.f47910a;
        c16407le.f48097a.mo53754a(pluginErrorDetails);
        if (c16407le.f48099c.mo53754a((Collection<Object>) (pluginErrorDetails != null ? pluginErrorDetails.getStacktrace() : null)).f48365a) {
            this.f47911b.getClass();
            this.f47912c.execute(new RunnableC16282ge(this, pluginErrorDetails, str));
        }
    }

    @Override // io.appmetrica.analytics.plugins.IPluginReporter
    public final void reportUnhandledException(@NonNull PluginErrorDetails pluginErrorDetails) {
        this.f47910a.f48097a.mo53754a(pluginErrorDetails);
        this.f47911b.getClass();
        this.f47912c.execute(new RunnableC16257fe(this, pluginErrorDetails));
    }

    @Override // io.appmetrica.analytics.plugins.IPluginReporter
    public final void reportError(@NonNull String str, @Nullable String str2, @Nullable PluginErrorDetails pluginErrorDetails) {
        this.f47910a.f48098b.mo53754a(str);
        this.f47911b.getClass();
        this.f47912c.execute(new RunnableC16307he(this, str, str2, pluginErrorDetails));
    }
}
