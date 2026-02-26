package lc;

import android.text.TextUtils;
import com.alibaba.p065ut.abtest.UTABMethod;
import com.alibaba.p065ut.abtest.event.internal.ExperimentData;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentResponseData;
import mc.C19089b;
import p265hc.InterfaceC15095c;
import p362kc.C17725a;
import p362kc.InterfaceC17726b;
import p551rc.AbstractC20727c;
import p551rc.AbstractC20728d;
import p551rc.AbstractC20736l;

/* renamed from: lc.a */
/* loaded from: classes4.dex */
public class C18909a implements InterfaceC17726b {

    /* renamed from: lc.a$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ ExperimentResponseData f55220a;

        /* renamed from: b */
        public final /* synthetic */ ExperimentData f55221b;

        public a(ExperimentResponseData experimentResponseData, ExperimentData experimentData) {
            this.f55220a = experimentResponseData;
            this.f55221b = experimentData;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC15095c interfaceC15095cM61196e = C19089b.m61191i().m61196e();
            ExperimentResponseData experimentResponseData = this.f55220a;
            interfaceC15095cM61196e.mo52696d(experimentResponseData.groups, experimentResponseData.version, experimentResponseData.sign);
            C19089b.m61191i().m61196e().mo52700h(this.f55221b.getBetaExperimentGroups());
        }
    }

    @Override // p362kc.InterfaceC17726b
    public void onEvent(C17725a c17725a) throws Exception {
        if (C19089b.m61191i().m61194c() != UTABMethod.Push) {
            AbstractC20728d.m66357o("ExperimentDataEventHandler", "接收到实验数据，由于不是推模式，停止处理。currentApiMethod=" + C19089b.m61191i().m61194c());
            return;
        }
        ExperimentData experimentData = (ExperimentData) c17725a.m57695b();
        if (experimentData == null || TextUtils.isEmpty(experimentData.getExperimentData())) {
            AbstractC20728d.m66357o("ExperimentDataEventHandler", "接收到实验数据，内容为空！");
            return;
        }
        if (C19089b.m61191i().m61207q()) {
            AbstractC20728d.m66349g("ExperimentDataEventHandler", "接收到实验数据\n" + experimentData.getExperimentData());
            if (((ExperimentData) c17725a.m57695b()).getBetaExperimentGroups() == null || ((ExperimentData) c17725a.m57695b()).getBetaExperimentGroups().isEmpty()) {
                AbstractC20728d.m66349g("ExperimentDataEventHandler", "实验数据中未包含Beta实验数据。");
            } else {
                AbstractC20728d.m66349g("ExperimentDataEventHandler", "实验数据中包含Beta实验数据\n" + AbstractC20727c.m66341d(((ExperimentData) c17725a.m57695b()).getBetaExperimentGroups()));
            }
        }
        ExperimentResponseData experimentResponseData = (ExperimentResponseData) AbstractC20727c.m66338a(experimentData.getExperimentData(), ExperimentResponseData.class);
        if (experimentResponseData == null) {
            AbstractC20728d.m66349g("ExperimentDataEventHandler", "实验数据解析错误。\n" + c17725a.m57695b());
            return;
        }
        if (experimentData.getBetaExperimentGroups() != null || !TextUtils.equals(experimentResponseData.sign, C19089b.m61191i().m61196e().mo52702j())) {
            AbstractC20736l.m66403a(new a(experimentResponseData, experimentData));
            return;
        }
        AbstractC20728d.m66349g("ExperimentDataEventHandler", "接收到实验数据，数据未发生变化。数据签名=" + experimentResponseData.sign + ", 数据版本=" + experimentResponseData.version);
    }
}
