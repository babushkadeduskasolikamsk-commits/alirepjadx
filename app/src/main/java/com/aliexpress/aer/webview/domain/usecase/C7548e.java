package com.aliexpress.aer.webview.domain.usecase;

import android.os.Build;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: com.aliexpress.aer.webview.domain.usecase.e */
/* loaded from: classes4.dex */
public final class C7548e {
    /* renamed from: a */
    public final String m28597a() {
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        if (StringsKt.startsWith$default(MODEL, MANUFACTURER, false, 2, (Object) null)) {
            return MODEL;
        }
        return MANUFACTURER + " " + MODEL;
    }
}
