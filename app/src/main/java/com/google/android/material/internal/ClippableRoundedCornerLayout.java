package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

@RestrictTo
/* loaded from: classes5.dex */
public class ClippableRoundedCornerLayout extends FrameLayout {

    /* renamed from: a */
    public Path f33605a;

    /* renamed from: b */
    public float f33606b;

    public ClippableRoundedCornerLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: a */
    public void m38947a() {
        this.f33605a = null;
        this.f33606b = 0.0f;
        invalidate();
    }

    /* renamed from: b */
    public void m38948b(float f11, float f12, float f13, float f14, float f15) {
        m38950d(new RectF(f11, f12, f13, f14), f15);
    }

    /* renamed from: c */
    public void m38949c(Rect rect, float f11) {
        m38948b(rect.left, rect.top, rect.right, rect.bottom, f11);
    }

    /* renamed from: d */
    public void m38950d(RectF rectF, float f11) {
        if (this.f33605a == null) {
            this.f33605a = new Path();
        }
        this.f33606b = f11;
        this.f33605a.reset();
        this.f33605a.addRoundRect(rectF, f11, f11, Path.Direction.CW);
        this.f33605a.close();
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (this.f33605a == null) {
            super.dispatchDraw(canvas);
            return;
        }
        int iSave = canvas.save();
        canvas.clipPath(this.f33605a);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    /* renamed from: e */
    public void m38951e(float f11) {
        m38948b(getLeft(), getTop(), getRight(), getBottom(), f11);
    }

    public float getCornerRadius() {
        return this.f33606b;
    }

    public ClippableRoundedCornerLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
