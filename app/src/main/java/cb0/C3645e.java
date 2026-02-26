package cb0;

import ab0.C0172a;
import bb0.InterfaceC3342a;
import hb0.AbstractC15092a;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.ApiID;
import mtopsdk.mtop.domain.MtopResponse;
import nb0.C19421d;
import xb0.AbstractC22957a;

/* renamed from: cb0.e */
/* loaded from: classes3.dex */
public class C3645e implements InterfaceC3342a {
    @Override // bb0.InterfaceC3342a
    /* renamed from: a */
    public String mo15106a(C0172a c0172a) {
        MtopResponse mtopResponse = c0172a.f431c;
        if (mtopResponse.getResponseCode() >= 0) {
            int responseCode = mtopResponse.getResponseCode();
            if (!C19421d.m62241o().m62273y()) {
                return "CONTINUE";
            }
            if ((responseCode != 400 && responseCode != 414 && responseCode != 431 && responseCode != 500) || c0172a.f444p <= 8192) {
                return "CONTINUE";
            }
            mtopResponse.setRetCode("ANDROID_SYS_PARAM_TOO_LONG");
            mtopResponse.setRetMsg("请求参数超长");
            AbstractC15092a.m52687b(c0172a);
            return "STOP";
        }
        ApiID apiID = c0172a.f434f;
        if (apiID == null || apiID.getCall() == null || !(c0172a.f434f.getCall() instanceof AbstractC22957a) || !((AbstractC22957a) c0172a.f434f.getCall()).mo72785a(mtopResponse.getResponseCode())) {
            mtopResponse.setRetCode("ANDROID_SYS_NETWORK_ERROR");
            mtopResponse.setRetMsg("网络错误");
        } else {
            mtopResponse.setRetCode("ANDROID_SYS_NO_NETWORK");
            mtopResponse.setRetMsg("无网络");
        }
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.ErrorEnable)) {
            StringBuilder sb2 = new StringBuilder(128);
            sb2.append("api=");
            sb2.append(mtopResponse.getApi());
            sb2.append(",v=");
            sb2.append(mtopResponse.getV());
            sb2.append(",retCode =");
            sb2.append(mtopResponse.getRetCode());
            sb2.append(",responseCode =");
            sb2.append(mtopResponse.getResponseCode());
            sb2.append(",responseHeader=");
            sb2.append(mtopResponse.getHeaderFields());
            TBSdkLog.m61547e("mtopsdk.NetworkErrorAfterFilter", c0172a.f436h, sb2.toString());
        }
        AbstractC15092a.m52687b(c0172a);
        return "STOP";
    }

    @Override // bb0.InterfaceC3344c
    public String getName() {
        return "mtopsdk.NetworkErrorAfterFilter";
    }
}
