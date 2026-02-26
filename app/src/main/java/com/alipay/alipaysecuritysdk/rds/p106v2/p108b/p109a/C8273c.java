package com.alipay.alipaysecuritysdk.rds.p106v2.p108b.p109a;

import com.alipay.alipaysecuritysdk.common.p105e.C8264b;
import com.alipay.alipaysecuritysdk.common.p105e.C8267e;
import com.alipay.alipaysecuritysdk.rds.p106v2.p108b.AbstractC8277b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.alipaysecuritysdk.rds.v2.b.a.c */
/* loaded from: classes4.dex */
public final class C8273c extends AbstractC8277b {

    /* renamed from: a */
    public static final String[] f25432a = {"type", "pn", "cn", "et", "ad", "t", "seq", "num"};

    /* renamed from: b */
    private Map<String, Object> f25433b = new HashMap();

    /* renamed from: c */
    private List<Map<String, String>> f25434c = new ArrayList();

    public C8273c(String str, String str2, String str3, int i11) {
        this.f25433b.put("type", str3);
        this.f25433b.put("pn", C8267e.m31132c(str) ? "-" : str);
        this.f25433b.put("cn", C8267e.m31132c(str2) ? "-" : str2);
        this.f25433b.put("et", "fc");
        this.f25433b.put("ad", this.f25434c);
        this.f25433b.put("t", String.valueOf(System.currentTimeMillis()));
        this.f25433b.put("seq", String.valueOf(i11));
        this.f25433b.put("num", 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.alipay.alipaysecuritysdk.rds.p106v2.p108b.AbstractC8277b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public JSONObject mo31140a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Map<String, Object> map = this.f25433b;
        map.put("num", String.valueOf(map.get("num")));
        for (String str : f25432a) {
            Object obj = this.f25433b.get(str);
            if (obj != null && (obj instanceof String)) {
                try {
                    jSONObject.put(str, obj);
                } catch (JSONException unused) {
                }
            } else if (obj != null && (obj instanceof AbstractC8277b)) {
                jSONObject.put(str, ((AbstractC8277b) obj).mo31140a());
            } else if (obj != null && (obj instanceof List)) {
                List listSubList = (List) obj;
                if (listSubList.size() > 20) {
                    listSubList = listSubList.subList(listSubList.size() - 20, listSubList.size());
                }
                jSONObject.put(str, C8264b.m31123a(listSubList));
            }
        }
        return jSONObject;
    }

    /* renamed from: a */
    public final synchronized void m31148a(boolean z11) {
        HashMap map = new HashMap();
        map.put("f", String.valueOf(z11));
        map.put("t", String.valueOf(System.currentTimeMillis()));
        this.f25434c.add(map);
    }

    /* renamed from: b */
    public final synchronized void m31149b(boolean z11) {
        this.f25433b.put("num", Integer.valueOf(((Integer) this.f25433b.get("num")).intValue() + 1));
        m31148a(z11);
    }
}
