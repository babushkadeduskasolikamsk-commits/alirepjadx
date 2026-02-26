package com.alipay.alipaysecuritysdk.apdid.p096f;

import android.content.Context;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import com.alipay.alipaysecuritysdk.common.p104d.C8261a;
import com.alipay.alipaysecuritysdk.common.p105e.C8267e;
import com.taobao.p120dp.DeviceSecuritySDK;
import com.taobao.p120dp.client.IInitResultListener;

/* renamed from: com.alipay.alipaysecuritysdk.apdid.f.a */
/* loaded from: classes4.dex */
public final class C8237a {

    /* renamed from: a */
    private static volatile String f25347a = "";

    /* renamed from: b */
    private static volatile boolean f25348b = false;

    /* renamed from: a */
    public static /* synthetic */ boolean m30968a() {
        f25348b = true;
        return true;
    }

    /* renamed from: b */
    public static String m30969b(Context context) {
        String securityToken = "";
        try {
            f25348b = false;
            DeviceSecuritySDK.getInstance(context).initAsync("", 0, null, new IInitResultListener() { // from class: com.alipay.alipaysecuritysdk.apdid.f.a.1
                @Override // com.taobao.p120dp.client.IInitResultListener
                public final void onInitFinished(String str, int i11) {
                    C8237a.m30968a();
                }
            });
            for (int i11 = SecExceptionCode.SEC_ERROR_ORANGE; !f25348b && i11 > 0; i11 -= 10) {
                Thread.sleep(10L);
            }
            securityToken = DeviceSecuritySDK.getInstance(context).getSecurityToken();
        } catch (Throwable th2) {
            C8256b.m31038a("SEC_SDK-apdid", "umid request error", th2);
        }
        String strM30967a = m30967a(context, securityToken);
        if (C8267e.m31133d(strM30967a)) {
            C8261a.m31119a(context, "xxxwww_v2", "umidtk", strM30967a);
            f25347a = strM30967a;
        }
        return strM30967a;
    }

    /* renamed from: a */
    public static synchronized String m30966a(Context context) {
        try {
            if (C8267e.m31132c(f25347a)) {
                f25347a = C8261a.m31118a(context, "xxxwww_v2", "umidtk");
                if (C8267e.m31132c(f25347a)) {
                    String securityToken = "";
                    try {
                        securityToken = DeviceSecuritySDK.getInstance(context).getSecurityToken();
                    } catch (Throwable th2) {
                        C8256b.m31039a("SEC_SDK-apdid", th2);
                    }
                    f25347a = m30967a(context, securityToken);
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
        return f25347a;
    }

    /* renamed from: a */
    private static String m30967a(Context context, String str) {
        if (!C8267e.m31132c(str) && !C8267e.m31130a(str, "000000000000000000000000")) {
            return str;
        }
        String strM30970a = C8238b.m30970a(context);
        return ((strM30970a == null || !strM30970a.contains(WVUtils.URL_DATA_CHAR)) && !C8267e.m31132c(strM30970a)) ? strM30970a : "";
    }
}
