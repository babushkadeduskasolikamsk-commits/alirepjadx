package com.google.android.material.timepicker;

import a20.AbstractC0078i;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.android.material.internal.AbstractC10946e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k10.AbstractC17635c;
import k10.AbstractC17637e;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import l10.AbstractC18834a;
import z10.AbstractC23298a;

/* loaded from: classes5.dex */
class ClockHandView extends View {

    /* renamed from: a */
    public final int f34694a;

    /* renamed from: b */
    public final TimeInterpolator f34695b;

    /* renamed from: c */
    public final ValueAnimator f34696c;

    /* renamed from: d */
    public boolean f34697d;

    /* renamed from: e */
    public float f34698e;

    /* renamed from: f */
    public float f34699f;

    /* renamed from: g */
    public boolean f34700g;

    /* renamed from: h */
    public final int f34701h;

    /* renamed from: i */
    public boolean f34702i;

    /* renamed from: j */
    public final List f34703j;

    /* renamed from: k */
    public final int f34704k;

    /* renamed from: l */
    public final float f34705l;

    /* renamed from: m */
    public final Paint f34706m;

    /* renamed from: n */
    public final RectF f34707n;

    /* renamed from: o */
    public final int f34708o;

    /* renamed from: p */
    public float f34709p;

    /* renamed from: q */
    public boolean f34710q;

    /* renamed from: r */
    public double f34711r;

    /* renamed from: s */
    public int f34712s;

    /* renamed from: t */
    public int f34713t;

    /* renamed from: com.google.android.material.timepicker.ClockHandView$a */
    public class C11107a extends AnimatorListenerAdapter {
        public C11107a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    /* renamed from: com.google.android.material.timepicker.ClockHandView$b */
    public interface InterfaceC11108b {
        /* renamed from: b */
        void mo40326b(float f11, boolean z11);
    }

    public ClockHandView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC17635c.f50840I);
    }

    /* renamed from: a */
    public static /* synthetic */ void m40327a(ClockHandView clockHandView, ValueAnimator valueAnimator) {
        clockHandView.getClass();
        clockHandView.m40341o(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
    }

    /* renamed from: b */
    public void m40328b(InterfaceC11108b interfaceC11108b) {
        this.f34703j.add(interfaceC11108b);
    }

    /* renamed from: c */
    public final void m40329c(float f11, float f12) {
        this.f34713t = AbstractC23298a.m73694a((float) (getWidth() / 2), (float) (getHeight() / 2), f11, f12) > ((float) m40334h(2)) + AbstractC10946e0.m39120g(getContext(), 12) ? 1 : 2;
    }

    /* renamed from: d */
    public final void m40330d(Canvas canvas) {
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float f11 = width;
        float fM40334h = m40334h(this.f34713t);
        float fCos = (((float) Math.cos(this.f34711r)) * fM40334h) + f11;
        float f12 = height;
        float fSin = (fM40334h * ((float) Math.sin(this.f34711r))) + f12;
        this.f34706m.setStrokeWidth(0.0f);
        canvas.drawCircle(fCos, fSin, this.f34704k, this.f34706m);
        double dSin = Math.sin(this.f34711r);
        double dCos = Math.cos(this.f34711r);
        this.f34706m.setStrokeWidth(this.f34708o);
        canvas.drawLine(f11, f12, width + ((int) (dCos * d)), height + ((int) (d * dSin)), this.f34706m);
        canvas.drawCircle(f11, f12, this.f34705l, this.f34706m);
    }

    /* renamed from: e */
    public RectF m40331e() {
        return this.f34707n;
    }

    /* renamed from: f */
    public final int m40332f(float f11, float f12) {
        int degrees = (int) Math.toDegrees(Math.atan2(f12 - (getHeight() / 2), f11 - (getWidth() / 2)));
        int i11 = degrees + 90;
        return i11 < 0 ? degrees + 450 : i11;
    }

    /* renamed from: g */
    public float m40333g() {
        return this.f34709p;
    }

    /* renamed from: h */
    public final int m40334h(int i11) {
        return i11 == 2 ? Math.round(this.f34712s * 0.66f) : this.f34712s;
    }

    /* renamed from: i */
    public int m40335i() {
        return this.f34704k;
    }

    /* renamed from: j */
    public final Pair m40336j(float f11) {
        float fM40333g = m40333g();
        if (Math.abs(fM40333g - f11) > 180.0f) {
            if (fM40333g > 180.0f && f11 < 180.0f) {
                f11 += 360.0f;
            }
            if (fM40333g < 180.0f && f11 > 180.0f) {
                fM40333g += 360.0f;
            }
        }
        return new Pair(Float.valueOf(fM40333g), Float.valueOf(f11));
    }

    /* renamed from: k */
    public final boolean m40337k(float f11, float f12, boolean z11, boolean z12, boolean z13) {
        float fM40332f = m40332f(f11, f12);
        boolean z14 = false;
        boolean z15 = m40333g() != fM40332f;
        if (z12 && z15) {
            return true;
        }
        if (!z15 && !z11) {
            return false;
        }
        if (z13 && this.f34697d) {
            z14 = true;
        }
        m40340n(fM40332f, z14);
        return true;
    }

    /* renamed from: l */
    public void m40338l(int i11) {
        this.f34712s = i11;
        invalidate();
    }

    /* renamed from: m */
    public void m40339m(float f11) {
        m40340n(f11, false);
    }

    /* renamed from: n */
    public void m40340n(float f11, boolean z11) {
        ValueAnimator valueAnimator = this.f34696c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z11) {
            m40341o(f11, false);
            return;
        }
        Pair pairM40336j = m40336j(f11);
        this.f34696c.setFloatValues(((Float) pairM40336j.first).floatValue(), ((Float) pairM40336j.second).floatValue());
        this.f34696c.setDuration(this.f34694a);
        this.f34696c.setInterpolator(this.f34695b);
        this.f34696c.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.timepicker.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ClockHandView.m40327a(this.f34735a, valueAnimator2);
            }
        });
        this.f34696c.addListener(new C11107a());
        this.f34696c.start();
    }

    /* renamed from: o */
    public final void m40341o(float f11, boolean z11) {
        float f12 = f11 % 360.0f;
        this.f34709p = f12;
        this.f34711r = Math.toRadians(f12 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float fM40334h = m40334h(this.f34713t);
        float fCos = width + (((float) Math.cos(this.f34711r)) * fM40334h);
        float fSin = height + (fM40334h * ((float) Math.sin(this.f34711r)));
        RectF rectF = this.f34707n;
        int i11 = this.f34704k;
        rectF.set(fCos - i11, fSin - i11, fCos + i11, fSin + i11);
        Iterator it = this.f34703j.iterator();
        while (it.hasNext()) {
            ((InterfaceC11108b) it.next()).mo40326b(f12, z11);
        }
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m40330d(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (this.f34696c.isRunning()) {
            return;
        }
        m40339m(m40333g());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z11;
        boolean z12;
        boolean z13;
        int actionMasked = motionEvent.getActionMasked();
        float x11 = motionEvent.getX();
        float y11 = motionEvent.getY();
        if (actionMasked == 0) {
            this.f34698e = x11;
            this.f34699f = y11;
            this.f34700g = true;
            this.f34710q = false;
            z11 = false;
            z12 = true;
        } else {
            if (actionMasked == 1 || actionMasked == 2) {
                int i11 = (int) (x11 - this.f34698e);
                int i12 = (int) (y11 - this.f34699f);
                this.f34700g = (i11 * i11) + (i12 * i12) > this.f34701h;
                z11 = this.f34710q;
                boolean z14 = actionMasked == 1;
                if (this.f34702i) {
                    m40329c(x11, y11);
                }
                z13 = z14;
                z12 = false;
                this.f34710q |= m40337k(x11, y11, z11, z12, z13);
                return true;
            }
            z11 = false;
            z12 = false;
        }
        z13 = false;
        this.f34710q |= m40337k(x11, y11, z11, z12, z13);
        return true;
    }

    /* renamed from: p */
    public void m40342p(boolean z11) {
        if (this.f34702i && !z11) {
            this.f34713t = 1;
        }
        this.f34702i = z11;
        invalidate();
    }

    public ClockHandView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f34696c = new ValueAnimator();
        this.f34703j = new ArrayList();
        Paint paint = new Paint();
        this.f34706m = paint;
        this.f34707n = new RectF();
        this.f34713t = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC17645m.f51919w2, i11, AbstractC17644l.f51221Q);
        this.f34694a = AbstractC0078i.m217f(context, AbstractC17635c.f50843L, 200);
        this.f34695b = AbstractC0078i.m218g(context, AbstractC17635c.f50853V, AbstractC18834a.f54914b);
        this.f34712s = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC17645m.f51947y2, 0);
        this.f34704k = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC17645m.f51961z2, 0);
        this.f34708o = getResources().getDimensionPixelSize(AbstractC17637e.f50965W);
        this.f34705l = r7.getDimensionPixelSize(AbstractC17637e.f50961U);
        int color = typedArrayObtainStyledAttributes.getColor(AbstractC17645m.f51933x2, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        m40339m(0.0f);
        this.f34701h = ViewConfiguration.get(context).getScaledTouchSlop();
        ViewCompat.m7220M0(this, 2);
        typedArrayObtainStyledAttributes.recycle();
    }
}
