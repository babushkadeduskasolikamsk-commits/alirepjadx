package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.Iterator;

/* renamed from: io.appmetrica.analytics.impl.p0 */
/* loaded from: classes6.dex */
public final class RunnableC16493p0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ RunnableC16518q0 f48318a;

    public RunnableC16493p0(RunnableC16518q0 runnableC16518q0) {
        this.f48318a = runnableC16518q0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f48318a.f48370a.f48451a;
        C16437mj c16437mj = AbstractC15824Ni.f46606a;
        synchronized (c16437mj) {
            try {
                c16437mj.f48164b = AbstractC15799Mh.f46542a.m54109a(context, "20799a27-fa80-4b36-b2db-0f8141f24180");
                Iterator it = c16437mj.f48163a.iterator();
                while (it.hasNext()) {
                    ((InterfaceC15720Ja) it.next()).mo53923a(c16437mj.f48164b);
                }
                c16437mj.f48163a.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
