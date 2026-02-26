package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.rc */
/* loaded from: classes5.dex */
public final class RunnableC10646rc implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C10472ge f32122a;

    /* renamed from: b */
    public final /* synthetic */ Runnable f32123b;

    public RunnableC10646rc(C10726wc c10726wc, C10472ge c10472ge, Runnable runnable) {
        this.f32122a = c10472ge;
        this.f32123b = runnable;
        Objects.requireNonNull(c10726wc);
    }

    @Override // java.lang.Runnable
    public final void run() {
        C10472ge c10472ge = this.f32122a;
        c10472ge.m36980D();
        c10472ge.m36978C(this.f32123b);
        c10472ge.m37041r();
    }
}
