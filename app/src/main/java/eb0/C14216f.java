package eb0;

import ab0.C0172a;
import bb0.InterfaceC3342a;
import bb0.InterfaceC3343b;
import hb0.AbstractC15092a;
import ib0.AbstractC15352c;
import mtopsdk.common.util.AbstractC19213c;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import nb0.AbstractC19420c;
import ya0.AbstractC23171c;

/* renamed from: eb0.f */
/* loaded from: classes3.dex */
public class C14216f implements InterfaceC3343b, InterfaceC3342a {
    @Override // bb0.InterfaceC3342a
    /* renamed from: a */
    public String mo15106a(C0172a c0172a) {
        MtopResponse mtopResponse = c0172a.f431c;
        if (420 != mtopResponse.getResponseCode()) {
            return "CONTINUE";
        }
        String key = c0172a.f430b.getKey();
        AbstractC15352c.m53403b(key, AbstractC19420c.m62239a(), 0L);
        AbstractC15092a.m52688c(mtopResponse);
        if (AbstractC23171c.m73456c(mtopResponse.getRetCode())) {
            c0172a.f431c.setRetCode("ANDROID_SYS_API_FLOW_LIMIT_LOCKED");
            c0172a.f431c.setRetMsg("哎哟喂,被挤爆啦,请稍后重试(420)");
        }
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.WarnEnable)) {
            TBSdkLog.m61560r("mtopsdk.FlowLimitDuplexFilter", c0172a.f436h, "[doAfter] execute FlowLimitDuplexFilter apiKey=" + key + " ,retCode=" + mtopResponse.getRetCode());
        }
        AbstractC15092a.m52687b(c0172a);
        return "STOP";
    }

    @Override // bb0.InterfaceC3343b
    /* renamed from: b */
    public String mo15107b(C0172a c0172a) {
        MtopNetworkProp mtopNetworkProp = c0172a.f432d;
        if (mtopNetworkProp != null && mtopNetworkProp.priorityFlag) {
            return "CONTINUE";
        }
        MtopRequest mtopRequest = c0172a.f430b;
        String key = mtopRequest.getKey();
        if (AbstractC19213c.f56052c.contains(key) || !AbstractC15352c.m53402a(key, AbstractC19420c.m62239a())) {
            return "CONTINUE";
        }
        c0172a.f431c = new MtopResponse(mtopRequest.getApiName(), mtopRequest.getVersion(), "ANDROID_SYS_API_FLOW_LIMIT_LOCKED", "哎哟喂,被挤爆啦,请稍后重试(420)");
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.WarnEnable)) {
            TBSdkLog.m61560r("mtopsdk.FlowLimitDuplexFilter", c0172a.f436h, "[doBefore] execute FlowLimitDuplexFilter apiKey=" + key);
        }
        AbstractC15092a.m52687b(c0172a);
        return "STOP";
    }

    @Override // bb0.InterfaceC3344c
    public String getName() {
        return "mtopsdk.FlowLimitDuplexFilter";
    }
}
