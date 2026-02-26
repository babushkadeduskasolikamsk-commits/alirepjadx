package ga;

import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.alibaba.felin.core.progress.CircularProgressDrawable;

/* renamed from: ga.b */
/* loaded from: classes4.dex */
public class C14801b implements InterfaceC14803d {

    /* renamed from: u */
    public static final ArgbEvaluator f43751u = new ArgbEvaluator();

    /* renamed from: v */
    public static final Interpolator f43752v = new LinearInterpolator();

    /* renamed from: a */
    public ValueAnimator f43753a;

    /* renamed from: b */
    public ValueAnimator f43754b;

    /* renamed from: c */
    public ValueAnimator f43755c;

    /* renamed from: d */
    public ValueAnimator f43756d;

    /* renamed from: e */
    public boolean f43757e;

    /* renamed from: f */
    public int f43758f;

    /* renamed from: h */
    public float f43760h;

    /* renamed from: l */
    public boolean f43764l;

    /* renamed from: m */
    public Interpolator f43765m;

    /* renamed from: n */
    public Interpolator f43766n;

    /* renamed from: o */
    public int[] f43767o;

    /* renamed from: p */
    public float f43768p;

    /* renamed from: q */
    public float f43769q;

    /* renamed from: r */
    public int f43770r;

    /* renamed from: s */
    public int f43771s;

    /* renamed from: t */
    public CircularProgressDrawable f43772t;

    /* renamed from: i */
    public float f43761i = 0.0f;

    /* renamed from: j */
    public float f43762j = 0.0f;

    /* renamed from: k */
    public float f43763k = 1.0f;

    /* renamed from: g */
    public int f43759g = 0;

    /* renamed from: ga.b$a */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C14801b.this.m51999u(AbstractC14800a.m51978e(valueAnimator) * 360.0f);
        }
    }

    /* renamed from: ga.b$b */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        public b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float f11;
            float fM51978e = AbstractC14800a.m51978e(valueAnimator);
            if (C14801b.this.f43764l) {
                f11 = fM51978e * C14801b.this.f43771s;
            } else {
                f11 = (fM51978e * (C14801b.this.f43771s - C14801b.this.f43770r)) + C14801b.this.f43770r;
            }
            C14801b.this.m52000v(f11);
        }
    }

    /* renamed from: ga.b$c */
    public class c extends AbstractC14804e {
        public c() {
        }

        @Override // ga.AbstractC14804e
        /* renamed from: b */
        public void mo52005b(Animator animator) {
            if (m52006a()) {
                C14801b.this.f43764l = false;
                C14801b.this.m52001w();
                C14801b.this.f43754b.start();
            }
        }

        @Override // ga.AbstractC14804e, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            C14801b.this.f43757e = true;
        }
    }

    /* renamed from: ga.b$d */
    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fM51978e = AbstractC14800a.m51978e(valueAnimator);
            C14801b.this.m52000v(r1.f43771s - (fM51978e * (C14801b.this.f43771s - C14801b.this.f43770r)));
            float currentPlayTime = valueAnimator.getCurrentPlayTime() / valueAnimator.getDuration();
            if (C14801b.this.f43767o.length <= 1 || currentPlayTime <= 0.7f) {
                return;
            }
            C14801b.this.f43772t.getCurrentPaint().setColor(((Integer) C14801b.f43751u.evaluate((currentPlayTime - 0.7f) / 0.3f, Integer.valueOf(C14801b.this.f43758f), Integer.valueOf(C14801b.this.f43767o[(C14801b.this.f43759g + 1) % C14801b.this.f43767o.length]))).intValue());
        }
    }

    /* renamed from: ga.b$e */
    public class e extends AbstractC14804e {
        public e() {
        }

        @Override // ga.AbstractC14804e
        /* renamed from: b */
        public void mo52005b(Animator animator) {
            if (m52006a()) {
                C14801b.this.m51998t();
                C14801b c14801b = C14801b.this;
                c14801b.f43759g = (c14801b.f43759g + 1) % C14801b.this.f43767o.length;
                C14801b c14801b2 = C14801b.this;
                c14801b2.f43758f = c14801b2.f43767o[C14801b.this.f43759g];
                C14801b.this.f43772t.getCurrentPaint().setColor(C14801b.this.f43758f);
                C14801b.this.f43753a.start();
            }
        }
    }

    /* renamed from: ga.b$f */
    public class f implements ValueAnimator.AnimatorUpdateListener {
        public f() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            C14801b.this.m52002x(1.0f - AbstractC14800a.m51978e(valueAnimator));
        }
    }

    public C14801b(CircularProgressDrawable circularProgressDrawable, C14802c c14802c) {
        this.f43772t = circularProgressDrawable;
        this.f43766n = c14802c.f43780b;
        this.f43765m = c14802c.f43779a;
        int[] iArr = c14802c.f43782d;
        this.f43767o = iArr;
        this.f43758f = iArr[0];
        this.f43768p = c14802c.f43783e;
        this.f43769q = c14802c.f43784f;
        this.f43770r = c14802c.f43785g;
        this.f43771s = c14802c.f43786h;
        m52003y();
    }

    @Override // ga.InterfaceC14803d
    /* renamed from: a */
    public void mo51996a(Canvas canvas, Paint paint) {
        float f11;
        float f12 = this.f43762j - this.f43761i;
        float f13 = this.f43760h;
        if (!this.f43757e) {
            f12 += 360.0f - f13;
        }
        float f14 = f12 % 360.0f;
        float f15 = this.f43763k;
        if (f15 < 1.0f) {
            float f16 = f15 * f13;
            f14 = (f14 + (f13 - f16)) % 360.0f;
            f11 = f16;
        } else {
            f11 = f13;
        }
        canvas.drawArc(this.f43772t.getDrawableBounds(), f14, f11, false, paint);
    }

    /* renamed from: s */
    public final void m51997s() {
        this.f43764l = true;
        this.f43763k = 1.0f;
        this.f43772t.getCurrentPaint().setColor(this.f43758f);
    }

    @Override // ga.InterfaceC14803d
    public void start() {
        this.f43756d.cancel();
        m51997s();
        this.f43755c.start();
        this.f43753a.start();
    }

    @Override // ga.InterfaceC14803d
    public void stop() {
        try {
            m52004z();
        } catch (RuntimeException unused) {
        }
    }

    /* renamed from: t */
    public final void m51998t() {
        this.f43757e = true;
        this.f43761i += this.f43770r;
    }

    /* renamed from: u */
    public void m51999u(float f11) {
        this.f43762j = f11;
        this.f43772t.m18227b();
    }

    /* renamed from: v */
    public void m52000v(float f11) {
        this.f43760h = f11;
        this.f43772t.m18227b();
    }

    /* renamed from: w */
    public final void m52001w() {
        this.f43757e = false;
        this.f43761i += 360 - this.f43771s;
    }

    /* renamed from: x */
    public final void m52002x(float f11) {
        this.f43763k = f11;
        this.f43772t.m18227b();
    }

    /* renamed from: y */
    public final void m52003y() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
        this.f43755c = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(this.f43765m);
        this.f43755c.setDuration((long) (2000.0f / this.f43769q));
        this.f43755c.addUpdateListener(new a());
        this.f43755c.setRepeatCount(-1);
        this.f43755c.setRepeatMode(1);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(this.f43770r, this.f43771s);
        this.f43753a = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.setInterpolator(this.f43766n);
        this.f43753a.setDuration((long) (600.0f / this.f43768p));
        this.f43753a.addUpdateListener(new b());
        this.f43753a.addListener(new c());
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(this.f43771s, this.f43770r);
        this.f43754b = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.setInterpolator(this.f43766n);
        this.f43754b.setDuration((long) (600.0f / this.f43768p));
        this.f43754b.addUpdateListener(new d());
        this.f43754b.addListener(new e());
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.f43756d = valueAnimatorOfFloat4;
        valueAnimatorOfFloat4.setInterpolator(f43752v);
        this.f43756d.setDuration(200L);
        this.f43756d.addUpdateListener(new f());
    }

    /* renamed from: z */
    public final void m52004z() {
        this.f43755c.cancel();
        this.f43753a.cancel();
        this.f43754b.cancel();
        this.f43756d.cancel();
    }
}
