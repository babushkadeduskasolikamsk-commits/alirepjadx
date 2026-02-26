package com.aliexpress.aer.core.navigation.presenter.impl;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.core.app.InterfaceC1545s;
import androidx.core.util.InterfaceC1607b;
import androidx.fragment.app.Fragment;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5175j;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5177l;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5178m;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p364kf.C17759a;
import pd0.AbstractC20154c;

/* renamed from: com.aliexpress.aer.core.navigation.presenter.impl.c */
/* loaded from: classes.dex */
public final class C5158c extends AbstractC20154c {

    /* renamed from: d */
    public static final a f17956d = new a(null);

    /* renamed from: a */
    public final Activity f17957a;

    /* renamed from: b */
    public final Map f17958b;

    /* renamed from: c */
    public final Map f17959c;

    /* renamed from: com.aliexpress.aer.core.navigation.presenter.impl.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C5158c(Activity presenterActivity, Map fullscreenFlowRootFragments, Map callbacks) {
        Intrinsics.checkNotNullParameter(presenterActivity, "presenterActivity");
        Intrinsics.checkNotNullParameter(fullscreenFlowRootFragments, "fullscreenFlowRootFragments");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        this.f17957a = presenterActivity;
        this.f17958b = fullscreenFlowRootFragments;
        this.f17959c = callbacks;
    }

    /* renamed from: e */
    public static final void m21073e(Intent intent, Intent intent2) {
        if (intent2.hasExtra("aer:navigation:callbackId")) {
            return;
        }
        intent2.putExtra("aer:navigation:callbackId", intent.getIntExtra("aer:navigation:callbackId", -1));
    }

    /* renamed from: h */
    public static final Unit m21074h(Fragment fragment, String str, InterfaceC5178m interfaceC5178m, InterfaceC5177l pushRootScreen) {
        Intrinsics.checkNotNullParameter(pushRootScreen, "pushRootScreen");
        pushRootScreen.mo21067a(fragment, str, interfaceC5178m);
        return Unit.INSTANCE;
    }

    /* renamed from: c */
    public final int m21075c(Intent intent, String str, int i11) {
        int intExtra = intent.getIntExtra(str, i11);
        intent.removeExtra(str);
        return intExtra;
    }

    /* renamed from: d */
    public final void m21076d(final Intent intent, InterfaceC1545s interfaceC1545s) {
        interfaceC1545s.mo1130M(new InterfaceC1607b() { // from class: com.aliexpress.aer.core.navigation.presenter.impl.a
            @Override // androidx.core.util.InterfaceC1607b
            public final void accept(Object obj) {
                C5158c.m21073e(intent, (Intent) obj);
            }
        });
    }

    /* renamed from: f */
    public final void m21077f(Activity activity) {
        InterfaceC5178m interfaceC5178m;
        Intent intent = activity.getIntent();
        if (intent != null) {
            int intExtra = intent.getIntExtra("aer:navigation:callbackId", -1);
            interfaceC5178m = (InterfaceC5178m) this.f17959c.remove(Integer.valueOf(intExtra));
            if (interfaceC5178m == null && intExtra != -1) {
                Log.e("AERNavigation", "Missing activity callback " + intExtra);
            }
        } else {
            interfaceC5178m = null;
        }
        if (interfaceC5178m != null) {
            Intent intent2 = activity.getIntent();
            interfaceC5178m.mo21105a(intent2 != null ? intent2.getStringExtra("aer:navigation:tag") : null);
        }
    }

    /* renamed from: g */
    public final void m21078g(InterfaceC5175j interfaceC5175j, Intent intent) {
        Object objM74317constructorimpl;
        if (intent != null) {
            final Fragment fragment = (Fragment) this.f17958b.remove(Integer.valueOf(intent.getIntExtra("aer:navigation:fragmentId", 0)));
            if (fragment == null) {
                return;
            }
            final String stringExtra = intent.getStringExtra("aer:navigation:tag");
            Integer numValueOf = Integer.valueOf(m21075c(intent, "aer:navigation:callbackId", -1));
            final InterfaceC5178m interfaceC5178m = null;
            if (numValueOf.intValue() == -1) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                interfaceC5178m = (InterfaceC5178m) this.f17959c.remove(Integer.valueOf(numValueOf.intValue()));
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl(Boolean.valueOf(C17759a.m57819O()));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
            }
            Boolean bool = Boolean.TRUE;
            if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
                objM74317constructorimpl = bool;
            }
            if (((Boolean) objM74317constructorimpl).booleanValue()) {
                interfaceC5175j.mo20627C0().mo21002k(fragment, stringExtra, interfaceC5178m);
            } else {
                interfaceC5175j.mo20627C0().mo21003l("aer:navigation:root", new Function1() { // from class: com.aliexpress.aer.core.navigation.presenter.impl.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C5158c.m21074h(fragment, stringExtra, interfaceC5178m, (InterfaceC5177l) obj);
                    }
                });
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // pd0.AbstractC20154c, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof InterfaceC1545s) {
            Intent intent = activity.getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            m21076d(intent, (InterfaceC1545s) activity);
        }
    }

    @Override // pd0.AbstractC20154c, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (Intrinsics.areEqual(activity, this.f17957a)) {
            activity.getApplication().unregisterActivityLifecycleCallbacks(this);
        }
        if (activity.isFinishing()) {
            m21077f(activity);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // pd0.AbstractC20154c, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPostCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if ((activity instanceof InterfaceC5175j) && bundle == null) {
            m21078g((InterfaceC5175j) activity, activity.getIntent());
        }
    }
}
