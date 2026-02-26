package com.fusion.engine.utils;

import android.content.Context;
import android.content.res.Configuration;
import android.util.DisplayMetrics;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* renamed from: com.fusion.engine.utils.q */
/* loaded from: classes.dex */
public final class C8673q {

    /* renamed from: a */
    public static final C8673q f26830a = new C8673q();

    /* renamed from: a */
    public final double m32822a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getDisplayMetrics().density;
    }

    /* renamed from: b */
    public final int m32823b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Configuration configuration = context.getResources().getConfiguration();
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (displayMetrics == null) {
            return 0;
        }
        Integer numValueOf = configuration != null ? Integer.valueOf(configuration.orientation) : null;
        return (numValueOf != null && numValueOf.intValue() == 1) ? RangesKt.coerceAtMost(displayMetrics.widthPixels, displayMetrics.heightPixels) : (numValueOf != null && numValueOf.intValue() == 2) ? RangesKt.coerceAtLeast(displayMetrics.widthPixels, displayMetrics.heightPixels) : RangesKt.coerceAtMost(displayMetrics.widthPixels, displayMetrics.heightPixels);
    }
}
