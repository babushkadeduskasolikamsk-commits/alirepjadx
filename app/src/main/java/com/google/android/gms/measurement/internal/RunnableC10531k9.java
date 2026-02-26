package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.k9 */
/* loaded from: classes5.dex */
public final class RunnableC10531k9 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f31881a;

    /* renamed from: b */
    public final /* synthetic */ String f31882b;

    /* renamed from: c */
    public final /* synthetic */ String f31883c;

    /* renamed from: d */
    public final /* synthetic */ C10580na f31884d;

    public RunnableC10531k9(C10580na c10580na, AtomicReference atomicReference, String str, String str2, String str3) {
        this.f31881a = atomicReference;
        this.f31882b = str2;
        this.f31883c = str3;
        Objects.requireNonNull(c10580na);
        this.f31884d = c10580na;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f31884d.f31753a.m36881J().m37372e0(this.f31881a, null, this.f31882b, this.f31883c);
    }
}
