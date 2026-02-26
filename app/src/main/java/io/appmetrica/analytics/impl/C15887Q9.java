package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.Q9 */
/* loaded from: classes6.dex */
public final class C15887Q9 {
    /* renamed from: a */
    public static boolean m54146a(JSONObject jSONObject, String str, boolean z11) {
        return ((Boolean) WrapUtils.getOrDefault(jSONObject.has(str) ? Boolean.valueOf(jSONObject.getJSONObject(str).getBoolean("enabled")) : null, Boolean.valueOf(z11))).booleanValue();
    }
}
