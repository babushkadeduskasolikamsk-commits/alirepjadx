package com.alibaba.felin.core.foreground;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import ba.C3339c;
import p620t9.AbstractC21819l;

@Deprecated
/* loaded from: classes4.dex */
public class ForegroundFrameLayout extends FrameLayout {

    /* renamed from: a */
    public int f14703a;

    /* renamed from: b */
    public C3339c f14704b;

    public ForegroundFrameLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14703a = 0;
        this.f14704b = new C3339c(this, null);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64689h3, 0, 0);
        if (typedArrayObtainStyledAttributes != null) {
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(AbstractC21819l.f64696i3);
            if (drawable != null) {
                setForeground(drawable);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        C3339c c3339c = this.f14704b;
        if (c3339c != null) {
            c3339c.m15094b(canvas);
        }
    }

    @Override // android.view.View
    public void drawableHotspotChanged(float f11, float f12) {
        super.drawableHotspotChanged(f11, f12);
        C3339c c3339c = this.f14704b;
        if (c3339c != null) {
            c3339c.m15099g(f11, f12);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C3339c c3339c = this.f14704b;
        if (c3339c != null) {
            c3339c.m15095c();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        ForegroundFrameLayout foregroundFrameLayout;
        try {
            super.onLayout(z11, i11, i12, i13, i14);
            foregroundFrameLayout = this;
        } catch (Exception unused) {
            foregroundFrameLayout = this;
        }
        C3339c c3339c = foregroundFrameLayout.f14704b;
        if (c3339c != null) {
            c3339c.m15093a();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        C3339c c3339c = this.f14704b;
        if (c3339c != null) {
            c3339c.m15093a();
        }
    }

    public void setForeground(int i11) {
        if (i11 == 0 || i11 != this.f14703a) {
            this.f14703a = i11;
            Drawable drawable = i11 != 0 ? getResources().getDrawable(i11, getContext().getTheme()) : null;
            setWillNotDraw(false);
            this.f14704b.m15097e(drawable);
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        C3339c c3339c = this.f14704b;
        return (c3339c == null ? null : c3339c.m15096d()) == drawable || super.verifyDrawable(drawable);
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        if (drawable == this.f14704b.m15096d()) {
            return;
        }
        this.f14703a = 0;
        setWillNotDraw(false);
        this.f14704b.m15097e(drawable);
    }
}
