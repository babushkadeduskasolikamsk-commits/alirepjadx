package com.p117my.tracker.obfuscated;

import android.content.Context;
import android.text.TextUtils;
import java.util.UUID;

/* renamed from: com.my.tracker.obfuscated.x0 */
/* loaded from: classes.dex */
public final class C12736x0 {

    /* renamed from: a */
    private static volatile String f38413a;

    /* renamed from: a */
    public static String m46496a(Context context) {
        String strM46121i;
        String str = f38413a;
        if (str != null) {
            return str;
        }
        synchronized (C12736x0.class) {
            try {
                strM46121i = f38413a;
                if (strM46121i == null) {
                    strM46121i = C12688l0.m46097a(context).m46121i();
                    if (TextUtils.isEmpty(strM46121i)) {
                        strM46121i = UUID.randomUUID().toString();
                        C12688l0.m46097a(context).m46126k(strM46121i);
                        f38413a = strM46121i;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return strM46121i;
    }
}
