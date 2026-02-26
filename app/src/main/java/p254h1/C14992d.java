package p254h1;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.AbstractC1614i;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import p632u0.InterfaceC21967a;

/* renamed from: h1.d */
/* loaded from: classes3.dex */
public class C14992d implements InterfaceFutureC11769o {

    /* renamed from: a */
    public final InterfaceFutureC11769o f44296a;

    /* renamed from: b */
    public CallbackToFutureAdapter.C1421a f44297b;

    /* renamed from: h1.d$a */
    public class a implements CallbackToFutureAdapter.InterfaceC1422b {
        public a() {
        }

        @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
        /* renamed from: a */
        public Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
            AbstractC1614i.m7171j(C14992d.this.f44297b == null, "The result can only set once!");
            C14992d.this.f44297b = c1421a;
            return "FutureChain[" + C14992d.this + "]";
        }
    }

    public C14992d(InterfaceFutureC11769o interfaceFutureC11769o) {
        this.f44296a = (InterfaceFutureC11769o) AbstractC1614i.m7168g(interfaceFutureC11769o);
    }

    /* renamed from: a */
    public static C14992d m52400a(InterfaceFutureC11769o interfaceFutureC11769o) {
        return interfaceFutureC11769o instanceof C14992d ? (C14992d) interfaceFutureC11769o : new C14992d(interfaceFutureC11769o);
    }

    @Override // com.google.common.util.concurrent.InterfaceFutureC11769o
    /* renamed from: b */
    public void mo5612b(Runnable runnable, Executor executor) {
        this.f44296a.mo5612b(runnable, executor);
    }

    /* renamed from: c */
    public boolean m52401c(Object obj) {
        CallbackToFutureAdapter.C1421a c1421a = this.f44297b;
        if (c1421a != null) {
            return c1421a.m5632c(obj);
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z11) {
        return this.f44296a.cancel(z11);
    }

    /* renamed from: d */
    public boolean m52402d(Throwable th2) {
        CallbackToFutureAdapter.C1421a c1421a = this.f44297b;
        if (c1421a != null) {
            return c1421a.m5635f(th2);
        }
        return false;
    }

    /* renamed from: e */
    public final C14992d m52403e(InterfaceC21967a interfaceC21967a, Executor executor) {
        return (C14992d) AbstractC15002n.m52428x(this, interfaceC21967a, executor);
    }

    /* renamed from: f */
    public final C14992d m52404f(InterfaceC14989a interfaceC14989a, Executor executor) {
        return (C14992d) AbstractC15002n.m52429y(this, interfaceC14989a, executor);
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.f44296a.get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f44296a.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f44296a.isDone();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j11, TimeUnit timeUnit) {
        return this.f44296a.get(j11, timeUnit);
    }

    public C14992d() {
        this.f44296a = CallbackToFutureAdapter.m5629a(new a());
    }
}
