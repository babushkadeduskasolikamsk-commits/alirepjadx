package com.google.android.material.internal;

/* renamed from: com.google.android.material.internal.h */
/* loaded from: classes5.dex */
public abstract class AbstractC10950h {
    /* renamed from: a */
    public static void m39137a(float f11, float[] fArr) {
        if (f11 <= 0.5f) {
            fArr[0] = 1.0f - (f11 * 2.0f);
            fArr[1] = 0.0f;
        } else {
            fArr[0] = 0.0f;
            fArr[1] = (f11 * 2.0f) - 1.0f;
        }
    }
}
