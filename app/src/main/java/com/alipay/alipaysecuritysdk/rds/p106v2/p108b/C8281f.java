package com.alipay.alipaysecuritysdk.rds.p106v2.p108b;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.alipaysecuritysdk.rds.v2.b.f */
/* loaded from: classes4.dex */
public final class C8281f extends AbstractC8277b {

    /* renamed from: a */
    public static final String[] f25449a = {"alipay", "taobao"};

    /* renamed from: b */
    private Map<String, Object> f25450b;

    public C8281f() {
        this((byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.alipay.alipaysecuritysdk.rds.p106v2.p108b.AbstractC8277b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public JSONObject mo31140a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (String str : f25449a) {
            Object obj = this.f25450b.get(str);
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

    private C8281f(byte b11) {
        this.f25450b = new HashMap();
    }
}
