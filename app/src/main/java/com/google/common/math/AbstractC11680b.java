package com.google.common.math;

import com.google.common.base.AbstractC11267o;

/* renamed from: com.google.common.math.b */
/* loaded from: classes5.dex */
public abstract class AbstractC11680b {
    /* renamed from: a */
    public static double m41619a(double d11) {
        AbstractC11267o.m40603d(!Double.isNaN(d11));
        return Math.max(d11, 0.0d);
    }

    /* renamed from: b */
    public static long m41620b(double d11) {
        AbstractC11267o.m40604e(m41621c(d11), "not a normal value");
        int exponent = Math.getExponent(d11);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d11) & 4503599627370495L;
        return exponent == -1023 ? jDoubleToRawLongBits << 1 : jDoubleToRawLongBits | 4503599627370496L;
    }

    /* renamed from: c */
    public static boolean m41621c(double d11) {
        return Math.getExponent(d11) <= 1023;
    }
}
