package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.o9 */
/* loaded from: classes.dex */
public final class RunnableC10595o9 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f32016a;

    /* renamed from: b */
    public final /* synthetic */ C10580na f32017b;

    public RunnableC10595o9(C10580na c10580na, AtomicReference atomicReference) {
        this.f32016a = atomicReference;
        Objects.requireNonNull(c10580na);
        this.f32017b = c10580na;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference = this.f32016a;
        synchronized (atomicReference) {
            try {
                try {
                    C10580na c10580na = this.f32017b;
                    atomicReference.set(c10580na.f31753a.m36904w().m37137C(c10580na.f31753a.m36883L().m37069q(), AbstractC10734x4.f32379c0));
                } finally {
                    this.f32016a.notify();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
