package com.alipay.alipaysecuritysdk.apdid.p097g;

import android.content.Context;
import com.alipay.alipaysecuritysdk.apdid.p097g.p098a.C8241b;
import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import com.alipay.alipaysecuritysdk.common.p104d.C8261a;
import com.alipay.alipaysecuritysdk.common.p105e.C8267e;
import com.taobao.accs.common.Constants;
import org.json.JSONObject;

/* renamed from: com.alipay.alipaysecuritysdk.apdid.g.b */
/* loaded from: classes.dex */
public final class C8242b {
    /* renamed from: a */
    public static C8241b m30976a(Context context) {
        if (context == null) {
            return null;
        }
        String strM31118a = C8261a.m31118a(context, "device_feature_prefs_name", "device_feature_prefs_key");
        if (C8267e.m31132c(strM31118a)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(strM31118a);
            C8241b c8241b = new C8241b();
            c8241b.f25354a = jSONObject.getString(Constants.KEY_IMEI);
            c8241b.f25355b = jSONObject.getString(Constants.KEY_IMSI);
            c8241b.f25356c = jSONObject.getString("mac");
            c8241b.f25357d = jSONObject.getString("bluetoothmac");
            c8241b.f25358e = jSONObject.getString("gsi");
            return c8241b;
        } catch (Exception e11) {
            C8256b.m31039a("SEC_SDK-apdid", e11);
            return null;
        }
    }
}
