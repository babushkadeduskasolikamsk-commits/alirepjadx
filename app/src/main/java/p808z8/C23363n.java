package p808z8;

import android.text.TextUtils;
import com.alibaba.analytics.core.model.LogField;
import com.p129ut.device.UTDevice;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;
import p326j9.AbstractC17461k;
import p326j9.AbstractC17472v;
import p773y8.C23156d;

/* renamed from: z8.n */
/* loaded from: classes4.dex */
public class C23363n extends AbstractC23361l {

    /* renamed from: e */
    public static C23363n f69558e;

    /* renamed from: a */
    public Map f69559a = new HashMap();

    /* renamed from: b */
    public int f69560b = 10;

    /* renamed from: c */
    public int f69561c = 0;

    /* renamed from: d */
    public int f69562d = -1;

    /* renamed from: z8.n$a */
    public static class a {

        /* renamed from: a */
        public Map f69563a = new HashMap();

        /* renamed from: b */
        public Map f69564b = new HashMap();

        /* renamed from: c */
        public int f69565c = 0;

        /* renamed from: c */
        public static a m73961c(String str) {
            try {
                a aVar = new a();
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("tp")) {
                    aVar.f69565c = C23363n.m73953e(jSONObject.optString("tp"));
                }
                if (jSONObject.has("pg")) {
                    HashMap map = new HashMap();
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("pg");
                    if (jSONObjectOptJSONObject != null) {
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            map.put(next, jSONObjectOptJSONObject.optString(next));
                        }
                    }
                    aVar.f69563a = map;
                }
                if (jSONObject.has("arg1")) {
                    HashMap map2 = new HashMap();
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("arg1");
                    if (jSONObjectOptJSONObject2 != null) {
                        Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                        while (itKeys2.hasNext()) {
                            String next2 = itKeys2.next();
                            map2.put(next2, jSONObjectOptJSONObject2.optString(next2));
                        }
                    }
                    aVar.f69564b = map2;
                }
                return aVar;
            } catch (Exception e11) {
                e11.printStackTrace();
                return null;
            }
        }

        /* renamed from: a */
        public int m73962a(String str, String str2) {
            String strM73963b;
            String strM73963b2;
            return (AbstractC17472v.m57098f(str) || (strM73963b2 = m73963b(this.f69563a, str)) == null) ? (AbstractC17472v.m57098f(str2) || (strM73963b = m73963b(this.f69564b, str2)) == null) ? this.f69565c : C23363n.m73953e(strM73963b) : C23363n.m73953e(strM73963b2);
        }

        /* renamed from: b */
        public final String m73963b(Map map, String str) {
            if (str == null) {
                return null;
            }
            for (String str2 : map.keySet()) {
                if (str2.startsWith("%") && str2.endsWith("%")) {
                    if (str.contains(str2.substring(1, str2.length() - 1))) {
                        return (String) map.get(str2);
                    }
                } else if (str.equals(str2)) {
                    return (String) map.get(str2);
                }
            }
            return null;
        }
    }

    /* renamed from: e */
    public static int m73953e(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception e11) {
            AbstractC17461k.m57049f("", e11);
            return 0;
        }
    }

    /* renamed from: g */
    public static C23363n m73954g() {
        if (f69558e == null) {
            f69558e = new C23363n();
        }
        return f69558e;
    }

    @Override // p808z8.AbstractC23361l
    /* renamed from: a */
    public String[] mo64479a() {
        return new String[]{"ut_realtime"};
    }

    @Override // p808z8.AbstractC23361l
    /* renamed from: b */
    public void mo64480b(String str) {
        super.mo64480b(str);
    }

    @Override // p808z8.AbstractC23361l
    /* renamed from: c */
    public synchronized void mo64481c(String str, Map map) {
        try {
            AbstractC17461k.m57049f("", "aGroupname", str, "aConfContent", map);
            m73960l();
            for (String str2 : map.keySet()) {
                String str3 = (String) map.get(str2);
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                    if (str2.equals("time")) {
                        int iM73953e = m73953e(str3);
                        if (iM73953e >= 3 && iM73953e <= 20) {
                            this.f69560b = iM73953e;
                        }
                    } else if (str2.equals("sample")) {
                        int iM73953e2 = m73953e(str3);
                        if (iM73953e2 >= 0 && iM73953e2 <= 10000) {
                            this.f69561c = iM73953e2;
                        }
                    } else {
                        a aVarM73961c = a.m73961c(str3);
                        if (aVarM73961c != null) {
                            this.f69559a.put(str2, aVarM73961c);
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: f */
    public int m73955f() {
        return this.f69560b;
    }

    /* renamed from: h */
    public final int m73956h(String str, String str2, String str3) {
        a aVar;
        if (TextUtils.isEmpty(str) || !this.f69559a.containsKey(str) || (aVar = (a) this.f69559a.get(str)) == null) {
            return 0;
        }
        if (!TextUtils.isEmpty(str2) || !TextUtils.isEmpty(str3)) {
            return aVar.m73962a(str2, str3);
        }
        return 0;
    }

    /* renamed from: i */
    public synchronized int m73957i(Map map) {
        String str;
        String str2;
        LogField logField;
        try {
            LogField logField2 = LogField.EVENTID;
            str = map.containsKey(logField2.toString()) ? (String) map.get(logField2.toString()) : "";
            LogField logField3 = LogField.PAGE;
            str2 = map.containsKey(logField3.toString()) ? (String) map.get(logField3.toString()) : null;
            logField = LogField.ARG1;
        } catch (Throwable th2) {
            throw th2;
        }
        return m73956h(str, str2, map.containsKey(logField.toString()) ? (String) map.get(logField.toString()) : null);
    }

    /* renamed from: j */
    public boolean m73958j() {
        return C23156d.m73331o().m73343M() || C23156d.m73331o().m73340I() || C23156d.m73331o().m73336E();
    }

    /* renamed from: k */
    public boolean m73959k() {
        if (m73958j()) {
            return false;
        }
        if (C23156d.m73331o().m73379n()) {
            return true;
        }
        if (this.f69562d == -1) {
            String utdid = UTDevice.getUtdid(C23156d.m73331o().m73373k());
            if (utdid == null || utdid.equals("ffffffffffffffffffffffff")) {
                return false;
            }
            this.f69562d = Math.abs(AbstractC17472v.m57096d(utdid));
        }
        AbstractC17461k.m57049f("", "hashcode", Integer.valueOf(this.f69562d), "sample", Integer.valueOf(this.f69561c));
        return this.f69562d % 10000 < this.f69561c;
    }

    /* renamed from: l */
    public void m73960l() {
        this.f69559a.clear();
        this.f69560b = 10;
        this.f69561c = 0;
    }
}
