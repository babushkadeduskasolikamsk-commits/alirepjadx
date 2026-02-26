package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.PluginErrorDetails;

/* renamed from: io.appmetrica.analytics.impl.C0 */
/* loaded from: classes6.dex */
public final class RunnableC15535C0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C15585E0 f45945a;

    /* renamed from: b */
    public final /* synthetic */ String f45946b;

    /* renamed from: c */
    public final /* synthetic */ String f45947c;

    /* renamed from: d */
    public final /* synthetic */ PluginErrorDetails f45948d;

    public RunnableC15535C0(C15585E0 c15585e0, String str, String str2, PluginErrorDetails pluginErrorDetails) {
        this.f45945a = c15585e0;
        this.f45946b = str;
        this.f45947c = str2;
        this.f45948d = pluginErrorDetails;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C15585E0.m53760a(this.f45945a).getPluginExtension().reportError(this.f45946b, this.f45947c, this.f45948d);
    }
}
