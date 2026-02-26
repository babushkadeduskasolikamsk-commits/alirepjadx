package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.j7 */
/* loaded from: classes5.dex */
public final class RunnableC10513j7 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzah f31844a;

    /* renamed from: b */
    public final /* synthetic */ zzr f31845b;

    /* renamed from: c */
    public final /* synthetic */ BinderC10466g8 f31846c;

    public RunnableC10513j7(BinderC10466g8 binderC10466g8, zzah zzahVar, zzr zzrVar) {
        this.f31844a = zzahVar;
        this.f31845b = zzrVar;
        Objects.requireNonNull(binderC10466g8);
        this.f31846c = binderC10466g8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BinderC10466g8 binderC10466g8 = this.f31846c;
        binderC10466g8.m36950I2().m36980D();
        zzah zzahVar = this.f31844a;
        if (zzahVar.f32541c.m37712i() == null) {
            binderC10466g8.m36950I2().m37030l0(zzahVar, this.f31845b);
        } else {
            binderC10466g8.m36950I2().m37026j0(zzahVar, this.f31845b);
        }
    }
}
