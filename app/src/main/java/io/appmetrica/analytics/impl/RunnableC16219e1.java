package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AnrListener;

/* renamed from: io.appmetrica.analytics.impl.e1 */
/* loaded from: classes6.dex */
public final class RunnableC16219e1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AnrListener f47554a;

    /* renamed from: b */
    public final /* synthetic */ C16444n1 f47555b;

    public RunnableC16219e1(C16444n1 c16444n1, AnrListener anrListener) {
        this.f47555b = c16444n1;
        this.f47554a = anrListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C16444n1.m55112a(this.f47555b).mo53665a(this.f47554a);
    }
}
