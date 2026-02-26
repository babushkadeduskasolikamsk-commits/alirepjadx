package com.alibaba.felin.core.foreground;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import ba.C3339c;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class ForegroundRelativeLayout extends RelativeLayout {

    /* renamed from: a */
    public int f14707a;

    /* renamed from: b */
    public C3339c f14708b;

    public ForegroundRelativeLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14707a = 0;
        this.f14708b = new C3339c(this, null);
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
        C3339c c3339c = this.f14708b;
        if (c3339c != null) {
            c3339c.m15094b(canvas);
        }
    }

    @Override // android.view.View
    public void drawableHotspotChanged(float f11, float f12) {
        super.drawableHotspotChanged(f11, f12);
        C3339c c3339c = this.f14708b;
        if (c3339c != null) {
            c3339c.m15099g(f11, f12);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C3339c c3339c = this.f14708b;
        if (c3339c != null) {
            c3339c.m15095c();
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        ForegroundRelativeLayout foregroundRelativeLayout;
        try {
            super.onLayout(z11, i11, i12, i13, i14);
            foregroundRelativeLayout = this;
        } catch (Exception unused) {
            foregroundRelativeLayout = this;
        }
        C3339c c3339c = foregroundRelativeLayout.f14708b;
        if (c3339c != null) {
            c3339c.m15093a();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        C3339c c3339c = this.f14708b;
        if (c3339c != null) {
            c3339c.m15093a();
        }
    }

    public void setForeground(int i11) {
        if (i11 == 0 || i11 != this.f14707a) {
            this.f14707a = i11;
            Drawable drawable = i11 != 0 ? getResources().getDrawable(i11, getContext().getTheme()) : null;
            setWillNotDraw(false);
            this.f14708b.m15097e(drawable);
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        C3339c c3339c = this.f14708b;
        return (c3339c == null ? null : c3339c.m15096d()) == drawable || super.verifyDrawable(drawable);
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        if (drawable == this.f14708b.m15096d()) {
            return;
        }
        this.f14707a = 0;
        setWillNotDraw(false);
        this.f14708b.m15097e(drawable);
    }
}
