package gt;

import com.aliexpress.module.share.service.pojo.ShareIconResult;
import p562rp.AbstractC20854a;

/* renamed from: gt.c */
/* loaded from: classes4.dex */
public class C14956c extends AbstractC20854a<ShareIconResult> {
    public C14956c() {
        super(AbstractC14957d.f44192c);
    }

    /* renamed from: g */
    public void m52336g(String str) {
        putRequest("biz", str);
    }

    /* renamed from: h */
    public void m52337h(String str) {
        putRequest("sellerId", str);
    }

    /* renamed from: i */
    public void m52338i(String str) {
        putRequest("spreadType", str);
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public boolean needToken() {
        return true;
    }
}
