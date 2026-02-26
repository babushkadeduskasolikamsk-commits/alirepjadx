package com.alipay.alipaysecuritysdk.rds.p106v2.p108b;

import android.content.Context;
import com.alipay.alipaysecuritysdk.common.collector.C8258b;
import com.alipay.alipaysecuritysdk.common.collector.C8259c;
import com.taobao.accs.common.Constants;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.alipaysecuritysdk.rds.v2.b.d */
/* loaded from: classes4.dex */
public final class C8279d extends AbstractC8277b {

    /* renamed from: a */
    public static final String[] f25445a = {"asdk", "board", Constants.KEY_BRAND, "device", "displayid", "em", CommonUrlParts.MANUFACTURER, "model", "name", "incremental", Constants.KEY_OS_VERSION, "qemu", "osRelease", "kerver", "root", "tags", "processor", "pf", "pn", "pm"};

    /* renamed from: b */
    private Map<String, Object> f25446b;

    public C8279d(Context context) {
        this();
        this.f25446b.put("asdk", C8259c.m31109l());
        this.f25446b.put("board", C8259c.m31100c());
        this.f25446b.put(Constants.KEY_BRAND, C8259c.m31101d());
        this.f25446b.put("device", C8259c.m31102e());
        this.f25446b.put("displayid", C8259c.m31103f());
        this.f25446b.put("em", C8259c.m31097a(context) ? MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES : "false");
        this.f25446b.put(CommonUrlParts.MANUFACTURER, C8259c.m31105h());
        this.f25446b.put("model", C8259c.m31106i());
        this.f25446b.put("name", C8259c.m31107j());
        this.f25446b.put("incremental", C8259c.m31104g());
        this.f25446b.put(Constants.KEY_OS_VERSION, C8259c.m31095a());
        this.f25446b.put("qemu", C8259c.m31111n());
        this.f25446b.put("osRelease", C8259c.m31108k());
        this.f25446b.put("kerver", C8258b.m31070l());
        this.f25446b.put("root", C8259c.m31099b() ? MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES : "false");
        this.f25446b.put("tags", C8259c.m31110m());
        this.f25446b.put("processor", C8258b.m31060g());
        this.f25446b.put("pf", C8258b.m31058f());
        this.f25446b.put("pn", C8258b.m31056e());
        this.f25446b.put("pm", C8258b.m31054d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.alipay.alipaysecuritysdk.rds.p106v2.p108b.AbstractC8277b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public JSONObject mo31140a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (String str : f25445a) {
            Object obj = this.f25446b.get(str);
            if (obj != null && (obj instanceof String)) {
                try {
                    jSONObject.put(str, obj);
                } catch (JSONException unused) {
                }
            }
        }
        return jSONObject;
    }

    private C8279d() {
        this.f25446b = new HashMap();
    }
}
