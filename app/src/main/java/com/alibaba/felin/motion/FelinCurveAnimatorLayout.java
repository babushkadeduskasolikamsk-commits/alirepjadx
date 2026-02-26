package com.alibaba.felin.motion;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.util.C1612g;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import kotlin.KotlinVersion;

/* loaded from: classes4.dex */
public class FelinCurveAnimatorLayout extends View {

    /* renamed from: a */
    public HandlerC4402c f15362a;

    /* renamed from: b */
    public C1612g f15363b;

    /* renamed from: c */
    public C1612g f15364c;

    /* renamed from: d */
    public ArrayList f15365d;

    /* renamed from: e */
    public int f15366e;

    /* renamed from: f */
    public int f15367f;

    /* renamed from: g */
    public Drawable[] f15368g;

    /* renamed from: h */
    public Random f15369h;

    /* renamed from: i */
    public boolean f15370i;

    /* renamed from: com.alibaba.felin.motion.FelinCurveAnimatorLayout$a */
    public class C4400a extends AnimatorListenerAdapter {

        /* renamed from: a */
        public C4401b f15371a;

        public C4400a(C4401b c4401b) {
            this.f15371a = c4401b;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            FelinCurveAnimatorLayout.this.f15365d.remove(this.f15371a);
            this.f15371a.m18444e();
            FelinCurveAnimatorLayout.this.f15363b.mo7159a(this.f15371a);
            if (animator instanceof ValueAnimator) {
                animator.removeAllListeners();
                ValueAnimator valueAnimator = (ValueAnimator) animator;
                valueAnimator.removeAllUpdateListeners();
                FelinCurveAnimatorLayout.this.f15364c.mo7159a(valueAnimator);
            }
        }
    }

    /* renamed from: com.alibaba.felin.motion.FelinCurveAnimatorLayout$b */
    public class C4401b {

        /* renamed from: a */
        public ValueAnimator f15373a;

        /* renamed from: b */
        public Drawable f15374b;

        /* renamed from: c */
        public int f15375c;

        /* renamed from: d */
        public int f15376d;

        /* renamed from: e */
        public int f15377e;

        /* renamed from: f */
        public float f15378f;

        /* renamed from: g */
        public int f15379g;

        /* renamed from: h */
        public int f15380h;

        public C4401b(Drawable drawable) {
            this.f15374b = drawable;
            this.f15379g = drawable.getIntrinsicWidth();
            this.f15380h = drawable.getIntrinsicHeight();
        }

        /* renamed from: a */
        public void m18440a(Canvas canvas) {
            if (this.f15374b != null) {
                canvas.save();
                canvas.translate(this.f15375c, this.f15376d);
                float f11 = this.f15378f;
                canvas.scale(f11, f11);
                this.f15374b.setBounds(0, 0, this.f15379g, this.f15380h);
                this.f15374b.setAlpha(this.f15377e);
                this.f15374b.draw(canvas);
                canvas.restore();
            }
        }

        /* renamed from: b */
        public int m18441b() {
            return this.f15380h;
        }

        /* renamed from: c */
        public int m18442c() {
            return this.f15375c;
        }

        /* renamed from: d */
        public int m18443d() {
            return this.f15379g;
        }

        /* renamed from: e */
        public void m18444e() {
            this.f15375c = 0;
            this.f15376d = 0;
            this.f15378f = 1.0f;
            this.f15377e = KotlinVersion.MAX_COMPONENT_VALUE;
            this.f15373a = null;
        }

        /* renamed from: f */
        public void m18445f(float f11) {
            this.f15377e = (int) (f11 * 255.0d);
        }

        /* renamed from: g */
        public void m18446g(Drawable drawable) {
            this.f15374b = drawable;
            this.f15379g = drawable.getIntrinsicWidth();
            this.f15380h = drawable.getIntrinsicHeight();
        }

        /* renamed from: h */
        public void m18447h(float f11) {
            this.f15378f = f11;
        }

        /* renamed from: i */
        public void m18448i(int i11) {
            this.f15375c = i11;
        }

        /* renamed from: j */
        public void m18449j(int i11) {
            this.f15376d = i11;
        }

        /* renamed from: k */
        public void m18450k(ValueAnimator valueAnimator) {
            this.f15373a = valueAnimator;
        }

        /* renamed from: l */
        public void m18451l() {
            ValueAnimator valueAnimator = this.f15373a;
            if (valueAnimator != null) {
                valueAnimator.start();
            }
        }
    }

    /* renamed from: com.alibaba.felin.motion.FelinCurveAnimatorLayout$c */
    public static class HandlerC4402c extends Handler {

        /* renamed from: a */
        public WeakReference f15382a;

        public HandlerC4402c(FelinCurveAnimatorLayout felinCurveAnimatorLayout) {
            this.f15382a = new WeakReference(felinCurveAnimatorLayout);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            FelinCurveAnimatorLayout felinCurveAnimatorLayout = (FelinCurveAnimatorLayout) this.f15382a.get();
            if (felinCurveAnimatorLayout != null && message.what == 1) {
                felinCurveAnimatorLayout.m18438d(true);
            }
        }
    }

    /* renamed from: com.alibaba.felin.motion.FelinCurveAnimatorLayout$d */
    public static class C4403d implements TypeEvaluator {

        /* renamed from: a */
        public PointF f15383a;

        /* renamed from: b */
        public PointF f15384b;

        public C4403d(PointF pointF, PointF pointF2) {
            this.f15383a = pointF;
            this.f15384b = pointF2;
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF evaluate(float f11, PointF pointF, PointF pointF2) {
            float f12 = 1.0f - f11;
            PointF pointF3 = new PointF();
            float f13 = f12 * f12 * f12;
            float f14 = pointF.x * f13;
            float f15 = 3.0f * f12;
            float f16 = f12 * f15 * f11;
            PointF pointF4 = this.f15383a;
            float f17 = f14 + (pointF4.x * f16);
            float f18 = f15 * f11 * f11;
            PointF pointF5 = this.f15384b;
            float f19 = f11 * f11 * f11;
            pointF3.x = f17 + (pointF5.x * f18) + (pointF2.x * f19);
            pointF3.y = (f13 * pointF.y) + (f16 * pointF4.y) + (f18 * pointF5.y) + (f19 * pointF2.y);
            return pointF3;
        }
    }

    /* renamed from: com.alibaba.felin.motion.FelinCurveAnimatorLayout$e */
    public class C4404e implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public C4401b f15385a;

        public C4404e(C4401b c4401b) {
            this.f15385a = c4401b;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            PointF pointF = (PointF) valueAnimator.getAnimatedValue();
            this.f15385a.m18448i((int) pointF.x);
            this.f15385a.m18449j((int) pointF.y);
            this.f15385a.m18447h(1.0f - (valueAnimator.getAnimatedFraction() * 0.3f));
            this.f15385a.m18445f(1.0f - valueAnimator.getAnimatedFraction());
            FelinCurveAnimatorLayout.this.invalidate();
        }
    }

    public FelinCurveAnimatorLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f15362a = new HandlerC4402c(this);
        this.f15363b = new C1612g(5);
        this.f15364c = new C1612g(5);
        this.f15365d = new ArrayList(5);
        this.f15369h = new Random();
    }

    private PointF[] getCtrlPointF() {
        PointF pointF = new PointF();
        pointF.x = this.f15369h.nextInt(this.f15367f);
        Random random = this.f15369h;
        int i11 = this.f15366e;
        pointF.y = random.nextInt((i11 / 2) - (i11 / 5));
        PointF pointF2 = new PointF();
        float f11 = pointF.x;
        int i12 = this.f15367f;
        if (f11 > i12 / 2) {
            pointF2.x = i12 - f11;
        } else {
            pointF2.x = (i12 / 2) + f11;
        }
        pointF2.y = (this.f15366e / 2) + pointF2.y;
        return new PointF[]{pointF, pointF2};
    }

    /* renamed from: d */
    public void m18438d(boolean z11) {
        Drawable[] drawableArr = this.f15368g;
        if (drawableArr != null && drawableArr.length > 0 && this.f15367f > 0 && this.f15366e > 0) {
            C4401b c4401b = (C4401b) this.f15363b.mo7160b();
            if (c4401b == null) {
                Drawable[] drawableArr2 = this.f15368g;
                c4401b = new C4401b(drawableArr2[this.f15369h.nextInt(drawableArr2.length)]);
            } else {
                Drawable[] drawableArr3 = this.f15368g;
                c4401b.m18446g(drawableArr3[this.f15369h.nextInt(drawableArr3.length)]);
            }
            this.f15365d.add(c4401b);
            c4401b.m18448i((this.f15369h.nextBoolean() ? 1 : -1) * this.f15369h.nextInt(50));
            m18439e(c4401b);
        }
        if (z11 && this.f15370i) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            this.f15362a.sendMessageDelayed(messageObtain, 500L);
        }
    }

    /* renamed from: e */
    public final void m18439e(C4401b c4401b) {
        PointF[] ctrlPointF = getCtrlPointF();
        C4403d c4403d = new C4403d(ctrlPointF[0], ctrlPointF[1]);
        ValueAnimator valueAnimatorOfObject = (ValueAnimator) this.f15364c.mo7160b();
        if (valueAnimatorOfObject != null) {
            valueAnimatorOfObject.setObjectValues(new PointF(((this.f15367f - c4401b.m18443d()) / 2) + c4401b.m18442c(), this.f15366e - c4401b.m18441b()), new PointF(this.f15369h.nextInt(getWidth() / 2), 0.0f));
            valueAnimatorOfObject.setEvaluator(c4403d);
        } else {
            valueAnimatorOfObject = ValueAnimator.ofObject(c4403d, new PointF(((this.f15367f - c4401b.m18443d()) / 2) + c4401b.m18442c(), this.f15366e - c4401b.m18441b()), new PointF(this.f15369h.nextInt(getWidth() / 2), 0.0f));
        }
        valueAnimatorOfObject.addUpdateListener(new C4404e(c4401b));
        valueAnimatorOfObject.setDuration(2500L);
        valueAnimatorOfObject.addListener(new C4400a(c4401b));
        c4401b.m18450k(valueAnimatorOfObject);
        c4401b.m18451l();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Iterator it = this.f15365d.iterator();
        while (it.hasNext()) {
            ((C4401b) it.next()).m18440a(canvas);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        this.f15367f = getMeasuredWidth();
        this.f15366e = getMeasuredHeight();
    }

    public void setAnimatorDrawableIds(int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        Drawable[] drawableArr = new Drawable[iArr.length];
        for (int i11 = 0; i11 < iArr.length; i11++) {
            drawableArr[i11] = getResources().getDrawable(iArr[i11]);
        }
        setAnimatorDrawables(drawableArr);
    }

    public void setAnimatorDrawables(Drawable[] drawableArr) {
        this.f15368g = drawableArr;
    }
}
