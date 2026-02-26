package com.alipay.alipaysecuritysdk.common.p104d;

import android.content.Context;
import com.alipay.alipaysecuritysdk.common.p101a.C8251a;
import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import com.alipay.alipaysecuritysdk.common.p105e.C8267e;
import java.util.HashMap;

/* renamed from: com.alipay.alipaysecuritysdk.common.d.a */
/* loaded from: classes.dex */
public final class C8261a {
    /* renamed from: a */
    public static synchronized String m31118a(Context context, String str, String str2) {
        if (context != null) {
            if (!C8267e.m31132c(str) && !C8267e.m31132c(str2)) {
                try {
                    String strM31120a = C8262b.m31120a(context, str, str2, "");
                    if (C8267e.m31132c(strM31120a)) {
                        return null;
                    }
                    return C8251a.m31026b(C8251a.m31022a(), strM31120a);
                } catch (Throwable th2) {
                    C8256b.m31039a("SEC_SDK-tool", th2);
                    return null;
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public static synchronized void m31119a(Context context, String str, String str2, String str3) {
        if (C8267e.m31132c(str) || C8267e.m31132c(str2) || context == null) {
            return;
        }
        try {
            String strM31023a = C8251a.m31023a(C8251a.m31022a(), str3);
            HashMap map = new HashMap(1);
            map.put(str2, strM31023a);
            C8262b.m31121a(context, str, map);
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-tool", th2);
        }
    }
}
