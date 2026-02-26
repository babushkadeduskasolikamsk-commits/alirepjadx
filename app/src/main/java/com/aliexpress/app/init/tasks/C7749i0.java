package com.aliexpress.app.init.tasks;

import android.app.Application;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.taobao.windvane.extra.p020uc.WVUCWebView;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.C7749i0;
import com.aliexpress.module.aekernel.adapter.network.EnvConfig;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kp.AbstractC18750n;
import org.jetbrains.kotlin.konan.util.DependencyDownloader;
import p043bu.AbstractC3454b;
import p532qu.AbstractC20523e;
import p532qu.AbstractC20524f;

/* renamed from: com.aliexpress.app.init.tasks.i0 */
/* loaded from: classes.dex */
public final class C7749i0 extends AeTaggedTask {

    /* renamed from: f */
    public static final a f23832f = new a(null);

    /* renamed from: com.aliexpress.app.init.tasks.i0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7749i0() {
        super("WindVaneSdkBA");
    }

    /* renamed from: i */
    public static final void m29221i(final Application application) {
        AbstractC20523e.m65574b().m65568c(new AbstractC20524f.a() { // from class: kp.q
            @Override // p532qu.AbstractC20524f.a
            /* renamed from: a */
            public final Object mo552a(AbstractC20524f.b bVar) {
                return C7749i0.m29222j(application, bVar);
            }
        });
    }

    /* renamed from: j */
    public static final Unit m29222j(Application application, AbstractC20524f.b bVar) {
        WVUCWebView.initUCCore(application != null ? application.getApplicationContext() : null);
        return Unit.INSTANCE;
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    /* renamed from: d */
    public void mo29207d(Application application, HashMap map) {
        if (application != null) {
            EnvConfig envConfigM29101N = application instanceof AEApp ? ((AEApp) application).m29101N() : EnvConfig.ONLINE;
            SharedPreferences sharedPreferences = AbstractC8160a.m30717b().getSharedPreferences("launcher_config_sp", 0);
            boolean zEquals = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(sharedPreferences != null ? sharedPreferences.getString("wv_init_before_activity", "false") : null);
            AbstractC8190i.m30863a("WindVaneSdkBA", "WV init before first activity: " + zEquals, new Object[0]);
            if (!zEquals) {
                AbstractC8190i.m30863a("WindVaneSdkBA", "windvane init after launch", new Object[0]);
            } else {
                m29223h(application, envConfigM29101N);
                AbstractC8190i.m30863a("WindVaneSdkBA", "Windvane Init before success", new Object[0]);
            }
        }
    }

    /* renamed from: h */
    public final void m29223h(final Application application, EnvConfig envConfig) {
        AbstractC3454b.m15349c(application, envConfig);
        if (AbstractC18750n.m60373c()) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: kp.p
                @Override // java.lang.Runnable
                public final void run() {
                    C7749i0.m29221i(application);
                }
            }, DependencyDownloader.DEFAULT_ATTEMPT_INTERVAL_MS);
        }
    }
}
