package com.google.firebase.remoteconfig.internal;

import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.firebase.remoteconfig.internal.b */
/* loaded from: classes.dex */
public class C12249b {

    /* renamed from: h */
    public static final Date f36784h = new Date(0);

    /* renamed from: a */
    public JSONObject f36785a;

    /* renamed from: b */
    public JSONObject f36786b;

    /* renamed from: c */
    public Date f36787c;

    /* renamed from: d */
    public JSONArray f36788d;

    /* renamed from: e */
    public JSONObject f36789e;

    /* renamed from: f */
    public long f36790f;

    /* renamed from: g */
    public JSONArray f36791g;

    /* renamed from: com.google.firebase.remoteconfig.internal.b$b */
    public static class b {

        /* renamed from: a */
        public JSONObject f36792a;

        /* renamed from: b */
        public Date f36793b;

        /* renamed from: c */
        public JSONArray f36794c;

        /* renamed from: d */
        public JSONObject f36795d;

        /* renamed from: e */
        public long f36796e;

        /* renamed from: f */
        public JSONArray f36797f;

        /* renamed from: a */
        public C12249b m44209a() {
            return new C12249b(this.f36792a, this.f36793b, this.f36794c, this.f36795d, this.f36796e, this.f36797f);
        }

        /* renamed from: b */
        public b m44210b(JSONObject jSONObject) {
            try {
                this.f36792a = new JSONObject(jSONObject.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        /* renamed from: c */
        public b m44211c(JSONArray jSONArray) {
            try {
                this.f36794c = new JSONArray(jSONArray.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        /* renamed from: d */
        public b m44212d(Date date) {
            this.f36793b = date;
            return this;
        }

        /* renamed from: e */
        public b m44213e(JSONObject jSONObject) {
            try {
                this.f36795d = new JSONObject(jSONObject.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        /* renamed from: f */
        public b m44214f(JSONArray jSONArray) {
            try {
                this.f36797f = new JSONArray(jSONArray.toString());
            } catch (JSONException unused) {
            }
            return this;
        }

        /* renamed from: g */
        public b m44215g(long j11) {
            this.f36796e = j11;
            return this;
        }

        public b() {
            this.f36792a = new JSONObject();
            this.f36793b = C12249b.f36784h;
            this.f36794c = new JSONArray();
            this.f36795d = new JSONObject();
            this.f36796e = 0L;
            this.f36797f = new JSONArray();
        }
    }

    /* renamed from: b */
    public static C12249b m44198b(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("personalization_metadata_key");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rollout_metadata_key");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        return new C12249b(jSONObject.getJSONObject("configs_key"), new Date(jSONObject.getLong("fetch_time_key")), jSONObject.getJSONArray("abt_experiments_key"), jSONObject2, jSONObject.optLong("template_version_number_key"), jSONArrayOptJSONArray);
    }

    /* renamed from: d */
    public static C12249b m44199d(JSONObject jSONObject) {
        return m44198b(new JSONObject(jSONObject.toString()));
    }

    /* renamed from: l */
    public static b m44200l() {
        return new b();
    }

    /* renamed from: c */
    public final Map m44201c() throws JSONException {
        HashMap map = new HashMap();
        for (int i11 = 0; i11 < m44207j().length(); i11++) {
            JSONObject jSONObject = m44207j().getJSONObject(i11);
            String string = jSONObject.getString("rolloutId");
            String string2 = jSONObject.getString("variantId");
            JSONArray jSONArray = jSONObject.getJSONArray("affectedParameterKeys");
            for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                String string3 = jSONArray.getString(i12);
                if (!map.containsKey(string3)) {
                    map.put(string3, new HashMap());
                }
                Map map2 = (Map) map.get(string3);
                if (map2 != null) {
                    map2.put(string, string2);
                }
            }
        }
        return map;
    }

    /* renamed from: e */
    public JSONArray m44202e() {
        return this.f36788d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C12249b) {
            return this.f36785a.toString().equals(((C12249b) obj).toString());
        }
        return false;
    }

    /* renamed from: f */
    public Set m44203f(C12249b c12249b) throws JSONException {
        JSONObject jSONObjectM44204g = m44199d(c12249b.f36785a).m44204g();
        Map mapM44201c = m44201c();
        Map mapM44201c2 = c12249b.m44201c();
        HashSet hashSet = new HashSet();
        Iterator<String> itKeys = m44204g().keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!c12249b.m44204g().has(next)) {
                hashSet.add(next);
            } else if (!m44204g().get(next).equals(c12249b.m44204g().get(next))) {
                hashSet.add(next);
            } else if ((m44206i().has(next) && !c12249b.m44206i().has(next)) || (!m44206i().has(next) && c12249b.m44206i().has(next))) {
                hashSet.add(next);
            } else if (m44206i().has(next) && c12249b.m44206i().has(next) && !m44206i().getJSONObject(next).toString().equals(c12249b.m44206i().getJSONObject(next).toString())) {
                hashSet.add(next);
            } else if (mapM44201c.containsKey(next) != mapM44201c2.containsKey(next)) {
                hashSet.add(next);
            } else if (mapM44201c.containsKey(next) && mapM44201c2.containsKey(next) && !((Map) mapM44201c.get(next)).equals(mapM44201c2.get(next))) {
                hashSet.add(next);
            } else {
                jSONObjectM44204g.remove(next);
            }
        }
        Iterator<String> itKeys2 = jSONObjectM44204g.keys();
        while (itKeys2.hasNext()) {
            hashSet.add(itKeys2.next());
        }
        return hashSet;
    }

    /* renamed from: g */
    public JSONObject m44204g() {
        return this.f36786b;
    }

    /* renamed from: h */
    public Date m44205h() {
        return this.f36787c;
    }

    public int hashCode() {
        return this.f36785a.hashCode();
    }

    /* renamed from: i */
    public JSONObject m44206i() {
        return this.f36789e;
    }

    /* renamed from: j */
    public JSONArray m44207j() {
        return this.f36791g;
    }

    /* renamed from: k */
    public long m44208k() {
        return this.f36790f;
    }

    public String toString() {
        return this.f36785a.toString();
    }

    public C12249b(JSONObject jSONObject, Date date, JSONArray jSONArray, JSONObject jSONObject2, long j11, JSONArray jSONArray2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("configs_key", jSONObject);
        jSONObject3.put("fetch_time_key", date.getTime());
        jSONObject3.put("abt_experiments_key", jSONArray);
        jSONObject3.put("personalization_metadata_key", jSONObject2);
        jSONObject3.put("template_version_number_key", j11);
        jSONObject3.put("rollout_metadata_key", jSONArray2);
        this.f36786b = jSONObject;
        this.f36787c = date;
        this.f36788d = jSONArray;
        this.f36789e = jSONObject2;
        this.f36790f = j11;
        this.f36791g = jSONArray2;
        this.f36785a = jSONObject3;
    }
}
