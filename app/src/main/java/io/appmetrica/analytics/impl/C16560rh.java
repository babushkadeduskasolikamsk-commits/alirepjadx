package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.coreapi.internal.backport.Provider;

/* renamed from: io.appmetrica.analytics.impl.rh */
/* loaded from: classes6.dex */
public final class C16560rh implements Provider {

    /* renamed from: a */
    public final /* synthetic */ C16568s0 f48501a;

    /* renamed from: b */
    public final /* synthetic */ Context f48502b;

    /* renamed from: c */
    public final /* synthetic */ ReporterConfig f48503c;

    public C16560rh(C16568s0 c16568s0, Context context, ReporterConfig reporterConfig) {
        this.f48501a = c16568s0;
        this.f48502b = context;
        this.f48503c = reporterConfig;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Provider
    public final Object get() {
        C16568s0 c16568s0 = this.f48501a;
        Context context = this.f48502b;
        ReporterConfig reporterConfig = this.f48503c;
        c16568s0.getClass();
        return C16543r0.m55276a(context).m55300i().mo55417c(reporterConfig);
    }
}
