package com.google.android.gms.measurement.internal;

import d00.AbstractC13910m;
import java.lang.Thread;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.x6 */
/* loaded from: classes5.dex */
public final class C10736x6 implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    public final String f32441a;

    /* renamed from: b */
    public final /* synthetic */ C10369a7 f32442b;

    public C10736x6(C10369a7 c10369a7, String str) {
        Objects.requireNonNull(c10369a7);
        this.f32442b = c10369a7;
        AbstractC13910m.m49335l(str);
        this.f32441a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th2) {
        this.f32442b.f31753a.mo36887a().m37580o().m37557b(this.f32441a, th2);
    }
}
