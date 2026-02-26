package com.google.common.util.concurrent;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.common.util.concurrent.p */
/* loaded from: classes5.dex */
public class C11770p extends FutureTask implements InterfaceFutureC11769o {

    /* renamed from: a */
    public final C11760f f35757a;

    public C11770p(Callable callable) {
        super(callable);
        this.f35757a = new C11760f();
    }

    /* renamed from: a */
    public static C11770p m41924a(Callable callable) {
        return new C11770p(callable);
    }

    @Override // com.google.common.util.concurrent.InterfaceFutureC11769o
    /* renamed from: b */
    public void mo5612b(Runnable runnable, Executor executor) {
        this.f35757a.m41910a(runnable, executor);
    }

    @Override // java.util.concurrent.FutureTask
    public void done() {
        this.f35757a.m41911b();
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    public Object get(long j11, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j11);
        return nanos <= 2147483647999999999L ? super.get(j11, timeUnit) : super.get(Math.min(nanos, 2147483647999999999L), TimeUnit.NANOSECONDS);
    }
}
