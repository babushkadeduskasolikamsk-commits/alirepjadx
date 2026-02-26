package io.appmetrica.analytics.impl;

import android.content.res.Configuration;
import android.os.LocaleList;
import java.util.ArrayList;
import java.util.Locale;

/* renamed from: io.appmetrica.analytics.impl.ub */
/* loaded from: classes6.dex */
public abstract class AbstractC16629ub {
    /* renamed from: a */
    public static final ArrayList m55477a(Configuration configuration) {
        ArrayList arrayList = new ArrayList();
        LocaleList locales = configuration.getLocales();
        if (locales != null) {
            int size = locales.size();
            for (int i11 = 0; i11 < size; i11++) {
                Locale locale = locales.get(i11);
                if (locale != null) {
                    arrayList.add(AbstractC16157be.m54640a(locale));
                }
            }
        }
        return arrayList;
    }
}
