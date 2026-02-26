package io.appmetrica.analytics;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.impl.C15523Bd;
import io.appmetrica.analytics.impl.C15623Fd;
import io.appmetrica.analytics.impl.C16007Va;
import io.appmetrica.analytics.impl.C16405lc;
import io.appmetrica.analytics.impl.EnumC15594E9;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class ExternalAttributions {
    @NonNull
    public static ExternalAttribution adjust(@Nullable Object obj) {
        return obj == null ? new C15523Bd(EnumC15594E9.ADJUST) : new C15623Fd(EnumC15594E9.ADJUST, obj);
    }

    @NonNull
    public static ExternalAttribution airbridge(@Nullable Map<String, String> map) {
        return map == null ? new C15523Bd(EnumC15594E9.AIRBRIDGE) : new C16405lc(EnumC15594E9.AIRBRIDGE, map);
    }

    @NonNull
    public static ExternalAttribution appsflyer(@Nullable Map<String, Object> map) {
        return map == null ? new C15523Bd(EnumC15594E9.APPSFLYER) : new C16405lc(EnumC15594E9.APPSFLYER, map);
    }

    @NonNull
    public static ExternalAttribution kochava(@Nullable JSONObject jSONObject) {
        return jSONObject == null ? new C15523Bd(EnumC15594E9.KOCHAVA) : new C16007Va(EnumC15594E9.KOCHAVA, jSONObject);
    }

    @NonNull
    public static ExternalAttribution tenjin(@Nullable Map<String, String> map) {
        return map == null ? new C15523Bd(EnumC15594E9.TENJIN) : new C16405lc(EnumC15594E9.TENJIN, map);
    }
}
