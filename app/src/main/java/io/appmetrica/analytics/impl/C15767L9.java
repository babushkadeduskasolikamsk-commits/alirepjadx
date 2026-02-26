package io.appmetrica.analytics.impl;

import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.L9 */
/* loaded from: classes6.dex */
public final class C15767L9 {

    /* renamed from: a */
    public final String f46442a;

    /* renamed from: b */
    public final int f46443b;

    /* renamed from: c */
    public final boolean f46444c;

    public C15767L9(JSONObject jSONObject) {
        this.f46442a = jSONObject.getString("name");
        this.f46444c = jSONObject.getBoolean("required");
        this.f46443b = jSONObject.optInt("version", -1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C15767L9.class == obj.getClass()) {
            C15767L9 c15767l9 = (C15767L9) obj;
            if (this.f46443b != c15767l9.f46443b || this.f46444c != c15767l9.f46444c) {
                return false;
            }
            String str = this.f46442a;
            String str2 = c15767l9.f46442a;
            if (str != null) {
                return str.equals(str2);
            }
            if (str2 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f46442a;
        return ((((str != null ? str.hashCode() : 0) * 31) + this.f46443b) * 31) + (this.f46444c ? 1 : 0);
    }

    public C15767L9(String str, int i11, boolean z11) {
        this.f46442a = str;
        this.f46443b = i11;
        this.f46444c = z11;
    }
}
