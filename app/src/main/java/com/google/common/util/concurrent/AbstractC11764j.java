package com.google.common.util.concurrent;

import com.google.common.base.AbstractC11262j;
import com.google.common.base.AbstractC11267o;
import com.google.common.base.InterfaceC11259g;
import com.google.common.util.concurrent.C11768n;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import w20.AbstractC22627a;
import w20.AbstractC22628b;

/* renamed from: com.google.common.util.concurrent.j */
/* loaded from: classes5.dex */
public abstract class AbstractC11764j extends AbstractC11767m {

    /* renamed from: com.google.common.util.concurrent.j$a */
    public static final class a implements Runnable {

        /* renamed from: a */
        public final Future f35751a;

        /* renamed from: b */
        public final InterfaceC11763i f35752b;

        public a(Future future, InterfaceC11763i interfaceC11763i) {
            this.f35751a = future;
            this.f35752b = interfaceC11763i;
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable thM72050a;
            Object obj = this.f35751a;
            if ((obj instanceof AbstractC22627a) && (thM72050a = AbstractC22628b.m72050a((AbstractC22627a) obj)) != null) {
                this.f35752b.onFailure(thM72050a);
                return;
            }
            try {
                this.f35752b.onSuccess(AbstractC11764j.m41913b(this.f35751a));
            } catch (Error e11) {
                e = e11;
                this.f35752b.onFailure(e);
            } catch (RuntimeException e12) {
                e = e12;
                this.f35752b.onFailure(e);
            } catch (ExecutionException e13) {
                this.f35752b.onFailure(e13.getCause());
            }
        }

        public String toString() {
            return AbstractC11262j.m40576b(this).m40587j(this.f35752b).toString();
        }
    }

    /* renamed from: a */
    public static void m41912a(InterfaceFutureC11769o interfaceFutureC11769o, InterfaceC11763i interfaceC11763i, Executor executor) {
        AbstractC11267o.m40615p(interfaceC11763i);
        interfaceFutureC11769o.mo5612b(new a(interfaceFutureC11769o, interfaceC11763i), executor);
    }

    /* renamed from: b */
    public static Object m41913b(Future future) {
        AbstractC11267o.m40624y(future.isDone(), "Future was expected to be done: %s", future);
        return AbstractC11777w.m41931a(future);
    }

    /* renamed from: c */
    public static InterfaceFutureC11769o m41914c(Throwable th2) {
        AbstractC11267o.m40615p(th2);
        return new C11768n.a(th2);
    }

    /* renamed from: d */
    public static InterfaceFutureC11769o m41915d(Object obj) {
        return obj == null ? C11768n.f35754b : new C11768n(obj);
    }

    /* renamed from: e */
    public static InterfaceFutureC11769o m41916e(InterfaceFutureC11769o interfaceFutureC11769o, InterfaceC11259g interfaceC11259g, Executor executor) {
        return AbstractRunnableC11756b.m41905H(interfaceFutureC11769o, interfaceC11259g, executor);
    }
}
