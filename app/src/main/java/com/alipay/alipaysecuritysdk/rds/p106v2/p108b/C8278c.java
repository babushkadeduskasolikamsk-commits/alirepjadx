package com.alipay.alipaysecuritysdk.rds.p106v2.p108b;

import android.content.Context;
import com.alipay.alipaysecuritysdk.common.collector.C8258b;
import com.alipay.alipaysecuritysdk.common.collector.C8259c;
import com.alipay.alipaysecuritysdk.common.p105e.C8267e;
import com.taobao.accs.common.Constants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.alipaysecuritysdk.rds.v2.b.c */
/* loaded from: classes4.dex */
public final class C8278c extends AbstractC8277b {

    /* renamed from: a */
    public static final String[] f25442a = {"apdid", "h", Constants.KEY_IMEI, Constants.KEY_IMSI, "mac", "px", "sensor", "umid", "utdid", "apdidToken", "w", "tid", "idfa", "gss", "gss2", "usb", "wi"};

    /* renamed from: b */
    public AbstractC8277b f25443b;

    /* renamed from: c */
    public Map<String, Object> f25444c;

    public C8278c(Context context, String str, String str2, String str3, String str4, String str5) {
        this();
        this.f25444c.put("apdid", str);
        this.f25444c.put("umid", str2);
        this.f25444c.put("utdid", str3);
        this.f25444c.put("tid", str4);
        this.f25444c.put("apdidToken", str5);
        this.f25444c.put(Constants.KEY_IMEI, C8258b.m31046a(context));
        this.f25444c.put(Constants.KEY_IMSI, C8258b.m31050b(context));
        this.f25444c.put("mac", C8258b.m31071l(context));
        this.f25444c.put("px", C8258b.m31065i(context));
        this.f25444c.put("w", C8258b.m31067j(context));
        this.f25444c.put("h", C8258b.m31069k(context));
        this.f25444c.put("idfa", "");
        this.f25444c.put("gss", C8259c.m31112o());
        this.f25444c.put("gss2", C8259c.m31113p());
        this.f25444c.put("usb", C8259c.m31115r());
        this.f25444c.put("wi", C8267e.m31132c(C8259c.m31114q()) ? "" : C8259c.m31114q());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.alipay.alipaysecuritysdk.rds.p106v2.p108b.AbstractC8277b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public JSONObject mo31140a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (String str : f25442a) {
            Object obj = this.f25444c.get(str);
            if (obj != null && (obj instanceof String)) {
                try {
                    jSONObject.put(str, obj);
                } catch (JSONException unused) {
                }
            } else if (obj != null && (obj instanceof AbstractC8277b)) {
                jSONObject.put(str, ((AbstractC8277b) obj).mo31140a());
            }
        }
        return jSONObject;
    }

    private C8278c() {
        this.f25444c = new HashMap();
    }
}
