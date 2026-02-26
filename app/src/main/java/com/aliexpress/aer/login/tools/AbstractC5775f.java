package com.aliexpress.aer.login.tools;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* renamed from: com.aliexpress.aer.login.tools.f */
/* loaded from: classes4.dex */
public abstract class AbstractC5775f {
    /* renamed from: a */
    public static final String m23274a(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt.substringAfter(str, '@', "");
    }

    /* renamed from: b */
    public static final boolean m23275b(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new Regex("[a-zA-Z_@.]").containsMatchIn(str);
    }

    /* renamed from: c */
    public static final String m23276c(String str) throws IOException {
        Intrinsics.checkNotNullParameter(str, "<this>");
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (Character.isDigit(cCharAt)) {
                sb2.append(cCharAt);
            }
        }
        return sb2.toString();
    }

    /* renamed from: d */
    public static final String m23277d(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new Regex("[^a-zA-Z0-9_.@+-]").replace(str, "");
    }
}
