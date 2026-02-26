package androidx.camera.core.impl;

import android.os.SystemClock;
import androidx.camera.core.impl.C1077r1;
import androidx.camera.core.impl.InterfaceC1124w1;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.AbstractC1614i;
import androidx.view.C2141c0;
import androidx.view.InterfaceC2143d0;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: androidx.camera.core.impl.r1 */
/* loaded from: classes3.dex */
public final class C1077r1 implements InterfaceC1124w1 {

    /* renamed from: a */
    public final C2141c0 f3813a = new C2141c0();

    /* renamed from: b */
    public final Map f3814b = new HashMap();

    /* renamed from: androidx.camera.core.impl.r1$a */
    public static final class a implements InterfaceC2143d0 {

        /* renamed from: a */
        public final AtomicBoolean f3815a = new AtomicBoolean(true);

        /* renamed from: b */
        public final InterfaceC1124w1.a f3816b;

        /* renamed from: c */
        public final Executor f3817c;

        public a(Executor executor, InterfaceC1124w1.a aVar) {
            this.f3817c = executor;
            this.f3816b = aVar;
        }

        /* renamed from: b */
        public static /* synthetic */ void m4247b(a aVar, b bVar) {
            if (aVar.f3815a.get()) {
                if (bVar.m4251a()) {
                    aVar.f3816b.mo4082a(bVar.m4253d());
                } else {
                    AbstractC1614i.m7168g(bVar.m4252c());
                    aVar.f3816b.onError(bVar.m4252c());
                }
            }
        }

        /* renamed from: c */
        public void m4248c() {
            this.f3815a.set(false);
        }

        @Override // androidx.view.InterfaceC2143d0
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo3238a(final b bVar) {
            this.f3817c.execute(new Runnable() { // from class: androidx.camera.core.impl.q1
                @Override // java.lang.Runnable
                public final void run() {
                    C1077r1.a.m4247b(this.f3809a, bVar);
                }
            });
        }
    }

    /* renamed from: androidx.camera.core.impl.r1$b */
    public static final class b {

        /* renamed from: a */
        public final Object f3818a;

        /* renamed from: b */
        public final Throwable f3819b;

        public b(Object obj, Throwable th2) {
            this.f3818a = obj;
            this.f3819b = th2;
        }

        /* renamed from: b */
        public static b m4250b(Object obj) {
            return new b(obj, null);
        }

        /* renamed from: a */
        public boolean m4251a() {
            return this.f3819b == null;
        }

        /* renamed from: c */
        public Throwable m4252c() {
            return this.f3819b;
        }

        /* renamed from: d */
        public Object m4253d() {
            if (m4251a()) {
                return this.f3818a;
            }
            throw new IllegalStateException("Result contains an error. Does not contain a value.");
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("[Result: <");
            if (m4251a()) {
                str = "Value: " + this.f3818a;
            } else {
                str = "Error: " + this.f3819b;
            }
            sb2.append(str);
            sb2.append(">]");
            return sb2.toString();
        }
    }

    /* renamed from: a */
    public static /* synthetic */ Object m4242a(final C1077r1 c1077r1, final CallbackToFutureAdapter.C1421a c1421a) {
        c1077r1.getClass();
        AbstractC1101a.m4333d().execute(new Runnable() { // from class: androidx.camera.core.impl.p1
            @Override // java.lang.Runnable
            public final void run() {
                C1077r1.m4244f(this.f3802a, c1421a);
            }
        });
        return c1077r1 + " [fetch@" + SystemClock.uptimeMillis() + "]";
    }

    /* renamed from: f */
    public static /* synthetic */ void m4244f(C1077r1 c1077r1, CallbackToFutureAdapter.C1421a c1421a) {
        b bVar = (b) c1077r1.f3813a.mo3271f();
        if (bVar == null) {
            c1421a.m5635f(new IllegalStateException("Observable has not yet been initialized with a value."));
        } else if (bVar.m4251a()) {
            c1421a.m5632c(bVar.m4253d());
        } else {
            AbstractC1614i.m7168g(bVar.m4252c());
            c1421a.m5635f(bVar.m4252c());
        }
    }

    /* renamed from: g */
    public static /* synthetic */ void m4245g(C1077r1 c1077r1, a aVar, a aVar2) {
        if (aVar != null) {
            c1077r1.f3813a.mo10282n(aVar);
        }
        c1077r1.f3813a.m10278j(aVar2);
    }

    @Override // androidx.camera.core.impl.InterfaceC1124w1
    /* renamed from: b */
    public InterfaceFutureC11769o mo4222b() {
        return CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: androidx.camera.core.impl.m1
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return C1077r1.m4242a(this.f3776a, c1421a);
            }
        });
    }

    @Override // androidx.camera.core.impl.InterfaceC1124w1
    /* renamed from: c */
    public void mo4223c(Executor executor, InterfaceC1124w1.a aVar) {
        synchronized (this.f3814b) {
            try {
                final a aVar2 = (a) this.f3814b.get(aVar);
                if (aVar2 != null) {
                    aVar2.m4248c();
                }
                final a aVar3 = new a(executor, aVar);
                this.f3814b.put(aVar, aVar3);
                AbstractC1101a.m4333d().execute(new Runnable() { // from class: androidx.camera.core.impl.o1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1077r1.m4245g(this.f3783a, aVar2, aVar3);
                    }
                });
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.impl.InterfaceC1124w1
    /* renamed from: d */
    public void mo4224d(InterfaceC1124w1.a aVar) {
        synchronized (this.f3814b) {
            try {
                final a aVar2 = (a) this.f3814b.remove(aVar);
                if (aVar2 != null) {
                    aVar2.m4248c();
                    AbstractC1101a.m4333d().execute(new Runnable() { // from class: androidx.camera.core.impl.n1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f3778a.f3813a.mo10282n(aVar2);
                        }
                    });
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: h */
    public void m4246h(Object obj) {
        this.f3813a.mo10281m(b.m4250b(obj));
    }
}
