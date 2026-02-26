package com.google.android.material.internal;

import android.animation.TypeEvaluator;
import android.graphics.Rect;

/* renamed from: com.google.android.material.internal.s */
/* loaded from: classes5.dex */
public class C10961s implements TypeEvaluator {

    /* renamed from: a */
    public final Rect f33806a;

    public C10961s(Rect rect) {
        this.f33806a = rect;
    }

    @Override // android.animation.TypeEvaluator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Rect evaluate(float f11, Rect rect, Rect rect2) {
        this.f33806a.set(rect.left + ((int) ((rect2.left - r0) * f11)), rect.top + ((int) ((rect2.top - r1) * f11)), rect.right + ((int) ((rect2.right - r2) * f11)), rect.bottom + ((int) ((rect2.bottom - r6) * f11)));
        return this.f33806a;
    }
}
