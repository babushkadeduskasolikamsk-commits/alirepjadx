package p530qs;

import p562rp.AbstractC20854a;
import ps.AbstractC20283a;

/* renamed from: qs.c */
/* loaded from: classes4.dex */
public class C20515c extends AbstractC20854a<String> {
    public C20515c() {
        super(AbstractC20283a.f59657b);
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public boolean checkLogin() {
        return false;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene, com.alibaba.aliexpress.gundam.ocean.netscene.AbstractC4077e
    public boolean isNeedAddMteeHeader() {
        return true;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public boolean needToken() {
        return true;
    }
}
