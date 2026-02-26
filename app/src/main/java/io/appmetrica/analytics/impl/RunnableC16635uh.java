package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.ReporterConfig;

/* renamed from: io.appmetrica.analytics.impl.uh */
/* loaded from: classes6.dex */
public final class RunnableC16635uh implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ ReporterConfig f48702a;

    /* renamed from: b */
    public final /* synthetic */ C15627Fh f48703b;

    public RunnableC16635uh(C15627Fh c15627Fh, ReporterConfig reporterConfig) {
        this.f48703b = c15627Fh;
        this.f48702a = reporterConfig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C15627Fh c15627Fh = this.f48703b;
        ReporterConfig reporterConfig = this.f48702a;
        C16568s0 c16568s0 = c15627Fh.f46110a;
        Context context = c15627Fh.f46113d;
        c16568s0.getClass();
        C16543r0.m55276a(context).m55300i().mo55414a(reporterConfig);
    }
}
