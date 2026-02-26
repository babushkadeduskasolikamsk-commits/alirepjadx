package p307ip;

import com.taobao.android.job.core.DAGTaskChain;
import com.taobao.android.launcher.config.Generator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p437ns.C19509a;

/* renamed from: ip.g */
/* loaded from: classes4.dex */
public final class C16854g implements Generator {

    /* renamed from: a */
    public static final a f49258a = new a(null);

    /* renamed from: ip.g$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genChannelAttach(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AELeakCanaryGenerator", "Channel Attach");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainAttach(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AELeakCanaryGenerator", "LeakCanaryAttach");
        if (dAGTaskChain != null) {
            dAGTaskChain.createInitialTask("Json");
            dAGTaskChain.createInitialTask("CurrencyStage0").then("GdmCurrencyUtil", new String[0]);
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainAttachDebug(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AELeakCanaryGenerator", "LeakCanaryAttachDebug");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainBackground(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AELeakCanaryGenerator", "LeakCanaryBackground");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainBootFinished(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AELeakCanaryGenerator", "LeakCanaryBootFinished");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainColdLogin(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AELeakCanaryGenerator", "LeakCanaryColdLogin");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainCreate(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AELeakCanaryGenerator", "LeakCanaryCreate");
        if (dAGTaskChain != null) {
            dAGTaskChain.createInitialTask("ConfigHelper").then("Sky", new String[0]);
        }
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainFirstActivity(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AELeakCanaryGenerator", "LeakCanaryFirstActivity");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainForeground(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AELeakCanaryGenerator", "LeakCanaryForground");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainIdle(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AELeakCanaryGenerator", "LeakCanaryIdle");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainIdle10s(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AELeakCanaryGenerator", "LeakCanaryIdle10s");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainIdle15s(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AELeakCanaryGenerator", "LeakCanaryIdle15s");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainIdle30s(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AELeakCanaryGenerator", "LeakCanaryIdle30s");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainIdle5s(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AELeakCanaryGenerator", "LeakCanaryIdle5s");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainLogin(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AELeakCanaryGenerator", "LeakCanaryLogin");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainLogout(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AELeakCanaryGenerator", "LeakCanaryLogout");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genMainSchemaWaked(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AELeakCanaryGenerator", "LeakCanarySchemaWaked");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genUCAttach(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AELeakCanaryGenerator", "UCAttach");
    }

    @Override // com.taobao.android.launcher.config.Generator
    public void genWindmillCreate(DAGTaskChain dAGTaskChain) {
        C19509a.f57342a.m62528a("AELeakCanaryGenerator", "WindmillCreate");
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
