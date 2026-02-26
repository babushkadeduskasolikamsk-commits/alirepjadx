package uc0;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import anet.channel.AbstractC3018e;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import org.android.spdy.spduLog;

/* renamed from: uc0.a */
/* loaded from: classes3.dex */
public abstract class AbstractC22202a {

    /* renamed from: a */
    public static Context f65846a = null;

    /* renamed from: b */
    public static boolean f65847b = false;

    /* renamed from: c */
    public static volatile boolean f65848c = false;

    /* renamed from: d */
    public static volatile long f65849d;

    /* renamed from: e */
    public static final CopyOnWriteArraySet f65850e = new CopyOnWriteArraySet();

    /* renamed from: f */
    public static Application.ActivityLifecycleCallbacks f65851f = new a();

    /* renamed from: uc0.a$b */
    /* loaded from: classes6.dex */
    public static class b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ boolean f65853a;

        public b(boolean z11) {
            this.f65853a = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = AbstractC22202a.f65850e.iterator();
            while (it.hasNext()) {
                c cVar = (c) it.next();
                try {
                    if (this.f65853a) {
                        cVar.mo64103b();
                    } else {
                        cVar.mo64102a();
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    /* renamed from: uc0.a$c */
    /* loaded from: classes6.dex */
    public interface c {
        /* renamed from: a */
        void mo64102a();

        /* renamed from: b */
        void mo64103b();
    }

    /* renamed from: b */
    public static void m70732b(Context context) {
        if (context == null) {
            return;
        }
        try {
            f65846a = context;
            if (!AbstractC22204c.m70805l() || f65847b) {
                return;
            }
            Context context2 = f65846a;
            Application application = context2 instanceof Application ? (Application) context2 : (Application) context2.getApplicationContext();
            if (application == null) {
                spduLog.Tloge("tnetsdk.AppLifeCycle", null, "AppLifecycle initialize fail", "context", context);
            } else {
                application.registerActivityLifecycleCallbacks(f65851f);
                f65847b = true;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: c */
    public static boolean m70733c() {
        if (f65847b) {
            return f65846a == null || f65848c;
        }
        try {
            Context context = AbstractC3018e.f10968a;
            return ((Boolean) AbstractC3018e.class.getMethod("isAppBackground", null).invoke(AbstractC3018e.class, null)).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: d */
    public static boolean m70734d() {
        return m70733c() && f65849d > 0 && System.currentTimeMillis() - f65849d > 60000;
    }

    /* renamed from: e */
    public static void m70735e(boolean z11) {
        AbstractC22205d.m70836b(new b(z11));
    }

    /* renamed from: f */
    public static void m70736f() {
        if (m70733c()) {
            return;
        }
        spduLog.Tloge("tnetsdk.AppLifeCycle", null, "[onBackground]", new Object[0]);
        f65848c = true;
        f65849d = System.currentTimeMillis();
        m70735e(false);
    }

    /* renamed from: g */
    public static void m70737g() {
        if (m70733c()) {
            spduLog.Tloge("tnetsdk.AppLifeCycle", null, "[onForeground]", new Object[0]);
            f65848c = false;
            m70735e(true);
        }
    }

    /* renamed from: h */
    public static void m70738h(c cVar) {
        if (cVar != null) {
            f65850e.add(cVar);
        }
    }

    /* renamed from: i */
    public static void m70739i(c cVar) {
        f65850e.remove(cVar);
    }

    /* renamed from: uc0.a$a */
    public static class a implements Application.ActivityLifecycleCallbacks {

        /* renamed from: a */
        public volatile int f65852a = 0;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            this.f65852a++;
            if (AbstractC22202a.m70733c()) {
                AbstractC22202a.m70737g();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            this.f65852a--;
            if (this.f65852a > 0 || AbstractC22202a.m70733c()) {
                return;
            }
            this.f65852a = 0;
            AbstractC22202a.m70736f();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }
    }
}
