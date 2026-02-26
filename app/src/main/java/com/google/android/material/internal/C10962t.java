package com.google.android.material.internal;

import android.animation.TimeInterpolator;

/* renamed from: com.google.android.material.internal.t */
/* loaded from: classes5.dex */
public class C10962t implements TimeInterpolator {

    /* renamed from: a */
    public final TimeInterpolator f33807a;

    public C10962t(TimeInterpolator timeInterpolator) {
        this.f33807a = timeInterpolator;
    }

    /* renamed from: a */
    public static TimeInterpolator m39217a(boolean z11, TimeInterpolator timeInterpolator) {
        return z11 ? timeInterpolator : new C10962t(timeInterpolator);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f11) {
        return 1.0f - this.f33807a.getInterpolation(f11);
    }
}
