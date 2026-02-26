package org.android.spdy;

import java.util.concurrent.atomic.AtomicLong;

/* renamed from: org.android.spdy.c */
/* loaded from: classes6.dex */
public class C19873c {

    /* renamed from: a */
    public AtomicLong f58634a = new AtomicLong(1);

    /* renamed from: b */
    public Object f58635b;

    /* renamed from: c */
    public a f58636c;

    /* renamed from: org.android.spdy.c$a */
    public interface a {
        void close(Object obj);
    }

    public C19873c(Object obj) {
        this.f58635b = obj;
    }

    /* renamed from: a */
    public boolean m64113a() {
        long j11;
        do {
            j11 = this.f58634a.get();
            if (j11 == 3) {
                return false;
            }
        } while (!this.f58634a.compareAndSet(j11, 16 + j11));
        return true;
    }

    /* renamed from: b */
    public void m64114b() {
        this.f58634a.addAndGet(-16L);
        if (this.f58634a.compareAndSet(2L, 3L)) {
            a aVar = this.f58636c;
            if (aVar != null) {
                aVar.close(this.f58635b);
            }
            this.f58635b = null;
        }
    }

    /* renamed from: c */
    public void m64115c() {
        this.f58634a.incrementAndGet();
        if (this.f58634a.compareAndSet(2L, 3L)) {
            a aVar = this.f58636c;
            if (aVar != null) {
                aVar.close(this.f58635b);
            }
            this.f58635b = null;
        }
    }

    /* renamed from: d */
    public void m64116d(a aVar) {
        this.f58636c = aVar;
    }
}
