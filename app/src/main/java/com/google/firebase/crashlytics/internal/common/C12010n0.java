package com.google.firebase.crashlytics.internal.common;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.google.firebase.crashlytics.internal.common.n0 */
/* loaded from: classes.dex */
public final class C12010n0 {

    /* renamed from: a */
    public final AtomicInteger f36273a = new AtomicInteger();

    /* renamed from: b */
    public final AtomicInteger f36274b = new AtomicInteger();

    /* renamed from: a */
    public void m43253a() {
        this.f36274b.getAndIncrement();
    }

    /* renamed from: b */
    public void m43254b() {
        this.f36273a.getAndIncrement();
    }

    /* renamed from: c */
    public void m43255c() {
        this.f36274b.set(0);
    }
}
