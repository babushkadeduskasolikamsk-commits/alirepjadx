package com.alipay.alipaysecuritysdk.apdid.p095e;

import android.content.Context;
import com.alipay.alipaysecuritysdk.apdid.p093c.C8228b;
import com.alipay.alipaysecuritysdk.apdid.p097g.C8244d;
import com.alipay.alipaysecuritysdk.common.p105e.C8265c;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.alipaysecuritysdk.apdid.e.b */
/* loaded from: classes.dex */
public final class C8233b {
    /* renamed from: a */
    public static synchronized Map<String, String> m30957a(Context context, Map<String, String> map) {
        HashMap map2;
        map2 = new HashMap(10);
        String strM31124a = C8265c.m31124a(map, "tid");
        String strM31124a2 = C8265c.m31124a(map, "utdid");
        String strM31124a3 = C8265c.m31124a(map, "userId");
        String strM31124a4 = C8265c.m31124a(map, "appName");
        String strM31124a5 = C8265c.m31124a(map, "appKeyClient");
        String strM31124a6 = C8265c.m31124a(map, "tmxSessionId");
        String strM31124a7 = C8265c.m31124a(map, "sessionId");
        String strM31124a8 = C8265c.m31124a(map, APSecuritySdk.KEY_ENCODE_UMID);
        String strM31124a9 = C8265c.m31124a(map, "forceReport");
        String strM30995f = C8244d.m30995f(context);
        map2.put("AC1", strM31124a);
        map2.put("AC2", strM31124a2);
        map2.put("AC3", "");
        map2.put("AC4", strM30995f);
        map2.put("AC5", strM31124a3);
        map2.put("AC6", strM31124a6);
        map2.put("AC7", C8228b.m30950a(context));
        map2.put("AC8", strM31124a4);
        map2.put("AC9", strM31124a5);
        map2.put("AC10", strM31124a7);
        map2.put("AC13", strM31124a9);
        map2.put("AC14", strM31124a8);
        return map2;
    }
}
