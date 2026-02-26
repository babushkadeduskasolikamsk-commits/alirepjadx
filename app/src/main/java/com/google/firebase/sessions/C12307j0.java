package com.google.firebase.sessions;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.google.firebase.sessions.j0 */
/* loaded from: classes5.dex */
public final class C12307j0 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    public static final C12307j0 f37035a = new C12307j0();

    /* renamed from: b */
    public static boolean f37036b;

    /* renamed from: c */
    public static SessionLifecycleClient f37037c;

    /* renamed from: a */
    public final void m44469a(SessionLifecycleClient sessionLifecycleClient) {
        f37037c = sessionLifecycleClient;
        if (sessionLifecycleClient == null || !f37036b) {
            return;
        }
        f37036b = false;
        sessionLifecycleClient.m44382k();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        SessionLifecycleClient sessionLifecycleClient = f37037c;
        if (sessionLifecycleClient != null) {
            sessionLifecycleClient.m44379h();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Unit unit;
        Intrinsics.checkNotNullParameter(activity, "activity");
        SessionLifecycleClient sessionLifecycleClient = f37037c;
        if (sessionLifecycleClient != null) {
            sessionLifecycleClient.m44382k();
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            f37036b = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }
}
