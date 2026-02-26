package io.appmetrica.analytics.impl;

import android.os.Handler;
import java.util.concurrent.Executor;

/* renamed from: io.appmetrica.analytics.impl.yj */
/* loaded from: classes6.dex */
public final class ExecutorC16737yj implements Executor {

    /* renamed from: a */
    public final /* synthetic */ Handler f48910a;

    public ExecutorC16737yj(Handler handler) {
        this.f48910a = handler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f48910a.post(runnable);
    }
}
