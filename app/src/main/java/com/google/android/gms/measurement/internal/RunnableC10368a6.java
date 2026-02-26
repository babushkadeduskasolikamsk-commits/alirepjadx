package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.a6 */
/* loaded from: classes5.dex */
public final class RunnableC10368a6 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ boolean f31412a;

    /* renamed from: b */
    public final /* synthetic */ C10400c6 f31413b;

    public RunnableC10368a6(C10400c6 c10400c6, boolean z11) {
        this.f31412a = z11;
        Objects.requireNonNull(c10400c6);
        this.f31413b = c10400c6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f31413b.m36847c().m37042r0(this.f31412a);
    }
}
