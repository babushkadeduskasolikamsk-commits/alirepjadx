package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.PluginErrorDetails;

/* renamed from: io.appmetrica.analytics.impl.D0 */
/* loaded from: classes6.dex */
public final class RunnableC15560D0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C15585E0 f45978a;

    /* renamed from: b */
    public final /* synthetic */ PluginErrorDetails f45979b;

    public RunnableC15560D0(C15585E0 c15585e0, PluginErrorDetails pluginErrorDetails) {
        this.f45978a = c15585e0;
        this.f45979b = pluginErrorDetails;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C15585E0.m53760a(this.f45978a).getPluginExtension().reportUnhandledException(this.f45979b);
    }
}
