package com.google.android.material.internal;

import android.os.Build;
import com.adjust.sdk.Constants;
import java.util.Locale;
import org.android.agoo.common.AgooConstants;

/* renamed from: com.google.android.material.internal.i */
/* loaded from: classes5.dex */
public abstract class AbstractC10951i {
    /* renamed from: a */
    public static String m39138a() {
        String str = Build.MANUFACTURER;
        return str != null ? str.toLowerCase(Locale.ENGLISH) : "";
    }

    /* renamed from: b */
    public static boolean m39139b() {
        return m39140c() || m39142e();
    }

    /* renamed from: c */
    public static boolean m39140c() {
        return m39138a().equals("lge");
    }

    /* renamed from: d */
    public static boolean m39141d() {
        return m39138a().equals(AgooConstants.MESSAGE_SYSTEM_SOURCE_MEIZU);
    }

    /* renamed from: e */
    public static boolean m39142e() {
        return m39138a().equals(Constants.REFERRER_API_SAMSUNG);
    }
}
