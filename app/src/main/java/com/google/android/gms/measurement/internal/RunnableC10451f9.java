package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.f9 */
/* loaded from: classes5.dex */
public final class RunnableC10451f9 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ AtomicReference f31668a;

    /* renamed from: b */
    public final /* synthetic */ C10580na f31669b;

    public RunnableC10451f9(C10580na c10580na, AtomicReference atomicReference) {
        this.f31668a = atomicReference;
        Objects.requireNonNull(c10580na);
        this.f31669b = c10580na;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference = this.f31668a;
        synchronized (atomicReference) {
            try {
                try {
                    C10580na c10580na = this.f31669b;
                    atomicReference.set(Boolean.valueOf(c10580na.f31753a.m36904w().m37142H(c10580na.f31753a.m36883L().m37069q(), AbstractC10734x4.f32376b0)));
                } finally {
                    this.f31668a.notify();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
