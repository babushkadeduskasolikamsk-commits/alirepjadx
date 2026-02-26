package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.o7 */
/* loaded from: classes5.dex */
public final class CallableC10593o7 implements Callable {

    /* renamed from: a */
    public final /* synthetic */ String f32010a;

    /* renamed from: b */
    public final /* synthetic */ String f32011b;

    /* renamed from: c */
    public final /* synthetic */ String f32012c;

    /* renamed from: d */
    public final /* synthetic */ BinderC10466g8 f32013d;

    public CallableC10593o7(BinderC10466g8 binderC10466g8, String str, String str2, String str3) {
        this.f32010a = str;
        this.f32011b = str2;
        this.f32012c = str3;
        Objects.requireNonNull(binderC10466g8);
        this.f32013d = binderC10466g8;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        BinderC10466g8 binderC10466g8 = this.f32013d;
        binderC10466g8.m36950I2().m36980D();
        return binderC10466g8.m36950I2().m36984F0().m37504J0(this.f32010a, this.f32011b, this.f32012c);
    }
}
