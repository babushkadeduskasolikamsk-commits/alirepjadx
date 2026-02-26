package com.alipay.alipaysecuritysdk.apdid.p092b;

import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import com.alipay.alipaysecuritysdk.common.p105e.C8267e;
import org.json.JSONObject;

/* renamed from: com.alipay.alipaysecuritysdk.apdid.b.a */
/* loaded from: classes.dex */
public final class C8225a {

    /* renamed from: a */
    String f25329a;

    /* renamed from: b */
    String f25330b;

    /* renamed from: c */
    String f25331c;

    /* renamed from: d */
    private String f25332d;

    /* renamed from: e */
    private String f25333e;

    /* renamed from: f */
    private String f25334f;

    public C8225a(JSONObject jSONObject) {
        try {
            if (jSONObject.has("resultType")) {
                this.f25332d = jSONObject.getString("resultType");
            }
            if (jSONObject.has("dynamicTrace")) {
                this.f25329a = jSONObject.getString("dynamicTrace");
            }
            if (jSONObject.has("dynamicNum")) {
                this.f25330b = jSONObject.getString("dynamicNum");
            }
            if (jSONObject.has("dynamicInterval")) {
                this.f25333e = jSONObject.getString("dynamicInterval");
            }
            if (jSONObject.has("aDynamicSwi")) {
                this.f25334f = jSONObject.getString("aDynamicSwi");
            }
        } catch (Exception e11) {
            C8256b.m31039a("SEC_SDK-apdid", e11);
        }
    }

    /* renamed from: a */
    public final boolean m30942a() {
        if (m30943b() <= 0 || m30944c() < 0) {
            return false;
        }
        return "mix".equals(this.f25332d) || "dynamic".equals(this.f25332d);
    }

    /* renamed from: b */
    public final int m30943b() {
        return C8267e.m31128a(this.f25334f, -1);
    }

    /* renamed from: c */
    public final int m30944c() {
        return C8267e.m31128a(this.f25333e, -1);
    }

    public final String toString() {
        return "[resultType:" + this.f25332d + ",dynamicTrace:" + this.f25329a + ",dynamicNum:" + this.f25330b + ",dynamicInterval:" + this.f25333e + ",aDynamicSwi:" + this.f25334f + ",dynamicData:" + this.f25331c + "]";
    }
}
