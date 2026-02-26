package bs;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.module.aekernel.adapter.network.EnvConfig;
import com.aliexpress.service.utils.AbstractC8190i;
import com.p129ut.mini.IUTApplication;
import com.p129ut.mini.UTAnalytics;
import com.p129ut.mini.core.sign.IUTRequestAuthentication;
import com.p129ut.mini.core.sign.UTSecuritySDKRequestAuthentication;
import com.p129ut.mini.crashhandler.IUTCrashCaughtListner;
import com.p129ut.mini.module.process.MultiProcessManager;
import java.util.Map;
import nr.C19505a;
import nr.InterfaceC19506b;
import p374ku.C18780e;
import p607sp.AbstractC21584a;
import p607sp.AbstractC21585b;

/* renamed from: bs.b */
/* loaded from: classes.dex */
public abstract class AbstractC3448b {

    /* renamed from: bs.b$a */
    public class a implements IUTApplication {
        @Override // com.p129ut.mini.IUTApplication
        public String getUTAppVersion() {
            return AbstractC21585b.b.m69236b();
        }

        @Override // com.p129ut.mini.IUTApplication
        public String getUTChannel() {
            return AbstractC21584a.m69232a();
        }

        @Override // com.p129ut.mini.IUTApplication
        public IUTCrashCaughtListner getUTCrashCraughtListener() {
            return null;
        }

        @Override // com.p129ut.mini.IUTApplication
        public IUTRequestAuthentication getUTRequestAuthInstance() {
            return new UTSecuritySDKRequestAuthentication(AbstractC21585b.a.f63931a);
        }

        @Override // com.p129ut.mini.IUTApplication
        public boolean isAliyunOsSystem() {
            return false;
        }

        @Override // com.p129ut.mini.IUTApplication
        public boolean isUTCrashHandlerDisable() {
            return true;
        }

        @Override // com.p129ut.mini.IUTApplication
        public boolean isUTLogEnable() {
            return C18780e.m60429b().m60430a().mo30726d();
        }
    }

    /* renamed from: bs.b$b */
    public class b implements InterfaceC19506b {
        @Override // nr.InterfaceC19506b
        public void onConfigUpdate(String str, Map map) {
            if (map != null) {
                if (TextUtils.equals((CharSequence) map.get("exposure"), "new")) {
                    TrackUtil.exposureDownLevel = false;
                } else {
                    TrackUtil.exposureDownLevel = true;
                }
            }
        }
    }

    /* renamed from: a */
    public static void m15334a(Context context) {
        try {
            UTAnalytics.getInstance().setAppApplicationInstance((Application) context, new a());
            UTAnalytics.getInstance().turnOffAutoPageTrack();
            TrackUtil.exposureDownLevel = false;
            Map mapM62524b = C19505a.m62524b("ut_exposure", new b());
            if (mapM62524b != null) {
                if (TextUtils.equals((CharSequence) mapM62524b.get("exposure"), "new")) {
                    TrackUtil.exposureDownLevel = false;
                } else {
                    TrackUtil.exposureDownLevel = true;
                }
            }
        } catch (Exception e11) {
            AbstractC8190i.m30866d("CrashHandler.Tracker", e11, new Object[0]);
        }
    }

    /* renamed from: b */
    public static void m15335b() {
        try {
            MultiProcessManager.setMultiProcessAdapter(new C3447a());
            MultiProcessManager.getMultiProcessAdapter().initProxy();
        } catch (Exception e11) {
            AbstractC8190i.m30866d("CrashHandler.Tracker", e11, new Object[0]);
        }
    }

    /* renamed from: c */
    public static void m15336c(Application application, EnvConfig envConfig) {
        m15335b();
        m15334a(application);
    }
}
