package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.a */
/* loaded from: classes5.dex */
public final class RunnableC10361a implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f31393a;

    /* renamed from: b */
    public final /* synthetic */ long f31394b;

    /* renamed from: c */
    public final /* synthetic */ C10731x1 f31395c;

    public RunnableC10361a(C10731x1 c10731x1, String str, long j11) {
        this.f31393a = str;
        this.f31394b = j11;
        Objects.requireNonNull(c10731x1);
        this.f31395c = c10731x1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f31395c.m37683l(this.f31393a, this.f31394b);
    }
}
