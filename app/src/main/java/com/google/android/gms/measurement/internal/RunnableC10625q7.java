package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.q7 */
/* loaded from: classes.dex */
public final class RunnableC10625q7 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzr f32070a;

    /* renamed from: b */
    public final /* synthetic */ BinderC10466g8 f32071b;

    public RunnableC10625q7(BinderC10466g8 binderC10466g8, zzr zzrVar) {
        this.f32070a = zzrVar;
        Objects.requireNonNull(binderC10466g8);
        this.f32071b = binderC10466g8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BinderC10466g8 binderC10466g8 = this.f32071b;
        binderC10466g8.m36950I2().m36980D();
        binderC10466g8.m36950I2().m37012a0(this.f32070a);
    }
}
