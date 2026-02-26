package com.google.firebase.perf.metrics;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.os.Process;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.Keep;
import androidx.view.C2149g0;
import androidx.view.InterfaceC2176u;
import androidx.view.Lifecycle;
import androidx.view.OnLifecycleEvent;
import c50.C3613k;
import com.google.firebase.AbstractC12157n;
import com.google.firebase.C12096f;
import com.google.firebase.perf.config.C12159a;
import com.google.firebase.perf.p116v1.ApplicationProcessState;
import com.google.firebase.perf.p116v1.C12236i;
import com.google.firebase.perf.session.PerfSession;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.util.C12198a;
import com.google.firebase.perf.util.Constants$TraceNames;
import com.google.firebase.perf.util.Timer;
import com.google.firebase.perf.util.ViewTreeObserverOnDrawListenerC12200c;
import com.google.firebase.perf.util.ViewTreeObserverOnPreDrawListenerC12203f;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import w40.C22673a;

/* loaded from: classes5.dex */
public class AppStartTrace implements Application.ActivityLifecycleCallbacks, InterfaceC2176u {

    /* renamed from: A */
    public static volatile AppStartTrace f36643A;

    /* renamed from: B */
    public static ExecutorService f36644B;

    /* renamed from: y */
    public static final Timer f36645y = new C12198a().m43867a();

    /* renamed from: z */
    public static final long f36646z = TimeUnit.MINUTES.toMicros(1);

    /* renamed from: b */
    public final C3613k f36648b;

    /* renamed from: c */
    public final C12198a f36649c;

    /* renamed from: d */
    public final C12159a f36650d;

    /* renamed from: e */
    public final C12236i.b f36651e;

    /* renamed from: f */
    public Context f36652f;

    /* renamed from: g */
    public WeakReference f36653g;

    /* renamed from: h */
    public WeakReference f36654h;

    /* renamed from: j */
    public final Timer f36656j;

    /* renamed from: k */
    public final Timer f36657k;

    /* renamed from: t */
    public PerfSession f36666t;

    /* renamed from: a */
    public boolean f36647a = false;

    /* renamed from: i */
    public boolean f36655i = false;

    /* renamed from: l */
    public Timer f36658l = null;

    /* renamed from: m */
    public Timer f36659m = null;

    /* renamed from: n */
    public Timer f36660n = null;

    /* renamed from: o */
    public Timer f36661o = null;

    /* renamed from: p */
    public Timer f36662p = null;

    /* renamed from: q */
    public Timer f36663q = null;

    /* renamed from: r */
    public Timer f36664r = null;

    /* renamed from: s */
    public Timer f36665s = null;

    /* renamed from: u */
    public boolean f36667u = false;

    /* renamed from: v */
    public int f36668v = 0;

    /* renamed from: w */
    public final ViewTreeObserverOnDrawListenerC12185b f36669w = new ViewTreeObserverOnDrawListenerC12185b();

    /* renamed from: x */
    public boolean f36670x = false;

    /* renamed from: com.google.firebase.perf.metrics.AppStartTrace$b */
    public final class ViewTreeObserverOnDrawListenerC12185b implements ViewTreeObserver.OnDrawListener {
        public ViewTreeObserverOnDrawListenerC12185b() {
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            AppStartTrace.m43793j(AppStartTrace.this);
        }
    }

    /* renamed from: com.google.firebase.perf.metrics.AppStartTrace$c */
    public static class RunnableC12186c implements Runnable {

        /* renamed from: a */
        public final AppStartTrace f36672a;

        public RunnableC12186c(AppStartTrace appStartTrace) {
            this.f36672a = appStartTrace;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f36672a.f36658l == null) {
                this.f36672a.f36667u = true;
            }
        }
    }

    public AppStartTrace(C3613k c3613k, C12198a c12198a, C12159a c12159a, ExecutorService executorService) {
        this.f36648b = c3613k;
        this.f36649c = c12198a;
        this.f36650d = c12159a;
        f36644B = executorService;
        this.f36651e = C12236i.m44101x0().m44132M("_experiment_app_start_ttid");
        this.f36656j = Build.VERSION.SDK_INT >= 24 ? Timer.m43858f(Process.getStartElapsedRealtime()) : null;
        AbstractC12157n abstractC12157n = (AbstractC12157n) C12096f.m43488m().m43497j(AbstractC12157n.class);
        this.f36657k = abstractC12157n != null ? Timer.m43858f(abstractC12157n.mo42930b()) : null;
    }

    /* renamed from: j */
    public static /* synthetic */ int m43793j(AppStartTrace appStartTrace) {
        int i11 = appStartTrace.f36668v;
        appStartTrace.f36668v = i11 + 1;
        return i11;
    }

    /* renamed from: l */
    public static AppStartTrace m43794l() {
        return f36643A != null ? f36643A : m43795m(C3613k.m15724k(), new C12198a());
    }

    /* renamed from: m */
    public static AppStartTrace m43795m(C3613k c3613k, C12198a c12198a) {
        if (f36643A == null) {
            synchronized (AppStartTrace.class) {
                try {
                    if (f36643A == null) {
                        f36643A = new AppStartTrace(c3613k, c12198a, C12159a.m43689g(), new ThreadPoolExecutor(0, 1, 10 + f36646z, TimeUnit.SECONDS, new LinkedBlockingQueue()));
                    }
                } finally {
                }
            }
        }
        return f36643A;
    }

    /* renamed from: o */
    public static boolean m43796o(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return true;
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        String packageName = context.getPackageName();
        String str = packageName + StringUtils.PROCESS_POSTFIX_DELIMITER;
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.importance == 100 && (runningAppProcessInfo.processName.equals(packageName) || runningAppProcessInfo.processName.startsWith(str))) {
                if (Build.VERSION.SDK_INT < 23 ? m43797p(context) : true) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: p */
    public static boolean m43797p(Context context) {
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            return true;
        }
        return powerManager.isInteractive();
    }

    @Keep
    public static void setLauncherActivityOnCreateTime(String str) {
    }

    @Keep
    public static void setLauncherActivityOnResumeTime(String str) {
    }

    @Keep
    public static void setLauncherActivityOnStartTime(String str) {
    }

    /* renamed from: k */
    public final Timer m43798k() {
        Timer timer = this.f36657k;
        return timer != null ? timer : f36645y;
    }

    /* renamed from: n */
    public final Timer m43799n() {
        Timer timer = this.f36656j;
        return timer != null ? timer : m43798k();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityCreated(Activity activity, Bundle bundle) {
        try {
            if (!this.f36667u && this.f36658l == null) {
                this.f36670x = this.f36670x || m43796o(this.f36652f);
                this.f36653g = new WeakReference(activity);
                this.f36658l = this.f36649c.m43867a();
                if (m43799n().m43862d(this.f36658l) > f36646z) {
                    this.f36655i = true;
                }
            }
        } finally {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        View viewFindViewById;
        if (this.f36667u || this.f36655i || !this.f36650d.m43712h() || (viewFindViewById = activity.findViewById(R.id.content)) == null) {
            return;
        }
        viewFindViewById.getViewTreeObserver().removeOnDrawListener(this.f36669w);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityResumed(Activity activity) {
        View viewFindViewById;
        try {
            if (!this.f36667u && !this.f36655i) {
                boolean zM43712h = this.f36650d.m43712h();
                if (zM43712h && (viewFindViewById = activity.findViewById(R.id.content)) != null) {
                    viewFindViewById.getViewTreeObserver().addOnDrawListener(this.f36669w);
                    ViewTreeObserverOnDrawListenerC12200c.m43871d(viewFindViewById, new Runnable() { // from class: x40.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f67817a.m43802s();
                        }
                    });
                    ViewTreeObserverOnPreDrawListenerC12203f.m43882a(viewFindViewById, new Runnable() { // from class: x40.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f67818a.m43803t();
                        }
                    }, new Runnable() { // from class: x40.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f67819a.m43804u();
                        }
                    });
                }
                if (this.f36660n != null) {
                    return;
                }
                this.f36654h = new WeakReference(activity);
                this.f36660n = this.f36649c.m43867a();
                this.f36666t = SessionManager.getInstance().perfSession();
                C22673a.m72213e().m72214a("onResume(): " + activity.getClass().getName() + ": " + m43798k().m43862d(this.f36660n) + " microseconds");
                f36644B.execute(new Runnable() { // from class: x40.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f67820a.m43800q();
                    }
                });
                if (!zM43712h) {
                    m43806w();
                }
            }
        } finally {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStarted(Activity activity) {
        if (!this.f36667u && this.f36659m == null && !this.f36655i) {
            this.f36659m = this.f36649c.m43867a();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Keep
    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onAppEnteredBackground() {
        if (this.f36667u || this.f36655i || this.f36662p != null) {
            return;
        }
        this.f36662p = this.f36649c.m43867a();
        this.f36651e.m44125F((C12236i) C12236i.m44101x0().m44132M("_experiment_firstBackgrounding").m44130K(m43799n().m43863e()).m44131L(m43799n().m43862d(this.f36662p)).m45068r());
    }

    @Keep
    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onAppEnteredForeground() {
        if (this.f36667u || this.f36655i || this.f36661o != null) {
            return;
        }
        this.f36661o = this.f36649c.m43867a();
        this.f36651e.m44125F((C12236i) C12236i.m44101x0().m44132M("_experiment_firstForegrounding").m44130K(m43799n().m43863e()).m44131L(m43799n().m43862d(this.f36661o)).m45068r());
    }

    /* renamed from: q */
    public final void m43800q() {
        C12236i.b bVarM44131L = C12236i.m44101x0().m44132M(Constants$TraceNames.APP_START_TRACE_NAME.toString()).m44130K(m43798k().m43863e()).m44131L(m43798k().m43862d(this.f36660n));
        ArrayList arrayList = new ArrayList(3);
        arrayList.add((C12236i) C12236i.m44101x0().m44132M(Constants$TraceNames.ON_CREATE_TRACE_NAME.toString()).m44130K(m43798k().m43863e()).m44131L(m43798k().m43862d(this.f36658l)).m45068r());
        if (this.f36659m != null) {
            C12236i.b bVarM44101x0 = C12236i.m44101x0();
            bVarM44101x0.m44132M(Constants$TraceNames.ON_START_TRACE_NAME.toString()).m44130K(this.f36658l.m43863e()).m44131L(this.f36658l.m43862d(this.f36659m));
            arrayList.add((C12236i) bVarM44101x0.m45068r());
            C12236i.b bVarM44101x02 = C12236i.m44101x0();
            bVarM44101x02.m44132M(Constants$TraceNames.ON_RESUME_TRACE_NAME.toString()).m44130K(this.f36659m.m43863e()).m44131L(this.f36659m.m43862d(this.f36660n));
            arrayList.add((C12236i) bVarM44101x02.m45068r());
        }
        bVarM44131L.m44123D(arrayList).m44124E(this.f36666t.m43843a());
        this.f36648b.m15744x((C12236i) bVarM44131L.m45068r(), ApplicationProcessState.FOREGROUND_BACKGROUND);
    }

    /* renamed from: r */
    public final void m43801r(final C12236i.b bVar) {
        if (this.f36663q == null || this.f36664r == null || this.f36665s == null) {
            return;
        }
        f36644B.execute(new Runnable() { // from class: x40.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f67821a.f36648b.m15744x((C12236i) bVar.m45068r(), ApplicationProcessState.FOREGROUND_BACKGROUND);
            }
        });
        m43806w();
    }

    /* renamed from: s */
    public final void m43802s() {
        if (this.f36665s != null) {
            return;
        }
        this.f36665s = this.f36649c.m43867a();
        this.f36651e.m44125F((C12236i) C12236i.m44101x0().m44132M("_experiment_onDrawFoQ").m44130K(m43799n().m43863e()).m44131L(m43799n().m43862d(this.f36665s)).m45068r());
        if (this.f36656j != null) {
            this.f36651e.m44125F((C12236i) C12236i.m44101x0().m44132M("_experiment_procStart_to_classLoad").m44130K(m43799n().m43863e()).m44131L(m43799n().m43862d(m43798k())).m45068r());
        }
        this.f36651e.m44129J("systemDeterminedForeground", this.f36670x ? MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES : "false");
        this.f36651e.m44128I("onDrawCount", this.f36668v);
        this.f36651e.m44124E(this.f36666t.m43843a());
        m43801r(this.f36651e);
    }

    /* renamed from: t */
    public final void m43803t() {
        if (this.f36663q != null) {
            return;
        }
        this.f36663q = this.f36649c.m43867a();
        this.f36651e.m44130K(m43799n().m43863e()).m44131L(m43799n().m43862d(this.f36663q));
        m43801r(this.f36651e);
    }

    /* renamed from: u */
    public final void m43804u() {
        if (this.f36664r != null) {
            return;
        }
        this.f36664r = this.f36649c.m43867a();
        this.f36651e.m44125F((C12236i) C12236i.m44101x0().m44132M("_experiment_preDrawFoQ").m44130K(m43799n().m43863e()).m44131L(m43799n().m43862d(this.f36664r)).m45068r());
        m43801r(this.f36651e);
    }

    /* renamed from: v */
    public synchronized void m43805v(Context context) {
        try {
            if (this.f36647a) {
                return;
            }
            C2149g0.m10339l().mo1133U1().mo10257a(this);
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof Application) {
                ((Application) applicationContext).registerActivityLifecycleCallbacks(this);
                this.f36670x = this.f36670x || m43796o(applicationContext);
                this.f36647a = true;
                this.f36652f = applicationContext;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: w */
    public synchronized void m43806w() {
        if (this.f36647a) {
            C2149g0.m10339l().mo1133U1().mo10260d(this);
            ((Application) this.f36652f).unregisterActivityLifecycleCallbacks(this);
            this.f36647a = false;
        }
    }
}
