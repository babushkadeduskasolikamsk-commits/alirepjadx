package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.h7 */
/* loaded from: classes5.dex */
public final class RunnableC10481h7 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzr f31751a;

    /* renamed from: b */
    public final /* synthetic */ BinderC10466g8 f31752b;

    public RunnableC10481h7(BinderC10466g8 binderC10466g8, zzr zzrVar) {
        this.f31751a = zzrVar;
        Objects.requireNonNull(binderC10466g8);
        this.f31752b = binderC10466g8;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        BinderC10466g8 binderC10466g8 = this.f31752b;
        binderC10466g8.m36950I2().m36980D();
        binderC10466g8.m36950I2().m37022h0(this.f31751a);
    }
}
