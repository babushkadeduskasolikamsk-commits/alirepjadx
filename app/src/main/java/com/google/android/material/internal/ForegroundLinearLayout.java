package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.alibaba.wireless.security.SecExceptionCode;
import k10.AbstractC17645m;

@RestrictTo
/* loaded from: classes5.dex */
public class ForegroundLinearLayout extends LinearLayoutCompat {

    /* renamed from: p */
    public Drawable f33611p;

    /* renamed from: q */
    public final Rect f33612q;

    /* renamed from: r */
    public final Rect f33613r;

    /* renamed from: s */
    public int f33614s;

    /* renamed from: t */
    public boolean f33615t;

    /* renamed from: u */
    public boolean f33616u;

    public ForegroundLinearLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f33612q = new Rect();
        this.f33613r = new Rect();
        this.f33614s = SecExceptionCode.SEC_ERROR_SET_GLOBAL_USER_DATA;
        this.f33615t = true;
        this.f33616u = false;
        TypedArray typedArrayM39242i = AbstractC10968z.m39242i(context, attributeSet, AbstractC17645m.f51534U3, i11, 0, new int[0]);
        this.f33614s = typedArrayM39242i.getInt(AbstractC17645m.f51560W3, this.f33614s);
        Drawable drawable = typedArrayM39242i.getDrawable(AbstractC17645m.f51547V3);
        if (drawable != null) {
            setForeground(drawable);
        }
        this.f33615t = typedArrayM39242i.getBoolean(AbstractC17645m.f51573X3, true);
        typedArrayM39242i.recycle();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f33611p;
        if (drawable != null) {
            if (this.f33616u) {
                this.f33616u = false;
                Rect rect = this.f33612q;
                Rect rect2 = this.f33613r;
                int right = getRight() - getLeft();
                int bottom = getBottom() - getTop();
                if (this.f33615t) {
                    rect.set(0, 0, right, bottom);
                } else {
                    rect.set(getPaddingLeft(), getPaddingTop(), right - getPaddingRight(), bottom - getPaddingBottom());
                }
                Gravity.apply(this.f33614s, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), rect, rect2);
                drawable.setBounds(rect2);
            }
            drawable.draw(canvas);
        }
    }

    @Override // android.view.View
    public void drawableHotspotChanged(float f11, float f12) {
        super.drawableHotspotChanged(f11, f12);
        Drawable drawable = this.f33611p;
        if (drawable != null) {
            drawable.setHotspot(f11, f12);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f33611p;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.f33611p.setState(getDrawableState());
    }

    @Override // android.view.View
    @Nullable
    public Drawable getForeground() {
        return this.f33611p;
    }

    @Override // android.view.View
    public int getForegroundGravity() {
        return this.f33614s;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f33611p;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        this.f33616u = z11 | this.f33616u;
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        this.f33616u = true;
    }

    @Override // android.view.View
    public void setForeground(@Nullable Drawable drawable) {
        Drawable drawable2 = this.f33611p;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
                unscheduleDrawable(this.f33611p);
            }
            this.f33611p = drawable;
            this.f33616u = true;
            if (drawable != null) {
                setWillNotDraw(false);
                drawable.setCallback(this);
                if (drawable.isStateful()) {
                    drawable.setState(getDrawableState());
                }
                if (this.f33614s == 119) {
                    drawable.getPadding(new Rect());
                }
            } else {
                setWillNotDraw(true);
            }
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setForegroundGravity(int i11) {
        if (this.f33614s != i11) {
            if ((8388615 & i11) == 0) {
                i11 |= 8388611;
            }
            if ((i11 & SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED) == 0) {
                i11 |= 48;
            }
            this.f33614s = i11;
            if (i11 == 119 && this.f33611p != null) {
                this.f33611p.getPadding(new Rect());
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f33611p;
    }
}
