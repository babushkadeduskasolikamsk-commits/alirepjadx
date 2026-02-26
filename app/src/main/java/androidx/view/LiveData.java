package androidx.view;

import androidx.lifecycle.LiveData.c;
import androidx.view.Lifecycle;
import java.util.Map;
import p596s0.C21329a;
import p611t0.C21657b;

/* loaded from: classes.dex */
public abstract class LiveData {

    /* renamed from: k */
    public static final Object f7737k = new Object();

    /* renamed from: a */
    public final Object f7738a;

    /* renamed from: b */
    public C21657b f7739b;

    /* renamed from: c */
    public int f7740c;

    /* renamed from: d */
    public boolean f7741d;

    /* renamed from: e */
    public volatile Object f7742e;

    /* renamed from: f */
    public volatile Object f7743f;

    /* renamed from: g */
    public int f7744g;

    /* renamed from: h */
    public boolean f7745h;

    /* renamed from: i */
    public boolean f7746i;

    /* renamed from: j */
    public final Runnable f7747j;

    public class LifecycleBoundObserver extends c implements InterfaceC2172s {

        /* renamed from: e */
        public final InterfaceC2178v f7748e;

        public LifecycleBoundObserver(InterfaceC2178v interfaceC2178v, InterfaceC2143d0 interfaceC2143d0) {
            super(interfaceC2143d0);
            this.f7748e = interfaceC2178v;
        }

        /* renamed from: c */
        public void m10284c() {
            this.f7748e.mo1133U1().mo10260d(this);
        }

        /* renamed from: d */
        public boolean m10285d(InterfaceC2178v interfaceC2178v) {
            return this.f7748e == interfaceC2178v;
        }

        /* renamed from: e */
        public boolean m10286e() {
            return this.f7748e.mo1133U1().mo10258b().isAtLeast(Lifecycle.State.STARTED);
        }

        @Override // androidx.view.InterfaceC2172s
        /* renamed from: g */
        public void mo1155g(InterfaceC2178v interfaceC2178v, Lifecycle.Event event) {
            Lifecycle.State stateMo10258b = this.f7748e.mo1133U1().mo10258b();
            if (stateMo10258b == Lifecycle.State.DESTROYED) {
                LiveData.this.mo10282n(this.f7752a);
                return;
            }
            Lifecycle.State state = null;
            while (state != stateMo10258b) {
                m10288a(m10286e());
                state = stateMo10258b;
                stateMo10258b = this.f7748e.mo1133U1().mo10258b();
            }
        }
    }

    /* renamed from: androidx.lifecycle.LiveData$a */
    public class RunnableC2123a implements Runnable {
        public RunnableC2123a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (LiveData.this.f7738a) {
                obj = LiveData.this.f7743f;
                LiveData.this.f7743f = LiveData.f7737k;
            }
            LiveData.this.mo10283o(obj);
        }
    }

    /* renamed from: androidx.lifecycle.LiveData$b */
    public class C2124b extends AbstractC2125c {
        public C2124b(InterfaceC2143d0 interfaceC2143d0) {
            super(interfaceC2143d0);
        }

        @Override // androidx.view.LiveData.AbstractC2125c
        /* renamed from: e */
        public boolean mo10287e() {
            return true;
        }
    }

    /* renamed from: androidx.lifecycle.LiveData$c */
    public abstract class AbstractC2125c {

        /* renamed from: a */
        public final InterfaceC2143d0 f7752a;

        /* renamed from: b */
        public boolean f7753b;

        /* renamed from: c */
        public int f7754c = -1;

        public AbstractC2125c(InterfaceC2143d0 interfaceC2143d0) {
            this.f7752a = interfaceC2143d0;
        }

        /* renamed from: a */
        public void m10288a(boolean z11) {
            if (z11 == this.f7753b) {
                return;
            }
            this.f7753b = z11;
            LiveData.this.m10272c(z11 ? 1 : -1);
            if (this.f7753b) {
                LiveData.this.m10274e(this);
            }
        }

        /* renamed from: c */
        public void m10289c() {
        }

        /* renamed from: d */
        public boolean m10290d(InterfaceC2178v interfaceC2178v) {
            return false;
        }

        /* renamed from: e */
        public abstract boolean mo10287e();
    }

    public LiveData(Object obj) {
        this.f7738a = new Object();
        this.f7739b = new C21657b();
        this.f7740c = 0;
        this.f7743f = f7737k;
        this.f7747j = new RunnableC2123a();
        this.f7742e = obj;
        this.f7744g = 0;
    }

    /* renamed from: b */
    public static void m10271b(String str) {
        if (C21329a.m68549e().mo68551b()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    /* renamed from: c */
    public void m10272c(int i11) {
        int i12 = this.f7740c;
        this.f7740c = i11 + i12;
        if (this.f7741d) {
            return;
        }
        this.f7741d = true;
        while (true) {
            try {
                int i13 = this.f7740c;
                if (i12 == i13) {
                    this.f7741d = false;
                    return;
                }
                boolean z11 = i12 == 0 && i13 > 0;
                boolean z12 = i12 > 0 && i13 == 0;
                if (z11) {
                    mo10279k();
                } else if (z12) {
                    mo10280l();
                }
                i12 = i13;
            } catch (Throwable th2) {
                this.f7741d = false;
                throw th2;
            }
        }
    }

    /* renamed from: d */
    public final void m10273d(AbstractC2125c abstractC2125c) {
        if (abstractC2125c.f7753b) {
            if (!abstractC2125c.mo10287e()) {
                abstractC2125c.m10288a(false);
                return;
            }
            int i11 = abstractC2125c.f7754c;
            int i12 = this.f7744g;
            if (i11 >= i12) {
                return;
            }
            abstractC2125c.f7754c = i12;
            abstractC2125c.f7752a.mo3238a(this.f7742e);
        }
    }

    /* renamed from: e */
    public void m10274e(AbstractC2125c abstractC2125c) {
        if (this.f7745h) {
            this.f7746i = true;
            return;
        }
        this.f7745h = true;
        do {
            this.f7746i = false;
            if (abstractC2125c != null) {
                m10273d(abstractC2125c);
                abstractC2125c = null;
            } else {
                C21657b.d dVarM69404f = this.f7739b.m69404f();
                while (dVarM69404f.hasNext()) {
                    m10273d((AbstractC2125c) ((Map.Entry) dVarM69404f.next()).getValue());
                    if (this.f7746i) {
                        break;
                    }
                }
            }
        } while (this.f7746i);
        this.f7745h = false;
    }

    /* renamed from: f */
    public Object mo3271f() {
        Object obj = this.f7742e;
        if (obj != f7737k) {
            return obj;
        }
        return null;
    }

    /* renamed from: g */
    public int m10275g() {
        return this.f7744g;
    }

    /* renamed from: h */
    public boolean m10276h() {
        return this.f7740c > 0;
    }

    /* renamed from: i */
    public void m10277i(InterfaceC2178v interfaceC2178v, InterfaceC2143d0 interfaceC2143d0) {
        m10271b("observe");
        if (interfaceC2178v.mo1133U1().mo10258b() == Lifecycle.State.DESTROYED) {
            return;
        }
        LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(interfaceC2178v, interfaceC2143d0);
        AbstractC2125c abstractC2125c = (AbstractC2125c) this.f7739b.mo69400l(interfaceC2143d0, lifecycleBoundObserver);
        if (abstractC2125c != null && !abstractC2125c.m10290d(interfaceC2178v)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (abstractC2125c != null) {
            return;
        }
        interfaceC2178v.mo1133U1().mo10257a(lifecycleBoundObserver);
    }

    /* renamed from: j */
    public void m10278j(InterfaceC2143d0 interfaceC2143d0) {
        m10271b("observeForever");
        C2124b c2124b = new C2124b(interfaceC2143d0);
        AbstractC2125c abstractC2125c = (AbstractC2125c) this.f7739b.mo69400l(interfaceC2143d0, c2124b);
        if (abstractC2125c instanceof LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (abstractC2125c != null) {
            return;
        }
        c2124b.m10288a(true);
    }

    /* renamed from: k */
    public void mo10279k() {
    }

    /* renamed from: l */
    public void mo10280l() {
    }

    /* renamed from: m */
    public void mo10281m(Object obj) {
        boolean z11;
        synchronized (this.f7738a) {
            z11 = this.f7743f == f7737k;
            this.f7743f = obj;
        }
        if (z11) {
            C21329a.m68549e().mo68552c(this.f7747j);
        }
    }

    /* renamed from: n */
    public void mo10282n(InterfaceC2143d0 interfaceC2143d0) {
        m10271b("removeObserver");
        AbstractC2125c abstractC2125c = (AbstractC2125c) this.f7739b.mo69401o(interfaceC2143d0);
        if (abstractC2125c == null) {
            return;
        }
        abstractC2125c.m10289c();
        abstractC2125c.m10288a(false);
    }

    /* renamed from: o */
    public void mo10283o(Object obj) {
        m10271b("setValue");
        this.f7744g++;
        this.f7742e = obj;
        m10274e(null);
    }

    public LiveData() {
        this.f7738a = new Object();
        this.f7739b = new C21657b();
        this.f7740c = 0;
        Object obj = f7737k;
        this.f7743f = obj;
        this.f7747j = new RunnableC2123a();
        this.f7742e = obj;
        this.f7744g = -1;
    }
}
