package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.p9 */
/* loaded from: classes.dex */
public final class RunnableC10611p9 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f32041a;

    /* renamed from: b */
    public final /* synthetic */ C10580na f32042b;

    public RunnableC10611p9(C10580na c10580na, AtomicReference atomicReference) {
        this.f32041a = atomicReference;
        Objects.requireNonNull(c10580na);
        this.f32042b = c10580na;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference = this.f32041a;
        synchronized (atomicReference) {
            try {
                try {
                    C10580na c10580na = this.f32042b;
                    atomicReference.set(Long.valueOf(c10580na.f31753a.m36904w().m37138D(c10580na.f31753a.m36883L().m37069q(), AbstractC10734x4.f32382d0)));
                } finally {
                    this.f32041a.notify();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
