package com.aliexpress.aer.delivery.address.util;

import android.content.Context;
import androidx.core.content.ContextCompat;
import androidx.view.result.AbstractC0467d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.delivery.address.util.d */
/* loaded from: classes4.dex */
public abstract class AbstractC5483d {
    /* renamed from: a */
    public static final boolean m22102a(Context context, String[] strArr) {
        for (String str : strArr) {
            if (ContextCompat.m6897a(context, str) != 0) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static final void m22103b(String[] permissions, AbstractC0467d launcher) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        launcher.m1256a(permissions);
    }

    /* renamed from: c */
    public static final void m22104c(Context context, String[] permissions, AbstractC0467d launcher, Function0 block) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(block, "block");
        if (m22102a(context, permissions)) {
            block.invoke();
        } else {
            m22103b(permissions, launcher);
        }
    }
}
