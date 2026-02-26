package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.PluginErrorDetails;

/* renamed from: io.appmetrica.analytics.impl.he */
/* loaded from: classes6.dex */
public final class RunnableC16307he implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f47826a;

    /* renamed from: b */
    public final /* synthetic */ String f47827b;

    /* renamed from: c */
    public final /* synthetic */ PluginErrorDetails f47828c;

    /* renamed from: d */
    public final /* synthetic */ C16332ie f47829d;

    public RunnableC16307he(C16332ie c16332ie, String str, String str2, PluginErrorDetails pluginErrorDetails) {
        this.f47829d = c16332ie;
        this.f47826a = str;
        this.f47827b = str2;
        this.f47828c = pluginErrorDetails;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((InterfaceC15744Ka) this.f47829d.f47913d.get()).getPluginExtension().reportError(this.f47826a, this.f47827b, this.f47828c);
    }
}
