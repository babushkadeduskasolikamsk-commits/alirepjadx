package com.google.android.gms.measurement.internal;

import android.os.Process;
import d00.AbstractC13910m;
import java.util.concurrent.BlockingQueue;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.z6 */
/* loaded from: classes5.dex */
public final class C10767z6 extends Thread {

    /* renamed from: a */
    public final Object f32514a;

    /* renamed from: b */
    public final BlockingQueue f32515b;

    /* renamed from: c */
    public boolean f32516c;

    /* renamed from: d */
    public final /* synthetic */ C10369a7 f32517d;

    public C10767z6(C10369a7 c10369a7, String str, BlockingQueue blockingQueue) {
        Objects.requireNonNull(c10369a7);
        this.f32517d = c10369a7;
        this.f32516c = false;
        AbstractC13910m.m49335l(str);
        AbstractC13910m.m49335l(blockingQueue);
        this.f32514a = new Object();
        this.f32515b = blockingQueue;
        setName(str);
    }

    /* renamed from: a */
    public final void m37701a() {
        Object obj = this.f32514a;
        synchronized (obj) {
            obj.notifyAll();
        }
    }

    /* renamed from: b */
    public final void m37702b() {
        C10369a7 c10369a7 = this.f32517d;
        synchronized (c10369a7.m36693B()) {
            try {
                if (!this.f32516c) {
                    c10369a7.m36694C().release();
                    c10369a7.m36693B().notifyAll();
                    if (this == c10369a7.m36709x()) {
                        c10369a7.m36710y(null);
                    } else if (this == c10369a7.m36711z()) {
                        c10369a7.m36692A(null);
                    } else {
                        c10369a7.f31753a.mo36887a().m37580o().m37556a("Current scheduler thread is neither worker nor network");
                    }
                    this.f32516c = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: c */
    public final void m37703c(InterruptedException interruptedException) {
        this.f32517d.f31753a.mo36887a().m37583r().m37557b(String.valueOf(getName()).concat(" was interrupted"), interruptedException);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws InterruptedException {
        boolean z11 = false;
        while (!z11) {
            try {
                this.f32517d.m36694C().acquire();
                z11 = true;
            } catch (InterruptedException e11) {
                m37703c(e11);
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                BlockingQueue blockingQueue = this.f32515b;
                C10752y6 c10752y6 = (C10752y6) blockingQueue.poll();
                if (c10752y6 != null) {
                    Process.setThreadPriority(true != c10752y6.f32482b ? 10 : threadPriority);
                    c10752y6.run();
                } else {
                    Object obj = this.f32514a;
                    synchronized (obj) {
                        if (blockingQueue.peek() == null) {
                            this.f32517d.m36695D();
                            try {
                                obj.wait(30000L);
                            } catch (InterruptedException e12) {
                                m37703c(e12);
                            }
                        }
                    }
                    synchronized (this.f32517d.m36693B()) {
                        if (this.f32515b.peek() == null) {
                            m37702b();
                            m37702b();
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            m37702b();
            throw th2;
        }
    }
}
