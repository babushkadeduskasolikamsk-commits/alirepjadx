package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.bc */
/* loaded from: classes5.dex */
public final class RunnableC10390bc implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ ComponentName f31510a;

    /* renamed from: b */
    public final /* synthetic */ ServiceConnectionC10502ic f31511b;

    public RunnableC10390bc(ServiceConnectionC10502ic serviceConnectionC10502ic, ComponentName componentName) {
        this.f31510a = componentName;
        Objects.requireNonNull(serviceConnectionC10502ic);
        this.f31511b = serviceConnectionC10502ic;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f31511b.f31825c.m37353K(this.f31510a);
    }
}
