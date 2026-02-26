package com.alibaba.felin.optional.preferencecompat;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import p549ra.AbstractC20712b;

/* renamed from: com.alibaba.felin.optional.preferencecompat.b */
/* loaded from: classes4.dex */
public abstract class AbstractC4474b {

    /* renamed from: a */
    public static final int f15924a = Color.parseColor("#009688");

    /* renamed from: a */
    public static boolean m18795a() {
        return true;
    }

    /* renamed from: b */
    public static int m18796b(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{m18795a() ? R.attr.colorAccent : AbstractC20712b.f60978a, AbstractC20712b.f61003z});
        int color = typedArrayObtainStyledAttributes.getColor(1, typedArrayObtainStyledAttributes.getColor(0, f15924a));
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }
}
