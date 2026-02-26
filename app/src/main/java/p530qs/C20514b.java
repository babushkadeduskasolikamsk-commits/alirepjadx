package p530qs;

import com.aliexpress.module.navigation.service.pojo.QrActionResult;
import p562rp.AbstractC20854a;

/* renamed from: qs.b */
/* loaded from: classes4.dex */
public class C20514b extends AbstractC20854a<QrActionResult> {
    public C20514b() {
        super("", "", "", "GET");
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public boolean checkLogin() {
        return false;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.AbstractC4077e
    public boolean isNeedSignature() {
        return false;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public boolean needToken() {
        return false;
    }
}
