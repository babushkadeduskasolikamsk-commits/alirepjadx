package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.e9 */
/* loaded from: classes5.dex */
public final class RunnableC10435e9 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f31632a;

    /* renamed from: b */
    public final /* synthetic */ String f31633b;

    /* renamed from: c */
    public final /* synthetic */ Object f31634c;

    /* renamed from: d */
    public final /* synthetic */ long f31635d;

    /* renamed from: e */
    public final /* synthetic */ C10580na f31636e;

    public RunnableC10435e9(C10580na c10580na, String str, String str2, Object obj, long j11) {
        this.f31632a = str;
        this.f31633b = str2;
        this.f31634c = obj;
        this.f31635d = j11;
        Objects.requireNonNull(c10580na);
        this.f31636e = c10580na;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f31636e.m37269B(this.f31632a, this.f31633b, this.f31634c, this.f31635d);
    }
}
