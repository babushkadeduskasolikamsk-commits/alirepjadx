package p307ip;

import com.taobao.android.job.core.DAGTaskChain;
import com.taobao.android.launcher.config.Generator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p437ns.C19509a;

/* renamed from: ip.a */
/* loaded from: classes4.dex */
public final class C16848a implements Generator {

    /* renamed from: a */
    public static final a f49247a = new a(null);

    /* renamed from: ip.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genChannelAttach(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEChannelGenerator", "Channel Attach");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainAttach(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEChannelGenerator", "MainAttach");
        if (dAGTaskChain != null) {
            dAGTaskChain.createInitialTask("Ripper");
            dAGTaskChain.createInitialTask("OrangeMainThread");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainAttachDebug(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEChannelGenerator", "MainAttachDebug");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainBackground(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEChannelGenerator", "MainBackground");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainBootFinished(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEChannelGenerator", "MainBootFinished");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainColdLogin(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEChannelGenerator", "MainColdLogin");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainCreate(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEChannelGenerator", "MainCreate");
        if (dAGTaskChain != null) {
            dAGTaskChain.createInitialTask("Network");
            dAGTaskChain.createInitialTask("ConfigHelper").then("Sky", "UTAnalytics");
            dAGTaskChain.createInitialTask("AppConfigCacheManager");
            dAGTaskChain.createTaskPair("Network", "UTAnalytics");
            dAGTaskChain.createTaskPair("UTAnalytics", "GeoIpUtil");
            dAGTaskChain.endWith("TrafficSdk");
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainFirstActivity(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEChannelGenerator", "MainFirstActivity");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainForeground(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEChannelGenerator", "MainForground");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainIdle(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEChannelGenerator", "MainIdle");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainIdle10s(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEChannelGenerator", "MainIdle10s");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainIdle15s(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEChannelGenerator", "MainIdle15s");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainIdle30s(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEChannelGenerator", "MainIdle30s");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainIdle5s(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEChannelGenerator", "MainIdle5s");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainLogin(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEChannelGenerator", "MainLogin");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainLogout(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEChannelGenerator", "MainLogout");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainSchemaWaked(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEChannelGenerator", "MainSchemaWaked");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genUCAttach(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEChannelGenerator", "UCAttach");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genWindmillCreate(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AEChannelGenerator", "WindmillCreate");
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
