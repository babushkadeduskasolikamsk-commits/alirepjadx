package com.alibaba.felin.core.progress.horizontal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.p125uc.webview.export.extension.UCExtension;
import kotlin.KotlinVersion;
import p613t2.AbstractC21672a;
import p620t9.AbstractC21809b;

/* renamed from: com.alibaba.felin.core.progress.horizontal.k */
/* loaded from: classes4.dex */
public abstract class AbstractC4342k extends Drawable implements InterfaceC4339h, InterfaceC4346o {

    /* renamed from: b */
    public boolean f14954b;

    /* renamed from: d */
    public ColorFilter f14956d;

    /* renamed from: e */
    public ColorStateList f14957e;

    /* renamed from: g */
    public PorterDuffColorFilter f14959g;

    /* renamed from: h */
    public Paint f14960h;

    /* renamed from: a */
    public boolean f14953a = true;

    /* renamed from: c */
    public int f14955c = KotlinVersion.MAX_COMPONENT_VALUE;

    /* renamed from: f */
    public PorterDuff.Mode f14958f = PorterDuff.Mode.SRC_IN;

    public AbstractC4342k(Context context) {
        setAutoMirrored(true);
        setTint(AbstractC4345n.m18257a(AbstractC21809b.f64340a, context));
    }

    /* renamed from: a */
    public final PorterDuffColorFilter m18253a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    /* renamed from: b */
    public final boolean m18254b() {
        return this.f14954b && AbstractC21672a.m69435f(this) == 1;
    }

    /* renamed from: c */
    public abstract void mo18246c(Canvas canvas, int i11, int i12, Paint paint);

    /* renamed from: d */
    public abstract void mo18247d(Paint paint);

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        if (bounds.width() == 0 || bounds.height() == 0) {
            return;
        }
        if (this.f14960h == null) {
            Paint paint = new Paint();
            this.f14960h = paint;
            paint.setAntiAlias(true);
            this.f14960h.setColor(UCExtension.EXTEND_INPUT_TYPE_MASK);
            mo18247d(this.f14960h);
        }
        this.f14960h.setAlpha(this.f14955c);
        ColorFilter colorFilter = this.f14956d;
        if (colorFilter == null) {
            colorFilter = this.f14959g;
        }
        this.f14960h.setColorFilter(colorFilter);
        int iSave = canvas.save();
        canvas.translate(bounds.left, bounds.top);
        if (m18254b()) {
            canvas.translate(bounds.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        mo18246c(canvas, bounds.width(), bounds.height(), this.f14960h);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f14955c;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f14956d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public boolean getUseIntrinsicPadding() {
        return this.f14953a;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f14954b;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        if (this.f14955c != i11) {
            this.f14955c = i11;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z11) {
        if (this.f14954b != z11) {
            this.f14954b = z11;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f14956d = colorFilter;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i11) {
        setTintList(ColorStateList.valueOf(i11));
    }

    @Override // android.graphics.drawable.Drawable, com.alibaba.felin.core.progress.horizontal.InterfaceC4346o
    public void setTintList(ColorStateList colorStateList) {
        this.f14957e = colorStateList;
        this.f14959g = m18253a(colorStateList, this.f14958f);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, com.alibaba.felin.core.progress.horizontal.InterfaceC4346o
    public void setTintMode(PorterDuff.Mode mode) {
        this.f14958f = mode;
        this.f14959g = m18253a(this.f14957e, mode);
        invalidateSelf();
    }

    public void setUseIntrinsicPadding(boolean z11) {
        if (this.f14953a != z11) {
            this.f14953a = z11;
            invalidateSelf();
        }
    }
}
