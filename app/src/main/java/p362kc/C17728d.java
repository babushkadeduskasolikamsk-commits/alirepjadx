package p362kc;

import com.alibaba.p065ut.abtest.event.EventType;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import p551rc.AbstractC20728d;
import p551rc.AbstractC20736l;

/* renamed from: kc.d */
/* loaded from: classes4.dex */
public class C17728d implements InterfaceC17727c {

    /* renamed from: b */
    public static ConcurrentLinkedQueue f52585b = new ConcurrentLinkedQueue();

    /* renamed from: c */
    public static AtomicBoolean f52586c = new AtomicBoolean(false);

    /* renamed from: a */
    public Map f52587a = new HashMap();

    /* renamed from: kc.d$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            while (!C17728d.f52585b.isEmpty()) {
                try {
                    C17725a c17725a = (C17725a) C17728d.f52585b.poll();
                    if (c17725a != null) {
                        C17728d.this.m57701f(c17725a);
                    }
                } catch (Throwable th2) {
                    AbstractC20728d.m66351i("EventServiceImpl", th2.getMessage(), th2);
                }
            }
            C17728d.f52586c.set(false);
        }
    }

    @Override // p362kc.InterfaceC17727c
    /* renamed from: a */
    public void mo57696a(C17725a c17725a) {
        if (c17725a == null) {
            return;
        }
        f52585b.offer(c17725a);
        if (f52586c.compareAndSet(false, true)) {
            AbstractC20736l.m66403a(new a());
        }
    }

    @Override // p362kc.InterfaceC17727c
    /* renamed from: b */
    public void mo57697b(EventType eventType, InterfaceC17726b interfaceC17726b) {
        if (eventType == null || interfaceC17726b == null) {
            return;
        }
        synchronized (this) {
            try {
                Set hashSet = (Set) this.f52587a.get(eventType);
                if (hashSet == null) {
                    hashSet = new HashSet();
                    this.f52587a.put(eventType, hashSet);
                }
                hashSet.add(interfaceC17726b);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: f */
    public final synchronized void m57701f(C17725a c17725a) {
        Set set = (Set) this.f52587a.get(c17725a.m57694a());
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                try {
                    ((InterfaceC17726b) it.next()).onEvent(c17725a);
                } catch (Throwable th2) {
                    AbstractC20728d.m66351i("EventServiceImpl", th2.getMessage(), th2);
                }
            }
        }
    }
}
