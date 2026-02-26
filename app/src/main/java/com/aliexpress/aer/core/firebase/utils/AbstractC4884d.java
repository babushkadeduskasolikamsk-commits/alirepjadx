package com.aliexpress.aer.core.firebase.utils;

import android.content.Intent;
import android.os.Bundle;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import p364kf.C17759a;
import s30.C21415i;

/* renamed from: com.aliexpress.aer.core.firebase.utils.d */
/* loaded from: classes4.dex */
public abstract class AbstractC4884d {
    /* renamed from: a */
    public static final void m20319a(Intent intent, WebViewCallLocationException exception) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(exception, "exception");
        intent.putExtra("WEB_VIEW_CALL_LOCATION_EXCEPTION", exception);
    }

    /* renamed from: b */
    public static final void m20320b(Bundle bundle, WebViewCallLocationException exception) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(exception, "exception");
        bundle.putSerializable("WEB_VIEW_CALL_LOCATION_EXCEPTION", exception);
    }

    /* renamed from: c */
    public static final void m20321c(Intent intent, WebViewKnownCallLocationException exception) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(exception, "exception");
        intent.putExtra("WEB_VIEW_CALL_LOCATION_EXCEPTION", exception);
    }

    /* renamed from: d */
    public static final void m20322d(String str, Intent intent) {
        String str2;
        if (C17759a.m57843g0()) {
            Serializable serializableExtra = intent != null ? intent.getSerializableExtra("WEB_VIEW_CALL_LOCATION_EXCEPTION") : null;
            Exception exc = serializableExtra instanceof Exception ? (Exception) serializableExtra : null;
            if (exc != null) {
                StackTraceElement stackTraceElement = exc.getStackTrace()[0];
                Intrinsics.checkNotNullExpressionValue(stackTraceElement, "get(...)");
                str2 = stackTraceElement.getClassName() + "#" + stackTraceElement.getMethodName();
            } else {
                str2 = "unknown";
            }
            if (str == null) {
                str = "undefined";
            }
            String str3 = "url: " + str + "; location: " + str2;
            C21415i c21415iM68740b = C21415i.m68740b();
            Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
            AbstractC4882b.m20318f(c21415iM68740b, new SimpleWebViewOpenException(str3, exc), null, 2, null);
        }
    }
}
