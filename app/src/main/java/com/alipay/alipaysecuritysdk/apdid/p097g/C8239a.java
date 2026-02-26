package com.alipay.alipaysecuritysdk.apdid.p097g;

import android.content.Context;
import com.alipay.alipaysecuritysdk.apdid.p097g.p098a.C8240a;
import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import com.alipay.alipaysecuritysdk.common.p104d.C8261a;
import com.alipay.alipaysecuritysdk.common.p105e.C8267e;
import com.taobao.wireless.security.sdk.indiekit.IndieKitDefine;
import org.json.JSONObject;

/* renamed from: com.alipay.alipaysecuritysdk.apdid.g.a */
/* loaded from: classes.dex */
public final class C8239a {
    /* renamed from: a */
    public static synchronized void m30972a(Context context) {
        C8261a.m31119a(context, "vkeyid_profiles_v4", "key_deviceid_v4", "");
    }

    /* renamed from: b */
    public static synchronized void m30974b(Context context) {
        m30975c(context);
    }

    /* renamed from: c */
    public static synchronized C8240a m30975c(Context context) {
        return m30971a(C8261a.m31118a(context, "vkeyid_profiles_v4", "key_deviceid_v4"));
    }

    /* renamed from: a */
    public static synchronized void m30973a(Context context, C8240a c8240a) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("apdid", c8240a.f25349a);
            jSONObject.put("deviceInfoHash", c8240a.f25350b);
            jSONObject.put(IndieKitDefine.SG_KEY_INDIE_KIT_TIMESTAMP, c8240a.f25351c);
            jSONObject.put("tid", c8240a.f25352d);
            jSONObject.put("utdid", c8240a.f25353e);
            C8261a.m31119a(context, "vkeyid_profiles_v4", "key_deviceid_v4", jSONObject.toString());
        } catch (Exception e11) {
            C8256b.m31038a("SEC_SDK-apdid", "V4 saveStorageModelV4 happed exception:", e11);
        }
    }

    /* renamed from: a */
    private static C8240a m30971a(String str) {
        try {
            if (C8267e.m31132c(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            return new C8240a(jSONObject.optString("apdid"), jSONObject.optString("deviceInfoHash"), jSONObject.optString(IndieKitDefine.SG_KEY_INDIE_KIT_TIMESTAMP), jSONObject.optString("tid"), jSONObject.optString("utdid"));
        } catch (Exception e11) {
            C8256b.m31039a("SEC_SDK-apdid", e11);
            return null;
        }
    }
}
