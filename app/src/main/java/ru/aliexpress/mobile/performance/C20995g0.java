package ru.aliexpress.mobile.performance;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18452o0;
import okhttp3.C19770y;
import ru.aliexpress.mobile.performance.Worker;
import va0.AbstractC22443a;
import va0.AbstractC22465t;
import va0.C22449d;

/* renamed from: ru.aliexpress.mobile.performance.g0 */
/* loaded from: classes3.dex */
public final class C20995g0 implements InterfaceC20987c0, Application.ActivityLifecycleCallbacks, Worker.InterfaceC20981b {

    /* renamed from: a */
    public final InterfaceC20989d0 f62311a;

    /* renamed from: b */
    public final Lazy f62312b;

    /* renamed from: c */
    public final AbstractC22443a f62313c;

    public C20995g0(InterfaceC20989d0 delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f62311a = delegate;
        this.f62312b = LazyKt.lazy(new Function0() { // from class: ru.aliexpress.mobile.performance.e0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C20995g0.m67303j(this.f62307a);
            }
        });
        this.f62313c = AbstractC22465t.m71739b(null, new Function1() { // from class: ru.aliexpress.mobile.performance.f0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C20995g0.m67302i((C22449d) obj);
            }
        }, 1, null);
        Context applicationContext = delegate.getContext().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(this);
    }

    /* renamed from: i */
    public static final Unit m67302i(C22449d Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.m71676f(false);
        return Unit.INSTANCE;
    }

    /* renamed from: j */
    public static final Worker m67303j(C20995g0 c20995g0) {
        return new Worker(c20995g0, AbstractC18452o0.m59181b());
    }

    @Override // ru.aliexpress.mobile.performance.InterfaceC20987c0
    /* renamed from: a */
    public InterfaceC21017v mo67292a(String page, long j11) {
        Intrinsics.checkNotNullParameter(page, "page");
        if (!this.f62311a.isEnabled()) {
            return new C21016u();
        }
        if (j11 == -1) {
            j11 = SystemClock.elapsedRealtime();
        }
        return Build.VERSION.SDK_INT >= 24 ? new WindowOnFrameMetricsAvailableListenerC21019x(this, page, j11) : new PageMeasurerImpl(this, page, j11);
    }

    @Override // ru.aliexpress.mobile.performance.InterfaceC20987c0
    /* renamed from: b */
    public void mo67293b(String name, String str, List labels, double d11) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(labels, "labels");
        if (this.f62311a.isEnabled()) {
            m67304h().m67278p(name, str, labels, d11, (16 & 16) != 0 ? 1 : 0);
        }
    }

    @Override // ru.aliexpress.mobile.performance.InterfaceC20987c0
    /* renamed from: c */
    public void mo67294c(String name, String str, List labels, int i11) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(labels, "labels");
        if (this.f62311a.isEnabled()) {
            m67304h().m67276n(name, str, labels, i11);
        }
    }

    @Override // ru.aliexpress.mobile.performance.Worker.InterfaceC20981b
    /* renamed from: d */
    public Object mo67281d(String str, Batch batch, Continuation continuation) {
        try {
            String strMo67297a = this.f62311a.mo67297a();
            if (strMo67297a != null) {
                str = strMo67297a;
            }
            FirebasePerfOkHttpClient.enqueue(this.f62311a.getOkHttpClient().mo62955a(new C19770y.a().m63679m(new C20997h0(str).m67305a()).m63674h(new C21008p(this.f62313c, Batch.INSTANCE.serializer(), batch)).m63668b()), new C21002k());
        } catch (Exception e11) {
            e11.getMessage();
        }
        return Unit.INSTANCE;
    }

    @Override // ru.aliexpress.mobile.performance.Worker.InterfaceC20981b
    /* renamed from: e */
    public C20982a mo67282e() throws PackageManager.NameNotFoundException {
        String packageName = this.f62311a.getContext().getPackageName();
        String str = null;
        try {
            PackageInfo packageInfo = this.f62311a.getContext().getPackageManager().getPackageInfo(packageName, 0);
            if (packageInfo != null) {
                str = packageInfo.versionName;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        Intrinsics.checkNotNull(packageName);
        if (str == null) {
            str = "unknown";
        }
        return new C20982a(ConstantDeviceInfo.APP_PLATFORM, packageName, str);
    }

    /* renamed from: h */
    public final Worker m67304h() {
        return (Worker) this.f62312b.getValue();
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
        if (this.f62311a.isEnabled()) {
            m67304h().m67274l();
        }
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
