package com.aliexpress.aer.delivery.address.util;

import android.content.res.Resources;
import android.util.TypedValue;
import androidx.constraintlayout.widget.C1496a;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.delivery.address.util.b */
/* loaded from: classes4.dex */
public abstract class AbstractC5481b {
    /* renamed from: a */
    public static final void m22100a(ConstraintLayout constraintLayout, Function1 block) {
        Intrinsics.checkNotNullParameter(constraintLayout, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        C1496a c1496a = new C1496a();
        c1496a.m6445j(constraintLayout);
        block.invoke(c1496a);
        c1496a.m6439d(constraintLayout);
    }

    /* renamed from: b */
    public static final int m22101b(Resources resources, float f11) {
        Intrinsics.checkNotNullParameter(resources, "<this>");
        return (int) TypedValue.applyDimension(1, f11, resources.getDisplayMetrics());
    }
}
