package io.appmetrica.analytics.impl;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import java.util.Locale;

/* renamed from: io.appmetrica.analytics.impl.be */
/* loaded from: classes6.dex */
public abstract class AbstractC16157be {

    /* renamed from: a */
    public static final SafePackageManager f47389a = new SafePackageManager();

    /* renamed from: b */
    public static final C16034Wd f47390b = new C16034Wd();

    /* renamed from: c */
    public static final C16058Xd f47391c = new C16058Xd();

    /* renamed from: d */
    public static final C16082Yd f47392d = new C16082Yd(2);

    /* renamed from: a */
    public static String m54640a(Locale locale) {
        String language = locale.getLanguage();
        String country = locale.getCountry();
        StringBuilder sb2 = new StringBuilder(language);
        if (AndroidUtils.isApiAchieved(21)) {
            String script = locale.getScript();
            if (!TextUtils.isEmpty(script)) {
                sb2.append('-');
                sb2.append(script);
            }
        }
        if (!TextUtils.isEmpty(country)) {
            sb2.append('_');
            sb2.append(country);
        }
        return sb2.toString();
    }

    /* renamed from: a */
    public static EnumC16131ae m54639a(ConnectivityManager connectivityManager) {
        NetworkInfo networkInfo;
        EnumC16131ae enumC16131ae = EnumC16131ae.UNDEFINED;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (!AndroidUtils.isApiAchieved(29) ? !(activeNetwork != null && ((networkInfo = connectivityManager.getNetworkInfo(activeNetwork)) == null || networkInfo.isConnected())) : activeNetwork == null) {
            return EnumC16131ae.OFFLINE;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        if (networkCapabilities != null) {
            for (Integer num : f47391c.f48296a.keySet()) {
                if (networkCapabilities.hasTransport(num.intValue())) {
                    return (EnumC16131ae) f47391c.m55208a(num);
                }
            }
        }
        return enumC16131ae;
    }
}
