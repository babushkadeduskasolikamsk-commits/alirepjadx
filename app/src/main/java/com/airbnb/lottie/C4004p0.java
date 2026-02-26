package com.airbnb.lottie;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import p669v6.AbstractC22411d;
import p669v6.ThreadFactoryC22412e;

/* renamed from: com.airbnb.lottie.p0 */
/* loaded from: classes3.dex */
public class C4004p0 {

    /* renamed from: e */
    public static Executor f13530e = Executors.newCachedThreadPool(new ThreadFactoryC22412e());

    /* renamed from: a */
    public final Set f13531a;

    /* renamed from: b */
    public final Set f13532b;

    /* renamed from: c */
    public final Handler f13533c;

    /* renamed from: d */
    public volatile C4000n0 f13534d;

    /* renamed from: com.airbnb.lottie.p0$a */
    public static class a extends FutureTask {

        /* renamed from: a */
        public C4004p0 f13535a;

        public a(C4004p0 c4004p0, Callable callable) {
            super(callable);
            this.f13535a = c4004p0;
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            try {
                if (isCancelled()) {
                    return;
                }
                try {
                    this.f13535a.m16729l((C4000n0) get());
                } catch (InterruptedException | ExecutionException e11) {
                    this.f13535a.m16729l(new C4000n0(e11));
                }
            } finally {
                this.f13535a = null;
            }
        }
    }

    public C4004p0(Callable callable) {
        this(callable, false);
    }

    /* renamed from: c */
    public synchronized C4004p0 m16720c(InterfaceC3986j0 interfaceC3986j0) {
        try {
            C4000n0 c4000n0 = this.f13534d;
            if (c4000n0 != null && c4000n0.m16716a() != null) {
                interfaceC3986j0.onResult(c4000n0.m16716a());
            }
            this.f13532b.add(interfaceC3986j0);
        } catch (Throwable th2) {
            throw th2;
        }
        return this;
    }

    /* renamed from: d */
    public synchronized C4004p0 m16721d(InterfaceC3986j0 interfaceC3986j0) {
        try {
            C4000n0 c4000n0 = this.f13534d;
            if (c4000n0 != null && c4000n0.m16717b() != null) {
                interfaceC3986j0.onResult(c4000n0.m16717b());
            }
            this.f13531a.add(interfaceC3986j0);
        } catch (Throwable th2) {
            throw th2;
        }
        return this;
    }

    /* renamed from: e */
    public C4000n0 m16722e() {
        return this.f13534d;
    }

    /* renamed from: f */
    public final synchronized void m16723f(Throwable th2) {
        ArrayList arrayList = new ArrayList(this.f13532b);
        if (arrayList.isEmpty()) {
            AbstractC22411d.m71479d("Lottie encountered an error but no failure listener was added:", th2);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC3986j0) it.next()).onResult(th2);
        }
    }

    /* renamed from: g */
    public final void m16724g() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m16725h();
        } else {
            this.f13533c.post(new Runnable() { // from class: com.airbnb.lottie.o0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f13525a.m16725h();
                }
            });
        }
    }

    /* renamed from: h */
    public final void m16725h() {
        C4000n0 c4000n0 = this.f13534d;
        if (c4000n0 == null) {
            return;
        }
        if (c4000n0.m16717b() != null) {
            m16726i(c4000n0.m16717b());
        } else {
            m16723f(c4000n0.m16716a());
        }
    }

    /* renamed from: i */
    public final synchronized void m16726i(Object obj) {
        Iterator it = new ArrayList(this.f13531a).iterator();
        while (it.hasNext()) {
            ((InterfaceC3986j0) it.next()).onResult(obj);
        }
    }

    /* renamed from: j */
    public synchronized C4004p0 m16727j(InterfaceC3986j0 interfaceC3986j0) {
        this.f13532b.remove(interfaceC3986j0);
        return this;
    }

    /* renamed from: k */
    public synchronized C4004p0 m16728k(InterfaceC3986j0 interfaceC3986j0) {
        this.f13531a.remove(interfaceC3986j0);
        return this;
    }

    /* renamed from: l */
    public final void m16729l(C4000n0 c4000n0) {
        if (this.f13534d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.f13534d = c4000n0;
        m16724g();
    }

    public C4004p0(Object obj) {
        this.f13531a = new LinkedHashSet(1);
        this.f13532b = new LinkedHashSet(1);
        this.f13533c = new Handler(Looper.getMainLooper());
        this.f13534d = null;
        m16729l(new C4000n0(obj));
    }

    public C4004p0(Callable callable, boolean z11) {
        this.f13531a = new LinkedHashSet(1);
        this.f13532b = new LinkedHashSet(1);
        this.f13533c = new Handler(Looper.getMainLooper());
        this.f13534d = null;
        if (z11) {
            try {
                m16729l((C4000n0) callable.call());
                return;
            } catch (Throwable th2) {
                m16729l(new C4000n0(th2));
                return;
            }
        }
        f13530e.execute(new a(this, callable));
    }
}
