package p530qs;

import p562rp.AbstractC20854a;
import ps.AbstractC20283a;

/* renamed from: qs.e */
/* loaded from: classes4.dex */
public class C20517e extends AbstractC20854a<String> {
    public C20517e() {
        super(AbstractC20283a.f59659d);
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public boolean checkLogin() {
        return true;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public Class<String> getResultType() {
        return String.class;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public boolean needToken() {
        return true;
    }
}
