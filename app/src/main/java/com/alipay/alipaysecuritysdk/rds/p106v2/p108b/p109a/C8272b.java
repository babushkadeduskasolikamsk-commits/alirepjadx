package com.alipay.alipaysecuritysdk.rds.p106v2.p108b.p109a;

import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.alipay.alipaysecuritysdk.common.p105e.C8264b;
import com.alipay.alipaysecuritysdk.common.p105e.C8267e;
import com.alipay.alipaysecuritysdk.rds.p106v2.p108b.AbstractC8277b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.alipaysecuritysdk.rds.v2.b.a.b */
/* loaded from: classes4.dex */
public final class C8272b extends AbstractC8277b {

    /* renamed from: a */
    public static final String[] f25429a = {"type", "pn", "cn", "et", "ad", "t", "seq", "num"};

    /* renamed from: b */
    private Map<String, Object> f25430b = new HashMap();

    /* renamed from: c */
    private List<Map<String, String>> f25431c = new ArrayList();

    public C8272b(String str, String str2, String str3, int i11) {
        this.f25430b.put("type", str3);
        this.f25430b.put("pn", C8267e.m31132c(str) ? "-" : str);
        this.f25430b.put("cn", C8267e.m31132c(str2) ? "-" : str2);
        this.f25430b.put("et", "ei");
        this.f25430b.put("ad", this.f25431c);
        this.f25430b.put("t", String.valueOf(System.currentTimeMillis()));
        this.f25430b.put("seq", String.valueOf(i11));
        this.f25430b.put("num", 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.alipay.alipaysecuritysdk.rds.p106v2.p108b.AbstractC8277b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public JSONObject mo31140a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Map<String, Object> map = this.f25430b;
        map.put("num", String.valueOf(map.get("num")));
        for (String str : f25429a) {
            Object obj = this.f25430b.get(str);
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
    public final synchronized void m31145a(String str) {
        this.f25430b.put("num", Integer.valueOf(((Integer) this.f25430b.get("num")).intValue() + 1));
        m31146b(str);
    }

    /* renamed from: b */
    public final synchronized void m31146b(String str) {
        HashMap map = new HashMap();
        map.put(ExperimentGroupDO.COLUMN_KEY, str);
        map.put("t", String.valueOf(System.currentTimeMillis()));
        this.f25431c.add(map);
    }
}
