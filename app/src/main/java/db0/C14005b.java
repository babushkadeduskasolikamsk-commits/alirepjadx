package db0;

import ab0.C0172a;
import bb0.InterfaceC3343b;
import hb0.AbstractC15092a;
import java.util.HashMap;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.ApiID;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.util.C19231e;
import pb0.C20127a;
import vb0.AbstractC22480c;
import xb0.InterfaceC22958b;

/* renamed from: db0.b */
/* loaded from: classes3.dex */
public class C14005b implements InterfaceC3343b {
    @Override // bb0.InterfaceC3343b
    /* renamed from: b */
    public String mo15107b(C0172a c0172a) {
        try {
            if (AbstractC22480c.m71760c() != null) {
                HashMap map = new HashMap();
                map.put("key_data_request", c0172a.f430b.getRequestLog());
                map.put("key_data_seq", c0172a.f436h);
                AbstractC22480c.m71760c().mo71755a("TYPE_REQUEST", map);
            }
            C19231e c19231e = c0172a.f435g;
            c19231e.f56187F = c19231e.m61695j();
            InterfaceC22958b.a aVar = c0172a.f429a.m61607h().f56973J;
            if (aVar != null) {
                InterfaceC22958b interfaceC22958bMo72784a = aVar.mo72784a(c0172a.f439k);
                interfaceC22958bMo72784a.mo72783c(new C20127a(c0172a));
                ApiID apiID = c0172a.f434f;
                if (apiID == null) {
                    return "CONTINUE";
                }
                apiID.setCall(interfaceC22958bMo72784a);
                return "CONTINUE";
            }
            TBSdkLog.m61547e("mtopsdk.ExecuteCallBeforeFilter", c0172a.f436h, "call Factory of mtopInstance is null.instanceId=" + c0172a.f429a.m61606g());
            MtopResponse mtopResponse = new MtopResponse("ANDROID_SYS_MTOP_MISS_CALL_FACTORY", "Mtop实例没有设置Call Factory");
            mtopResponse.setApi(c0172a.f430b.getApiName());
            mtopResponse.setV(c0172a.f430b.getVersion());
            c0172a.f431c = mtopResponse;
            AbstractC15092a.m52687b(c0172a);
            return "STOP";
        } catch (Exception e11) {
            TBSdkLog.m61548f("mtopsdk.ExecuteCallBeforeFilter", c0172a.f436h, "invoke call.enqueue of mtopInstance error,apiKey=" + c0172a.f430b.getKey(), e11);
            return "STOP";
        }
    }

    @Override // bb0.InterfaceC3344c
    public String getName() {
        return "mtopsdk.ExecuteCallBeforeFilter";
    }
}
