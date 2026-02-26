package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.concurrent.Callable;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.x7 */
/* loaded from: classes.dex */
public final class CallableC10737x7 implements Callable {

    /* renamed from: a */
    public final /* synthetic */ zzr f32443a;

    /* renamed from: b */
    public final /* synthetic */ Bundle f32444b;

    /* renamed from: c */
    public final /* synthetic */ BinderC10466g8 f32445c;

    public CallableC10737x7(BinderC10466g8 binderC10466g8, zzr zzrVar, Bundle bundle) {
        this.f32443a = zzrVar;
        this.f32444b = bundle;
        Objects.requireNonNull(binderC10466g8);
        this.f32445c = binderC10466g8;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        BinderC10466g8 binderC10466g8 = this.f32445c;
        binderC10466g8.m36950I2().m36980D();
        return binderC10466g8.m36950I2().m37038p0(this.f32443a, this.f32444b);
    }
}
