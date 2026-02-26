package c20;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import com.google.android.material.progressindicator.LinearProgressIndicatorSpec;
import java.util.Arrays;
import p257h4.AbstractC15033b;
import p422n3.C19370b;
import t10.AbstractC21671a;

/* renamed from: c20.k */
/* loaded from: classes5.dex */
public final class C3580k extends AbstractC3577h {

    /* renamed from: j */
    public static final Property f12314j = new b(Float.class, "animationFraction");

    /* renamed from: d */
    public ObjectAnimator f12315d;

    /* renamed from: e */
    public C19370b f12316e;

    /* renamed from: f */
    public final AbstractC3571b f12317f;

    /* renamed from: g */
    public int f12318g;

    /* renamed from: h */
    public boolean f12319h;

    /* renamed from: i */
    public float f12320i;

    /* renamed from: c20.k$a */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            C3580k c3580k = C3580k.this;
            c3580k.f12318g = (c3580k.f12318g + 1) % C3580k.this.f12317f.f12257c.length;
            C3580k.this.f12319h = true;
        }
    }

    /* renamed from: c20.k$b */
    public class b extends Property {
        public b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(C3580k c3580k) {
            return Float.valueOf(c3580k.m15608n());
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(C3580k c3580k, Float f11) {
            c3580k.m15613r(f11.floatValue());
        }
    }

    public C3580k(LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        super(3);
        this.f12318g = 1;
        this.f12317f = linearProgressIndicatorSpec;
        this.f12316e = new C19370b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public float m15608n() {
        return this.f12320i;
    }

    /* renamed from: o */
    private void m15609o() {
        if (this.f12315d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<C3580k, Float>) f12314j, 0.0f, 1.0f);
            this.f12315d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(333L);
            this.f12315d.setInterpolator(null);
            this.f12315d.setRepeatCount(-1);
            this.f12315d.addListener(new a());
        }
    }

    /* renamed from: s */
    private void m15610s(int i11) {
        this.f12306b[0] = 0.0f;
        float fM15599b = m15599b(i11, 0, 667);
        float[] fArr = this.f12306b;
        float interpolation = this.f12316e.getInterpolation(fM15599b);
        fArr[2] = interpolation;
        fArr[1] = interpolation;
        float[] fArr2 = this.f12306b;
        float interpolation2 = this.f12316e.getInterpolation(fM15599b + 0.49925038f);
        fArr2[4] = interpolation2;
        fArr2[3] = interpolation2;
        this.f12306b[5] = 1.0f;
    }

    @Override // c20.AbstractC3577h
    /* renamed from: a */
    public void mo15552a() {
        ObjectAnimator objectAnimator = this.f12315d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // c20.AbstractC3577h
    /* renamed from: c */
    public void mo15553c() {
        m15612q();
    }

    @Override // c20.AbstractC3577h
    /* renamed from: g */
    public void mo15556g() {
        m15609o();
        m15612q();
        this.f12315d.start();
    }

    /* renamed from: p */
    public final void m15611p() {
        if (!this.f12319h || this.f12306b[3] >= 1.0f) {
            return;
        }
        int[] iArr = this.f12307c;
        iArr[2] = iArr[1];
        iArr[1] = iArr[0];
        iArr[0] = AbstractC21671a.m69416a(this.f12317f.f12257c[this.f12318g], this.f12305a.getAlpha());
        this.f12319h = false;
    }

    /* renamed from: q */
    public void m15612q() {
        this.f12319h = true;
        this.f12318g = 1;
        Arrays.fill(this.f12307c, AbstractC21671a.m69416a(this.f12317f.f12257c[0], this.f12305a.getAlpha()));
    }

    /* renamed from: r */
    public void m15613r(float f11) {
        this.f12320i = f11;
        m15610s((int) (f11 * 333.0f));
        m15611p();
        this.f12305a.invalidateSelf();
    }

    @Override // c20.AbstractC3577h
    /* renamed from: f */
    public void mo15555f() {
    }

    @Override // c20.AbstractC3577h
    /* renamed from: h */
    public void mo15557h() {
    }

    @Override // c20.AbstractC3577h
    /* renamed from: d */
    public void mo15554d(AbstractC15033b abstractC15033b) {
    }
}
