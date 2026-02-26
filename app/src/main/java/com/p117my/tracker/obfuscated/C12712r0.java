package com.p117my.tracker.obfuscated;

import android.text.TextUtils;
import org.json.JSONObject;

/* renamed from: com.my.tracker.obfuscated.r0 */
/* loaded from: classes5.dex */
public final class C12712r0 {

    /* renamed from: a */
    private final JSONObject f38317a;

    /* renamed from: b */
    private final String f38318b;

    /* renamed from: c */
    private final String f38319c;

    /* renamed from: d */
    private final boolean f38320d;

    /* renamed from: e */
    private final long f38321e;

    /* renamed from: f */
    private JSONObject f38322f;

    /* renamed from: g */
    private Long f38323g;

    public C12712r0(JSONObject jSONObject, String str, String str2, boolean z11, long j11) {
        this.f38318b = str;
        this.f38317a = jSONObject;
        this.f38319c = str2;
        this.f38320d = z11;
        this.f38321e = j11;
    }

    /* renamed from: a */
    public C12712r0 m46398a(long j11) {
        this.f38323g = Long.valueOf(j11);
        return this;
    }

    /* renamed from: b */
    public Long m46401b() {
        return this.f38323g;
    }

    /* renamed from: c */
    public String m46402c() {
        return this.f38319c;
    }

    /* renamed from: d */
    public JSONObject m46403d() {
        return this.f38317a;
    }

    /* renamed from: e */
    public JSONObject m46404e() {
        return this.f38322f;
    }

    /* renamed from: f */
    public long m46405f() {
        return this.f38321e;
    }

    /* renamed from: g */
    public boolean m46406g() {
        return this.f38320d;
    }

    /* renamed from: a */
    public static C12712r0 m46396a(String str, String str2, long j11) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!TextUtils.isEmpty(jSONObject.optString("productId"))) {
                return m46397a(jSONObject, str2, j11);
            }
            C12728v0.m46439a("RawPurchase: empty productId in data " + str);
            return null;
        } catch (Throwable th2) {
            C12728v0.m46444b("RawPurchase error: creating object failed", th2);
            return null;
        }
    }

    /* renamed from: a */
    public C12712r0 m46399a(JSONObject jSONObject) {
        this.f38322f = jSONObject;
        return this;
    }

    /* renamed from: a */
    public static C12712r0 m46397a(JSONObject jSONObject, String str, long j11) {
        return new C12712r0(jSONObject, str, jSONObject.optString("productId"), jSONObject.has("autoRenewing"), j11);
    }

    /* renamed from: a */
    public String m46400a() {
        return this.f38318b;
    }
}
