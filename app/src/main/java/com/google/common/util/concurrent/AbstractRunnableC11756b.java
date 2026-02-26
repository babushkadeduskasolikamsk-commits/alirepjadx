package com.google.common.util.concurrent;

import com.google.common.base.AbstractC11267o;
import com.google.common.base.InterfaceC11259g;
import com.google.common.util.concurrent.AbstractC11762h;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* renamed from: com.google.common.util.concurrent.b */
/* loaded from: classes5.dex */
public abstract class AbstractRunnableC11756b extends AbstractC11762h.a implements Runnable {

    /* renamed from: h */
    public InterfaceFutureC11769o f35737h;

    /* renamed from: i */
    public Object f35738i;

    /* renamed from: com.google.common.util.concurrent.b$a */
    public static final class a extends AbstractRunnableC11756b {
        public a(InterfaceFutureC11769o interfaceFutureC11769o, InterfaceC11259g interfaceC11259g) {
            super(interfaceFutureC11769o, interfaceC11259g);
        }

        @Override // com.google.common.util.concurrent.AbstractRunnableC11756b
        /* renamed from: J */
        public void mo41907J(Object obj) {
            mo41868D(obj);
        }

        @Override // com.google.common.util.concurrent.AbstractRunnableC11756b
        /* renamed from: K, reason: merged with bridge method [inline-methods] */
        public Object mo41906I(InterfaceC11259g interfaceC11259g, Object obj) {
            return interfaceC11259g.apply(obj);
        }
    }

    public AbstractRunnableC11756b(InterfaceFutureC11769o interfaceFutureC11769o, Object obj) {
        this.f35737h = (InterfaceFutureC11769o) AbstractC11267o.m40615p(interfaceFutureC11769o);
        this.f35738i = AbstractC11267o.m40615p(obj);
    }

    /* renamed from: H */
    public static InterfaceFutureC11769o m41905H(InterfaceFutureC11769o interfaceFutureC11769o, InterfaceC11259g interfaceC11259g, Executor executor) {
        AbstractC11267o.m40615p(interfaceC11259g);
        a aVar = new a(interfaceFutureC11769o, interfaceC11259g);
        interfaceFutureC11769o.mo5612b(aVar, AbstractC11771q.m41926b(executor, aVar));
        return aVar;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    /* renamed from: A */
    public String mo41865A() {
        String string;
        InterfaceFutureC11769o interfaceFutureC11769o = this.f35737h;
        Object obj = this.f35738i;
        String strMo41865A = super.mo41865A();
        if (interfaceFutureC11769o != null) {
            String strValueOf = String.valueOf(interfaceFutureC11769o);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 16);
            sb2.append("inputFuture=[");
            sb2.append(strValueOf);
            sb2.append("], ");
            string = sb2.toString();
        } else {
            string = "";
        }
        if (obj == null) {
            if (strMo41865A == null) {
                return null;
            }
            String strValueOf2 = String.valueOf(string);
            return strMo41865A.length() != 0 ? strValueOf2.concat(strMo41865A) : new String(strValueOf2);
        }
        String strValueOf3 = String.valueOf(obj);
        StringBuilder sb3 = new StringBuilder(String.valueOf(string).length() + 11 + strValueOf3.length());
        sb3.append(string);
        sb3.append("function=[");
        sb3.append(strValueOf3);
        sb3.append("]");
        return sb3.toString();
    }

    /* renamed from: I */
    public abstract Object mo41906I(Object obj, Object obj2);

    /* renamed from: J */
    public abstract void mo41907J(Object obj);

    @Override // com.google.common.util.concurrent.AbstractFuture
    /* renamed from: o */
    public final void mo41875o() {
        m41881z(this.f35737h);
        this.f35737h = null;
        this.f35738i = null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceFutureC11769o interfaceFutureC11769o = this.f35737h;
        Object obj = this.f35738i;
        if ((isCancelled() | (interfaceFutureC11769o == null)) || (obj == null)) {
            return;
        }
        this.f35737h = null;
        if (interfaceFutureC11769o.isCancelled()) {
            m41870F(interfaceFutureC11769o);
            return;
        }
        try {
            try {
                Object objMo41906I = mo41906I(obj, AbstractC11764j.m41913b(interfaceFutureC11769o));
                this.f35738i = null;
                mo41907J(objMo41906I);
            } catch (Throwable th2) {
                try {
                    mo41869E(th2);
                } finally {
                    this.f35738i = null;
                }
            }
        } catch (Error e11) {
            mo41869E(e11);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (RuntimeException e12) {
            mo41869E(e12);
        } catch (ExecutionException e13) {
            mo41869E(e13.getCause());
        }
    }
}
