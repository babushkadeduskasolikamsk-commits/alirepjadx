package androidx.core.os;

import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;

/* renamed from: androidx.core.os.f */
/* loaded from: classes3.dex */
public abstract class AbstractC1588f {

    /* renamed from: androidx.core.os.f$a */
    public static class a {
        /* renamed from: a */
        public static LocaleList m7076a(Configuration configuration) {
            return configuration.getLocales();
        }
    }

    /* renamed from: a */
    public static C1591i m7075a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? C1591i.m7086i(a.m7076a(configuration)) : C1591i.m7082a(configuration.locale);
    }
}
