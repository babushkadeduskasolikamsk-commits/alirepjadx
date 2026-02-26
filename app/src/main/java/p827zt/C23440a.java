package p827zt;

import com.aliexpress.module.webview.service.pojo.SubscribeQueryResult;
import p562rp.AbstractC20854a;
import yt.AbstractC23260a;

/* renamed from: zt.a */
/* loaded from: classes4.dex */
public class C23440a extends AbstractC20854a<SubscribeQueryResult> {
    public C23440a() {
        super(AbstractC23260a.f69269b);
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public boolean checkLogin() {
        return true;
    }

    /* renamed from: g */
    public void m74190g(String str) {
        putRequest("type", str);
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public boolean needToken() {
        return true;
    }
}
