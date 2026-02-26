package com.alipay.alipaysecuritysdk.apdid.rpc.model.p100a;

import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import com.alipay.alipaysecuritysdk.common.p105e.C8265c;
import com.alipay.alipaysecuritysdk.common.p105e.C8267e;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.alipaysecuritysdk.apdid.rpc.model.a.b */
/* loaded from: classes.dex */
public final class C8250b {

    /* renamed from: a */
    public boolean f25381a = false;

    /* renamed from: b */
    public String f25382b = "";

    /* renamed from: c */
    public String f25383c;

    /* renamed from: d */
    public String f25384d;

    /* renamed from: e */
    public String f25385e;

    /* renamed from: f */
    public String f25386f;

    /* renamed from: g */
    public String f25387g;

    /* renamed from: h */
    public String f25388h;

    /* renamed from: i */
    public Map<String, String> f25389i;

    /* renamed from: a */
    public final int m31017a() {
        return this.f25381a ? C8267e.m31132c(this.f25383c) ? 2 : 1 : "APPKEY_ERROR".equals(this.f25382b) ? 3 : 2;
    }

    /* renamed from: b */
    public final String m31018b() {
        return C8265c.m31124a(this.f25389i, "apse_degrade");
    }

    /* renamed from: c */
    public final String m31019c() {
        return C8265c.m31124a(this.f25389i, "webrtcUrl");
    }

    /* renamed from: d */
    public final String m31020d() {
        return C8265c.m31124a(this.f25389i, "timeInterval");
    }

    /* renamed from: e */
    public final boolean m31021e() {
        return "1".equals(this.f25387g);
    }

    public final String toString() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", this.f25381a);
            jSONObject.put("token", this.f25384d);
            jSONObject.put("apdid", this.f25383c);
            jSONObject.put("lastTime", this.f25385e);
            jSONObject.put("vkeySwitch", this.f25386f);
            jSONObject.put("bugTrackSwitch", this.f25387g);
            jSONObject.put("dynamicKey", this.f25388h);
            jSONObject.put("resultData", C8265c.m31125a(this.f25389i));
            return jSONObject.toString();
        } catch (JSONException e11) {
            C8256b.m31039a("SEC_SDK-apdid", e11);
            return "{}";
        }
    }
}
