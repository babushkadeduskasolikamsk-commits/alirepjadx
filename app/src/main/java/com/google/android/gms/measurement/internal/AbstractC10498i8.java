package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.i8 */
/* loaded from: classes.dex */
public abstract class AbstractC10498i8 extends AbstractC10482h8 {

    /* renamed from: b */
    public boolean f31815b;

    public AbstractC10498i8(C10433e7 c10433e7) {
        super(c10433e7);
        this.f31753a.m36897k();
    }

    /* renamed from: i */
    public abstract boolean mo36699i();

    /* renamed from: j */
    public void mo37078j() {
    }

    /* renamed from: k */
    public final boolean m37091k() {
        return this.f31815b;
    }

    /* renamed from: l */
    public final void m37092l() {
        if (!m37091k()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    /* renamed from: m */
    public final void m37093m() {
        if (this.f31815b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (mo36699i()) {
            return;
        }
        this.f31753a.m36898l();
        this.f31815b = true;
    }

    /* renamed from: n */
    public final void m37094n() {
        if (this.f31815b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        mo37078j();
        this.f31753a.m36898l();
        this.f31815b = true;
    }
}
