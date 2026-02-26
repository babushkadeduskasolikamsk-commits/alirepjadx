package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.Me */
/* loaded from: classes6.dex */
public final class C15796Me implements InterfaceC15885Q7 {

    /* renamed from: a */
    @Nullable
    public final String f46512a;

    /* renamed from: b */
    @NonNull
    public final JSONObject f46513b;

    /* renamed from: c */
    public final boolean f46514c;

    /* renamed from: d */
    public final boolean f46515d;

    /* renamed from: e */
    @NonNull
    public final EnumC15861P7 f46516e;

    public C15796Me(@Nullable String str, @NonNull JSONObject jSONObject, boolean z11, boolean z12, @NonNull EnumC15861P7 enumC15861P7) {
        this.f46512a = str;
        this.f46513b = jSONObject;
        this.f46514c = z11;
        this.f46515d = z12;
        this.f46516e = enumC15861P7;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15885Q7
    @NonNull
    /* renamed from: a */
    public final EnumC15861P7 mo54015a() {
        return this.f46516e;
    }

    @Nullable
    /* renamed from: b */
    public final JSONObject m54016b() {
        if (!this.f46514c) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("trackingId", this.f46512a);
            if (this.f46513b.length() > 0) {
                jSONObject.put("additionalParams", this.f46513b);
            }
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    @NonNull
    /* renamed from: c */
    public final JSONObject m54017c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("trackingId", this.f46512a);
            jSONObject.put("additionalParams", this.f46513b);
            jSONObject.put("wasSet", this.f46514c);
            jSONObject.put("autoTracking", this.f46515d);
            jSONObject.put("source", this.f46516e.f46656a);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public final String toString() {
        return "PreloadInfoState{trackingId='" + this.f46512a + "', additionalParameters=" + this.f46513b + ", wasSet=" + this.f46514c + ", autoTrackingEnabled=" + this.f46515d + ", source=" + this.f46516e + '}';
    }

    @NonNull
    /* renamed from: a */
    public static C15796Me m54014a(@Nullable JSONObject jSONObject) {
        EnumC15861P7 enumC15861P7;
        String strOptStringOrNull = JsonUtils.optStringOrNull(jSONObject, "trackingId");
        JSONObject jSONObjectOptJsonObjectOrDefault = JsonUtils.optJsonObjectOrDefault(jSONObject, "additionalParams", new JSONObject());
        int i11 = 0;
        boolean zOptBooleanOrDefault = JsonUtils.optBooleanOrDefault(jSONObject, "wasSet", false);
        boolean zOptBooleanOrDefault2 = JsonUtils.optBooleanOrDefault(jSONObject, "autoTracking", false);
        String strOptStringOrNull2 = JsonUtils.optStringOrNull(jSONObject, "source");
        EnumC15861P7[] enumC15861P7ArrValues = EnumC15861P7.values();
        int length = enumC15861P7ArrValues.length;
        while (true) {
            if (i11 >= length) {
                enumC15861P7 = null;
                break;
            }
            enumC15861P7 = enumC15861P7ArrValues[i11];
            if (Intrinsics.areEqual(enumC15861P7.f46656a, strOptStringOrNull2)) {
                break;
            }
            i11++;
        }
        if (enumC15861P7 == null) {
            enumC15861P7 = EnumC15861P7.f46651b;
        }
        return new C15796Me(strOptStringOrNull, jSONObjectOptJsonObjectOrDefault, zOptBooleanOrDefault, zOptBooleanOrDefault2, enumC15861P7);
    }
}
