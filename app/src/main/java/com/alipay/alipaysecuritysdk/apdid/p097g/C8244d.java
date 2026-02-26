package com.alipay.alipaysecuritysdk.apdid.p097g;

import android.content.Context;
import android.content.SharedPreferences;
import com.alipay.alipaysecuritysdk.common.p102b.C8253b;
import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import com.alipay.alipaysecuritysdk.common.p104d.C8261a;
import com.alipay.alipaysecuritysdk.common.p104d.C8262b;
import com.alipay.alipaysecuritysdk.common.p105e.C8267e;
import java.util.Map;
import java.util.UUID;

/* renamed from: com.alipay.alipaysecuritysdk.apdid.g.d */
/* loaded from: classes.dex */
public class C8244d {

    /* renamed from: a */
    private static String f25359a = "";

    /* renamed from: a */
    public static void m30982a(Context context, String str) {
        m30984a(context, "update_time_interval", str);
    }

    /* renamed from: b */
    public static void m30988b(Context context, String str) {
        m30984a(context, "last_machine_boot_time", str);
    }

    /* renamed from: c */
    public static void m30990c(Context context, String str) {
        m30984a(context, "last_apdid_env", str);
    }

    /* renamed from: d */
    public static void m30992d(Context context, String str) {
        m30984a(context, "dynamic_key", str);
    }

    /* renamed from: e */
    public static void m30994e(Context context, String str) {
        m30984a(context, "webrtc_url", str);
    }

    /* renamed from: f */
    public static void m30996f(Context context, String str) {
        m30984a(context, "apse_degrade", str);
    }

    /* renamed from: g */
    public static long m30997g(Context context, String str) {
        try {
            String strM31118a = C8261a.m31118a(context, "vkeyid_settings", "vkey_valid" + str);
            if (C8267e.m31132c(strM31118a)) {
                return 0L;
            }
            return Long.parseLong(strM31118a);
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-tool", th2);
            return 0L;
        }
    }

    /* renamed from: a */
    public static long m30981a(Context context) {
        String strM31118a = C8261a.m31118a(context, "vkeyid_settings", "update_time_interval");
        if (C8267e.m31133d(strM31118a)) {
            try {
                return Long.parseLong(strM31118a);
            } catch (Exception e11) {
                C8256b.m31039a("SEC_SDK-tool", e11);
            }
        }
        return 86400000L;
    }

    /* renamed from: b */
    public static String m30987b(Context context) {
        return C8261a.m31118a(context, "vkeyid_settings", "last_apdid_env");
    }

    /* renamed from: c */
    public static String m30989c(Context context) {
        return C8261a.m31118a(context, "vkeyid_settings", "agent_switch");
    }

    /* renamed from: d */
    public static String m30991d(Context context) {
        return C8261a.m31118a(context, "vkeyid_settings", "dynamic_key");
    }

    /* renamed from: e */
    public static String m30993e(Context context) {
        return C8261a.m31118a(context, "vkeyid_settings", "apse_degrade");
    }

    /* renamed from: f */
    public static String m30995f(Context context) {
        String str;
        SharedPreferences.Editor editorEdit;
        synchronized (C8244d.class) {
            try {
                if (C8267e.m31132c(f25359a)) {
                    String strM31120a = C8262b.m31120a(context, "alipay_vkey_random", "random", "");
                    f25359a = strM31120a;
                    if (C8267e.m31132c(strM31120a)) {
                        String strM31029a = C8253b.m31029a(UUID.randomUUID().toString());
                        f25359a = strM31029a;
                        if (strM31029a != null && (editorEdit = context.getSharedPreferences("alipay_vkey_random", 0).edit()) != null) {
                            editorEdit.putString("random", strM31029a);
                            try {
                                editorEdit.apply();
                            } catch (Throwable th2) {
                                C8256b.m31039a("SEC_SDK-apdid", th2);
                            }
                        }
                    }
                }
                str = f25359a;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return str;
    }

    /* renamed from: a */
    public static void m30986a(Context context, boolean z11) {
        m30984a(context, "log_switch", z11 ? "1" : "0");
    }

    /* renamed from: a */
    private static void m30984a(Context context, String str, String str2) {
        C8261a.m31119a(context, "vkeyid_settings", str, str2);
    }

    /* renamed from: a */
    public static void m30983a(Context context, String str, long j11) {
        C8261a.m31119a(context, "vkeyid_settings", "vkey_valid" + str, String.valueOf(j11));
    }

    /* renamed from: a */
    public static void m30985a(Context context, Map<String, String> map) {
        if (map == null) {
            return;
        }
        if (map.containsKey("timeInternal")) {
            m30984a(context, "update_time_interval", map.get("timeInternal"));
        } else {
            m30984a(context, "update_time_interval", "");
        }
        if (map.containsKey("webrtcUrl")) {
            m30984a(context, "webrtc_url", map.get("webrtcUrl"));
        } else {
            m30984a(context, "webrtc_url", "");
        }
        if (map.containsKey("agentUrl")) {
            m30984a(context, "agent_switch", map.get("agentUrl"));
        } else {
            m30984a(context, "agent_switch", "");
        }
        if (map.containsKey("apse_degrade")) {
            m30984a(context, "apse_degrade", map.get("apse_degrade"));
        } else {
            m30984a(context, "apse_degrade", "");
        }
    }
}
