package com.aliexpress.aer.login.tools.otp;

import android.content.Context;
import androidx.core.content.ContextCompat;
import androidx.view.result.AbstractC0467d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.login.tools.otp.f */
/* loaded from: classes4.dex */
public abstract class AbstractC5785f {
    /* renamed from: a */
    public static final boolean m23324a(Context context, String[] strArr) {
        for (String str : strArr) {
            if (ContextCompat.m6897a(context, str) != 0) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static final void m23325b(String[] permissions, AbstractC0467d abstractC0467d) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        if (abstractC0467d != null) {
            abstractC0467d.m1256a(permissions);
        }
    }

    /* renamed from: c */
    public static final void m23326c(Context context, String[] permissions, AbstractC0467d abstractC0467d, Function0 listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (m23324a(context, permissions)) {
            listener.invoke();
        } else {
            m23325b(permissions, abstractC0467d);
        }
    }
}
