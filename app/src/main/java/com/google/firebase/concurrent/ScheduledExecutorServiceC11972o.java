package com.google.firebase.concurrent;

import com.google.firebase.concurrent.ScheduledFutureC11973p;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.firebase.concurrent.o */
/* loaded from: classes.dex */
public class ScheduledExecutorServiceC11972o implements ScheduledExecutorService {

    /* renamed from: a */
    public final ExecutorService f36187a;

    /* renamed from: b */
    public final ScheduledExecutorService f36188b;

    public ScheduledExecutorServiceC11972o(ExecutorService executorService, ScheduledExecutorService scheduledExecutorService) {
        this.f36187a = executorService;
        this.f36188b = scheduledExecutorService;
    }

    /* renamed from: e */
    public static /* synthetic */ void m43099e(Callable callable, ScheduledFutureC11973p.b bVar) {
        try {
            bVar.set(callable.call());
        } catch (Exception e11) {
            bVar.mo43111a(e11);
        }
    }

    /* renamed from: f */
    public static /* synthetic */ void m43100f(Runnable runnable, ScheduledFutureC11973p.b bVar) throws Exception {
        try {
            runnable.run();
        } catch (Exception e11) {
            bVar.mo43111a(e11);
            throw e11;
        }
    }

    /* renamed from: i */
    public static /* synthetic */ void m43103i(Runnable runnable, ScheduledFutureC11973p.b bVar) {
        try {
            runnable.run();
        } catch (Exception e11) {
            bVar.mo43111a(e11);
        }
    }

    /* renamed from: k */
    public static /* synthetic */ void m43105k(Runnable runnable, ScheduledFutureC11973p.b bVar) {
        try {
            runnable.run();
            bVar.set(null);
        } catch (Exception e11) {
            bVar.mo43111a(e11);
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j11, TimeUnit timeUnit) {
        return this.f36187a.awaitTermination(j11, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f36187a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection) {
        return this.f36187a.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection) {
        return this.f36187a.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f36187a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f36187a.isTerminated();
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture schedule(final Runnable runnable, final long j11, final TimeUnit timeUnit) {
        return new ScheduledFutureC11973p(new ScheduledFutureC11973p.c() { // from class: com.google.firebase.concurrent.c
            @Override // com.google.firebase.concurrent.ScheduledFutureC11973p.c
            /* renamed from: a */
            public final ScheduledFuture mo43095a(ScheduledFutureC11973p.b bVar) {
                ScheduledExecutorServiceC11972o scheduledExecutorServiceC11972o = this.f36149a;
                return scheduledExecutorServiceC11972o.f36188b.schedule(new Runnable() { // from class: com.google.firebase.concurrent.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        scheduledExecutorServiceC11972o.f36187a.execute(new Runnable() { // from class: com.google.firebase.concurrent.m
                            @Override // java.lang.Runnable
                            public final void run() {
                                ScheduledExecutorServiceC11972o.m43105k(runnable, bVar);
                            }
                        });
                    }
                }, j11, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture scheduleAtFixedRate(final Runnable runnable, final long j11, final long j12, final TimeUnit timeUnit) {
        return new ScheduledFutureC11973p(new ScheduledFutureC11973p.c() { // from class: com.google.firebase.concurrent.f
            @Override // com.google.firebase.concurrent.ScheduledFutureC11973p.c
            /* renamed from: a */
            public final ScheduledFuture mo43095a(ScheduledFutureC11973p.b bVar) {
                ScheduledExecutorServiceC11972o scheduledExecutorServiceC11972o = this.f36157a;
                return scheduledExecutorServiceC11972o.f36188b.scheduleAtFixedRate(new Runnable() { // from class: com.google.firebase.concurrent.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        scheduledExecutorServiceC11972o.f36187a.execute(new Runnable() { // from class: com.google.firebase.concurrent.d
                            @Override // java.lang.Runnable
                            public final void run() throws Exception {
                                ScheduledExecutorServiceC11972o.m43100f(runnable, bVar);
                            }
                        });
                    }
                }, j11, j12, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture scheduleWithFixedDelay(final Runnable runnable, final long j11, final long j12, final TimeUnit timeUnit) {
        return new ScheduledFutureC11973p(new ScheduledFutureC11973p.c() { // from class: com.google.firebase.concurrent.g
            @Override // com.google.firebase.concurrent.ScheduledFutureC11973p.c
            /* renamed from: a */
            public final ScheduledFuture mo43095a(ScheduledFutureC11973p.b bVar) {
                ScheduledExecutorServiceC11972o scheduledExecutorServiceC11972o = this.f36162a;
                return scheduledExecutorServiceC11972o.f36188b.scheduleWithFixedDelay(new Runnable() { // from class: com.google.firebase.concurrent.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        scheduledExecutorServiceC11972o.f36187a.execute(new Runnable() { // from class: com.google.firebase.concurrent.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                ScheduledExecutorServiceC11972o.m43103i(runnable, bVar);
                            }
                        });
                    }
                }, j11, j12, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Callable callable) {
        return this.f36187a.submit(callable);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection, long j11, TimeUnit timeUnit) {
        return this.f36187a.invokeAll(collection, j11, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection, long j11, TimeUnit timeUnit) {
        return this.f36187a.invokeAny(collection, j11, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture schedule(final Callable callable, final long j11, final TimeUnit timeUnit) {
        return new ScheduledFutureC11973p(new ScheduledFutureC11973p.c() { // from class: com.google.firebase.concurrent.h
            @Override // com.google.firebase.concurrent.ScheduledFutureC11973p.c
            /* renamed from: a */
            public final ScheduledFuture mo43095a(ScheduledFutureC11973p.b bVar) {
                ScheduledExecutorServiceC11972o scheduledExecutorServiceC11972o = this.f36167a;
                return scheduledExecutorServiceC11972o.f36188b.schedule(new Callable() { // from class: com.google.firebase.concurrent.k
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return scheduledExecutorServiceC11972o.f36187a.submit(new Runnable() { // from class: com.google.firebase.concurrent.n
                            @Override // java.lang.Runnable
                            public final void run() {
                                ScheduledExecutorServiceC11972o.m43099e(callable, bVar);
                            }
                        });
                    }
                }, j11, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable, Object obj) {
        return this.f36187a.submit(runnable, obj);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable) {
        return this.f36187a.submit(runnable);
    }
}
