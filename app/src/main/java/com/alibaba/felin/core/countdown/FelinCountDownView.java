package com.alibaba.felin.core.countdown;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.ColorInt;
import com.p125uc.webview.export.extension.UCCore;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.List;
import p620t9.AbstractC21812e;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class FelinCountDownView extends View {

    /* renamed from: a */
    public int f14582a;

    /* renamed from: b */
    public int f14583b;

    /* renamed from: c */
    public int f14584c;

    /* renamed from: d */
    public int f14585d;

    /* renamed from: e */
    public int f14586e;

    /* renamed from: f */
    public boolean f14587f;

    /* renamed from: g */
    public Paint f14588g;

    /* renamed from: h */
    public Paint f14589h;

    /* renamed from: i */
    public Paint f14590i;

    /* renamed from: j */
    public Rect f14591j;

    /* renamed from: k */
    public List f14592k;

    /* renamed from: l */
    public int f14593l;

    /* renamed from: m */
    public float f14594m;

    /* renamed from: n */
    public int f14595n;

    /* renamed from: o */
    public List f14596o;

    public FelinCountDownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14591j = new Rect();
        this.f14592k = new ArrayList();
        this.f14594m = 0.0f;
        this.f14595n = 0;
        this.f14596o = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64735o0);
        this.f14582a = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64777u0, Color.parseColor("#e62e04"));
        this.f14587f = typedArrayObtainStyledAttributes.getBoolean(AbstractC21819l.f64763s0, false);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(AbstractC21819l.f64742p0, false);
        int color = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64784v0, getResources().getColor(R.color.white));
        this.f14583b = color;
        this.f14586e = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64770t0, color);
        String string = typedArrayObtainStyledAttributes.getString(AbstractC21819l.f64756r0);
        this.f14585d = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64798x0, getResources().getDimensionPixelOffset(AbstractC21812e.f64349c));
        this.f14593l = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64749q0, getResources().getDimensionPixelOffset(AbstractC21812e.f64350d));
        this.f14595n = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64791w0, (int) m18027a(context, 2.0f));
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.f14588g = paint;
        paint.setAntiAlias(true);
        this.f14588g.setColor(this.f14582a);
        this.f14588g.setTextSize(this.f14585d);
        this.f14588g.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f14589h = paint2;
        paint2.setColor(this.f14583b);
        this.f14589h.setTextSize(this.f14585d);
        this.f14589h.setAntiAlias(true);
        if (z11) {
            this.f14589h.setFakeBoldText(true);
        }
        if (string != null) {
            this.f14589h.setTypeface(Typeface.create(string, 0));
        }
        Paint paint3 = new Paint();
        this.f14590i = paint3;
        paint3.setColor(this.f14586e);
        this.f14590i.setTextSize(this.f14585d);
        this.f14590i.setAntiAlias(true);
        if (z11) {
            this.f14590i.setFakeBoldText(true);
        }
        if (string != null) {
            this.f14590i.setTypeface(Typeface.create(string, 0));
        }
        for (int i11 = 0; i11 < 3; i11++) {
            this.f14592k.add("00");
        }
    }

    /* renamed from: a */
    public static float m18027a(Context context, float f11) {
        return TypedValue.applyDimension(1, f11, context.getResources().getDisplayMetrics());
    }

    /* renamed from: b */
    public final int m18028b() {
        return ((int) Math.abs(this.f14589h.getFontMetrics().ascent)) + (this.f14595n * 2);
    }

    /* renamed from: c */
    public final int m18029c() {
        int size = this.f14592k.size();
        if (size == 0) {
            return 0;
        }
        int iMeasureText = 0;
        for (int i11 = 0; i11 < this.f14592k.size(); i11++) {
            iMeasureText += (int) this.f14589h.measureText((String) this.f14592k.get(i11));
        }
        float fMax = Math.max(this.f14589h.measureText(StringUtils.PROCESS_POSTFIX_DELIMITER), (this.f14589h.measureText("22") + (this.f14595n * 2)) / 4.0f);
        this.f14594m = fMax;
        return iMeasureText + ((size - 1) * ((int) fMax)) + (size * 2 * this.f14595n) + 8;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f14592k.size() == 0) {
            return;
        }
        int measuredHeight = getMeasuredHeight();
        canvas.save();
        Rect rect = this.f14591j;
        int i11 = 0;
        rect.top = 0;
        rect.bottom = measuredHeight;
        Paint.FontMetrics fontMetrics = this.f14589h.getFontMetrics();
        float f11 = measuredHeight;
        float f12 = f11 - fontMetrics.bottom;
        float f13 = fontMetrics.top;
        float f14 = 2.0f;
        float f15 = ((f12 + f13) / 2.0f) - f13;
        canvas.translate(0.0f, f15);
        float f16 = this.f14595n;
        while (i11 < this.f14592k.size()) {
            String str = (String) this.f14592k.get(i11);
            float fMeasureText = this.f14589h.measureText(str);
            float fMeasureText2 = (this.f14594m - this.f14589h.measureText(StringUtils.PROCESS_POSTFIX_DELIMITER)) / f14;
            if (this.f14587f) {
                this.f14588g.setStrokeWidth(1.0f);
                this.f14588g.setStyle(Paint.Style.STROKE);
                this.f14588g.setColor(this.f14584c);
                Rect rect2 = this.f14591j;
                int i12 = this.f14595n;
                int i13 = ((int) f16) - i12;
                rect2.left = i13;
                rect2.right = i13 + ((int) fMeasureText) + (i12 * 2);
                RectF rectF = new RectF(this.f14591j);
                canvas.translate(0.0f, -f15);
                if (this.f14584c != 0) {
                    int i14 = this.f14593l;
                    canvas.drawRoundRect(rectF, i14, i14, this.f14588g);
                }
                this.f14588g.setStyle(Paint.Style.FILL);
                this.f14588g.setStrokeWidth(0.0f);
                this.f14588g.setColor(this.f14582a);
                Rect rect3 = this.f14591j;
                RectF rectF2 = new RectF(rect3.left + 1, rect3.top + 1, rect3.right - 1, rect3.bottom - 1);
                int i15 = this.f14593l;
                canvas.drawRoundRect(rectF2, i15, i15, this.f14588g);
                canvas.translate(0.0f, f15);
            }
            canvas.drawText(str, f16, 0.0f, this.f14589h);
            if (i11 != this.f14592k.size() - 1) {
                if (this.f14587f) {
                    this.f14588g.setStyle(Paint.Style.FILL);
                    this.f14588g.setStrokeWidth(0.0f);
                    this.f14588g.setColor(this.f14584c);
                    canvas.drawText(StringUtils.PROCESS_POSTFIX_DELIMITER, f16 + fMeasureText + this.f14595n + fMeasureText2, (-f15) / 12.0f, this.f14590i);
                } else {
                    canvas.drawText(StringUtils.PROCESS_POSTFIX_DELIMITER, f16 + fMeasureText + this.f14595n + fMeasureText2, (-f15) / 12.0f, this.f14590i);
                }
            }
            int i16 = this.f14595n;
            f16 += fMeasureText + i16 + this.f14594m + i16;
            i11++;
            f14 = 2.0f;
        }
        canvas.restore();
        canvas.save();
        canvas.translate(f11, f15);
    }

    public void finalize() throws Throwable {
        try {
            super.finalize();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public int getmBorderColor() {
        return this.f14584c;
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int iM18029c = m18029c();
        if (mode != Integer.MIN_VALUE) {
            iM18029c = Math.max(iM18029c, size);
        }
        if (mode2 != 1073741824) {
            i12 = View.MeasureSpec.makeMeasureSpec(m18028b(), UCCore.VERIFY_POLICY_QUICK);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(iM18029c, UCCore.VERIFY_POLICY_QUICK), i12);
    }

    public void setSplitTextColor(@ColorInt int i11) {
        if (this.f14586e != i11) {
            this.f14586e = i11;
            this.f14590i.setColor(i11);
            postInvalidate();
        }
    }

    public void setTextBackgroundColor(@ColorInt int i11) {
        this.f14587f = true;
        if (this.f14582a != i11) {
            this.f14582a = i11;
            this.f14588g.setColor(i11);
            postInvalidate();
        }
    }

    public void setTextColor(@ColorInt int i11) {
        if (this.f14583b != i11) {
            this.f14583b = i11;
            this.f14589h.setColor(i11);
            postInvalidate();
        }
    }

    public void setTextSize(float f11) {
        if (f11 < 0.0f) {
            return;
        }
        float f12 = getResources().getDisplayMetrics().density;
        if (f12 <= 0.0f) {
            f12 = 160.0f;
        }
        int i11 = (int) ((f11 * f12) + 0.5f);
        if (this.f14585d != i11) {
            this.f14585d = i11;
            this.f14589h.setTextSize(i11);
            this.f14590i.setTextSize(this.f14585d);
            if (this.f14587f) {
                this.f14588g.setTextSize(this.f14585d);
            }
            postInvalidate();
        }
    }

    public void setmBorderColor(int i11) {
        this.f14584c = i11;
    }

    public FelinCountDownView(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet);
    }
}
