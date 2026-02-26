package com.alipay.alipaysecuritysdk.rds.p106v2.p108b;

import android.content.Context;
import com.alipay.alipaysecuritysdk.common.collector.C8258b;
import com.alipay.alipaysecuritysdk.common.collector.C8259c;
import com.alipay.alipaysecuritysdk.common.collector.C8260d;
import com.alipay.alipaysecuritysdk.common.p105e.C8267e;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.alipaysecuritysdk.rds.v2.b.e */
/* loaded from: classes4.dex */
public final class C8280e extends AbstractC8277b {

    /* renamed from: a */
    public static final String[] f25447a = {"active", "bssid", "cid", "omac", "la", "lac", "lo", "mcc", "mnc", "acc", "ssid", "strength", "carrier", "nettype", "t"};

    /* renamed from: b */
    private Map<String, Object> f25448b;

    public C8280e(Context context) {
        this();
        C8260d c8260dM31117a = C8260d.m31117a(context);
        this.f25448b.put("active", C8267e.m31132c(c8260dM31117a.f25402e) ? "false" : MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        String str = c8260dM31117a.f25400c;
        String str2 = c8260dM31117a.f25406i;
        String str3 = c8260dM31117a.f25399b;
        String str4 = c8260dM31117a.f25407j;
        String str5 = c8260dM31117a.f25398a;
        String str6 = c8260dM31117a.f25404g;
        String str7 = c8260dM31117a.f25405h;
        String str8 = c8260dM31117a.f25401d;
        String str9 = c8260dM31117a.f25403f;
        String strM31057e = C8258b.m31057e(context);
        String strM31098b = C8259c.m31098b(context);
        this.f25448b.put("bssid", C8267e.m31132c(str) ? "" : str);
        this.f25448b.put("cid", C8267e.m31132c(str2) ? "" : str2);
        this.f25448b.put("omac", new JSONArray());
        this.f25448b.put("la", C8267e.m31132c(str3) ? "" : str3);
        this.f25448b.put("lac", C8267e.m31132c(str4) ? "" : str4);
        this.f25448b.put("lo", C8267e.m31132c(str5) ? "" : str5);
        this.f25448b.put("mcc", C8267e.m31132c(str6) ? "" : str6);
        this.f25448b.put("mnc", C8267e.m31132c(str7) ? "" : str7);
        this.f25448b.put("acc", "");
        this.f25448b.put("ssid", C8267e.m31132c(str8) ? "" : str8);
        this.f25448b.put("strength", C8267e.m31132c(str9) ? "" : str9);
        this.f25448b.put("carrier", C8267e.m31132c(strM31057e) ? "" : strM31057e);
        this.f25448b.put("nettype", C8267e.m31132c(strM31098b) ? "" : strM31098b);
        this.f25448b.put("t", Long.valueOf(System.currentTimeMillis()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.alipay.alipaysecuritysdk.rds.p106v2.p108b.AbstractC8277b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public JSONObject mo31140a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (String str : f25447a) {
            Object obj = this.f25448b.get(str);
            if (obj != null && ((obj instanceof String) || (obj instanceof JSONArray))) {
                try {
                    jSONObject.put(str, obj);
                } catch (JSONException unused) {
                }
            }
        }
        return jSONObject;
    }

    private C8280e() {
        this.f25448b = new HashMap();
    }
}
