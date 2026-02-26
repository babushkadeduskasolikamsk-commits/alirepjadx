package db0;

import ab0.C0172a;
import bb0.InterfaceC3343b;
import hb0.AbstractC15092a;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.domain.ProtocolEnum;
import nb0.C19421d;
import ya0.AbstractC23171c;

/* renamed from: db0.a */
/* loaded from: classes3.dex */
public class C14004a implements InterfaceC3343b {
    @Override // bb0.InterfaceC3343b
    /* renamed from: b */
    public String mo15107b(C0172a c0172a) {
        return m49574c(c0172a) ? "CONTINUE" : "STOP";
    }

    /* renamed from: c */
    public final boolean m49574c(C0172a c0172a) {
        MtopResponse mtopResponse;
        String str;
        MtopRequest mtopRequest = c0172a.f430b;
        MtopNetworkProp mtopNetworkProp = c0172a.f432d;
        String str2 = c0172a.f436h;
        if (mtopRequest == null) {
            str = "mtopRequest is invalid.mtopRequest=null";
            mtopResponse = new MtopResponse("ANDROID_SYS_MTOPCONTEXT_INIT_ERROR", "mtopRequest is invalid.mtopRequest=null");
        } else if (!mtopRequest.isLegalRequest()) {
            str = "mtopRequest is invalid. " + mtopRequest.toString();
            mtopResponse = new MtopResponse(mtopRequest.getApiName(), mtopRequest.getVersion(), "ANDROID_SYS_MTOPCONTEXT_INIT_ERROR", str);
        } else if (mtopNetworkProp == null) {
            mtopResponse = new MtopResponse(mtopRequest.getApiName(), mtopRequest.getVersion(), "ANDROID_SYS_MTOPCONTEXT_INIT_ERROR", "MtopNetworkProp is invalid.property=null");
            str = "MtopNetworkProp is invalid.property=null";
        } else {
            mtopResponse = null;
            str = null;
        }
        c0172a.f431c = mtopResponse;
        if (AbstractC23171c.m73458e(str) && TBSdkLog.m61552j(TBSdkLog.LogEnable.ErrorEnable)) {
            TBSdkLog.m61547e("mtopsdk.CheckRequestParamBeforeFilter", str2, "[checkRequiredParam]" + str);
        }
        if (mtopRequest != null && TBSdkLog.m61552j(TBSdkLog.LogEnable.DebugEnable)) {
            TBSdkLog.m61545c("mtopsdk.CheckRequestParamBeforeFilter", str2, "[checkRequiredParam]" + mtopRequest.toString());
        }
        AbstractC15092a.m52687b(c0172a);
        if (!C19421d.m62241o().m62245D()) {
            TBSdkLog.m61560r("mtopsdk.CheckRequestParamBeforeFilter", str2, "[checkRequiredParam]MTOP SSL switch is false");
            c0172a.f432d.protocol = ProtocolEnum.HTTP;
        }
        return mtopResponse == null;
    }

    @Override // bb0.InterfaceC3344c
    public String getName() {
        return "mtopsdk.CheckRequestParamBeforeFilter";
    }
}
