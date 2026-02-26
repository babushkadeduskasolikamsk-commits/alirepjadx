package com.aliexpress.aer.webview.domain.usecase;

import androidx.browser.customtabs.C0689a;
import androidx.browser.customtabs.CustomTabsIntent;
import com.p125uc.webview.export.extension.UCExtension;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.webview.domain.usecase.b */
/* loaded from: classes4.dex */
public final class C7545b {
    /* renamed from: a */
    public final CustomTabsIntent m28594a() {
        CustomTabsIntent.C0686a c0686aM2513d = new CustomTabsIntent.C0686a().m2513d(2);
        C0689a.a aVar = new C0689a.a();
        aVar.m2545c(UCExtension.EXTEND_INPUT_TYPE_MASK);
        aVar.m2544b(UCExtension.EXTEND_INPUT_TYPE_MASK);
        aVar.m2546d(UCExtension.EXTEND_INPUT_TYPE_MASK);
        aVar.m2547e(UCExtension.EXTEND_INPUT_TYPE_MASK);
        CustomTabsIntent customTabsIntentM2510a = c0686aM2513d.m2511b(aVar.m2543a()).m2510a();
        Intrinsics.checkNotNullExpressionValue(customTabsIntentM2510a, "build(...)");
        return customTabsIntentM2510a;
    }
}
