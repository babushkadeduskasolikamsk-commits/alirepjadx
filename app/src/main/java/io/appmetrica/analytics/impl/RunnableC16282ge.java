package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.PluginErrorDetails;

/* renamed from: io.appmetrica.analytics.impl.ge */
/* loaded from: classes6.dex */
public final class RunnableC16282ge implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ PluginErrorDetails f47760a;

    /* renamed from: b */
    public final /* synthetic */ String f47761b;

    /* renamed from: c */
    public final /* synthetic */ C16332ie f47762c;

    public RunnableC16282ge(C16332ie c16332ie, PluginErrorDetails pluginErrorDetails, String str) {
        this.f47762c = c16332ie;
        this.f47760a = pluginErrorDetails;
        this.f47761b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((InterfaceC15744Ka) this.f47762c.f47913d.get()).getPluginExtension().reportError(this.f47760a, this.f47761b);
    }
}
