package io.appmetrica.analytics.impl;

import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.ye */
/* loaded from: classes6.dex */
public final class C16732ye {

    /* renamed from: a */
    public final String f48896a;

    /* renamed from: b */
    public final JSONObject f48897b;

    /* renamed from: c */
    public final EnumC15861P7 f48898c;

    public C16732ye(String str, JSONObject jSONObject, EnumC15861P7 enumC15861P7) {
        this.f48896a = str;
        this.f48897b = jSONObject;
        this.f48898c = enumC15861P7;
    }

    public final String toString() {
        return "Candidate{trackingId='" + this.f48896a + "', additionalParams=" + this.f48897b + ", source=" + this.f48898c + '}';
    }
}
