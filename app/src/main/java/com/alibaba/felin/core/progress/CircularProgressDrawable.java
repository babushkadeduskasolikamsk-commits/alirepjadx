package com.alibaba.felin.core.progress;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import ga.AbstractC14800a;
import ga.C14801b;
import ga.C14802c;
import ga.InterfaceC14803d;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import p422n3.C19370b;
import p620t9.AbstractC21811d;
import p620t9.AbstractC21812e;
import p620t9.AbstractC21815h;

/* loaded from: classes4.dex */
public class CircularProgressDrawable extends Drawable implements Animatable {

    /* renamed from: a */
    public final RectF f14900a;

    /* renamed from: b */
    public C14802c f14901b;

    /* renamed from: c */
    public Paint f14902c;

    /* renamed from: d */
    public boolean f14903d;

    /* renamed from: e */
    public InterfaceC14803d f14904e;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Style {
    }

    /* renamed from: com.alibaba.felin.core.progress.CircularProgressDrawable$b */
    public static class C4328b {

        /* renamed from: j */
        public static final Interpolator f14905j = new LinearInterpolator();

        /* renamed from: k */
        public static final Interpolator f14906k = new C19370b();

        /* renamed from: a */
        public Interpolator f14907a;

        /* renamed from: b */
        public Interpolator f14908b;

        /* renamed from: c */
        public float f14909c;

        /* renamed from: d */
        public int[] f14910d;

        /* renamed from: e */
        public float f14911e;

        /* renamed from: f */
        public float f14912f;

        /* renamed from: g */
        public int f14913g;

        /* renamed from: h */
        public int f14914h;

        /* renamed from: i */
        public int f14915i;

        public C4328b(Context context) {
            this(context, false);
        }

        /* renamed from: a */
        public CircularProgressDrawable m18228a() {
            return new CircularProgressDrawable(new C14802c(this.f14908b, this.f14907a, this.f14909c, this.f14910d, this.f14911e, this.f14912f, this.f14913g, this.f14914h, this.f14915i));
        }

        /* renamed from: b */
        public C4328b m18229b(int i11) {
            this.f14910d = new int[]{i11};
            return this;
        }

        /* renamed from: c */
        public C4328b m18230c(int[] iArr) {
            AbstractC14800a.m51975b(iArr);
            this.f14910d = iArr;
            return this;
        }

        /* renamed from: d */
        public final void m18231d(Context context, boolean z11) {
            this.f14909c = context.getResources().getDimension(AbstractC21812e.f64351e);
            this.f14911e = 1.0f;
            this.f14912f = 1.0f;
            if (z11) {
                this.f14910d = new int[]{-16776961};
                this.f14913g = 20;
                this.f14914h = 300;
            } else {
                this.f14910d = new int[]{context.getResources().getColor(AbstractC21811d.f64344a)};
                this.f14913g = context.getResources().getInteger(AbstractC21815h.f64441b);
                this.f14914h = context.getResources().getInteger(AbstractC21815h.f64440a);
            }
            this.f14915i = 1;
        }

        /* renamed from: e */
        public C4328b m18232e(int i11) {
            AbstractC14800a.m51974a(i11);
            this.f14914h = i11;
            return this;
        }

        /* renamed from: f */
        public C4328b m18233f(int i11) {
            AbstractC14800a.m51974a(i11);
            this.f14913g = i11;
            return this;
        }

        /* renamed from: g */
        public C4328b m18234g(float f11) {
            AbstractC14800a.m51977d(f11);
            this.f14912f = f11;
            return this;
        }

        /* renamed from: h */
        public C4328b m18235h(float f11) {
            AbstractC14800a.m51976c(f11, "StrokeWidth");
            this.f14909c = f11;
            return this;
        }

        /* renamed from: i */
        public C4328b m18236i(float f11) {
            AbstractC14800a.m51977d(f11);
            this.f14911e = f11;
            return this;
        }

        public C4328b(Context context, boolean z11) {
            this.f14907a = f14906k;
            this.f14908b = f14905j;
            m18231d(context, z11);
        }
    }

    /* renamed from: a */
    public final void m18226a() {
        if (this.f14904e == null) {
            this.f14904e = new C14801b(this, this.f14901b);
        }
    }

    /* renamed from: b */
    public void m18227b() {
        if (getCallback() == null) {
            stop();
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (isRunning()) {
            this.f14904e.mo51996a(canvas, this.f14902c);
        }
    }

    public Paint getCurrentPaint() {
        return this.f14902c;
    }

    public RectF getDrawableBounds() {
        return this.f14900a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f14903d;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        float f11 = this.f14901b.f43781c;
        RectF rectF = this.f14900a;
        float f12 = f11 / 2.0f;
        rectF.left = rect.left + f12 + 0.5f;
        rectF.right = (rect.right - f12) - 0.5f;
        rectF.top = rect.top + f12 + 0.5f;
        rectF.bottom = (rect.bottom - f12) - 0.5f;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        this.f14902c.setAlpha(i11);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f14902c.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        m18226a();
        this.f14904e.start();
        this.f14903d = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f14903d = false;
        this.f14904e.stop();
        invalidateSelf();
    }

    public CircularProgressDrawable(C14802c c14802c) {
        this.f14900a = new RectF();
        this.f14901b = c14802c;
        Paint paint = new Paint();
        this.f14902c = paint;
        paint.setAntiAlias(true);
        this.f14902c.setStyle(Paint.Style.STROKE);
        this.f14902c.setStrokeWidth(c14802c.f43781c);
        this.f14902c.setStrokeCap(c14802c.f43787i == 1 ? Paint.Cap.ROUND : Paint.Cap.BUTT);
        this.f14902c.setColor(c14802c.f43782d[0]);
        m18226a();
    }
}
