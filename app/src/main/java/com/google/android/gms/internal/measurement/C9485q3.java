package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.q3 */
/* loaded from: classes5.dex */
public final class C9485q3 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    public final /* synthetic */ C9502r3 f29272a;

    public C9485q3(C9502r3 c9502r3) {
        Objects.requireNonNull(c9502r3);
        this.f29272a = c9502r3;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        this.f29272a.m35491g(new C9350i3(this, bundle, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.f29272a.m35491g(new C9451o3(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        this.f29272a.m35491g(new C9400l3(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        this.f29272a.m35491g(new C9383k3(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        BinderC9500r1 binderC9500r1 = new BinderC9500r1();
        this.f29272a.m35491g(new C9434n3(this, activity, binderC9500r1));
        Bundle bundleM35476D2 = binderC9500r1.m35476D2(50L);
        if (bundleM35476D2 != null) {
            bundle.putAll(bundleM35476D2);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        this.f29272a.m35491g(new C9366j3(this, activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        this.f29272a.m35491g(new C9417m3(this, activity));
    }
}
