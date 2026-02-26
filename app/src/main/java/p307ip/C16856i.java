package p307ip;

import com.taobao.android.job.core.DAGTaskChain;
import com.taobao.android.launcher.config.Generator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p437ns.C19509a;
import p502q.C20314a;

/* renamed from: ip.i */
/* loaded from: classes4.dex */
public final class C16856i implements Generator {

    /* renamed from: a */
    public static final a f49260a = new a(null);

    /* renamed from: ip.i$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genChannelAttach(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMiniAppGenerator", "Channel Attach");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainAttach(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMainGenerator", "MainAttach");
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
        C19509a.f57342a.m62528a("AEMiniAppGenerator", "MainAttachDebug");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainBackground(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMiniAppGenerator", "MainBackground");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainBootFinished(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMiniAppGenerator", "MainBootFinished");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainColdLogin(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMiniAppGenerator", "MainColdLogin");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainCreate(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMainGenerator", "MainCreate");
        if (dAGTaskChain != null) {
            dAGTaskChain.createInitialTask("ConfigHelper").then("Sky", "UTAnalytics", "Painter");
            dAGTaskChain.createInitialTask("EventCenter");
            dAGTaskChain.createInitialTask("AppConfigCacheManager");
            dAGTaskChain.createInitialTask("Combined");
            dAGTaskChain.createInitialTask("OpCmd");
            dAGTaskChain.createTaskPair("EventCenter", "InitNetwork4Child");
            dAGTaskChain.createTaskPair("InitNetwork4Child", "InitMtopRouter");
            dAGTaskChain.createTaskPair("InitNetwork4Child", "SkyConfig");
            dAGTaskChain.createTaskPair("InitNetwork4Child", "UTAnalytics");
            dAGTaskChain.createTaskPair("InitNetwork4Child", "GdmSecurityGuard");
            dAGTaskChain.createTaskPair("InitNetwork4Child", "CountryManagerStage1");
            dAGTaskChain.createTaskPair("InitNetwork4Child", "UGCMTK");
            dAGTaskChain.createTaskPair("InitNetwork4Child", "TrafficSdk");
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
            dAGTaskChain.createTaskPair("NetWorkUtil", "WindVaneSdkChild");
            dAGTaskChain.createTaskPair("AppConfigManager", "SecurityBridge");
            dAGTaskChain.createTaskPair("SecurityBridge", "OrangeConfigedTask");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainFirstActivity(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMiniAppGenerator", "MainFirstActivity");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainForeground(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMiniAppGenerator", "MainForground");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainIdle(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMiniAppGenerator", "MainIdle");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainIdle10s(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMiniAppGenerator", "MainIdle10s");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainIdle15s(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMiniAppGenerator", "MainIdle15s");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainIdle30s(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMiniAppGenerator", "MainIdle30s");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainIdle5s(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMiniAppGenerator", "MainIdle5s");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainLogin(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMiniAppGenerator", "MainLogin");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainLogout(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMiniAppGenerator", "MainLogout");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainSchemaWaked(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMiniAppGenerator", "MainSchemaWaked");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genUCAttach(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMiniAppGenerator", "UCAttach");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genWindmillCreate(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEMiniAppGenerator", "WindmillCreate");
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
