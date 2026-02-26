package p254h1;

import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.AbstractC1614i;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p254h1.AbstractC15003o;
import p632u0.InterfaceC21967a;

/* renamed from: h1.n */
/* loaded from: classes3.dex */
public abstract class AbstractC15002n {

    /* renamed from: a */
    public static final InterfaceC21967a f44319a = new b();

    /* renamed from: h1.n$a */
    public class a implements InterfaceC14989a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC21967a f44320a;

        public a(InterfaceC21967a interfaceC21967a) {
            this.f44320a = interfaceC21967a;
        }

        @Override // p254h1.InterfaceC14989a
        public InterfaceFutureC11769o apply(Object obj) {
            return AbstractC15002n.m52420p(this.f44320a.apply(obj));
        }
    }

    /* renamed from: h1.n$c */
    public class c implements InterfaceC14991c {

        /* renamed from: a */
        public final /* synthetic */ CallbackToFutureAdapter.C1421a f44321a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC21967a f44322b;

        public c(CallbackToFutureAdapter.C1421a c1421a, InterfaceC21967a interfaceC21967a) {
            this.f44321a = c1421a;
            this.f44322b = interfaceC21967a;
        }

        @Override // p254h1.InterfaceC14991c
        public void onFailure(Throwable th2) {
            this.f44321a.m5635f(th2);
        }

        @Override // p254h1.InterfaceC14991c
        public void onSuccess(Object obj) {
            try {
                this.f44321a.m5632c(this.f44322b.apply(obj));
            } catch (Throwable th2) {
                this.f44321a.m5635f(th2);
            }
        }
    }

    /* renamed from: h1.n$d */
    public class d implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ InterfaceFutureC11769o f44323a;

        public d(InterfaceFutureC11769o interfaceFutureC11769o) {
            this.f44323a = interfaceFutureC11769o;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f44323a.cancel(true);
        }
    }

    /* renamed from: h1.n$e */
    public static final class e implements Runnable {

        /* renamed from: a */
        public final Future f44324a;

        /* renamed from: b */
        public final InterfaceC14991c f44325b;

        public e(Future future, InterfaceC14991c interfaceC14991c) {
            this.f44324a = future;
            this.f44325b = interfaceC14991c;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f44325b.onSuccess(AbstractC15002n.m52416l(this.f44324a));
            } catch (Error e11) {
                e = e11;
                this.f44325b.onFailure(e);
            } catch (RuntimeException e12) {
                e = e12;
                this.f44325b.onFailure(e);
            } catch (ExecutionException e13) {
                Throwable cause = e13.getCause();
                if (cause == null) {
                    this.f44325b.onFailure(e13);
                } else {
                    this.f44325b.onFailure(cause);
                }
            }
        }

        public String toString() {
            return e.class.getSimpleName() + "," + this.f44325b;
        }
    }

    /* renamed from: a */
    public static /* synthetic */ Object m52405a(final InterfaceFutureC11769o interfaceFutureC11769o, ScheduledExecutorService scheduledExecutorService, final Object obj, final boolean z11, long j11, final CallbackToFutureAdapter.C1421a c1421a) {
        m52424t(interfaceFutureC11769o, c1421a);
        if (!interfaceFutureC11769o.isDone()) {
            final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable() { // from class: h1.j
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC15002n.m52412h(c1421a, obj, z11, interfaceFutureC11769o);
                }
            }, j11, TimeUnit.MILLISECONDS);
            interfaceFutureC11769o.mo5612b(new Runnable() { // from class: h1.k
                @Override // java.lang.Runnable
                public final void run() {
                    scheduledFutureSchedule.cancel(true);
                }
            }, AbstractC1101a.m4330a());
        }
        return "TimeoutFuture[" + interfaceFutureC11769o + "]";
    }

    /* renamed from: c */
    public static /* synthetic */ Object m52407c(InterfaceFutureC11769o interfaceFutureC11769o, CallbackToFutureAdapter.C1421a c1421a) {
        m52426v(false, interfaceFutureC11769o, f44319a, c1421a, AbstractC1101a.m4330a());
        return "nonCancellationPropagating[" + interfaceFutureC11769o + "]";
    }

    /* renamed from: d */
    public static /* synthetic */ Object m52408d(final InterfaceFutureC11769o interfaceFutureC11769o, ScheduledExecutorService scheduledExecutorService, final long j11, final CallbackToFutureAdapter.C1421a c1421a) {
        m52424t(interfaceFutureC11769o, c1421a);
        if (!interfaceFutureC11769o.isDone()) {
            final ScheduledFuture scheduledFutureSchedule = scheduledExecutorService.schedule(new Callable() { // from class: h1.e
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Boolean.valueOf(c1421a.m5635f(new TimeoutException("Future[" + interfaceFutureC11769o + "] is not done within " + j11 + " ms.")));
                }
            }, j11, TimeUnit.MILLISECONDS);
            interfaceFutureC11769o.mo5612b(new Runnable() { // from class: h1.f
                @Override // java.lang.Runnable
                public final void run() {
                    scheduledFutureSchedule.cancel(true);
                }
            }, AbstractC1101a.m4330a());
        }
        return "TimeoutFuture[" + interfaceFutureC11769o + "]";
    }

    /* renamed from: f */
    public static /* synthetic */ Object m52410f(InterfaceFutureC11769o interfaceFutureC11769o, final CallbackToFutureAdapter.C1421a c1421a) {
        interfaceFutureC11769o.mo5612b(new Runnable() { // from class: h1.i
            @Override // java.lang.Runnable
            public final void run() {
                c1421a.m5632c(null);
            }
        }, AbstractC1101a.m4330a());
        return "transformVoidFuture [" + interfaceFutureC11769o + "]";
    }

    /* renamed from: h */
    public static /* synthetic */ void m52412h(CallbackToFutureAdapter.C1421a c1421a, Object obj, boolean z11, InterfaceFutureC11769o interfaceFutureC11769o) {
        c1421a.m5632c(obj);
        if (z11) {
            interfaceFutureC11769o.cancel(true);
        }
    }

    /* renamed from: j */
    public static void m52414j(InterfaceFutureC11769o interfaceFutureC11769o, InterfaceC14991c interfaceC14991c, Executor executor) {
        AbstractC1614i.m7168g(interfaceC14991c);
        interfaceFutureC11769o.mo5612b(new e(interfaceFutureC11769o, interfaceC14991c), executor);
    }

    /* renamed from: k */
    public static InterfaceFutureC11769o m52415k(Collection collection) {
        return new C15004p(new ArrayList(collection), true, AbstractC1101a.m4330a());
    }

    /* renamed from: l */
    public static Object m52416l(Future future) {
        AbstractC1614i.m7171j(future.isDone(), "Future was expected to be done, " + future);
        return m52417m(future);
    }

    /* renamed from: m */
    public static Object m52417m(Future future) {
        Object obj;
        boolean z11 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z11 = true;
            } catch (Throwable th2) {
                if (z11) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z11) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    /* renamed from: n */
    public static InterfaceFutureC11769o m52418n(Throwable th2) {
        return new AbstractC15003o.a(th2);
    }

    /* renamed from: o */
    public static ScheduledFuture m52419o(Throwable th2) {
        return new AbstractC15003o.b(th2);
    }

    /* renamed from: p */
    public static InterfaceFutureC11769o m52420p(Object obj) {
        return obj == null ? AbstractC15003o.m52431a() : new AbstractC15003o.c(obj);
    }

    /* renamed from: q */
    public static InterfaceFutureC11769o m52421q(final long j11, final ScheduledExecutorService scheduledExecutorService, final InterfaceFutureC11769o interfaceFutureC11769o) {
        return CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: h1.m
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return AbstractC15002n.m52408d(interfaceFutureC11769o, scheduledExecutorService, j11, c1421a);
            }
        });
    }

    /* renamed from: r */
    public static InterfaceFutureC11769o m52422r(final long j11, final ScheduledExecutorService scheduledExecutorService, final Object obj, final boolean z11, final InterfaceFutureC11769o interfaceFutureC11769o) {
        return CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: h1.h
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return AbstractC15002n.m52405a(interfaceFutureC11769o, scheduledExecutorService, obj, z11, j11, c1421a);
            }
        });
    }

    /* renamed from: s */
    public static InterfaceFutureC11769o m52423s(final InterfaceFutureC11769o interfaceFutureC11769o) {
        AbstractC1614i.m7168g(interfaceFutureC11769o);
        return interfaceFutureC11769o.isDone() ? interfaceFutureC11769o : CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: h1.l
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return AbstractC15002n.m52407c(interfaceFutureC11769o, c1421a);
            }
        });
    }

    /* renamed from: t */
    public static void m52424t(InterfaceFutureC11769o interfaceFutureC11769o, CallbackToFutureAdapter.C1421a c1421a) {
        m52425u(interfaceFutureC11769o, f44319a, c1421a, AbstractC1101a.m4330a());
    }

    /* renamed from: u */
    public static void m52425u(InterfaceFutureC11769o interfaceFutureC11769o, InterfaceC21967a interfaceC21967a, CallbackToFutureAdapter.C1421a c1421a, Executor executor) {
        m52426v(true, interfaceFutureC11769o, interfaceC21967a, c1421a, executor);
    }

    /* renamed from: v */
    public static void m52426v(boolean z11, InterfaceFutureC11769o interfaceFutureC11769o, InterfaceC21967a interfaceC21967a, CallbackToFutureAdapter.C1421a c1421a, Executor executor) {
        AbstractC1614i.m7168g(interfaceFutureC11769o);
        AbstractC1614i.m7168g(interfaceC21967a);
        AbstractC1614i.m7168g(c1421a);
        AbstractC1614i.m7168g(executor);
        m52414j(interfaceFutureC11769o, new c(c1421a, interfaceC21967a), executor);
        if (z11) {
            c1421a.m5630a(new d(interfaceFutureC11769o), AbstractC1101a.m4330a());
        }
    }

    /* renamed from: w */
    public static InterfaceFutureC11769o m52427w(Collection collection) {
        return new C15004p(new ArrayList(collection), false, AbstractC1101a.m4330a());
    }

    /* renamed from: x */
    public static InterfaceFutureC11769o m52428x(InterfaceFutureC11769o interfaceFutureC11769o, InterfaceC21967a interfaceC21967a, Executor executor) {
        AbstractC1614i.m7168g(interfaceC21967a);
        return m52429y(interfaceFutureC11769o, new a(interfaceC21967a), executor);
    }

    /* renamed from: y */
    public static InterfaceFutureC11769o m52429y(InterfaceFutureC11769o interfaceFutureC11769o, InterfaceC14989a interfaceC14989a, Executor executor) {
        RunnableC14990b runnableC14990b = new RunnableC14990b(interfaceC14989a, interfaceFutureC11769o);
        interfaceFutureC11769o.mo5612b(runnableC14990b, executor);
        return runnableC14990b;
    }

    /* renamed from: z */
    public static InterfaceFutureC11769o m52430z(final InterfaceFutureC11769o interfaceFutureC11769o) {
        return CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: h1.g
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return AbstractC15002n.m52410f(interfaceFutureC11769o, c1421a);
            }
        });
    }

    /* renamed from: h1.n$b */
    public class b implements InterfaceC21967a {
        @Override // p632u0.InterfaceC21967a
        public Object apply(Object obj) {
            return obj;
        }
    }
}
