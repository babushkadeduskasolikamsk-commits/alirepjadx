package com.alibaba.felin.core.foreground;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.gridlayout.widget.GridLayout;
import ba.C3339c;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class ForegroundGridLayout extends GridLayout {

    /* renamed from: D */
    public int f14705D;

    /* renamed from: E */
    public C3339c f14706E;

    public ForegroundGridLayout(Context context) {
        super(context);
        this.f14705D = 0;
        this.f14706E = new C3339c(this, null);
    }

    /* renamed from: K */
    public void m18112K(Drawable drawable, int i11) {
        if (drawable == this.f14706E.m15096d()) {
            return;
        }
        this.f14705D = 0;
        setWillNotDraw(false);
        this.f14706E.m15097e(drawable);
        this.f14706E.m15098f(i11);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        try {
            super.draw(canvas);
            C3339c c3339c = this.f14706E;
            if (c3339c != null) {
                c3339c.m15094b(canvas);
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.view.View
    public void drawableHotspotChanged(float f11, float f12) {
        super.drawableHotspotChanged(f11, f12);
        C3339c c3339c = this.f14706E;
        if (c3339c != null) {
            c3339c.m15099g(f11, f12);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C3339c c3339c = this.f14706E;
        if (c3339c != null) {
            c3339c.m15095c();
        }
    }

    @Override // androidx.gridlayout.widget.GridLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        ForegroundGridLayout foregroundGridLayout;
        try {
            super.onLayout(z11, i11, i12, i13, i14);
            foregroundGridLayout = this;
        } catch (Exception unused) {
            foregroundGridLayout = this;
        }
        C3339c c3339c = foregroundGridLayout.f14706E;
        if (c3339c != null) {
            c3339c.m15093a();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        C3339c c3339c = this.f14706E;
        if (c3339c != null) {
            c3339c.m15093a();
        }
    }

    public void setForeground(int i11) {
        if (i11 == 0 || i11 != this.f14705D) {
            this.f14705D = i11;
            Drawable drawable = i11 != 0 ? getResources().getDrawable(i11, getContext().getTheme()) : null;
            setWillNotDraw(false);
            this.f14706E.m15097e(drawable);
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        C3339c c3339c = this.f14706E;
        return (c3339c == null ? null : c3339c.m15096d()) == drawable || super.verifyDrawable(drawable);
    }

    public ForegroundGridLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14705D = 0;
        this.f14706E = new C3339c(this, null);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64689h3, 0, 0);
        if (typedArrayObtainStyledAttributes != null) {
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(AbstractC21819l.f64696i3);
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64703j3, 0);
            if (drawable != null) {
                m18112K(drawable, dimensionPixelSize);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
