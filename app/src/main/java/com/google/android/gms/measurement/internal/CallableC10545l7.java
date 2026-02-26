package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.l7 */
/* loaded from: classes5.dex */
public final class CallableC10545l7 implements Callable {

    /* renamed from: a */
    public final /* synthetic */ String f31902a;

    /* renamed from: b */
    public final /* synthetic */ String f31903b;

    /* renamed from: c */
    public final /* synthetic */ String f31904c;

    /* renamed from: d */
    public final /* synthetic */ BinderC10466g8 f31905d;

    public CallableC10545l7(BinderC10466g8 binderC10466g8, String str, String str2, String str3) {
        this.f31902a = str;
        this.f31903b = str2;
        this.f31904c = str3;
        Objects.requireNonNull(binderC10466g8);
        this.f31905d = binderC10466g8;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        BinderC10466g8 binderC10466g8 = this.f31905d;
        binderC10466g8.m36950I2().m36980D();
        return binderC10466g8.m36950I2().m36984F0().m37496F0(this.f31902a, this.f31903b, this.f31904c);
    }
}
