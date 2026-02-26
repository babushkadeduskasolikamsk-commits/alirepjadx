package com.fusion.engine.utils;

import android.content.res.ColorStateList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.engine.utils.b */
/* loaded from: classes.dex */
public abstract class AbstractC8658b {
    /* renamed from: a */
    public static final ColorStateList m32793a(Long l11) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(l11 != null ? (int) l11.longValue() : 0);
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(...)");
        return colorStateListValueOf;
    }
}
