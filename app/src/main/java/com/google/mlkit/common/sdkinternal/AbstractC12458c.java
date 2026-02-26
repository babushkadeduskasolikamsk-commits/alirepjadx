package com.google.mlkit.common.sdkinternal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import d00.C13892g;
import java.util.Locale;
import n00.AbstractC19281o;

/* renamed from: com.google.mlkit.common.sdkinternal.c */
/* loaded from: classes5.dex */
public abstract class AbstractC12458c {

    /* renamed from: a */
    public static final C13892g f37434a = new C13892g("CommonUtils", "");

    /* renamed from: a */
    public static String m44881a(Context context) {
        try {
            return String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException e11) {
            f37434a.m49284c("CommonUtils", "Exception thrown when trying to get app version ".concat(e11.toString()));
            return "";
        }
    }

    /* renamed from: b */
    public static String m44882b(Locale locale) {
        if (AbstractC19281o.m61934c()) {
            return locale.toLanguageTag();
        }
        StringBuilder sb2 = new StringBuilder(locale.getLanguage());
        if (!TextUtils.isEmpty(locale.getCountry())) {
            sb2.append("-");
            sb2.append(locale.getCountry());
        }
        if (!TextUtils.isEmpty(locale.getVariant())) {
            sb2.append("-");
            sb2.append(locale.getVariant());
        }
        return sb2.toString();
    }
}
