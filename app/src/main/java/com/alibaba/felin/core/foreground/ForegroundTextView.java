package com.alibaba.felin.core.foreground;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import ba.C3339c;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class ForegroundTextView extends AppCompatTextView {

    /* renamed from: h */
    public int f14709h;

    /* renamed from: i */
    public C3339c f14710i;

    public ForegroundTextView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14709h = 0;
        this.f14710i = new C3339c(this, null);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64689h3, 0, 0);
        if (typedArrayObtainStyledAttributes != null) {
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(AbstractC21819l.f64696i3);
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64703j3, 0);
            if (drawable != null) {
                m18113q(drawable, dimensionPixelSize);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        try {
            super.draw(canvas);
            C3339c c3339c = this.f14710i;
            if (c3339c != null) {
                c3339c.m15094b(canvas);
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableHotspotChanged(float f11, float f12) {
        super.drawableHotspotChanged(f11, f12);
        C3339c c3339c = this.f14710i;
        if (c3339c != null) {
            c3339c.m15099g(f11, f12);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C3339c c3339c = this.f14710i;
        if (c3339c != null) {
            c3339c.m15095c();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        ForegroundTextView foregroundTextView;
        try {
            super.onLayout(z11, i11, i12, i13, i14);
            foregroundTextView = this;
        } catch (Exception unused) {
            foregroundTextView = this;
        }
        C3339c c3339c = foregroundTextView.f14710i;
        if (c3339c != null) {
            c3339c.m15093a();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        C3339c c3339c = this.f14710i;
        if (c3339c != null) {
            c3339c.m15093a();
        }
    }

    /* renamed from: q */
    public void m18113q(Drawable drawable, int i11) {
        if (drawable == this.f14710i.m15096d()) {
            return;
        }
        this.f14709h = 0;
        setWillNotDraw(false);
        this.f14710i.m15097e(drawable);
        this.f14710i.m15098f(i11);
    }

    public void setForeground(int i11) {
        if (i11 == 0 || i11 != this.f14709h) {
            this.f14709h = i11;
            Drawable drawable = i11 != 0 ? getResources().getDrawable(i11, getContext().getTheme()) : null;
            setWillNotDraw(false);
            this.f14710i.m15097e(drawable);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        C3339c c3339c = this.f14710i;
        return (c3339c == null ? null : c3339c.m15096d()) == drawable || super.verifyDrawable(drawable);
    }
}
