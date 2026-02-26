package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.l9 */
/* loaded from: classes.dex */
public final class RunnableC10547l9 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f31909a;

    /* renamed from: b */
    public final /* synthetic */ String f31910b;

    /* renamed from: c */
    public final /* synthetic */ String f31911c;

    /* renamed from: d */
    public final /* synthetic */ boolean f31912d;

    /* renamed from: e */
    public final /* synthetic */ C10580na f31913e;

    public RunnableC10547l9(C10580na c10580na, AtomicReference atomicReference, String str, String str2, String str3, boolean z11) {
        this.f31909a = atomicReference;
        this.f31910b = str2;
        this.f31911c = str3;
        this.f31912d = z11;
        Objects.requireNonNull(c10580na);
        this.f31913e = c10580na;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f31913e.f31753a.m36881J().m37374g0(this.f31909a, null, this.f31910b, this.f31911c, this.f31912d);
    }
}
