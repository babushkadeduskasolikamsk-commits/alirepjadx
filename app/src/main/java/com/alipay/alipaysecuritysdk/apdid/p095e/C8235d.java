package com.alipay.alipaysecuritysdk.apdid.p095e;

import android.content.Context;
import com.alipay.alipaysecuritysdk.apdid.bridge.JNIBridge;
import com.alipay.alipaysecuritysdk.common.collector.C8259c;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.alipaysecuritysdk.apdid.e.d */
/* loaded from: classes.dex */
public final class C8235d {
    /* renamed from: a */
    public static synchronized Map<String, String> m30960a(Context context) {
        HashMap map;
        try {
            map = new HashMap(18);
            map.put("AE1", C8259c.m31095a());
            map.put("AE2", C8259c.m31099b() ? "1" : "0");
            map.put("AE3", C8259c.m31097a(context) ? "1" : "0");
            map.put("AE4", C8259c.m31100c());
            map.put("AE5", C8259c.m31101d());
            map.put("AE6", C8259c.m31102e());
            map.put("AE7", C8259c.m31103f());
            map.put("AE8", C8259c.m31104g());
            map.put("AE9", C8259c.m31105h());
            map.put("AE10", C8259c.m31106i());
            map.put("AE11", C8259c.m31107j());
            map.put("AE12", C8259c.m31108k());
            map.put("AE13", C8259c.m31109l());
            map.put("AE14", C8259c.m31110m());
            map.put("AE15", C8259c.m31111n());
            map.put("AE20", JNIBridge.getNativeProp(context, "AE20", null));
            map.put("AE21", C8259c.m31116s());
        } catch (Throwable th2) {
            throw th2;
        }
        return map;
    }
}
