package anet.channel.strategy;

import anet.channel.util.ALog;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.BaseMonitor;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: anet.channel.strategy.j */
/* loaded from: classes3.dex */
public abstract class AbstractC3054j {

    /* renamed from: anet.channel.strategy.j$a */
    public static class a {

        /* renamed from: a */
        public final int f11130a;

        /* renamed from: b */
        public final String f11131b;

        /* renamed from: c */
        public final int f11132c;

        /* renamed from: d */
        public final int f11133d;

        /* renamed from: e */
        public final int f11134e;

        /* renamed from: f */
        public final int f11135f;

        /* renamed from: g */
        public final String f11136g;

        /* renamed from: h */
        public final String f11137h;

        public a(JSONObject jSONObject) {
            this.f11130a = jSONObject.optInt("port");
            this.f11131b = jSONObject.optString("protocol");
            this.f11132c = jSONObject.optInt("cto");
            this.f11133d = jSONObject.optInt("rto");
            this.f11134e = jSONObject.optInt("retry");
            this.f11135f = jSONObject.optInt("heartbeat");
            this.f11136g = jSONObject.optString("rtt", "");
            this.f11137h = jSONObject.optString("publickey");
        }
    }

    /* renamed from: anet.channel.strategy.j$b */
    public static class b {

        /* renamed from: a */
        public final String f11138a;

        /* renamed from: b */
        public final int f11139b;

        /* renamed from: c */
        public final String f11140c;

        /* renamed from: d */
        public final String f11141d;

        /* renamed from: e */
        public final String f11142e;

        /* renamed from: f */
        public final String[] f11143f;

        /* renamed from: g */
        public final String[] f11144g;

        /* renamed from: h */
        public final a[] f11145h;

        /* renamed from: i */
        public final e[] f11146i;

        /* renamed from: j */
        public final boolean f11147j;

        /* renamed from: k */
        public final boolean f11148k;

        /* renamed from: l */
        public final int f11149l;

        public b(JSONObject jSONObject) {
            this.f11138a = jSONObject.optString(Constants.KEY_HOST);
            this.f11139b = jSONObject.optInt("ttl");
            this.f11140c = jSONObject.optString("safeAisles");
            this.f11141d = jSONObject.optString("cname", null);
            this.f11142e = jSONObject.optString("unit", null);
            this.f11147j = jSONObject.optInt("clear") == 1;
            this.f11148k = jSONObject.optBoolean("effectNow");
            this.f11149l = jSONObject.optInt("version");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ips");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                this.f11143f = new String[length];
                for (int i11 = 0; i11 < length; i11++) {
                    this.f11143f[i11] = jSONArrayOptJSONArray.optString(i11);
                }
            } else {
                this.f11143f = null;
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("sips");
            if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) {
                this.f11144g = null;
            } else {
                int length2 = jSONArrayOptJSONArray2.length();
                this.f11144g = new String[length2];
                for (int i12 = 0; i12 < length2; i12++) {
                    this.f11144g[i12] = jSONArrayOptJSONArray2.optString(i12);
                }
            }
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("aisles");
            if (jSONArrayOptJSONArray3 != null) {
                int length3 = jSONArrayOptJSONArray3.length();
                this.f11145h = new a[length3];
                for (int i13 = 0; i13 < length3; i13++) {
                    this.f11145h[i13] = new a(jSONArrayOptJSONArray3.optJSONObject(i13));
                }
            } else {
                this.f11145h = null;
            }
            JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("strategies");
            if (jSONArrayOptJSONArray4 == null || jSONArrayOptJSONArray4.length() <= 0) {
                this.f11146i = null;
                return;
            }
            int length4 = jSONArrayOptJSONArray4.length();
            this.f11146i = new e[length4];
            for (int i14 = 0; i14 < length4; i14++) {
                this.f11146i[i14] = new e(jSONArrayOptJSONArray4.optJSONObject(i14));
            }
        }
    }

    /* renamed from: anet.channel.strategy.j$c */
    public static class c {

        /* renamed from: a */
        public final String f11150a;

        /* renamed from: b */
        public final e[] f11151b;

        public c(JSONObject jSONObject) {
            this.f11150a = jSONObject.optString(Constants.KEY_HOST);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("strategies");
            if (jSONArrayOptJSONArray == null) {
                this.f11151b = null;
                return;
            }
            int length = jSONArrayOptJSONArray.length();
            this.f11151b = new e[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.f11151b[i11] = new e(jSONArrayOptJSONArray.optJSONObject(i11));
            }
        }
    }

    /* renamed from: anet.channel.strategy.j$d */
    public static class d {

        /* renamed from: a */
        public final String f11152a;

        /* renamed from: b */
        public final b[] f11153b;

        /* renamed from: c */
        public final c[] f11154c;

        /* renamed from: d */
        public final String f11155d;

        /* renamed from: e */
        public final String f11156e;

        /* renamed from: f */
        public final int f11157f;

        /* renamed from: g */
        public final int f11158g;

        /* renamed from: h */
        public final int f11159h;

        public d(JSONObject jSONObject) {
            this.f11152a = jSONObject.optString("ip");
            this.f11155d = jSONObject.optString("uid", null);
            this.f11156e = jSONObject.optString("utdid", null);
            this.f11157f = jSONObject.optInt("cv");
            this.f11158g = jSONObject.optInt("fcl");
            this.f11159h = jSONObject.optInt("fct");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(BaseMonitor.COUNT_POINT_DNS);
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                this.f11153b = new b[length];
                for (int i11 = 0; i11 < length; i11++) {
                    this.f11153b[i11] = new b(jSONArrayOptJSONArray.optJSONObject(i11));
                }
            } else {
                this.f11153b = null;
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("hrTask");
            if (jSONArrayOptJSONArray2 == null) {
                this.f11154c = null;
                return;
            }
            int length2 = jSONArrayOptJSONArray2.length();
            this.f11154c = new c[length2];
            for (int i12 = 0; i12 < length2; i12++) {
                this.f11154c[i12] = new c(jSONArrayOptJSONArray2.optJSONObject(i12));
            }
        }
    }

    /* renamed from: anet.channel.strategy.j$e */
    public static class e {

        /* renamed from: a */
        public final String f11160a;

        /* renamed from: b */
        public final a f11161b;

        /* renamed from: c */
        public final String f11162c;

        public e(JSONObject jSONObject) {
            this.f11160a = jSONObject.optString("ip");
            this.f11162c = jSONObject.optString("path");
            this.f11161b = new a(jSONObject);
        }
    }

    /* renamed from: a */
    public static d m14342a(JSONObject jSONObject) {
        try {
            return new d(jSONObject);
        } catch (Exception e11) {
            ALog.m14358d("StrategyResultParser", "Parse HttpDns response failed.", null, e11, "JSON Content", jSONObject.toString());
            return null;
        }
    }
}
