package com.alipay.alipaysecuritysdk.rds.p106v2.p108b;

import android.content.Context;
import com.alipay.alipaysecuritysdk.common.collector.C8257a;
import com.alipay.alipaysecuritysdk.common.p102b.C8253b;
import com.alipay.alipaysecuritysdk.common.p105e.C8267e;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.alipaysecuritysdk.rds.v2.b.k */
/* loaded from: classes4.dex */
public final class C8286k extends AbstractC8277b {

    /* renamed from: a */
    public static final String[] f25476a = {DictionaryKeys.V2_APPVER, "ua", DictionaryKeys.V2_USER, DictionaryKeys.V2_APPNAME, DictionaryKeys.V2_SDKVER, DictionaryKeys.V2_SDKNAME, "pubkey", "appkey"};

    /* renamed from: b */
    public Map<String, Object> f25477b;

    /* renamed from: c */
    public AbstractC8277b f25478c;

    public C8286k(Context context, String str, String str2, String str3, String str4, String str5) {
        this();
        byte[] bArrM31042a = C8257a.m31042a(context, str5);
        this.f25477b.put(DictionaryKeys.V2_APPVER, str);
        this.f25477b.put(DictionaryKeys.V2_USER, str2);
        this.f25477b.put(DictionaryKeys.V2_APPNAME, str3);
        this.f25477b.put(DictionaryKeys.V2_SDKVER, "1.0.7.20160517");
        this.f25477b.put(DictionaryKeys.V2_SDKNAME, "APRdsSdk");
        this.f25477b.put("pubkey", C8253b.m31030a(bArrM31042a));
        this.f25477b.put("appkey", C8267e.m31132c(str4) ? "" : str4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.alipay.alipaysecuritysdk.rds.p106v2.p108b.AbstractC8277b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public JSONObject mo31140a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (String str : f25476a) {
            Object obj = this.f25477b.get(str);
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

    private C8286k() {
        this.f25477b = new HashMap();
    }
}
