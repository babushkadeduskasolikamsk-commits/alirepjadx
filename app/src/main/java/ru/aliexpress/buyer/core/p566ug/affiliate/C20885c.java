package ru.aliexpress.buyer.core.p566ug.affiliate;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.InterfaceC1545s;
import androidx.core.util.InterfaceC1607b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p461oh.C19668d;
import ru.aliexpress.buyer.core.p566ug.affiliate.repo.AffiliateTrackerRepositoryImpl;
import td0.C21845a;
import td0.C21847c;
import td0.C21848d;

/* renamed from: ru.aliexpress.buyer.core.ug.affiliate.c */
/* loaded from: classes3.dex */
public final class C20885c implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a */
    public final Lazy f61946a = LazyKt.lazy(new Function0() { // from class: ru.aliexpress.buyer.core.ug.affiliate.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C20885c.m66858c();
        }
    });

    /* renamed from: c */
    public static final AffiliateTrafficReporter m66858c() {
        return new AffiliateTrafficReporter(new AffiliateTrackerRepositoryImpl(C19668d.f57656a.m62792c()), new C21845a(new C21847c(), new C21848d()), null, 4, null);
    }

    /* renamed from: e */
    public static final void m66859e(C20885c c20885c, Activity activity, Intent intent) {
        c20885c.m66860d().m66839e(activity, intent);
    }

    /* renamed from: d */
    public final AffiliateTrafficReporter m66860d() {
        return (AffiliateTrafficReporter) this.f61946a.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(final Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (bundle == null) {
            m66860d().m66839e(activity, activity.getIntent());
        }
        InterfaceC1545s interfaceC1545s = activity instanceof InterfaceC1545s ? (InterfaceC1545s) activity : null;
        if (interfaceC1545s != null) {
            interfaceC1545s.mo1130M(new InterfaceC1607b() { // from class: ru.aliexpress.buyer.core.ug.affiliate.b
                @Override // androidx.core.util.InterfaceC1607b
                public final void accept(Object obj) {
                    C20885c.m66859e(this.f61944a, activity, (Intent) obj);
                }
            });
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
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
