package ag0;

import ag0.AbstractC0229m;
import hh0.AbstractC15131a;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import ug0.HandlerC22240a;

/* renamed from: ag0.k */
/* loaded from: classes6.dex */
public final class C0227k {

    /* renamed from: a */
    public final ExecutorService f561a;

    /* renamed from: b */
    public final HandlerC22240a f562b;

    /* renamed from: c */
    public final Callable f563c;

    /* renamed from: d */
    public final AbstractC0229m.b f564d;

    /* renamed from: e */
    public final c f565e;

    /* renamed from: f */
    public volatile Future f566f;

    /* renamed from: ag0.k$a */
    public class a implements Callable {

        /* renamed from: ag0.k$a$a, reason: collision with other inner class name */
        public class RunnableC23490a implements Runnable {
            public RunnableC23490a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                C0227k c0227k = C0227k.this;
                c0227k.f565e.mo716a(c0227k.f566f);
            }
        }

        public a() {
        }

        @Override // java.util.concurrent.Callable
        public final Object call() {
            HandlerC22240a handlerC22240a;
            try {
                try {
                    return C0227k.this.f563c.call();
                } catch (Exception e11) {
                    throw e11;
                }
            } finally {
                C0227k c0227k = C0227k.this;
                if (c0227k.f565e != null && (handlerC22240a = c0227k.f562b) != null) {
                    handlerC22240a.post(new RunnableC23490a());
                }
            }
        }
    }

    /* renamed from: ag0.k$b */
    public class b implements Future {

        /* renamed from: a */
        public final /* synthetic */ Future f569a;

        public b(Future future) {
            this.f569a = future;
        }

        @Override // java.util.concurrent.Future
        public final boolean cancel(boolean z11) {
            boolean zCancel = this.f569a.cancel(true);
            AbstractC0229m.b bVar = C0227k.this.f564d;
            if (bVar != null) {
                try {
                    AbstractC15131a.m52861j("ApiRequest", "try to disconnect");
                    bVar.f582a.m68385c();
                    AbstractC15131a.m52861j("ApiRequest", "disconnected");
                    return zCancel;
                } catch (Exception e11) {
                    AbstractC15131a.m52862k("ApiRequest", "failed to disconnect", e11);
                }
            }
            return zCancel;
        }

        @Override // java.util.concurrent.Future
        public final Object get() {
            return this.f569a.get();
        }

        @Override // java.util.concurrent.Future
        public final boolean isCancelled() {
            return this.f569a.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public final boolean isDone() {
            return this.f569a.isDone();
        }

        @Override // java.util.concurrent.Future
        public final Object get(long j11, TimeUnit timeUnit) {
            return this.f569a.get(j11, timeUnit);
        }
    }

    /* renamed from: ag0.k$c */
    public interface c {
        /* renamed from: a */
        void mo716a(Future future);
    }

    public C0227k(ExecutorService executorService, HandlerC22240a handlerC22240a, Callable callable, AbstractC0229m.b bVar, c cVar) {
        this.f562b = handlerC22240a;
        this.f561a = executorService;
        this.f563c = callable;
        this.f564d = bVar;
        this.f565e = cVar;
    }

    /* renamed from: f */
    public final Future m734f() {
        this.f566f = new b(this.f561a.submit(new a()));
        return this.f566f;
    }
}
