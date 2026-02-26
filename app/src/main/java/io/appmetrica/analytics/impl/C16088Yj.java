package io.appmetrica.analytics.impl;

import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.Yj */
/* loaded from: classes6.dex */
public final class C16088Yj {

    /* renamed from: a */
    public final String f47148a;

    /* renamed from: b */
    public final String f47149b;

    /* renamed from: c */
    public final String f47150c;

    /* renamed from: d */
    public final String f47151d;

    /* renamed from: e */
    public final String f47152e;

    /* renamed from: f */
    public final int f47153f;

    /* renamed from: g */
    public final int f47154g;

    public C16088Yj(JSONObject jSONObject) {
        this.f47148a = jSONObject.optString("analyticsSdkVersionName", "");
        this.f47149b = jSONObject.optString("kitBuildNumber", "");
        this.f47150c = jSONObject.optString("appVer", "");
        this.f47151d = jSONObject.optString("appBuild", "");
        this.f47152e = jSONObject.optString("osVer", "");
        this.f47153f = jSONObject.optInt("osApiLev", -1);
        this.f47154g = jSONObject.optInt("attribution_id", 0);
    }

    public final String toString() {
        return "SessionRequestParams(kitVersionName='" + this.f47148a + "', kitBuildNumber='" + this.f47149b + "', appVersion='" + this.f47150c + "', appBuild='" + this.f47151d + "', osVersion='" + this.f47152e + "', apiLevel=" + this.f47153f + ", attributionId=" + this.f47154g + ')';
    }
}
