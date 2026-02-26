package p453o9;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: o9.c */
/* loaded from: classes.dex */
public class C19608c {

    /* renamed from: f */
    public static AtomicLong f57529f = new AtomicLong(0);

    /* renamed from: g */
    public static AtomicLong f57530g = new AtomicLong(0);

    /* renamed from: c */
    public final int f57533c = 20;

    /* renamed from: a */
    public AtomicLong f57531a = new AtomicLong(0);

    /* renamed from: b */
    public AtomicLong f57532b = new AtomicLong(0);

    /* renamed from: d */
    public ConcurrentLinkedQueue f57534d = new ConcurrentLinkedQueue();

    /* renamed from: e */
    public Set f57535e = new HashSet();

    /* renamed from: a */
    public void m62621a(InterfaceC19607b interfaceC19607b) {
        interfaceC19607b.clean();
        if (this.f57534d.size() < 20) {
            synchronized (this.f57535e) {
                try {
                    int iIdentityHashCode = System.identityHashCode(interfaceC19607b);
                    if (!this.f57535e.contains(Integer.valueOf(iIdentityHashCode))) {
                        this.f57535e.add(Integer.valueOf(iIdentityHashCode));
                        this.f57534d.offer(interfaceC19607b);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: b */
    public InterfaceC19607b m62622b() {
        f57529f.getAndIncrement();
        this.f57531a.getAndIncrement();
        InterfaceC19607b interfaceC19607b = (InterfaceC19607b) this.f57534d.poll();
        if (interfaceC19607b != null) {
            this.f57535e.remove(Integer.valueOf(System.identityHashCode(interfaceC19607b)));
            this.f57532b.getAndIncrement();
            f57530g.getAndIncrement();
        }
        return interfaceC19607b;
    }
}
