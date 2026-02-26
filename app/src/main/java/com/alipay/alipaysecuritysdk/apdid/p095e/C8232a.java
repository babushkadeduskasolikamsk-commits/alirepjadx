package com.alipay.alipaysecuritysdk.apdid.p095e;

import android.content.Context;
import com.alipay.alipaysecuritysdk.apdid.bridge.JNIBridge;
import com.alipay.alipaysecuritysdk.apdid.p091a.C8222a;
import com.alipay.alipaysecuritysdk.common.collector.C8257a;
import com.alipay.alipaysecuritysdk.common.p105e.C8265c;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.alipaysecuritysdk.apdid.e.a */
/* loaded from: classes.dex */
public final class C8232a {
    /* renamed from: a */
    public static synchronized Map<String, String> m30956a(Context context, Map<String, String> map) {
        HashMap map2;
        String strM31124a = C8265c.m31124a(map, "appchannel");
        map2 = new HashMap(5);
        map2.put("AA1", context.getPackageName());
        map2.put("AA2", C8257a.m31041a(context));
        map2.put("AA3", "APPSecuritySDK-" + C8222a.m30936a().locale.getName());
        map2.put("AA4", "P5.0.6.20200512");
        map2.put("AA6", strM31124a);
        map2.put("AA13", JNIBridge.getNativeProp(context, "AA13", null));
        return map2;
    }
}
