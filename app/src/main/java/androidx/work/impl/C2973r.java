package androidx.work.impl;

import android.content.Context;
import android.os.PowerManager;
import androidx.core.content.ContextCompat;
import androidx.work.AbstractC2995m;
import androidx.work.C2922a;
import androidx.work.C2927f;
import androidx.work.WorkerParameters;
import androidx.work.impl.RunnableC2965j0;
import androidx.work.impl.foreground.C2957a;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import p636u4.InterfaceC21994a;
import p667v4.C22379m;
import p667v4.C22387u;
import p697w4.AbstractC22666t;
import p732x4.InterfaceC22905c;

/* renamed from: androidx.work.impl.r */
/* loaded from: classes.dex */
public class C2973r implements InterfaceC2948e, InterfaceC21994a {

    /* renamed from: m */
    public static final String f10800m = AbstractC2995m.m14049i("Processor");

    /* renamed from: b */
    public Context f10802b;

    /* renamed from: c */
    public C2922a f10803c;

    /* renamed from: d */
    public InterfaceC22905c f10804d;

    /* renamed from: e */
    public WorkDatabase f10805e;

    /* renamed from: i */
    public List f10809i;

    /* renamed from: g */
    public Map f10807g = new HashMap();

    /* renamed from: f */
    public Map f10806f = new HashMap();

    /* renamed from: j */
    public Set f10810j = new HashSet();

    /* renamed from: k */
    public final List f10811k = new ArrayList();

    /* renamed from: a */
    public PowerManager.WakeLock f10801a = null;

    /* renamed from: l */
    public final Object f10812l = new Object();

    /* renamed from: h */
    public Map f10808h = new HashMap();

    /* renamed from: androidx.work.impl.r$a */
    public static class a implements Runnable {

        /* renamed from: a */
        public InterfaceC2948e f10813a;

        /* renamed from: b */
        public final C22379m f10814b;

        /* renamed from: c */
        public InterfaceFutureC11769o f10815c;

        public a(InterfaceC2948e interfaceC2948e, C22379m c22379m, InterfaceFutureC11769o interfaceFutureC11769o) {
            this.f10813a = interfaceC2948e;
            this.f10814b = c22379m;
            this.f10815c = interfaceFutureC11769o;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zBooleanValue;
            try {
                zBooleanValue = ((Boolean) this.f10815c.get()).booleanValue();
            } catch (InterruptedException | ExecutionException unused) {
                zBooleanValue = true;
            }
            this.f10813a.mo13848c(this.f10814b, zBooleanValue);
        }
    }

    public C2973r(Context context, C2922a c2922a, InterfaceC22905c interfaceC22905c, WorkDatabase workDatabase, List list) {
        this.f10802b = context;
        this.f10803c = c2922a;
        this.f10804d = interfaceC22905c;
        this.f10805e = workDatabase;
        this.f10809i = list;
    }

    /* renamed from: f */
    public static /* synthetic */ C22387u m13956f(C2973r c2973r, ArrayList arrayList, String str) {
        arrayList.addAll(c2973r.f10805e.mo13804l0().mo71282a(str));
        return c2973r.f10805e.mo13803k0().mo71357h(str);
    }

    /* renamed from: i */
    public static boolean m13957i(String str, RunnableC2965j0 runnableC2965j0) {
        if (runnableC2965j0 == null) {
            AbstractC2995m.m14047e().mo14050a(f10800m, "WorkerWrapper could not be found for " + str);
            return false;
        }
        runnableC2965j0.m13938g();
        AbstractC2995m.m14047e().mo14050a(f10800m, "WorkerWrapper interrupted for " + str);
        return true;
    }

    @Override // p636u4.InterfaceC21994a
    /* renamed from: a */
    public void mo13958a(String str) {
        synchronized (this.f10812l) {
            this.f10806f.remove(str);
            m13970q();
        }
    }

    @Override // p636u4.InterfaceC21994a
    /* renamed from: b */
    public boolean mo13959b(String str) {
        boolean zContainsKey;
        synchronized (this.f10812l) {
            zContainsKey = this.f10806f.containsKey(str);
        }
        return zContainsKey;
    }

    @Override // androidx.work.impl.InterfaceC2948e
    /* renamed from: c */
    public void mo13848c(C22379m c22379m, boolean z11) {
        synchronized (this.f10812l) {
            try {
                RunnableC2965j0 runnableC2965j0 = (RunnableC2965j0) this.f10807g.get(c22379m.m71324b());
                if (runnableC2965j0 != null && c22379m.equals(runnableC2965j0.m13935d())) {
                    this.f10807g.remove(c22379m.m71324b());
                }
                AbstractC2995m.m14047e().mo14050a(f10800m, getClass().getSimpleName() + " " + c22379m.m71324b() + " executed; reschedule = " + z11);
                Iterator it = this.f10811k.iterator();
                while (it.hasNext()) {
                    ((InterfaceC2948e) it.next()).mo13848c(c22379m, z11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p636u4.InterfaceC21994a
    /* renamed from: d */
    public void mo13960d(String str, C2927f c2927f) {
        synchronized (this.f10812l) {
            try {
                AbstractC2995m.m14047e().mo14054f(f10800m, "Moving WorkSpec (" + str + ") to the foreground");
                RunnableC2965j0 runnableC2965j0 = (RunnableC2965j0) this.f10807g.remove(str);
                if (runnableC2965j0 != null) {
                    if (this.f10801a == null) {
                        PowerManager.WakeLock wakeLockM72207b = AbstractC22666t.m72207b(this.f10802b, "ProcessorForegroundLck");
                        this.f10801a = wakeLockM72207b;
                        wakeLockM72207b.acquire();
                    }
                    this.f10806f.put(str, runnableC2965j0);
                    ContextCompat.m6915s(this.f10802b, C2957a.m13923e(this.f10802b, runnableC2965j0.m13935d(), c2927f));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: g */
    public void m13961g(InterfaceC2948e interfaceC2948e) {
        synchronized (this.f10812l) {
            this.f10811k.add(interfaceC2948e);
        }
    }

    /* renamed from: h */
    public C22387u m13962h(String str) {
        synchronized (this.f10812l) {
            try {
                RunnableC2965j0 runnableC2965j0 = (RunnableC2965j0) this.f10806f.get(str);
                if (runnableC2965j0 == null) {
                    runnableC2965j0 = (RunnableC2965j0) this.f10807g.get(str);
                }
                if (runnableC2965j0 == null) {
                    return null;
                }
                return runnableC2965j0.m13936e();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: j */
    public boolean m13963j(String str) {
        boolean zContains;
        synchronized (this.f10812l) {
            zContains = this.f10810j.contains(str);
        }
        return zContains;
    }

    /* renamed from: k */
    public boolean m13964k(String str) {
        boolean z11;
        synchronized (this.f10812l) {
            try {
                z11 = this.f10807g.containsKey(str) || this.f10806f.containsKey(str);
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: l */
    public void m13965l(InterfaceC2948e interfaceC2948e) {
        synchronized (this.f10812l) {
            this.f10811k.remove(interfaceC2948e);
        }
    }

    /* renamed from: m */
    public final void m13966m(final C22379m c22379m, final boolean z11) {
        this.f10804d.mo72562a().execute(new Runnable() { // from class: androidx.work.impl.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f10797a.mo13848c(c22379m, z11);
            }
        });
    }

    /* renamed from: n */
    public boolean m13967n(C2987v c2987v) {
        return m13968o(c2987v, null);
    }

    /* renamed from: o */
    public boolean m13968o(C2987v c2987v, WorkerParameters.C2921a c2921a) throws Throwable {
        Throwable th2;
        C22379m c22379mM14014a = c2987v.m14014a();
        final String strM71324b = c22379mM14014a.m71324b();
        final ArrayList arrayList = new ArrayList();
        C22387u c22387u = (C22387u) this.f10805e.m12630W(new Callable() { // from class: androidx.work.impl.p
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C2973r.m13956f(this.f10794a, arrayList, strM71324b);
            }
        });
        if (c22387u == null) {
            AbstractC2995m.m14047e().mo14057k(f10800m, "Didn't find WorkSpec for id " + c22379mM14014a);
            m13966m(c22379mM14014a, false);
            return false;
        }
        synchronized (this.f10812l) {
            try {
                try {
                } catch (Throwable th3) {
                    th = th3;
                    th2 = th;
                    throw th2;
                }
                try {
                    if (m13964k(strM71324b)) {
                        Set set = (Set) this.f10808h.get(strM71324b);
                        if (((C2987v) set.iterator().next()).m14014a().m71323a() == c22379mM14014a.m71323a()) {
                            set.add(c2987v);
                            AbstractC2995m.m14047e().mo14050a(f10800m, "Work " + c22379mM14014a + " is already enqueued for processing");
                        } else {
                            m13966m(c22379mM14014a, false);
                        }
                        return false;
                    }
                    if (c22387u.m71343f() != c22379mM14014a.m71323a()) {
                        m13966m(c22379mM14014a, false);
                        return false;
                    }
                    RunnableC2965j0 runnableC2965j0M13951b = new RunnableC2965j0.c(this.f10802b, this.f10803c, this.f10804d, this, this.f10805e, c22387u, arrayList).m13953d(this.f10809i).m13952c(c2921a).m13951b();
                    InterfaceFutureC11769o interfaceFutureC11769oM13934c = runnableC2965j0M13951b.m13934c();
                    interfaceFutureC11769oM13934c.mo5612b(new a(this, c2987v.m14014a(), interfaceFutureC11769oM13934c), this.f10804d.mo72562a());
                    this.f10807g.put(strM71324b, runnableC2965j0M13951b);
                    HashSet hashSet = new HashSet();
                    hashSet.add(c2987v);
                    this.f10808h.put(strM71324b, hashSet);
                    this.f10804d.mo72563b().execute(runnableC2965j0M13951b);
                    AbstractC2995m.m14047e().mo14050a(f10800m, getClass().getSimpleName() + ": processing " + c22379mM14014a);
                    return true;
                } catch (Throwable th4) {
                    th2 = th4;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    /* renamed from: p */
    public boolean m13969p(String str) {
        RunnableC2965j0 runnableC2965j0;
        boolean z11;
        synchronized (this.f10812l) {
            try {
                AbstractC2995m.m14047e().mo14050a(f10800m, "Processor cancelling " + str);
                this.f10810j.add(str);
                runnableC2965j0 = (RunnableC2965j0) this.f10806f.remove(str);
                z11 = runnableC2965j0 != null;
                if (runnableC2965j0 == null) {
                    runnableC2965j0 = (RunnableC2965j0) this.f10807g.remove(str);
                }
                if (runnableC2965j0 != null) {
                    this.f10808h.remove(str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        boolean zM13957i = m13957i(str, runnableC2965j0);
        if (z11) {
            m13970q();
        }
        return zM13957i;
    }

    /* renamed from: q */
    public final void m13970q() {
        synchronized (this.f10812l) {
            try {
                if (this.f10806f.isEmpty()) {
                    try {
                        this.f10802b.startService(C2957a.m13924g(this.f10802b));
                    } catch (Throwable th2) {
                        AbstractC2995m.m14047e().mo14053d(f10800m, "Unable to stop foreground service", th2);
                    }
                    PowerManager.WakeLock wakeLock = this.f10801a;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.f10801a = null;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* renamed from: r */
    public boolean m13971r(C2987v c2987v) {
        RunnableC2965j0 runnableC2965j0;
        String strM71324b = c2987v.m14014a().m71324b();
        synchronized (this.f10812l) {
            try {
                AbstractC2995m.m14047e().mo14050a(f10800m, "Processor stopping foreground work " + strM71324b);
                runnableC2965j0 = (RunnableC2965j0) this.f10806f.remove(strM71324b);
                if (runnableC2965j0 != null) {
                    this.f10808h.remove(strM71324b);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return m13957i(strM71324b, runnableC2965j0);
    }

    /* renamed from: s */
    public boolean m13972s(C2987v c2987v) {
        String strM71324b = c2987v.m14014a().m71324b();
        synchronized (this.f10812l) {
            try {
                RunnableC2965j0 runnableC2965j0 = (RunnableC2965j0) this.f10807g.remove(strM71324b);
                if (runnableC2965j0 == null) {
                    AbstractC2995m.m14047e().mo14050a(f10800m, "WorkerWrapper could not be found for " + strM71324b);
                    return false;
                }
                Set set = (Set) this.f10808h.get(strM71324b);
                if (set != null && set.contains(c2987v)) {
                    AbstractC2995m.m14047e().mo14050a(f10800m, "Processor stopping background work " + strM71324b);
                    this.f10808h.remove(strM71324b);
                    return m13957i(strM71324b, runnableC2965j0);
                }
                return false;
            } finally {
            }
        }
    }
}
