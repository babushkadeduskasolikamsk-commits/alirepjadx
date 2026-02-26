package p530qs;

import com.aliexpress.module.navigation.service.pojo.GameApiResult;
import com.taobao.process.interaction.utils.MonitorContants;
import p562rp.AbstractC20854a;
import ps.AbstractC20283a;

/* renamed from: qs.a */
/* loaded from: classes4.dex */
public class C20513a extends AbstractC20854a<GameApiResult> {
    public C20513a() {
        super(AbstractC20283a.f59656a);
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public boolean checkLogin() {
        return true;
    }

    /* renamed from: g */
    public void m65562g(String str) {
        putRequest("data", str);
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public boolean needToken() {
        return true;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public void setApiName(String str) {
        putRequest(MonitorContants.MonitorConstantsCallName, str);
    }
}
