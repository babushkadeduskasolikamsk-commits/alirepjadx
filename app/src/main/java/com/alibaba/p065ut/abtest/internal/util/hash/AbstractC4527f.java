package com.alibaba.p065ut.abtest.internal.util.hash;

import kotlin.UByte;
import p551rc.AbstractC20730f;

/* renamed from: com.alibaba.ut.abtest.internal.util.hash.f */
/* loaded from: classes4.dex */
public abstract class AbstractC4527f {
    /* renamed from: a */
    public static int m18949a(byte b11, byte b12, byte b13, byte b14) {
        return (b11 << 24) | ((b12 & UByte.MAX_VALUE) << 16) | ((b13 & UByte.MAX_VALUE) << 8) | (b14 & UByte.MAX_VALUE);
    }

    /* renamed from: b */
    public static int m18950b(int... iArr) {
        AbstractC20730f.m66371c(iArr.length > 0);
        int i11 = iArr[0];
        for (int i12 = 1; i12 < iArr.length; i12++) {
            int i13 = iArr[i12];
            if (i13 < i11) {
                i11 = i13;
            }
        }
        return i11;
    }
}
