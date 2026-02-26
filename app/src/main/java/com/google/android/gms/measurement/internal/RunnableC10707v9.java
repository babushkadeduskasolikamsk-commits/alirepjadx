package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.v9 */
/* loaded from: classes5.dex */
public final class RunnableC10707v9 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C10546l8 f32250a;

    /* renamed from: b */
    public final /* synthetic */ long f32251b;

    /* renamed from: c */
    public final /* synthetic */ boolean f32252c;

    /* renamed from: d */
    public final /* synthetic */ C10580na f32253d;

    public RunnableC10707v9(C10580na c10580na, C10546l8 c10546l8, long j11, boolean z11) {
        this.f32250a = c10546l8;
        this.f32251b = j11;
        this.f32252c = z11;
        Objects.requireNonNull(c10580na);
        this.f32253d = c10580na;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C10580na c10580na = this.f32253d;
        C10546l8 c10546l8 = this.f32250a;
        c10580na.m37308o(c10546l8);
        c10580na.m37290W(c10546l8, this.f32251b, false, this.f32252c);
    }
}
