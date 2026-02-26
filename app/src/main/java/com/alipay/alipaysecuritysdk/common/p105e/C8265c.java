package com.alipay.alipaysecuritysdk.common.p105e;

import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.alipaysecuritysdk.common.e.c */
/* loaded from: classes.dex */
public final class C8265c {
    /* renamed from: a */
    public static JSONObject m31125a(Map<String, String> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (map != null && map.size() > 0) {
            try {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            } catch (JSONException e11) {
                C8256b.m31039a("SEC_SDK-tool", e11);
            }
        }
        return jSONObject;
    }

    /* renamed from: a */
    public static String m31124a(Map<String, String> map, String str) {
        String str2;
        return (map == null || (str2 = map.get(str)) == null) ? "" : str2;
    }
}
