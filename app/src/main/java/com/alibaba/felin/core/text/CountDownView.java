package com.alibaba.felin.core.text;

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
public class CountDownView extends View {

    /* renamed from: a */
    public int f15257a;

    /* renamed from: b */
    public int f15258b;

    /* renamed from: c */
    public int f15259c;

    /* renamed from: d */
    public boolean f15260d;

    /* renamed from: e */
    public Paint f15261e;

    /* renamed from: f */
    public Paint f15262f;

    /* renamed from: g */
    public Rect f15263g;

    /* renamed from: h */
    public List f15264h;

    /* renamed from: i */
    public int f15265i;

    /* renamed from: j */
    public float f15266j;

    /* renamed from: k */
    public int f15267k;

    /* renamed from: l */
    public List f15268l;

    public CountDownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15263g = new Rect();
        this.f15264h = new ArrayList();
        this.f15266j = 0.0f;
        this.f15267k = 0;
        this.f15268l = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64735o0);
        this.f15257a = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64777u0, Color.parseColor("#e62e04"));
        this.f15260d = typedArrayObtainStyledAttributes.getBoolean(AbstractC21819l.f64763s0, false);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(AbstractC21819l.f64742p0, false);
        this.f15258b = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64784v0, getResources().getColor(R.color.white));
        String string = typedArrayObtainStyledAttributes.getString(AbstractC21819l.f64756r0);
        this.f15259c = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64798x0, getResources().getDimensionPixelOffset(AbstractC21812e.f64349c));
        this.f15265i = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64749q0, getResources().getDimensionPixelOffset(AbstractC21812e.f64350d));
        this.f15267k = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64791w0, (int) m18388a(context, 2.0f));
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.f15261e = paint;
        paint.setAntiAlias(true);
        this.f15261e.setColor(this.f15257a);
        this.f15261e.setTextSize(this.f15259c);
        this.f15261e.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f15262f = paint2;
        paint2.setColor(this.f15258b);
        this.f15262f.setTextSize(this.f15259c);
        this.f15262f.setAntiAlias(true);
        if (z11) {
            this.f15262f.setFakeBoldText(true);
        }
        if (string != null) {
            this.f15262f.setTypeface(Typeface.create(string, 0));
        }
        for (int i11 = 0; i11 < 3; i11++) {
            this.f15264h.add("00");
        }
    }

    /* renamed from: a */
    public static float m18388a(Context context, float f11) {
        return TypedValue.applyDimension(1, f11, context.getResources().getDisplayMetrics());
    }

    /* renamed from: b */
    public final int m18389b() {
        return ((int) Math.abs(this.f15262f.getFontMetrics().ascent)) + (this.f15267k * 2);
    }

    /* renamed from: c */
    public final int m18390c() {
        int size = this.f15264h.size();
        if (size == 0) {
            return 0;
        }
        int iMeasureText = 0;
        for (int i11 = 0; i11 < this.f15264h.size(); i11++) {
            iMeasureText += (int) this.f15262f.measureText((String) this.f15264h.get(i11));
        }
        float fMax = Math.max(this.f15262f.measureText(StringUtils.PROCESS_POSTFIX_DELIMITER), (this.f15262f.measureText("22") + (this.f15267k * 2)) / 4.0f);
        this.f15266j = fMax;
        return iMeasureText + ((size - 1) * ((int) fMax)) + (size * 2 * this.f15267k);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f15264h.size() == 0) {
            return;
        }
        int measuredHeight = getMeasuredHeight();
        canvas.save();
        Rect rect = this.f15263g;
        rect.top = 0;
        rect.bottom = measuredHeight;
        Paint.FontMetrics fontMetrics = this.f15262f.getFontMetrics();
        float f11 = measuredHeight;
        float f12 = f11 - fontMetrics.bottom;
        float f13 = fontMetrics.top;
        float f14 = ((f12 + f13) / 2.0f) - f13;
        canvas.translate(0.0f, f14);
        float f15 = this.f15267k;
        for (int i11 = 0; i11 < this.f15264h.size(); i11++) {
            String str = (String) this.f15264h.get(i11);
            float fMeasureText = this.f15262f.measureText(str);
            float fMeasureText2 = (this.f15266j - this.f15262f.measureText(StringUtils.PROCESS_POSTFIX_DELIMITER)) / 2.0f;
            if (this.f15260d) {
                Rect rect2 = this.f15263g;
                int i12 = this.f15267k;
                int i13 = ((int) f15) - i12;
                rect2.left = i13;
                rect2.right = i13 + ((int) fMeasureText) + (i12 * 2);
                RectF rectF = new RectF(this.f15263g);
                canvas.translate(0.0f, -f14);
                int i14 = this.f15265i;
                canvas.drawRoundRect(rectF, i14, i14, this.f15261e);
                canvas.translate(0.0f, f14);
            }
            canvas.drawText(str, f15, 0.0f, this.f15262f);
            if (i11 != this.f15264h.size() - 1) {
                if (this.f15260d) {
                    canvas.drawText(StringUtils.PROCESS_POSTFIX_DELIMITER, f15 + fMeasureText + this.f15267k + fMeasureText2, (-f14) / 12.0f, this.f15261e);
                } else {
                    canvas.drawText(StringUtils.PROCESS_POSTFIX_DELIMITER, f15 + fMeasureText + this.f15267k + fMeasureText2, (-f14) / 12.0f, this.f15262f);
                }
            }
            int i15 = this.f15267k;
            f15 += fMeasureText + i15 + this.f15266j + i15;
        }
        canvas.restore();
        canvas.save();
        canvas.translate(f11, f14);
    }

    public void finalize() throws Throwable {
        try {
            super.finalize();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int iM18390c = m18390c();
        if (mode != Integer.MIN_VALUE) {
            iM18390c = Math.max(iM18390c, size);
        }
        if (mode2 != 1073741824) {
            i12 = View.MeasureSpec.makeMeasureSpec(m18389b(), UCCore.VERIFY_POLICY_QUICK);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(iM18390c, UCCore.VERIFY_POLICY_QUICK), i12);
    }

    public void setTextBackgroundColor(@ColorInt int i11) {
        this.f15260d = true;
        if (this.f15257a != i11) {
            this.f15257a = i11;
            this.f15261e.setColor(i11);
            postInvalidate();
        }
    }

    public void setTextColor(@ColorInt int i11) {
        if (this.f15258b != i11) {
            this.f15258b = i11;
            this.f15262f.setColor(i11);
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
        if (this.f15259c != i11) {
            this.f15259c = i11;
            this.f15262f.setTextSize(i11);
            if (this.f15260d) {
                this.f15261e.setTextSize(this.f15259c);
            }
            postInvalidate();
        }
    }

    public void setUpViewWidth(long j11) {
    }

    public CountDownView(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet);
    }
}
