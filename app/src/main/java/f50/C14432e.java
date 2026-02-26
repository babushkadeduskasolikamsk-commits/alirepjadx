package f50;

import androidx.privacysandbox.ads.adservices.adid.ExecutorC2452e;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.internal.C12249b;
import i10.AbstractC15274l;
import i10.InterfaceC15258d;
import i10.InterfaceC15262f;
import i10.InterfaceC15264g;
import i10.InterfaceC15268i;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p315j$.util.Objects;

/* renamed from: f50.e */
/* loaded from: classes.dex */
public class C14432e {

    /* renamed from: d */
    public static final Map f42699d = new HashMap();

    /* renamed from: e */
    public static final Executor f42700e = new ExecutorC2452e();

    /* renamed from: a */
    public final Executor f42701a;

    /* renamed from: b */
    public final C14443p f42702b;

    /* renamed from: c */
    public Task f42703c = null;

    /* renamed from: f50.e$b */
    public static class b implements InterfaceC15264g, InterfaceC15262f, InterfaceC15258d {

        /* renamed from: a */
        public final CountDownLatch f42704a;

        public b() {
            this.f42704a = new CountDownLatch(1);
        }

        @Override // i10.InterfaceC15258d
        /* renamed from: a */
        public void mo17536a() {
            this.f42704a.countDown();
        }

        /* renamed from: b */
        public boolean m50840b(long j11, TimeUnit timeUnit) {
            return this.f42704a.await(j11, timeUnit);
        }

        @Override // i10.InterfaceC15262f
        public void onFailure(Exception exc) {
            this.f42704a.countDown();
        }

        @Override // i10.InterfaceC15264g
        public void onSuccess(Object obj) {
            this.f42704a.countDown();
        }
    }

    public C14432e(Executor executor, C14443p c14443p) {
        this.f42701a = executor;
        this.f42702b = c14443p;
    }

    /* renamed from: a */
    public static /* synthetic */ Task m50829a(C14432e c14432e, boolean z11, C12249b c12249b, Void r32) {
        if (z11) {
            c14432e.m50839k(c12249b);
        } else {
            c14432e.getClass();
        }
        return AbstractC15274l.m53186e(c12249b);
    }

    /* renamed from: c */
    public static Object m50831c(Task task, long j11, TimeUnit timeUnit) throws ExecutionException, TimeoutException {
        b bVar = new b();
        Executor executor = f42700e;
        task.mo37724h(executor, bVar);
        task.mo37722f(executor, bVar);
        task.mo37718b(executor, bVar);
        if (!bVar.m50840b(j11, timeUnit)) {
            throw new TimeoutException("Task await timed out.");
        }
        if (task.mo37733q()) {
            return task.mo37729m();
        }
        throw new ExecutionException(task.mo37728l());
    }

    /* renamed from: h */
    public static synchronized C14432e m50832h(Executor executor, C14443p c14443p) {
        String strM50860b;
        Map map;
        try {
            strM50860b = c14443p.m50860b();
            map = f42699d;
            if (!map.containsKey(strM50860b)) {
                map.put(strM50860b, new C14432e(executor, c14443p));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (C14432e) map.get(strM50860b);
    }

    /* renamed from: d */
    public void m50833d() {
        synchronized (this) {
            this.f42703c = AbstractC15274l.m53186e(null);
        }
        this.f42702b.m50859a();
    }

    /* renamed from: e */
    public synchronized Task m50834e() {
        try {
            Task task = this.f42703c;
            if (task == null || (task.mo37732p() && !this.f42703c.mo37733q())) {
                Executor executor = this.f42701a;
                final C14443p c14443p = this.f42702b;
                Objects.requireNonNull(c14443p);
                this.f42703c = AbstractC15274l.m53184c(executor, new Callable() { // from class: f50.b
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return c14443p.m50861d();
                    }
                });
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f42703c;
    }

    /* renamed from: f */
    public C12249b m50835f() {
        return m50836g(5L);
    }

    /* renamed from: g */
    public C12249b m50836g(long j11) {
        synchronized (this) {
            try {
                Task task = this.f42703c;
                if (task == null || !task.mo37733q()) {
                    try {
                        return (C12249b) m50831c(m50834e(), j11, TimeUnit.SECONDS);
                    } catch (InterruptedException | ExecutionException | TimeoutException unused) {
                        return null;
                    }
                }
                return (C12249b) this.f42703c.mo37729m();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: i */
    public Task m50837i(C12249b c12249b) {
        return m50838j(c12249b, true);
    }

    /* renamed from: j */
    public Task m50838j(final C12249b c12249b, final boolean z11) {
        return AbstractC15274l.m53184c(this.f42701a, new Callable() { // from class: f50.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f42694a.f42702b.m50862e(c12249b);
            }
        }).mo37735s(this.f42701a, new InterfaceC15268i() { // from class: f50.d
            @Override // i10.InterfaceC15268i
            public final Task then(Object obj) {
                return C14432e.m50829a(this.f42696a, z11, c12249b, (Void) obj);
            }
        });
    }

    /* renamed from: k */
    public final synchronized void m50839k(C12249b c12249b) {
        this.f42703c = AbstractC15274l.m53186e(c12249b);
    }
}
