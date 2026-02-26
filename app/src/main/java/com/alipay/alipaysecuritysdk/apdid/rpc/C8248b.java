package com.alipay.alipaysecuritysdk.apdid.rpc;

import android.content.Context;
import com.alipay.alipaysecuritysdk.apdid.bridge.JNIBridge;
import com.alipay.alipaysecuritysdk.apdid.p091a.C8222a;
import com.alipay.alipaysecuritysdk.apdid.p094d.C8230a;
import com.alipay.alipaysecuritysdk.apdid.p095e.C8236e;
import com.alipay.alipaysecuritysdk.apdid.p096f.C8237a;
import com.alipay.alipaysecuritysdk.apdid.p097g.C8239a;
import com.alipay.alipaysecuritysdk.apdid.p097g.C8244d;
import com.alipay.alipaysecuritysdk.apdid.p097g.p098a.C8240a;
import com.alipay.alipaysecuritysdk.apdid.rpc.model.p100a.C8249a;
import com.alipay.alipaysecuritysdk.apdid.rpc.model.p100a.C8250b;
import com.alipay.alipaysecuritysdk.apdid.rpc.p099a.C8247a;
import com.alipay.alipaysecuritysdk.common.p103c.C8255a;
import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import com.alipay.alipaysecuritysdk.common.p105e.C8265c;
import com.alipay.alipaysecuritysdk.common.p105e.C8267e;
import com.alipay.apmobilesecuritysdk.face.Configuration;
import com.taobao.accs.AccsClientConfig;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.alipaysecuritysdk.apdid.rpc.b */
/* loaded from: classes.dex */
public final class C8248b {
    /* renamed from: a */
    public static C8250b m31016a(Context context, int i11, Map<String, String> map) {
        C8249a c8249aM31015a;
        Configuration configurationM30936a = C8222a.m30936a();
        C8247a c8247a = new C8247a(context, configurationM30936a.gateway, configurationM30936a.headers);
        if (i11 == 0) {
            try {
                c8249aM31015a = m31015a(context, map);
            } catch (Exception e11) {
                C8255a.m31033a("rpc_request", "failed", e11.getMessage());
                C8256b.m31038a("SEC_SDK-apdid", "send device data error", e11);
                return null;
            }
        } else {
            c8249aM31015a = null;
        }
        if (i11 == 1) {
            if (map == null) {
                c8249aM31015a = null;
            } else {
                C8249a c8249a = new C8249a();
                c8249a.f25370a = ConstantDeviceInfo.APP_PLATFORM;
                c8249a.f25372c = C8230a.m30953a(context, map.get("appName"));
                HashMap map2 = new HashMap(2);
                map2.put("dynamicTrace", map.get("dynamicTrace"));
                map2.put("dynamicNum", map.get("dynamicNum"));
                c8249a.f25380k = map2;
                HashMap map3 = new HashMap();
                map3.put("dynamicData", map.get("dynamicData"));
                c8249a.f25379j = map3;
                c8249aM31015a = c8249a;
            }
        }
        C8250b c8250bMo31014a = c8247a.mo31014a(c8249aM31015a);
        c8250bMo31014a.toString();
        return c8250bMo31014a;
    }

    /* renamed from: a */
    private static C8249a m31015a(Context context, Map<String, String> map) {
        C8249a c8249a = new C8249a();
        String strM31124a = C8265c.m31124a(map, "appName");
        String strM31124a2 = C8265c.m31124a(map, "sessionId");
        String strM31124a3 = C8265c.m31124a(map, "rpcVersion");
        String strM30953a = C8230a.m30953a(context, strM31124a);
        String strM30991d = C8244d.m30991d(context);
        c8249a.f25373d = C8222a.m30936a().needUmid ? C8237a.m30966a(context) : "";
        c8249a.f25374e = strM30991d;
        c8249a.f25370a = ConstantDeviceInfo.APP_PLATFORM;
        c8249a.f25378i = strM31124a3;
        if (C8267e.m31133d(strM31124a2)) {
            c8249a.f25372c = strM31124a2;
        } else {
            c8249a.f25372c = strM30953a;
        }
        C8240a c8240aM30975c = C8239a.m30975c(context);
        if (c8240aM30975c != null) {
            String str = c8240aM30975c.f25349a;
            c8249a.f25371b = str;
            c8249a.f25376g = str;
            c8249a.f25377h = c8240aM30975c.f25351c;
        }
        Map<String, String> mapM30962a = C8236e.m30962a(context, map);
        if (C8222a.m30936a().secret != null) {
            try {
                String strM31134e = C8267e.m31134e(JNIBridge.aesEncrypt(C8265c.m31125a(mapM30962a).toString()));
                HashMap map2 = new HashMap(2);
                map2.put(AccsClientConfig.DEFAULT_CONFIGTAG, strM31134e);
                map2.put("wbType", C8222a.m30936a().secret);
                c8249a.f25379j = map2;
                return c8249a;
            } catch (Throwable th2) {
                C8256b.m31039a("SEC_SDK-apdid", th2);
            }
        }
        c8249a.f25379j = mapM30962a;
        return c8249a;
    }
}
