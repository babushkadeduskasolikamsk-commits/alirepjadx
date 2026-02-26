package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.r9 */
/* loaded from: classes.dex */
public final class RunnableC10643r9 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f32110a;

    /* renamed from: b */
    public final /* synthetic */ C10580na f32111b;

    public RunnableC10643r9(C10580na c10580na, AtomicReference atomicReference) {
        this.f32110a = atomicReference;
        Objects.requireNonNull(c10580na);
        this.f32111b = c10580na;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference = this.f32110a;
        synchronized (atomicReference) {
            try {
                try {
                    C10580na c10580na = this.f32111b;
                    atomicReference.set(Double.valueOf(c10580na.f31753a.m36904w().m37141G(c10580na.f31753a.m36883L().m37069q(), AbstractC10734x4.f32388f0)));
                } finally {
                    this.f32110a.notify();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
