package com.google.android.gms.measurement.internal;

import d00.AbstractC13910m;
import java.lang.Thread;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import kotlin.jvm.internal.LongCompanionObject;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.y6 */
/* loaded from: classes5.dex */
public final class C10752y6 extends FutureTask implements Comparable {

    /* renamed from: a */
    public final long f32481a;

    /* renamed from: b */
    public final boolean f32482b;

    /* renamed from: c */
    public final String f32483c;

    /* renamed from: d */
    public final /* synthetic */ C10369a7 f32484d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10752y6(C10369a7 c10369a7, Runnable runnable, boolean z11, String str) {
        super(runnable, null);
        Objects.requireNonNull(c10369a7);
        this.f32484d = c10369a7;
        AbstractC13910m.m49335l(str);
        long andIncrement = C10369a7.f31414k.getAndIncrement();
        this.f32481a = andIncrement;
        this.f32483c = str;
        this.f32482b = z11;
        if (andIncrement == LongCompanionObject.MAX_VALUE) {
            c10369a7.f31753a.mo36887a().m37580o().m37556a("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        C10752y6 c10752y6 = (C10752y6) obj;
        boolean z11 = c10752y6.f32482b;
        boolean z12 = this.f32482b;
        if (z12 != z11) {
            return !z12 ? 1 : -1;
        }
        long j11 = this.f32481a;
        long j12 = c10752y6.f32481a;
        if (j11 < j12) {
            return -1;
        }
        if (j11 > j12) {
            return 1;
        }
        this.f32484d.f31753a.mo36887a().m37581p().m37557b("Two tasks share the same index. index", Long.valueOf(j11));
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    public final void setException(Throwable th2) {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler;
        this.f32484d.f31753a.mo36887a().m37580o().m37557b(this.f32483c, th2);
        if ((th2 instanceof zzhu) && (defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler()) != null) {
            defaultUncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th2);
        }
        super.setException(th2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10752y6(C10369a7 c10369a7, Callable callable, boolean z11, String str) {
        super(callable);
        Objects.requireNonNull(c10369a7);
        this.f32484d = c10369a7;
        AbstractC13910m.m49335l("Task exception on worker thread");
        long andIncrement = C10369a7.f31414k.getAndIncrement();
        this.f32481a = andIncrement;
        this.f32483c = "Task exception on worker thread";
        this.f32482b = z11;
        if (andIncrement == LongCompanionObject.MAX_VALUE) {
            c10369a7.f31753a.mo36887a().m37580o().m37556a("Tasks index overflow");
        }
    }
}
