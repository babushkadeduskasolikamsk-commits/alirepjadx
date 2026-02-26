package com.aliexpress.service.utils;

import android.text.TextUtils;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.regex.Pattern;

/* renamed from: com.aliexpress.service.utils.j */
/* loaded from: classes4.dex */
public abstract class AbstractC8191j {
    /* renamed from: a */
    public static String m30871a(double d11, int i11) {
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        numberFormat.setMinimumFractionDigits(i11);
        numberFormat.setMaximumFractionDigits(i11);
        numberFormat.setGroupingUsed(true);
        return numberFormat.format(d11);
    }

    /* renamed from: b */
    public static String m30872b(float f11, int i11) {
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        numberFormat.setMinimumFractionDigits(i11);
        numberFormat.setMaximumFractionDigits(i11);
        numberFormat.setGroupingUsed(true);
        return numberFormat.format(f11);
    }

    /* renamed from: c */
    public static boolean m30873c(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return Pattern.compile("[0-9]*").matcher(str).matches();
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }
}
