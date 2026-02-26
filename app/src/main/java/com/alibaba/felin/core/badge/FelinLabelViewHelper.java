package com.alibaba.felin.core.badge;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import p620t9.AbstractC21812e;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public final class FelinLabelViewHelper {

    /* renamed from: a */
    public Paint f14498a;

    /* renamed from: b */
    public int f14499b;

    /* renamed from: c */
    public float f14500c;

    /* renamed from: d */
    public Rect f14501d;

    /* renamed from: e */
    public int f14502e;

    /* renamed from: f */
    public Paint f14503f;

    /* renamed from: g */
    public int f14504g;

    /* renamed from: h */
    public float f14505h;

    /* renamed from: i */
    public Rect f14506i;

    /* renamed from: j */
    public int f14507j;

    /* renamed from: k */
    public Paint f14508k;

    /* renamed from: l */
    public int f14509l;

    /* renamed from: m */
    public float f14510m;

    /* renamed from: n */
    public float f14511n;

    /* renamed from: o */
    public float f14512o;

    /* renamed from: p */
    public float f14513p;

    /* renamed from: q */
    public float f14514q;

    /* renamed from: r */
    public int f14515r;

    /* renamed from: s */
    public int f14516s;

    /* renamed from: t */
    public int f14517t;

    /* renamed from: v */
    public int f14519v;

    /* renamed from: w */
    public String f14520w;

    /* renamed from: x */
    public String f14521x;

    /* renamed from: u */
    public int f14518u = 15;

    /* renamed from: y */
    public LABEL_STYLE f14522y = LABEL_STYLE.TRIANGLE_STYLE;

    /* renamed from: z */
    public LABEL_POS f14523z = LABEL_POS.LEFT_TOP;

    public enum LABEL_POS {
        LEFT_TOP,
        RIGHT_TOP,
        LEFT_BOTTOM,
        RIGHT_BOTTOM
    }

    public enum LABEL_STYLE {
        TRIANGLE_STYLE,
        CIRCLR_STYLE
    }

    public FelinLabelViewHelper(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64509F1);
        this.f14510m = typedArrayObtainStyledAttributes.getDimension(AbstractC21819l.f64548L1, context.getResources().getDimensionPixelSize(AbstractC21812e.f64355i));
        this.f14512o = typedArrayObtainStyledAttributes.getDimension(AbstractC21819l.f64536J1, 0.0f);
        this.f14511n = typedArrayObtainStyledAttributes.getDimension(AbstractC21819l.f64530I1, context.getResources().getDimensionPixelSize(AbstractC21812e.f64352f));
        this.f14513p = typedArrayObtainStyledAttributes.getDimension(AbstractC21819l.f64542K1, 0.0f);
        this.f14509l = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64523H1, -16776961);
        this.f14499b = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64584R1, -1);
        this.f14504g = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64560N1, -1);
        this.f14500c = typedArrayObtainStyledAttributes.getDimension(AbstractC21819l.f64590S1, context.getResources().getDimensionPixelSize(AbstractC21812e.f64354h));
        this.f14505h = typedArrayObtainStyledAttributes.getDimension(AbstractC21819l.f64566O1, context.getResources().getDimensionPixelSize(AbstractC21812e.f64353g));
        this.f14520w = typedArrayObtainStyledAttributes.getString(AbstractC21819l.f64578Q1);
        this.f14521x = typedArrayObtainStyledAttributes.getString(AbstractC21819l.f64554M1);
        this.f14502e = typedArrayObtainStyledAttributes.getInt(AbstractC21819l.f64596T1, 0);
        this.f14507j = typedArrayObtainStyledAttributes.getInt(AbstractC21819l.f64572P1, 0);
        this.f14514q = typedArrayObtainStyledAttributes.getInt(AbstractC21819l.f64516G1, -45);
        typedArrayObtainStyledAttributes.recycle();
        m17991e();
        m17992f();
    }

    /* renamed from: a */
    public final void m17987a(View view, Canvas canvas) {
        canvas.save();
        if (this.f14523z == LABEL_POS.RIGHT_BOTTOM) {
            canvas.translate((view.getMeasuredWidth() - (this.f14519v * 2)) + this.f14517t, (view.getMeasuredHeight() - (this.f14519v * 2)) + this.f14517t);
        } else {
            canvas.translate((view.getMeasuredWidth() - (this.f14519v * 2)) + this.f14517t, (view.getMeasuredHeight() - (this.f14519v * 2)) + this.f14517t);
        }
        int i11 = this.f14519v;
        canvas.drawCircle(i11, i11, i11, this.f14508k);
        if (!TextUtils.isEmpty(this.f14521x)) {
            canvas.drawText(this.f14521x, this.f14519v, r0 + (this.f14506i.height() / 2), this.f14503f);
        }
        canvas.restore();
    }

    /* renamed from: b */
    public void m17988b(View view, Canvas canvas) {
        if (this.f14522y == LABEL_STYLE.TRIANGLE_STYLE) {
            m17989c(view, canvas);
        } else {
            m17987a(view, canvas);
        }
    }

    /* renamed from: c */
    public final void m17989c(View view, Canvas canvas) {
        if (canvas == null || view == null) {
            throw new IllegalArgumentException("LabelViewHelper draw canvas or view cant't be null!");
        }
        canvas.save();
        float f11 = this.f14514q;
        if (f11 == -45.0f) {
            canvas.translate((-this.f14515r) / 2, 0.0f);
            canvas.rotate(this.f14514q, this.f14515r / 2, 0.0f);
        } else if (f11 == 45.0f) {
            canvas.translate(view.getMeasuredWidth() - ((int) (this.f14516s * Math.sqrt(2.0d))), -this.f14516s);
            canvas.rotate(this.f14514q, 0.0f, this.f14516s);
        }
        Path path = new Path();
        path.moveTo(0.0f, this.f14516s);
        if (this.f14513p < 0.0f) {
            this.f14513p = 0.0f;
        }
        float f12 = this.f14515r / 2;
        float f13 = this.f14513p;
        path.lineTo(f12 - f13, f13);
        float f14 = this.f14515r / 2;
        float f15 = this.f14513p;
        path.lineTo(f14 + f15, f15);
        path.lineTo(this.f14515r, this.f14516s);
        path.close();
        canvas.drawPath(path, this.f14508k);
        if (!TextUtils.isEmpty(this.f14520w)) {
            canvas.drawText(this.f14520w, this.f14515r / 2, this.f14513p + this.f14510m + this.f14501d.height(), this.f14498a);
        }
        if (!TextUtils.isEmpty(this.f14521x)) {
            canvas.drawText(this.f14521x, this.f14515r / 2, this.f14513p + this.f14510m + this.f14501d.height() + this.f14512o + this.f14506i.height(), this.f14503f);
        }
        canvas.restore();
    }

    /* renamed from: d */
    public int m17990d() {
        return this.f14516s;
    }

    /* renamed from: e */
    public final void m17991e() {
        this.f14501d = new Rect();
        this.f14506i = new Rect();
        Paint paint = new Paint(1);
        this.f14498a = paint;
        paint.setColor(this.f14499b);
        Paint paint2 = this.f14498a;
        Paint.Align align = Paint.Align.CENTER;
        paint2.setTextAlign(align);
        this.f14498a.setTextSize(this.f14500c);
        int i11 = this.f14502e;
        if (i11 == 1) {
            this.f14498a.setTypeface(Typeface.SANS_SERIF);
        } else if (i11 == 2) {
            this.f14498a.setTypeface(Typeface.DEFAULT_BOLD);
        }
        Paint paint3 = new Paint(1);
        this.f14503f = paint3;
        paint3.setColor(this.f14504g);
        this.f14503f.setTextAlign(align);
        this.f14503f.setTextSize(this.f14505h);
        int i12 = this.f14507j;
        if (i12 == 1) {
            this.f14503f.setTypeface(Typeface.SANS_SERIF);
        } else if (i12 == 2) {
            this.f14503f.setTypeface(Typeface.DEFAULT_BOLD);
        }
        Paint paint4 = new Paint(1);
        this.f14508k = paint4;
        paint4.setColor(this.f14509l);
    }

    /* renamed from: f */
    public final void m17992f() {
        if (!TextUtils.isEmpty(this.f14520w)) {
            Paint paint = this.f14498a;
            String str = this.f14520w;
            paint.getTextBounds(str, 0, str.length(), this.f14501d);
        }
        if (!TextUtils.isEmpty(this.f14521x)) {
            Paint paint2 = this.f14503f;
            String str2 = this.f14521x;
            paint2.getTextBounds(str2, 0, str2.length(), this.f14506i);
        }
        LABEL_STYLE label_style = this.f14522y;
        if (label_style == LABEL_STYLE.TRIANGLE_STYLE) {
            int iHeight = (int) (this.f14513p + this.f14510m + this.f14512o + this.f14511n + this.f14501d.height() + this.f14506i.height());
            this.f14516s = iHeight;
            this.f14515r = iHeight * 2;
        } else if (label_style == LABEL_STYLE.CIRCLR_STYLE) {
            this.f14519v = this.f14518u + (this.f14506i.width() / 2);
        }
    }

    /* renamed from: g */
    public void m17993g(int i11) {
        this.f14508k.setColor(i11);
    }

    /* renamed from: h */
    public void m17994h(String str) {
        this.f14521x = str;
        m17992f();
    }

    /* renamed from: i */
    public void m17995i(String str) {
        this.f14520w = str;
        m17992f();
    }
}
