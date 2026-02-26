package p626tq;

import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import p562rp.AbstractC20854a;
import p608sq.AbstractC21586a;

/* renamed from: tq.a */
/* loaded from: classes.dex */
public class C21917a extends AbstractC20854a<String> {
    public C21917a() {
        super(AbstractC21586a.f63947i);
    }

    /* renamed from: g */
    public void m69974g(String str) {
        putRequest("currency", str);
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public Class<?> getResultType() {
        return String.class;
    }

    /* renamed from: h */
    public void m69975h(String str) {
        putRequest(CommonUrlParts.LOCALE, str);
    }

    /* renamed from: i */
    public void m69976i(String str) {
        putRequest("region", str);
    }
}
