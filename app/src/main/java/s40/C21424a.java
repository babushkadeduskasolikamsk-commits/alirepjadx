package s40;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import c50.C3613k;
import com.google.firebase.perf.config.C12159a;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.p116v1.ApplicationProcessState;
import com.google.firebase.perf.p116v1.C12236i;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.util.AbstractC12205h;
import com.google.firebase.perf.util.C12198a;
import com.google.firebase.perf.util.C12202e;
import com.google.firebase.perf.util.Constants$CounterNames;
import com.google.firebase.perf.util.Constants$TraceNames;
import com.google.firebase.perf.util.Timer;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import w40.C22673a;
import x40.AbstractC22912f;

/* renamed from: s40.a */
/* loaded from: classes.dex */
public class C21424a implements Application.ActivityLifecycleCallbacks {

    /* renamed from: r */
    public static final C22673a f63414r = C22673a.m72213e();

    /* renamed from: s */
    public static volatile C21424a f63415s;

    /* renamed from: a */
    public final WeakHashMap f63416a;

    /* renamed from: b */
    public final WeakHashMap f63417b;

    /* renamed from: c */
    public final WeakHashMap f63418c;

    /* renamed from: d */
    public final WeakHashMap f63419d;

    /* renamed from: e */
    public final Map f63420e;

    /* renamed from: f */
    public final Set f63421f;

    /* renamed from: g */
    public Set f63422g;

    /* renamed from: h */
    public final AtomicInteger f63423h;

    /* renamed from: i */
    public final C3613k f63424i;

    /* renamed from: j */
    public final C12159a f63425j;

    /* renamed from: k */
    public final C12198a f63426k;

    /* renamed from: l */
    public final boolean f63427l;

    /* renamed from: m */
    public Timer f63428m;

    /* renamed from: n */
    public Timer f63429n;

    /* renamed from: o */
    public ApplicationProcessState f63430o;

    /* renamed from: p */
    public boolean f63431p;

    /* renamed from: q */
    public boolean f63432q;

    /* renamed from: s40.a$a */
    public interface a {
        /* renamed from: a */
        void mo66100a();
    }

    /* renamed from: s40.a$b */
    public interface b {
        void onUpdateAppState(ApplicationProcessState applicationProcessState);
    }

    public C21424a(C3613k c3613k, C12198a c12198a) {
        this(c3613k, c12198a, C12159a.m43689g(), m68769g());
    }

    /* renamed from: b */
    public static C21424a m68767b() {
        if (f63415s == null) {
            synchronized (C21424a.class) {
                try {
                    if (f63415s == null) {
                        f63415s = new C21424a(C3613k.m15724k(), new C12198a());
                    }
                } finally {
                }
            }
        }
        return f63415s;
    }

    /* renamed from: c */
    public static String m68768c(Activity activity) {
        return "_st_" + activity.getClass().getSimpleName();
    }

    /* renamed from: g */
    public static boolean m68769g() {
        return C21427d.m68785a();
    }

    /* renamed from: a */
    public ApplicationProcessState m68770a() {
        return this.f63430o;
    }

    /* renamed from: d */
    public void m68771d(String str, long j11) {
        synchronized (this.f63420e) {
            try {
                Long l11 = (Long) this.f63420e.get(str);
                if (l11 == null) {
                    this.f63420e.put(str, Long.valueOf(j11));
                } else {
                    this.f63420e.put(str, Long.valueOf(l11.longValue() + j11));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: e */
    public void m68772e(int i11) {
        this.f63423h.addAndGet(i11);
    }

    /* renamed from: f */
    public boolean m68773f() {
        return this.f63432q;
    }

    /* renamed from: h */
    public boolean m68774h() {
        return this.f63427l;
    }

    /* renamed from: i */
    public synchronized void m68775i(Context context) {
        if (this.f63431p) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(this);
            this.f63431p = true;
        }
    }

    /* renamed from: j */
    public void m68776j(a aVar) {
        synchronized (this.f63422g) {
            this.f63422g.add(aVar);
        }
    }

    /* renamed from: k */
    public void m68777k(WeakReference weakReference) {
        synchronized (this.f63421f) {
            this.f63421f.add(weakReference);
        }
    }

    /* renamed from: l */
    public final void m68778l() {
        synchronized (this.f63422g) {
            try {
                for (a aVar : this.f63422g) {
                    if (aVar != null) {
                        aVar.mo66100a();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: m */
    public final void m68779m(Activity activity) {
        Trace trace = (Trace) this.f63419d.get(activity);
        if (trace == null) {
            return;
        }
        this.f63419d.remove(activity);
        C12202e c12202eM68789e = ((C21427d) this.f63417b.get(activity)).m68789e();
        if (!c12202eM68789e.m43881d()) {
            f63414r.m72223k("Failed to record frame data for %s.", activity.getClass().getSimpleName());
        } else {
            AbstractC12205h.m43884a(trace, (AbstractC22912f.a) c12202eM68789e.m43880c());
            trace.stop();
        }
    }

    /* renamed from: n */
    public final void m68780n(String str, Timer timer, Timer timer2) {
        if (this.f63425j.m43700K()) {
            C12236i.b bVarM44124E = C12236i.m44101x0().m44132M(str).m44130K(timer.m43863e()).m44131L(timer.m43862d(timer2)).m44124E(SessionManager.getInstance().perfSession().m43843a());
            int andSet = this.f63423h.getAndSet(0);
            synchronized (this.f63420e) {
                try {
                    bVarM44124E.m44126G(this.f63420e);
                    if (andSet != 0) {
                        bVarM44124E.m44128I(Constants$CounterNames.TRACE_STARTED_NOT_STOPPED.toString(), andSet);
                    }
                    this.f63420e.clear();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.f63424i.m15744x((C12236i) bVarM44124E.m45068r(), ApplicationProcessState.FOREGROUND_BACKGROUND);
        }
    }

    /* renamed from: o */
    public final void m68781o(Activity activity) {
        if (m68774h() && this.f63425j.m43700K()) {
            C21427d c21427d = new C21427d(activity);
            this.f63417b.put(activity, c21427d);
            if (activity instanceof FragmentActivity) {
                C21426c c21426c = new C21426c(this.f63426k, this.f63424i, this, c21427d);
                this.f63418c.put(activity, c21426c);
                ((FragmentActivity) activity).m9661l1().m9798s1(c21426c, true);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        m68781o(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        this.f63417b.remove(activity);
        if (this.f63418c.containsKey(activity)) {
            ((FragmentActivity) activity).m9661l1().m9735P1((FragmentManager.AbstractC2028l) this.f63418c.remove(activity));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityResumed(Activity activity) {
        try {
            if (this.f63416a.isEmpty()) {
                this.f63428m = this.f63426k.m43867a();
                this.f63416a.put(activity, Boolean.TRUE);
                if (this.f63432q) {
                    m68783q(ApplicationProcessState.FOREGROUND);
                    m68778l();
                    this.f63432q = false;
                } else {
                    m68780n(Constants$TraceNames.BACKGROUND_TRACE_NAME.toString(), this.f63429n, this.f63428m);
                    m68783q(ApplicationProcessState.FOREGROUND);
                }
            } else {
                this.f63416a.put(activity, Boolean.TRUE);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStarted(Activity activity) {
        try {
            if (m68774h() && this.f63425j.m43700K()) {
                if (!this.f63417b.containsKey(activity)) {
                    m68781o(activity);
                }
                ((C21427d) this.f63417b.get(activity)).m68787c();
                Trace trace = new Trace(m68768c(activity), this.f63424i, this.f63426k, this);
                trace.start();
                this.f63419d.put(activity, trace);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStopped(Activity activity) {
        try {
            if (m68774h()) {
                m68779m(activity);
            }
            if (this.f63416a.containsKey(activity)) {
                this.f63416a.remove(activity);
                if (this.f63416a.isEmpty()) {
                    this.f63429n = this.f63426k.m43867a();
                    m68780n(Constants$TraceNames.FOREGROUND_TRACE_NAME.toString(), this.f63428m, this.f63429n);
                    m68783q(ApplicationProcessState.BACKGROUND);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: p */
    public void m68782p(WeakReference weakReference) {
        synchronized (this.f63421f) {
            this.f63421f.remove(weakReference);
        }
    }

    /* renamed from: q */
    public final void m68783q(ApplicationProcessState applicationProcessState) {
        this.f63430o = applicationProcessState;
        synchronized (this.f63421f) {
            try {
                Iterator it = this.f63421f.iterator();
                while (it.hasNext()) {
                    b bVar = (b) ((WeakReference) it.next()).get();
                    if (bVar != null) {
                        bVar.onUpdateAppState(this.f63430o);
                    } else {
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C21424a(C3613k c3613k, C12198a c12198a, C12159a c12159a, boolean z11) {
        this.f63416a = new WeakHashMap();
        this.f63417b = new WeakHashMap();
        this.f63418c = new WeakHashMap();
        this.f63419d = new WeakHashMap();
        this.f63420e = new HashMap();
        this.f63421f = new HashSet();
        this.f63422g = new HashSet();
        this.f63423h = new AtomicInteger(0);
        this.f63430o = ApplicationProcessState.BACKGROUND;
        this.f63431p = false;
        this.f63432q = true;
        this.f63424i = c3613k;
        this.f63426k = c12198a;
        this.f63425j = c12159a;
        this.f63427l = z11;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
