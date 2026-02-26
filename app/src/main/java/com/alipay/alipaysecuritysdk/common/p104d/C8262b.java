package com.alipay.alipaysecuritysdk.common.p104d;

import android.content.Context;
import android.content.SharedPreferences;
import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import java.util.Map;

/* renamed from: com.alipay.alipaysecuritysdk.common.d.b */
/* loaded from: classes.dex */
public final class C8262b {
    /* renamed from: a */
    public static void m31121a(Context context, String str, Map<String, String> map) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 0).edit();
        if (editorEdit != null) {
            for (String str2 : map.keySet()) {
                editorEdit.putString(str2, map.get(str2));
            }
            try {
                editorEdit.apply();
            } catch (Throwable th2) {
                C8256b.m31039a("SEC_SDK-apdid", th2);
            }
        }
    }

    /* renamed from: a */
    public static String m31120a(Context context, String str, String str2, String str3) {
        return context.getSharedPreferences(str, 0).getString(str2, str3);
    }
}
