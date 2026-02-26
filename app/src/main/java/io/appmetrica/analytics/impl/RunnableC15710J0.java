package io.appmetrica.analytics.impl;

import android.content.Intent;

/* renamed from: io.appmetrica.analytics.impl.J0 */
/* loaded from: classes6.dex */
public final class RunnableC15710J0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Intent f46303a;

    /* renamed from: b */
    public final /* synthetic */ C16444n1 f46304b;

    public RunnableC15710J0(C16444n1 c16444n1, Intent intent) {
        this.f46304b = c16444n1;
        this.f46303a = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C16750z7 c16750z7 = this.f46304b.m55144c().f47138b;
        Intent intent = this.f46303a;
        c16750z7.getClass();
        if (intent != null) {
            c16750z7.m55612a(intent.getDataString(), false);
        }
    }
}
