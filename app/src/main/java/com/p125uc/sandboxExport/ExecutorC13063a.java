package com.p125uc.sandboxExport;

import com.p125uc.sandboxExport.PreStartup;
import java.util.concurrent.Executor;

/* renamed from: com.uc.sandboxExport.a */
/* loaded from: classes5.dex */
final class ExecutorC13063a implements Executor {

    /* renamed from: a */
    final /* synthetic */ PreStartup.ServiceConnectionC13059a f38763a;

    public ExecutorC13063a(PreStartup.ServiceConnectionC13059a serviceConnectionC13059a) {
        this.f38763a = serviceConnectionC13059a;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f38763a.f38734c.post(runnable);
    }
}
