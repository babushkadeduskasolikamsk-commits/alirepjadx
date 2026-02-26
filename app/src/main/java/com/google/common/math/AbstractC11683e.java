package com.google.common.math;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.math.RoundingMode;

/* renamed from: com.google.common.math.e */
/* loaded from: classes5.dex */
public abstract class AbstractC11683e {
    /* renamed from: a */
    public static void m41633a(boolean z11, double d11, RoundingMode roundingMode) {
        if (z11) {
            return;
        }
        String strValueOf = String.valueOf(roundingMode);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 83);
        sb2.append("rounded value is out of range for input ");
        sb2.append(d11);
        sb2.append(" and rounding mode ");
        sb2.append(strValueOf);
        throw new ArithmeticException(sb2.toString());
    }

    /* renamed from: b */
    public static void m41634b(boolean z11, String str, int i11, int i12) {
        if (z11) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 36);
        sb2.append("overflow: ");
        sb2.append(str);
        sb2.append("(");
        sb2.append(i11);
        sb2.append(AVFSCacheConstants.COMMA_SEP);
        sb2.append(i12);
        sb2.append(")");
        throw new ArithmeticException(sb2.toString());
    }

    /* renamed from: c */
    public static int m41635c(String str, int i11) {
        if (i11 > 0) {
            return i11;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 26);
        sb2.append(str);
        sb2.append(" (");
        sb2.append(i11);
        sb2.append(") must be > 0");
        throw new IllegalArgumentException(sb2.toString());
    }

    /* renamed from: d */
    public static void m41636d(boolean z11) {
        if (!z11) {
            throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
        }
    }
}
