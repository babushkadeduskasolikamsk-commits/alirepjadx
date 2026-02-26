package b00;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import n00.AbstractC19282p;

/* renamed from: b00.c */
/* loaded from: classes.dex */
public final class ComponentCallbacks2C3138c implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* renamed from: e */
    public static final ComponentCallbacks2C3138c f11374e = new ComponentCallbacks2C3138c();

    /* renamed from: a */
    public final AtomicBoolean f11375a = new AtomicBoolean();

    /* renamed from: b */
    public final AtomicBoolean f11376b = new AtomicBoolean();

    /* renamed from: c */
    public final ArrayList f11377c = new ArrayList();

    /* renamed from: d */
    public boolean f11378d = false;

    /* renamed from: b00.c$a */
    public interface a {
        /* renamed from: a */
        void mo14610a(boolean z11);
    }

    /* renamed from: b */
    public static ComponentCallbacks2C3138c m14604b() {
        return f11374e;
    }

    /* renamed from: c */
    public static void m14605c(Application application) {
        ComponentCallbacks2C3138c componentCallbacks2C3138c = f11374e;
        synchronized (componentCallbacks2C3138c) {
            try {
                if (!componentCallbacks2C3138c.f11378d) {
                    application.registerActivityLifecycleCallbacks(componentCallbacks2C3138c);
                    application.registerComponentCallbacks(componentCallbacks2C3138c);
                    componentCallbacks2C3138c.f11378d = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public void m14606a(a aVar) {
        synchronized (f11374e) {
            this.f11377c.add(aVar);
        }
    }

    /* renamed from: d */
    public boolean m14607d() {
        return this.f11375a.get();
    }

    /* renamed from: e */
    public boolean m14608e(boolean z11) {
        AtomicBoolean atomicBoolean = this.f11376b;
        if (!atomicBoolean.get()) {
            if (AbstractC19282p.m61943b()) {
                return z11;
            }
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (!atomicBoolean.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                this.f11375a.set(true);
            }
        }
        return m14607d();
    }

    /* renamed from: f */
    public final void m14609f(boolean z11) {
        synchronized (f11374e) {
            try {
                Iterator it = this.f11377c.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).mo14610a(z11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        AtomicBoolean atomicBoolean = this.f11376b;
        boolean zCompareAndSet = this.f11375a.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (zCompareAndSet) {
            m14609f(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        AtomicBoolean atomicBoolean = this.f11376b;
        boolean zCompareAndSet = this.f11375a.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (zCompareAndSet) {
            m14609f(false);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i11) {
        if (i11 == 20 && this.f11375a.compareAndSet(false, true)) {
            this.f11376b.set(true);
            m14609f(true);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
