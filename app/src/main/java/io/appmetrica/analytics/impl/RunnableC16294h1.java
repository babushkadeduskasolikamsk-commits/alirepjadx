package io.appmetrica.analytics.impl;

import android.app.Activity;

/* renamed from: io.appmetrica.analytics.impl.h1 */
/* loaded from: classes6.dex */
public final class RunnableC16294h1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Activity f47795a;

    /* renamed from: b */
    public final /* synthetic */ C16444n1 f47796b;

    public RunnableC16294h1(C16444n1 c16444n1, Activity activity) {
        this.f47796b = c16444n1;
        this.f47795a = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C16444n1 c16444n1 = this.f47796b;
        C16288gk c16288gk = c16444n1.f48208i;
        Activity activity = this.f47795a;
        InterfaceC15520Ba interfaceC15520Ba = c16444n1.m55144c().f47137a;
        if (activity != null) {
            c16288gk.f47780f.m55095a(activity);
        }
        if (c16288gk.f47779e.m55368a(activity, EnumC16542r.PAUSED)) {
            interfaceC15520Ba.mo53673b(activity);
        }
    }
}
