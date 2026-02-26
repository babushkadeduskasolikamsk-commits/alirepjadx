package com.alipay.alipaysecuritysdk.apdid.p097g;

import android.content.Context;
import android.content.SharedPreferences;
import com.alipay.alipaysecuritysdk.common.p101a.C8251a;
import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import com.alipay.alipaysecuritysdk.common.p104d.C8261a;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.alipay.alipaysecuritysdk.apdid.g.c */
/* loaded from: classes.dex */
public final class C8243c {
    /* renamed from: a */
    public static synchronized void m30979a(Context context, String str, String str2) {
        C8261a.m31119a(context, "openapi_file_pri", "openApi" + str, str2);
    }

    /* renamed from: b */
    public static synchronized void m30980b(Context context) {
        Map<String, ?> all = context.getSharedPreferences("openapi_file_pri", 0).getAll();
        Iterator<String> it = all.keySet().iterator();
        while (it.hasNext()) {
            C8251a.m31026b(C8251a.m31022a(), (String) all.get(it.next()));
        }
    }

    /* renamed from: a */
    public static synchronized String m30977a(Context context, String str) {
        return C8261a.m31118a(context, "openapi_file_pri", "openApi" + str);
    }

    /* renamed from: a */
    public static synchronized void m30978a(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("openapi_file_pri", 0).edit();
        if (editorEdit != null) {
            editorEdit.clear();
            try {
                editorEdit.apply();
            } catch (Throwable th2) {
                C8256b.m31039a("SEC_SDK-apdid", th2);
            }
        }
    }
}
