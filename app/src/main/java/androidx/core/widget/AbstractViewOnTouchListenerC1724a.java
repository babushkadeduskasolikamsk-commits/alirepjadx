package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.core.view.ViewCompat;

/* renamed from: androidx.core.widget.a */
/* loaded from: classes3.dex */
public abstract class AbstractViewOnTouchListenerC1724a implements View.OnTouchListener {

    /* renamed from: r */
    public static final int f6477r = ViewConfiguration.getTapTimeout();

    /* renamed from: c */
    public final View f6480c;

    /* renamed from: d */
    public Runnable f6481d;

    /* renamed from: g */
    public int f6484g;

    /* renamed from: h */
    public int f6485h;

    /* renamed from: l */
    public boolean f6489l;

    /* renamed from: m */
    public boolean f6490m;

    /* renamed from: n */
    public boolean f6491n;

    /* renamed from: o */
    public boolean f6492o;

    /* renamed from: p */
    public boolean f6493p;

    /* renamed from: q */
    public boolean f6494q;

    /* renamed from: a */
    public final a f6478a = new a();

    /* renamed from: b */
    public final Interpolator f6479b = new AccelerateInterpolator();

    /* renamed from: e */
    public float[] f6482e = {0.0f, 0.0f};

    /* renamed from: f */
    public float[] f6483f = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: i */
    public float[] f6486i = {0.0f, 0.0f};

    /* renamed from: j */
    public float[] f6487j = {0.0f, 0.0f};

    /* renamed from: k */
    public float[] f6488k = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: androidx.core.widget.a$a */
    public static class a {

        /* renamed from: a */
        public int f6495a;

        /* renamed from: b */
        public int f6496b;

        /* renamed from: c */
        public float f6497c;

        /* renamed from: d */
        public float f6498d;

        /* renamed from: j */
        public float f6504j;

        /* renamed from: k */
        public int f6505k;

        /* renamed from: e */
        public long f6499e = Long.MIN_VALUE;

        /* renamed from: i */
        public long f6503i = -1;

        /* renamed from: f */
        public long f6500f = 0;

        /* renamed from: g */
        public int f6501g = 0;

        /* renamed from: h */
        public int f6502h = 0;

        /* renamed from: a */
        public void m7852a() {
            if (this.f6500f == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float fM7858g = m7858g(m7856e(jCurrentAnimationTimeMillis));
            long j11 = jCurrentAnimationTimeMillis - this.f6500f;
            this.f6500f = jCurrentAnimationTimeMillis;
            float f11 = j11 * fM7858g;
            this.f6501g = (int) (this.f6497c * f11);
            this.f6502h = (int) (f11 * this.f6498d);
        }

        /* renamed from: b */
        public int m7853b() {
            return this.f6501g;
        }

        /* renamed from: c */
        public int m7854c() {
            return this.f6502h;
        }

        /* renamed from: d */
        public int m7855d() {
            float f11 = this.f6497c;
            return (int) (f11 / Math.abs(f11));
        }

        /* renamed from: e */
        public final float m7856e(long j11) {
            if (j11 < this.f6499e) {
                return 0.0f;
            }
            long j12 = this.f6503i;
            if (j12 < 0 || j11 < j12) {
                return AbstractViewOnTouchListenerC1724a.m7830e((j11 - r0) / this.f6495a, 0.0f, 1.0f) * 0.5f;
            }
            float f11 = this.f6504j;
            return (1.0f - f11) + (f11 * AbstractViewOnTouchListenerC1724a.m7830e((j11 - j12) / this.f6505k, 0.0f, 1.0f));
        }

        /* renamed from: f */
        public int m7857f() {
            float f11 = this.f6498d;
            return (int) (f11 / Math.abs(f11));
        }

        /* renamed from: g */
        public final float m7858g(float f11) {
            return ((-4.0f) * f11 * f11) + (f11 * 4.0f);
        }

        /* renamed from: h */
        public boolean m7859h() {
            return this.f6503i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f6503i + ((long) this.f6505k);
        }

        /* renamed from: i */
        public void m7860i() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f6505k = AbstractViewOnTouchListenerC1724a.m7831f((int) (jCurrentAnimationTimeMillis - this.f6499e), 0, this.f6496b);
            this.f6504j = m7856e(jCurrentAnimationTimeMillis);
            this.f6503i = jCurrentAnimationTimeMillis;
        }

        /* renamed from: j */
        public void m7861j(int i11) {
            this.f6496b = i11;
        }

        /* renamed from: k */
        public void m7862k(int i11) {
            this.f6495a = i11;
        }

        /* renamed from: l */
        public void m7863l(float f11, float f12) {
            this.f6497c = f11;
            this.f6498d = f12;
        }

        /* renamed from: m */
        public void m7864m() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f6499e = jCurrentAnimationTimeMillis;
            this.f6503i = -1L;
            this.f6500f = jCurrentAnimationTimeMillis;
            this.f6504j = 0.5f;
            this.f6501g = 0;
            this.f6502h = 0;
        }
    }

    /* renamed from: androidx.core.widget.a$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractViewOnTouchListenerC1724a abstractViewOnTouchListenerC1724a = AbstractViewOnTouchListenerC1724a.this;
            if (abstractViewOnTouchListenerC1724a.f6492o) {
                if (abstractViewOnTouchListenerC1724a.f6490m) {
                    abstractViewOnTouchListenerC1724a.f6490m = false;
                    abstractViewOnTouchListenerC1724a.f6478a.m7864m();
                }
                a aVar = AbstractViewOnTouchListenerC1724a.this.f6478a;
                if (aVar.m7859h() || !AbstractViewOnTouchListenerC1724a.this.m7850u()) {
                    AbstractViewOnTouchListenerC1724a.this.f6492o = false;
                    return;
                }
                AbstractViewOnTouchListenerC1724a abstractViewOnTouchListenerC1724a2 = AbstractViewOnTouchListenerC1724a.this;
                if (abstractViewOnTouchListenerC1724a2.f6491n) {
                    abstractViewOnTouchListenerC1724a2.f6491n = false;
                    abstractViewOnTouchListenerC1724a2.m7834c();
                }
                aVar.m7852a();
                AbstractViewOnTouchListenerC1724a.this.mo7839j(aVar.m7853b(), aVar.m7854c());
                ViewCompat.m7286q0(AbstractViewOnTouchListenerC1724a.this.f6480c, this);
            }
        }
    }

    public AbstractViewOnTouchListenerC1724a(View view) {
        this.f6480c = view;
        float f11 = Resources.getSystem().getDisplayMetrics().density;
        float f12 = (int) ((1575.0f * f11) + 0.5f);
        m7844o(f12, f12);
        float f13 = (int) ((f11 * 315.0f) + 0.5f);
        m7845p(f13, f13);
        m7841l(1);
        m7843n(Float.MAX_VALUE, Float.MAX_VALUE);
        m7848s(0.2f, 0.2f);
        m7849t(1.0f, 1.0f);
        m7840k(f6477r);
        m7847r(500);
        m7846q(500);
    }

    /* renamed from: e */
    public static float m7830e(float f11, float f12, float f13) {
        return f11 > f13 ? f13 : f11 < f12 ? f12 : f11;
    }

    /* renamed from: f */
    public static int m7831f(int i11, int i12, int i13) {
        return i11 > i13 ? i13 : i11 < i12 ? i12 : i11;
    }

    /* renamed from: a */
    public abstract boolean mo7832a(int i11);

    /* renamed from: b */
    public abstract boolean mo7833b(int i11);

    /* renamed from: c */
    public void m7834c() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f6480c.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    /* renamed from: d */
    public final float m7835d(int i11, float f11, float f12, float f13) {
        float fM7837h = m7837h(this.f6482e[i11], f12, this.f6483f[i11], f11);
        if (fM7837h == 0.0f) {
            return 0.0f;
        }
        float f14 = this.f6486i[i11];
        float f15 = this.f6487j[i11];
        float f16 = this.f6488k[i11];
        float f17 = f14 * f13;
        return fM7837h > 0.0f ? m7830e(fM7837h * f17, f15, f16) : -m7830e((-fM7837h) * f17, f15, f16);
    }

    /* renamed from: g */
    public final float m7836g(float f11, float f12) {
        if (f12 == 0.0f) {
            return 0.0f;
        }
        int i11 = this.f6484g;
        if (i11 == 0 || i11 == 1) {
            if (f11 < f12) {
                if (f11 >= 0.0f) {
                    return 1.0f - (f11 / f12);
                }
                if (this.f6492o && i11 == 1) {
                    return 1.0f;
                }
            }
        } else if (i11 == 2 && f11 < 0.0f) {
            return f11 / (-f12);
        }
        return 0.0f;
    }

    /* renamed from: h */
    public final float m7837h(float f11, float f12, float f13, float f14) {
        float interpolation;
        float fM7830e = m7830e(f11 * f12, 0.0f, f13);
        float fM7836g = m7836g(f12 - f14, fM7830e) - m7836g(f14, fM7830e);
        if (fM7836g < 0.0f) {
            interpolation = -this.f6479b.getInterpolation(-fM7836g);
        } else {
            if (fM7836g <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.f6479b.getInterpolation(fM7836g);
        }
        return m7830e(interpolation, -1.0f, 1.0f);
    }

    /* renamed from: i */
    public final void m7838i() {
        if (this.f6490m) {
            this.f6492o = false;
        } else {
            this.f6478a.m7860i();
        }
    }

    /* renamed from: j */
    public abstract void mo7839j(int i11, int i12);

    /* renamed from: k */
    public AbstractViewOnTouchListenerC1724a m7840k(int i11) {
        this.f6485h = i11;
        return this;
    }

    /* renamed from: l */
    public AbstractViewOnTouchListenerC1724a m7841l(int i11) {
        this.f6484g = i11;
        return this;
    }

    /* renamed from: m */
    public AbstractViewOnTouchListenerC1724a m7842m(boolean z11) {
        if (this.f6493p && !z11) {
            m7838i();
        }
        this.f6493p = z11;
        return this;
    }

    /* renamed from: n */
    public AbstractViewOnTouchListenerC1724a m7843n(float f11, float f12) {
        float[] fArr = this.f6483f;
        fArr[0] = f11;
        fArr[1] = f12;
        return this;
    }

    /* renamed from: o */
    public AbstractViewOnTouchListenerC1724a m7844o(float f11, float f12) {
        float[] fArr = this.f6488k;
        fArr[0] = f11 / 1000.0f;
        fArr[1] = f12 / 1000.0f;
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
        /*
            r5 = this;
            boolean r0 = r5.f6493p
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            int r0 = r7.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1a
            if (r0 == r2) goto L16
            r3 = 2
            if (r0 == r3) goto L1e
            r6 = 3
            if (r0 == r6) goto L16
            goto L58
        L16:
            r5.m7838i()
            goto L58
        L1a:
            r5.f6491n = r2
            r5.f6489l = r1
        L1e:
            float r0 = r7.getX()
            int r3 = r6.getWidth()
            float r3 = (float) r3
            android.view.View r4 = r5.f6480c
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r0 = r5.m7835d(r1, r0, r3, r4)
            float r7 = r7.getY()
            int r6 = r6.getHeight()
            float r6 = (float) r6
            android.view.View r3 = r5.f6480c
            int r3 = r3.getHeight()
            float r3 = (float) r3
            float r6 = r5.m7835d(r2, r7, r6, r3)
            androidx.core.widget.a$a r7 = r5.f6478a
            r7.m7863l(r0, r6)
            boolean r6 = r5.f6492o
            if (r6 != 0) goto L58
            boolean r6 = r5.m7850u()
            if (r6 == 0) goto L58
            r5.m7851v()
        L58:
            boolean r6 = r5.f6494q
            if (r6 == 0) goto L61
            boolean r6 = r5.f6492o
            if (r6 == 0) goto L61
            return r2
        L61:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.AbstractViewOnTouchListenerC1724a.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    /* renamed from: p */
    public AbstractViewOnTouchListenerC1724a m7845p(float f11, float f12) {
        float[] fArr = this.f6487j;
        fArr[0] = f11 / 1000.0f;
        fArr[1] = f12 / 1000.0f;
        return this;
    }

    /* renamed from: q */
    public AbstractViewOnTouchListenerC1724a m7846q(int i11) {
        this.f6478a.m7861j(i11);
        return this;
    }

    /* renamed from: r */
    public AbstractViewOnTouchListenerC1724a m7847r(int i11) {
        this.f6478a.m7862k(i11);
        return this;
    }

    /* renamed from: s */
    public AbstractViewOnTouchListenerC1724a m7848s(float f11, float f12) {
        float[] fArr = this.f6482e;
        fArr[0] = f11;
        fArr[1] = f12;
        return this;
    }

    /* renamed from: t */
    public AbstractViewOnTouchListenerC1724a m7849t(float f11, float f12) {
        float[] fArr = this.f6486i;
        fArr[0] = f11 / 1000.0f;
        fArr[1] = f12 / 1000.0f;
        return this;
    }

    /* renamed from: u */
    public boolean m7850u() {
        a aVar = this.f6478a;
        int iM7857f = aVar.m7857f();
        int iM7855d = aVar.m7855d();
        if (iM7857f == 0 || !mo7833b(iM7857f)) {
            return iM7855d != 0 && mo7832a(iM7855d);
        }
        return true;
    }

    /* renamed from: v */
    public final void m7851v() {
        int i11;
        if (this.f6481d == null) {
            this.f6481d = new b();
        }
        this.f6492o = true;
        this.f6490m = true;
        if (this.f6489l || (i11 = this.f6485h) <= 0) {
            this.f6481d.run();
        } else {
            ViewCompat.m7288r0(this.f6480c, this.f6481d, i11);
        }
        this.f6489l = true;
    }
}
