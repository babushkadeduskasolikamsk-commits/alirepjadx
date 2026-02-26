package com.aliexpress.aer.webview.domain.usecase;

import android.graphics.Color;
import androidx.browser.customtabs.C0689a;
import androidx.browser.customtabs.CustomTabsIntent;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: com.aliexpress.aer.webview.domain.usecase.a */
/* loaded from: classes4.dex */
public final class C7544a {
    /* renamed from: a */
    public final CustomTabsIntent m28593a(String headerColorHex) {
        Intrinsics.checkNotNullParameter(headerColorHex, "headerColorHex");
        CustomTabsIntent.C0686a c0686a = new CustomTabsIntent.C0686a();
        c0686a.m2515f(true);
        C0689a.a aVar = new C0689a.a();
        if (!StringsKt.isBlank(headerColorHex)) {
            aVar.m2547e(Color.parseColor(headerColorHex));
        }
        c0686a.m2511b(aVar.m2543a());
        CustomTabsIntent customTabsIntentM2510a = c0686a.m2510a();
        Intrinsics.checkNotNullExpressionValue(customTabsIntentM2510a, "build(...)");
        return customTabsIntentM2510a;
    }
}
