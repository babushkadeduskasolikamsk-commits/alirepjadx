package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.PluginErrorDetails;

/* renamed from: io.appmetrica.analytics.impl.B0 */
/* loaded from: classes6.dex */
public final class RunnableC15510B0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C15585E0 f45898a;

    /* renamed from: b */
    public final /* synthetic */ PluginErrorDetails f45899b;

    /* renamed from: c */
    public final /* synthetic */ String f45900c;

    public RunnableC15510B0(C15585E0 c15585e0, PluginErrorDetails pluginErrorDetails, String str) {
        this.f45898a = c15585e0;
        this.f45899b = pluginErrorDetails;
        this.f45900c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C15585E0.m53760a(this.f45898a).getPluginExtension().reportError(this.f45899b, this.f45900c);
    }
}
