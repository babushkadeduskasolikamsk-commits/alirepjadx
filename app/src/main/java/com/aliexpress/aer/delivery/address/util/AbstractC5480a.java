package com.aliexpress.aer.delivery.address.util;

import kotlin.math.MathKt;

/* renamed from: com.aliexpress.aer.delivery.address.util.a */
/* loaded from: classes4.dex */
public abstract class AbstractC5480a {
    /* renamed from: a */
    public static final double m22098a(double d11, int i11) {
        return MathKt.roundToInt(d11 * r0) / Math.pow(10.0d, i11);
    }

    /* renamed from: b */
    public static final double m22099b(double d11) {
        return m22098a(d11, 6);
    }
}
