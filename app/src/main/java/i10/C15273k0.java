package i10;

import com.google.android.gms.tasks.DuplicateTaskCompletionException;
import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.gms.tasks.Task;
import d00.AbstractC13910m;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* renamed from: i10.k0 */
/* loaded from: classes.dex */
public final class C15273k0 extends Task {

    /* renamed from: a */
    public final Object f45190a = new Object();

    /* renamed from: b */
    public final C15265g0 f45191b = new C15265g0();

    /* renamed from: c */
    public boolean f45192c;

    /* renamed from: d */
    public volatile boolean f45193d;

    /* renamed from: e */
    public Object f45194e;

    /* renamed from: f */
    public Exception f45195f;

    /* renamed from: A */
    public final void m53173A() {
        if (this.f45193d) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    /* renamed from: B */
    public final void m53174B() {
        synchronized (this.f45190a) {
            try {
                if (this.f45192c) {
                    this.f45191b.m53165b(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.tasks.Task
    /* renamed from: a */
    public final Task mo37717a(InterfaceC15258d interfaceC15258d) {
        mo37718b(AbstractC15272k.f45188a, interfaceC15258d);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    /* renamed from: b */
    public final Task mo37718b(Executor executor, InterfaceC15258d interfaceC15258d) {
        this.f45191b.m53164a(new C15287w(executor, interfaceC15258d));
        m53174B();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    /* renamed from: c */
    public final Task mo37719c(InterfaceC15260e interfaceC15260e) {
        this.f45191b.m53164a(new C15289y(AbstractC15272k.f45188a, interfaceC15260e));
        m53174B();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    /* renamed from: d */
    public final Task mo37720d(Executor executor, InterfaceC15260e interfaceC15260e) {
        this.f45191b.m53164a(new C15289y(executor, interfaceC15260e));
        m53174B();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    /* renamed from: e */
    public final Task mo37721e(InterfaceC15262f interfaceC15262f) {
        mo37722f(AbstractC15272k.f45188a, interfaceC15262f);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    /* renamed from: f */
    public final Task mo37722f(Executor executor, InterfaceC15262f interfaceC15262f) {
        this.f45191b.m53164a(new C15253a0(executor, interfaceC15262f));
        m53174B();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    /* renamed from: g */
    public final Task mo37723g(InterfaceC15264g interfaceC15264g) {
        mo37724h(AbstractC15272k.f45188a, interfaceC15264g);
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    /* renamed from: h */
    public final Task mo37724h(Executor executor, InterfaceC15264g interfaceC15264g) {
        this.f45191b.m53164a(new C15257c0(executor, interfaceC15264g));
        m53174B();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    /* renamed from: i */
    public final Task mo37725i(Executor executor, InterfaceC15256c interfaceC15256c) {
        C15273k0 c15273k0 = new C15273k0();
        this.f45191b.m53164a(new C15283s(executor, interfaceC15256c, c15273k0));
        m53174B();
        return c15273k0;
    }

    @Override // com.google.android.gms.tasks.Task
    /* renamed from: j */
    public final Task mo37726j(InterfaceC15256c interfaceC15256c) {
        return mo37727k(AbstractC15272k.f45188a, interfaceC15256c);
    }

    @Override // com.google.android.gms.tasks.Task
    /* renamed from: k */
    public final Task mo37727k(Executor executor, InterfaceC15256c interfaceC15256c) {
        C15273k0 c15273k0 = new C15273k0();
        this.f45191b.m53164a(new C15285u(executor, interfaceC15256c, c15273k0));
        m53174B();
        return c15273k0;
    }

    @Override // com.google.android.gms.tasks.Task
    /* renamed from: l */
    public final Exception mo37728l() {
        Exception exc;
        synchronized (this.f45190a) {
            exc = this.f45195f;
        }
        return exc;
    }

    @Override // com.google.android.gms.tasks.Task
    /* renamed from: m */
    public final Object mo37729m() {
        Object obj;
        synchronized (this.f45190a) {
            try {
                m53180y();
                m53173A();
                Exception exc = this.f45195f;
                if (exc != null) {
                    throw new RuntimeExecutionException(exc);
                }
                obj = this.f45194e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }

    @Override // com.google.android.gms.tasks.Task
    /* renamed from: n */
    public final Object mo37730n(Class cls) {
        Object obj;
        synchronized (this.f45190a) {
            try {
                m53180y();
                m53173A();
                if (cls.isInstance(this.f45195f)) {
                    throw ((Throwable) cls.cast(this.f45195f));
                }
                Exception exc = this.f45195f;
                if (exc != null) {
                    throw new RuntimeExecutionException(exc);
                }
                obj = this.f45194e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }

    @Override // com.google.android.gms.tasks.Task
    /* renamed from: o */
    public final boolean mo37731o() {
        return this.f45193d;
    }

    @Override // com.google.android.gms.tasks.Task
    /* renamed from: p */
    public final boolean mo37732p() {
        boolean z11;
        synchronized (this.f45190a) {
            z11 = this.f45192c;
        }
        return z11;
    }

    @Override // com.google.android.gms.tasks.Task
    /* renamed from: q */
    public final boolean mo37733q() {
        boolean z11;
        synchronized (this.f45190a) {
            try {
                z11 = false;
                if (this.f45192c && !this.f45193d && this.f45195f == null) {
                    z11 = true;
                }
            } finally {
            }
        }
        return z11;
    }

    @Override // com.google.android.gms.tasks.Task
    /* renamed from: r */
    public final Task mo37734r(InterfaceC15268i interfaceC15268i) {
        Executor executor = AbstractC15272k.f45188a;
        C15273k0 c15273k0 = new C15273k0();
        this.f45191b.m53164a(new C15261e0(executor, interfaceC15268i, c15273k0));
        m53174B();
        return c15273k0;
    }

    @Override // com.google.android.gms.tasks.Task
    /* renamed from: s */
    public final Task mo37735s(Executor executor, InterfaceC15268i interfaceC15268i) {
        C15273k0 c15273k0 = new C15273k0();
        this.f45191b.m53164a(new C15261e0(executor, interfaceC15268i, c15273k0));
        m53174B();
        return c15273k0;
    }

    /* renamed from: t */
    public final void m53175t(Object obj) {
        synchronized (this.f45190a) {
            m53181z();
            this.f45192c = true;
            this.f45194e = obj;
        }
        this.f45191b.m53165b(this);
    }

    /* renamed from: u */
    public final boolean m53176u(Object obj) {
        synchronized (this.f45190a) {
            try {
                if (this.f45192c) {
                    return false;
                }
                this.f45192c = true;
                this.f45194e = obj;
                this.f45191b.m53165b(this);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: v */
    public final void m53177v(Exception exc) {
        AbstractC13910m.m49336m(exc, "Exception must not be null");
        synchronized (this.f45190a) {
            m53181z();
            this.f45192c = true;
            this.f45195f = exc;
        }
        this.f45191b.m53165b(this);
    }

    /* renamed from: w */
    public final boolean m53178w(Exception exc) {
        AbstractC13910m.m49336m(exc, "Exception must not be null");
        synchronized (this.f45190a) {
            try {
                if (this.f45192c) {
                    return false;
                }
                this.f45192c = true;
                this.f45195f = exc;
                this.f45191b.m53165b(this);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: x */
    public final boolean m53179x() {
        synchronized (this.f45190a) {
            try {
                if (this.f45192c) {
                    return false;
                }
                this.f45192c = true;
                this.f45193d = true;
                this.f45191b.m53165b(this);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: y */
    public final void m53180y() {
        AbstractC13910m.m49340q(this.f45192c, "Task is not yet complete");
    }

    /* renamed from: z */
    public final void m53181z() {
        if (this.f45192c) {
            throw DuplicateTaskCompletionException.m37716of(this);
        }
    }
}
