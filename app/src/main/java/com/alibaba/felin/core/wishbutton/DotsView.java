package com.alibaba.felin.core.wishbutton;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import pa.AbstractC20114c;

/* loaded from: classes4.dex */
public class DotsView extends View {

    /* renamed from: s */
    public static final Property f15320s = new C4397a(Float.class, "dotsProgress");

    /* renamed from: a */
    public int f15321a;

    /* renamed from: b */
    public int f15322b;

    /* renamed from: c */
    public int f15323c;

    /* renamed from: d */
    public int f15324d;

    /* renamed from: e */
    public int f15325e;

    /* renamed from: f */
    public int f15326f;

    /* renamed from: g */
    public final Paint[] f15327g;

    /* renamed from: h */
    public int f15328h;

    /* renamed from: i */
    public int f15329i;

    /* renamed from: j */
    public float f15330j;

    /* renamed from: k */
    public float f15331k;

    /* renamed from: l */
    public float f15332l;

    /* renamed from: m */
    public float f15333m;

    /* renamed from: n */
    public float f15334n;

    /* renamed from: o */
    public float f15335o;

    /* renamed from: p */
    public float f15336p;

    /* renamed from: q */
    public float f15337q;

    /* renamed from: r */
    public ArgbEvaluator f15338r;

    /* renamed from: com.alibaba.felin.core.wishbutton.DotsView$a */
    public static class C4397a extends Property {
        public C4397a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(DotsView dotsView) {
            return Float.valueOf(dotsView.getCurrentProgress());
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(DotsView dotsView, Float f11) {
            dotsView.setCurrentProgress(f11.floatValue());
        }
    }

    public DotsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15321a = -16121;
        this.f15322b = -26624;
        this.f15323c = -43230;
        this.f15324d = -769226;
        this.f15325e = 0;
        this.f15326f = 0;
        this.f15327g = new Paint[4];
        this.f15333m = 0.0f;
        this.f15334n = 0.0f;
        this.f15335o = 0.0f;
        this.f15336p = 0.0f;
        this.f15337q = 0.0f;
        this.f15338r = new ArgbEvaluator();
        m18419c();
    }

    /* renamed from: a */
    public final void m18417a(Canvas canvas) {
        int i11 = 0;
        while (i11 < 12) {
            double d11 = (((i11 * 51) - 10) * 3.141592653589793d) / 180.0d;
            int iCos = (int) (this.f15328h + (this.f15337q * Math.cos(d11)));
            float fSin = (int) (this.f15329i + (this.f15337q * Math.sin(d11)));
            float f11 = this.f15336p;
            Paint[] paintArr = this.f15327g;
            i11++;
            canvas.drawCircle(iCos, fSin, f11, paintArr[i11 % paintArr.length]);
        }
    }

    /* renamed from: b */
    public final void m18418b(Canvas canvas) {
        for (int i11 = 0; i11 < 12; i11++) {
            double d11 = ((i11 * 51) * 3.141592653589793d) / 180.0d;
            int iCos = (int) (this.f15328h + (this.f15334n * Math.cos(d11)));
            float fSin = (int) (this.f15329i + (this.f15334n * Math.sin(d11)));
            float f11 = this.f15335o;
            Paint[] paintArr = this.f15327g;
            canvas.drawCircle(iCos, fSin, f11, paintArr[i11 % paintArr.length]);
        }
    }

    /* renamed from: c */
    public final void m18419c() {
        int i11 = 0;
        while (true) {
            Paint[] paintArr = this.f15327g;
            if (i11 >= paintArr.length) {
                return;
            }
            paintArr[i11] = new Paint();
            this.f15327g[i11].setStyle(Paint.Style.FILL);
            i11++;
        }
    }

    /* renamed from: d */
    public void m18420d(int i11, int i12) {
        this.f15321a = i11;
        this.f15322b = i12;
        this.f15323c = i11;
        this.f15324d = i12;
        invalidate();
    }

    /* renamed from: e */
    public void m18421e(int i11, int i12) {
        this.f15325e = i11;
        this.f15326f = i12;
        invalidate();
    }

    /* renamed from: f */
    public final void m18422f() {
        int iM64514d = (int) AbstractC20114c.m64514d((float) AbstractC20114c.m64511a(this.f15333m, 0.6000000238418579d, 1.0d), 0.6000000238418579d, 1.0d, 255.0d, 0.0d);
        this.f15327g[0].setAlpha(iM64514d);
        this.f15327g[1].setAlpha(iM64514d);
        this.f15327g[2].setAlpha(iM64514d);
        this.f15327g[3].setAlpha(iM64514d);
    }

    /* renamed from: g */
    public final void m18423g() {
        float f11 = this.f15333m;
        if (f11 < 0.5f) {
            float fM64514d = (float) AbstractC20114c.m64514d(f11, 0.0d, 0.5d, 0.0d, 1.0d);
            this.f15327g[0].setColor(((Integer) this.f15338r.evaluate(fM64514d, Integer.valueOf(this.f15321a), Integer.valueOf(this.f15322b))).intValue());
            this.f15327g[1].setColor(((Integer) this.f15338r.evaluate(fM64514d, Integer.valueOf(this.f15322b), Integer.valueOf(this.f15323c))).intValue());
            this.f15327g[2].setColor(((Integer) this.f15338r.evaluate(fM64514d, Integer.valueOf(this.f15323c), Integer.valueOf(this.f15324d))).intValue());
            this.f15327g[3].setColor(((Integer) this.f15338r.evaluate(fM64514d, Integer.valueOf(this.f15324d), Integer.valueOf(this.f15321a))).intValue());
            return;
        }
        float fM64514d2 = (float) AbstractC20114c.m64514d(f11, 0.5d, 1.0d, 0.0d, 1.0d);
        this.f15327g[0].setColor(((Integer) this.f15338r.evaluate(fM64514d2, Integer.valueOf(this.f15322b), Integer.valueOf(this.f15323c))).intValue());
        this.f15327g[1].setColor(((Integer) this.f15338r.evaluate(fM64514d2, Integer.valueOf(this.f15323c), Integer.valueOf(this.f15324d))).intValue());
        this.f15327g[2].setColor(((Integer) this.f15338r.evaluate(fM64514d2, Integer.valueOf(this.f15324d), Integer.valueOf(this.f15321a))).intValue());
        this.f15327g[3].setColor(((Integer) this.f15338r.evaluate(fM64514d2, Integer.valueOf(this.f15321a), Integer.valueOf(this.f15322b))).intValue());
    }

    public float getCurrentProgress() {
        return this.f15333m;
    }

    /* renamed from: h */
    public final void m18424h() {
        float f11 = this.f15333m;
        if (f11 < 0.3f) {
            this.f15337q = (float) AbstractC20114c.m64514d(f11, 0.0d, 0.30000001192092896d, 0.0d, this.f15331k);
        } else {
            this.f15337q = this.f15331k;
        }
        float f12 = this.f15333m;
        if (f12 < 0.2d) {
            this.f15336p = this.f15332l;
        } else {
            if (f12 >= 0.5d) {
                this.f15336p = (float) AbstractC20114c.m64514d(f12, 0.5d, 1.0d, this.f15332l * 0.3f, 0.0d);
                return;
            }
            double d11 = f12;
            float f13 = this.f15332l;
            this.f15336p = (float) AbstractC20114c.m64514d(d11, 0.20000000298023224d, 0.5d, f13, f13 * 0.3d);
        }
    }

    /* renamed from: i */
    public final void m18425i() {
        float f11 = this.f15333m;
        if (f11 < 0.3f) {
            this.f15334n = (float) AbstractC20114c.m64514d(f11, 0.0d, 0.30000001192092896d, 0.0d, this.f15330j * 0.8f);
        } else {
            this.f15334n = (float) AbstractC20114c.m64514d(f11, 0.30000001192092896d, 1.0d, 0.8f * r3, this.f15330j);
        }
        float f12 = this.f15333m;
        if (f12 < 0.7d) {
            this.f15335o = this.f15332l;
        } else {
            this.f15335o = (float) AbstractC20114c.m64514d(f12, 0.699999988079071d, 1.0d, this.f15332l, 0.0d);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        m18418b(canvas);
        m18417a(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        int i13;
        super.onMeasure(i11, i12);
        int i14 = this.f15325e;
        if (i14 == 0 || (i13 = this.f15326f) == 0) {
            return;
        }
        setMeasuredDimension(i14, i13);
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        int i15 = i11 / 2;
        this.f15328h = i15;
        this.f15329i = i12 / 2;
        this.f15332l = 5.0f;
        float f11 = i15 - (5.0f * 2.0f);
        this.f15330j = f11;
        this.f15331k = f11 * 0.8f;
    }

    public void setCurrentProgress(float f11) {
        this.f15333m = f11;
        m18424h();
        m18425i();
        m18423g();
        m18422f();
        postInvalidate();
    }

    public DotsView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f15321a = -16121;
        this.f15322b = -26624;
        this.f15323c = -43230;
        this.f15324d = -769226;
        this.f15325e = 0;
        this.f15326f = 0;
        this.f15327g = new Paint[4];
        this.f15333m = 0.0f;
        this.f15334n = 0.0f;
        this.f15335o = 0.0f;
        this.f15336p = 0.0f;
        this.f15337q = 0.0f;
        this.f15338r = new ArgbEvaluator();
        m18419c();
    }
}
