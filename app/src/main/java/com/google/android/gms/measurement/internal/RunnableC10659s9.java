package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.s9 */
/* loaded from: classes5.dex */
public final class RunnableC10659s9 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Boolean f32157a;

    /* renamed from: b */
    public final /* synthetic */ C10580na f32158b;

    public RunnableC10659s9(C10580na c10580na, Boolean bool) {
        this.f32157a = bool;
        Objects.requireNonNull(c10580na);
        this.f32158b = c10580na;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f32158b.m37289V(this.f32157a, true);
    }
}
