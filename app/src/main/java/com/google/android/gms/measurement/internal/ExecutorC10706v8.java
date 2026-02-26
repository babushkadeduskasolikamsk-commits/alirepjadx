package com.google.android.gms.measurement.internal;

import java.util.concurrent.Executor;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.v8 */
/* loaded from: classes5.dex */
public final class ExecutorC10706v8 implements Executor {

    /* renamed from: a */
    public final /* synthetic */ C10580na f32249a;

    public ExecutorC10706v8(C10580na c10580na) {
        Objects.requireNonNull(c10580na);
        this.f32249a = c10580na;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f32249a.f31753a.mo36888b().m36705t(runnable);
    }
}
