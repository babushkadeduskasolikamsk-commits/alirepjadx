package c20;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import com.google.android.material.progressindicator.CircularProgressIndicatorSpec;
import com.p125uc.webview.export.cyclone.ErrorCode;
import l10.C18836c;
import p257h4.AbstractC15033b;
import p422n3.C19370b;
import t10.AbstractC21671a;

/* renamed from: c20.d */
/* loaded from: classes5.dex */
public final class C3573d extends AbstractC3577h {

    /* renamed from: l */
    public static final int[] f12265l = {0, 1350, 2700, 4050};

    /* renamed from: m */
    public static final int[] f12266m = {667, ErrorCode.UCSERVICE_NAME_REGISTERED, 3367, 4717};

    /* renamed from: n */
    public static final int[] f12267n = {1000, 2350, 3700, 5050};

    /* renamed from: o */
    public static final Property f12268o = new c(Float.class, "animationFraction");

    /* renamed from: p */
    public static final Property f12269p = new d(Float.class, "completeEndFraction");

    /* renamed from: d */
    public ObjectAnimator f12270d;

    /* renamed from: e */
    public ObjectAnimator f12271e;

    /* renamed from: f */
    public final C19370b f12272f;

    /* renamed from: g */
    public final AbstractC3571b f12273g;

    /* renamed from: h */
    public int f12274h;

    /* renamed from: i */
    public float f12275i;

    /* renamed from: j */
    public float f12276j;

    /* renamed from: k */
    public AbstractC15033b f12277k;

    /* renamed from: c20.d$a */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            C3573d c3573d = C3573d.this;
            c3573d.f12274h = (c3573d.f12274h + 4) % C3573d.this.f12273g.f12257c.length;
        }
    }

    /* renamed from: c20.d$b */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            C3573d.this.mo15552a();
            C3573d c3573d = C3573d.this;
            AbstractC15033b abstractC15033b = c3573d.f12277k;
            if (abstractC15033b != null) {
                abstractC15033b.mo38465b(c3573d.f12305a);
            }
        }
    }

    /* renamed from: c20.d$c */
    public class c extends Property {
        public c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(C3573d c3573d) {
            return Float.valueOf(c3573d.m15558o());
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(C3573d c3573d, Float f11) {
            c3573d.m15563t(f11.floatValue());
        }
    }

    /* renamed from: c20.d$d */
    public class d extends Property {
        public d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(C3573d c3573d) {
            return Float.valueOf(c3573d.m15559p());
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(C3573d c3573d, Float f11) {
            c3573d.m15564u(f11.floatValue());
        }
    }

    public C3573d(CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        super(1);
        this.f12274h = 0;
        this.f12277k = null;
        this.f12273g = circularProgressIndicatorSpec;
        this.f12272f = new C19370b();
    }

    @Override // c20.AbstractC3577h
    /* renamed from: a */
    public void mo15552a() {
        ObjectAnimator objectAnimator = this.f12270d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // c20.AbstractC3577h
    /* renamed from: c */
    public void mo15553c() {
        m15562s();
    }

    @Override // c20.AbstractC3577h
    /* renamed from: d */
    public void mo15554d(AbstractC15033b abstractC15033b) {
        this.f12277k = abstractC15033b;
    }

    @Override // c20.AbstractC3577h
    /* renamed from: f */
    public void mo15555f() {
        ObjectAnimator objectAnimator = this.f12271e;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        if (this.f12305a.isVisible()) {
            this.f12271e.start();
        } else {
            mo15552a();
        }
    }

    @Override // c20.AbstractC3577h
    /* renamed from: g */
    public void mo15556g() {
        m15560q();
        m15562s();
        this.f12270d.start();
    }

    @Override // c20.AbstractC3577h
    /* renamed from: h */
    public void mo15557h() {
        this.f12277k = null;
    }

    /* renamed from: o */
    public final float m15558o() {
        return this.f12275i;
    }

    /* renamed from: p */
    public final float m15559p() {
        return this.f12276j;
    }

    /* renamed from: q */
    public final void m15560q() {
        if (this.f12270d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<C3573d, Float>) f12268o, 0.0f, 1.0f);
            this.f12270d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(5400L);
            this.f12270d.setInterpolator(null);
            this.f12270d.setRepeatCount(-1);
            this.f12270d.addListener(new a());
        }
        if (this.f12271e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, (Property<C3573d, Float>) f12269p, 0.0f, 1.0f);
            this.f12271e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(333L);
            this.f12271e.setInterpolator(this.f12272f);
            this.f12271e.addListener(new b());
        }
    }

    /* renamed from: r */
    public final void m15561r(int i11) {
        for (int i12 = 0; i12 < 4; i12++) {
            float fM15599b = m15599b(i11, f12267n[i12], 333);
            if (fM15599b >= 0.0f && fM15599b <= 1.0f) {
                int i13 = i12 + this.f12274h;
                int[] iArr = this.f12273g.f12257c;
                int length = i13 % iArr.length;
                int length2 = (length + 1) % iArr.length;
                int iM69416a = AbstractC21671a.m69416a(iArr[length], this.f12305a.getAlpha());
                int iM69416a2 = AbstractC21671a.m69416a(this.f12273g.f12257c[length2], this.f12305a.getAlpha());
                this.f12307c[0] = C18836c.m60538b().evaluate(this.f12272f.getInterpolation(fM15599b), Integer.valueOf(iM69416a), Integer.valueOf(iM69416a2)).intValue();
                return;
            }
        }
    }

    /* renamed from: s */
    public void m15562s() {
        this.f12274h = 0;
        this.f12307c[0] = AbstractC21671a.m69416a(this.f12273g.f12257c[0], this.f12305a.getAlpha());
        this.f12276j = 0.0f;
    }

    /* renamed from: t */
    public void m15563t(float f11) {
        this.f12275i = f11;
        int i11 = (int) (f11 * 5400.0f);
        m15565v(i11);
        m15561r(i11);
        this.f12305a.invalidateSelf();
    }

    /* renamed from: u */
    public final void m15564u(float f11) {
        this.f12276j = f11;
    }

    /* renamed from: v */
    public final void m15565v(int i11) {
        float[] fArr = this.f12306b;
        float f11 = this.f12275i;
        fArr[0] = (f11 * 1520.0f) - 20.0f;
        fArr[1] = f11 * 1520.0f;
        for (int i12 = 0; i12 < 4; i12++) {
            float fM15599b = m15599b(i11, f12265l[i12], 667);
            float[] fArr2 = this.f12306b;
            fArr2[1] = fArr2[1] + (this.f12272f.getInterpolation(fM15599b) * 250.0f);
            float fM15599b2 = m15599b(i11, f12266m[i12], 667);
            float[] fArr3 = this.f12306b;
            fArr3[0] = fArr3[0] + (this.f12272f.getInterpolation(fM15599b2) * 250.0f);
        }
        float[] fArr4 = this.f12306b;
        float f12 = fArr4[0];
        float f13 = fArr4[1];
        float f14 = f12 + ((f13 - f12) * this.f12276j);
        fArr4[0] = f14;
        fArr4[0] = f14 / 360.0f;
        fArr4[1] = f13 / 360.0f;
    }
}
