package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.w0 */
/* loaded from: classes.dex */
public final class RunnableC10714w0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ long f32272a;

    /* renamed from: b */
    public final /* synthetic */ C10731x1 f32273b;

    public RunnableC10714w0(C10731x1 c10731x1, long j11) {
        this.f32272a = j11;
        Objects.requireNonNull(c10731x1);
        this.f32273b = c10731x1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f32273b.m37685n(this.f32272a);
    }
}
