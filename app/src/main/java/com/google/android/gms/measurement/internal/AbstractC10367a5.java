package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.a5 */
/* loaded from: classes5.dex */
public abstract class AbstractC10367a5 extends AbstractC10764z3 {

    /* renamed from: b */
    public boolean f31411b;

    public AbstractC10367a5(C10433e7 c10433e7) {
        super(c10433e7);
        this.f31753a.m36897k();
    }

    /* renamed from: i */
    public final boolean m36685i() {
        return this.f31411b;
    }

    /* renamed from: j */
    public final void m36686j() {
        if (!m36685i()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    /* renamed from: k */
    public final void m36687k() {
        if (this.f31411b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (mo36689m()) {
            return;
        }
        this.f31753a.m36898l();
        this.f31411b = true;
    }

    /* renamed from: l */
    public final void m36688l() {
        if (this.f31411b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        mo36690n();
        this.f31753a.m36898l();
        this.f31411b = true;
    }

    /* renamed from: m */
    public abstract boolean mo36689m();

    /* renamed from: n */
    public void mo36690n() {
    }
}
