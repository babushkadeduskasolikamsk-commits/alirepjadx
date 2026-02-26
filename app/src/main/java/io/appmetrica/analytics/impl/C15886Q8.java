package io.appmetrica.analytics.impl;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.Q8 */
/* loaded from: classes6.dex */
public final class C15886Q8 {

    /* renamed from: a */
    public final C16741yn f46733a;

    public C15886Q8(C16741yn c16741yn) {
        this.f46733a = c16741yn;
    }

    /* renamed from: a */
    public final void m54145a(int i11, long j11) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        C16741yn c16741yn = this.f46733a;
        synchronized (c16741yn) {
            jSONObjectOptJSONObject = c16741yn.f48915a.m55623a().optJSONObject("numbers_of_type");
        }
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        jSONObjectOptJSONObject.put(String.valueOf(i11), j11);
        this.f46733a.m55598a(jSONObjectOptJSONObject);
    }
}
