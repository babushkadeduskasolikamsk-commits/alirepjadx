package p265hc;

import android.app.Activity;
import android.os.Bundle;
import com.p129ut.mini.module.appstatus.UTAppStatusCallbacks;
import com.p129ut.mini.module.appstatus.UTAppStatusRegHelper;
import mc.C19089b;
import p551rc.AbstractC20728d;
import p551rc.AbstractC20736l;

/* renamed from: hc.a */
/* loaded from: classes4.dex */
public class C15093a implements UTAppStatusCallbacks {

    /* renamed from: hc.a$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C19089b.m61191i().m61192a().mo57146e()) {
                try {
                    if (System.currentTimeMillis() - C19089b.m61191i().m61196e().mo52698f() < (C19089b.m61191i().m61207q() ? 10000L : C19089b.m61191i().m61192a().mo57148g())) {
                        AbstractC20728d.m66348f("DataUpdateService", "不满足数据更新检查条件，取消本次检查。");
                    } else {
                        C19089b.m61191i().m61196e().mo52695c(false);
                    }
                } catch (Exception e11) {
                    AbstractC20728d.m66351i("DataUpdateService", e11.getMessage(), e11);
                }
            }
        }
    }

    /* renamed from: a */
    public static void m52690a() {
        try {
            UTAppStatusRegHelper.registerAppStatusCallbacks(new C15093a());
        } catch (Throwable th2) {
            AbstractC20728d.m66351i("DataUpdateService", "注册触发更新失败", th2);
        }
    }

    /* renamed from: b */
    public void m52691b() {
        if (C19089b.m61191i().m61192a().mo57143b()) {
            AbstractC20736l.m66403a(new a());
        }
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onSwitchBackground() {
        AbstractC20728d.m66348f("DataUpdateService", "onSwitchBackground");
        try {
            C19089b.m61191i().m61202l().mo72338b();
        } catch (Throwable th2) {
            AbstractC20728d.m66351i("DataUpdateService", th2.getMessage(), th2);
        }
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onSwitchForeground() {
        AbstractC20728d.m66348f("DataUpdateService", "onSwitchForeground");
        m52691b();
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
