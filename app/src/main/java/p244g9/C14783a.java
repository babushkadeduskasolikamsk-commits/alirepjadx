package p244g9;

import com.alibaba.fastjson.JSON;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import java.util.HashMap;
import p182e9.C14192g;
import p326j9.AbstractC17461k;
import p808z8.C23353d;

/* renamed from: g9.a */
/* loaded from: classes4.dex */
public class C14783a implements C23353d.a {

    /* renamed from: b */
    public static final C14789g f43699b = new C14789g();

    /* renamed from: a */
    public String f43700a = null;

    @Override // p808z8.C23353d.a
    /* renamed from: a */
    public void mo49524a(String str, String str2) {
        AbstractC17461k.m57049f(null, ExperimentGroupDO.COLUMN_KEY, str, "value", str2);
        if (str2 != null && !str2.equalsIgnoreCase(this.f43700a)) {
            HashMap map = new HashMap();
            map.put("value", str2);
            map.put("arrival_time", Long.valueOf(System.currentTimeMillis() / 1000));
            map.put("app_start_time", Long.valueOf(C14192g.m50190a().m50191b()));
            f43699b.onEvent(C14788f.m51964a(C14788f.f43723m, JSON.toJSONString(map), Double.valueOf(1.0d)));
            AbstractC17461k.m57049f(null, "json", JSON.toJSONString(map));
        }
        this.f43700a = str2;
    }

    /* renamed from: b */
    public void m51948b() {
        C23353d.m73898h().m73905k("test_config_arrival_rate", this);
    }
}
