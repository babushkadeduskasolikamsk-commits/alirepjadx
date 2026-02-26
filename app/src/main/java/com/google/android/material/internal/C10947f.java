package com.google.android.material.internal;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;

/* renamed from: com.google.android.material.internal.f */
/* loaded from: classes5.dex */
public class C10947f extends Drawable {

    /* renamed from: a */
    public final Drawable f33754a;

    /* renamed from: b */
    public final Drawable f33755b;

    /* renamed from: c */
    public final float[] f33756c;

    /* renamed from: d */
    public float f33757d;

    public C10947f(Drawable drawable, Drawable drawable2) {
        this.f33754a = drawable.getConstantState().newDrawable().mutate();
        Drawable drawableMutate = drawable2.getConstantState().newDrawable().mutate();
        this.f33755b = drawableMutate;
        drawableMutate.setAlpha(0);
        this.f33756c = new float[2];
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f33754a.draw(canvas);
        this.f33755b.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return Math.max(this.f33754a.getIntrinsicHeight(), this.f33755b.getIntrinsicHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.max(this.f33754a.getIntrinsicWidth(), this.f33755b.getIntrinsicWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return Math.max(this.f33754a.getMinimumHeight(), this.f33755b.getMinimumHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return Math.max(this.f33754a.getMinimumWidth(), this.f33755b.getMinimumWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.f33754a.isStateful() || this.f33755b.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        if (this.f33757d <= 0.5f) {
            this.f33754a.setAlpha(i11);
            this.f33755b.setAlpha(0);
        } else {
            this.f33754a.setAlpha(0);
            this.f33755b.setAlpha(i11);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i11, int i12, int i13, int i14) {
        super.setBounds(i11, i12, i13, i14);
        this.f33754a.setBounds(i11, i12, i13, i14);
        this.f33755b.setBounds(i11, i12, i13, i14);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.f33754a.setColorFilter(colorFilter);
        this.f33755b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setProgress(@FloatRange float f11) {
        if (this.f33757d != f11) {
            this.f33757d = f11;
            AbstractC10950h.m39137a(f11, this.f33756c);
            this.f33754a.setAlpha((int) (this.f33756c[0] * 255.0f));
            this.f33755b.setAlpha((int) (this.f33756c[1] * 255.0f));
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        return this.f33754a.setState(iArr) || this.f33755b.setState(iArr);
    }
}
