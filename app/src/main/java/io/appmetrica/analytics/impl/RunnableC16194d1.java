package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.StartupParamsCallback;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.d1 */
/* loaded from: classes6.dex */
public final class RunnableC16194d1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Context f47499a;

    /* renamed from: b */
    public final /* synthetic */ StartupParamsCallback f47500b;

    /* renamed from: c */
    public final /* synthetic */ List f47501c;

    /* renamed from: d */
    public final /* synthetic */ C16444n1 f47502d;

    public RunnableC16194d1(C16444n1 c16444n1, Context context, StartupParamsCallback startupParamsCallback, List list) {
        this.f47502d = c16444n1;
        this.f47499a = context;
        this.f47500b = startupParamsCallback;
        this.f47501c = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C16568s0 c16568s0 = this.f47502d.f48200a;
        Context applicationContext = this.f47499a.getApplicationContext();
        c16568s0.getClass();
        C16543r0 c16543r0M55276a = C16543r0.m55276a(applicationContext);
        c16543r0M55276a.m55300i().mo55415a(this.f47500b, this.f47501c);
    }
}
