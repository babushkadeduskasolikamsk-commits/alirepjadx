package p669v6;

import android.view.Choreographer;
import com.airbnb.lottie.AbstractC3973d;
import com.airbnb.lottie.C3983i;

/* renamed from: v6.g */
/* loaded from: classes3.dex */
public class ChoreographerFrameCallbackC22414g extends AbstractC22408a implements Choreographer.FrameCallback {

    /* renamed from: l */
    public C3983i f66607l;

    /* renamed from: d */
    public float f66599d = 1.0f;

    /* renamed from: e */
    public boolean f66600e = false;

    /* renamed from: f */
    public long f66601f = 0;

    /* renamed from: g */
    public float f66602g = 0.0f;

    /* renamed from: h */
    public float f66603h = 0.0f;

    /* renamed from: i */
    public int f66604i = 0;

    /* renamed from: j */
    public float f66605j = -2.1474836E9f;

    /* renamed from: k */
    public float f66606k = 2.1474836E9f;

    /* renamed from: m */
    public boolean f66608m = false;

    /* renamed from: n */
    public boolean f66609n = false;

    /* renamed from: A */
    public void m71482A(boolean z11) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z11) {
            this.f66608m = false;
        }
    }

    /* renamed from: B */
    public void m71483B() {
        this.f66608m = true;
        m71505y();
        this.f66601f = 0L;
        if (m71502v() && m71497p() == m71500s()) {
            m71486E(m71499r());
        } else if (!m71502v() && m71497p() == m71499r()) {
            m71486E(m71500s());
        }
        m71469f();
    }

    /* renamed from: C */
    public void m71484C() {
        m71490I(-m71501u());
    }

    /* renamed from: D */
    public void m71485D(C3983i c3983i) {
        boolean z11 = this.f66607l == null;
        this.f66607l = c3983i;
        if (z11) {
            m71488G(Math.max(this.f66605j, c3983i.m16699p()), Math.min(this.f66606k, c3983i.m16689f()));
        } else {
            m71488G((int) c3983i.m16699p(), (int) c3983i.m16689f());
        }
        float f11 = this.f66603h;
        this.f66603h = 0.0f;
        this.f66602g = 0.0f;
        m71486E((int) f11);
        m71471j();
    }

    /* renamed from: E */
    public void m71486E(float f11) {
        if (this.f66602g == f11) {
            return;
        }
        float fM71509b = AbstractC22416i.m71509b(f11, m71500s(), m71499r());
        this.f66602g = fM71509b;
        if (this.f66609n) {
            fM71509b = (float) Math.floor(fM71509b);
        }
        this.f66603h = fM71509b;
        this.f66601f = 0L;
        m71471j();
    }

    /* renamed from: F */
    public void m71487F(float f11) {
        m71488G(this.f66605j, f11);
    }

    /* renamed from: G */
    public void m71488G(float f11, float f12) {
        if (f11 > f12) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f11), Float.valueOf(f12)));
        }
        C3983i c3983i = this.f66607l;
        float fM16699p = c3983i == null ? -3.4028235E38f : c3983i.m16699p();
        C3983i c3983i2 = this.f66607l;
        float fM16689f = c3983i2 == null ? Float.MAX_VALUE : c3983i2.m16689f();
        float fM71509b = AbstractC22416i.m71509b(f11, fM16699p, fM16689f);
        float fM71509b2 = AbstractC22416i.m71509b(f12, fM16699p, fM16689f);
        if (fM71509b == this.f66605j && fM71509b2 == this.f66606k) {
            return;
        }
        this.f66605j = fM71509b;
        this.f66606k = fM71509b2;
        m71486E((int) AbstractC22416i.m71509b(this.f66603h, fM71509b, fM71509b2));
    }

    /* renamed from: H */
    public void m71489H(int i11) {
        m71488G(i11, (int) this.f66606k);
    }

    /* renamed from: I */
    public void m71490I(float f11) {
        this.f66599d = f11;
    }

    /* renamed from: J */
    public void m71491J(boolean z11) {
        this.f66609n = z11;
    }

    /* renamed from: K */
    public final void m71492K() {
        if (this.f66607l == null) {
            return;
        }
        float f11 = this.f66603h;
        if (f11 < this.f66605j || f11 > this.f66606k) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f66605j), Float.valueOf(this.f66606k), Float.valueOf(this.f66603h)));
        }
    }

    @Override // p669v6.AbstractC22408a
    /* renamed from: a */
    public void mo71465a() {
        super.mo71465a();
        m71466c(m71502v());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        mo71465a();
        m71506z();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j11) {
        m71505y();
        if (this.f66607l == null || !isRunning()) {
            return;
        }
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16673b("LottieValueAnimator#doFrame");
        }
        float fM71498q = (this.f66601f != 0 ? j11 - r2 : 0L) / m71498q();
        float f11 = this.f66602g;
        if (m71502v()) {
            fM71498q = -fM71498q;
        }
        float f12 = f11 + fM71498q;
        boolean zM71511d = AbstractC22416i.m71511d(f12, m71500s(), m71499r());
        float f13 = this.f66602g;
        float fM71509b = AbstractC22416i.m71509b(f12, m71500s(), m71499r());
        this.f66602g = fM71509b;
        if (this.f66609n) {
            fM71509b = (float) Math.floor(fM71509b);
        }
        this.f66603h = fM71509b;
        this.f66601f = j11;
        if (zM71511d) {
            m71493l(f13);
        } else if (getRepeatCount() == -1 || this.f66604i < getRepeatCount()) {
            if (getRepeatMode() == 2) {
                this.f66600e = !this.f66600e;
                m71484C();
            } else {
                float fM71499r = m71502v() ? m71499r() : m71500s();
                this.f66602g = fM71499r;
                this.f66603h = fM71499r;
            }
            this.f66601f = j11;
            m71493l(f13);
            m71468e();
            this.f66604i++;
        } else {
            float fM71500s = this.f66599d < 0.0f ? m71500s() : m71499r();
            this.f66602g = fM71500s;
            this.f66603h = fM71500s;
            m71506z();
            m71493l(f13);
            m71466c(m71502v());
        }
        m71492K();
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16674c("LottieValueAnimator#doFrame");
        }
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        float fM71500s;
        float fM71499r;
        float fM71500s2;
        if (this.f66607l == null) {
            return 0.0f;
        }
        if (m71502v()) {
            fM71500s = m71499r() - this.f66603h;
            fM71499r = m71499r();
            fM71500s2 = m71500s();
        } else {
            fM71500s = this.f66603h - m71500s();
            fM71499r = m71499r();
            fM71500s2 = m71500s();
        }
        return fM71500s / (fM71499r - fM71500s2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(m71496o());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        C3983i c3983i = this.f66607l;
        if (c3983i == null) {
            return 0L;
        }
        return (long) c3983i.m16687d();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.f66608m;
    }

    /* renamed from: l */
    public final void m71493l(float f11) {
        if (this.f66609n && this.f66602g == f11) {
            return;
        }
        m71471j();
    }

    /* renamed from: m */
    public void m71494m() {
        this.f66607l = null;
        this.f66605j = -2.1474836E9f;
        this.f66606k = 2.1474836E9f;
    }

    /* renamed from: n */
    public void m71495n() {
        m71506z();
        m71466c(m71502v());
    }

    /* renamed from: o */
    public float m71496o() {
        C3983i c3983i = this.f66607l;
        if (c3983i == null) {
            return 0.0f;
        }
        return (this.f66603h - c3983i.m16699p()) / (this.f66607l.m16689f() - this.f66607l.m16699p());
    }

    /* renamed from: p */
    public float m71497p() {
        return this.f66603h;
    }

    /* renamed from: q */
    public final float m71498q() {
        C3983i c3983i = this.f66607l;
        if (c3983i == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / c3983i.m16692i()) / Math.abs(this.f66599d);
    }

    /* renamed from: r */
    public float m71499r() {
        C3983i c3983i = this.f66607l;
        if (c3983i == null) {
            return 0.0f;
        }
        float f11 = this.f66606k;
        return f11 == 2.1474836E9f ? c3983i.m16689f() : f11;
    }

    /* renamed from: s */
    public float m71500s() {
        C3983i c3983i = this.f66607l;
        if (c3983i == null) {
            return 0.0f;
        }
        float f11 = this.f66605j;
        return f11 == -2.1474836E9f ? c3983i.m16699p() : f11;
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i11) {
        super.setRepeatMode(i11);
        if (i11 == 2 || !this.f66600e) {
            return;
        }
        this.f66600e = false;
        m71484C();
    }

    /* renamed from: u */
    public float m71501u() {
        return this.f66599d;
    }

    /* renamed from: v */
    public final boolean m71502v() {
        return m71501u() < 0.0f;
    }

    /* renamed from: w */
    public void m71503w() {
        m71506z();
        m71467d();
    }

    /* renamed from: x */
    public void m71504x() {
        this.f66608m = true;
        m71470h(m71502v());
        m71486E((int) (m71502v() ? m71499r() : m71500s()));
        this.f66601f = 0L;
        this.f66604i = 0;
        m71505y();
    }

    /* renamed from: y */
    public void m71505y() {
        if (isRunning()) {
            m71482A(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    /* renamed from: z */
    public void m71506z() {
        m71482A(true);
    }
}
