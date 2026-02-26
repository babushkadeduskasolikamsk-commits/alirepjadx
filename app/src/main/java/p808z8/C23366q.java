package p808z8;

import android.net.Uri;
import com.alibaba.analytics.AnalyticsMgr;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p326j9.AbstractC17461k;
import p326j9.AbstractC17472v;
import p773y8.C23153a;

/* renamed from: z8.q */
/* loaded from: classes.dex */
public class C23366q {

    /* renamed from: e */
    public static C23366q f69577e;

    /* renamed from: a */
    public String[] f69578a = {"B01N16"};

    /* renamed from: b */
    public List f69579b = new LinkedList();

    /* renamed from: c */
    public Map f69580c = new HashMap();

    /* renamed from: d */
    public String f69581d = null;

    /* renamed from: e */
    public static synchronized C23366q m73978e() {
        try {
            if (f69577e == null) {
                f69577e = new C23366q();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f69577e;
    }

    /* renamed from: a */
    public final String m73979a(String str, Uri uri, Map map) {
        String str2;
        if (AbstractC17472v.m57098f(str)) {
            return null;
        }
        if (str.startsWith("${url|") && str.length() > 7) {
            String strSubstring = str.substring(6, str.length() - 1);
            if (!AbstractC17472v.m57098f(strSubstring) && uri != null) {
                return uri.getQueryParameter(strSubstring);
            }
        } else if (str.startsWith("${ut|") && str.length() > 6) {
            String strSubstring2 = str.substring(5, str.length() - 1);
            if (!AbstractC17472v.m57098f(strSubstring2) && map != null) {
                return (String) map.get(strSubstring2);
            }
        } else {
            if (!str.startsWith("${") || str.length() <= 3) {
                return str;
            }
            String strSubstring3 = str.substring(2, str.length() - 1);
            if (!AbstractC17472v.m57098f(strSubstring3)) {
                if (map != null && (str2 = (String) map.get(strSubstring3)) != null) {
                    return str2;
                }
                if (uri != null) {
                    return uri.getQueryParameter(strSubstring3);
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    public final void m73980b(String str, String str2) throws JSONException {
        AbstractC17461k.m57049f("UTMCTPKBiz", "", "pConfName", str, "pConfContent", str2);
        if (AbstractC17472v.m57098f(str2)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str2);
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("kn") && !jSONObjectOptJSONObject.isNull("kn")) {
                    String string = jSONObjectOptJSONObject.getString("kn");
                    if (!"a".equals(string)) {
                        C23367r c23367r = new C23367r();
                        String strOptString = jSONObjectOptJSONObject.optString(MtopJSBridge.MtopJSParam.f38572V);
                        if (AbstractC17472v.m57098f(strOptString)) {
                            strOptString = "${" + string + "}";
                        }
                        String strOptString2 = jSONObjectOptJSONObject.optString("ty", "far");
                        c23367r.m73988d(string);
                        c23367r.m73989e(strOptString);
                        c23367r.m73990f(strOptString2);
                        this.f69579b.add(c23367r);
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    public synchronized void m73981c(String str, String str2) {
        try {
            if (!AbstractC17472v.m57098f(str)) {
                if (str2 == null) {
                    this.f69580c.remove(str);
                } else {
                    this.f69580c.put(str, str2);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: d */
    public synchronized void m73982d(C23367r c23367r) {
        if (c23367r != null) {
            this.f69579b.add(c23367r);
        }
    }

    /* renamed from: f */
    public synchronized String m73983f(Uri uri, Map map) {
        String strM17761E;
        try {
            String strM73931c = C23356g.m73929d().m73931c("tpk_md5");
            AbstractC17461k.m57049f("UTTPKBiz", "tpk_md5", strM73931c);
            if (strM73931c != null && !strM73931c.equals(this.f69581d) && (strM17761E = AnalyticsMgr.m17761E("tpk_string")) != null) {
                m73980b(null, strM17761E);
                this.f69581d = "" + strM17761E.hashCode();
            }
            for (C23367r c23367r : this.f69579b) {
                String strM73985a = c23367r.m73985a();
                String strM73987c = c23367r.m73987c();
                String strM73986b = c23367r.m73986b();
                if (AbstractC17472v.m57098f(strM73985a)) {
                    return null;
                }
                if (AbstractC17472v.m57098f((String) this.f69580c.get(strM73985a))) {
                    String strM73979a = m73979a(strM73986b, uri, map);
                    if (!AbstractC17472v.m57098f(strM73979a)) {
                        this.f69580c.put(strM73985a, strM73979a);
                    }
                } else if (!"far".equals(strM73987c)) {
                    String strM73979a2 = m73979a(strM73986b, uri, map);
                    if (!AbstractC17472v.m57098f(strM73979a2)) {
                        this.f69580c.put(strM73985a, strM73979a2);
                    }
                }
            }
            if (!this.f69580c.containsKey("ttid") && !AbstractC17472v.m57098f(C23153a.m73312c().m73315d())) {
                this.f69580c.put("ttid", C23153a.m73312c().m73315d());
            }
            if (this.f69580c.size() <= 0) {
                return null;
            }
            return "{" + AbstractC17472v.m57093a(this.f69580c) + "}";
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: g */
    public synchronized void m73984g() {
        this.f69580c.clear();
    }
}
