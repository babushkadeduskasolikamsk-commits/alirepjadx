package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.s7 */
/* loaded from: classes5.dex */
public final class CallableC10657s7 implements Callable {

    /* renamed from: a */
    public final /* synthetic */ zzr f32148a;

    /* renamed from: b */
    public final /* synthetic */ BinderC10466g8 f32149b;

    public CallableC10657s7(BinderC10466g8 binderC10466g8, zzr zzrVar) {
        this.f32148a = zzrVar;
        Objects.requireNonNull(binderC10466g8);
        this.f32149b = binderC10466g8;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        BinderC10466g8 binderC10466g8 = this.f32149b;
        binderC10466g8.m36950I2().m36980D();
        return new zzao(binderC10466g8.m36950I2().m37008S0(this.f32148a.f32580a));
    }
}
