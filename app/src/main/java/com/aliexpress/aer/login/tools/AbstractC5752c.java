package com.aliexpress.aer.login.tools;

import java.net.URLEncoder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import sh.C21545a;

/* renamed from: com.aliexpress.aer.login.tools.c */
/* loaded from: classes4.dex */
public abstract class AbstractC5752c {
    /* renamed from: a */
    public static final String m23198a(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        String strEncode = URLEncoder.encode("https://" + C21545a.m69153a("mainDomain") + path, Charsets.UTF_8.name());
        return "https://" + C21545a.m69153a("webview") + "/new_inapp_browser/?url=" + strEncode;
    }
}
