package p808z8;

import com.alibaba.analytics.core.model.LogField;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import org.json.JSONObject;
import p326j9.AbstractC17461k;
import p773y8.C23156d;

/* renamed from: z8.o */
/* loaded from: classes4.dex */
public class C23364o extends AbstractC23361l {

    /* renamed from: b */
    public static C23364o f69566b;

    /* renamed from: a */
    public Map f69567a = new HashMap();

    /* renamed from: z8.o$b */
    public static class b {

        /* renamed from: c */
        public static final Random f69568c = new Random();

        /* renamed from: a */
        public int f69569a = 0;

        /* renamed from: b */
        public Map f69570b = new HashMap();

        /* renamed from: d */
        public static b m73968d(String str) {
            try {
                b bVar = new b();
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has(IWaStat.KEY_CHECK_PARAM)) {
                    bVar.f69569a = jSONObject.optInt(IWaStat.KEY_CHECK_PARAM);
                }
                if (jSONObject.has("arg1")) {
                    HashMap map = new HashMap();
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("arg1");
                    if (jSONObjectOptJSONObject != null) {
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            map.put(next, Integer.valueOf(Integer.parseInt(jSONObjectOptJSONObject.optString(next))));
                        }
                    }
                    bVar.f69570b = map;
                }
                return bVar;
            } catch (Exception e11) {
                e11.printStackTrace();
                return null;
            }
        }

        /* renamed from: a */
        public final boolean m73969a(String str) {
            if (str != null) {
                try {
                    for (String str2 : this.f69570b.keySet()) {
                        if (str2.startsWith("%") && str2.endsWith("%")) {
                            if (str.contains(str2.substring(1, str2.length() - 1))) {
                                return m73970b(((Integer) this.f69570b.get(str2)).intValue());
                            }
                        } else if (str.equals(str2)) {
                            return m73970b(((Integer) this.f69570b.get(str2)).intValue());
                        }
                    }
                } catch (Throwable unused) {
                }
            }
            return m73970b(this.f69569a);
        }

        /* renamed from: b */
        public final boolean m73970b(int i11) {
            return i11 != 0 && f69568c.nextInt(10000) < i11;
        }

        /* renamed from: c */
        public boolean m73971c(String str) {
            return m73969a(str);
        }
    }

    /* renamed from: z8.o$c */
    public static class c {

        /* renamed from: a */
        public boolean f69571a;

        /* renamed from: b */
        public boolean f69572b;

        public c() {
            this.f69571a = false;
            this.f69572b = false;
        }

        /* renamed from: a */
        public boolean m73972a() {
            return this.f69571a;
        }

        /* renamed from: b */
        public boolean m73973b() {
            return this.f69572b;
        }

        /* renamed from: c */
        public void m73974c(boolean z11) {
            this.f69572b = z11;
        }

        /* renamed from: d */
        public void m73975d(boolean z11) {
            this.f69571a = z11;
        }
    }

    /* renamed from: e */
    public static C23364o m73964e() {
        if (f69566b == null) {
            f69566b = new C23364o();
        }
        return f69566b;
    }

    @Override // p808z8.AbstractC23361l
    /* renamed from: a */
    public String[] mo64479a() {
        return new String[]{"ut_sample"};
    }

    @Override // p808z8.AbstractC23361l
    /* renamed from: b */
    public void mo64480b(String str) {
        super.mo64480b(str);
    }

    @Override // p808z8.AbstractC23361l
    /* renamed from: c */
    public synchronized void mo64481c(String str, Map map) {
        b bVarM73968d;
        this.f69567a.clear();
        for (String str2 : map.keySet()) {
            String str3 = (String) map.get(str2);
            if (str3 != null && (bVarM73968d = b.m73968d(str3)) != null) {
                this.f69567a.put(str2, bVarM73968d);
            }
        }
    }

    /* renamed from: d */
    public final c m73965d(int i11, String str) {
        String strValueOf = String.valueOf(i11);
        c cVar = new c();
        if (!this.f69567a.containsKey(strValueOf)) {
            cVar.m73975d(false);
            return cVar;
        }
        b bVar = (b) this.f69567a.get(strValueOf);
        cVar.m73974c(true);
        cVar.m73975d(bVar.m73971c(str));
        return cVar;
    }

    /* renamed from: f */
    public synchronized boolean m73966f(int i11, String str) {
        if (C23156d.m73331o().m73379n()) {
            return true;
        }
        if (this.f69567a.size() == 0) {
            return true;
        }
        c cVarM73965d = m73965d(i11, str);
        if (cVarM73965d.m73972a()) {
            return true;
        }
        if (cVarM73965d.m73973b()) {
            return false;
        }
        c cVarM73965d2 = m73965d(i11 - (i11 % 10), str);
        if (cVarM73965d2.m73972a()) {
            return true;
        }
        if (cVarM73965d2.m73973b()) {
            return false;
        }
        c cVarM73965d3 = m73965d(i11 - (i11 % 100), str);
        if (cVarM73965d3.m73972a()) {
            return true;
        }
        if (cVarM73965d3.m73973b()) {
            return false;
        }
        c cVarM73965d4 = m73965d(i11 - (i11 % 1000), str);
        if (cVarM73965d4.m73972a()) {
            return true;
        }
        if (cVarM73965d4.m73973b()) {
            return false;
        }
        c cVarM73965d5 = m73965d(-1, str);
        if (cVarM73965d5.m73972a()) {
            return true;
        }
        return cVarM73965d5.m73973b() ? false : false;
    }

    /* renamed from: g */
    public synchronized boolean m73967g(Map map) {
        try {
        } catch (Exception e11) {
            AbstractC17461k.m57051h("UTSampleConfBiz", e11, new Object[0]);
            return false;
        }
        return m73966f(Integer.parseInt((String) map.get(LogField.EVENTID.toString())), (String) map.get(LogField.ARG1.toString()));
    }
}
