package com.google.firebase.crashlytics.internal.concurrency;

import com.google.android.gms.tasks.Task;
import i10.AbstractC15274l;
import i10.InterfaceC15256c;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* renamed from: com.google.firebase.crashlytics.internal.concurrency.e */
/* loaded from: classes5.dex */
public class ExecutorC12034e implements Executor {

    /* renamed from: a */
    public final ExecutorService f36376a;

    /* renamed from: b */
    public final Object f36377b = new Object();

    /* renamed from: c */
    public Task f36378c = AbstractC15274l.m53186e(null);

    public ExecutorC12034e(ExecutorService executorService) {
        this.f36376a = executorService;
    }

    /* renamed from: a */
    public static /* synthetic */ Task m43392a(Runnable runnable, Task task) {
        runnable.run();
        return AbstractC15274l.m53186e(null);
    }

    /* renamed from: b */
    public static /* synthetic */ Task m43393b(Callable callable, Task task) {
        return (Task) callable.call();
    }

    /* renamed from: d */
    public ExecutorService m43394d() {
        return this.f36376a;
    }

    /* renamed from: e */
    public Task m43395e(final Runnable runnable) {
        Task taskMo37727k;
        synchronized (this.f36377b) {
            taskMo37727k = this.f36378c.mo37727k(this.f36376a, new InterfaceC15256c() { // from class: com.google.firebase.crashlytics.internal.concurrency.d
                @Override // i10.InterfaceC15256c
                /* renamed from: a */
                public final Object mo34356a(Task task) {
                    return ExecutorC12034e.m43392a(runnable, task);
                }
            });
            this.f36378c = taskMo37727k;
        }
        return taskMo37727k;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f36376a.execute(runnable);
    }

    /* renamed from: f */
    public Task m43396f(final Callable callable) {
        Task taskMo37727k;
        synchronized (this.f36377b) {
            taskMo37727k = this.f36378c.mo37727k(this.f36376a, new InterfaceC15256c() { // from class: com.google.firebase.crashlytics.internal.concurrency.c
                @Override // i10.InterfaceC15256c
                /* renamed from: a */
                public final Object mo34356a(Task task) {
                    return ExecutorC12034e.m43393b(callable, task);
                }
            });
            this.f36378c = taskMo37727k;
        }
        return taskMo37727k;
    }
}
