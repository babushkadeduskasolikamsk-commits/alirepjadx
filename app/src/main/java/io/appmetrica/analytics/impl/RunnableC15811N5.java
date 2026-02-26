package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.services.WaitForActivationDelayBarrier;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: io.appmetrica.analytics.impl.N5 */
/* loaded from: classes6.dex */
public final class RunnableC15811N5 implements Runnable {

    /* renamed from: a */
    public final List f46575a;

    /* renamed from: b */
    public final IHandlerExecutor f46576b = C16278ga.m54855h().m54876u().m53641a();

    /* renamed from: c */
    public final WaitForActivationDelayBarrier f46577c = C16278ga.m54855h().m54857a();

    public RunnableC15811N5(List list) {
        this.f46575a = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f46577c.subscribe(TimeUnit.SECONDS.toMillis(10L), this.f46576b, new C15787M5(this));
    }
}
