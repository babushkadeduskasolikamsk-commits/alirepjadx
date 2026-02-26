package com.alibaba.felin.core.countdown;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.CountDownTimer;
import android.support.v4.media.AbstractC0272a;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.ColorInt;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.extension.UCExtension;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import p454oa.AbstractC19613c;
import p620t9.AbstractC21812e;
import p620t9.AbstractC21817j;
import p620t9.AbstractC21819l;
import p774y9.AbstractC23159a;
import p774y9.C23161c;
import p774y9.C23162d;
import p774y9.InterfaceC23160b;

/* loaded from: classes4.dex */
public class RichFloorCountDownView extends View {

    /* renamed from: a */
    public int f14597a;

    /* renamed from: b */
    public int f14598b;

    /* renamed from: c */
    public int f14599c;

    /* renamed from: d */
    public int f14600d;

    /* renamed from: e */
    public int f14601e;

    /* renamed from: f */
    public int f14602f;

    /* renamed from: g */
    public int f14603g;

    /* renamed from: h */
    public boolean f14604h;

    /* renamed from: i */
    public Paint f14605i;

    /* renamed from: j */
    public Paint f14606j;

    /* renamed from: k */
    public CountDownTimerC4270a f14607k;

    /* renamed from: l */
    public List f14608l;

    /* renamed from: m */
    public int f14609m;

    /* renamed from: n */
    public int f14610n;

    /* renamed from: o */
    public long f14611o;

    /* renamed from: p */
    public int f14612p;

    /* renamed from: q */
    public InterfaceC23160b f14613q;

    /* renamed from: r */
    public List f14614r;

    /* renamed from: com.alibaba.felin.core.countdown.RichFloorCountDownView$a */
    public static class CountDownTimerC4270a extends CountDownTimer {

        /* renamed from: a */
        public WeakReference f14615a;

        /* renamed from: b */
        public int f14616b;

        public CountDownTimerC4270a(long j11, long j12, RichFloorCountDownView richFloorCountDownView) {
            super(j11, j12);
            this.f14616b = 2;
            this.f14615a = new WeakReference(richFloorCountDownView);
            richFloorCountDownView.setUpViewWidth(j11);
        }

        /* renamed from: a */
        public final void m18037a(long j11) {
            RichFloorCountDownView richFloorCountDownView = (RichFloorCountDownView) this.f14615a.get();
            if (richFloorCountDownView == null) {
                cancel();
                return;
            }
            richFloorCountDownView.m18033d(j11);
            if (richFloorCountDownView.f14614r == null || richFloorCountDownView.f14614r.size() <= 0) {
                return;
            }
            AbstractC0272a.m854a(richFloorCountDownView.f14614r.get(0));
            throw null;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            m18037a(0L);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j11) {
            int i11 = this.f14616b;
            if (i11 != 2) {
                this.f14616b = i11 + 1;
            } else {
                m18037a(j11);
                this.f14616b--;
            }
        }
    }

    public RichFloorCountDownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14608l = new ArrayList();
        this.f14610n = 0;
        this.f14614r = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64628Y3);
        this.f14598b = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64690h4, Color.parseColor("#e62e04"));
        this.f14604h = typedArrayObtainStyledAttributes.getBoolean(AbstractC21819l.f64683g4, false);
        this.f14599c = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64641a4, 0);
        this.f14600d = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64648b4, UCExtension.EXTEND_INPUT_TYPE_MASK);
        this.f14597a = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64655c4, UCExtension.EXTEND_INPUT_TYPE_MASK);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(AbstractC21819l.f64669e4, false);
        this.f14601e = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64697i4, -1);
        String string = typedArrayObtainStyledAttributes.getString(AbstractC21819l.f64676f4);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64711k4, getResources().getDimensionPixelOffset(AbstractC21812e.f64347a));
        this.f14602f = dimensionPixelSize;
        this.f14603g = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64662d4, dimensionPixelSize);
        this.f14609m = getResources().getDimensionPixelOffset(AbstractC21812e.f64348b);
        this.f14612p = typedArrayObtainStyledAttributes.getInt(AbstractC21819l.f64634Z3, 0);
        this.f14610n = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64704j4, (int) m18031b(context, 2.0f));
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.f14605i = paint;
        paint.setAntiAlias(true);
        this.f14605i.setColor(this.f14598b);
        this.f14605i.setTextSize(this.f14602f);
        this.f14605i.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f14606j = paint2;
        paint2.setColor(this.f14601e);
        this.f14606j.setTextSize(this.f14602f);
        this.f14606j.setAntiAlias(true);
        if (z11) {
            this.f14606j.setFakeBoldText(true);
        }
        if (string != null) {
            this.f14606j.setTypeface(Typeface.create(string, 0));
        }
        this.f14613q = C23161c.m73417a(this.f14606j, this.f14605i).m73426j(this.f14612p).m73423g(this.f14610n).m73419c(this.f14609m).m73424h(this.f14604h).m73420d(this.f14599c).m73421e(this.f14600d).m73422f(this.f14603g).m73425i(this.f14597a).m73418b();
        m18032c();
    }

    /* renamed from: b */
    public static float m18031b(Context context, float f11) {
        return TypedValue.applyDimension(1, f11, context.getResources().getDisplayMetrics());
    }

    /* renamed from: c */
    public final void m18032c() {
        this.f14608l.clear();
        int i11 = this.f14612p;
        int i12 = 0;
        if (i11 == 1) {
            this.f14608l.add("0");
            this.f14608l.add(getContext().getString(AbstractC21817j.f64459c));
            while (i12 < 3) {
                this.f14608l.add("00");
                i12++;
            }
            return;
        }
        if (i11 == 4) {
            this.f14608l.add("0");
            this.f14608l.add(getContext().getString(AbstractC21817j.f64463g));
            while (i12 < 3) {
                this.f14608l.add("00");
                i12++;
            }
            return;
        }
        if (i11 == 2) {
            while (i12 < 3) {
                this.f14608l.add("00");
                i12++;
            }
        } else {
            while (i12 < 3) {
                this.f14608l.add("00");
                i12++;
            }
        }
    }

    /* renamed from: d */
    public void m18033d(long j11) {
        this.f14613q.mo73400a(getContext(), j11, this.f14608l);
        invalidate();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        this.f14613q.mo73415b(this, canvas, this.f14608l);
    }

    /* renamed from: e */
    public void m18034e() {
        CountDownTimerC4270a countDownTimerC4270a = this.f14607k;
        if (countDownTimerC4270a != null) {
            countDownTimerC4270a.cancel();
        }
    }

    /* renamed from: f */
    public void m18035f() {
        m18036g(this.f14611o - System.currentTimeMillis());
    }

    public void finalize() throws Throwable {
        try {
            CountDownTimerC4270a countDownTimerC4270a = this.f14607k;
            if (countDownTimerC4270a != null) {
                countDownTimerC4270a.cancel();
            }
            super.finalize();
        } catch (Exception e11) {
            AbstractC19613c.m62631b("", e11);
        }
    }

    /* renamed from: g */
    public void m18036g(long j11) {
        if (j11 < 0) {
            return;
        }
        CountDownTimerC4270a countDownTimerC4270a = this.f14607k;
        if (countDownTimerC4270a != null) {
            countDownTimerC4270a.cancel();
        }
        this.f14611o = System.currentTimeMillis() + j11;
        CountDownTimerC4270a countDownTimerC4270a2 = new CountDownTimerC4270a(j11, 500L, this);
        this.f14607k = countDownTimerC4270a2;
        countDownTimerC4270a2.start();
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f14611o >= System.currentTimeMillis()) {
            m18035f();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m18034e();
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int iMo73416c = this.f14613q.mo73416c(this.f14608l);
        if (mode != Integer.MIN_VALUE) {
            iMo73416c = Math.max(iMo73416c, size);
        }
        if (mode2 != 1073741824) {
            i12 = View.MeasureSpec.makeMeasureSpec(this.f14613q.mo73401d(this.f14608l), UCCore.VERIFY_POLICY_QUICK);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMo73416c, UCCore.VERIFY_POLICY_QUICK), i12);
    }

    public void setCountDownTimer(CountDownTimerC4270a countDownTimerC4270a) {
        this.f14607k = countDownTimerC4270a;
    }

    public void setCountDownViewBehavior(InterfaceC23160b interfaceC23160b) {
        this.f14613q = interfaceC23160b;
        m18032c();
        requestLayout();
    }

    public void setCountDownViewBehaviorType(int i11) {
        if (this.f14612p == i11) {
            return;
        }
        this.f14612p = i11;
        this.f14613q = C23161c.m73417a(this.f14606j, this.f14605i).m73426j(i11).m73423g(this.f14610n).m73419c(this.f14609m).m73424h(this.f14604h).m73420d(this.f14599c).m73421e(this.f14600d).m73422f(this.f14603g).m73425i(this.f14597a).m73418b();
        m18032c();
        requestLayout();
    }

    public void setFontFamily(Typeface typeface) {
        this.f14606j.setTypeface(typeface);
    }

    public void setGap(int i11) {
        if (i11 < 0 || this.f14610n == i11) {
            return;
        }
        this.f14610n = i11;
        InterfaceC23160b interfaceC23160b = this.f14613q;
        if (interfaceC23160b instanceof AbstractC23159a) {
            ((AbstractC23159a) interfaceC23160b).mo73412o(i11);
            postInvalidate();
        }
    }

    public void setItemRadius(int i11) {
        if (i11 < 0 || this.f14609m == i11) {
            return;
        }
        this.f14609m = i11;
        InterfaceC23160b interfaceC23160b = this.f14613q;
        if (interfaceC23160b instanceof AbstractC23159a) {
            ((AbstractC23159a) interfaceC23160b).mo73408k(i11);
            postInvalidate();
        }
    }

    public void setShowTextBackground(boolean z11) {
        this.f14604h = z11;
        InterfaceC23160b interfaceC23160b = this.f14613q;
        if (interfaceC23160b instanceof AbstractC23159a) {
            ((AbstractC23159a) interfaceC23160b).mo73413p(z11);
        }
    }

    public void setSplitTextColor(int i11) {
        this.f14597a = i11;
        InterfaceC23160b interfaceC23160b = this.f14613q;
        if (interfaceC23160b instanceof C23162d) {
            ((C23162d) interfaceC23160b).mo73414q(i11);
            postInvalidate();
        }
    }

    public void setTextBackgroundColor(@ColorInt int i11) {
        this.f14604h = true;
        if (this.f14598b != i11) {
            this.f14598b = i11;
            InterfaceC23160b interfaceC23160b = this.f14613q;
            if (interfaceC23160b instanceof AbstractC23159a) {
                ((AbstractC23159a) interfaceC23160b).mo73413p(true);
            }
            this.f14605i.setColor(this.f14598b);
            postInvalidate();
        }
    }

    public void setTextColor(@ColorInt int i11) {
        if (this.f14601e != i11) {
            this.f14601e = i11;
            this.f14606j.setColor(i11);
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
        if (this.f14602f != i11) {
            this.f14602f = i11;
            this.f14606j.setTextSize(i11);
            if (this.f14604h) {
                this.f14605i.setTextSize(this.f14602f);
            }
            postInvalidate();
        }
    }

    public void setTextSizeByPx(int i11) {
        if (i11 >= 0 && this.f14602f != i11) {
            this.f14602f = i11;
            this.f14606j.setTextSize(i11);
            if (this.f14604h) {
                this.f14605i.setTextSize(this.f14602f);
            }
            postInvalidate();
        }
    }

    public void setTimeBold(boolean z11) {
        Paint paint = this.f14606j;
        if (paint != null) {
            paint.setFakeBoldText(z11);
            postInvalidate();
        }
    }

    public void setUnitBackgroundColor(@ColorInt int i11) {
        this.f14604h = true;
        if (this.f14599c != i11) {
            this.f14599c = i11;
            InterfaceC23160b interfaceC23160b = this.f14613q;
            if (interfaceC23160b instanceof AbstractC23159a) {
                ((AbstractC23159a) interfaceC23160b).mo73413p(true);
                ((AbstractC23159a) this.f14613q).mo73409l(this.f14599c);
            }
            postInvalidate();
        }
    }

    public void setUnitColor(@ColorInt int i11) {
        if (this.f14600d != i11) {
            this.f14600d = i11;
            InterfaceC23160b interfaceC23160b = this.f14613q;
            if (interfaceC23160b instanceof AbstractC23159a) {
                ((AbstractC23159a) interfaceC23160b).mo73410m(i11);
            }
            postInvalidate();
        }
    }

    public void setUnitTextSize(float f11) {
        if (f11 < 0.0f) {
            return;
        }
        float f12 = getResources().getDisplayMetrics().density;
        if (f12 <= 0.0f) {
            f12 = 160.0f;
        }
        int i11 = (int) ((f11 * f12) + 0.5f);
        if (this.f14603g != i11) {
            this.f14603g = i11;
            InterfaceC23160b interfaceC23160b = this.f14613q;
            if (interfaceC23160b instanceof AbstractC23159a) {
                ((AbstractC23159a) interfaceC23160b).mo73411n(i11);
            }
            postInvalidate();
        }
    }

    public void setUnitTextSizeByPx(int i11) {
        if (i11 >= 0 && this.f14603g != i11) {
            this.f14603g = i11;
            InterfaceC23160b interfaceC23160b = this.f14613q;
            if (interfaceC23160b instanceof AbstractC23159a) {
                ((AbstractC23159a) interfaceC23160b).mo73411n(i11);
            }
            postInvalidate();
        }
    }

    public void setUpViewWidth(long j11) {
        this.f14613q.mo73400a(getContext(), j11, this.f14608l);
    }

    public RichFloorCountDownView(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet);
    }
}
