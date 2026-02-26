package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.common.InterfaceC11990d0;
import com.google.firebase.crashlytics.internal.settings.C12077d;
import org.json.JSONObject;

/* renamed from: com.google.firebase.crashlytics.internal.settings.l */
/* loaded from: classes.dex */
public class C12085l implements InterfaceC12081h {
    /* renamed from: b */
    public static C12077d.a m43442b(JSONObject jSONObject) {
        return new C12077d.a(jSONObject.optBoolean("collect_reports", true), jSONObject.optBoolean("collect_anrs", false), jSONObject.optBoolean("collect_build_ids", false));
    }

    /* renamed from: c */
    public static C12077d.b m43443c(JSONObject jSONObject) {
        return new C12077d.b(jSONObject.optInt("max_custom_exception_events", 8), 4);
    }

    /* renamed from: d */
    public static long m43444d(InterfaceC11990d0 interfaceC11990d0, long j11, JSONObject jSONObject) {
        return jSONObject.has("expires_at") ? jSONObject.optLong("expires_at") : interfaceC11990d0.mo43182a() + (j11 * 1000);
    }

    @Override // com.google.firebase.crashlytics.internal.settings.InterfaceC12081h
    /* renamed from: a */
    public C12077d mo43410a(InterfaceC11990d0 interfaceC11990d0, JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt("settings_version", 0);
        int iOptInt2 = jSONObject.optInt("cache_duration", 3600);
        return new C12077d(m43444d(interfaceC11990d0, iOptInt2, jSONObject), jSONObject.has("session") ? m43443c(jSONObject.getJSONObject("session")) : m43443c(new JSONObject()), m43442b(jSONObject.getJSONObject("features")), iOptInt, iOptInt2, jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d), jSONObject.optDouble("on_demand_backoff_base", 1.2d), jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60));
    }
}
