package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.b7 */
/* loaded from: classes.dex */
public final class RunnableC10385b7 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C10658s8 f31494a;

    /* renamed from: b */
    public final /* synthetic */ C10433e7 f31495b;

    public RunnableC10385b7(C10433e7 c10433e7, C10658s8 c10658s8) {
        this.f31494a = c10658s8;
        Objects.requireNonNull(c10433e7);
        this.f31495b = c10433e7;
    }

    @Override // java.lang.Runnable
    public final void run() throws ClassNotFoundException {
        C10433e7 c10433e7 = this.f31495b;
        C10658s8 c10658s8 = this.f31494a;
        c10433e7.m36902p(c10658s8);
        c10433e7.m36903v(c10658s8.f32153d);
    }
}
