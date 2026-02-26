package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.u7 */
/* loaded from: classes.dex */
public final class RunnableC10689u7 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ zzbg f32206a;

    /* renamed from: b */
    public final /* synthetic */ String f32207b;

    /* renamed from: c */
    public final /* synthetic */ BinderC10466g8 f32208c;

    public RunnableC10689u7(BinderC10466g8 binderC10466g8, zzbg zzbgVar, String str) {
        this.f32206a = zzbgVar;
        this.f32207b = str;
        Objects.requireNonNull(binderC10466g8);
        this.f32208c = binderC10466g8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BinderC10466g8 binderC10466g8 = this.f32208c;
        binderC10466g8.m36950I2().m36980D();
        binderC10466g8.m36950I2().m37023i(this.f32206a, this.f32207b);
    }
}
