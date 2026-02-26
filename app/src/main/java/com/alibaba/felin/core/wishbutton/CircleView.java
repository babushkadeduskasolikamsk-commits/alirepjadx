package com.alibaba.felin.core.wishbutton;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import androidx.annotation.ColorInt;
import pa.AbstractC20114c;

/* loaded from: classes4.dex */
public class CircleView extends View {

    /* renamed from: m */
    public static final Property f15306m = new C4395a(Float.class, "innerCircleRadiusProgress");

    /* renamed from: n */
    public static final Property f15307n = new C4396b(Float.class, "outerCircleRadiusProgress");

    /* renamed from: a */
    public int f15308a;

    /* renamed from: b */
    public int f15309b;

    /* renamed from: c */
    public ArgbEvaluator f15310c;

    /* renamed from: d */
    public Paint f15311d;

    /* renamed from: e */
    public Paint f15312e;

    /* renamed from: f */
    public Bitmap f15313f;

    /* renamed from: g */
    public Canvas f15314g;

    /* renamed from: h */
    public float f15315h;

    /* renamed from: i */
    public float f15316i;

    /* renamed from: j */
    public int f15317j;

    /* renamed from: k */
    public int f15318k;

    /* renamed from: l */
    public int f15319l;

    /* renamed from: com.alibaba.felin.core.wishbutton.CircleView$a */
    public static class C4395a extends Property {
        public C4395a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(CircleView circleView) {
            return Float.valueOf(circleView.getInnerCircleRadiusProgress());
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(CircleView circleView, Float f11) {
            circleView.setInnerCircleRadiusProgress(f11.floatValue());
        }
    }

    /* renamed from: com.alibaba.felin.core.wishbutton.CircleView$b */
    public static class C4396b extends Property {
        public C4396b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(CircleView circleView) {
            return Float.valueOf(circleView.getOuterCircleRadiusProgress());
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(CircleView circleView, Float f11) {
            circleView.setOuterCircleRadiusProgress(f11.floatValue());
        }
    }

    public CircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15308a = -43230;
        this.f15309b = -16121;
        this.f15310c = new ArgbEvaluator();
        this.f15311d = new Paint();
        this.f15312e = new Paint();
        this.f15315h = 0.0f;
        this.f15316i = 0.0f;
        this.f15317j = 0;
        this.f15318k = 0;
        m18410a();
    }

    /* renamed from: a */
    public final void m18410a() {
        this.f15311d.setStyle(Paint.Style.FILL);
        this.f15312e.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    /* renamed from: b */
    public void m18411b(int i11, int i12) {
        this.f15317j = i11;
        this.f15318k = i12;
        invalidate();
    }

    /* renamed from: c */
    public final void m18412c() {
        this.f15311d.setColor(((Integer) this.f15310c.evaluate((float) AbstractC20114c.m64514d((float) AbstractC20114c.m64511a(this.f15315h, 0.5d, 1.0d), 0.5d, 1.0d, 0.0d, 1.0d), Integer.valueOf(this.f15308a), Integer.valueOf(this.f15309b))).intValue());
    }

    public float getInnerCircleRadiusProgress() {
        return this.f15316i;
    }

    public float getOuterCircleRadiusProgress() {
        return this.f15315h;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f15314g.drawColor(16777215, PorterDuff.Mode.CLEAR);
        this.f15314g.drawCircle(getWidth() / 2, getHeight() / 2, this.f15315h * this.f15319l, this.f15311d);
        this.f15314g.drawCircle(getWidth() / 2, getHeight() / 2, this.f15316i * this.f15319l, this.f15312e);
        canvas.drawBitmap(this.f15313f, 0.0f, 0.0f, (Paint) null);
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        int i13;
        super.onMeasure(i11, i12);
        int i14 = this.f15317j;
        if (i14 == 0 || (i13 = this.f15318k) == 0) {
            return;
        }
        setMeasuredDimension(i14, i13);
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        this.f15319l = i11 / 2;
        this.f15313f = Bitmap.createBitmap(getWidth(), getWidth(), Bitmap.Config.ARGB_8888);
        this.f15314g = new Canvas(this.f15313f);
    }

    public void setEndColor(@ColorInt int i11) {
        this.f15309b = i11;
        invalidate();
    }

    public void setInnerCircleRadiusProgress(float f11) {
        this.f15316i = f11;
        postInvalidate();
    }

    public void setOuterCircleRadiusProgress(float f11) {
        this.f15315h = f11;
        m18412c();
        postInvalidate();
    }

    public void setStartColor(@ColorInt int i11) {
        this.f15308a = i11;
        invalidate();
    }

    public CircleView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f15308a = -43230;
        this.f15309b = -16121;
        this.f15310c = new ArgbEvaluator();
        this.f15311d = new Paint();
        this.f15312e = new Paint();
        this.f15315h = 0.0f;
        this.f15316i = 0.0f;
        this.f15317j = 0;
        this.f15318k = 0;
        m18410a();
    }
}
