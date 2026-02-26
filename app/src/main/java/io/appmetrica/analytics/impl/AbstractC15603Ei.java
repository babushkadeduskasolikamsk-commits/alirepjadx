package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.AppMetrica;
import io.appmetrica.analytics.BuildConfig;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.regex.Pattern;

/* renamed from: io.appmetrica.analytics.impl.Ei */
/* loaded from: classes6.dex */
public abstract class AbstractC15603Ei {

    /* renamed from: a */
    public static final Pattern f46066a = Pattern.compile(".*at io\\.appmetrica\\.analytics\\.push\\.*");

    /* renamed from: b */
    public static final Pattern f46067b = Pattern.compile(".*at io\\.appmetrica\\.analytics\\.(?!push)");

    /* renamed from: a */
    public static String m53782a() {
        StringBuilder sb2 = new StringBuilder(BuildConfig.SDK_BUILD_FLAVOR);
        if (!TextUtils.isEmpty(BuildConfig.SDK_DEPENDENCY)) {
            sb2.append("_binary");
        }
        if (!TextUtils.isEmpty("")) {
            sb2.append("_");
        }
        return sb2.toString();
    }

    /* renamed from: b */
    public static void m53783b() {
        StringUtils.capitalize("release");
        AppMetrica.getLibraryApiLevel();
    }
}
