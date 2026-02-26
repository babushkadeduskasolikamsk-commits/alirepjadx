package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.w7 */
/* loaded from: classes5.dex */
public final class RunnableC10721w7 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzpk f32284a;

    /* renamed from: b */
    public final /* synthetic */ zzr f32285b;

    /* renamed from: c */
    public final /* synthetic */ BinderC10466g8 f32286c;

    public RunnableC10721w7(BinderC10466g8 binderC10466g8, zzpk zzpkVar, zzr zzrVar) {
        this.f32284a = zzpkVar;
        this.f32285b = zzrVar;
        Objects.requireNonNull(binderC10466g8);
        this.f32286c = binderC10466g8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BinderC10466g8 binderC10466g8 = this.f32286c;
        binderC10466g8.m36950I2().m36980D();
        zzpk zzpkVar = this.f32284a;
        if (zzpkVar.m37712i() != null) {
            binderC10466g8.m36950I2().m37013b0(zzpkVar, this.f32285b);
        } else {
            zzr zzrVar = this.f32285b;
            binderC10466g8.m36950I2().m37014c0(zzpkVar.f32569b, zzrVar);
        }
    }
}
