package gt;

import com.aliexpress.module.share.service.pojo.GetAECodeResult;
import p562rp.AbstractC20854a;

/* renamed from: gt.a */
/* loaded from: classes4.dex */
public class C14954a extends AbstractC20854a<GetAECodeResult> {
    public C14954a() {
        super(AbstractC14957d.f44191b);
    }

    /* renamed from: g */
    public void m52330g(String str) {
        putRequest("landingPage", str);
    }

    /* renamed from: h */
    public void m52331h(String str) {
        putRequest("queryParameter", str);
    }

    /* renamed from: i */
    public void m52332i(String str) {
        putRequest("trafficType", str);
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public boolean needToken() {
        return true;
    }
}
