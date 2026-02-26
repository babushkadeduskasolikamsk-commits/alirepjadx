package com.yandex.authsdk.internal;

import java.util.Locale;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: com.yandex.authsdk.internal.c */
/* loaded from: classes5.dex */
public abstract class AbstractC13390c {

    /* renamed from: a */
    public static final Map f40074a = MapsKt.mapOf(TuplesKt.m57998to("be", "by"), TuplesKt.m57998to("tr", "com.tr"), TuplesKt.m57998to("be", "by"), TuplesKt.m57998to("tr", "com.tr"), TuplesKt.m57998to("kk", "kz"), TuplesKt.m57998to("et", "ru"), TuplesKt.m57998to("hy", "ru"), TuplesKt.m57998to("ka", "ru"), TuplesKt.m57998to("ru", "ru"), TuplesKt.m57998to("uk", "ua"));

    /* renamed from: a */
    public static final String m47836a(String baseHost, Locale locale) {
        Intrinsics.checkNotNullParameter(baseHost, "baseHost");
        Intrinsics.checkNotNullParameter(locale, "locale");
        String str = (String) f40074a.get(locale.getLanguage());
        if (str == null) {
            str = "com";
        }
        return new Regex("ru$").replace(baseHost, str);
    }
}
