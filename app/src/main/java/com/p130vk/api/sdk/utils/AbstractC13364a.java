package com.p130vk.api.sdk.utils;

import com.p130vk.api.sdk.exceptions.VKApiException;
import com.p130vk.api.sdk.internal.C13326b;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: com.vk.api.sdk.utils.a */
/* loaded from: classes5.dex */
public abstract class AbstractC13364a {
    /* renamed from: a */
    public static final boolean m47773a(JSONObject jSONObject, int[] iArr) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        return C13326b.f39679a.m47547b(jSONObject, iArr);
    }

    /* renamed from: b */
    public static final boolean m47774b(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        return C13326b.f39679a.m47548c(jSONObject);
    }

    /* renamed from: c */
    public static final VKApiException m47775c(JSONObject jSONObject, String method, int[] iArr) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(method, "method");
        return C13326b.f39679a.m47550e(jSONObject, method, iArr);
    }

    /* renamed from: d */
    public static final VKApiException m47776d(JSONObject jSONObject, String str, String str2) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        C13326b c13326b = C13326b.f39679a;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("error");
        if (jSONObjectOptJSONObject != null) {
            jSONObject = jSONObjectOptJSONObject;
        }
        return c13326b.m47551f(jSONObject, str, str2);
    }
}
