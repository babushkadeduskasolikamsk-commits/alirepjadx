package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.k7 */
/* loaded from: classes5.dex */
public final class RunnableC10529k7 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzah f31879a;

    /* renamed from: b */
    public final /* synthetic */ BinderC10466g8 f31880b;

    public RunnableC10529k7(BinderC10466g8 binderC10466g8, zzah zzahVar) {
        this.f31879a = zzahVar;
        Objects.requireNonNull(binderC10466g8);
        this.f31880b = binderC10466g8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BinderC10466g8 binderC10466g8 = this.f31880b;
        binderC10466g8.m36950I2().m36980D();
        zzah zzahVar = this.f31879a;
        if (zzahVar.f32541c.m37712i() == null) {
            binderC10466g8.m36950I2().m37028k0(zzahVar);
        } else {
            binderC10466g8.m36950I2().m37024i0(zzahVar);
        }
    }
}
