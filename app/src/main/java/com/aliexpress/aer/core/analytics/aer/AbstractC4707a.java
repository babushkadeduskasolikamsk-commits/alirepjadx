package com.aliexpress.aer.core.analytics.aer;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.core.analytics.aer.a */
/* loaded from: classes.dex */
public abstract class AbstractC4707a implements Application.ActivityLifecycleCallbacks {
    /* renamed from: a */
    public void m19697a() {
    }

    /* renamed from: b */
    public void m19698b() {
    }

    /* renamed from: c */
    public void m19699c() {
    }

    /* renamed from: d */
    public abstract void mo19688d();

    /* renamed from: e */
    public void m19700e() {
    }

    /* renamed from: f */
    public void m19701f() {
    }

    /* renamed from: g */
    public abstract void mo19689g();

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity p02, Bundle bundle) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        m19697a();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        m19698b();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        m19699c();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        mo19688d();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity p02, Bundle p12) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        Intrinsics.checkNotNullParameter(p12, "p1");
        m19700e();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        m19701f();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        mo19689g();
    }
}
