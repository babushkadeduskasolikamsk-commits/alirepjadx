package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.PluginErrorDetails;

/* renamed from: io.appmetrica.analytics.impl.fe */
/* loaded from: classes6.dex */
public final class RunnableC16257fe implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ PluginErrorDetails f47672a;

    /* renamed from: b */
    public final /* synthetic */ C16332ie f47673b;

    public RunnableC16257fe(C16332ie c16332ie, PluginErrorDetails pluginErrorDetails) {
        this.f47673b = c16332ie;
        this.f47672a = pluginErrorDetails;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((InterfaceC15744Ka) this.f47673b.f47913d.get()).getPluginExtension().reportUnhandledException(this.f47672a);
    }
}
