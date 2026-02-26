package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrierCallback;
import java.util.Iterator;

/* renamed from: io.appmetrica.analytics.impl.M5 */
/* loaded from: classes6.dex */
public final class C15787M5 implements ActivationBarrierCallback {

    /* renamed from: a */
    public final /* synthetic */ RunnableC15811N5 f46489a;

    public C15787M5(RunnableC15811N5 runnableC15811N5) {
        this.f46489a = runnableC15811N5;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrierCallback
    public final void onWaitFinished() {
        Iterator it = this.f46489a.f46575a.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }
}
