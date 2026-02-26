package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.concurrent.Callable;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.y7 */
/* loaded from: classes5.dex */
public final class CallableC10753y7 implements Callable {

    /* renamed from: a */
    public final /* synthetic */ zzr f32485a;

    /* renamed from: b */
    public final /* synthetic */ Bundle f32486b;

    /* renamed from: c */
    public final /* synthetic */ BinderC10466g8 f32487c;

    public CallableC10753y7(BinderC10466g8 binderC10466g8, zzr zzrVar, Bundle bundle) {
        this.f32485a = zzrVar;
        this.f32486b = bundle;
        Objects.requireNonNull(binderC10466g8);
        this.f32487c = binderC10466g8;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        BinderC10466g8 binderC10466g8 = this.f32487c;
        binderC10466g8.m36950I2().m36980D();
        return binderC10466g8.m36950I2().m37038p0(this.f32485a, this.f32486b);
    }
}
