package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.ud */
/* loaded from: classes5.dex */
public final class RunnableC10695ud implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C10488he f32219a;

    /* renamed from: b */
    public final /* synthetic */ C10472ge f32220b;

    public RunnableC10695ud(C10472ge c10472ge, C10488he c10488he) {
        this.f32219a = c10488he;
        Objects.requireNonNull(c10472ge);
        this.f32220b = c10472ge;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C10472ge c10472ge = this.f32220b;
        c10472ge.m37046t0(this.f32219a);
        c10472ge.m36975A0();
    }
}
