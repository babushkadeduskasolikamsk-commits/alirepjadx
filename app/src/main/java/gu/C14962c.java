package gu;

import android.text.TextUtils;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import java.util.HashMap;
import java.util.Map;
import p035b7.C3317h;
import p138cq.AbstractC13830a;

/* renamed from: gu.c */
/* loaded from: classes4.dex */
public class C14962c extends AbstractC13830a {

    /* renamed from: b */
    private boolean f44222b;

    /* renamed from: c */
    private String f44223c;

    /* renamed from: d */
    private String f44224d;

    public C14962c(String str, String str2, String str3, boolean z11, boolean z12, Map<String, String> map) {
        super(str, str2, str3, z11, map);
        this.f44223c = null;
        this.f44224d = null;
        this.f44222b = z12;
    }

    /* renamed from: g */
    public void m52358g(String str) {
        this.f44223c = str;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public String getCombineRequestKey() {
        if (TextUtils.isEmpty(this.f44223c)) {
            return super.getCombineRequestKey();
        }
        HashMap map = new HashMap();
        map.put(ExperimentGroupDO.COLUMN_KEY, this.f44223c);
        return getCombineRequestKey(map);
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public Class<String> getEntityClass() {
        return String.class;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.AbstractC4077e
    public C3317h getExtraHeaders() {
        return !TextUtils.isEmpty(this.f44224d) ? C3317h.m15027e("User-Agent", this.f44224d) : super.getExtraHeaders();
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene, com.alibaba.aliexpress.gundam.ocean.netscene.AbstractC4077e
    public boolean isNeedAddMteeHeader() {
        return this.f44222b;
    }
}
