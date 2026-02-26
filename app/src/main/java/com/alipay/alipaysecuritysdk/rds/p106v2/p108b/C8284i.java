package com.alipay.alipaysecuritysdk.rds.p106v2.p108b;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.alipaysecuritysdk.rds.v2.b.i */
/* loaded from: classes4.dex */
public final class C8284i extends AbstractC8277b {

    /* renamed from: a */
    public static final String[] f25467a = {"appKey", "t", "wua"};

    /* renamed from: b */
    private Map<String, Object> f25468b;

    public C8284i() {
        this((byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.alipay.alipaysecuritysdk.rds.p106v2.p108b.AbstractC8277b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public JSONObject mo31140a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (String str : f25467a) {
            Object obj = this.f25468b.get(str);
            if (obj != null && (obj instanceof String)) {
                try {
                    jSONObject.put(str, obj);
                } catch (JSONException unused) {
                }
            }
        }
        return jSONObject;
    }

    private C8284i(byte b11) {
        this.f25468b = new HashMap();
    }
}
