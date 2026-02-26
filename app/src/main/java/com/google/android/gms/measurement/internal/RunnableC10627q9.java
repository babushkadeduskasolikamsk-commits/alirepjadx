package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.q9 */
/* loaded from: classes.dex */
public final class RunnableC10627q9 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f32072a;

    /* renamed from: b */
    public final /* synthetic */ C10580na f32073b;

    public RunnableC10627q9(C10580na c10580na, AtomicReference atomicReference) {
        this.f32072a = atomicReference;
        Objects.requireNonNull(c10580na);
        this.f32073b = c10580na;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference = this.f32072a;
        synchronized (atomicReference) {
            try {
                try {
                    C10580na c10580na = this.f32073b;
                    atomicReference.set(Integer.valueOf(c10580na.f31753a.m36904w().m37139E(c10580na.f31753a.m36883L().m37069q(), AbstractC10734x4.f32385e0)));
                } finally {
                    this.f32072a.notify();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
