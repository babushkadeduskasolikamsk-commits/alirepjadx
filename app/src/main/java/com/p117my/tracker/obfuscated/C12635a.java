package com.p117my.tracker.obfuscated;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.my.tracker.obfuscated.a */
/* loaded from: classes.dex */
public final class C12635a {

    /* renamed from: d */
    final C12691m f37866d;

    /* renamed from: e */
    final C12732w0 f37867e;

    /* renamed from: f */
    final C12716s0 f37868f;

    /* renamed from: g */
    final Application f37869g;

    /* renamed from: a */
    final Map<Activity, Boolean> f37863a = new WeakHashMap();

    /* renamed from: b */
    final Handler f37864b = C12650d.f37947a;

    /* renamed from: c */
    final AtomicBoolean f37865c = new AtomicBoolean();

    /* renamed from: k */
    long f37873k = 0;

    /* renamed from: l */
    long f37874l = 0;

    /* renamed from: h */
    final Runnable f37870h = new Runnable() { // from class: com.my.tracker.obfuscated.z0
        @Override // java.lang.Runnable
        public final void run() {
            this.f38430a.m45897b();
        }
    };

    /* renamed from: i */
    final Runnable f37871i = new Runnable() { // from class: com.my.tracker.obfuscated.a1
        @Override // java.lang.Runnable
        public final void run() {
            this.f37878a.m45899c();
        }
    };

    /* renamed from: j */
    final Runnable f37872j = new Runnable() { // from class: com.my.tracker.obfuscated.b1
        @Override // java.lang.Runnable
        public final void run() {
            this.f37900a.m45901d();
        }
    };

    /* renamed from: com.my.tracker.obfuscated.a$b */
    public final class b implements Application.ActivityLifecycleCallbacks {
        private b() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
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
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            C12635a.this.m45895a(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            C12635a.this.m45906c(activity);
        }
    }

    private C12635a(C12691m c12691m, C12732w0 c12732w0, C12716s0 c12716s0, Application application) {
        this.f37866d = c12691m;
        this.f37867e = c12732w0;
        this.f37868f = c12716s0;
        this.f37869g = application;
    }

    /* renamed from: e */
    public void m45908e() {
        if (this.f37865c.get()) {
            C12650d.m45996c(this.f37871i);
        }
    }

    /* renamed from: f */
    public void m45909f() {
        C12728v0.m46439a("ActivityHandler: timer tick for buffering period");
        this.f37866d.m46200a();
        m45908e();
    }

    /* renamed from: a */
    public static C12635a m45894a(C12691m c12691m, C12732w0 c12732w0, C12716s0 c12716s0, Application application) {
        return new C12635a(c12691m, c12732w0, c12716s0, application);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m45897b() {
        if (this.f37865c.get()) {
            m45909f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m45899c() {
        m45904a(C12724u0.m46432a(this.f37867e.m46472e()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m45901d() {
        C12688l0.m46097a(this.f37869g).m46110c(C12724u0.m46433b(this.f37873k));
    }

    /* renamed from: a */
    public void m45903a() {
        this.f37869g.registerActivityLifecycleCallbacks(new b());
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void m45895a(Activity activity) {
        if (this.f37863a.put(activity, Boolean.TRUE) != null || this.f37863a.size() > 1) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f37873k >= C12724u0.m46432a(this.f37867e.m46478i())) {
            this.f37868f.m46415c();
            if (this.f37867e.m46485p()) {
                this.f37866d.m46229g();
                m45904a(C12724u0.m46432a(this.f37867e.m46472e()));
                return;
            }
        }
        long j11 = this.f37874l - jCurrentTimeMillis;
        if (j11 > 0) {
            m45904a(j11);
        } else {
            m45909f();
        }
    }

    /* renamed from: c */
    public void m45906c(Activity activity) {
        if (this.f37863a.remove(activity) == null || !this.f37863a.isEmpty()) {
            return;
        }
        this.f37865c.set(false);
        this.f37864b.removeCallbacks(this.f37870h);
        this.f37873k = System.currentTimeMillis();
        C12650d.m45994a(this.f37872j);
    }

    /* renamed from: d */
    public void m45907d(final Activity activity) {
        C12650d.m45996c(new Runnable() { // from class: com.my.tracker.obfuscated.y0
            @Override // java.lang.Runnable
            public final void run() {
                this.f38419a.m45895a(activity);
            }
        });
    }

    /* renamed from: a */
    public void m45904a(long j11) {
        this.f37864b.removeCallbacks(this.f37870h);
        this.f37865c.set(true);
        this.f37864b.postDelayed(this.f37870h, j11);
        this.f37874l = System.currentTimeMillis() + j11;
    }
}
