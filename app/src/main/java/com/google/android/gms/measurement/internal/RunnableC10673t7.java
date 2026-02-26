package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.t7 */
/* loaded from: classes.dex */
public final class RunnableC10673t7 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzbg f32173a;

    /* renamed from: b */
    public final /* synthetic */ zzr f32174b;

    /* renamed from: c */
    public final /* synthetic */ BinderC10466g8 f32175c;

    public RunnableC10673t7(BinderC10466g8 binderC10466g8, zzbg zzbgVar, zzr zzrVar) {
        this.f32173a = zzbgVar;
        this.f32174b = zzrVar;
        Objects.requireNonNull(binderC10466g8);
        this.f32175c = binderC10466g8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbg zzbgVar = this.f32173a;
        zzr zzrVar = this.f32174b;
        BinderC10466g8 binderC10466g8 = this.f32175c;
        binderC10466g8.m36954M2(binderC10466g8.m36955N2(zzbgVar, zzrVar), zzrVar);
    }
}
