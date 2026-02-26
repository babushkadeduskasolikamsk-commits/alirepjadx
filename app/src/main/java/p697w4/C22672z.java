package p697w4;

import androidx.work.AbstractC2995m;
import androidx.work.InterfaceC3001s;
import java.util.HashMap;
import java.util.Map;
import p667v4.C22379m;

/* renamed from: w4.z */
/* loaded from: classes3.dex */
public class C22672z {

    /* renamed from: e */
    public static final String f67399e = AbstractC2995m.m14049i("WorkTimer");

    /* renamed from: a */
    public final InterfaceC3001s f67400a;

    /* renamed from: b */
    public final Map f67401b = new HashMap();

    /* renamed from: c */
    public final Map f67402c = new HashMap();

    /* renamed from: d */
    public final Object f67403d = new Object();

    /* renamed from: w4.z$a */
    public interface a {
        /* renamed from: a */
        void mo13860a(C22379m c22379m);
    }

    /* renamed from: w4.z$b */
    public static class b implements Runnable {

        /* renamed from: a */
        public final C22672z f67404a;

        /* renamed from: b */
        public final C22379m f67405b;

        public b(C22672z c22672z, C22379m c22379m) {
            this.f67404a = c22672z;
            this.f67405b = c22379m;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f67404a.f67403d) {
                try {
                    if (((b) this.f67404a.f67401b.remove(this.f67405b)) != null) {
                        a aVar = (a) this.f67404a.f67402c.remove(this.f67405b);
                        if (aVar != null) {
                            aVar.mo13860a(this.f67405b);
                        }
                    } else {
                        AbstractC2995m.m14047e().mo14050a("WrkTimerRunnable", String.format("Timer with %s is already marked as complete.", this.f67405b));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public C22672z(InterfaceC3001s interfaceC3001s) {
        this.f67400a = interfaceC3001s;
    }

    /* renamed from: a */
    public void m72211a(C22379m c22379m, long j11, a aVar) {
        synchronized (this.f67403d) {
            AbstractC2995m.m14047e().mo14050a(f67399e, "Starting timer for " + c22379m);
            m72212b(c22379m);
            b bVar = new b(this, c22379m);
            this.f67401b.put(c22379m, bVar);
            this.f67402c.put(c22379m, aVar);
            this.f67400a.mo13890b(j11, bVar);
        }
    }

    /* renamed from: b */
    public void m72212b(C22379m c22379m) {
        synchronized (this.f67403d) {
            try {
                if (((b) this.f67401b.remove(c22379m)) != null) {
                    AbstractC2995m.m14047e().mo14050a(f67399e, "Stopping timer for " + c22379m);
                    this.f67402c.remove(c22379m);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
