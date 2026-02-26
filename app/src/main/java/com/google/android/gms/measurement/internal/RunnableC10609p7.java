package com.google.android.gms.measurement.internal;

import d00.AbstractC13910m;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.p7 */
/* loaded from: classes.dex */
public final class RunnableC10609p7 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzr f32039a;

    /* renamed from: b */
    public final /* synthetic */ BinderC10466g8 f32040b;

    public RunnableC10609p7(BinderC10466g8 binderC10466g8, zzr zzrVar) {
        this.f32039a = zzrVar;
        Objects.requireNonNull(binderC10466g8);
        this.f32040b = binderC10466g8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BinderC10466g8 binderC10466g8 = this.f32040b;
        binderC10466g8.m36950I2().m36980D();
        C10472ge c10472geM36950I2 = binderC10466g8.m36950I2();
        c10472geM36950I2.mo36888b().mo36698h();
        c10472geM36950I2.m37001O0();
        zzr zzrVar = this.f32039a;
        AbstractC13910m.m49329f(zzrVar.f32580a);
        c10472geM36950I2.m37034n0(zzrVar);
    }
}
