package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.f7 */
/* loaded from: classes5.dex */
public final class CallableC10449f7 implements Callable {

    /* renamed from: a */
    public final /* synthetic */ String f31664a;

    /* renamed from: b */
    public final /* synthetic */ BinderC10466g8 f31665b;

    public CallableC10449f7(BinderC10466g8 binderC10466g8, String str) {
        this.f31664a = str;
        Objects.requireNonNull(binderC10466g8);
        this.f31665b = binderC10466g8;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        BinderC10466g8 binderC10466g8 = this.f31665b;
        binderC10466g8.m36950I2().m36980D();
        return binderC10466g8.m36950I2().m36984F0().m37494E0(this.f31664a);
    }
}
