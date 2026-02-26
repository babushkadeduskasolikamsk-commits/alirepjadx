package com.aliexpress.common.util;

import android.app.Activity;
import java.util.HashMap;

/* renamed from: com.aliexpress.common.util.f */
/* loaded from: classes4.dex */
public abstract class AbstractC7864f {

    /* renamed from: a */
    public static boolean f24000a = true;

    /* renamed from: b */
    public static HashMap f24001b = new HashMap();

    /* renamed from: a */
    public static void m29446a(Activity activity) {
        if (activity == null || f24000a) {
            return;
        }
        activity.overridePendingTransition(0, 0);
    }
}
