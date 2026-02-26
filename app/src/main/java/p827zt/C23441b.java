package p827zt;

import com.aliexpress.module.webview.service.pojo.SubscribeUpdateResult;
import p562rp.AbstractC20854a;
import yt.AbstractC23260a;

/* renamed from: zt.b */
/* loaded from: classes4.dex */
public class C23441b extends AbstractC20854a<SubscribeUpdateResult> {
    public C23441b() {
        super(AbstractC23260a.f69268a);
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public boolean checkLogin() {
        return true;
    }

    /* renamed from: g */
    public void m74191g(boolean z11) {
        if (z11) {
            putRequest("action", "1");
        } else {
            putRequest("action", "0");
        }
    }

    /* renamed from: h */
    public void m74192h(String str) {
        putRequest("type", str);
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public boolean needToken() {
        return true;
    }
}
