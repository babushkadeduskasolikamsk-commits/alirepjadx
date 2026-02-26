package com.alibaba.aliexpress.painter.util;

import java.text.NumberFormat;
import java.util.Locale;

/* renamed from: com.alibaba.aliexpress.painter.util.i */
/* loaded from: classes4.dex */
public abstract class AbstractC4104i {
    /* renamed from: a */
    public static String m17326a(double d11, int i11) {
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        numberFormat.setMinimumFractionDigits(i11);
        numberFormat.setMaximumFractionDigits(i11);
        numberFormat.setGroupingUsed(false);
        return numberFormat.format(d11);
    }
}
