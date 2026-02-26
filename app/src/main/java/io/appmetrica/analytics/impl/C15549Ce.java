package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.text.TextUtils;
import android.util.Log;
import io.appmetrica.analytics.coreutils.internal.parsing.ParseUtils;
import java.util.regex.Pattern;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.Ce */
/* loaded from: classes6.dex */
public final class C15549Ce implements InterfaceC15590E5 {
    @Override // kotlin.jvm.functions.Function1
    @Nullable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15796Me invoke(@NotNull ContentValues contentValues) {
        String asString = contentValues.getAsString("tracking_id");
        if (TextUtils.isEmpty(asString)) {
            Pattern pattern = AbstractC15603Ei.f46066a;
            String.format("Tracking id is empty", new Object[0]);
            return null;
        }
        if (ParseUtils.parseLong(asString) == null) {
            Pattern pattern2 = AbstractC15603Ei.f46066a;
            String.format("Tracking id from preload info content provider is not a number", new Object[0]);
            return null;
        }
        try {
            String asString2 = contentValues.getAsString("additional_params");
            if (TextUtils.isEmpty(asString2)) {
                Pattern pattern3 = AbstractC15603Ei.f46066a;
                String.format("No additional params", new Object[0]);
                return null;
            }
            JSONObject jSONObject = new JSONObject(asString2);
            if (jSONObject.length() == 0) {
                Pattern pattern4 = AbstractC15603Ei.f46066a;
                String.format("Additional params are empty", new Object[0]);
                return null;
            }
            Pattern pattern5 = AbstractC15603Ei.f46066a;
            String.format("Successfully parsed preload info. Tracking id = %s, additionalParams = %s", asString, jSONObject);
            return new C15796Me(asString, jSONObject, true, false, EnumC15861P7.f46654e);
        } catch (Throwable th2) {
            Pattern pattern6 = AbstractC15603Ei.f46066a;
            Log.e("AppMetrica-Attribution", String.format("Could not parse additional parameters", new Object[0]), th2);
            return null;
        }
    }
}
