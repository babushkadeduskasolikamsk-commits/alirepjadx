package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.rd */
/* loaded from: classes5.dex */
public abstract class AbstractC10647rd extends AbstractC10583nd {

    /* renamed from: c */
    public boolean f32124c;

    public AbstractC10647rd(C10472ge c10472ge) {
        super(c10472ge);
        this.f31991b.m37015d0();
    }

    /* renamed from: i */
    public final boolean m37470i() {
        return this.f32124c;
    }

    /* renamed from: j */
    public final void m37471j() {
        if (!m37470i()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    /* renamed from: k */
    public final void m37472k() {
        if (this.f32124c) {
            throw new IllegalStateException("Can't initialize twice");
        }
        mo36860l();
        this.f31991b.m37016e0();
        this.f32124c = true;
    }

    /* renamed from: l */
    public abstract boolean mo36860l();
}
