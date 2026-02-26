package com.google.android.gms.measurement.internal;

import d00.AbstractC13910m;
import java.lang.Thread;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.gms.measurement.internal.a7 */
/* loaded from: classes5.dex */
public final class C10369a7 extends AbstractC10498i8 {

    /* renamed from: k */
    public static final AtomicLong f31414k = new AtomicLong(Long.MIN_VALUE);

    /* renamed from: c */
    public C10767z6 f31415c;

    /* renamed from: d */
    public C10767z6 f31416d;

    /* renamed from: e */
    public final PriorityBlockingQueue f31417e;

    /* renamed from: f */
    public final BlockingQueue f31418f;

    /* renamed from: g */
    public final Thread.UncaughtExceptionHandler f31419g;

    /* renamed from: h */
    public final Thread.UncaughtExceptionHandler f31420h;

    /* renamed from: i */
    public final Object f31421i;

    /* renamed from: j */
    public final Semaphore f31422j;

    public C10369a7(C10433e7 c10433e7) {
        super(c10433e7);
        this.f31421i = new Object();
        this.f31422j = new Semaphore(2);
        this.f31417e = new PriorityBlockingQueue();
        this.f31418f = new LinkedBlockingQueue();
        this.f31419g = new C10736x6(this, "Thread death: Uncaught exception on worker thread");
        this.f31420h = new C10736x6(this, "Thread death: Uncaught exception on network thread");
    }

    /* renamed from: A */
    public final /* synthetic */ void m36692A(C10767z6 c10767z6) {
        this.f31416d = null;
    }

    /* renamed from: B */
    public final /* synthetic */ Object m36693B() {
        return this.f31421i;
    }

    /* renamed from: C */
    public final /* synthetic */ Semaphore m36694C() {
        return this.f31422j;
    }

    /* renamed from: D */
    public final /* synthetic */ boolean m36695D() {
        return false;
    }

    /* renamed from: F */
    public final void m36696F(C10752y6 c10752y6) {
        synchronized (this.f31421i) {
            try {
                PriorityBlockingQueue priorityBlockingQueue = this.f31417e;
                priorityBlockingQueue.add(c10752y6);
                C10767z6 c10767z6 = this.f31415c;
                if (c10767z6 == null) {
                    C10767z6 c10767z62 = new C10767z6(this, "Measurement Worker", priorityBlockingQueue);
                    this.f31415c = c10767z62;
                    c10767z62.setUncaughtExceptionHandler(this.f31419g);
                    this.f31415c.start();
                } else {
                    c10767z6.m37701a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC10482h8
    /* renamed from: g */
    public final void mo36697g() {
        if (Thread.currentThread() != this.f31416d) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC10482h8
    /* renamed from: h */
    public final void mo36698h() {
        if (Thread.currentThread() != this.f31415c) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC10498i8
    /* renamed from: i */
    public final boolean mo36699i() {
        return false;
    }

    /* renamed from: o */
    public final void m36700o() {
        if (Thread.currentThread() == this.f31415c) {
            throw new IllegalStateException("Call not expected from worker thread");
        }
    }

    /* renamed from: p */
    public final boolean m36701p() {
        return Thread.currentThread() == this.f31415c;
    }

    /* renamed from: q */
    public final boolean m36702q() {
        return Thread.currentThread() == this.f31416d;
    }

    /* renamed from: r */
    public final Future m36703r(Callable callable) {
        m37092l();
        AbstractC13910m.m49335l(callable);
        C10752y6 c10752y6 = new C10752y6(this, callable, false, "Task exception on worker thread");
        if (Thread.currentThread() != this.f31415c) {
            m36696F(c10752y6);
            return c10752y6;
        }
        if (!this.f31417e.isEmpty()) {
            this.f31753a.mo36887a().m37583r().m37556a("Callable skipped the worker queue.");
        }
        c10752y6.run();
        return c10752y6;
    }

    /* renamed from: s */
    public final Future m36704s(Callable callable) {
        m37092l();
        AbstractC13910m.m49335l(callable);
        C10752y6 c10752y6 = new C10752y6(this, callable, true, "Task exception on worker thread");
        if (Thread.currentThread() == this.f31415c) {
            c10752y6.run();
            return c10752y6;
        }
        m36696F(c10752y6);
        return c10752y6;
    }

    /* renamed from: t */
    public final void m36705t(Runnable runnable) {
        m37092l();
        AbstractC13910m.m49335l(runnable);
        m36696F(new C10752y6(this, runnable, false, "Task exception on worker thread"));
    }

    /* renamed from: u */
    public final Object m36706u(AtomicReference atomicReference, long j11, String str, Runnable runnable) {
        synchronized (atomicReference) {
            this.f31753a.mo36888b().m36705t(runnable);
            try {
                atomicReference.wait(j11);
            } catch (InterruptedException unused) {
                C10655s5 c10655s5M37583r = this.f31753a.mo36887a().m37583r();
                StringBuilder sb2 = new StringBuilder(str.length() + 24);
                sb2.append("Interrupted waiting for ");
                sb2.append(str);
                c10655s5M37583r.m37556a(sb2.toString());
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            this.f31753a.mo36887a().m37583r().m37556a("Timed out waiting for ".concat(str));
        }
        return obj;
    }

    /* renamed from: v */
    public final void m36707v(Runnable runnable) {
        m37092l();
        AbstractC13910m.m49335l(runnable);
        m36696F(new C10752y6(this, runnable, true, "Task exception on worker thread"));
    }

    /* renamed from: w */
    public final void m36708w(Runnable runnable) {
        m37092l();
        AbstractC13910m.m49335l(runnable);
        C10752y6 c10752y6 = new C10752y6(this, runnable, false, "Task exception on network thread");
        synchronized (this.f31421i) {
            try {
                BlockingQueue blockingQueue = this.f31418f;
                blockingQueue.add(c10752y6);
                C10767z6 c10767z6 = this.f31416d;
                if (c10767z6 == null) {
                    C10767z6 c10767z62 = new C10767z6(this, "Measurement Network", blockingQueue);
                    this.f31416d = c10767z62;
                    c10767z62.setUncaughtExceptionHandler(this.f31420h);
                    this.f31416d.start();
                } else {
                    c10767z6.m37701a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: x */
    public final /* synthetic */ C10767z6 m36709x() {
        return this.f31415c;
    }

    /* renamed from: y */
    public final /* synthetic */ void m36710y(C10767z6 c10767z6) {
        this.f31415c = null;
    }

    /* renamed from: z */
    public final /* synthetic */ C10767z6 m36711z() {
        return this.f31416d;
    }
}
