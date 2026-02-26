package com.alipay.alipaysecuritysdk.rds.p106v2.p108b;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.alipaysecuritysdk.rds.v2.b.g */
/* loaded from: classes4.dex */
public final class C8282g extends AbstractC8277b {

    /* renamed from: a */
    public static final String[] f25451a = {"dev", "loc", "env", "usr"};

    /* renamed from: b */
    public Map<String, Object> f25452b;

    /* renamed from: c */
    public AbstractC8277b f25453c;

    /* renamed from: d */
    public AbstractC8277b f25454d;

    /* renamed from: e */
    public AbstractC8277b f25455e;

    /* renamed from: f */
    public AbstractC8277b f25456f;

    public C8282g() {
        this((byte) 0);
    }

    @Override // com.alipay.alipaysecuritysdk.rds.p106v2.p108b.AbstractC8277b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final JSONObject mo31140a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (String str : f25451a) {
            Object obj = this.f25452b.get(str);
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

    private C8282g(byte b11) {
        this.f25452b = new HashMap();
    }
}
