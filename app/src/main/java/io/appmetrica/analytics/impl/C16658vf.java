package io.appmetrica.analytics.impl;

import androidx.annotation.WorkerThread;
import io.appmetrica.analytics.coreapi.internal.executors.InterruptionSafeThread;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* renamed from: io.appmetrica.analytics.impl.vf */
/* loaded from: classes6.dex */
public final class C16658vf implements InterfaceC16608tf {

    /* renamed from: a */
    public final /* synthetic */ C15525Bf f48781a;

    public C16658vf(C15525Bf c15525Bf) {
        this.f48781a = c15525Bf;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16608tf
    @WorkerThread
    /* renamed from: a */
    public final void mo55445a() {
        C15525Bf c15525Bf = this.f48781a;
        C16578sa c16578sa = c15525Bf.f45923b;
        C16633uf c16633uf = new C16633uf(c15525Bf);
        c16578sa.getClass();
        try {
            FutureTask futureTask = new FutureTask(new CallableC16553ra(c16578sa));
            C16278ga.f47728C.f47734d.f45885a.getClass();
            new InterruptionSafeThread(futureTask, "IAA-SHMSR-" + ThreadFactoryC16181cd.f47471a.incrementAndGet()).start();
            C15797Mf c15797Mf = (C15797Mf) futureTask.get(5L, TimeUnit.SECONDS);
            AbstractC16391kn.m55070a(c16578sa.f48554b);
            C15525Bf.m53683a(c15525Bf, c15797Mf, C15525Bf.m53682a(c15525Bf));
        } catch (Throwable th2) {
            try {
                c16633uf.mo54196a(th2);
            } finally {
                AbstractC16391kn.m55070a(c16578sa.f48554b);
            }
        }
    }
}
