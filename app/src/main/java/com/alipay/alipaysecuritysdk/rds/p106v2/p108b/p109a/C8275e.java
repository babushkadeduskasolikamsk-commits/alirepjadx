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

/* renamed from: com.alipay.alipaysecuritysdk.rds.v2.b.a.e */
/* loaded from: classes4.dex */
public final class C8275e extends AbstractC8277b {

    /* renamed from: a */
    public static final String[] f25436a = {"type", "pn", "cn", "et", "ad", "t", "seq", "num"};

    /* renamed from: b */
    private Map<String, Object> f25437b = new HashMap();

    /* renamed from: c */
    private List<Map<String, String>> f25438c = new ArrayList();

    public C8275e(String str, String str2, int i11) {
        this.f25437b.put("type", str2);
        this.f25437b.put("pn", C8267e.m31132c(str) ? "-" : str);
        this.f25437b.put("cn", "-");
        this.f25437b.put("et", "pe");
        this.f25437b.put("ad", this.f25438c);
        this.f25437b.put("seq", String.valueOf(i11));
        this.f25437b.put("num", 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.alipay.alipaysecuritysdk.rds.p106v2.p108b.AbstractC8277b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public JSONObject mo31140a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Map<String, Object> map = this.f25437b;
        map.put("num", String.valueOf(map.get("num")));
        for (String str : f25436a) {
            Object obj = this.f25437b.get(str);
            if (obj != null && (obj instanceof String)) {
                try {
                    jSONObject.put(str, obj);
                } catch (JSONException unused) {
                }
            } else if (obj != null && (obj instanceof AbstractC8277b)) {
                jSONObject.put(str, ((AbstractC8277b) obj).mo31140a());
            } else if (obj != null && (obj instanceof Map)) {
                JSONObject jSONObject2 = new JSONObject();
                Map map2 = (Map) obj;
                for (String str2 : map2.keySet()) {
                    jSONObject2.put(str2, map2.get(str2));
                }
                jSONObject.put(str, jSONObject2);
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
    public final synchronized void m31153a(String str) {
        HashMap map = new HashMap();
        map.put("pr", str);
        map.put("t", String.valueOf(System.currentTimeMillis()));
        this.f25438c.add(map);
    }
}
