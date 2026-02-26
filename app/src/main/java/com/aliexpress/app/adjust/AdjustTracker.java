package com.aliexpress.app.adjust;

import android.app.Activity;
import android.app.Application;
import android.net.Uri;
import android.os.Bundle;
import androidx.view.C2149g0;
import androidx.view.InterfaceC2172s;
import androidx.view.InterfaceC2178v;
import androidx.view.Lifecycle;
import com.adjust.sdk.Adjust;
import com.adjust.sdk.AdjustAttribution;
import com.adjust.sdk.AdjustConfig;
import com.adjust.sdk.AdjustSessionSuccess;
import com.adjust.sdk.Constants;
import com.adjust.sdk.LogLevel;
import com.adjust.sdk.OnAdidReadListener;
import com.adjust.sdk.OnAttributionChangedListener;
import com.adjust.sdk.OnDeferredDeeplinkResponseListener;
import com.adjust.sdk.OnSessionTrackingSucceededListener;
import com.adjust.sdk.oaid.AdjustOaid;
import com.aliexpress.aer.install.source.service.C5575a;
import com.aliexpress.aer.install.source.service.InstallSource;
import com.aliexpress.framework.inject.traffic.TrafficService;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p458oe.C19640b;
import p488p8.C20102g;
import p516qe.C20464a;
import p548r9.AbstractC20694c;
import p645ue.AbstractC22212c;

/* loaded from: classes.dex */
public final class AdjustTracker {

    /* renamed from: a */
    public static final AdjustTracker f23731a = new AdjustTracker();

    @Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m57991d2 = {"Lcom/aliexpress/app/adjust/AdjustTracker$AdjustApplicationLifecycleCallbacks;", "Landroidx/lifecycle/s;", "<init>", "()V", "Landroidx/lifecycle/v;", "source", "Landroidx/lifecycle/Lifecycle$Event;", "event", "", "g", "(Landroidx/lifecycle/v;Landroidx/lifecycle/Lifecycle$Event;)V", "-no-jdk"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class AdjustApplicationLifecycleCallbacks implements InterfaceC2172s {

        /* renamed from: a */
        public static final AdjustApplicationLifecycleCallbacks f23732a = new AdjustApplicationLifecycleCallbacks();

        /* renamed from: com.aliexpress.app.adjust.AdjustTracker$AdjustApplicationLifecycleCallbacks$a */
        public /* synthetic */ class C7674a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f23733a;

            static {
                int[] iArr = new int[Lifecycle.Event.values().length];
                try {
                    iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f23733a = iArr;
            }
        }

        private AdjustApplicationLifecycleCallbacks() {
        }

        @Override // androidx.view.InterfaceC2172s
        /* renamed from: g */
        public void mo1155g(InterfaceC2178v source, Lifecycle.Event event) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(event, "event");
            if (C7674a.f23733a[event.ordinal()] == 1) {
                AbstractC22212c.m70848a();
            }
        }
    }

    /* renamed from: com.aliexpress.app.adjust.AdjustTracker$a */
    public static final class C7675a implements Application.ActivityLifecycleCallbacks {

        /* renamed from: a */
        public static final C7675a f23734a = new C7675a();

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
            Adjust.onPause();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Adjust.onResume();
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

    /* renamed from: com.aliexpress.app.adjust.AdjustTracker$b */
    public /* synthetic */ class C7676b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f23735a;

        static {
            int[] iArr = new int[InstallSource.values().length];
            try {
                iArr[InstallSource.GOOGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InstallSource.HUAWEI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f23735a = iArr;
        }
    }

    /* renamed from: f */
    public static final boolean m29130f(Uri uri) {
        AbstractC8190i.m30863a(Constants.LOGTAG, "DEEPLINK: " + uri, new Object[0]);
        return true;
    }

    /* renamed from: i */
    public static final void m29131i(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        InstallSource installSourceMo22415a = new C5575a(application).mo22415a();
        final AdjustTracker adjustTracker = f23731a;
        String strM29137h = adjustTracker.m29137h(installSourceMo22415a);
        C19640b.f57596a.m62724b(installSourceMo22415a);
        AdjustOaid.readOaid(application.getApplicationContext());
        AdjustConfig adjustConfig = new AdjustConfig(application, strM29137h, AdjustConfig.ENVIRONMENT_PRODUCTION);
        adjustConfig.setOnDeferredDeeplinkResponseListener(adjustTracker.m29136g());
        adjustConfig.setLogLevel(LogLevel.ERROR);
        adjustConfig.setOnAttributionChangedListener(new OnAttributionChangedListener() { // from class: com.aliexpress.app.adjust.a
            @Override // com.adjust.sdk.OnAttributionChangedListener
            public final void onAttributionChanged(AdjustAttribution adjustAttribution) {
                this.f23736a.m29138m(adjustAttribution);
            }
        });
        adjustConfig.setOnSessionTrackingSucceededListener(new OnSessionTrackingSucceededListener() { // from class: com.aliexpress.app.adjust.b
            @Override // com.adjust.sdk.OnSessionTrackingSucceededListener
            public final void onSessionTrackingSucceeded(AdjustSessionSuccess adjustSessionSuccess) {
                AdjustTracker.m29132j(adjustSessionSuccess);
            }
        });
        Adjust.initSdk(adjustConfig);
        Adjust.getAdid(new OnAdidReadListener() { // from class: com.aliexpress.app.adjust.c
            @Override // com.adjust.sdk.OnAdidReadListener
            public final void onAdidRead(String str) {
                AdjustTracker.m29133k(str);
            }
        });
        C20102g.m64460r().mo17533b(new Function1() { // from class: com.aliexpress.app.adjust.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AdjustTracker.m29134l((String) obj);
            }
        });
    }

    /* renamed from: j */
    public static final void m29132j(AdjustSessionSuccess adjustSessionSuccess) {
        C20464a.f60187a.m65450b(adjustSessionSuccess.adid);
    }

    /* renamed from: k */
    public static final void m29133k(String str) {
        C20464a.f60187a.m65450b(str);
    }

    /* renamed from: l */
    public static final Unit m29134l(String str) {
        if (str == null || str.length() == 0) {
            str = null;
        }
        if (str == null) {
            return Unit.INSTANCE;
        }
        Adjust.setPushToken(str, AbstractC8160a.m30717b());
        return Unit.INSTANCE;
    }

    /* renamed from: n */
    public static final void m29135n(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        application.registerActivityLifecycleCallbacks(C7675a.f23734a);
        C2149g0.f7810i.m10348a().mo1133U1().mo10257a(AdjustApplicationLifecycleCallbacks.f23732a);
    }

    /* renamed from: g */
    public final OnDeferredDeeplinkResponseListener m29136g() {
        return new OnDeferredDeeplinkResponseListener() { // from class: com.aliexpress.app.adjust.e
            @Override // com.adjust.sdk.OnDeferredDeeplinkResponseListener
            public final boolean launchReceivedDeeplink(Uri uri) {
                return AdjustTracker.m29130f(uri);
            }
        };
    }

    /* renamed from: h */
    public final String m29137h(InstallSource installSource) {
        int i11 = C7676b.f23735a[installSource.ordinal()];
        return (i11 == 1 || i11 != 2) ? "fyb7lzptl7nk" : "firokxpkkwe8";
    }

    /* renamed from: m */
    public final void m29138m(AdjustAttribution adjustAttribution) {
        TrafficService trafficService = (TrafficService) AbstractC20694c.getServiceInstance(TrafficService.class);
        String campaign = adjustAttribution.campaign;
        Intrinsics.checkNotNullExpressionValue(campaign, "campaign");
        String creative = adjustAttribution.creative;
        Intrinsics.checkNotNullExpressionValue(creative, "creative");
        trafficService.trackInstallInfo(campaign, creative);
    }
}
