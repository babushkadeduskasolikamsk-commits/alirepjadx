package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.wireless.security.SecExceptionCode;
import kotlin.KotlinVersion;

/* renamed from: androidx.recyclerview.widget.j */
/* loaded from: classes3.dex */
public class C2603j extends RecyclerView.AbstractC2570l implements RecyclerView.InterfaceC2574p {

    /* renamed from: D */
    public static final int[] f9454D = {R.attr.state_pressed};

    /* renamed from: E */
    public static final int[] f9455E = new int[0];

    /* renamed from: A */
    public int f9456A;

    /* renamed from: B */
    public final Runnable f9457B;

    /* renamed from: C */
    public final RecyclerView.AbstractC2575q f9458C;

    /* renamed from: a */
    public final int f9459a;

    /* renamed from: b */
    public final int f9460b;

    /* renamed from: c */
    public final StateListDrawable f9461c;

    /* renamed from: d */
    public final Drawable f9462d;

    /* renamed from: e */
    public final int f9463e;

    /* renamed from: f */
    public final int f9464f;

    /* renamed from: g */
    public final StateListDrawable f9465g;

    /* renamed from: h */
    public final Drawable f9466h;

    /* renamed from: i */
    public final int f9467i;

    /* renamed from: j */
    public final int f9468j;

    /* renamed from: k */
    public int f9469k;

    /* renamed from: l */
    public int f9470l;

    /* renamed from: m */
    public float f9471m;

    /* renamed from: n */
    public int f9472n;

    /* renamed from: o */
    public int f9473o;

    /* renamed from: p */
    public float f9474p;

    /* renamed from: s */
    public RecyclerView f9477s;

    /* renamed from: z */
    public final ValueAnimator f9484z;

    /* renamed from: q */
    public int f9475q = 0;

    /* renamed from: r */
    public int f9476r = 0;

    /* renamed from: t */
    public boolean f9478t = false;

    /* renamed from: u */
    public boolean f9479u = false;

    /* renamed from: v */
    public int f9480v = 0;

    /* renamed from: w */
    public int f9481w = 0;

    /* renamed from: x */
    public final int[] f9482x = new int[2];

    /* renamed from: y */
    public final int[] f9483y = new int[2];

    /* renamed from: androidx.recyclerview.widget.j$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C2603j.this.m12390q(500);
        }
    }

    /* renamed from: androidx.recyclerview.widget.j$b */
    public class b extends RecyclerView.AbstractC2575q {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2575q
        /* renamed from: b */
        public void mo11996b(RecyclerView recyclerView, int i11, int i12) {
            C2603j.this.m12381B(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    }

    /* renamed from: androidx.recyclerview.widget.j$c */
    public class c extends AnimatorListenerAdapter {

        /* renamed from: a */
        public boolean f9487a = false;

        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f9487a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f9487a) {
                this.f9487a = false;
                return;
            }
            if (((Float) C2603j.this.f9484z.getAnimatedValue()).floatValue() == 0.0f) {
                C2603j c2603j = C2603j.this;
                c2603j.f9456A = 0;
                c2603j.m12398y(0);
            } else {
                C2603j c2603j2 = C2603j.this;
                c2603j2.f9456A = 2;
                c2603j2.m12395v();
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.j$d */
    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            C2603j.this.f9461c.setAlpha(iFloatValue);
            C2603j.this.f9462d.setAlpha(iFloatValue);
            C2603j.this.m12395v();
        }
    }

    public C2603j(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i11, int i12, int i13) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f9484z = valueAnimatorOfFloat;
        this.f9456A = 0;
        this.f9457B = new a();
        this.f9458C = new b();
        this.f9461c = stateListDrawable;
        this.f9462d = drawable;
        this.f9465g = stateListDrawable2;
        this.f9466h = drawable2;
        this.f9463e = Math.max(i11, stateListDrawable.getIntrinsicWidth());
        this.f9464f = Math.max(i11, drawable.getIntrinsicWidth());
        this.f9467i = Math.max(i11, stateListDrawable2.getIntrinsicWidth());
        this.f9468j = Math.max(i11, drawable2.getIntrinsicWidth());
        this.f9459a = i12;
        this.f9460b = i13;
        stateListDrawable.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
        drawable.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
        valueAnimatorOfFloat.addListener(new c());
        valueAnimatorOfFloat.addUpdateListener(new d());
        m12383j(recyclerView);
    }

    /* renamed from: A */
    public void m12380A() {
        int i11 = this.f9456A;
        if (i11 != 0) {
            if (i11 != 3) {
                return;
            } else {
                this.f9484z.cancel();
            }
        }
        this.f9456A = 1;
        ValueAnimator valueAnimator = this.f9484z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f9484z.setDuration(500L);
        this.f9484z.setStartDelay(0L);
        this.f9484z.start();
    }

    /* renamed from: B */
    public void m12381B(int i11, int i12) {
        int iComputeVerticalScrollRange = this.f9477s.computeVerticalScrollRange();
        int i13 = this.f9476r;
        this.f9478t = iComputeVerticalScrollRange - i13 > 0 && i13 >= this.f9459a;
        int iComputeHorizontalScrollRange = this.f9477s.computeHorizontalScrollRange();
        int i14 = this.f9475q;
        boolean z11 = iComputeHorizontalScrollRange - i14 > 0 && i14 >= this.f9459a;
        this.f9479u = z11;
        boolean z12 = this.f9478t;
        if (!z12 && !z11) {
            if (this.f9480v != 0) {
                m12398y(0);
                return;
            }
            return;
        }
        if (z12) {
            float f11 = i13;
            this.f9470l = (int) ((f11 * (i12 + (f11 / 2.0f))) / iComputeVerticalScrollRange);
            this.f9469k = Math.min(i13, (i13 * i13) / iComputeVerticalScrollRange);
        }
        if (this.f9479u) {
            float f12 = i14;
            this.f9473o = (int) ((f12 * (i11 + (f12 / 2.0f))) / iComputeHorizontalScrollRange);
            this.f9472n = Math.min(i14, (i14 * i14) / iComputeHorizontalScrollRange);
        }
        int i15 = this.f9480v;
        if (i15 == 0 || i15 == 1) {
            m12398y(1);
        }
    }

    /* renamed from: C */
    public final void m12382C(float f11) {
        int[] iArrM12389p = m12389p();
        float fMax = Math.max(iArrM12389p[0], Math.min(iArrM12389p[1], f11));
        if (Math.abs(this.f9470l - fMax) < 2.0f) {
            return;
        }
        int iM12397x = m12397x(this.f9471m, fMax, iArrM12389p, this.f9477s.computeVerticalScrollRange(), this.f9477s.computeVerticalScrollOffset(), this.f9476r);
        if (iM12397x != 0) {
            this.f9477s.scrollBy(0, iM12397x);
        }
        this.f9471m = fMax;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC2574p
    /* renamed from: a */
    public void mo11992a(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f9480v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zM12394u = m12394u(motionEvent.getX(), motionEvent.getY());
            boolean zM12393t = m12393t(motionEvent.getX(), motionEvent.getY());
            if (zM12394u || zM12393t) {
                if (zM12393t) {
                    this.f9481w = 1;
                    this.f9474p = (int) motionEvent.getX();
                } else if (zM12394u) {
                    this.f9481w = 2;
                    this.f9471m = (int) motionEvent.getY();
                }
                m12398y(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f9480v == 2) {
            this.f9471m = 0.0f;
            this.f9474p = 0.0f;
            m12398y(1);
            this.f9481w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f9480v == 2) {
            m12380A();
            if (this.f9481w == 1) {
                m12391r(motionEvent.getX());
            }
            if (this.f9481w == 2) {
                m12382C(motionEvent.getY());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC2574p
    /* renamed from: b */
    public boolean mo11993b(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i11 = this.f9480v;
        if (i11 != 1) {
            return i11 == 2;
        }
        boolean zM12394u = m12394u(motionEvent.getX(), motionEvent.getY());
        boolean zM12393t = m12393t(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() != 0 || (!zM12394u && !zM12393t)) {
            return false;
        }
        if (zM12393t) {
            this.f9481w = 1;
            this.f9474p = (int) motionEvent.getX();
        } else if (zM12394u) {
            this.f9481w = 2;
            this.f9471m = (int) motionEvent.getY();
        }
        m12398y(2);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC2574p
    /* renamed from: c */
    public void mo11994c(boolean z11) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2570l
    /* renamed from: i */
    public void mo11983i(Canvas canvas, RecyclerView recyclerView, RecyclerView.C2581w c2581w) {
        if (this.f9475q != this.f9477s.getWidth() || this.f9476r != this.f9477s.getHeight()) {
            this.f9475q = this.f9477s.getWidth();
            this.f9476r = this.f9477s.getHeight();
            m12398y(0);
        } else if (this.f9456A != 0) {
            if (this.f9478t) {
                m12387n(canvas);
            }
            if (this.f9479u) {
                m12386m(canvas);
            }
        }
    }

    /* renamed from: j */
    public void m12383j(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f9477s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            m12385l();
        }
        this.f9477s = recyclerView;
        if (recyclerView != null) {
            m12399z();
        }
    }

    /* renamed from: k */
    public final void m12384k() {
        this.f9477s.removeCallbacks(this.f9457B);
    }

    /* renamed from: l */
    public final void m12385l() {
        this.f9477s.m11831h1(this);
        this.f9477s.m11836j1(this);
        this.f9477s.m11838k1(this.f9458C);
        m12384k();
    }

    /* renamed from: m */
    public final void m12386m(Canvas canvas) {
        int i11 = this.f9476r;
        int i12 = this.f9467i;
        int i13 = this.f9473o;
        int i14 = this.f9472n;
        this.f9465g.setBounds(0, 0, i14, i12);
        this.f9466h.setBounds(0, 0, this.f9475q, this.f9468j);
        canvas.translate(0.0f, i11 - i12);
        this.f9466h.draw(canvas);
        canvas.translate(i13 - (i14 / 2), 0.0f);
        this.f9465g.draw(canvas);
        canvas.translate(-r2, -r0);
    }

    /* renamed from: n */
    public final void m12387n(Canvas canvas) {
        int i11 = this.f9475q;
        int i12 = this.f9463e;
        int i13 = i11 - i12;
        int i14 = this.f9470l;
        int i15 = this.f9469k;
        int i16 = i14 - (i15 / 2);
        this.f9461c.setBounds(0, 0, i12, i15);
        this.f9462d.setBounds(0, 0, this.f9464f, this.f9476r);
        if (!m12392s()) {
            canvas.translate(i13, 0.0f);
            this.f9462d.draw(canvas);
            canvas.translate(0.0f, i16);
            this.f9461c.draw(canvas);
            canvas.translate(-i13, -i16);
            return;
        }
        this.f9462d.draw(canvas);
        canvas.translate(this.f9463e, i16);
        canvas.scale(-1.0f, 1.0f);
        this.f9461c.draw(canvas);
        canvas.scale(-1.0f, 1.0f);
        canvas.translate(-this.f9463e, -i16);
    }

    /* renamed from: o */
    public final int[] m12388o() {
        int[] iArr = this.f9483y;
        int i11 = this.f9460b;
        iArr[0] = i11;
        iArr[1] = this.f9475q - i11;
        return iArr;
    }

    /* renamed from: p */
    public final int[] m12389p() {
        int[] iArr = this.f9482x;
        int i11 = this.f9460b;
        iArr[0] = i11;
        iArr[1] = this.f9476r - i11;
        return iArr;
    }

    /* renamed from: q */
    public void m12390q(int i11) {
        int i12 = this.f9456A;
        if (i12 == 1) {
            this.f9484z.cancel();
        } else if (i12 != 2) {
            return;
        }
        this.f9456A = 3;
        ValueAnimator valueAnimator = this.f9484z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.f9484z.setDuration(i11);
        this.f9484z.start();
    }

    /* renamed from: r */
    public final void m12391r(float f11) {
        int[] iArrM12388o = m12388o();
        float fMax = Math.max(iArrM12388o[0], Math.min(iArrM12388o[1], f11));
        if (Math.abs(this.f9473o - fMax) < 2.0f) {
            return;
        }
        int iM12397x = m12397x(this.f9474p, fMax, iArrM12388o, this.f9477s.computeHorizontalScrollRange(), this.f9477s.computeHorizontalScrollOffset(), this.f9475q);
        if (iM12397x != 0) {
            this.f9477s.scrollBy(iM12397x, 0);
        }
        this.f9474p = fMax;
    }

    /* renamed from: s */
    public final boolean m12392s() {
        return ViewCompat.m7209H(this.f9477s) == 1;
    }

    /* renamed from: t */
    public boolean m12393t(float f11, float f12) {
        if (f12 < this.f9476r - this.f9467i) {
            return false;
        }
        int i11 = this.f9473o;
        int i12 = this.f9472n;
        return f11 >= ((float) (i11 - (i12 / 2))) && f11 <= ((float) (i11 + (i12 / 2)));
    }

    /* renamed from: u */
    public boolean m12394u(float f11, float f12) {
        if (m12392s()) {
            if (f11 > this.f9463e) {
                return false;
            }
        } else if (f11 < this.f9475q - this.f9463e) {
            return false;
        }
        int i11 = this.f9470l;
        int i12 = this.f9469k;
        return f12 >= ((float) (i11 - (i12 / 2))) && f12 <= ((float) (i11 + (i12 / 2)));
    }

    /* renamed from: v */
    public void m12395v() {
        this.f9477s.invalidate();
    }

    /* renamed from: w */
    public final void m12396w(int i11) {
        m12384k();
        this.f9477s.postDelayed(this.f9457B, i11);
    }

    /* renamed from: x */
    public final int m12397x(float f11, float f12, int[] iArr, int i11, int i12, int i13) {
        int i14 = iArr[1] - iArr[0];
        if (i14 == 0) {
            return 0;
        }
        int i15 = i11 - i13;
        int i16 = (int) (((f12 - f11) / i14) * i15);
        int i17 = i12 + i16;
        if (i17 >= i15 || i17 < 0) {
            return 0;
        }
        return i16;
    }

    /* renamed from: y */
    public void m12398y(int i11) {
        if (i11 == 2 && this.f9480v != 2) {
            this.f9461c.setState(f9454D);
            m12384k();
        }
        if (i11 == 0) {
            m12395v();
        } else {
            m12380A();
        }
        if (this.f9480v == 2 && i11 != 2) {
            this.f9461c.setState(f9455E);
            m12396w(1200);
        } else if (i11 == 1) {
            m12396w(SecExceptionCode.SEC_ERROR_SIMULATORDETECT);
        }
        this.f9480v = i11;
    }

    /* renamed from: z */
    public final void m12399z() {
        this.f9477s.m11829h(this);
        this.f9477s.m11847p(this);
        this.f9477s.m11849q(this.f9458C);
    }
}
