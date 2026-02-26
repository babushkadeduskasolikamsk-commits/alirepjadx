package com.aliexpress.module.traffic;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.nav.Nav;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.aliexpress.module.traffic.m */
/* loaded from: classes.dex */
public class C8117m {

    /* renamed from: e */
    public static volatile C8117m f24992e;

    /* renamed from: a */
    public Context f24993a;

    /* renamed from: b */
    public final AtomicInteger f24994b = new AtomicInteger(0);

    /* renamed from: c */
    public int f24995c;

    /* renamed from: d */
    public Activity f24996d;

    /* renamed from: com.aliexpress.module.traffic.m$a */
    public class a implements Application.ActivityLifecycleCallbacks {
        public a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            C8117m.this.f24994b.incrementAndGet();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (C8117m.this.f24996d == activity) {
                C8117m.this.f24994b.decrementAndGet();
                C8117m.this.f24996d = null;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            C8117m.this.f24996d = activity;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            C8117m.this.f24995c++;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            C8117m c8117m = C8117m.this;
            c8117m.f24995c--;
        }
    }

    /* renamed from: h */
    public static C8117m m30545h() {
        if (f24992e == null) {
            synchronized (C8117m.class) {
                try {
                    if (f24992e == null) {
                        f24992e = new C8117m();
                    }
                } finally {
                }
            }
        }
        return f24992e;
    }

    /* renamed from: f */
    public int m30546f() {
        return this.f24994b.get();
    }

    /* renamed from: g */
    public Context m30547g() {
        Context context = this.f24993a;
        return context == null ? AbstractC8160a.m30717b() : context;
    }

    /* renamed from: i */
    public boolean m30548i() {
        return this.f24995c > 0;
    }

    /* renamed from: j */
    public void m30549j(String str) {
        if (this.f24996d == null || TextUtils.isEmpty(str)) {
            return;
        }
        Nav.m30740h(this.f24996d).m30750D(str);
    }

    /* renamed from: k */
    public void m30550k(Context context) {
        if (this.f24993a == null) {
            this.f24993a = context;
            if (context instanceof Application) {
                ((Application) context).registerActivityLifecycleCallbacks(new a());
            }
        }
    }
}
