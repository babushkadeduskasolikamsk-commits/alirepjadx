package p287i3;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import p287i3.AbstractC15298b;

/* renamed from: i3.d */
/* loaded from: classes3.dex */
public final class C15300d extends AbstractC15298b {

    /* renamed from: A */
    public C15301e f45280A;

    /* renamed from: B */
    public float f45281B;

    /* renamed from: C */
    public boolean f45282C;

    public C15300d(Object obj, AbstractC15299c abstractC15299c) {
        super(obj, abstractC15299c);
        this.f45280A = null;
        this.f45281B = Float.MAX_VALUE;
        this.f45282C = false;
    }

    @Override // p287i3.AbstractC15298b
    /* renamed from: i */
    public void mo53226i() {
        m53260o();
        this.f45280A.m53269g(m53222d());
        super.mo53226i();
    }

    @Override // p287i3.AbstractC15298b
    /* renamed from: k */
    public boolean mo53228k(long j11) {
        if (this.f45282C) {
            float f11 = this.f45281B;
            if (f11 != Float.MAX_VALUE) {
                this.f45280A.m53267e(f11);
                this.f45281B = Float.MAX_VALUE;
            }
            this.f45266b = this.f45280A.m53263a();
            this.f45265a = 0.0f;
            this.f45282C = false;
            return true;
        }
        if (this.f45281B != Float.MAX_VALUE) {
            this.f45280A.m53263a();
            long j12 = j11 / 2;
            AbstractC15298b.o oVarM53270h = this.f45280A.m53270h(this.f45266b, this.f45265a, j12);
            this.f45280A.m53267e(this.f45281B);
            this.f45281B = Float.MAX_VALUE;
            AbstractC15298b.o oVarM53270h2 = this.f45280A.m53270h(oVarM53270h.f45277a, oVarM53270h.f45278b, j12);
            this.f45266b = oVarM53270h2.f45277a;
            this.f45265a = oVarM53270h2.f45278b;
        } else {
            AbstractC15298b.o oVarM53270h3 = this.f45280A.m53270h(this.f45266b, this.f45265a, j11);
            this.f45266b = oVarM53270h3.f45277a;
            this.f45265a = oVarM53270h3.f45278b;
        }
        float fMax = Math.max(this.f45266b, this.f45272h);
        this.f45266b = fMax;
        float fMin = Math.min(fMax, this.f45271g);
        this.f45266b = fMin;
        if (!m53259n(fMin, this.f45265a)) {
            return false;
        }
        this.f45266b = this.f45280A.m53263a();
        this.f45265a = 0.0f;
        return true;
    }

    /* renamed from: l */
    public void m53257l(float f11) {
        if (m53223e()) {
            this.f45281B = f11;
            return;
        }
        if (this.f45280A == null) {
            this.f45280A = new C15301e(f11);
        }
        this.f45280A.m53267e(f11);
        mo53226i();
    }

    /* renamed from: m */
    public boolean m53258m() {
        return this.f45280A.f45284b > 0.0d;
    }

    /* renamed from: n */
    public boolean m53259n(float f11, float f12) {
        return this.f45280A.m53265c(f11, f12);
    }

    /* renamed from: o */
    public final void m53260o() {
        C15301e c15301e = this.f45280A;
        if (c15301e == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double dM53263a = c15301e.m53263a();
        if (dM53263a > this.f45271g) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (dM53263a < this.f45272h) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
    }

    /* renamed from: p */
    public C15300d m53261p(C15301e c15301e) {
        this.f45280A = c15301e;
        return this;
    }

    /* renamed from: q */
    public void m53262q() {
        if (!m53258m()) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f45270f) {
            this.f45282C = true;
        }
    }
}
