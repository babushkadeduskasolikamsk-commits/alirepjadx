package p808z8;

import android.text.TextUtils;
import com.alibaba.analytics.core.model.LogField;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p315j$.util.DesugarCollections;
import p326j9.AbstractC17461k;
import p773y8.C23156d;

/* renamed from: z8.d */
/* loaded from: classes4.dex */
public class C23353d extends AbstractC23361l {

    /* renamed from: e */
    public static C23353d f69525e;

    /* renamed from: a */
    public final Map f69526a = DesugarCollections.synchronizedMap(new HashMap());

    /* renamed from: b */
    public final Map f69527b = DesugarCollections.synchronizedMap(new HashMap());

    /* renamed from: c */
    public final String[] f69528c = {"utap_system"};

    /* renamed from: d */
    public final Map f69529d = new HashMap();

    /* renamed from: z8.d$a */
    public interface a {
        /* renamed from: a */
        void mo49524a(String str, String str2);
    }

    /* renamed from: z8.d$b */
    public static class b {

        /* renamed from: a */
        public int f69530a = -1;

        /* renamed from: b */
        public List f69531b = new ArrayList();

        /* renamed from: c */
        public static b m73908c(String str) throws JSONException {
            try {
                b bVar = new b();
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("all_d")) {
                    bVar.f69530a = jSONObject.optInt("all_d", -1);
                }
                if (jSONObject.has("arg1")) {
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArray = jSONObject.getJSONArray("arg1");
                    if (jSONArray != null) {
                        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                            arrayList.add(jSONArray.getString(i11));
                        }
                    }
                    bVar.f69531b = arrayList;
                }
                return bVar;
            } catch (Exception e11) {
                e11.printStackTrace();
                return null;
            }
        }

        /* renamed from: a */
        public boolean m73909a(String str) {
            int i11 = this.f69530a;
            if (i11 == 0) {
                return m73910b(str);
            }
            if (1 == i11) {
                return !m73910b(str);
            }
            return false;
        }

        /* renamed from: b */
        public final boolean m73910b(String str) {
            if (!TextUtils.isEmpty(str) && this.f69531b != null) {
                for (int i11 = 0; i11 < this.f69531b.size(); i11++) {
                    String str2 = (String) this.f69531b.get(i11);
                    if (!TextUtils.isEmpty(str2)) {
                        if (str2.length() > 2 && str2.startsWith("%") && str2.endsWith("%")) {
                            if (str.contains(str2.substring(1, str2.length() - 1))) {
                                return true;
                            }
                        } else if (str.equals(str2)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
    }

    public C23353d() {
        try {
            if (C23156d.m73331o().m73375l() != null) {
                List listM15070i = C23156d.m73331o().m73375l().m15070i(C23352c.class, null, null, -1);
                if (listM15070i.size() > 0) {
                    Map mapSynchronizedMap = DesugarCollections.synchronizedMap(new HashMap(listM15070i.size()));
                    for (int i11 = 0; i11 < listM15070i.size(); i11++) {
                        mapSynchronizedMap.put(((C23352c) listM15070i.get(i11)).f69523a, ((C23352c) listM15070i.get(i11)).f69524b);
                    }
                    m73906l(mapSynchronizedMap);
                }
            }
        } catch (Throwable th2) {
            AbstractC17461k.m57051h(null, th2, new Object[0]);
        }
    }

    /* renamed from: h */
    public static synchronized C23353d m73898h() {
        try {
            if (f69525e == null) {
                f69525e = new C23353d();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f69525e;
    }

    @Override // p808z8.AbstractC23361l
    /* renamed from: a */
    public String[] mo64479a() {
        return this.f69528c;
    }

    @Override // p808z8.AbstractC23361l
    /* renamed from: c */
    public void mo64481c(String str, Map map) {
        if ("utap_system".equalsIgnoreCase(str)) {
            m73906l(map);
            C23156d.m73331o().m73375l().m15063b(C23352c.class);
            C23156d.m73331o().m73375l().m15078q(m73904j(this.f69526a));
        }
    }

    /* renamed from: d */
    public final boolean m73899d(Map map, int i11) {
        b bVar = (b) this.f69529d.get(String.valueOf(i11));
        if (bVar == null) {
            return false;
        }
        LogField logField = LogField.ARG1;
        return bVar.m73909a(map.containsKey(logField.toString()) ? (String) map.get(logField.toString()) : null);
    }

    /* renamed from: e */
    public synchronized boolean m73900e(Map map) {
        int i11;
        Map map2 = this.f69529d;
        if (map2 != null && map2.size() >= 1) {
            LogField logField = LogField.EVENTID;
            if (map.containsKey(logField.toString())) {
                try {
                    i11 = Integer.parseInt((String) map.get(logField.toString()));
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            } else {
                i11 = -1;
            }
            if (this.f69529d.containsKey(String.valueOf(i11))) {
                return m73899d(map, i11);
            }
            int i12 = i11 - (i11 % 10);
            if (this.f69529d.containsKey(String.valueOf(i12))) {
                return m73899d(map, i12);
            }
            int i13 = i12 - (i12 % 100);
            if (this.f69529d.containsKey(String.valueOf(i13))) {
                return m73899d(map, i13);
            }
            int i14 = i13 - (i13 % 1000);
            if (this.f69529d.containsKey(String.valueOf(i14))) {
                return m73899d(map, i14);
            }
            if (!this.f69529d.containsKey(String.valueOf(-1))) {
                return false;
            }
            return m73899d(map, -1);
        }
        return false;
    }

    /* renamed from: f */
    public final void m73901f(String str, String str2) {
        List list = (List) this.f69527b.get(str);
        if (list != null) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                ((a) list.get(i11)).mo49524a(str, str2);
            }
        }
        AbstractC23357h.m73935b(str, str2);
    }

    /* renamed from: g */
    public String m73902g(String str) {
        return (String) this.f69526a.get(str);
    }

    /* renamed from: i */
    public int m73903i(String str) {
        String strM73902g = m73902g(str);
        if (!TextUtils.isEmpty(strM73902g)) {
            try {
                return Integer.valueOf(strM73902g).intValue();
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    /* renamed from: j */
    public final List m73904j(Map map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (String str : map.keySet()) {
            C23352c c23352c = new C23352c();
            c23352c.f69523a = str;
            c23352c.f69524b = (String) map.get(str);
            arrayList.add(c23352c);
        }
        return arrayList;
    }

    /* renamed from: k */
    public void m73905k(String str, a aVar) {
        synchronized (this.f69527b) {
            try {
                List arrayList = this.f69527b.get(str) == null ? new ArrayList() : (List) this.f69527b.get(str);
                arrayList.add(aVar);
                this.f69527b.put(str, arrayList);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: l */
    public final void m73906l(Map map) {
        m73907m(map);
        HashMap map2 = new HashMap(this.f69526a.size());
        map2.putAll(this.f69526a);
        this.f69526a.clear();
        this.f69526a.putAll(map);
        for (String str : this.f69526a.keySet()) {
            if ((this.f69526a.get(str) == null && map2.get(str) != null) || (this.f69526a.get(str) != null && !((String) this.f69526a.get(str)).equalsIgnoreCase((String) map2.get(str)))) {
                m73901f(str, (String) this.f69526a.get(str));
            }
            map2.remove(str);
        }
        for (String str2 : map2.keySet()) {
            m73901f(str2, (String) this.f69526a.get(str2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0076 A[Catch: all -> 0x002d, TRY_LEAVE, TryCatch #1 {all -> 0x002d, blocks: (B:4:0x0003, B:7:0x000c, B:9:0x0016, B:14:0x002f, B:16:0x0033, B:17:0x003e, B:21:0x004b, B:23:0x0051, B:25:0x0061, B:27:0x0067, B:30:0x006e, B:31:0x0072, B:33:0x0076), top: B:40:0x0003, inners: #0 }] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void m73907m(java.util.Map r5) {
        /*
            r4 = this;
            monitor-enter(r4)
            if (r5 == 0) goto L72
            java.lang.String r0 = "delay"
            boolean r0 = r5.containsKey(r0)     // Catch: java.lang.Throwable -> L2d
            if (r0 != 0) goto Lc
            goto L72
        Lc:
            java.util.Map r0 = r4.f69526a     // Catch: java.lang.Throwable -> L2d
            java.lang.String r1 = "delay"
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Throwable -> L2d
            if (r0 == 0) goto L2f
            java.lang.String r0 = "delay"
            java.lang.Object r0 = r5.get(r0)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L2d
            java.util.Map r1 = r4.f69526a     // Catch: java.lang.Throwable -> L2d
            java.lang.String r2 = "delay"
            java.lang.Object r1 = r1.get(r2)     // Catch: java.lang.Throwable -> L2d
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Throwable -> L2d
            if (r0 != 0) goto L79
            goto L2f
        L2d:
            r5 = move-exception
            goto L7b
        L2f:
            java.util.Map r0 = r4.f69529d     // Catch: java.lang.Throwable -> L2d
            if (r0 == 0) goto L79
            r0.clear()     // Catch: java.lang.Throwable -> L2d
            java.lang.String r0 = "delay"
            java.lang.Object r5 = r5.get(r0)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L2d
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L6d
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L6d
            java.util.Iterator r5 = r0.keys()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L6d
            if (r5 != 0) goto L4b
            monitor-exit(r4)
            return
        L4b:
            boolean r1 = r5.hasNext()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L6d
            if (r1 == 0) goto L79
            java.lang.Object r1 = r5.next()     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L6d
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L6d
            java.lang.String r2 = r0.getString(r1)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L6d
            boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L6d
            if (r3 != 0) goto L4b
            z8.d$b r2 = p808z8.C23353d.b.m73908c(r2)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L6d
            if (r2 == 0) goto L4b
            java.util.Map r3 = r4.f69529d     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L6d
            r3.put(r1, r2)     // Catch: java.lang.Throwable -> L2d java.lang.Exception -> L6d
            goto L4b
        L6d:
            r5 = move-exception
            r5.printStackTrace()     // Catch: java.lang.Throwable -> L2d
            goto L79
        L72:
            java.util.Map r5 = r4.f69529d     // Catch: java.lang.Throwable -> L2d
            if (r5 == 0) goto L79
            r5.clear()     // Catch: java.lang.Throwable -> L2d
        L79:
            monitor-exit(r4)
            return
        L7b:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2d
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p808z8.C23353d.m73907m(java.util.Map):void");
    }
}
