package com.facebook.shimmer;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;

/* renamed from: com.facebook.shimmer.a */
/* loaded from: classes4.dex */
public final class C8547a extends Drawable {

    /* renamed from: a */
    public final ValueAnimator.AnimatorUpdateListener f26519a = new a();

    /* renamed from: b */
    public final Paint f26520b;

    /* renamed from: c */
    public final Rect f26521c;

    /* renamed from: d */
    public final Matrix f26522d;

    /* renamed from: e */
    public ValueAnimator f26523e;

    /* renamed from: f */
    public Shimmer f26524f;

    /* renamed from: com.facebook.shimmer.a$a */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C8547a.this.invalidateSelf();
        }
    }

    public C8547a() {
        Paint paint = new Paint();
        this.f26520b = paint;
        this.f26521c = new Rect();
        this.f26522d = new Matrix();
        paint.setAntiAlias(true);
    }

    /* renamed from: a */
    public boolean m32387a() {
        ValueAnimator valueAnimator = this.f26523e;
        return valueAnimator != null && valueAnimator.isStarted();
    }

    /* renamed from: b */
    public void m32388b() {
        Shimmer shimmer;
        ValueAnimator valueAnimator = this.f26523e;
        if (valueAnimator == null || valueAnimator.isStarted() || (shimmer = this.f26524f) == null || !shimmer.f26509p || getCallback() == null) {
            return;
        }
        this.f26523e.start();
    }

    /* renamed from: c */
    public final float m32389c(float f11, float f12, float f13) {
        return f11 + ((f12 - f11) * f13);
    }

    /* renamed from: d */
    public void m32390d() {
        if (this.f26523e == null || !m32387a()) {
            return;
        }
        this.f26523e.cancel();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float fM32389c;
        float fM32389c2;
        if (this.f26524f == null || this.f26520b.getShader() == null) {
            return;
        }
        float fTan = (float) Math.tan(Math.toRadians(this.f26524f.f26507n));
        float fHeight = this.f26521c.height() + (this.f26521c.width() * fTan);
        float fWidth = this.f26521c.width() + (fTan * this.f26521c.height());
        ValueAnimator valueAnimator = this.f26523e;
        float f11 = 0.0f;
        float animatedFraction = valueAnimator != null ? valueAnimator.getAnimatedFraction() : 0.0f;
        int i11 = this.f26524f.f26497d;
        if (i11 != 1) {
            if (i11 == 2) {
                fM32389c2 = m32389c(fWidth, -fWidth, animatedFraction);
            } else if (i11 != 3) {
                fM32389c2 = m32389c(-fWidth, fWidth, animatedFraction);
            } else {
                fM32389c = m32389c(fHeight, -fHeight, animatedFraction);
            }
            f11 = fM32389c2;
            fM32389c = 0.0f;
        } else {
            fM32389c = m32389c(-fHeight, fHeight, animatedFraction);
        }
        this.f26522d.reset();
        this.f26522d.setRotate(this.f26524f.f26507n, this.f26521c.width() / 2.0f, this.f26521c.height() / 2.0f);
        this.f26522d.postTranslate(f11, fM32389c);
        this.f26520b.getShader().setLocalMatrix(this.f26522d);
        canvas.drawRect(this.f26521c, this.f26520b);
    }

    /* renamed from: e */
    public final void m32391e() {
        Shimmer shimmer;
        Shader radialGradient;
        Rect bounds = getBounds();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        if (iWidth == 0 || iHeight == 0 || (shimmer = this.f26524f) == null) {
            return;
        }
        int iM32357d = shimmer.m32357d(iWidth);
        int iM32354a = this.f26524f.m32354a(iHeight);
        Shimmer shimmer2 = this.f26524f;
        boolean z11 = true;
        if (shimmer2.f26500g != 1) {
            int i11 = shimmer2.f26497d;
            if (i11 != 1 && i11 != 3) {
                z11 = false;
            }
            if (z11) {
                iM32357d = 0;
            }
            if (!z11) {
                iM32354a = 0;
            }
            float f11 = iM32354a;
            Shimmer shimmer3 = this.f26524f;
            radialGradient = new LinearGradient(0.0f, 0.0f, iM32357d, f11, shimmer3.f26495b, shimmer3.f26494a, Shader.TileMode.CLAMP);
        } else {
            float f12 = iM32354a / 2.0f;
            float fMax = (float) (Math.max(iM32357d, iM32354a) / Math.sqrt(2.0d));
            Shimmer shimmer4 = this.f26524f;
            radialGradient = new RadialGradient(iM32357d / 2.0f, f12, fMax, shimmer4.f26495b, shimmer4.f26494a, Shader.TileMode.CLAMP);
        }
        this.f26520b.setShader(radialGradient);
    }

    /* renamed from: f */
    public final void m32392f() {
        boolean zIsStarted;
        if (this.f26524f == null) {
            return;
        }
        ValueAnimator valueAnimator = this.f26523e;
        if (valueAnimator != null) {
            zIsStarted = valueAnimator.isStarted();
            this.f26523e.cancel();
            this.f26523e.removeAllUpdateListeners();
        } else {
            zIsStarted = false;
        }
        Shimmer shimmer = this.f26524f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, (shimmer.f26514u / shimmer.f26513t) + 1.0f);
        this.f26523e = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setRepeatMode(this.f26524f.f26512s);
        this.f26523e.setRepeatCount(this.f26524f.f26511r);
        ValueAnimator valueAnimator2 = this.f26523e;
        Shimmer shimmer2 = this.f26524f;
        valueAnimator2.setDuration(shimmer2.f26513t + shimmer2.f26514u);
        this.f26523e.addUpdateListener(this.f26519a);
        if (zIsStarted) {
            this.f26523e.start();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Shimmer shimmer = this.f26524f;
        if (shimmer != null) {
            return (shimmer.f26508o || shimmer.f26510q) ? -3 : -1;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f26521c.set(0, 0, rect.width(), rect.height());
        m32391e();
        m32388b();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
    }

    public void setShimmer(@Nullable Shimmer shimmer) {
        this.f26524f = shimmer;
        if (shimmer != null) {
            this.f26520b.setXfermode(new PorterDuffXfermode(this.f26524f.f26510q ? PorterDuff.Mode.DST_IN : PorterDuff.Mode.SRC_IN));
        }
        m32391e();
        m32392f();
        invalidateSelf();
    }
}
