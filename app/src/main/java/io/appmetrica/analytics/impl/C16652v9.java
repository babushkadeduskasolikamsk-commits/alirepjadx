package io.appmetrica.analytics.impl;

import android.os.Handler;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.InterruptionSafeThread;
import io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.v9 */
/* loaded from: classes6.dex */
public final class C16652v9 implements ExecutorProvider {

    /* renamed from: a */
    public final C15504Aj f48759a;

    /* renamed from: b */
    public final IHandlerExecutor f48760b;

    public C16652v9() {
        C15504Aj c15504AjM54876u = C16278ga.m54855h().m54876u();
        this.f48759a = c15504AjM54876u;
        this.f48760b = c15504AjM54876u.m53643c();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider
    @NotNull
    public final IHandlerExecutor getDefaultExecutor() {
        return this.f48759a.m53641a();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider
    @NotNull
    public final InterruptionSafeThread getInterruptionThread(@NotNull String str, @NotNull String str2, @NotNull Runnable runnable) {
        return new InterruptionSafeThread(runnable, (str + '-' + str2) + "-" + ThreadFactoryC16181cd.f47471a.incrementAndGet());
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider
    @NotNull
    public final IHandlerExecutor getModuleExecutor() {
        return this.f48760b;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider
    @NotNull
    public final IHandlerExecutor getSupportIOExecutor() {
        C15504Aj c15504Aj = this.f48759a;
        if (c15504Aj.f45890f == null) {
            synchronized (c15504Aj) {
                try {
                    if (c15504Aj.f45890f == null) {
                        c15504Aj.f45885a.getClass();
                        HandlerThreadC15959Ta handlerThreadC15959TaM55542a = C16677w9.m55542a("IAA-SIO");
                        c15504Aj.f45890f = new C16677w9(handlerThreadC15959TaM55542a, handlerThreadC15959TaM55542a.getLooper(), new Handler(handlerThreadC15959TaM55542a.getLooper()));
                    }
                } finally {
                }
            }
        }
        return c15504Aj.f45890f;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider
    @NotNull
    public final Executor getUiExecutor() {
        return this.f48759a.m53646f();
    }
}
