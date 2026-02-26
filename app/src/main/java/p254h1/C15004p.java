package p254h1;

import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.AbstractC1614i;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: h1.p */
/* loaded from: classes3.dex */
public class C15004p implements InterfaceFutureC11769o {

    /* renamed from: a */
    public List f44329a;

    /* renamed from: b */
    public List f44330b;

    /* renamed from: c */
    public final boolean f44331c;

    /* renamed from: d */
    public final AtomicInteger f44332d;

    /* renamed from: e */
    public final InterfaceFutureC11769o f44333e = CallbackToFutureAdapter.m5629a(new a());

    /* renamed from: f */
    public CallbackToFutureAdapter.C1421a f44334f;

    /* renamed from: h1.p$a */
    public class a implements CallbackToFutureAdapter.InterfaceC1422b {
        public a() {
        }

        @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
        /* renamed from: a */
        public Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
            AbstractC1614i.m7171j(C15004p.this.f44334f == null, "The result can only set once!");
            C15004p.this.f44334f = c1421a;
            return "ListFuture[" + this + "]";
        }
    }

    /* renamed from: h1.p$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C15004p c15004p = C15004p.this;
            c15004p.f44330b = null;
            c15004p.f44329a = null;
        }
    }

    /* renamed from: h1.p$c */
    public class c implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ int f44337a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceFutureC11769o f44338b;

        public c(int i11, InterfaceFutureC11769o interfaceFutureC11769o) {
            this.f44337a = i11;
            this.f44338b = interfaceFutureC11769o;
        }

        @Override // java.lang.Runnable
        public void run() {
            C15004p.this.m52437f(this.f44337a, this.f44338b);
        }
    }

    public C15004p(List list, boolean z11, Executor executor) {
        this.f44329a = (List) AbstractC1614i.m7168g(list);
        this.f44330b = new ArrayList(list.size());
        this.f44331c = z11;
        this.f44332d = new AtomicInteger(list.size());
        m52436e(executor);
    }

    /* renamed from: a */
    public final void m52433a() throws InterruptedException {
        List<InterfaceFutureC11769o> list = this.f44329a;
        if (list == null || isDone()) {
            return;
        }
        for (InterfaceFutureC11769o interfaceFutureC11769o : list) {
            while (!interfaceFutureC11769o.isDone()) {
                try {
                    interfaceFutureC11769o.get();
                } catch (Error e11) {
                    throw e11;
                } catch (InterruptedException e12) {
                    throw e12;
                } catch (Throwable unused) {
                    if (this.f44331c) {
                        return;
                    }
                }
            }
        }
    }

    @Override // com.google.common.util.concurrent.InterfaceFutureC11769o
    /* renamed from: b */
    public void mo5612b(Runnable runnable, Executor executor) {
        this.f44333e.mo5612b(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public List get() throws InterruptedException {
        m52433a();
        return (List) this.f44333e.get();
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z11) {
        List list = this.f44329a;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceFutureC11769o) it.next()).cancel(z11);
            }
        }
        return this.f44333e.cancel(z11);
    }

    @Override // java.util.concurrent.Future
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public List get(long j11, TimeUnit timeUnit) {
        return (List) this.f44333e.get(j11, timeUnit);
    }

    /* renamed from: e */
    public final void m52436e(Executor executor) {
        mo5612b(new b(), AbstractC1101a.m4330a());
        if (this.f44329a.isEmpty()) {
            this.f44334f.m5632c(new ArrayList(this.f44330b));
            return;
        }
        for (int i11 = 0; i11 < this.f44329a.size(); i11++) {
            this.f44330b.add(null);
        }
        List list = this.f44329a;
        for (int i12 = 0; i12 < list.size(); i12++) {
            InterfaceFutureC11769o interfaceFutureC11769o = (InterfaceFutureC11769o) list.get(i12);
            interfaceFutureC11769o.mo5612b(new c(i12, interfaceFutureC11769o), executor);
        }
    }

    /* renamed from: f */
    public void m52437f(int i11, Future future) {
        CallbackToFutureAdapter.C1421a c1421a;
        ArrayList arrayList;
        List list = this.f44330b;
        if (isDone() || list == null) {
            AbstractC1614i.m7171j(this.f44331c, "Future was done before all dependencies completed");
            return;
        }
        try {
            try {
                try {
                    try {
                        try {
                            AbstractC1614i.m7171j(future.isDone(), "Tried to set value from future which is not done");
                            list.set(i11, AbstractC15002n.m52417m(future));
                            int iDecrementAndGet = this.f44332d.decrementAndGet();
                            AbstractC1614i.m7171j(iDecrementAndGet >= 0, "Less than 0 remaining futures");
                            if (iDecrementAndGet == 0) {
                                List list2 = this.f44330b;
                                if (list2 != null) {
                                    this.f44334f.m5632c(new ArrayList(list2));
                                } else {
                                    AbstractC1614i.m7170i(isDone());
                                }
                            }
                        } catch (RuntimeException e11) {
                            if (this.f44331c) {
                                this.f44334f.m5635f(e11);
                            }
                            int iDecrementAndGet2 = this.f44332d.decrementAndGet();
                            AbstractC1614i.m7171j(iDecrementAndGet2 >= 0, "Less than 0 remaining futures");
                            if (iDecrementAndGet2 == 0) {
                                List list3 = this.f44330b;
                                if (list3 != null) {
                                    c1421a = this.f44334f;
                                    arrayList = new ArrayList(list3);
                                    c1421a.m5632c(arrayList);
                                    return;
                                }
                                AbstractC1614i.m7170i(isDone());
                            }
                        }
                    } catch (Error e12) {
                        this.f44334f.m5635f(e12);
                        int iDecrementAndGet3 = this.f44332d.decrementAndGet();
                        AbstractC1614i.m7171j(iDecrementAndGet3 >= 0, "Less than 0 remaining futures");
                        if (iDecrementAndGet3 == 0) {
                            List list4 = this.f44330b;
                            if (list4 != null) {
                                c1421a = this.f44334f;
                                arrayList = new ArrayList(list4);
                                c1421a.m5632c(arrayList);
                                return;
                            }
                            AbstractC1614i.m7170i(isDone());
                        }
                    }
                } catch (CancellationException unused) {
                    if (this.f44331c) {
                        cancel(false);
                    }
                    int iDecrementAndGet4 = this.f44332d.decrementAndGet();
                    AbstractC1614i.m7171j(iDecrementAndGet4 >= 0, "Less than 0 remaining futures");
                    if (iDecrementAndGet4 == 0) {
                        List list5 = this.f44330b;
                        if (list5 != null) {
                            c1421a = this.f44334f;
                            arrayList = new ArrayList(list5);
                            c1421a.m5632c(arrayList);
                            return;
                        }
                        AbstractC1614i.m7170i(isDone());
                    }
                }
            } catch (ExecutionException e13) {
                if (this.f44331c) {
                    this.f44334f.m5635f(e13.getCause());
                }
                int iDecrementAndGet5 = this.f44332d.decrementAndGet();
                AbstractC1614i.m7171j(iDecrementAndGet5 >= 0, "Less than 0 remaining futures");
                if (iDecrementAndGet5 == 0) {
                    List list6 = this.f44330b;
                    if (list6 != null) {
                        c1421a = this.f44334f;
                        arrayList = new ArrayList(list6);
                        c1421a.m5632c(arrayList);
                        return;
                    }
                    AbstractC1614i.m7170i(isDone());
                }
            }
        } catch (Throwable th2) {
            int iDecrementAndGet6 = this.f44332d.decrementAndGet();
            AbstractC1614i.m7171j(iDecrementAndGet6 >= 0, "Less than 0 remaining futures");
            if (iDecrementAndGet6 == 0) {
                List list7 = this.f44330b;
                if (list7 != null) {
                    this.f44334f.m5632c(new ArrayList(list7));
                } else {
                    AbstractC1614i.m7170i(isDone());
                }
            }
            throw th2;
        }
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f44333e.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f44333e.isDone();
    }
}
