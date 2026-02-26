package p138cq;

import java.util.Map;
import p562rp.AbstractC20854a;

/* renamed from: cq.a */
/* loaded from: classes4.dex */
public abstract class AbstractC13830a extends AbstractC20854a<String> {

    /* renamed from: a */
    private boolean f41132a;

    public AbstractC13830a(String str, String str2, String str3, boolean z11, Map<String, String> map) {
        super(str, str, str2, str3);
        this.f41132a = true;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                putRequest(entry.getKey(), entry.getValue());
            }
        }
        this.f41132a = z11;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public boolean checkLogin() {
        return this.f41132a;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public boolean isMock() {
        return false;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public boolean needToken() {
        return true;
    }
}
