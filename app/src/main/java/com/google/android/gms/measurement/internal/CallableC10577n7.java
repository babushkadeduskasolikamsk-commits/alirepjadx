package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.n7 */
/* loaded from: classes.dex */
public final class CallableC10577n7 implements Callable {

    /* renamed from: a */
    public final /* synthetic */ String f31958a;

    /* renamed from: b */
    public final /* synthetic */ String f31959b;

    /* renamed from: c */
    public final /* synthetic */ String f31960c;

    /* renamed from: d */
    public final /* synthetic */ BinderC10466g8 f31961d;

    public CallableC10577n7(BinderC10466g8 binderC10466g8, String str, String str2, String str3) {
        this.f31958a = str;
        this.f31959b = str2;
        this.f31960c = str3;
        Objects.requireNonNull(binderC10466g8);
        this.f31961d = binderC10466g8;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        BinderC10466g8 binderC10466g8 = this.f31961d;
        binderC10466g8.m36950I2().m36980D();
        return binderC10466g8.m36950I2().m36984F0().m37504J0(this.f31958a, this.f31959b, this.f31960c);
    }
}
