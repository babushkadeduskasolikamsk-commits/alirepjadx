package io.appmetrica.analytics.impl;

import android.util.Base64;
import com.taobao.accs.common.Constants;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.y0 */
/* loaded from: classes6.dex */
public final class C16718y0 {
    /* renamed from: a */
    public static String m55576a(C16693x0 c16693x0) {
        try {
            return Base64.encodeToString(new JSONObject().put("apiKey", c16693x0.f48836a).put(Constants.KEY_PACKAGE_NAME, c16693x0.f48837b).put("reporterType", c16693x0.f48838c.f46771a).put("processID", c16693x0.f48839d).put("processSessionID", c16693x0.f48840e).put("errorEnvironment", c16693x0.f48841f).toString().getBytes(Charsets.UTF_8), 0);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    public static C16693x0 m55575a(String str) {
        EnumC15906R5 enumC15906R5;
        try {
            int i11 = 0;
            JSONObject jSONObject = new JSONObject(new String(Base64.decode(str, 0), Charsets.UTF_8));
            String string = jSONObject.getString("apiKey");
            String string2 = jSONObject.getString(Constants.KEY_PACKAGE_NAME);
            String string3 = jSONObject.getString("reporterType");
            EnumC15906R5[] enumC15906R5ArrValues = EnumC15906R5.values();
            int length = enumC15906R5ArrValues.length;
            while (true) {
                if (i11 >= length) {
                    enumC15906R5 = null;
                    break;
                }
                enumC15906R5 = enumC15906R5ArrValues[i11];
                if (Intrinsics.areEqual(enumC15906R5.f46771a, string3)) {
                    break;
                }
                i11++;
            }
            if (enumC15906R5 == null) {
                enumC15906R5 = EnumC15906R5.f46763b;
            }
            return new C16693x0(string, string2, enumC15906R5, jSONObject.getInt("processID"), jSONObject.getString("processSessionID"), JsonUtils.optStringOrNull(jSONObject, "errorEnvironment"));
        } catch (Throwable unused) {
            return null;
        }
    }
}
