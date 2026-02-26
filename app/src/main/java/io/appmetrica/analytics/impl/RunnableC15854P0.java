package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.AppMetricaConfig;

/* renamed from: io.appmetrica.analytics.impl.P0 */
/* loaded from: classes6.dex */
public final class RunnableC15854P0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Context f46646a;

    /* renamed from: b */
    public final /* synthetic */ AppMetricaConfig f46647b;

    /* renamed from: c */
    public final /* synthetic */ C16444n1 f46648c;

    public RunnableC15854P0(C16444n1 c16444n1, Context context, AppMetricaConfig appMetricaConfig) {
        this.f46648c = c16444n1;
        this.f46646a = context;
        this.f46647b = appMetricaConfig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C16568s0 c16568s0 = this.f46648c.f48200a;
        Context applicationContext = this.f46646a.getApplicationContext();
        c16568s0.getClass();
        C16543r0 c16543r0M55276a = C16543r0.m55276a(applicationContext);
        AppMetricaConfig appMetricaConfig = this.f46647b;
        c16543r0M55276a.m55300i().mo55411a(appMetricaConfig, this.f46648c.f48204e.m53729a(appMetricaConfig));
    }
}
