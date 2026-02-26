package et;

import java.util.HashMap;
import java.util.List;
import p226ft.C14538a;
import p226ft.C14539b;
import p226ft.C14540c;
import p226ft.C14541d;
import p226ft.C14542e;
import p226ft.C14543f;
import p226ft.C14544g;
import p226ft.C14545h;
import p226ft.C14546i;
import p342jt.C17537a;
import p342jt.C17541e;
import st.C21594b;

/* renamed from: et.c */
/* loaded from: classes4.dex */
public class C14293c extends AbstractC14292b {

    /* renamed from: a */
    public static HashMap f42217a;

    static {
        HashMap map = new HashMap();
        f42217a = map;
        map.put("RU", new C14544g());
        f42217a.put("ES", new C14539b());
        f42217a.put("KR", new C14542e());
        f42217a.put("US", new C14546i());
        f42217a.put("IT", new C14541d());
        f42217a.put("TR", new C14545h());
        f42217a.put("PL", new C14543f());
        f42217a.put("FR", new C14540c());
        f42217a.put("OTHER", new C14538a());
    }

    /* renamed from: a */
    public AbstractC14291a m50439a(String str) {
        AbstractC14291a c17537a;
        C21594b c21594b = C21594b.f63954a;
        if (c21594b.m69264b() || c21594b.m69265c()) {
            List listM57289b = C17541e.f50671a.m57289b();
            c17537a = !listM57289b.isEmpty() ? new C17537a(listM57289b) : (AbstractC14291a) f42217a.get(str);
        } else {
            c17537a = (AbstractC14291a) f42217a.get(str);
        }
        return c17537a == null ? (AbstractC14291a) f42217a.get("OTHER") : c17537a;
    }
}
