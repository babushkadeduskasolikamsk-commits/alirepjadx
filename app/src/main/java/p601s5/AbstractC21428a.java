package p601s5;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import anet.channel.AbstractC3009b;
import anet.channel.AbstractC3018e;
import anet.channel.util.ALog;
import io.appmetrica.analytics.impl.C16127aa;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import p544r5.AbstractC20664b;

/* renamed from: s5.a */
/* loaded from: classes.dex */
public abstract class AbstractC21428a {

    /* renamed from: a */
    public static CopyOnWriteArraySet f63444a = new CopyOnWriteArraySet();

    /* renamed from: b */
    public static volatile long f63445b = 0;

    /* renamed from: c */
    public static volatile boolean f63446c = false;

    /* renamed from: d */
    public static Application.ActivityLifecycleCallbacks f63447d = new b();

    /* renamed from: e */
    public static ComponentCallbacks2 f63448e = new c();

    /* renamed from: s5.a$a */
    public static class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ boolean f63449a;

        public a(boolean z11) {
            this.f63449a = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = AbstractC21428a.f63444a.iterator();
            while (it.hasNext()) {
                d dVar = (d) it.next();
                try {
                    if (this.f63449a) {
                        dVar.mo14088b();
                    } else {
                        dVar.mo14087a();
                    }
                } catch (Exception e11) {
                    ALog.m14358d("awcn.AppLifeCycle", "notifyListener exception.", null, e11, new Object[0]);
                }
            }
        }
    }

    /* renamed from: s5.a$d */
    public interface d {
        /* renamed from: a */
        void mo14087a();

        /* renamed from: b */
        void mo14088b();
    }

    /* renamed from: b */
    public static void m68792b() {
        if (AbstractC3009b.m14103d()) {
            ((Application) AbstractC3018e.m14179c().getApplicationContext()).registerActivityLifecycleCallbacks(f63447d);
            AbstractC3018e.m14179c().registerComponentCallbacks(f63448e);
        }
    }

    /* renamed from: c */
    public static void m68793c(boolean z11) {
        ALog.m14360f("awcn.AppLifeCycle", "notifyListener", null, C16127aa.f47294g, Boolean.valueOf(z11));
        AbstractC20664b.m66111g(new a(z11));
    }

    /* renamed from: d */
    public static void m68794d() {
        if (AbstractC3018e.m14185i()) {
            return;
        }
        AbstractC3018e.m14187k(true);
        f63445b = System.currentTimeMillis();
        m68793c(false);
    }

    /* renamed from: e */
    public static void m68795e() {
        if (AbstractC3018e.m14185i()) {
            AbstractC3018e.m14187k(false);
            f63446c = false;
            m68793c(true);
        }
    }

    /* renamed from: f */
    public static void m68796f(d dVar) {
        if (dVar != null) {
            f63444a.add(dVar);
        }
    }

    /* renamed from: g */
    public static void m68797g(d dVar) {
        f63444a.remove(dVar);
    }

    /* renamed from: s5.a$c */
    public static class c implements ComponentCallbacks2 {
        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i11) {
            ALog.m14360f("awcn.AppLifeCycle", "onTrimMemory", null, "level", Integer.valueOf(i11));
            if (i11 == 20) {
                AbstractC21428a.m68794d();
            }
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
        }
    }

    /* renamed from: s5.a$b */
    public static class b implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (AbstractC3018e.m14185i()) {
                AbstractC21428a.f63446c = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            AbstractC21428a.m68795e();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (AbstractC3018e.m14185i()) {
                AbstractC21428a.f63446c = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }
    }
}
