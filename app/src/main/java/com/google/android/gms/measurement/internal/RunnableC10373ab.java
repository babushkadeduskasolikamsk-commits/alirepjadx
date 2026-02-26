package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.ab */
/* loaded from: classes5.dex */
public final class RunnableC10373ab implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ long f31432a;

    /* renamed from: b */
    public final /* synthetic */ C10437eb f31433b;

    public RunnableC10373ab(C10437eb c10437eb, long j11) {
        this.f31432a = j11;
        Objects.requireNonNull(c10437eb);
        this.f31433b = c10437eb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C10437eb c10437eb = this.f31433b;
        c10437eb.f31753a.m36884M().m37682k(this.f31432a);
        c10437eb.f31640e = null;
    }
}
