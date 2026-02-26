package gt;

import com.aliexpress.framework.manager.shipTo.C7940a;
import com.aliexpress.module.share.service.pojo.GetShortUrlResult;
import p562rp.AbstractC20854a;

/* renamed from: gt.b */
/* loaded from: classes4.dex */
public class C14955b extends AbstractC20854a<GetShortUrlResult> {
    public C14955b() {
        super(AbstractC14957d.f44190a);
        if (C7940a.f24493a.mo29931b().getCountry().getIsoCode().equals("RU")) {
            putRequest("urlType", "SNS_RU");
        } else {
            putRequest("urlType", "SNS_GLOBAL");
        }
    }

    /* renamed from: g */
    public void m52333g(String str) {
        putRequest("targetUrl", str);
    }

    /* renamed from: h */
    public void m52334h(String str) {
        putRequest("queryParameter", str);
    }

    /* renamed from: i */
    public void m52335i(String str) {
        putRequest("trafficType", str);
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public boolean needToken() {
        return true;
    }
}
