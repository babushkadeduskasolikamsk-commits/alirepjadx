package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.AnyThread;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: io.appmetrica.analytics.impl.q */
/* loaded from: classes6.dex */
public final class C16517q extends AbstractC15492A7 {

    /* renamed from: a */
    public Application f48367a;

    /* renamed from: b */
    public volatile EnumC16492p f48368b = EnumC16492p.f48315d;

    /* renamed from: c */
    public final C16328ia f48369c = new C16328ia(true);

    @AnyThread
    /* renamed from: a */
    public final synchronized void m55243a(@NonNull Context context) {
        if (this.f48367a == null) {
            try {
                this.f48367a = (Application) context.getApplicationContext();
            } catch (Throwable unused) {
            }
        }
        m55245b();
    }

    /* renamed from: b */
    public final synchronized void m55245b() {
        EnumC16492p enumC16492p = this.f48368b;
        EnumC16492p enumC16492p2 = EnumC16492p.f48313b;
        if (enumC16492p != enumC16492p2 && !this.f48369c.f47904a.isEmpty()) {
            if (this.f48367a == null) {
                this.f48368b = EnumC16492p.f48314c;
            } else {
                this.f48368b = enumC16492p2;
                this.f48367a.registerActivityLifecycleCallbacks(this);
            }
        }
    }

    /* renamed from: c */
    public final synchronized void m55247c() {
        if (this.f48368b == EnumC16492p.f48313b && this.f48369c.f47904a.isEmpty()) {
            this.f48368b = EnumC16492p.f48315d;
            this.f48367a.unregisterActivityLifecycleCallbacks(this);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @MainThread
    public final void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
        m55241a(activity, EnumC16442n.CREATED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(@NonNull Activity activity) {
        m55241a(activity, EnumC16442n.DESTROYED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @MainThread
    public final void onActivityPaused(@NonNull Activity activity) {
        m55241a(activity, EnumC16442n.PAUSED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @MainThread
    public final void onActivityResumed(@NonNull Activity activity) {
        m55241a(activity, EnumC16442n.RESUMED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(@NonNull Activity activity) {
        m55241a(activity, EnumC16442n.STARTED);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(@NonNull Activity activity) {
        m55241a(activity, EnumC16442n.STOPPED);
    }

    @AnyThread
    /* renamed from: a */
    public final synchronized void m55242a(@NonNull Application application) {
        try {
            if (this.f48367a == null) {
                this.f48367a = application;
            }
            m55245b();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @NonNull
    @AnyThread
    /* renamed from: a */
    public final EnumC16492p m55240a() {
        return this.f48368b;
    }

    /* renamed from: a */
    public final void m55241a(Activity activity, EnumC16442n enumC16442n) {
        Collection collection;
        synchronized (this) {
            collection = (Collection) this.f48369c.f47904a.get(enumC16442n);
        }
        if (collection != null) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                ((InterfaceC16467o) it.next()).mo53879a(activity, enumC16442n);
            }
        }
    }

    @AnyThread
    /* renamed from: b */
    public final synchronized void m55246b(@NonNull InterfaceC16467o interfaceC16467o, EnumC16442n... enumC16442nArr) {
        if (enumC16442nArr != null) {
            try {
                if (enumC16442nArr.length == 0) {
                    enumC16442nArr = EnumC16442n.values();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        } else {
            enumC16442nArr = EnumC16442n.values();
        }
        for (EnumC16442n enumC16442n : enumC16442nArr) {
            C16328ia c16328ia = this.f48369c;
            Collection collection = (Collection) c16328ia.f47904a.get(enumC16442n);
            if (collection != null && collection.remove(interfaceC16467o)) {
                if (collection.isEmpty() && c16328ia.f47905b) {
                    c16328ia.f47904a.remove(enumC16442n);
                }
                new ArrayList(collection);
            }
        }
        m55247c();
    }

    @AnyThread
    /* renamed from: a */
    public final synchronized void m55244a(@NonNull InterfaceC16467o interfaceC16467o, @Nullable EnumC16442n... enumC16442nArr) {
        if (enumC16442nArr != null) {
            try {
                if (enumC16442nArr.length == 0) {
                    enumC16442nArr = EnumC16442n.values();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        } else {
            enumC16442nArr = EnumC16442n.values();
        }
        for (EnumC16442n enumC16442n : enumC16442nArr) {
            this.f48369c.m54956a(enumC16442n, interfaceC16467o);
        }
        m55245b();
    }
}
