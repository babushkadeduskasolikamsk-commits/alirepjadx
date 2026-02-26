package com.google.common.primitives;

import com.google.common.base.AbstractC11267o;
import kotlin.UByte;

/* renamed from: com.google.common.primitives.f */
/* loaded from: classes5.dex */
public abstract class AbstractC11698f {
    /* renamed from: a */
    public static byte m41765a(long j11) {
        AbstractC11267o.m40607h((j11 >> 8) == 0, "out of range: %s", j11);
        return (byte) j11;
    }

    /* renamed from: b */
    public static int m41766b(byte b11, byte b12) {
        return m41767c(b11) - m41767c(b12);
    }

    /* renamed from: c */
    public static int m41767c(byte b11) {
        return b11 & UByte.MAX_VALUE;
    }
}
