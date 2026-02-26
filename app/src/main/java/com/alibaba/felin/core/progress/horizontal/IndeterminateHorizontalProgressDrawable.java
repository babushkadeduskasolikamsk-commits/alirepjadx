package com.alibaba.felin.core.progress.horizontal;

import android.R;
import android.animation.Animator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import androidx.annotation.ColorInt;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes4.dex */
public class IndeterminateHorizontalProgressDrawable extends AbstractC4334c implements InterfaceC4343l {

    /* renamed from: p */
    public static final RectF f14923p = new RectF(-180.0f, -1.0f, 180.0f, 1.0f);

    /* renamed from: q */
    public static final RectF f14924q = new RectF(-180.0f, -5.0f, 180.0f, 5.0f);

    /* renamed from: r */
    public static final RectF f14925r = new RectF(-144.0f, -1.0f, 144.0f, 1.0f);

    /* renamed from: s */
    public static final RectTransformX f14926s = new RectTransformX(-522.6f, 0.1f);

    /* renamed from: t */
    public static final RectTransformX f14927t = new RectTransformX(-197.6f, 0.1f);

    /* renamed from: j */
    public int f14928j;

    /* renamed from: k */
    public int f14929k;

    /* renamed from: l */
    public boolean f14930l;

    /* renamed from: m */
    public float f14931m;

    /* renamed from: n */
    public RectTransformX f14932n;

    /* renamed from: o */
    public RectTransformX f14933o;

    public IndeterminateHorizontalProgressDrawable(Context context) {
        super(context);
        this.f14930l = true;
        this.f14932n = new RectTransformX(f14926s);
        this.f14933o = new RectTransformX(f14927t);
        float f11 = context.getResources().getDisplayMetrics().density;
        this.f14928j = Math.round(3.2f * f11);
        this.f14929k = Math.round(f11 * 16.0f);
        this.f14931m = AbstractC4345n.m18258b(R.attr.disabledAlpha, context);
        this.f14944i = new Animator[]{AbstractC4332a.m18248a(this.f14932n), AbstractC4332a.m18249b(this.f14933o)};
    }

    /* renamed from: f */
    public static void m18244f(Canvas canvas, RectTransformX rectTransformX, Paint paint) {
        int iSave = canvas.save();
        canvas.translate(rectTransformX.f14934a, 0.0f);
        canvas.scale(rectTransformX.f14935b, 1.0f);
        canvas.drawRect(f14925r, paint);
        canvas.restoreToCount(iSave);
    }

    /* renamed from: g */
    public static void m18245g(Canvas canvas, Paint paint) {
        canvas.drawRect(f14923p, paint);
    }

    @Override // com.alibaba.felin.core.progress.horizontal.AbstractC4342k
    /* renamed from: c */
    public void mo18246c(Canvas canvas, int i11, int i12, Paint paint) {
        if (this.f14953a) {
            RectF rectF = f14924q;
            canvas.scale(i11 / rectF.width(), i12 / rectF.height());
            canvas.translate(rectF.width() / 2.0f, rectF.height() / 2.0f);
        } else {
            RectF rectF2 = f14923p;
            canvas.scale(i11 / rectF2.width(), i12 / rectF2.height());
            canvas.translate(rectF2.width() / 2.0f, rectF2.height() / 2.0f);
        }
        if (this.f14930l) {
            paint.setAlpha(Math.round(this.f14955c * this.f14931m));
            m18245g(canvas, paint);
            paint.setAlpha(this.f14955c);
        }
        m18244f(canvas, this.f14933o, paint);
        m18244f(canvas, this.f14932n, paint);
    }

    @Override // com.alibaba.felin.core.progress.horizontal.AbstractC4342k
    /* renamed from: d */
    public void mo18247d(Paint paint) {
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // com.alibaba.felin.core.progress.horizontal.AbstractC4334c, com.alibaba.felin.core.progress.horizontal.AbstractC4342k, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void draw(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // com.alibaba.felin.core.progress.horizontal.AbstractC4342k, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // com.alibaba.felin.core.progress.horizontal.AbstractC4342k, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ ColorFilter getColorFilter() {
        return super.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f14953a ? this.f14929k : this.f14928j;
    }

    @Override // com.alibaba.felin.core.progress.horizontal.AbstractC4342k, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // com.alibaba.felin.core.progress.horizontal.InterfaceC4343l
    public boolean getShowTrack() {
        return this.f14930l;
    }

    @Override // com.alibaba.felin.core.progress.horizontal.AbstractC4342k, com.alibaba.felin.core.progress.horizontal.InterfaceC4339h
    public /* bridge */ /* synthetic */ boolean getUseIntrinsicPadding() {
        return super.getUseIntrinsicPadding();
    }

    @Override // com.alibaba.felin.core.progress.horizontal.AbstractC4342k, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean isAutoMirrored() {
        return super.isAutoMirrored();
    }

    @Override // com.alibaba.felin.core.progress.horizontal.AbstractC4334c, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ boolean isRunning() {
        return super.isRunning();
    }

    @Override // com.alibaba.felin.core.progress.horizontal.AbstractC4342k, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i11) {
        super.setAlpha(i11);
    }

    @Override // com.alibaba.felin.core.progress.horizontal.AbstractC4342k, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAutoMirrored(boolean z11) {
        super.setAutoMirrored(z11);
    }

    @Override // com.alibaba.felin.core.progress.horizontal.AbstractC4342k, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(@Nullable ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // com.alibaba.felin.core.progress.horizontal.InterfaceC4343l
    public void setShowTrack(boolean z11) {
        if (this.f14930l != z11) {
            this.f14930l = z11;
            invalidateSelf();
        }
    }

    @Override // com.alibaba.felin.core.progress.horizontal.AbstractC4342k, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setTint(@ColorInt int i11) {
        super.setTint(i11);
    }

    @Override // com.alibaba.felin.core.progress.horizontal.AbstractC4342k, android.graphics.drawable.Drawable, com.alibaba.felin.core.progress.horizontal.InterfaceC4346o
    public /* bridge */ /* synthetic */ void setTintList(@Nullable ColorStateList colorStateList) {
        super.setTintList(colorStateList);
    }

    @Override // com.alibaba.felin.core.progress.horizontal.AbstractC4342k, android.graphics.drawable.Drawable, com.alibaba.felin.core.progress.horizontal.InterfaceC4346o
    public /* bridge */ /* synthetic */ void setTintMode(@NonNull PorterDuff.Mode mode) {
        super.setTintMode(mode);
    }

    @Override // com.alibaba.felin.core.progress.horizontal.AbstractC4342k, com.alibaba.felin.core.progress.horizontal.InterfaceC4339h
    public /* bridge */ /* synthetic */ void setUseIntrinsicPadding(boolean z11) {
        super.setUseIntrinsicPadding(z11);
    }

    @Override // com.alibaba.felin.core.progress.horizontal.AbstractC4334c, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void start() {
        super.start();
    }

    @Override // com.alibaba.felin.core.progress.horizontal.AbstractC4334c, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void stop() {
        super.stop();
    }

    public static class RectTransformX {

        /* renamed from: a */
        public float f14934a;

        /* renamed from: b */
        public float f14935b;

        public RectTransformX(float f11, float f12) {
            this.f14934a = f11;
            this.f14935b = f12;
        }

        @Keep
        public void setScaleX(float f11) {
            this.f14935b = f11;
        }

        @Keep
        public void setTranslateX(float f11) {
            this.f14934a = f11;
        }

        public RectTransformX(RectTransformX rectTransformX) {
            this.f14934a = rectTransformX.f14934a;
            this.f14935b = rectTransformX.f14935b;
        }
    }
}
