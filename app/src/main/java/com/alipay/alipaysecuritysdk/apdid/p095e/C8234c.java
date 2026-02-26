package com.alipay.alipaysecuritysdk.apdid.p095e;

import android.content.Context;
import com.alipay.alipaysecuritysdk.apdid.bridge.JNIBridge;
import com.alipay.alipaysecuritysdk.apdid.p097g.C8242b;
import com.alipay.alipaysecuritysdk.apdid.p097g.p098a.C8241b;
import com.alipay.alipaysecuritysdk.common.collector.C8258b;
import com.alipay.alipaysecuritysdk.common.p102b.C8254c;
import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import com.alipay.alipaysecuritysdk.common.p104d.C8261a;
import com.alipay.alipaysecuritysdk.common.p105e.C8267e;
import com.taobao.accs.common.Constants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alipay.alipaysecuritysdk.apdid.e.c */
/* loaded from: classes.dex */
public final class C8234c {
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* renamed from: a */
    public static Map<String, String> m30958a(Context context) throws JSONException {
        String str;
        String str2;
        HashMap map = new HashMap();
        C8241b c8241bM30976a = C8242b.m30976a(context);
        String strM31046a = C8258b.m31046a(context);
        String strM31050b = C8258b.m31050b(context);
        String strM31071l = C8258b.m31071l(context);
        String strM31077o = C8258b.m31077o(context);
        String strM31075n = C8258b.m31075n(context);
        String nativeProp = JNIBridge.getNativeProp(context, "AD102", null);
        String nativeProp2 = JNIBridge.getNativeProp(context, "AD104", "");
        String nativeProp3 = JNIBridge.getNativeProp(context, "AD108", null);
        String nativeProp4 = JNIBridge.getNativeProp(context, "dynData", "145");
        if (c8241bM30976a != null) {
            if (C8267e.m31132c(strM31046a)) {
                strM31046a = C8267e.m31134e(c8241bM30976a.f25354a);
            }
            if (C8267e.m31132c(strM31050b)) {
                strM31050b = C8267e.m31134e(c8241bM30976a.f25355b);
            }
            if (C8267e.m31132c(strM31071l)) {
                strM31071l = C8267e.m31134e(c8241bM30976a.f25356c);
            }
            if (C8267e.m31132c(strM31077o)) {
                strM31077o = C8267e.m31134e(c8241bM30976a.f25357d);
            }
            if (C8267e.m31132c(strM31075n)) {
                strM31075n = C8267e.m31134e(c8241bM30976a.f25358e);
            }
        }
        String str3 = strM31046a;
        String str4 = strM31050b;
        String str5 = strM31071l;
        String str6 = strM31077o;
        String str7 = strM31075n;
        C8241b c8241b = new C8241b(str3, str4, str5, str6, str7);
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                str2 = nativeProp4;
                str = nativeProp3;
                try {
                    jSONObject.put(Constants.KEY_IMEI, C8267e.m31134e(c8241b.f25354a));
                    jSONObject.put(Constants.KEY_IMSI, C8267e.m31134e(c8241b.f25355b));
                    jSONObject.put("mac", C8267e.m31134e(c8241b.f25356c));
                    jSONObject.put("bluetoothmac", C8267e.m31134e(c8241b.f25357d));
                    jSONObject.put("gsi", C8267e.m31134e(c8241b.f25358e));
                    C8261a.m31119a(context, "device_feature_prefs_name", "device_feature_prefs_key", jSONObject.toString());
                } catch (Exception e11) {
                    e = e11;
                    C8256b.m31039a("SEC_SDK-apdid", e);
                    map.put("AD1", str3);
                    map.put("AD2", str4);
                    map.put("AD3", C8258b.m31061g(context));
                    map.put("AD5", C8258b.m31065i(context));
                    map.put("AD6", C8258b.m31067j(context));
                    map.put("AD7", C8258b.m31069k(context));
                    map.put("AD8", str5);
                    map.put("AD9", C8258b.m31073m(context));
                    map.put("AD10", str7);
                    map.put("AD11", C8258b.m31052c());
                    map.put("AD12", C8258b.m31056e());
                    map.put("AD13", C8258b.m31058f());
                    map.put("AD14", C8258b.m31062h());
                    map.put("AD15", C8258b.m31064i());
                    map.put("AD16", C8258b.m31066j());
                    map.put("AD18", str6);
                    map.put("AD19", C8258b.m31079p(context));
                    map.put("AD20", C8258b.m31068k());
                    map.put("AD23", C8258b.m31083r(context));
                    map.put("AD24", C8254c.m31032a(C8258b.m31063h(context)));
                    map.put("AD26", C8258b.m31059f(context));
                    map.put("AD27", C8258b.m31078p());
                    map.put("AD28", C8258b.m31082r());
                    map.put("AD29", C8258b.m31086t());
                    map.put("AD30", C8258b.m31080q());
                    map.put("AD31", C8258b.m31084s());
                    map.put("AD32", String.valueOf(C8258b.m31088u()));
                    map.put("AD33", C8258b.m31076o());
                    map.put("AD34", C8258b.m31087t(context));
                    map.put("AD35", C8258b.m31089u(context));
                    map.put("AD36", C8258b.m31085s(context));
                    map.put("AD37", C8258b.m31074n());
                    map.put("AD38", C8258b.m31072m());
                    map.put("AD39", C8258b.m31053c(context));
                    map.put("AD40", C8258b.m31055d(context));
                    map.put("AD41", C8258b.m31044a());
                    map.put("AD42", C8258b.m31049b());
                    map.put("AD100", C8258b.m31054d());
                    map.put("AD102", nativeProp);
                    map.put("AD104", nativeProp2);
                    map.put("AD107", m30959b(context));
                    map.put("AD108", str);
                    map.put("AD111", str2);
                    map.put("AL3", C8258b.m31081q(context));
                    return map;
                }
            } catch (Exception e12) {
                e = e12;
                str = nativeProp3;
                str2 = nativeProp4;
            }
        } else {
            str = nativeProp3;
            str2 = nativeProp4;
        }
        map.put("AD1", str3);
        map.put("AD2", str4);
        map.put("AD3", C8258b.m31061g(context));
        map.put("AD5", C8258b.m31065i(context));
        map.put("AD6", C8258b.m31067j(context));
        map.put("AD7", C8258b.m31069k(context));
        map.put("AD8", str5);
        map.put("AD9", C8258b.m31073m(context));
        map.put("AD10", str7);
        map.put("AD11", C8258b.m31052c());
        map.put("AD12", C8258b.m31056e());
        map.put("AD13", C8258b.m31058f());
        map.put("AD14", C8258b.m31062h());
        map.put("AD15", C8258b.m31064i());
        map.put("AD16", C8258b.m31066j());
        map.put("AD18", str6);
        map.put("AD19", C8258b.m31079p(context));
        map.put("AD20", C8258b.m31068k());
        map.put("AD23", C8258b.m31083r(context));
        map.put("AD24", C8254c.m31032a(C8258b.m31063h(context)));
        map.put("AD26", C8258b.m31059f(context));
        map.put("AD27", C8258b.m31078p());
        map.put("AD28", C8258b.m31082r());
        map.put("AD29", C8258b.m31086t());
        map.put("AD30", C8258b.m31080q());
        map.put("AD31", C8258b.m31084s());
        map.put("AD32", String.valueOf(C8258b.m31088u()));
        map.put("AD33", C8258b.m31076o());
        map.put("AD34", C8258b.m31087t(context));
        map.put("AD35", C8258b.m31089u(context));
        map.put("AD36", C8258b.m31085s(context));
        map.put("AD37", C8258b.m31074n());
        map.put("AD38", C8258b.m31072m());
        map.put("AD39", C8258b.m31053c(context));
        map.put("AD40", C8258b.m31055d(context));
        map.put("AD41", C8258b.m31044a());
        map.put("AD42", C8258b.m31049b());
        map.put("AD100", C8258b.m31054d());
        map.put("AD102", nativeProp);
        map.put("AD104", nativeProp2);
        map.put("AD107", m30959b(context));
        map.put("AD108", str);
        map.put("AD111", str2);
        map.put("AL3", C8258b.m31081q(context));
        return map;
    }

    /* renamed from: b */
    private static String m30959b(Context context) {
        try {
            return String.valueOf(C8267e.m31129a(JNIBridge.getNativeProp(context, "AD107", null)));
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-apdid", th2);
            return "0";
        }
    }
}
