package p307ip;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8192k;
import com.taobao.accs.AccsClientConfig;
import com.taobao.android.job.core.task.TaskProvider;
import com.taobao.android.launcher.LaunchScheduler;
import com.taobao.android.launcher.common.api.OnDemandReceiver;
import com.taobao.android.launcher.common.api.params.LaunchParamProvider;
import com.taobao.android.launcher.common.api.runtime.LaunchRuntimeProvider;
import com.taobao.android.launcher.common.api.switches.LaunchSwitchProvider;
import com.taobao.android.launcher.config.Configuration;
import com.taobao.android.launcher.config.Generator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ls.C18980a;
import p341js.C17536b;
import p372ks.C18766a;
import p372ks.C18767b;
import p372ks.C18768c;

/* renamed from: ip.f */
/* loaded from: classes.dex */
public final class C16853f {

    /* renamed from: b */
    public static LaunchScheduler f49252b;

    /* renamed from: c */
    public static Generator f49253c;

    /* renamed from: d */
    public static Application f49254d;

    /* renamed from: e */
    public static String f49255e;

    /* renamed from: a */
    public static final C16853f f49251a = new C16853f();

    /* renamed from: f */
    public static final Lazy f49256f = LazyKt.lazy(new Function0() { // from class: ip.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C16853f.m55786i();
        }
    });

    /* renamed from: g */
    public static AtomicBoolean f49257g = new AtomicBoolean(false);

    /* renamed from: i */
    public static final Handler m55786i() {
        return new Handler(Looper.getMainLooper());
    }

    /* renamed from: k */
    public static final Unit m55787k(Context context) {
        if (f49255e == null) {
            f49251a.m55796m(context);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: o */
    public static final void m55788o(Function0 function0) {
        function0.invoke();
    }

    /* renamed from: d */
    public void m55789d() {
        AbstractC8190i.m30863a("AELauncherController", " afterAttach", new Object[0]);
        LaunchScheduler launchScheduler = f49252b;
        if (launchScheduler != null) {
            launchScheduler.schedule();
        }
    }

    /* renamed from: e */
    public final String m55790e() {
        return f49255e;
    }

    /* renamed from: f */
    public final Handler m55791f() {
        return (Handler) f49256f.getValue();
    }

    /* renamed from: g */
    public final void m55792g(Application app, long j11) {
        Intrinsics.checkNotNullParameter(app, "app");
        m55793h(app, j11, C16858k.f49262a.m55800a(app));
    }

    /* renamed from: h */
    public final void m55793h(Application app, long j11, Generator generator) {
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(generator, "generator");
        LaunchRuntimeProvider launchRuntimeProvider = LaunchRuntimeProvider.getInstance();
        String packageName = app.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        launchRuntimeProvider.setLaunchRuntime(new C18767b(app, app, packageName, j11));
        LaunchParamProvider.getInstance().setParamFactory(C18766a.f54347a);
        LaunchSwitchProvider.getInstance().setLaunchSwitch(C18768c.f54353a);
        Configuration configurationBuild = new Configuration.Builder(new C17536b(), new C16857j(), generator).bizSwitch(AccsClientConfig.DEFAULT_CONFIGTAG).build();
        C18980a c18980a = C18980a.f55327a;
        String strM30877d = AbstractC8192k.m30877d(app);
        Intrinsics.checkNotNull(configurationBuild);
        f49252b = c18980a.m60888a(strM30877d, configurationBuild);
        f49253c = generator;
        f49254d = app;
    }

    /* renamed from: j */
    public void m55794j(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AbstractC8190i.m30863a("AELauncherController", "onCreated", new Object[0]);
        LaunchScheduler launchScheduler = f49252b;
        Intrinsics.checkNotNull(launchScheduler);
        launchScheduler.asReceiver().onAppCreated(context);
        m55797n(2000L, new Function0() { // from class: ip.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C16853f.m55787k(context);
            }
        });
    }

    /* renamed from: l */
    public void m55795l(Context context) {
        LaunchScheduler launchScheduler;
        OnDemandReceiver onDemandReceiverAsReceiver;
        if (f49257g.getAndSet(true) || (launchScheduler = f49252b) == null || (onDemandReceiverAsReceiver = launchScheduler.asReceiver()) == null) {
            return;
        }
        onDemandReceiverAsReceiver.onBootFinished();
    }

    /* renamed from: m */
    public final void m55796m(Context context) {
        if (f49255e == null) {
            m55795l(context);
        }
    }

    /* renamed from: n */
    public final void m55797n(long j11, final Function0 function0) {
        Handler handlerM55791f = m55791f();
        if (handlerM55791f != null) {
            handlerM55791f.postDelayed(new Runnable() { // from class: ip.e
                @Override // java.lang.Runnable
                public final void run() {
                    C16853f.m55788o(function0);
                }
            }, j11);
        }
    }

    /* renamed from: p */
    public final void m55798p(TaskProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Configuration configurationBuild = new Configuration.Builder(new C17536b(), provider, f49253c).bizSwitch(AccsClientConfig.DEFAULT_CONFIGTAG).build();
        C18980a c18980a = C18980a.f55327a;
        String strM30877d = AbstractC8192k.m30877d(f49254d);
        Intrinsics.checkNotNull(configurationBuild);
        f49252b = c18980a.m60888a(strM30877d, configurationBuild);
    }
}
