package p307ip;

import com.alibaba.aliexpresshd.home.p059ui.RealMainActivity;
import com.taobao.android.job.core.DAGTaskChain;
import com.taobao.android.launcher.config.Generator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p437ns.C19509a;
import p502q.C20314a;
import ru.aliexpress.aer.module.aer.pdp.redesign.legacy.ProductDetailActivity;

/* renamed from: ip.h */
/* loaded from: classes.dex */
public final class C16855h implements Generator {

    /* renamed from: a */
    public static final a f49259a = new a(null);

    /* renamed from: ip.h$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genChannelAttach(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMainGenerator", "Channel Attach");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainAttach(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMainGenerator", "MainAttach at " + Thread.currentThread().getName());
        if (dAGTaskChain != null) {
            dAGTaskChain.createInitialTask("Json");
            dAGTaskChain.createInitialTask("ScreenConfig");
            dAGTaskChain.createInitialTask("OrangeMainThread");
            dAGTaskChain.beginWith("Ripper").then("UgcAdapterService", new String[0]);
            dAGTaskChain.createInitialTask("CurrencyStage0").then("GdmCurrencyUtil", new String[0]);
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainAttachDebug(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMainGenerator", "MainAttachDebug");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainBackground(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMainGenerator", "MainBackground");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainBootFinished(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMainGenerator", "MainBootFinished: " + Thread.currentThread().getName());
        if (dAGTaskChain != null) {
            dAGTaskChain.createInitialTask("WindVane");
            dAGTaskChain.createInitialTask("RemoteLaunchConfig");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainColdLogin(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMainGenerator", "MainColdLogin");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainCreate(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMainGenerator", "MainCreate at " + Thread.currentThread().getName());
        if (dAGTaskChain != null) {
            dAGTaskChain.createInitialTask("ConfigHelper").then("Sky", "UTAnalytics", "Painter");
            dAGTaskChain.createInitialTask("EventCenter");
            dAGTaskChain.createInitialTask("AppConfigCacheManager");
            dAGTaskChain.createInitialTask("Combined");
            dAGTaskChain.createInitialTask("OpCmd");
            dAGTaskChain.createTaskPair("EventCenter", "Network");
            dAGTaskChain.createTaskPair("Network", "InitMtopRouter");
            dAGTaskChain.createTaskPair("Network", "SkyConfig");
            dAGTaskChain.createTaskPair("Network", "UTAnalytics");
            dAGTaskChain.createTaskPair("Network", "GdmSecurityGuard");
            dAGTaskChain.createTaskPair("Network", "CountryManagerStage1");
            dAGTaskChain.createTaskPair("Network", "UGCMTK");
            dAGTaskChain.createTaskPair("Network", "TrafficSdk");
            dAGTaskChain.createTaskPair("Sky", "SkyConfig");
            dAGTaskChain.createTaskPair("Painter", "NetWorkUtil");
            dAGTaskChain.createTaskPair(C20314a.MONITOR_POINT_MULTI_PROCESS, "UTAnalytics");
            dAGTaskChain.createTaskPair("UTAnalytics", "LoadModules");
            dAGTaskChain.createTaskPair("Sky", "LoadModules");
            dAGTaskChain.createTaskPair("GdmSecurityGuard", "LanguageFont");
            dAGTaskChain.createTaskPair("AppConfigCacheManager", "AppConfigManager");
            dAGTaskChain.createTaskPair("Painter", "AppConfigManager");
            dAGTaskChain.createTaskPair("CountryManagerStage1", "GeoIpUtil");
            dAGTaskChain.createTaskPair("UTAnalytics", "GeoIpUtil");
            dAGTaskChain.createTaskPair("NetWorkUtil", "WindVaneSdkBA");
            dAGTaskChain.createTaskPair("AppConfigManager", "SecurityBridge");
            dAGTaskChain.createTaskPair("SecurityBridge", "OrangeConfigedTask");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainFirstActivity(DAGTaskChain dAGTaskChain) {
        String strM55790e = C16853f.f49251a.m55790e();
        C19509a.f57342a.m62528a("AEMainGenerator", "MainFirstActivity: " + strM55790e + " at " + Thread.currentThread().getName());
        if (Intrinsics.areEqual(strM55790e, RealMainActivity.class.getName()) || Intrinsics.areEqual(strM55790e, ProductDetailActivity.class.getName()) || dAGTaskChain == null) {
            return;
        }
        dAGTaskChain.createInitialTask("WindVane");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainForeground(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMainGenerator", "MainForground");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainIdle(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMainGenerator", "MainIdle");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainIdle10s(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMainGenerator", "MainIdle10s");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainIdle15s(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMainGenerator", "MainIdle15s");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainIdle30s(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMainGenerator", "MainIdle30s");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainIdle5s(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMainGenerator", "MainIdle5s");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainLogin(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMainGenerator", "MainLogin");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainLogout(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMainGenerator", "MainLogout");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainSchemaWaked(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMainGenerator", "MainSchemaWaked");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genUCAttach(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMainGenerator", "UCAttach");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genWindmillCreate(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMainGenerator", "WindmillCreate");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genSafeModeAttach(DAGTaskChain dAGTaskChain) {
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genWindmillAttach(DAGTaskChain dAGTaskChain) {
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genWindmillFirstActivity(DAGTaskChain dAGTaskChain) {
    }
}
