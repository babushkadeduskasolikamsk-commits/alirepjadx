package p808z8;

import java.util.Map;
import p773y8.C23156d;

/* renamed from: z8.f */
/* loaded from: classes4.dex */
public class C23355f extends AbstractC23361l {
    @Override // p808z8.AbstractC23361l
    /* renamed from: a */
    public String[] mo64479a() {
        return new String[]{"ut_bussiness"};
    }

    @Override // p808z8.AbstractC23361l
    /* renamed from: b */
    public void mo64480b(String str) {
        super.mo64480b(str);
    }

    @Override // p808z8.AbstractC23361l
    /* renamed from: c */
    public void mo64481c(String str, Map map) {
        String str2;
        if (!map.containsKey("tpk") || (str2 = (String) map.get("tpk")) == null) {
            return;
        }
        C23156d.m73331o().m73359c0(str2);
        AbstractC23357h.m73935b("tpk_md5", C23156d.m73331o().m73396z());
    }
}
