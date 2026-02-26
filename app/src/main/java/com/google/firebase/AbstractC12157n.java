package com.google.firebase;

import android.os.SystemClock;

/* renamed from: com.google.firebase.n */
/* loaded from: classes.dex */
public abstract class AbstractC12157n {
    /* renamed from: a */
    public static AbstractC12157n m43671a(long j11, long j12, long j13) {
        return new C11925a(j11, j12, j13);
    }

    /* renamed from: e */
    public static AbstractC12157n m43672e() {
        return m43671a(System.currentTimeMillis(), SystemClock.elapsedRealtime(), SystemClock.uptimeMillis());
    }

    /* renamed from: b */
    public abstract long mo42930b();

    /* renamed from: c */
    public abstract long mo42931c();

    /* renamed from: d */
    public abstract long mo42932d();
}
