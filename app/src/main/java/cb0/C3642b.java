package cb0;

import ab0.C0172a;
import bb0.InterfaceC3342a;
import hb0.AbstractC15092a;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.domain.ResponseSource;

/* renamed from: cb0.b */
/* loaded from: classes3.dex */
public class C3642b implements InterfaceC3342a {
    @Override // bb0.InterfaceC3342a
    /* renamed from: a */
    public String mo15106a(C0172a c0172a) {
        ResponseSource responseSource;
        MtopResponse mtopResponse;
        MtopResponse mtopResponse2 = c0172a.f431c;
        if (304 == mtopResponse2.getResponseCode() && (responseSource = c0172a.f438j) != null && (mtopResponse = responseSource.cacheResponse) != null) {
            c0172a.f431c = mtopResponse;
            AbstractC15092a.m52687b(c0172a);
            return "STOP";
        }
        if (mtopResponse2.getBytedata() != null) {
            AbstractC15092a.m52688c(mtopResponse2);
            return "CONTINUE";
        }
        mtopResponse2.setRetCode("ANDROID_SYS_JSONDATA_BLANK");
        mtopResponse2.setRetMsg("返回JSONDATA为空");
        AbstractC15092a.m52687b(c0172a);
        return "STOP";
    }

    @Override // bb0.InterfaceC3344c
    public String getName() {
        return "mtopsdk.BusinessErrorAfterFilter";
    }
}
