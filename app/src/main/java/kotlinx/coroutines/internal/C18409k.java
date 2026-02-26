package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.AbstractC18436k0;
import kotlinx.coroutines.AbstractC18464r0;
import kotlinx.coroutines.InterfaceC18193b1;
import kotlinx.coroutines.InterfaceC18443m;
import kotlinx.coroutines.InterfaceC18507u0;

/* renamed from: kotlinx.coroutines.internal.k */
/* loaded from: classes3.dex */
public final class C18409k extends AbstractC18385i0 implements InterfaceC18507u0 {

    /* renamed from: h */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f53615h = AtomicIntegerFieldUpdater.newUpdater(C18409k.class, "runningWorkers$volatile");

    /* renamed from: b */
    public final /* synthetic */ InterfaceC18507u0 f53616b;

    /* renamed from: c */
    public final AbstractC18385i0 f53617c;

    /* renamed from: d */
    public final int f53618d;

    /* renamed from: e */
    public final String f53619e;

    /* renamed from: f */
    public final C18417o f53620f;

    /* renamed from: g */
    public final Object f53621g;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* renamed from: kotlinx.coroutines.internal.k$a */
    public final class a implements Runnable {

        /* renamed from: a */
        public Runnable f53622a;

        public a(Runnable runnable) {
            this.f53622a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i11 = 0;
            while (true) {
                try {
                    this.f53622a.run();
                } catch (Throwable th2) {
                    AbstractC18436k0.m59122a(EmptyCoroutineContext.INSTANCE, th2);
                }
                Runnable runnableM59050Q0 = C18409k.this.m59050Q0();
                if (runnableM59050Q0 == null) {
                    return;
                }
                try {
                    this.f53622a = runnableM59050Q0;
                    i11++;
                    if (i11 >= 16 && AbstractC18405i.m59031d(C18409k.this.f53617c, C18409k.this)) {
                        AbstractC18405i.m59030c(C18409k.this.f53617c, C18409k.this, this);
                        return;
                    }
                } catch (Throwable th3) {
                    Object obj = C18409k.this.f53621g;
                    C18409k c18409k = C18409k.this;
                    synchronized (obj) {
                        C18409k.m59047L0().decrementAndGet(c18409k);
                        throw th3;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C18409k(AbstractC18385i0 abstractC18385i0, int i11, String str) {
        InterfaceC18507u0 interfaceC18507u0 = abstractC18385i0 instanceof InterfaceC18507u0 ? (InterfaceC18507u0) abstractC18385i0 : null;
        this.f53616b = interfaceC18507u0 == null ? AbstractC18464r0.m59213a() : interfaceC18507u0;
        this.f53617c = abstractC18385i0;
        this.f53618d = i11;
        this.f53619e = str;
        this.f53620f = new C18417o(false);
        this.f53621g = new Object();
    }

    /* renamed from: L0 */
    public static final /* synthetic */ AtomicIntegerFieldUpdater m59047L0() {
        return f53615h;
    }

    /* renamed from: Q0 */
    public final Runnable m59050Q0() {
        while (true) {
            Runnable runnable = (Runnable) this.f53620f.m59075e();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f53621g) {
                f53615h.decrementAndGet(this);
                if (this.f53620f.m59074c() == 0) {
                    return null;
                }
                f53615h.incrementAndGet(this);
            }
        }
    }

    /* renamed from: T0 */
    public final boolean m59051T0() {
        synchronized (this.f53621g) {
            if (f53615h.get(this) >= this.f53618d) {
                return false;
            }
            f53615h.incrementAndGet(this);
            return true;
        }
    }

    @Override // kotlinx.coroutines.InterfaceC18507u0
    /* renamed from: e */
    public void mo57681e(long j11, InterfaceC18443m interfaceC18443m) {
        this.f53616b.mo57681e(j11, interfaceC18443m);
    }

    @Override // kotlinx.coroutines.AbstractC18385i0
    /* renamed from: i0 */
    public void mo10332i0(CoroutineContext coroutineContext, Runnable runnable) {
        Runnable runnableM59050Q0;
        this.f53620f.m59072a(runnable);
        if (f53615h.get(this) >= this.f53618d || !m59051T0() || (runnableM59050Q0 = m59050Q0()) == null) {
            return;
        }
        try {
            AbstractC18405i.m59030c(this.f53617c, this, new a(runnableM59050Q0));
        } catch (Throwable th2) {
            f53615h.decrementAndGet(this);
            throw th2;
        }
    }

    @Override // kotlinx.coroutines.InterfaceC18507u0
    /* renamed from: n */
    public InterfaceC18193b1 mo57682n(long j11, Runnable runnable, CoroutineContext coroutineContext) {
        return this.f53616b.mo57682n(j11, runnable, coroutineContext);
    }

    @Override // kotlinx.coroutines.AbstractC18385i0
    /* renamed from: q0 */
    public void mo58952q0(CoroutineContext coroutineContext, Runnable runnable) {
        Runnable runnableM59050Q0;
        this.f53620f.m59072a(runnable);
        if (f53615h.get(this) >= this.f53618d || !m59051T0() || (runnableM59050Q0 = m59050Q0()) == null) {
            return;
        }
        try {
            this.f53617c.mo58952q0(this, new a(runnableM59050Q0));
        } catch (Throwable th2) {
            f53615h.decrementAndGet(this);
            throw th2;
        }
    }

    @Override // kotlinx.coroutines.AbstractC18385i0
    /* renamed from: t0 */
    public AbstractC18385i0 mo58329t0(int i11, String str) {
        AbstractC18411l.m59054a(i11);
        return i11 >= this.f53618d ? AbstractC18411l.m59055b(this, str) : super.mo58329t0(i11, str);
    }

    @Override // kotlinx.coroutines.AbstractC18385i0
    public String toString() {
        String str = this.f53619e;
        if (str != null) {
            return str;
        }
        return this.f53617c + ".limitedParallelism(" + this.f53618d + ')';
    }
}
