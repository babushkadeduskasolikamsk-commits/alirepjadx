package c20;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.animation.Interpolator;
import com.google.android.material.progressindicator.LinearProgressIndicatorSpec;
import java.util.Arrays;
import k10.AbstractC17633a;
import p257h4.AbstractC15033b;
import p257h4.AbstractC15035d;
import t10.AbstractC21671a;

/* renamed from: c20.l */
/* loaded from: classes5.dex */
public final class C3581l extends AbstractC3577h {

    /* renamed from: l */
    public static final int[] f12322l = {533, 567, 850, 750};

    /* renamed from: m */
    public static final int[] f12323m = {1267, 1000, 333, 0};

    /* renamed from: n */
    public static final Property f12324n = new c(Float.class, "animationFraction");

    /* renamed from: d */
    public ObjectAnimator f12325d;

    /* renamed from: e */
    public ObjectAnimator f12326e;

    /* renamed from: f */
    public final Interpolator[] f12327f;

    /* renamed from: g */
    public final AbstractC3571b f12328g;

    /* renamed from: h */
    public int f12329h;

    /* renamed from: i */
    public boolean f12330i;

    /* renamed from: j */
    public float f12331j;

    /* renamed from: k */
    public AbstractC15033b f12332k;

    /* renamed from: c20.l$a */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            C3581l c3581l = C3581l.this;
            c3581l.f12329h = (c3581l.f12329h + 1) % C3581l.this.f12328g.f12257c.length;
            C3581l.this.f12330i = true;
        }
    }

    /* renamed from: c20.l$b */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            C3581l.this.mo15552a();
            C3581l c3581l = C3581l.this;
            AbstractC15033b abstractC15033b = c3581l.f12332k;
            if (abstractC15033b != null) {
                abstractC15033b.mo38465b(c3581l.f12305a);
            }
        }
    }

    /* renamed from: c20.l$c */
    public class c extends Property {
        public c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(C3581l c3581l) {
            return Float.valueOf(c3581l.m15621n());
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(C3581l c3581l, Float f11) {
            c3581l.m15626r(f11.floatValue());
        }
    }

    public C3581l(Context context, LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        super(2);
        this.f12329h = 0;
        this.f12332k = null;
        this.f12328g = linearProgressIndicatorSpec;
        this.f12327f = new Interpolator[]{AbstractC15035d.m52529a(context, AbstractC17633a.f50820a), AbstractC15035d.m52529a(context, AbstractC17633a.f50821b), AbstractC15035d.m52529a(context, AbstractC17633a.f50822c), AbstractC15035d.m52529a(context, AbstractC17633a.f50823d)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public float m15621n() {
        return this.f12331j;
    }

    /* renamed from: o */
    private void m15622o() {
        if (this.f12325d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<C3581l, Float>) f12324n, 0.0f, 1.0f);
            this.f12325d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(1800L);
            this.f12325d.setInterpolator(null);
            this.f12325d.setRepeatCount(-1);
            this.f12325d.addListener(new a());
        }
        if (this.f12326e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, (Property<C3581l, Float>) f12324n, 1.0f);
            this.f12326e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(1800L);
            this.f12326e.setInterpolator(null);
            this.f12326e.addListener(new b());
        }
    }

    /* renamed from: p */
    private void m15623p() {
        if (this.f12330i) {
            Arrays.fill(this.f12307c, AbstractC21671a.m69416a(this.f12328g.f12257c[this.f12329h], this.f12305a.getAlpha()));
            this.f12330i = false;
        }
    }

    /* renamed from: s */
    private void m15624s(int i11) {
        for (int i12 = 0; i12 < 4; i12++) {
            this.f12306b[i12] = Math.max(0.0f, Math.min(1.0f, this.f12327f[i12].getInterpolation(m15599b(i11, f12323m[i12], f12322l[i12]))));
        }
    }

    @Override // c20.AbstractC3577h
    /* renamed from: a */
    public void mo15552a() {
        ObjectAnimator objectAnimator = this.f12325d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // c20.AbstractC3577h
    /* renamed from: c */
    public void mo15553c() {
        m15625q();
    }

    @Override // c20.AbstractC3577h
    /* renamed from: d */
    public void mo15554d(AbstractC15033b abstractC15033b) {
        this.f12332k = abstractC15033b;
    }

    @Override // c20.AbstractC3577h
    /* renamed from: f */
    public void mo15555f() {
        ObjectAnimator objectAnimator = this.f12326e;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        mo15552a();
        if (this.f12305a.isVisible()) {
            this.f12326e.setFloatValues(this.f12331j, 1.0f);
            this.f12326e.setDuration((long) ((1.0f - this.f12331j) * 1800.0f));
            this.f12326e.start();
        }
    }

    @Override // c20.AbstractC3577h
    /* renamed from: g */
    public void mo15556g() {
        m15622o();
        m15625q();
        this.f12325d.start();
    }

    @Override // c20.AbstractC3577h
    /* renamed from: h */
    public void mo15557h() {
        this.f12332k = null;
    }

    /* renamed from: q */
    public void m15625q() {
        this.f12329h = 0;
        int iM69416a = AbstractC21671a.m69416a(this.f12328g.f12257c[0], this.f12305a.getAlpha());
        int[] iArr = this.f12307c;
        iArr[0] = iM69416a;
        iArr[1] = iM69416a;
    }

    /* renamed from: r */
    public void m15626r(float f11) {
        this.f12331j = f11;
        m15624s((int) (f11 * 1800.0f));
        m15623p();
        this.f12305a.invalidateSelf();
    }
}
