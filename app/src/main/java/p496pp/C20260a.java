package p496pp;

import com.aliexpress.common.api.pojo.TraceRouteReportResult;
import p468op.AbstractC19842a;
import p562rp.AbstractC20854a;

/* renamed from: pp.a */
/* loaded from: classes4.dex */
public class C20260a extends AbstractC20854a<TraceRouteReportResult> {
    public C20260a(String str) {
        super(AbstractC19842a.f58579a);
        putRequest("records", str);
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public boolean checkLogin() {
        return false;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public boolean needToken() {
        return true;
    }
}
