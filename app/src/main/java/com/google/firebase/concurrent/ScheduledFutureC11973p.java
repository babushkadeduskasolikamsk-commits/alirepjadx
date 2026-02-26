package com.google.firebase.concurrent;

import androidx.concurrent.futures.AbstractResolvableFuture;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.firebase.concurrent.p */
/* loaded from: classes.dex */
public class ScheduledFutureC11973p extends AbstractResolvableFuture implements ScheduledFuture {

    /* renamed from: h */
    public final ScheduledFuture f36189h;

    /* renamed from: com.google.firebase.concurrent.p$a */
    public class a implements b {
        public a() {
        }

        @Override // com.google.firebase.concurrent.ScheduledFutureC11973p.b
        /* renamed from: a */
        public void mo43111a(Throwable th2) {
            ScheduledFutureC11973p.this.mo5619t(th2);
        }

        @Override // com.google.firebase.concurrent.ScheduledFutureC11973p.b
        public void set(Object obj) {
            ScheduledFutureC11973p.this.mo5618s(obj);
        }
    }

    /* renamed from: com.google.firebase.concurrent.p$b */
    public interface b {
        /* renamed from: a */
        void mo43111a(Throwable th2);

        void set(Object obj);
    }

    /* renamed from: com.google.firebase.concurrent.p$c */
    public interface c {
        /* renamed from: a */
        ScheduledFuture mo43095a(b bVar);
    }

    public ScheduledFutureC11973p(c cVar) {
        this.f36189h = cVar.mo43095a(new a());
    }

    @Override // androidx.concurrent.futures.AbstractResolvableFuture
    /* renamed from: c */
    public void mo5613c() {
        this.f36189h.cancel(m5621v());
    }

    @Override // java.util.concurrent.Delayed
    public long getDelay(TimeUnit timeUnit) {
        return this.f36189h.getDelay(timeUnit);
    }

    @Override // java.lang.Comparable
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public int compareTo(Delayed delayed) {
        return this.f36189h.compareTo(delayed);
    }
}
