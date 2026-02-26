package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.m7 */
/* loaded from: classes.dex */
public final class CallableC10561m7 implements Callable {

    /* renamed from: a */
    public final /* synthetic */ String f31927a;

    /* renamed from: b */
    public final /* synthetic */ String f31928b;

    /* renamed from: c */
    public final /* synthetic */ String f31929c;

    /* renamed from: d */
    public final /* synthetic */ BinderC10466g8 f31930d;

    public CallableC10561m7(BinderC10466g8 binderC10466g8, String str, String str2, String str3) {
        this.f31927a = str;
        this.f31928b = str2;
        this.f31929c = str3;
        Objects.requireNonNull(binderC10466g8);
        this.f31930d = binderC10466g8;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        BinderC10466g8 binderC10466g8 = this.f31930d;
        binderC10466g8.m36950I2().m36980D();
        return binderC10466g8.m36950I2().m36984F0().m37496F0(this.f31927a, this.f31928b, this.f31929c);
    }
}
