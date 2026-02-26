package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.g7 */
/* loaded from: classes5.dex */
public final class RunnableC10465g7 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzr f31690a;

    /* renamed from: b */
    public final /* synthetic */ BinderC10466g8 f31691b;

    public RunnableC10465g7(BinderC10466g8 binderC10466g8, zzr zzrVar) {
        this.f31690a = zzrVar;
        Objects.requireNonNull(binderC10466g8);
        this.f31691b = binderC10466g8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BinderC10466g8 binderC10466g8 = this.f31691b;
        binderC10466g8.m36950I2().m36980D();
        binderC10466g8.m36950I2().m37020g0(this.f31690a);
    }
}
