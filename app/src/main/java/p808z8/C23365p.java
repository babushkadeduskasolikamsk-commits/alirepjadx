package p808z8;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: z8.p */
/* loaded from: classes4.dex */
public class C23365p extends AbstractC23361l {

    /* renamed from: b */
    public static C23365p f69573b;

    /* renamed from: a */
    public Map f69574a = new HashMap();

    /* renamed from: z8.p$a */
    public static class a {

        /* renamed from: a */
        public Map f69575a = new HashMap();

        /* renamed from: b */
        public String f69576b = null;

        /* renamed from: a */
        public static a m73977a(String str) {
            try {
                a aVar = new a();
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("stm")) {
                    aVar.f69576b = jSONObject.optString("stm");
                }
                if (jSONObject.has("arg1")) {
                    HashMap map = new HashMap();
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("arg1");
                    if (jSONObjectOptJSONObject != null) {
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            map.put(next, jSONObjectOptJSONObject.optString(next));
                        }
                    }
                    aVar.f69575a = map;
                }
                return aVar;
            } catch (Exception e11) {
                e11.printStackTrace();
                return null;
            }
        }
    }

    /* renamed from: d */
    public static C23365p m73976d() {
        if (f69573b == null) {
            f69573b = new C23365p();
        }
        return f69573b;
    }

    @Override // p808z8.AbstractC23361l
    /* renamed from: a */
    public String[] mo64479a() {
        return new String[]{"ut_stream"};
    }

    @Override // p808z8.AbstractC23361l
    /* renamed from: b */
    public void mo64480b(String str) {
        super.mo64480b(str);
    }

    @Override // p808z8.AbstractC23361l
    /* renamed from: c */
    public synchronized void mo64481c(String str, Map map) {
        a aVarM73977a;
        this.f69574a.clear();
        for (String str2 : map.keySet()) {
            String str3 = (String) map.get(str2);
            if (str3 != null && (aVarM73977a = a.m73977a(str3)) != null) {
                this.f69574a.put(str2, aVarM73977a);
            }
        }
    }
}
