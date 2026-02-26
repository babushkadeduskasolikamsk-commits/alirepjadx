package androidx.datastore.core;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: androidx.datastore.core.a */
/* loaded from: classes.dex */
public final class C1751a {

    /* renamed from: a */
    public final AtomicInteger f6567a;

    public C1751a(int i11) {
        this.f6567a = new AtomicInteger(i11);
    }

    /* renamed from: a */
    public final int m7991a() {
        return this.f6567a.decrementAndGet();
    }

    /* renamed from: b */
    public final int m7992b() {
        return this.f6567a.get();
    }

    /* renamed from: c */
    public final int m7993c() {
        return this.f6567a.getAndIncrement();
    }

    /* renamed from: d */
    public final int m7994d() {
        return this.f6567a.incrementAndGet();
    }
}
