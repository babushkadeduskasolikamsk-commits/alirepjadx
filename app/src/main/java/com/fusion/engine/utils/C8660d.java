package com.fusion.engine.utils;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.engine.utils.d */
/* loaded from: classes.dex */
public final class C8660d extends MetricAffectingSpan {

    /* renamed from: a */
    public final Typeface f26823a;

    public C8660d(Typeface typeface) {
        this.f26823a = typeface;
    }

    /* renamed from: a */
    public final void m32798a(Paint paint) {
        paint.setTypeface(this.f26823a);
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds2) {
        Intrinsics.checkNotNullParameter(ds2, "ds");
        m32798a(ds2);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint paint) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        m32798a(paint);
    }
}
